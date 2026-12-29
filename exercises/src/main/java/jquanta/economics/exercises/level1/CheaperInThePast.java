package jquanta.economics.exercises.level1;

import jquanta.economics.money.Inflation;
import jquanta.economics.money.Money;

/**
 * Exercise: was everything cheaper in the past?
 *
 * The assignment is in exercises/docs/level-1/2_cheaper_in_the_past. Every method below that says TODO is yours to finish.
 */
public class CheaperInThePast {

    /** How much more expensive life in the Netherlands got in every year from 1965 to 2025. */
    static final Inflation INFLATION = Inflation.fromResource("/data/netherlands/cbs/inflation.csv");

    public static void main(String[] args) {
        System.out.println("Prices went up in 1971: " + INFLATION.in(1971));
        System.out.println("The first product: " + Product.ALL.getFirst());

        // Your program starts here
    }

    /** Step 2: how many times as expensive was life in the second year? */
    static double timesAsExpensive(int from, int to) {
        return 0; // TODO
    }

    /** Step 3: an amount from the first year, in money of the second year. */
    static Money inMoneyOf(Money price, int from, int to) {
        return null; // TODO
    }

    /** Step 4: how much more it really costs. 0.5 is 50% more, and less than zero is cheaper. */
    static double realChange(Product product) {
        return 0; // TODO
    }

    /** Step 6: what you can still buy with money that did nothing, in prices of the first year. */
    static Money leftInAJar(Money amount, int from, int to) {
        return null; // TODO
    }
}
