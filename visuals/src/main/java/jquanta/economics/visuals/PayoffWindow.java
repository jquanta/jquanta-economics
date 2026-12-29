package jquanta.economics.visuals;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.IntStream;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import jquanta.economics.games.PayoffMatrix;

/// The table of a game, that shows step by step what clever players do.
///
/// ```
/// new PayoffWindow("Two shops", game).show();
/// ```
///
/// First come the blue arrows of the first player, for every choice of the second one. Then the green arrows of the second player.
/// An arrow points to something better. At the end, every place that no arrow leaves gets an orange frame: there, nobody wants to
/// change anymore. That is a Nash equilibrium.
public final class PayoffWindow {

    private static final int MILLISECONDS = 1600;
    private static final int TOP = 150;
    private static final int LEFT = 150;
    private static final int MARGIN = 30;

    private final String title;
    private final PayoffMatrix game;
    private int step;

    /// Makes the window, but doesn't open it yet.
    public PayoffWindow(String title, PayoffMatrix game) {
        this.title = title;
        this.game = game;
    }

    /// Opens the window, and starts with the first arrows.
    public void show() {
        SwingUtilities.invokeLater(() -> Look.open(title, inside(), 900, 700));
    }

    /// The table alone, then the arrows in every column, the arrows in every row, and the answer.
    int lastStep() {
        return game.columns().size() + game.rows().size() + 1;
    }

    JPanel inside() {
        Timer[] clock = new Timer[1];
        JPanel picture = new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                Graphics2D g = (Graphics2D) graphics.create();
                draw(g, getWidth(), getHeight(), step);
                g.dispose();
            }

