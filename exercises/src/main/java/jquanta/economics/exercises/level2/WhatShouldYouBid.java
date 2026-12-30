package jquanta.economics.exercises.level2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.UnaryOperator;
import jquanta.common.charts.SimpleChart;
import jquanta.economics.auctions.Auction;
import jquanta.economics.auctions.Bid;
import jquanta.economics.auctions.Sale;
import jquanta.economics.money.Money;

/** Solution of the exercise in exercises/docs/level-2/2_what_should_you_bid/what_should_you_bid.md. */
public class WhatShouldYouBid {

    /** For you, the guitar is worth this much. */
    static final Money WORTH = Money.euros(60);
    /** For somebody else, it's worth something between nothing and this. */
    static final Money MOST = Money.euros(100);
    static final String ME = "Me";

    public static void main(String[] args) {
        Random random = new Random();
        int auctions = 1_000_000;

        // Steps 1 and 2
        for (Auction auction : new Auction[] {Auction.SECOND_PRICE, Auction.FIRST_PRICE}) {
            for (int euros = 20; euros <= 90; euros += 10) {
                System.out.printf("%s, bid €%d: %s on average%n", auction, euros,
                        averageProfit(auction, Money.euros(euros), 2, worth -> worth, auctions, random));
            }
        }
        chart(200_000, random).show();

        // Step 3
        for (int others : new int[] {1, 2, 4, 9}) {
            System.out.println(others + " others: bid " + bestBid(others));
        }

        // Step 4
        for (int bidders : new int[] {2, 3, 5, 10}) {
            System.out.println(bidders + " bidders: second price " + averagePrice(Auction.SECOND_PRICE, bidders, worth -> worth, auctions, random)
                    + ", first price " + averagePrice(Auction.FIRST_PRICE, bidders, lower(bidders), auctions, random)
                    + ", and if everybody is honest " + averagePrice(Auction.FIRST_PRICE, bidders, worth -> worth, auctions, random));
        }
        System.out.println("Me, first price, €40, against others who bid lower too: "
                + averageProfit(Auction.FIRST_PRICE, Money.euros(40), 2, lower(3), auctions, random));

        // Step 5
        for (int bidders : new int[] {1, 2, 5, 10, 30}) {
            System.out.println("The jar, " + bidders + " bidders: the winner pays " + averagePriceOfJar(bidders, auctions / 4, random));
        }

        // Extra challenges
        for (int bidders : new int[] {1, 2, 10}) {
            System.out.println("At least €50, " + bidders + " bidders: "
                    + averagePriceFrom(Money.euros(50), bidders, auctions, random));
        }
        for (int bidders : new int[] {5, 30}) {
            System.out.println("Take off, with " + bidders + " bidders: "
                    + averagePriceOfJar(bidders, auctions / 4, random).minus(Money.euros(80)));
        }
        System.out.println("Everybody pays. The clever bid: " + everybodyPays(WORTH));
        for (double bid : new double[] {0, 5, 10, 14.40, 20, 30, 60}) {
            System.out.println("Everybody pays, bid " + bid + ": "
                    + profitIfEverybodyPays(Money.euros(bid), WhatShouldYouBid::everybodyPays, auctions, random)
                    + ", and if the others are honest "
                    + profitIfEverybodyPays(Money.euros(bid), worth -> worth, auctions, random));
        }
    }

    /** What the guitar is worth for somebody else. */
    static Money randomWorth(Random random) {
        return MOST.times(random.nextDouble());
    }

    /** Step 1: what I win. If somebody else gets the guitar, that's nothing. */
    static Money profit(Sale sale) {
        return sale.winner().equals(ME) ? WORTH.minus(sale.price()) : Money.ZERO;
    }

    /** Step 1: what I win on average with this bid, if I do it many times. The others bid what the guitar is worth for them. */
    static Money averageProfit(Auction auction, Money bid, int others, int auctions, Random random) {
        return averageProfit(auction, bid, others, worth -> worth, auctions, random);
    }

    /** Step 3: the same, but now the others bid what their plan says. */
    static Money averageProfit(Auction auction, Money bid, int others, UnaryOperator<Money> plan, int auctions, Random random) {
        double total = 0;
        for (int i = 0; i < auctions; i++) {
            List<Bid> bids = new ArrayList<>();
            bids.add(new Bid(ME, bid));
            for (int other = 1; other <= others; other++) {
                bids.add(new Bid("Player " + other, plan.apply(randomWorth(random))));
            }
            total += profit(auction.sell(bids)).amount();
        }
        return Money.euros(total / auctions);
    }

