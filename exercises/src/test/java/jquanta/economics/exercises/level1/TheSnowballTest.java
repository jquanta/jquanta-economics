package jquanta.economics.exercises.level1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import jquanta.economics.money.InterestRate;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in TheSnowball. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class TheSnowballTest {

    private static final Money HUNDRED = Money.euros(100);
    private static final InterestRate TEN = InterestRate.ofPercent(10);

    @Disabled("Step 1: remove this line")
    @Test
    public void testInAJar() {
        assertEquals(Money.euros(300), TheSnowball.inAJar(HUNDRED, 3));
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testAtTheBank() {
        assertEquals(Money.ZERO, TheSnowball.atTheBank(HUNDRED, TEN, 0));
        assertEquals(Money.euros(110), TheSnowball.atTheBank(HUNDRED, TEN, 1));
        // 110 and 100 are 210, and 10% of that is 21
        assertEquals(Money.euros(231), TheSnowball.atTheBank(HUNDRED, TEN, 2));
    }

    @Disabled("Step 4: remove this line")
    @Test
    public void testYearsToDouble() {
        assertEquals(1, TheSnowball.yearsToDouble(InterestRate.ofPercent(100)));
        assertEquals(8, TheSnowball.yearsToDouble(TEN));
    }

    @Disabled("Step 5: remove this line")
    @Test
    public void testAnnaAndBen() {
        // Without interest, you only count what they put in
        assertEquals(Money.euros(6000), TheSnowball.anna(InterestRate.ofPercent(0)));
        assertEquals(Money.euros(24000), TheSnowball.ben(InterestRate.ofPercent(0)));
        // Ben saves for 40 years
        assertEquals(TheSnowball.atTheBank(TheSnowball.EVERY_YEAR, TEN, 40), TheSnowball.ben(TEN));
    }

    @Disabled("Step 6: remove this line")
    @Test
    public void testInMoneyOfToday() {
        assertEquals(HUNDRED, TheSnowball.inMoneyOfToday(Money.euros(110), TEN, 1));
        assertEquals(HUNDRED, TheSnowball.inMoneyOfToday(Money.euros(121), TEN, 2));
    }
}
