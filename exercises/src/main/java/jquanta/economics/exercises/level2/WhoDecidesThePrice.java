package jquanta.economics.exercises.level2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;
import jquanta.common.charts.SimpleChart;
import jquanta.economics.markets.Demand;
import jquanta.economics.markets.Market;
import jquanta.economics.markets.Supply;
import jquanta.economics.money.Money;
import jquanta.economics.visuals.MarketWindow;

/** Solution of the exercise in exercises/docs/level-2/1_who_decides_the_price/who_decides_the_price.md. */
public class WhoDecidesThePrice {

    /** The most that each buyer wants to pay: €100, €95, and so on, down to €45. */
    static final List<Money> BUYERS = IntStream.range(0, 12).mapToObj(i -> Money.euros(100 - 5 * i)).toList();
    /** The least that each seller wants to have: €20, €25, and so on, up to €75. */
    static final List<Money> SELLERS = IntStream.range(0, 12).mapToObj(i -> Money.euros(20 + 5 * i)).toList();

    /** Nobody shouts a price above this. */
    static final Money HIGHEST_SHOUT = Money.euros(120);
    static final int SHOUTS = 2000;
    /** Extra: smart people don't shout a price that is so much worse than the average of yesterday. */
    static final Money WORSE = Money.euros(10);

    /**
     * One bike that was sold.
     *
     * @param buyer  the most that the buyer wanted to pay
     * @param seller the least that the seller wanted to have
     * @param price  what it really cost
     */
    record Trade(Money buyer, Money seller, Money price) {

        /** How much better off the two are together. */
        Money gain() {
            return buyer.minus(seller);
        }
    }

    public static void main(String[] args) {
        // Step 1
        for (int price : new int[] {30, 40, 50, 60, 70, 80, 90}) {
            System.out.printf("| €%d | %d | %d |%n", price, demand(Money.euros(price)), supply(Money.euros(price)));
        }

        // Step 2
        System.out.println("The balance: " + balance() + ", the most they can win: " + mostGain());

        // Steps 3 and 4
        Random random = new Random();
        print("In pairs", 20_000, () -> inPairs(random));
        print("Out loud", 20_000, () -> outLoud(random));
        chart(new Random(5)).show();

        // Step 5
        Money limit = Money.euros(40);
        System.out.println("At most €40: " + demand(limit) + " want a bike, " + supply(limit) + " are for sale");
        System.out.println("They win " + gainWithLimit(limit, true) + " if the right ones get them, and "
                + gainWithLimit(limit, false) + " if the wrong ones do");

        // Step 6
        MarketWindow window = new MarketWindow("Bikes", manyBikes());
        window.addPriceLimit();
        window.show();
        System.out.println("Many bikes: " + manyBikes().balance() + ", " + manyBikes().sold(manyBikes().balance()));
        Market moreBuyers = new Market(new Demand(Money.euros(120), 0.2), manyBikes().supply());
        System.out.println("Everybody wants to pay €20 more: " + moreBuyers.balance() + ", " + moreBuyers.sold(moreBuyers.balance()));
        Market fixed = new Market(new Demand(Money.euros(120), 0.2), new Supply(Money.euros(20), 0.02));
        Market fixedBefore = new Market(new Demand(Money.euros(100), 0.2), new Supply(Money.euros(20), 0.02));
        System.out.println("With hardly any more bikes: from " + fixedBefore.balance() + " to " + fixed.balance());
        Market tax = new Market(manyBikes().demand(), new Supply(Money.euros(40), 0.2));
        System.out.println("A tax of €20 for the seller: " + tax.balance() + ", " + tax.sold(tax.balance()));

        // Extra challenges
        for (Money most : BUYERS) {
            System.out.println("One boss asks " + most + ": " + profitOfBoss(most));
        }
        Money lowest = Money.euros(80);
        System.out.println("At least €80: " + demand(lowest) + " want a bike, " + supply(lowest) + " are for sale");
        System.out.println("Smart people, day 2: " + smartPeople(20_000, 2, random));
    }

    /** Step 1: how many buyers want a bike at this price? */
    static int demand(Money price) {
        int count = 0;
        for (Money most : BUYERS) {
            if (!price.isMoreThan(most)) {
                count++;
            }
        }
        return count;
    }

    /** Step 1: how many sellers want to sell at this price? */
    static int supply(Money price) {
        int count = 0;
        for (Money least : SELLERS) {
            if (!price.isLessThan(least)) {
                count++;
            }
        }
        return count;
    }

    /** Step 2: the lowest whole price at which there are enough bikes for everybody who wants one. */
    static Money balance() {
        Money price = Money.ZERO;
        while (demand(price) > supply(price)) {
            price = price.plus(Money.euros(1));
        }
        return price;
    }

    /** Step 2: if the buyers who want it the most get the bikes of the sellers who ask the least. */
    static Money mostGain() {
        Money gain = Money.ZERO;
        for (int i = 0; i < BUYERS.size(); i++) {
            Money extra = BUYERS.get(i).minus(SELLERS.get(i));
            if (extra.isMoreThan(Money.ZERO)) {
                gain = gain.plus(extra);
            }
        }
        return gain;
    }

    /** Step 3: everybody meets one person, and they split the difference if they can. */
    static List<Trade> inPairs(Random random) {
        List<Money> sellers = new ArrayList<>(SELLERS);
        Collections.shuffle(sellers, random);
        List<Trade> trades = new ArrayList<>();
        for (int i = 0; i < BUYERS.size(); i++) {
            Money buyer = BUYERS.get(i);
            Money seller = sellers.get(i);
            if (!buyer.isLessThan(seller)) {
                trades.add(new Trade(buyer, seller, buyer.plus(seller).times(0.5)));
            }
        }
        return trades;
    }

