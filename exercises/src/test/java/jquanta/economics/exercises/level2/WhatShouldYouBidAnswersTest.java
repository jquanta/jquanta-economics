package jquanta.economics.exercises.level2;

import static jquanta.economics.auctions.Auction.FIRST_PRICE;
import static jquanta.economics.auctions.Auction.SECOND_PRICE;
import static jquanta.economics.exercises.level2.WhatShouldYouBid.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import jquanta.economics.auctions.Auction;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Test;

/** Checks every number on the page of the exercise. */
public class WhatShouldYouBidAnswersTest {

    private static final int AUCTIONS = 300_000;
    private final Random random = new Random(1);

    private double honest(Auction auction, double bid) {
        return averageProfit(auction, Money.euros(bid), 2, worth -> worth, AUCTIONS, random).amount();
    }

    @Test
    public void testStep1() {
        double[] profits = {1.87, 3.60, 5.33, 6.67, 7.20, 6.53, 4.27, 0};
        for (int i = 0; i < profits.length; i++) {
            assertEquals(profits[i], honest(SECOND_PRICE, 20 + 10 * i), 0.15);
        }
    }

    @Test
    public void testStep2() {
        double[] profits = {1.60, 2.70, 3.20, 2.50, 0, -4.90, -12.80, -24.30};
        for (int i = 0; i < profits.length; i++) {
            assertEquals(profits[i], honest(FIRST_PRICE, 20 + 10 * i), 0.15);
        }
        assertNotNull(chart(10, random));
    }

    @Test
    public void testStep3() {
        assertEquals(Money.euros(30), bestBid(1));
        assertEquals(Money.euros(40), bestBid(2));
        assertEquals(Money.euros(48), bestBid(4));
        assertEquals(Money.euros(54), bestBid(9));
        assertEquals(7.20, averageProfit(FIRST_PRICE, Money.euros(40), 2, lower(3), AUCTIONS, random).amount(), 0.15);
    }

    @Test
    public void testStep4() {
        int[] bidders = {2, 3, 5, 10};
        double[] prices = {33.33, 50, 66.67, 81.82};
        for (int i = 0; i < bidders.length; i++) {
            assertEquals(prices[i], averagePrice(SECOND_PRICE, bidders[i], worth -> worth, AUCTIONS, random).amount(), 0.3);
            assertEquals(prices[i], averagePrice(FIRST_PRICE, bidders[i], lower(bidders[i]), AUCTIONS, random).amount(), 0.3);
        }
        assertEquals(75, averagePrice(FIRST_PRICE, 3, worth -> worth, AUCTIONS, random).amount(), 0.3);
    }

    @Test
    public void testStep5() {
        int[] bidders = {1, 2, 5, 10, 30};
        double[] prices = {80, 91.28, 103.26, 110.78, 120.86};
        for (int i = 0; i < bidders.length; i++) {
            assertEquals(prices[i], averagePriceOfJar(bidders[i], AUCTIONS, random).amount(), 0.3);
        }
    }

    @Test
    public void testLowestPrice() {
        int[] bidders = {1, 2, 10};
        double[] prices = {25, 41.67, 81.82};
        for (int i = 0; i < bidders.length; i++) {
            assertEquals(prices[i], averagePriceFrom(Money.euros(50), bidders[i], AUCTIONS, random).amount(), 0.3);
        }
    }

    @Test
    public void testEverybodyPays() {
        assertEquals("€14.40", everybodyPays(WORTH).toString());
        assertEquals(7.20, everyonePays(14.40), 0.15);
        for (double other : new double[] {0, 5, 25, 40, 60}) {
            assertTrue(everyonePays(other) < everyonePays(14.40));
        }
        for (double bid : new double[] {5, 20, 60}) {
            assertTrue(profitIfEverybodyPays(Money.euros(bid), worth -> worth, AUCTIONS, random).isLessThan(Money.ZERO));
        }
        double seller = 0;
        for (int i = 0; i < AUCTIONS; i++) {
            seller += 3 * everybodyPays(Money.euros(100 * random.nextDouble())).amount() / AUCTIONS;
        }
        assertEquals(50, seller, 0.3);
    }

    private double everyonePays(double bid) {
        return profitIfEverybodyPays(Money.euros(bid), WhatShouldYouBid::everybodyPays, AUCTIONS, random).amount();
    }
}