    /** Step 2: both auctions in one chart. */
    static SimpleChart chart(int auctions, Random random) {
        SimpleChart chart = new SimpleChart("The guitar is worth €60 for you");
        chart.setXAxis("Your bid in euros");
        chart.setYAxis("What you win on average in euros");
        for (int euros = 0; euros <= 100; euros += 2) {
            Money bid = Money.euros(euros);
            chart.addPoint("You pay the second bid", euros, averageProfit(Auction.SECOND_PRICE, bid, 2, w -> w, auctions, random).amount());
            chart.addPoint("You pay your own bid", euros, averageProfit(Auction.FIRST_PRICE, bid, 2, w -> w, auctions, random).amount());
        }
        return chart;
    }

    /** Step 3: the chance to win with a bid is (bid / 100) to the power of the number of others. Which whole bid is the best? */
    static Money bestBid(int others) {
        Money best = Money.ZERO;
        double most = 0;
        for (int euros = 0; euros <= WORTH.amount(); euros++) {
            double profit = (WORTH.amount() - euros) * Math.pow(euros / MOST.amount(), others);
            if (profit > most) {
                most = profit;
                best = Money.euros(euros);
            }
        }
        return best;
    }

    /** Step 4: the clever plan if you pay your own bid. With 3 bidders, you bid 2/3 of what it's worth. */
    static UnaryOperator<Money> lower(int bidders) {
        return worth -> worth.times((bidders - 1.0) / bidders);
    }

    /** Step 4: what the seller gets on average, if everybody has the same plan. */
    static Money averagePrice(Auction auction, int bidders, UnaryOperator<Money> plan, int auctions, Random random) {
        double total = 0;
        for (int i = 0; i < auctions; i++) {
            List<Bid> bids = new ArrayList<>();
            for (int bidder = 1; bidder <= bidders; bidder++) {
                bids.add(new Bid("Player " + bidder, plan.apply(randomWorth(random))));
            }
            total += auction.sell(bids).price().amount();
        }
        return Money.euros(total / auctions);
    }

    /** Step 5: a jar with €80. Everybody guesses, is wrong by about €20, and bids the guess. */
    static Money averagePriceOfJar(int bidders, int auctions, Random random) {
        double total = 0;
        for (int i = 0; i < auctions; i++) {
            List<Bid> bids = new ArrayList<>();
            for (int bidder = 1; bidder <= bidders; bidder++) {
                double guess = Math.max(0, 80 + 20 * random.nextGaussian());
                bids.add(new Bid("Player " + bidder, Money.euros(guess)));
            }
            total += Auction.FIRST_PRICE.sell(bids).price().amount();
        }
        return Money.euros(total / auctions);
    }

    /** Extra: what the seller gets on average with a lowest price. That works like a bid of the seller. */
    static Money averagePriceFrom(Money lowest, int bidders, int auctions, Random random) {
        double total = 0;
        for (int i = 0; i < auctions; i++) {
            List<Bid> bids = new ArrayList<>();
            // The seller also makes a bid. If that wins, nothing is sold
            bids.add(new Bid("Seller", lowest));
            for (int bidder = 1; bidder <= bidders; bidder++) {
                bids.add(new Bid("Player " + bidder, randomWorth(random)));
            }
            Sale sale = Auction.SECOND_PRICE.sell(bids);
            total += sale.winner().equals("Seller") ? 0 : sale.price().amount();
        }
        return Money.euros(total / auctions);
    }

    /** Extra: the clever plan for three bidders if everybody must pay, also those who lose. */
    static Money everybodyPays(Money worth) {
        return worth.times(2.0 / 3 * Math.pow(worth.dividedBy(MOST), 2));
    }

    /** Extra: what I win on average against two others, if everybody must pay their own bid. */
    static Money profitIfEverybodyPays(Money bid, UnaryOperator<Money> plan, int auctions, Random random) {
        int wins = 0;
        for (int i = 0; i < auctions; i++) {
            Money one = plan.apply(randomWorth(random));
            Money two = plan.apply(randomWorth(random));
            if (bid.isMoreThan(one) && bid.isMoreThan(two)) {
                wins++;
            }
        }
        return Money.euros(WORTH.amount() * wins / auctions - bid.amount());
    }
}
