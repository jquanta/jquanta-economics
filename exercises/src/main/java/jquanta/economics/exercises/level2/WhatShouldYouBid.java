package jquanta.economics.exercises.level2;

import java.util.List;
import java.util.Random;
import jquanta.economics.auctions.Auction;
import jquanta.economics.auctions.Bid;
import jquanta.economics.auctions.Sale;
import jquanta.economics.money.Money;

/**
 * Exercise: what should you bid in an auction with secret bids?
 *
 * The assignment is in exercises/docs/level-2/2_what_should_you_bid. Every method below that says TODO is yours to finish.
 */
public class WhatShouldYouBid {

    /** For you, the guitar is worth this much. */
    static final Money WORTH = Money.euros(60);
    /** For somebody else, it's worth something between nothing and this. */
    static final Money MOST = Money.euros(100);
    static final String ME = "Me";

    public static void main(String[] args) {
        List<Bid> bids = List.of(new Bid(ME, Money.euros(60)), new Bid("Player 1", Money.euros(45)));
        System.out.println(Auction.FIRST_PRICE.sell(bids));
        System.out.println(Auction.SECOND_PRICE.sell(bids));

        // Your program starts here
    }

    /** What the guitar is worth for somebody else. Ready for you. */
    static Money randomWorth(Random random) {
        return MOST.times(random.nextDouble());
    }

    /** Step 1: what I win. If somebody else gets the guitar, that's nothing. */
    static Money profit(Sale sale) {
        return null; // TODO
    }

    /** Step 1: what I win on average with this bid, if I do it many times. The others bid what the guitar is worth for them. */
    static Money averageProfit(Auction auction, Money bid, int others, int auctions, Random random) {
        return null; // TODO
    }
}
