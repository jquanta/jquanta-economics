package jquanta.economics.games;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.OptionalInt;
import org.junit.jupiter.api.Test;

public class PayoffMatrixTest {

    private static final PayoffMatrix PRICES = PayoffMatrix.symmetric(List.of("High", "Low"), new double[][] {{300, 100}, {400, 200}});

    @Test
    public void testSymmetric() {
        assertEquals(new Payoff(100, 400), PRICES.at(0, 1));
        assertEquals(new Payoff(400, 100), PRICES.at(1, 0));
    }

    @Test
    public void testDilemma() {
        assertEquals("[Low, Low]", PRICES.equilibria().toString());
        assertEquals(OptionalInt.of(1), PRICES.dominantRow());
        assertEquals(OptionalInt.of(1), PRICES.dominantColumn());
    }

    @Test
    public void testTwoEquilibria() {
        PayoffMatrix road = PayoffMatrix.symmetric(List.of("Left", "Right"), new double[][] {{1, 0}, {0, 1}});

        assertEquals(2, road.equilibria().size());
        assertEquals(OptionalInt.empty(), road.dominantRow());
    }

    @Test
    public void testNoEquilibrium() {
        PayoffMatrix game = PayoffMatrix.symmetric(List.of("Rock", "Paper", "Scissors"),
                new double[][] {{0, -1, 1}, {1, 0, -1}, {-1, 1, 0}});

        assertEquals(List.of(), game.equilibria());
        assertTrue(game.isBestForFirst(1, 0), "Paper beats rock");
        assertTrue(game.isBestForSecond(0, 1));
    }

    @Test
    public void testNotTheSameForBoth() {
        PayoffMatrix game = new PayoffMatrix(List.of("Up", "Down"), List.of("A", "B", "C"), new Payoff[][] {
                {new Payoff(1, 0), new Payoff(1, 2), new Payoff(0, 1)}, {new Payoff(0, 3), new Payoff(0, 1), new Payoff(2, 0)}});

        assertEquals("[Up, B]", game.equilibria().toString());
        assertEquals(OptionalInt.empty(), game.dominantColumn());
    }

    @Test
    public void testTableFits() {
        assertThrows(IllegalArgumentException.class, () -> PayoffMatrix.symmetric(List.of("A", "B"), new double[][] {{1, 2}}));
        assertThrows(IllegalArgumentException.class,
                () -> new PayoffMatrix(List.of("A"), List.of("B", "C"), new Payoff[][] {{new Payoff(1, 1)}}));
    }
}
