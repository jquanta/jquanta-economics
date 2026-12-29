package jquanta.economics.visuals;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import jquanta.common.charts.Slider;
import jquanta.economics.markets.Demand;
import jquanta.economics.markets.Market;
import jquanta.economics.markets.Supply;
import jquanta.economics.money.Money;

/// A market that you can play with. You see the line of the buyers and the line of the sellers, and the price where they meet.
/// Move a slider, and everything changes with it.
///
/// ```
/// MarketWindow window = new MarketWindow("Ice cream", market);
/// window.addPriceLimit();    // you don't have to
/// window.show();
/// ```
///
/// As in most books, the price goes up, and the quantity goes to the right. The blue area is what buyers win: they pay less than
/// they wanted to pay. The green area is what sellers win: they get more than they asked for.
public final class MarketWindow {

    private static final int LEFT = 80;
    private static final int RIGHT = 40;
    private static final int TOP = 90;
    private static final int BOTTOM = 60;

    private final String title;
    private final Market market;
    private final Slider buyers;
    private final Slider sellers;
    private Slider limit;

    /// Makes the window, but doesn't open it yet.
    ///
    /// @param title  what is for sale
    /// @param market the buyers and sellers at the start
    /// @throws IllegalArgumentException if the buyers pay nothing at all
    public MarketWindow(String title, Market market) {
        this.title = title;
        this.market = market;
        double most = market.demand().highestPrice().amount();
        String sign = market.demand().highestPrice().currency().sign();
        this.buyers = new Slider("Buyers pay more", -most / 2, most / 2, 0, sign);
        this.sellers = new Slider("Sellers ask more", -most / 2, most / 2, 0, sign);
    }

    /// Adds a slider for the highest price that is allowed. At the start, it is so high that it changes nothing.
    public void addPriceLimit() {
        double most = highest();
        limit = new Slider("Highest price allowed", 0, most, most, market.demand().highestPrice().currency().sign());
    }

    /// Opens the window.
    public void show() {
        SwingUtilities.invokeLater(() -> Look.open(title, inside(), 1000, 760));
    }

