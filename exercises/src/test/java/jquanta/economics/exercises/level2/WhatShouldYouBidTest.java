package jquanta.economics.exercises.level2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Random;
import jquanta.economics.auctions.Auction;
import jquanta.economics.auctions.Sale;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in WhatShouldYouBid. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class WhatShouldYouBidTest {

    @Disabled("Step 1: remove this line")
    @Test
    public void testProfit() {
        assertEquals(Money.euros(15), WhatShouldYouBid.profit(new Sale("Me", Money.euros(45))));
        assertEquals(Money.euros(-10), WhatShouldYouBid.profit(new Sale("Me", Money.euros(70))), "You paid too much");
        assertEquals(Money.ZERO, WhatShouldYouBid.profit(new Sale("Player 1", Money.euros(45))));
    }

    @Disabled("Step 1: remove this line")
    @Test
    public void testAverageProfit() {
        // Against one other player, a bid of €30 wins 30 times in 100, and then you win €30
        Money profit = WhatShouldYouBid.averageProfit(Auction.FIRST_PRICE, Money.euros(30), 1, 100_000, new Random(1));

        assertNotNull(profit, "averageProfit still returns null");
        assertEquals(9, profit.amount(), 0.3);
    }
}
