package jquanta.economics.exercises.level1;

import jquanta.economics.money.InterestRate;
import jquanta.economics.money.Money;

/**
 * Exercise: how much does it matter if your savings get interest?
 *
 * The assignment is in exercises/docs/level-1/1_the_snowball. Every method below that says TODO is yours to finish.
 */
public class TheSnowball {

    /** You put away this much at the start of every year. */
    static final Money EVERY_YEAR = Money.euros(600);

    public static void main(String[] args) {
        InterestRate five = InterestRate.ofPercent(5);
        System.out.println("The interest on " + EVERY_YEAR + " in one year: " + five.on(EVERY_YEAR));

        // Your program starts here
    }

    /** Step 1: what is in the jar after so many years? */
    static Money inAJar(Money everyYear, int years) {
        return null; // TODO
    }

    /** Step 2: what is at the bank after so many years, if you get interest at the end of every year? */
    static Money atTheBank(Money everyYear, InterestRate rate, int years) {
        return null; // TODO
    }

    /** Step 4: after how many whole years do you have at least twice as much, if you add nothing? */
    static int yearsToDouble(InterestRate rate) {
        return 0; // TODO
    }

    /** Step 5: Anna saves from 15 to 25, and then only waits until 65. */
    static Money anna(InterestRate rate) {
        return null; // TODO
    }

    /** Step 5: Ben starts at 25, and saves until 65. */
    static Money ben(InterestRate rate) {
        return null; // TODO
    }

    /** Step 6: what you can buy with it, compared to the prices of today. */
    static Money inMoneyOfToday(Money later, InterestRate inflation, int years) {
        return null; // TODO
    }
}
