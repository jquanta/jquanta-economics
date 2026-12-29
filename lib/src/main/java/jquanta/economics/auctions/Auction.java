package jquanta.economics.auctions;

import java.util.Comparator;
import java.util.List;
import jquanta.economics.money.Currency;
import jquanta.economics.money.Money;

/// Two kinds of auctions with secret bids. In both, everybody writes down one bid, and the highest one wins. Only the price is
/// different.
///
/// ```
/// Sale sale = Auction.SECOND_PRICE.sell(List.of(new Bid("Ada", Money.euros(60)), new Bid("Bo", Money.euros(45))));
/// // Ada wins, and pays €45.00
/// ```
///
/// If two people bid the same, the first one in the list wins.
public enum Auction {

    /// The winner pays their own bid. A Dutch auction, in which the price goes down until somebody shouts, is the same game.
    FIRST_PRICE,

    /// The winner pays the bid of the runner-up. It is also called a Vickrey auction. If there is only one bid, it is for free.
    SECOND_PRICE;

    /// Finds the winner and the price.
    ///
    /// @throws IllegalArgumentException if nobody bids
    public Sale sell(List<Bid> bids) {
        if (bids.isEmpty()) {
            throw new IllegalArgumentException("Nobody made a bid");
        }
        // This keeps the order of equal bids
        List<Bid> sorted = bids.stream().sorted(Comparator.comparing(Bid::amount).reversed()).toList();
        Bid highest = sorted.getFirst();
        Currency currency = highest.amount().currency();
        Money price = switch (this) {
            case FIRST_PRICE -> highest.amount();
            case SECOND_PRICE -> sorted.size() == 1 ? new Money(0, currency) : sorted.get(1).amount();
        };
        return new Sale(highest.bidder(), price);
    }
}