            /// The window closes, so stop. Otherwise the program would keep going.
            @Override
            public void removeNotify() {
                clock[0].stop();
                super.removeNotify();
            }
        };
        clock[0] = new Timer(MILLISECONDS, tick -> next(picture, clock[0]));
        JButton again = new JButton("Again");
        again.addActionListener(click -> {
            step = 0;
            picture.repaint();
            clock[0].restart();
        });
        JButton next = new JButton("Next");
        next.addActionListener(click -> {
            clock[0].stop();
            next(picture, clock[0]);
        });
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        bottom.add(again);
        bottom.add(next);
        JPanel inside = new JPanel(new BorderLayout());
        inside.add(picture);
        inside.add(bottom, BorderLayout.SOUTH);
        clock[0].start();
        return inside;
    }

    private void next(JPanel picture, Timer clock) {
        step = Math.min(lastStep(), step + 1);
        if (step == lastStep()) {
            clock.stop();
        }
        picture.repaint();
    }

    /// What the text above the table says at this step.
    String text(int now) {
        int columns = game.columns().size();
        int rows = game.rows().size();
        if (now == 0) {
            return "Blue gets the left number, and green the right one";
        } else if (now <= columns) {
            return "If green chooses " + game.columns().get(now - 1) + ", what is best for blue?";
        } else if (now <= columns + rows) {
            return "If blue chooses " + game.rows().get(now - columns - 1) + ", what is best for green?";
        }
        List<PayoffMatrix.Outcome> found = game.equilibria();
        if (found.isEmpty()) {
            return "There is always somebody who wants to change";
        }
        String places = String.join(" or ", found.stream().map(PayoffMatrix.Outcome::names).toList());
        return "Nobody wants to change anymore at: " + places;
    }

    void draw(Graphics2D g, int width, int height, int now) {
        Look.begin(g, width, height);
        int rows = game.rows().size();
        int columns = game.columns().size();
        double cellWidth = (width - LEFT - MARGIN) / (double) columns;
        double cellHeight = (height - TOP - MARGIN) / (double) rows;
        g.setColor(Look.TEXT);
        g.setFont(Look.font(20, true));
        Look.center(g, text(now), width / 2.0, 36);

        boolean done = now == lastStep();
        g.setFont(Look.font(17, true));
        OptionalInt bestRow = done ? game.dominantRow() : OptionalInt.empty();
        OptionalInt bestColumn = done ? game.dominantColumn() : OptionalInt.empty();
        for (int row = 0; row < rows; row++) {
            String mark = bestRow.equals(OptionalInt.of(row)) ? " ★" : "";
            g.setColor(Look.BLUE);
            Look.center(g, game.rows().get(row) + mark, LEFT / 2.0, TOP + (row + 0.5) * cellHeight);
        }
        for (int column = 0; column < columns; column++) {
            String mark = bestColumn.equals(OptionalInt.of(column)) ? " ★" : "";
            g.setColor(Look.GREEN);
            Look.center(g, game.columns().get(column) + mark, LEFT + (column + 0.5) * cellWidth, TOP - 26);
        }
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                drawCell(g, row, column, new Rectangle2D.Double(LEFT + column * cellWidth + 6, TOP + row * cellHeight + 6, cellWidth - 12, cellHeight - 12), done);
            }
        }
        for (int column = 0; column < Math.min(now, columns); column++) {
            int shown = column;
            int best = IntStream.range(0, rows).filter(row -> game.isBestForFirst(row, shown)).findFirst().orElseThrow();
            for (int row = 0; row < rows; row++) {
                if (!game.isBestForFirst(row, column)) {
                    double x = LEFT + (column + 0.2) * cellWidth;
                    double y = TOP + (row + 0.5) * cellHeight;
                    arrow(g, x, y, x, TOP + (best + 0.5) * cellHeight + (best < row ? 1 : -1) * cellHeight * 0.22, Look.BLUE);
                }
            }
        }
        for (int row = 0; row < Math.min(now - columns, rows); row++) {
            int shown = row;
            int best = IntStream.range(0, columns).filter(column -> game.isBestForSecond(shown, column)).findFirst().orElseThrow();
            for (int column = 0; column < columns; column++) {
                if (!game.isBestForSecond(row, column)) {
                    double y = TOP + (row + 0.82) * cellHeight;
                    double x = LEFT + (column + 0.5) * cellWidth;
                    arrow(g, x, y, LEFT + (best + 0.5) * cellWidth + (best < column ? 1 : -1) * cellWidth * 0.18, y, Look.GREEN);
                }
            }
        }
    }

    private void drawCell(Graphics2D g, int row, int column, Rectangle2D place, boolean done) {
        boolean stays = done && game.isBestForFirst(row, column) && game.isBestForSecond(row, column);
        RoundRectangle2D box = new RoundRectangle2D.Double(place.getX(), place.getY(), place.getWidth(), place.getHeight(), 14, 14);
        g.setColor(stays ? Look.faded(Look.ORANGE, 50) : new Color(0xF4F7FB));
        g.fill(box);
        g.setColor(stays ? Look.ORANGE : Look.LINE);
        g.setStroke(Look.line(stays ? 5 : 1.5));
        g.draw(box);
        g.setFont(Look.font(26, true));
        double middle = place.getCenterY();
        g.setColor(Look.BLUE);
        Look.center(g, Look.number(game.at(row, column).first()), place.getX() + place.getWidth() * 0.38, middle);
        g.setColor(Look.GREEN);
        Look.center(g, Look.number(game.at(row, column).second()), place.getX() + place.getWidth() * 0.68, middle);
    }

    private static void arrow(Graphics2D g, double fromX, double fromY, double toX, double toY, Color color) {
        double length = Math.hypot(toX - fromX, toY - fromY);
        double x = (toX - fromX) / length;
        double y = (toY - fromY) / length;
        g.setColor(color);
        g.setStroke(Look.line(4));
        g.draw(new Line2D.Double(fromX, fromY, toX - 12 * x, toY - 12 * y));
        Path2D head = new Path2D.Double();
        head.moveTo(toX, toY);
        head.lineTo(toX - 16 * x - 9 * y, toY - 16 * y + 9 * x);
        head.lineTo(toX - 16 * x + 9 * y, toY - 16 * y - 9 * x);
        head.closePath();
        g.fill(head);
    }
}
