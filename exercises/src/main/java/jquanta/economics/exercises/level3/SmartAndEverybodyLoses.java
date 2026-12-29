package jquanta.economics.exercises.level3;

import java.util.List;
import jquanta.economics.games.PayoffMatrix;

/**
 * Exercise: how can it be that everybody makes the best choice, and everybody loses?
 *
 * The assignment is in exercises/docs/level-3/1_smart_and_everybody_loses.
 */
public class SmartAndEverybodyLoses {

    /** Two ice cream stands next to each other: what does each of them earn in a day, in euros? */
    static final PayoffMatrix STANDS = PayoffMatrix.symmetric(List.of("High price", "Low price"), new double[][] {{300, 100}, {400, 200}});

    public static void main(String[] args) {
        System.out.println("Both ask a high price: " + STANDS.at(0, 0));

        // Your program starts here
    }
}
