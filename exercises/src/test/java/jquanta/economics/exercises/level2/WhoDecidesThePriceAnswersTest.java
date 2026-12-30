package jquanta.economics.exercises.level2;

import static jquanta.economics.exercises.level2.WhoDecidesThePrice.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Random;
import jquanta.economics.markets.Demand;
import jquanta.economics.markets.Market;
import jquanta.economics.markets.Supply;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Test;

/** Checks every number on the page of the exercise. */
public class WhoDecidesThePriceAnswersTest {

    private static final int DAYS = 20_000;

    @Test
    public void testSteps1And2() {
        int[][] table = {{30, 12, 3}, {40, 12, 5}, {50, 11, 7}, {60, 9, 9}, {70, 7, 11}, {80, 5, 12}, {90, 3, 12}};
        for (int[] row : table) {
            assertEquals(row[1], demand(Money.euros(row[0])));
            assertEquals(row[2], supply(Money.euros(row[0])));
        }
        assertEquals(Money.euros(60), balance());
        assertEquals(Money.euros(360), mostGain());
    }

    @Test
    public void testInPairs() {
        Random random = new Random(1);
        Average average = average(DAYS, () -> inPairs(random));

        assertEquals(10.2, average.trades(), 0.1);
        assertEquals(60, average.price(), 0.5);
        assertEquals(90, 100 * average.gain() / 360, 1);
    }

    @Test
    public void testOutLoud() {
        Random random = new Random(1);
        Average average = average(DAYS, () -> outLoud(random));

        assertEquals(9.3, average.trades(), 0.1);
        assertEquals(60, average.price(), 0.5);
        assertEquals(97, 100 * average.gain() / 360, 1);
    }

    @Test
    public void testNobodyLoses() {
        Random random = new Random(1);
        for (Trade trade : outLoud(random)) {
            assertFalse(trade.price().isMoreThan(trade.buyer()));
            assertFalse(trade.price().isLessThan(trade.seller()));
        }
        assertNotNull(chart(random));
    }

    /** On the page: the first prices of a day are €15 from €60, and the ninth ones €9. */
    @Test
    public void testPricesComeCloser() {
        Random random = new Random(1);
        double first = 0;
        double ninth = 0;
        int count = 0;
        for (int day = 0; day < DAYS; day++) {
            List<Trade> trades = outLoud(random);
            first += Math.pow(trades.getFirst().price().amount() - 60, 2) / DAYS;
            if (trades.size() >= 9) {
                ninth += Math.pow(trades.get(8).price().amount() - 60, 2);
                count++;
            }
        }
        assertEquals(15, Math.sqrt(first), 0.5);
        assertEquals(9, Math.sqrt(ninth / count), 0.5);
    }

    @Test
    public void testStep5() {
        assertEquals(Money.euros(300), gainWithLimit(Money.euros(40), true));
        assertEquals(Money.euros(125), gainWithLimit(Money.euros(40), false));
    }

    @Test
    public void testStep6() {
        Market market = manyBikes();
        assertEquals(Money.euros(60), market.balance());
        assertEquals(8, market.sold(market.balance()), 1e-9);
        assertEquals(4, market.sold(Money.euros(40)), 1e-9);
        assertEquals(8, market.shortage(Money.euros(40)), 1e-9);

        Market richer = new Market(new Demand(Money.euros(120), 0.2), market.supply());
        assertEquals(Money.euros(70), richer.balance());
        assertEquals(10, richer.sold(richer.balance()), 1e-9);

        Market tax = new Market(market.demand(), new Supply(Money.euros(40), 0.2));
        assertEquals(Money.euros(70), tax.balance());
        assertEquals(6, tax.sold(tax.balance()), 1e-9);
    }

    @Test
    public void testOneBoss() {
        int[][] table = {{80, 250}, {75, 255}, {70, 245}, {60, 180}};
        for (int[] row : table) {
            assertEquals(Money.euros(row[1]), profitOfBoss(Money.euros(row[0])));
        }
        for (Money price : BUYERS) {
            assertFalse(profitOfBoss(price).isMoreThan(Money.euros(255)));
        }
        assertEquals(6, demand(Money.euros(75)));
        // What the six buyers win, and the boss
        Money buyers = Money.ZERO;
        for (Money most : BUYERS.subList(0, 6)) {
            buyers = buyers.plus(most.minus(Money.euros(75)));
        }
        assertEquals(Money.euros(330), buyers.plus(profitOfBoss(Money.euros(75))));
    }

    @Test
    public void testLowestPrice() {
        assertEquals(5, demand(Money.euros(80)));
        assertEquals(12, supply(Money.euros(80)));
        // The five cheapest sellers and the five richest buyers
        Money gain = Money.ZERO;
        for (int i = 0; i < 5; i++) {
            gain = gain.plus(BUYERS.get(i)).minus(SELLERS.get(i));
        }
        assertEquals(Money.euros(300), gain);
    }

    @Test
    public void testSmartPeople() {
        Average average = smartPeople(DAYS, 2, new Random(1));

        assertEquals(8.9, average.trades(), 0.1);
        assertEquals(60, average.price(), 0.5);
        assertEquals(5.5, average.spread(), 0.3);
        assertEquals(99, 100 * average.gain() / 360, 1);
    }
}
