package jquanta.economics.exercises.level1;

import java.util.Comparator;
import java.util.Map;
import jquanta.common.charts.SimpleChart;
import jquanta.economics.money.Inflation;
import jquanta.economics.money.Money;

/** Solution of the exercise in exercises/docs/level-1/2_cheaper_in_the_past/cheaper_in_the_past.md. */
public class CheaperInThePast {

    /** How much more expensive life in the Netherlands got in every year from 1965 to 2025. */
    static final Inflation INFLATION = Inflation.fromResource("/data/netherlands/cbs/inflation.csv");

    /** Extra: what somebody buys in a week. */
    static final Map<String, Double> BASKET = Map.of("Bread, a loaf", 2.0, "Milk, 1 liter", 3.0, "Potatoes, 1 kg", 1.0);

    public static void main(String[] args) {
        // Step 1
        System.out.println("A loaf of bread: " + Money.guilders(0.79).inEuros());

        // Step 2
        System.out.println("Prices from 1970 to 1971: " + timesAsExpensive(1970, 1971));
        System.out.println("Prices from 1970 to 2018: " + timesAsExpensive(1970, 2018));
        System.out.println("All percentages added: " + added(1970, 2018));

        // Step 3
        System.out.println("The bread of 1970, in money of 2018: " + inMoneyOf(Money.euros(0.36), 1970, 2018));

        // Step 4
        Product.ALL.stream().sorted(Comparator.comparingDouble(CheaperInThePast::realChange)).forEach(product ->
                System.out.printf("| %s | %s | %s | %s | %+.0f%% |%n", product.name(), product.in1970(),
                        inMoneyOf(product.in1970(), 1970, 2018), product.in2018(), 100 * realChange(product)));

        // Step 5
        chart().show();
        System.out.println("From 1970 to 1980: " + timesAsExpensive(1970, 1980));
        System.out.println("From 2015 to 2025: " + timesAsExpensive(2015, 2025));

        // Step 6
        System.out.println("€100 in a jar from 2000 to 2025: " + leftInAJar(Money.euros(100), 2000, 2025));
        System.out.println("€100 in a jar from 2021 to 2022: " + leftInAJar(Money.euros(100), 2021, 2022));
        System.out.println("Half is left after " + yearsUntilHalf(2000) + " years from 2000, and " + yearsUntilHalf(1970) + " from 1970");

        // Extra challenges
        System.out.println("The year with the most inflation: " + worstYear());
        System.out.println("€1 of 1970 in 2025: " + inMoneyOf(Money.euros(1), 1970, 2025));
        System.out.println("€1 of 1965 in 2025: " + inMoneyOf(Money.euros(1), 1965, 2025));
        System.out.println("Your €10 a month of 2018, in 2025: " + inMoneyOf(Money.euros(10), 2018, 2025));
        System.out.println("€1,000 a month in 1990, in 2025: " + inMoneyOf(Money.euros(1000), 1990, 2025));
        System.out.printf("Two loaves, 3 liters of milk and 1 kg of potatoes: %+.0f%%%n", 100 * realChange(basket(BASKET)));
    }

    /** Step 2: how many times as expensive was life in the second year? */
    static double timesAsExpensive(int from, int to) {
        double times = 1;
        for (int year = from + 1; year <= to; year++) {
            times = times * (1 + INFLATION.in(year).yearly());
        }
        return times;
    }

    /** Step 2: the wrong way, with all percentages added. */
    static double added(int from, int to) {
        double sum = 0;
        for (int year = from + 1; year <= to; year++) {
            sum += INFLATION.in(year).percent();
        }
        return sum;
    }

    /** Step 3: an amount from the first year, in money of the second year. */
    static Money inMoneyOf(Money price, int from, int to) {
        return price.times(timesAsExpensive(from, to));
    }

    /** Step 4: how much more it really costs. 0.5 is 50% more, and less than zero is cheaper. */
    static double realChange(Product product) {
        return product.in2018().dividedBy(product.in1970()) / timesAsExpensive(1970, 2018) - 1;
    }

    /** Step 5: what you pay in every year for something that cost €1 in 1970. */
    static SimpleChart chart() {
        SimpleChart chart = new SimpleChart("What cost €1 in 1970");
        chart.setXAxis("Year");
        chart.setYAxis("Euros");
        for (int year = 1970; year <= INFLATION.lastYear(); year++) {
            chart.addPoint("Everything together", year, timesAsExpensive(1970, year));
        }
        return chart;
    }

    /** Step 6: what you can still buy with money that did nothing, in prices of the first year. */
    static Money leftInAJar(Money amount, int from, int to) {
        return amount.times(1 / timesAsExpensive(from, to));
    }

    /** Step 6: after how many years can you buy only half? 0 if that didn't happen yet. */
    static int yearsUntilHalf(int from) {
        for (int year = from; year <= INFLATION.lastYear(); year++) {
            if (timesAsExpensive(from, year) >= 2) {
                return year - from;
            }
        }
        return 0;
    }

    /** Extra: the year in which prices went up the most. */
    static int worstYear() {
        int worst = INFLATION.firstYear();
        for (int year = worst; year <= INFLATION.lastYear(); year++) {
            if (INFLATION.in(year).yearly() > INFLATION.in(worst).yearly()) {
                worst = year;
            }
        }
        return worst;
    }

    /** Extra: everything in a basket together, as if it were one product. */
    static Product basket(Map<String, Double> amounts) {
        Money in1970 = Money.ZERO;
        Money in2018 = Money.ZERO;
        for (Product product : Product.ALL) {
            double amount = amounts.getOrDefault(product.name(), 0.0);
            in1970 = in1970.plus(product.in1970().times(amount));
            in2018 = in2018.plus(product.in2018().times(amount));
        }
        return new Product("A basket", in1970, in2018);
    }
}
