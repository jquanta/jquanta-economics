package jquanta.economics.markets;

import jquanta.economics.money.Money;

/// Buyers and sellers of the same thing.
///
/// ```
/// Market market = new Market(new Demand(Money.euros(20), 5), new Supply(Money.euros(5), 10));
/// Money price = market.balance();    // €10.00: here, both want 50
/// ```
///
/// @param demand what the buyers want
/// @param supply what the sellers want
public record Market(Demand demand, Supply supply) {

    /// The price at which people want to buy as much as others want to sell. Economists call it the equilibrium. If even the
    /// first seller asks more than any buyer pays, nothing is sold, and this is the price at which the lines would meet.
    public Money balance() {
        double buyers = demand.perEuro();
        double sellers = supply.perEuro();
        double price = (demand.highestPrice().amount() * buyers + supply.lowestPrice().amount() * sellers) / (buyers + sellers);
        return Money.of(price, demand.highestPrice().currency());
    }

    /// How much is really sold at this price. Somebody has to buy it and somebody has to sell it, so it's the smaller one of both.
    public double sold(Money price) {
        return Math.min(demand.at(price), supply.at(price));
    }

    /// How much too little there is at this price. Less than zero means that there is too much.
    public double shortage(Money price) {
        return demand.at(price) - supply.at(price);
    }
}
