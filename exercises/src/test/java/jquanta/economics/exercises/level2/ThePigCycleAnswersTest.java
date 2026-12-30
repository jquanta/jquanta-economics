package jquanta.economics.exercises.level2;

import static jquanta.economics.exercises.level2.ThePigCycle.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import jquanta.economics.markets.Market;
import jquanta.economics.markets.Supply;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Test;

/** Checks every number on the page of the exercise. */
public class ThePigCycleAnswersTest {

    private static List<String> prices(List<Year> years) {
        return years.stream().map(year -> String.valueOf(Math.round(year.price().amount()))).toList();
    }

    @Test
    public void testStep1() {
        for (Supply farmers : List.of(CALM, QUICK, WILD)) {
            Market market = new Market(PEOPLE, farmers);
            assertEquals(Money.euros(150), market.balance());
            assertEquals(60, market.sold(market.balance()), 1e-9);
        }
    }

    @Test
    public void testSteps2And3() {
        assertEquals(List.of("170", "134", "163", "140", "158", "143", "155", "146"), prices(simulate(CALM, 50, 8)));
        assertEquals(List.of("170", "130", "170", "130", "170", "130", "170", "130"), prices(simulate(QUICK, 50, 8)));
        assertEquals(List.of("170", "126", "179", "115", "191", "100", "210", "78"), prices(simulate(WILD, 50, 8)));
        Year eleventh = simulate(WILD, 50, 11).getLast();
        assertEquals(0, eleventh.pigs());
        assertEquals(Money.euros(270), eleventh.price());
        assertNotNull(chart(12));
    }

    @Test
    public void testStep4() {
        assertEquals(List.of("170", "140", "150", "150"), prices(simulate(QUICK, 50, 4, 0.5)));
        assertEquals(List.of("170", "138", "151", "150"), prices(simulate(WILD, 50, 4, 0.5)));
    }

    @Test
    public void testStep5() {
        List<Year> years = simulate(QUICK, 50, 21);
        assertEquals(Money.euros(3000), income(years, year -> 1));
        assertEquals(Money.euros(2600), income(years, year -> year.price().isMoreThan(Money.euros(150)) ? 2 : 0));
        assertEquals(Money.euros(3400), income(years, year -> year.price().isLessThan(Money.euros(150)) ? 2 : 0));
    }

    @Test
    public void testExtraChallenges() {
        assertEquals(List.of("170", "150", "130", "150", "170", "150", "130", "150"), prices(simulateTwoYearsLate(QUICK, 50, 8)));
        assertEquals(List.of("170", "138", "157", "146", "153", "148"), prices(simulateWithSmart(WILD, 0.25, 50, 6)));
    }
}
