package jquanta.economics.exercises.level2;

import java.util.List;
import java.util.stream.IntStream;
import jquanta.economics.money.Money;

/**
 * Exercise: twelve people want to buy a bike, and twelve want to sell one. Who decides the price?
 *
 * The assignment is in exercises/docs/level-2/1_who_decides_the_price. Every method below that says TODO is yours to finish. From
 * step 3 on, you write the methods yourself.
 */
public class WhoDecidesThePrice {

    /** The most that each buyer wants to pay: €100, €95, and so on, down to €45. */
    static final List<Money> BUYERS = IntStream.range(0, 12).mapToObj(i -> Money.euros(100 - 5 * i)).toList();
    /** The least that each seller wants to have: €20, €25, and so on, up to €75. */
    static final List<Money> SELLERS = IntStream.range(0, 12).mapToObj(i -> Money.euros(20 + 5 * i)).toList();

    public static void main(String[] args) {
        System.out.println("The buyers pay at most " + BUYERS);
        System.out.println("The sellers want at least " + SELLERS);

        // Your program starts here
    }

    /** Step 1: how many buyers want a bike at this price? */
    static int demand(Money price) {
        return 0; // TODO
    }

    /** Step 1: how many sellers want to sell at this price? */
    static int supply(Money price) {
        return 0; // TODO
    }

    /** Step 2: the lowest whole price at which there are enough bikes for everybody who wants one. */
    static Money balance() {
        return null; // TODO
    }

    /** Step 2: if the buyers who want it the most get the bikes of the sellers who ask the least. */
    static Money mostGain() {
        return null; // TODO
    }
}
