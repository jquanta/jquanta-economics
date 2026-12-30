package jquanta.economics.exercises.level1;

import static jquanta.economics.exercises.level1.CheaperInThePast.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Test;

/** Checks every number on the page of the exercise. */
public class CheaperInThePastAnswersTest {

    @Test
    public void testSteps1To3() {
        assertEquals("€0.36", Money.guilders(0.79).inEuros().toString());
        assertEquals(1.076, timesAsExpensive(1970, 1971), 1e-9);
        assertEquals(4.62, timesAsExpensive(1970, 2018), 0.005);
        assertEquals(157, added(1970, 2018), 0.05);
        assertEquals("€1.66", inMoneyOf(Money.euros(0.36), 1970, 2018).toString());
    }

    @Test
    public void testStep4() {
        Map<String, Integer> percent = Map.ofEntries(Map.entry("Sugar, 1 kg", -72), Map.entry("Pork, 1 kg", -65),
                Map.entry("Coffee, 1 kg", -52), Map.entry("Rice, 1 kg", -47), Map.entry("Butter, 250 g", -47),
                Map.entry("Beer, 1 liter", -41), Map.entry("Eggs, 10", -33), Map.entry("Milk, 1 liter", -33),
                Map.entry("Bread, a loaf", -30), Map.entry("Cheese, 1 kg", -11), Map.entry("Potatoes, 1 kg", 37));
        for (Product product : Product.ALL) {
            assertEquals(percent.get(product.name()), 100 * realChange(product), 0.5, product.name());
        }
        assertEquals("€18.29", inMoneyOf(Money.euros(3.96), 1970, 2018).toString());
    }

    @Test
    public void testSteps5And6() {
        assertEquals(2.03, timesAsExpensive(1970, 1980), 0.005);
        assertEquals(1.35, timesAsExpensive(2015, 2025), 0.005);
        assertEquals("€55.55", leftInAJar(Money.euros(100), 2000, 2025).toString());
        assertEquals("€90.91", leftInAJar(Money.euros(100), 2021, 2022).toString());
        assertEquals(10, yearsUntilHalf(1970));
        assertEquals(0, yearsUntilHalf(2000));
        assertNotNull(chart());
    }

    @Test
    public void testExtraChallenges() {
        assertEquals(1975, worstYear());
        assertEquals("€7.62", inMoneyOf(Money.euros(1), 1965, 2025).toString());
        assertEquals("€13.01", inMoneyOf(Money.euros(10), 2018, 2025).toString());
    }

    @Test
    public void testBasket() {
        Product basket = basket(BASKET);
        assertEquals("€1.80", basket.in1970().toString());
        assertEquals("€6.35", basket.in2018().toString());
        assertEquals("€8.31", inMoneyOf(basket.in1970(), 1970, 2018).toString());
        assertEquals(-24, 100 * realChange(basket), 0.5);
        assertEquals("€2,315.31", inMoneyOf(Money.euros(1000), 1990, 2025).toString());
    }
}
