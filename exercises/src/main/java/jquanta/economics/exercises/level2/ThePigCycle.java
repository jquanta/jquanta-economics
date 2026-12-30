package jquanta.economics.exercises.level2;

import java.util.ArrayList;
import java.util.List;
import jquanta.common.charts.SimpleChart;
import jquanta.economics.markets.Demand;
import jquanta.economics.markets.Market;
import jquanta.economics.markets.Supply;
import jquanta.economics.money.Money;

/** Solution of the exercise in exercises/docs/level-2/3_the_pig_cycle/the_pig_cycle.md. */
public class ThePigCycle {

    /** Nobody buys a pig for €270 or more. For every euro less, people buy 0.5 more (thousand pigs in a year). */
    static final Demand PEOPLE = new Demand(Money.euros(270), 0.5);

    /** Farmers who don't change their plans much, farmers who do, and farmers who change them a lot. */
    static final Supply CALM = new Supply(Money.euros(0), 0.4);
    static final Supply QUICK = new Supply(Money.euros(30), 0.5);
    static final Supply WILD = new Supply(Money.euros(50), 0.6);

    /** What happened in a year: how many pigs there were, in thousands, and what a pig cost. */
    record Year(int number, double pigs, Money price) {
    }

    public static void main(String[] args) {
        // Step 1
        for (Supply farmers : List.of(CALM, QUICK, WILD)) {
            Market market = new Market(PEOPLE, farmers);
            System.out.println("Balance: " + market.balance() + ", " + market.sold(market.balance()));
        }

        // Steps 2 and 3
        print("Calm", simulate(CALM, 50, 12));
        print("Quick", simulate(QUICK, 50, 12));
        print("Wild", simulate(WILD, 50, 12));
        chart(12).show();

        // Step 4
        print("Quick, and they remember", simulate(QUICK, 50, 12, 0.5));
        print("Wild, and they remember", simulate(WILD, 50, 12, 0.5));

        // Step 5
        List<Year> years = simulate(QUICK, 50, 21);
        System.out.println("Always 1 (thousand) pigs: " + income(years, year -> 1));
        System.out.println("More after a high price: " + income(years, year -> year.price().isMoreThan(Money.euros(150)) ? 2 : 0));
        System.out.println("More after a low price: " + income(years, year -> year.price().isLessThan(Money.euros(150)) ? 2 : 0));

        // Extra challenges
        print("Quick, and two years late", simulateTwoYearsLate(QUICK, 50, 12));
        print("Wild, but one of four does the opposite", simulateWithSmart(WILD, 0.25, 50, 12));
    }

    private static void print(String name, List<Year> years) {
        System.out.println(name);
        years.forEach(year -> System.out.printf("| %d | %.1f | %s |%n", year.number(), year.pigs(), year.price()));
    }

    /** Step 2: farmers look at the price of this year, and that decides how many pigs there are next year. */
    static List<Year> simulate(Supply farmers, double pigs, int years) {
        return simulate(farmers, pigs, years, 1);
    }

    /**
     * Step 4: farmers expect a price, and move it a part of the way to the price of this year.
     *
     * @param part 1 if they only look at this year, and 0.5 if they go halfway
     */
    static List<Year> simulate(Supply farmers, double pigs, int years, double part) {
        List<Year> result = new ArrayList<>();
        Money expected = new Market(PEOPLE, farmers).balance();
        for (int number = 1; number <= years; number++) {
            Money price = PEOPLE.priceFor(pigs);
            result.add(new Year(number, pigs, price));
            expected = expected.plus(price.minus(expected).times(part));
            pigs = farmers.at(expected);
        }
        return result;
    }

    /** Step 3: the price in every year, for the three kinds of farmers. */
    static SimpleChart chart(int years) {
        SimpleChart chart = new SimpleChart("What does a pig cost?");
        chart.setXAxis("Year");
        chart.setYAxis("Euros");
        simulate(CALM, 50, years).forEach(year -> chart.addPoint("Calm farmers", year.number(), year.price().amount()));
        simulate(QUICK, 50, years).forEach(year -> chart.addPoint("Quick farmers", year.number(), year.price().amount()));
        simulate(WILD, 50, years).forEach(year -> chart.addPoint("Wild farmers", year.number(), year.price().amount()));
        return chart;
    }

    /** Step 5: what one small farmer gets for all pigs, with a plan that looks at the year before. */
    static Money income(List<Year> years, java.util.function.ToIntFunction<Year> plan) {
        Money total = Money.ZERO;
        for (int i = 1; i < years.size(); i++) {
            int pigs = plan.applyAsInt(years.get(i - 1));
            total = total.plus(years.get(i).price().times(pigs));
        }
        return total;
    }

    /** Extra: farmers look at the price of two years ago. Before the first year, everything was in balance. */
    static List<Year> simulateTwoYearsLate(Supply farmers, double pigs, int years) {
        List<Year> result = new ArrayList<>();
        Money before = new Market(PEOPLE, farmers).balance();
        for (int number = 1; number <= years; number++) {
            Money price = PEOPLE.priceFor(pigs);
            result.add(new Year(number, pigs, price));
            pigs = farmers.at(before);
            before = price;
        }
        return result;
    }

    /**
     * Extra: some farmers do the opposite of the others. If the price is €20 above the balance, they act as if it's €20 below.
     *
     * @param smart the part that does the opposite, such as 0.25
     */
    static List<Year> simulateWithSmart(Supply farmers, double smart, double pigs, int years) {
        List<Year> result = new ArrayList<>();
        Money balance = new Market(PEOPLE, farmers).balance();
        for (int number = 1; number <= years; number++) {
            Money price = PEOPLE.priceFor(pigs);
            result.add(new Year(number, pigs, price));
            Money opposite = balance.times(2).minus(price);
            pigs = (1 - smart) * farmers.at(price) + smart * farmers.at(opposite);
        }
        return result;
    }
}
