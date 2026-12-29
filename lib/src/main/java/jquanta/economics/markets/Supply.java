package jquanta.economics.markets;

import jquanta.economics.money.Money;

/// How much people want to make and sell at every price, as a straight line. If the price goes up, they sell more.
///
/// @param lowestPrice at this price, and below it, nobody sells anything
/// @param perEuro     how much more they sell for every euro that the price goes up
public record Supply(Money lowestPrice, double perEuro) {

    /// @throws IllegalArgumentException if perEuro is not more than zero
    public Supply {
        if (!(perEuro > 0) || !Double.isFinite(perEuro)) {
            throw new IllegalArgumentException("A higher price should bring more sellers, not " + perEuro);
        }
    }

    /// How much people want to sell at this price.
    public double at(Money price) {
        return Math.max(0, price.minus(lowestPrice).amount() * perEuro);
    }
}