    JPanel inside() {
        JPanel picture = new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                Graphics2D g = (Graphics2D) graphics.create();
                draw(g, getWidth(), getHeight());
                g.dispose();
            }
        };
        List<Slider> sliders = new ArrayList<>(List.of(buyers, sellers));
        if (limit != null) {
            sliders.add(limit);
        }
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        for (Slider slider : sliders) {
            slider.whenChanged(picture::repaint);
            bottom.add(slider.createControl());
        }
        JPanel inside = new JPanel(new BorderLayout());
        inside.add(picture);
        inside.add(bottom, BorderLayout.SOUTH);
        return inside;
    }

    /// The market with the sliders as they are now.
    Market now() {
        return moved(buyers.value(), sellers.value());
    }

    private Market moved(double buyersMore, double sellersMore) {
        Demand demand = market.demand();
        Supply supply = market.supply();
        return new Market(new Demand(demand.highestPrice().plus(money(buyersMore)), demand.perEuro()),
                new Supply(supply.lowestPrice().plus(money(sellersMore)), supply.perEuro()));
    }

    private Money money(double amount) {
        return Money.of(amount, market.demand().highestPrice().currency());
    }

    /// The highest price in the picture.
    private double highest() {
        return market.demand().highestPrice().amount() * 1.5;
    }

    void draw(Graphics2D g, int width, int height) {
        draw(g, width, height, now(), limit == null ? highest() : limit.value());
    }

    /// Draws a market with a highest price that is allowed.
    void draw(Graphics2D g, int width, int height, Market now, double limitPrice) {
        Look.begin(g, width, height);
        double highest = highest();
        double most = market.demand().at(Money.of(0, market.demand().highestPrice().currency())) * 1.25;
        Scale scale = new Scale(width, height, most, highest);

        Money balance = now.balance();
        boolean limited = limitPrice < balance.amount();
        Money price = limited ? money(limitPrice) : balance;
        double sold = now.sold(price);

        g.clipRect(0, 0, width, height);
        drawGrid(g, scale);
        fill(g, scale, now.demand().highestPrice().amount(), now.demand().perEuro(), -1, sold, price.amount(), Look.BLUE);
        fill(g, scale, now.supply().lowestPrice().amount(), now.supply().perEuro(), 1, sold, price.amount(), Look.GREEN);
        drawLine(g, scale, now.demand().highestPrice().amount(), -1 / now.demand().perEuro(), Look.BLUE);
        drawLine(g, scale, now.supply().lowestPrice().amount(), 1 / now.supply().perEuro(), Look.GREEN);

        g.setColor(Look.RED);
        g.setStroke(Look.dashes(1.8));
        g.draw(new Line2D.Double(scale.x(0), scale.y(price.amount()), limited ? scale.x(most) : scale.x(sold), scale.y(price.amount())));
        g.draw(new Line2D.Double(scale.x(sold), scale.y(price.amount()), scale.x(sold), scale.y(0)));
        g.fill(new Ellipse2D.Double(scale.x(sold) - 7, scale.y(price.amount()) - 7, 14, 14));

        drawHeader(g, width, now, price, sold, limited);
    }

    private static void drawHeader(Graphics2D g, int width, Market now, Money price, double sold, boolean limited) {
        g.setColor(Look.TEXT);
        g.setFont(Look.font(22, true));
        g.drawString(sold == 0 ? "Nothing is sold" : "Price " + price + ", sold " + Look.number(sold), LEFT, 36);
        g.setFont(Look.font(15, true));
        if (limited) {
            g.setColor(Look.RED);
            g.drawString("Too little: " + Look.number(now.shortage(price)) + " more are wanted than there are", LEFT, 62);
        }
        g.setColor(Look.BLUE);
        Look.right(g, "Buyers", width - RIGHT, 32);
        g.setColor(Look.GREEN);
        Look.right(g, "Sellers", width - RIGHT, 54);
    }

    private static void drawGrid(Graphics2D g, Scale scale) {
        g.setStroke(Look.line(1));
        g.setFont(Look.font(13, false));
        double up = Look.step(scale.highest, 8);
        for (double price = 0; price <= scale.highest; price += up) {
            g.setColor(Look.LINE);
            g.draw(new Line2D.Double(scale.x(0), scale.y(price), scale.x(scale.most), scale.y(price)));
            g.setColor(Look.SOFT);
            Look.right(g, Look.number(price), LEFT - 10, scale.y(price) + 5);
        }
        double aside = Look.step(scale.most, 8);
        for (double quantity = 0; quantity <= scale.most; quantity += aside) {
            g.setColor(Look.LINE);
            g.draw(new Line2D.Double(scale.x(quantity), scale.y(0), scale.x(quantity), scale.y(scale.highest)));
            g.setColor(Look.SOFT);
            Look.center(g, Look.number(quantity), scale.x(quantity), scale.y(0) + 16);
        }
        g.setFont(Look.font(14, true));
        Look.center(g, "How many", scale.x(scale.most / 2), scale.y(0) + 40);
        g.drawString("Price", LEFT - 50, TOP - 14);
    }

    /// A straight line, that starts at this price if nothing is sold.
    private static void drawLine(Graphics2D g, Scale scale, double start, double slope, Color color) {
        double end = scale.most;
        double from = Math.max(0, slope > 0 ? -start / slope : (start - scale.highest) / -slope);
        double to = Math.min(end, slope > 0 ? (scale.highest - start) / slope : start / -slope);
        if (to <= from) {
            return;
        }
        g.setColor(color);
        g.setStroke(Look.line(3.5));
        g.draw(new Line2D.Double(scale.x(from), scale.y(start + slope * from), scale.x(to), scale.y(start + slope * to)));
    }

    /// The area between a line and the price, for everything that is sold.
    private static void fill(Graphics2D g, Scale scale, double start, double perEuro, int direction, double sold, double price, Color color) {
        if (sold <= 0) {
            return;
        }
        Path2D area = new Path2D.Double();
        area.moveTo(scale.x(0), scale.y(price));
        area.lineTo(scale.x(0), scale.y(start));
        area.lineTo(scale.x(sold), scale.y(start + direction * sold / perEuro));
        area.lineTo(scale.x(sold), scale.y(price));
        area.closePath();
        g.setColor(Look.faded(color, 60));
        g.fill(area);
    }

    /// From a quantity and a price to a place in the picture.
    private record Scale(int width, int height, double most, double highest) {

        double x(double quantity) {
            return LEFT + quantity / most * (width - LEFT - RIGHT);
        }

        double y(double price) {
            return height - BOTTOM - price / highest * (height - TOP - BOTTOM);
        }
    }
}
