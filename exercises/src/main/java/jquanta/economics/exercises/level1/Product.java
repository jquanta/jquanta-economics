package jquanta.economics.exercises.level1;

import java.util.List;
import jquanta.economics.money.Money;

/**
 * Something from the supermarket, with its average price in the Netherlands in 1970 and in 2018. CBS changed the prices of 1970
 * from guilders to euros.
 *
 * @param name   what it is, and how much of it
 * @param in1970 the price in 1970
 * @param in2018 the price in 2018
 */
public record Product(String name, Money in1970, Money in2018) {

    /** Eggs were sold for each egg in 1970, and coffee in packs of 500 grams. Here, they are for 10 eggs and 1 kg. */
    public static final List<Product> ALL = List.of(
            new Product("Potatoes, 1 kg", Money.euros(0.21), Money.euros(1.33)),
            new Product("Cheese, 1 kg", Money.euros(2.68), Money.euros(10.98)),
            new Product("Bread, a loaf", Money.euros(0.36), Money.euros(1.16)),
            new Product("Milk, 1 liter", Money.euros(0.29), Money.euros(0.90)),
            new Product("Eggs, 10", Money.euros(0.80), Money.euros(2.47)),
            new Product("Beer, 1 liter", Money.euros(0.54), Money.euros(1.48)),
            new Product("Butter, 250 g", Money.euros(0.83), Money.euros(2.04)),
            new Product("Rice, 1 kg", Money.euros(0.83), Money.euros(2.02)),
            new Product("Coffee, 1 kg", Money.euros(3.96), Money.euros(8.73)),
            new Product("Pork, 1 kg", Money.euros(4.52), Money.euros(7.26)),
            new Product("Sugar, 1 kg", Money.euros(0.52), Money.euros(0.68)));
}
