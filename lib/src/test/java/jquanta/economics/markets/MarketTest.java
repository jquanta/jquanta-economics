package jquanta.economics.markets;

import static org.junit.jupiter.api.Assertions.*;

import jquanta.economics.money.Money;
import org.junit.jupiter.api.Test;

public class MarketTest {

    private static final Demand DEMAND = new Demand(Money.euros(20), 5);
    private static final Supply SUPPLY = new Supply(Money.euros(5), 10);
    private static final Market MARKET = new Market(DEMAND, SUPPLY);

    @Test
    public void testLines() {
        assertEquals(40, DEMAND.at(Money.euros(12)), 1e-9);
        assertEquals(0, DEMAND.at(Money.euros(25)));
        assertEquals(Money.euros(12), DEMAND.priceFor(40));
        assertEquals(Money.ZERO, DEMAND.priceFor(1000));
        assertEquals(70, SUPPLY.at(Money.euros(12)), 1e-9);
        assertEquals(0, SUPPLY.at(Money.euros(4)));
    }

    @Test
    public void testBalance() {
        Money price = MARKET.balance();

        assertEquals(Money.euros(10), price);
        assertEquals(50, MARKET.sold(price), 1e-9);
        assertEquals(0, MARKET.shortage(price), 1e-9);
    }

    @Test
    public void testWrongPrice() {
        // Cheap: 60 are wanted, and there are only 30
        assertEquals(30, MARKET.sold(Money.euros(8)), 1e-9);
        assertEquals(30, MARKET.shortage(Money.euros(8)), 1e-9);
        assertTrue(MARKET.shortage(Money.euros(12)) < 0);
    }

    @Test
    public void testLinesGoTheRightWay() {
        assertThrows(IllegalArgumentException.class, () -> new Demand(Money.euros(20), -1));
        assertThrows(IllegalArgumentException.class, () -> new Supply(Money.euros(20), 0));
    }
}
