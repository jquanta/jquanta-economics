package jquanta.economics.exercises.level2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your method in ThePigCycle. The test is switched off: remove the line with @Disabled to switch it on.
 */
public class ThePigCycleTest {

    @Disabled("Step 2: remove this line")
    @Test
    public void testSimulate() {
        List<ThePigCycle.Year> years = ThePigCycle.simulate(ThePigCycle.CALM, 50, 3);

        assertEquals(3, years.size());
        assertEquals(1, years.get(0).number());
        assertEquals(50, years.get(0).pigs(), 1e-9);
        assertEquals(Money.euros(170), years.get(0).price());
        // At €170, the farmers want 0.4 × 170 = 68 (thousand) pigs
        assertEquals(68, years.get(1).pigs(), 1e-9);
        assertEquals(Money.euros(134), years.get(1).price());
    }
}
