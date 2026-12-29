package jquanta.economics.visuals;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/// A race of bars that grow, in three steps: create it, add points, show it. The longest bar is always on top.
///
/// ```
/// BarRace race = new BarRace("Who has the most?", "Year", "€");
/// race.addPoint("In a jar", 1, 600);
/// race.addPoint("At the bank", 1, 630);
/// race.show();
/// ```
public final class BarRace {

    private static final int MILLISECONDS_PER_PICTURE = 16;
    private static final int LEFT = 210;
    private static final int RIGHT = 150;
    private static final int TOP = 90;

    private final String title;
    private final String stepName;
    private final String unit;
    private final Map<String, NavigableMap<Double, Double>> bars = new LinkedHashMap<>();
    private double seconds = 12;
    private boolean shown;

    /// A new race, without bars.
    ///
    /// @param title    the text above the window
    /// @param stepName what passes, such as "Year" or "Round"
    /// @param unit     the sign in front of the numbers, such as "€", or an empty text
    public BarRace(String title, String stepName, String unit) {
        this.title = title;
        this.stepName = stepName;
        this.unit = unit;
    }

    /// Says how long the bar with this name is at this step. The first time you use a name, a new bar is created.
    ///
    /// @throws IllegalArgumentException if a number is infinite or not a number, or if the value is less than zero
    /// @throws IllegalStateException    if the window is open already
    public synchronized void addPoint(String name, double step, double value) {
        if (shown) {
            throw new IllegalStateException("Add all points before you show the race");
        }
        if (!Double.isFinite(step) || !Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException("The race can't show " + name + " with " + value + " at " + step);
        }
        bars.computeIfAbsent(name, key -> new TreeMap<>()).put(step, value);
    }

    /// How long the whole race takes on the screen. Without this, it is 12 seconds.
    ///
    /// @throws IllegalArgumentException if it is not more than zero
    public void setSeconds(double seconds) {
        if (!(seconds > 0)) {
            throw new IllegalArgumentException("The race should take some time, not " + seconds + " seconds");
        }
        this.seconds = seconds;
    }

    /// Opens the window, and starts the race.
    ///
    /// @throws IllegalStateException if there are no points
    public synchronized void show() {
        if (bars.isEmpty()) {
            throw new IllegalStateException("Add points first");
        }
        shown = true;
        SwingUtilities.invokeLater(() -> Look.open(title, inside(), 1000, 160 + 70 * bars.size()));
    }

    double firstStep() {
        return bars.values().stream().mapToDouble(NavigableMap::firstKey).min().orElseThrow();
    }

    double lastStep() {
        return bars.values().stream().mapToDouble(NavigableMap::lastKey).max().orElseThrow();
    }

    JPanel inside() {
        long[] start = {System.nanoTime()};
        double[] now = {firstStep()};
        Timer[] clock = new Timer[1];
        JPanel picture = new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                Graphics2D g = (Graphics2D) graphics.create();
                draw(g, getWidth(), getHeight(), now[0]);
                g.dispose();
            }

            /// The window closes, so stop. Otherwise the program would keep going.
            @Override
            public void removeNotify() {
                clock[0].stop();
                super.removeNotify();
            }
        };
        clock[0] = new Timer(MILLISECONDS_PER_PICTURE, tick -> {
            double part = Math.min(1, (System.nanoTime() - start[0]) / 1e9 / seconds);
            now[0] = firstStep() + part * (lastStep() - firstStep());
            if (part == 1) {
                clock[0].stop();
            }
            picture.repaint();
        });
        JButton again = new JButton("Again");
        again.addActionListener(click -> {
            start[0] = System.nanoTime();
            clock[0].restart();
        });
        JPanel bottom = new JPanel(new FlowLayout());
        bottom.add(again);
        JPanel inside = new JPanel(new BorderLayout());
        inside.add(picture);
        inside.add(bottom, BorderLayout.SOUTH);
        clock[0].start();
        return inside;
    }

    /// The length of a bar at a step, also between two points. Before its first point, it is that of the first point.
    double value(String name, double step) {
        NavigableMap<Double, Double> points = bars.get(name);
        Map.Entry<Double, Double> before = points.floorEntry(step);
        Map.Entry<Double, Double> after = points.ceilingEntry(step);
        if (before == null) {
            return after.getValue();
        }
        if (after == null || after.getKey().equals(before.getKey())) {
            return before.getValue();
        }
        double part = (step - before.getKey()) / (after.getKey() - before.getKey());
        return before.getValue() + part * (after.getValue() - before.getValue());
    }

    /// The names, from the longest bar to the shortest one. Equal bars stay in the order in which they were added.
    List<String> order(double step) {
        return bars.keySet().stream().sorted(Comparator.comparingDouble((String name) -> value(name, step)).reversed()).toList();
    }

    void draw(Graphics2D g, int width, int height, double step) {
        Look.begin(g, width, height);
        g.setColor(Look.TEXT);
        g.setFont(Look.font(26, true));
        g.drawString(stepName + " " + (long) Math.floor(step + 1e-9), 30, 48);

        List<String> names = new ArrayList<>(bars.keySet());
        List<String> order = order(step);
        double longest = Math.max(1e-9, value(order.getFirst(), step));
        double room = (height - TOP - 20) / (double) names.size();
        for (int place = 0; place < order.size(); place++) {
            String name = order.get(place);
            double value = value(name, step);
            double y = TOP + place * room;
            double length = value / longest * (width - LEFT - RIGHT);
            g.setColor(Look.COLORS[names.indexOf(name) % Look.COLORS.length]);
            g.fill(new RoundRectangle2D.Double(LEFT, y + room * 0.12, Math.max(2, length), room * 0.76, 8, 8));
            g.setColor(Look.TEXT);
            g.setFont(Look.font(16, true));
            Look.right(g, name, LEFT - 14, y + room / 2 + 6);
            g.setFont(Look.font(16, false));
            g.drawString(unit + String.format(Locale.US, "%,.0f", value), (float) (LEFT + length + 12), (float) (y + room / 2 + 6));
        }
    }
}
