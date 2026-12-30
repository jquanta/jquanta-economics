package jquanta.economics.exercises.level1;

import static jquanta.economics.exercises.level1.TheSnowball.*;
import static org.junit.jupiter.api.Assertions.*;

import jquanta.economics.money.InterestRate;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Test;

/** Checks every number on the page of the exercise. */
public class TheSnowballAnswersTest {

    private static final InterestRate FIVE = rate(5);

    private static InterestRate rate(double percent) {
        return InterestRate.ofPercent(percent);
    }

    private static Money bank(double percent, int years) {
        return atTheBank(EVERY_YEAR, rate(percent), years);
    }

    @Test
    public void testSteps1And2() {
        assertEquals("€18,000.00", inAJar(EVERY_YEAR, 30).toString());
        assertEquals("€630.00", bank(5, 1).toString());
        assertEquals("€1,291.50", bank(5, 2).toString());
        assertEquals("€7,924.08", bank(5, 10).toString());
        assertEquals("€20,831.56", bank(5, 20).toString());
        assertEquals("€41,856.49", bank(5, 30).toString());
        assertEquals("€1,993.17", bank(5, 30).minus(bank(5, 29)).minus(EVERY_YEAR).toString());
        assertEquals("€24,827.68", bank(2, 30).toString());
    }

    @Test
    public void testStep4() {
        int[] percent = {1, 2, 3, 5, 7, 10};
        int[] years = {70, 36, 24, 15, 11, 8};
        for (int i = 0; i < percent.length; i++) {
            assertEquals(years[i], yearsToDouble(rate(percent[i])), percent[i] + "%");
            assertEquals(70.0 / percent[i], rate(percent[i]).yearsToDouble(), 1.1);
        }
    }

    @Test
    public void testStep5() {
        assertEquals("€14,796.62", anna(rate(2)).toString());
        assertEquals("€36,966.02", ben(rate(2)).toString());
        assertEquals("€55,785.42", anna(FIVE).toString());
        assertEquals("€76,103.88", ben(FIVE).toString());
        assertEquals("€132,825.85", anna(rate(7)).toString());
        assertEquals("€128,165.83", ben(rate(7)).toString());
        assertTrue(anna(rate(6)).isLessThan(ben(rate(6))));
        assertTrue(anna(rate(8)).isMoreThan(ben(rate(8))));
    }

    @Test
    public void testStep6() {
        assertEquals("€23,107.75", inMoneyOfToday(bank(5, 30), rate(2), 30).toString());
        assertEquals("€9,937.28", inMoneyOfToday(inAJar(EVERY_YEAR, 30), rate(2), 30).toString());
        assertEquals("€11,637.45", inMoneyOfToday(bank(1, 30), rate(2), 30).toString());
    }

    @Test
    public void testExtraChallenges() {
        assertEquals("€10,737,418.24", Money.euros(0.01).times(Math.pow(2, 30)).toString());
        assertEquals("€3,707.22", rate(14).after(Money.euros(1000), 10).toString());
        assertEquals("€1,051.16", Money.euros(1000).times(Math.pow(1 + 0.05 / 12, 12)).toString());
        assertEquals(90, yearsUntil(Money.euros(1_000_000), FIVE));
        assertNotNull(chart(30));
        assertNotNull(race(30));
    }

    /** The wrong answers of the guess: 5% once, and interest only on the money that you put in. */
    @Test
    public void testGuess() {
        assertEquals("€18,900.00", FIVE.after(inAJar(EVERY_YEAR, 30), 1).toString());
        assertEquals("€31,950.00", onlyOnYourOwnMoney(EVERY_YEAR, FIVE, 30).toString());
    }

    @Test
    public void testWhereAnnaWins() {
        assertEquals(6.79, percentWhereAnnaWins(), 1e-9);
        assertTrue(anna(rate(6.78)).isLessThan(ben(rate(6.78))));
    }
}