    /** Step 4: everybody shouts random prices, and everybody hears the best offers. */
    static List<Trade> outLoud(Random random) {
        return outLoud(random, null);
    }

    /**
     * The same, but people know the average price of yesterday. Nobody shouts a price that is more than €10 worse for them.
     *
     * @param yesterday null if they don't know it
     */
    static List<Trade> outLoud(Random random, Money yesterday) {
        List<Money> buyers = new ArrayList<>(BUYERS);
        List<Money> sellers = new ArrayList<>(SELLERS);
        List<Trade> trades = new ArrayList<>();
        // The best offers of this moment, and who made them
        Money bid = null;
        Money ask = null;
        Money bidder = null;
        Money asker = null;
        for (int shout = 0; shout < SHOUTS && !buyers.isEmpty() && !sellers.isEmpty(); shout++) {
            Money price = null;
            if (random.nextBoolean()) {
                Money buyer = buyers.get(random.nextInt(buyers.size()));
                Money most = yesterday == null ? buyer : lowest(buyer, yesterday.plus(WORSE));
                Money offer = between(Money.ZERO, most, random);
                if (ask != null && !offer.isLessThan(ask)) {
                    price = ask;
                    bidder = buyer;
                } else if (bid == null || offer.isMoreThan(bid)) {
                    bid = offer;
                    bidder = buyer;
                }
            } else {
                Money seller = sellers.get(random.nextInt(sellers.size()));
                Money least = yesterday == null ? seller : highest(seller, yesterday.minus(WORSE));
                Money offer = between(least, HIGHEST_SHOUT, random);
                if (bid != null && !offer.isMoreThan(bid)) {
                    price = bid;
                    asker = seller;
                } else if (ask == null || offer.isLessThan(ask)) {
                    ask = offer;
                    asker = seller;
                }
            }
            if (price != null) {
                trades.add(new Trade(bidder, asker, price));
                buyers.remove(bidder);
                sellers.remove(asker);
                bid = null;
                ask = null;
            }
        }
        return trades;
    }

    private static Money between(Money low, Money high, Random random) {
        return low.plus(high.minus(low).times(random.nextDouble()));
    }

    /** What happens on an average day: the number of bikes, the price, how far prices are apart, and how much they win together. */
    record Average(double trades, double price, double spread, double gain) {
    }

    static Average average(int days, java.util.function.Supplier<List<Trade>> day) {
        double trades = 0;
        double sum = 0;
        double squares = 0;
        double gain = 0;
        for (int i = 0; i < days; i++) {
            for (Trade trade : day.get()) {
                trades++;
                sum += trade.price().amount();
                squares += trade.price().amount() * trade.price().amount();
                gain += trade.gain().amount();
            }
        }
        double mean = sum / trades;
        return new Average(trades / days, mean, Math.sqrt(squares / trades - mean * mean), gain / days);
    }

    private static void print(String name, int days, java.util.function.Supplier<List<Trade>> day) {
        Average average = average(days, day);
        System.out.printf("%s: %.1f bikes, average price €%.2f, spread €%.2f, gain €%.0f (%.0f%%)%n", name, average.trades(),
                average.price(), average.spread(), average.gain(), 100 * average.gain() / mostGain().amount());
    }

    /** Step 4: the prices of one day, one after another. */
    static SimpleChart chart(Random random) {
        SimpleChart chart = new SimpleChart("One day at the market");
        chart.setXAxis("Bike");
        chart.setYAxis("Price in euros");
        List<Trade> trades = outLoud(random);
        for (int i = 0; i < trades.size(); i++) {
            chart.addPoint("Price", i + 1, trades.get(i).price().amount());
            chart.addPoint("Balance", i + 1, balance().amount());
        }
        return chart;
    }

    /** Step 5: what they win together if a law says that a bike may not cost more than this. */
    static Money gainWithLimit(Money limit, boolean rightOnes) {
        List<Money> willing = new ArrayList<>(BUYERS.stream().filter(most -> !limit.isMoreThan(most)).toList());
        if (!rightOnes) {
            Collections.reverse(willing);
        }
        Money gain = Money.ZERO;
        for (int i = 0; i < supply(limit); i++) {
            gain = gain.plus(willing.get(i)).minus(SELLERS.get(i));
        }
        return gain;
    }

    /** Step 6: the same market as two straight lines. */
    static Market manyBikes() {
        return new Market(new Demand(Money.euros(100), 0.2), new Supply(Money.euros(20), 0.2));
    }

    private static Money lowest(Money one, Money other) {
        return one.isLessThan(other) ? one : other;
    }

    private static Money highest(Money one, Money other) {
        return one.isMoreThan(other) ? one : other;
    }

    /** Extra: what one shop earns with all bikes, if it asks one price. It sells the bikes that cost the least first. */
    static Money profitOfBoss(Money price) {
        Money profit = Money.ZERO;
        for (int i = 0; i < demand(price); i++) {
            profit = profit.plus(price).minus(SELLERS.get(i));
        }
        return profit;
    }

    static Money averagePrice(List<Trade> trades) {
        Money sum = Money.ZERO;
        for (Trade trade : trades) {
            sum = sum.plus(trade.price());
        }
        return sum.times(1.0 / trades.size());
    }

    /** Extra: an average day if everybody knows the average price of the day before. */
    static Average smartPeople(int times, int day, Random random) {
        return average(times, () -> {
            List<Trade> trades = outLoud(random);
            for (int i = 2; i <= day; i++) {
                trades = outLoud(random, averagePrice(trades));
            }
            return trades;
        });
    }
}
