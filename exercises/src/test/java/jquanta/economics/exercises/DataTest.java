package jquanta.economics.exercises;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import jquanta.economics.exercises.level1.Product;
import jquanta.economics.money.Inflation;
import org.junit.jupiter.api.Test;

/** Are the data complete, and do they fit together? */
public class DataTest {

    /** Another table of CBS: the price of everything together, with 1900 as 100. */
    private static final Map<Integer, Double> INDEX = Map.of(1970, 628.1, 1980, 1274.5, 1990, 1627.3, 2000, 2082.9, 2010, 2554.8,
            2020, 3000.4, 2025, 3755.3);

    @Test
    public void testInflationFitsTheIndex() {
        Inflation inflation = Inflation.fromResource("/data/netherlands/cbs/inflation.csv");

        assertEquals(1965, inflation.firstYear());
        assertEquals(2025, inflation.lastYear());
        double price = 1;
        for (int year = 1971; year <= 2025; year++) {
            price *= 1 + inflation.in(year).yearly();
            if (INDEX.containsKey(year)) {
                // The percentages are rounded, so there is a small difference
                assertEquals(1, price / (INDEX.get(year) / INDEX.get(1970)), 0.01, "In " + year);
            }
        }
    }

    @Test
    public void testProducts() {
        assertEquals(11, Product.ALL.size());
        assertTrue(Product.ALL.stream().allMatch(product -> product.in2018().isMoreThan(product.in1970())));
    }
}
