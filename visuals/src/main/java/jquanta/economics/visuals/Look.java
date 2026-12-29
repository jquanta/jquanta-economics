package jquanta.economics.visuals;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.math.BigDecimal;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.WindowConstants;

/// What the pictures have in common: the colors, the letters, and how a window opens.
final class Look {

    static final Color RED = new Color(0xC8452F);
    static final Color BLUE = new Color(0x1F5FA8);
    static final Color GREEN = new Color(0x2F8F4E);
    static final Color ORANGE = new Color(0xD98200);
    static final Color TEXT = new Color(0x222222);
    static final Color SOFT = new Color(0x59616D);
    static final Color LINE = new Color(0xD5DAE1);
    /// The same colors as the lines of a SimpleChart.
    static final Color[] COLORS = {RED, BLUE, GREEN, new Color(0x8E44AD), ORANGE, Color.DARK_GRAY};

    private Look() {
    }

    /// Smooth lines and letters, on a white background.
    static void begin(Graphics2D g, int width, int height) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);
    }

    static Font font(double size, boolean bold) {
        return new Font(Font.SANS_SERIF, bold ? Font.BOLD : Font.PLAIN, 1).deriveFont((float) size);
    }

    static Stroke line(double width) {
        return new BasicStroke((float) width, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
    }

    static Stroke dashes(double width) {
        return new BasicStroke((float) width, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 1, new float[] {7, 6}, 0);
    }

    static Color faded(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

    /// Writes a text with its middle here, both sideways and up and down.
    static void center(Graphics2D g, String text, double x, double y) {
        FontMetrics metrics = g.getFontMetrics();
        g.drawString(text, (float) (x - metrics.stringWidth(text) / 2.0), (float) (y + metrics.getAscent() / 2.0 - metrics.getDescent() / 2.0));
    }

    /// Writes a text that ends here.
    static void right(Graphics2D g, String text, double x, double y) {
        g.drawString(text, (float) (x - g.getFontMetrics().stringWidth(text)), (float) y);
    }

    /// A step of 1, 2 or 5 times a power of ten, so that about so many lines fit.
    static double step(double range, int lines) {
        double rough = range / lines;
        double power = Math.pow(10, Math.floor(Math.log10(rough)));
        double times = rough / power;
        return power * (times <= 1 ? 1 : times <= 2 ? 2 : times <= 5 ? 5 : 10);
    }

    /// Without zeros at the end: 2.5, 40 or 1000.
    static String number(double value) {
        BigDecimal number = BigDecimal.valueOf(Math.round(value * 100) / 100.0).stripTrailingZeros();
        return number.toPlainString();
    }

    /// Opens a window. When all windows are closed and the main method is done, the program stops.
    static void open(String title, JComponent inside, int width, int height) {
        JFrame window = new JFrame(title);
        window.add(inside);
        window.setSize(width, height);
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }
}
