package jquanta.economics.auctions;

import jquanta.economics.money.Money;

/// What somebody offers in an auction.
///
/// @param bidder who offers it
/// @param amount how much
public record Bid(String bidder, Money amount) {

    /// @throws IllegalArgumentException if the amount is less than zero
    public Bid {
        if (amount.cents() < 0) {
            throw new IllegalArgumentException(bidder + " can't bid less than nothing: " + amount);
        }
    }
}
