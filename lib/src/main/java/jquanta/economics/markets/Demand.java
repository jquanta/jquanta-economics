package jquanta.economics.markets;

import jquanta.economics.money.Money;

/// How much people want to buy at every price, as a straight line. If the price goes up, they buy less.
///
/// ```
/// Demand demand = new Demand(Money.euros(20), 5);
/// double sold = demand.at(Money.euros(12));    // 40: five for every euro below 20
/// ```
///
/// @param highestPrice at this price, and above it, nobody buys anything
/// @param perEuro      how many more people buy for every euro that the price goes down
public record Demand(Money highestPrice, double perEuro) {

    /// @throws IllegalArgumentException if perEuro is not more than zero
    public Demand {
        if (!(perEuro > 0) || !Double.isFinite(perEuro)) {
            throw new IllegalArgumentException("A lower price should bring more buyers, not " + perEuro);
        }
    }

    /// How much people want to buy at this price.
    public double at(Money price) {
        return Math.max(0, highestPrice.minus(price).amount() * perEuro);
    }

    /// The price at which people buy exactly this much. It is never less than zero.
    public Money priceFor(double quantity) {
        double price = highestPrice.amount() - Math.max(0, quantity) / perEuro;
        return Money.of(Math.max(0, price), highestPrice.currency());
    }
}
