package jquanta.economics.money;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

public class InterestRateTest {

    @Test
    public void testInterestOnInterest() {
        InterestRate rate = InterestRate.ofPercent(10);

        assertEquals(Money.euros(10), rate.on(Money.euros(100)));
        // 100, 110, 121
        assertEquals(Money.euros(121), rate.after(Money.euros(100), 2));
        assertEquals(Money.euros(100), rate.after(Money.euros(100), 0));
        assertThrows(IllegalArgumentException.class, () -> rate.after(Money.euros(100), -1));
    }

    @Test
    public void testYearsToDouble() {
        InterestRate rate = InterestRate.ofPercent(7);

        assertEquals(2, Math.pow(1.07, rate.yearsToDouble()), 1e-12);
        assertThrows(IllegalStateException.class, () -> InterestRate.ofPercent(0).yearsToDouble());
    }

    @Test
    public void testAfterInflation() {
        InterestRate real = InterestRate.ofPercent(5).afterInflation(InterestRate.ofPercent(2));

        // 105 euros, for things that cost 102
        assertEquals(105.0 / 102 - 1, real.yearly(), 1e-12);
        assertEquals("2.94% a year", real.toString());
        assertEquals("3% a year", InterestRate.ofPercent(3).toString());
    }

    @Test
    public void testNoStrangeRates() {
        assertThrows(IllegalArgumentException.class, () -> InterestRate.ofPercent(-101));
        assertThrows(IllegalArgumentException.class, () -> new InterestRate(Double.NaN));
    }

    @Test
    public void testInflation() {
        Inflation inflation = Inflation.fromResource("/inflation.csv");

        assertEquals(1999, inflation.firstYear());
        assertEquals(2001, inflation.lastYear());
        assertEquals(-0.5, inflation.in(2000).percent(), 1e-12);
        assertThrows(IllegalArgumentException.class, () -> inflation.in(2002));
        assertThrows(IllegalArgumentException.class, () -> Inflation.fromResource("/nothing.csv"));
        assertThrows(IllegalArgumentException.class, () -> Inflation.fromResource("/inflation_wrong.csv"));
        InterestRate rate = InterestRate.ofPercent(1);
        assertThrows(IllegalArgumentException.class, () -> new Inflation(new TreeMap<>(Map.of(2000, rate, 2002, rate))));
    }
}
