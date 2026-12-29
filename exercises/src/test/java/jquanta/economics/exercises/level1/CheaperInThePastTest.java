package jquanta.economics.exercises.level1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import jquanta.economics.money.Money;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in CheaperInThePast. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class CheaperInThePastTest {

    @Disabled("Step 2: remove this line")
    @Test
    public void testTimesAsExpensive() {
        assertEquals(1, CheaperInThePast.timesAsExpensive(2020, 2020), "In the same year, nothing changes");
        // 2.7% in 2021, and 10% in 2022
        assertEquals(1.027 * 1.100, CheaperInThePast.timesAsExpensive(2020, 2022), 1e-9);
    }

    @Disabled("Step 3: remove this line")
    @Test
    public void testInMoneyOf() {
        assertEquals(Money.euros(110), CheaperInThePast.inMoneyOf(Money.euros(100), 2021, 2022));
    }

    @Disabled("Step 4: remove this line")
    @Test
    public void testRealChange() {
        // Prices were 4.62 times as high in 2018. This got 46.2 times as expensive, so really 10 times: 900% more
        double times = CheaperInThePast.timesAsExpensive(1970, 2018);
        Product gold = new Product("Gold", Money.euros(1000), Money.euros(1000).times(10 * times));

        assertEquals(9, CheaperInThePast.realChange(gold), 1e-4);
    }

    @Disabled("Step 6: remove this line")
    @Test
    public void testLeftInAJar() {
        assertEquals(Money.euros(100), CheaperInThePast.leftInAJar(Money.euros(110), 2021, 2022));
    }
}
