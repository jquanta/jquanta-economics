package jquanta.economics.exercises.level2;

import java.util.List;
import jquanta.economics.markets.Demand;
import jquanta.economics.markets.Supply;
import jquanta.economics.money.Money;

/**
 * Exercise: why does the price of pigs go up and down, again and again?
 *
 * The assignment is in exercises/docs/level-2/3_the_pig_cycle. The method below that says TODO is yours to finish. After that, you
 * write the methods yourself.
 */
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
        System.out.println("With 50 thousand pigs, a pig costs " + PEOPLE.priceFor(50));

        // Your program starts here
    }

    /** Step 2: farmers look at the price of this year, and that decides how many pigs there are next year. */
    static List<Year> simulate(Supply farmers, double pigs, int years) {
        return List.of(); // TODO
    }
}
