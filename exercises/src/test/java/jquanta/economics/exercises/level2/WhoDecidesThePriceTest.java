package jquanta.economics.exercises.level2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import jquanta.economics.money.Money;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in WhoDecidesThePrice. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class WhoDecidesThePriceTest {

    @Disabled("Step 1: remove this line")
    @Test
    public void testDemand() {
        assertEquals(0, WhoDecidesThePrice.demand(Money.euros(101)));
        assertEquals(1, WhoDecidesThePrice.demand(Money.euros(100)), "Somebody who pays at most €100 also pays exactly €100");
        assertEquals(12, WhoDecidesThePrice.demand(Money.euros(45)));
    }

    @Disabled("Step 1: remove this line")
    @Test
    public void testSupply() {
        assertEquals(0, WhoDecidesThePrice.supply(Money.euros(19)));
        assertEquals(1, WhoDecidesThePrice.supply(Money.euros(20)));
        assertEquals(12, WhoDecidesThePrice.supply(Money.euros(75)));
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testBalance() {
        Money price = WhoDecidesThePrice.balance();

        assertNotNull(price, "balance still returns null");
        assertEquals(WhoDecidesThePrice.demand(price), WhoDecidesThePrice.supply(price));
    }
}
