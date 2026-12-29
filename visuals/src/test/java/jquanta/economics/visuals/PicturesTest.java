package jquanta.economics.visuals;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.function.Consumer;
import javax.imageio.ImageIO;
import jquanta.economics.games.PayoffMatrix;
import jquanta.economics.markets.Demand;
import jquanta.economics.markets.Market;
import jquanta.economics.markets.Supply;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Test;

public class PicturesTest {

    private static final Market MARKET = new Market(new Demand(Money.euros(20), 5), new Supply(Money.euros(5), 10));

    /// Draws a picture without a window. With PICTURES=folder in the environment, it also ends up in a file, to look at.
    private static BufferedImage draw(String name, Consumer<Graphics2D> drawing) {
        BufferedImage image = new BufferedImage(1000, 700, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        drawing.accept(g);
        g.dispose();
        String folder = System.getenv("PICTURES");
        if (folder != null) {
            try {
                ImageIO.write(image, "png", new File(folder, name + ".png"));
            } catch (IOException e) {
                throw new java.io.UncheckedIOException(e);
            }
        }
        return image;
    }

    private static boolean has(BufferedImage image, int color) {
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                if ((image.getRGB(x, y) & 0xFFFFFF) == color) {
                    return true;
                }
            }
        }
        return false;
    }

    @Test
    public void testMarket() {
        MarketWindow window = new MarketWindow("Ice cream", MARKET);

        assertEquals(MARKET, window.now(), "The sliders start in the middle");
        assertTrue(has(draw("market", g -> window.draw(g, 1000, 700)), Look.RED.getRGB() & 0xFFFFFF));
        BufferedImage limited = draw("market_limit", g -> window.draw(g, 1000, 700, MARKET, 8));
        assertTrue(has(limited, Look.RED.getRGB() & 0xFFFFFF));
    }

    @Test
    public void testNothingIsSold() {
        Market none = new Market(new Demand(Money.euros(5), 5), new Supply(Money.euros(10), 10));

        assertDoesNotThrow(() -> draw("market_none", g -> new MarketWindow("Nothing", none).draw(g, 1000, 700)));
    }

    @Test
    public void testPayoffs() {
        PayoffMatrix prices = PayoffMatrix.symmetric(List.of("High", "Low"), new double[][] {{300, 100}, {400, 200}});
        PayoffWindow window = new PayoffWindow("Two shops", prices);

        assertEquals(5, window.lastStep());
        assertTrue(window.text(5).endsWith("Low, Low"));
        assertFalse(has(draw("payoffs_start", g -> window.draw(g, 1000, 700, 0)), Look.ORANGE.getRGB() & 0xFFFFFF));
        assertTrue(has(draw("payoffs", g -> window.draw(g, 1000, 700, 5)), Look.ORANGE.getRGB() & 0xFFFFFF));
    }

    @Test
    public void testNoEquilibrium() {
        PayoffMatrix game = PayoffMatrix.symmetric(List.of("Rock", "Paper", "Scissors"),
                new double[][] {{0, -1, 1}, {1, 0, -1}, {-1, 1, 0}});
        PayoffWindow window = new PayoffWindow("A game", game);

        assertFalse(has(draw("payoffs_none", g -> window.draw(g, 1000, 700, window.lastStep())), Look.ORANGE.getRGB() & 0xFFFFFF));
    }

    @Test
    public void testRace() {
        BarRace race = new BarRace("Who has the most?", "Year", "€");
        race.addPoint("Early", 0, 100);
        race.addPoint("Early", 10, 100);
        race.addPoint("Late", 0, 0);
        race.addPoint("Late", 10, 300);

        assertEquals(150, race.value("Late", 5), 1e-9);
        assertEquals(List.of("Early", "Late"), race.order(3));
        assertEquals(List.of("Late", "Early"), race.order(4));
        assertDoesNotThrow(() -> draw("race", g -> race.draw(g, 1000, 300, 5)));
        assertThrows(IllegalArgumentException.class, () -> race.addPoint("Late", 11, Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> race.setSeconds(0));
        assertThrows(IllegalStateException.class, () -> new BarRace("Empty", "Year", "").show());
    }
}
