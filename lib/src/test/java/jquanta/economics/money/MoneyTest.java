package jquanta.economics.money;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class MoneyTest {

    @Test
    public void testExactToTheCent() {
        Money sum = Money.euros(0.10).plus(Money.euros(0.20));

        assertEquals(Money.euros(0.30), sum);
        assertEquals(new Money(101, Currency.EURO), Money.euros(1.005), "Half a cent goes up");
        assertEquals(new Money(3, Currency.EURO), Money.euros(0.50).times(0.05));
        assertEquals(Money.euros(-2.50), Money.euros(1).minus(Money.euros(3.50)));
    }

    @Test
    public void testDifferentCurrenciesDoNotMix() {
        Money euro = Money.euros(1);
        Money guilder = Money.guilders(1);

        assertThrows(IllegalArgumentException.class, () -> euro.plus(guilder));
        assertThrows(IllegalArgumentException.class, () -> euro.minus(guilder));
        assertThrows(IllegalArgumentException.class, () -> euro.isMoreThan(guilder));
        assertThrows(IllegalArgumentException.class, () -> euro.dividedBy(guilder));
        assertNotEquals(euro, guilder);
        assertThrows(IllegalArgumentException.class, () -> new Money(1, null));
    }

    @Test
    public void testInEuros() {
        assertEquals(Money.euros(100), Money.guilders(220.371).inEuros());
        assertEquals(Money.euros(5), Money.euros(5).inEuros());
        assertThrows(IllegalArgumentException.class, () -> Money.of(5, Currency.DOLLAR).inEuros());
    }

    @Test
    public void testCompare() {
        assertTrue(Money.euros(2).isMoreThan(Money.euros(1.99)));
        assertFalse(Money.euros(2).isMoreThan(Money.euros(2)));
        assertTrue(Money.euros(-1).isLessThan(Money.ZERO));
        assertEquals(2.5, Money.euros(5).dividedBy(Money.euros(2)));
        assertThrows(IllegalArgumentException.class, () -> Money.euros(5).dividedBy(Money.ZERO));
    }

    @Test
    public void testNoStrangeAmounts() {
        assertThrows(IllegalArgumentException.class, () -> Money.euros(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> Money.euros(1e16));
        assertThrows(ArithmeticException.class, () -> new Money(Long.MAX_VALUE, Currency.EURO).plus(Money.euros(1)));
    }

    @Test
    public void testText() {
        assertEquals("€1,234.50", Money.euros(1234.5).toString());
        assertEquals("-€3.00", Money.euros(-3).toString());
        assertEquals("€0.00", Money.euros(-0.001).toString());
        assertEquals("ƒ0.05", Money.guilders(0.05).toString());
    }
}
