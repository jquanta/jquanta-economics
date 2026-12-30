package jquanta.economics.exercises.level3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import jquanta.common.Probability;
import jquanta.common.charts.SimpleChart;
import jquanta.economics.games.Payoff;
import jquanta.economics.games.PayoffMatrix;
import jquanta.economics.visuals.PayoffWindow;

/** Solution of the exercise in exercises/docs/level-3/1_smart_and_everybody_loses/smart_and_everybody_loses.md. */
public class SmartAndEverybodyLoses {

    /** Two ice cream stands next to each other: what does each of them earn in a day, in euros? */
    static final PayoffMatrix STANDS = PayoffMatrix.symmetric(List.of("High price", "Low price"), new double[][] {{300, 100}, {400, 200}});
    /** Extra: the same stands with a third price. You earn the most if you are one step cheaper than the other. */
    static final PayoffMatrix THREE_PRICES = PayoffMatrix.symmetric(List.of("€3.00", "€2.75", "€2.50"),
            new double[][] {{300, 150, 100}, {420, 250, 150}, {400, 300, 200}});
    static final PayoffMatrix ROAD = PayoffMatrix.symmetric(List.of("Left", "Right"), new double[][] {{1, 0}, {0, 1}});
    static final PayoffMatrix HANDS = PayoffMatrix.symmetric(List.of("Rock", "Paper", "Scissors"),
            new double[][] {{0, -1, 1}, {1, 0, -1}, {-1, 1, 0}});

    /** One net catches 120 kg of fish in a season, minus 1 kg for every net in the lake. */
    static final int LAKE = 120;

    /** Extra: there is room for so many kilograms of fish in a lake that lives. */
    static final double ROOM = 8000;

    /** A pair of choices. */
    record Place(int row, int column) {
    }

    public static void main(String[] args) {
        // Steps 1 and 2
        System.out.println("The stands: " + stable(STANDS));
        System.out.println("The road: " + stable(ROAD) + ", rock paper scissors: " + stable(HANDS));
        new PayoffWindow("Two ice cream stands", STANDS).show();

        // Step 3
        int games = 1_000_000;
        int[] counts = countStable(games, new Random());
        for (int i = 0; i < 3; i++) {
            System.out.println(i + " stable places: " + Probability.of(counts[i], games));
        }

        // Step 4
        for (int nets : new int[] {30, 50, 60, 70, 100}) {
            System.out.println(nets + " nets: " + nets * perNet(nets) + " kg");
        }
        int[] fair = {12, 12, 12, 12, 12};
        System.out.println("Everybody 12: " + fish(fair, 0) + " kg each");
        int best = bestAnswer(fair, 0, 0);
        int[] one = {best, 12, 12, 12, 12};
        System.out.println("The best for one: " + best + " nets, " + fish(one, 0) + " kg, and the others " + fish(one, 1) + " kg");

        // Step 5
        for (int fishers : new int[] {1, 2, 3, 5, 11}) {
            int[] nets = untilNobodyChanges(fishers, 0);
            int all = Arrays.stream(nets).sum();
            System.out.printf("| %d | %d | %d | %d kg | %.0f%% |%n", fishers, nets[0], all, all * perNet(all), all * perNet(all) / 36.0);
        }
        chart().show();

        // Step 6
        for (int fee : new int[] {0, 12, 24, 36, 48, 60}) {
            int[] nets = untilNobodyChanges(5, fee);
            int all = Arrays.stream(nets).sum();
            System.out.println("Fee " + fee + " kg for each net: " + Arrays.toString(nets) + ", " + all * perNet(all) + " kg from the lake, "
                    + (fish(nets, 0) - fee * nets[0]) + " kg left for each, and " + fee * all / 5 + " kg back");
        }

        // Extra challenges
        System.out.println("Three prices: " + stable(THREE_PRICES));
        for (int nets : new int[] {40, 60, 100}) {
            List<Double> years = livingLake(nets, 100);
            System.out.printf("%d nets in a lake that lives: %.0f kg in year 1, %.0f in year 10, %.0f in year 50%n",
                    nets, years.get(0), years.get(9), years.get(49));
        }
    }

    /** Step 1: which row is the best for the first player, if the second one chooses this column? */
    static int bestRow(PayoffMatrix game, int column) {
        int best = 0;
        for (int row = 1; row < game.rows().size(); row++) {
            if (game.at(row, column).first() > game.at(best, column).first()) {
                best = row;
            }
        }
        return best;
    }

    /** Step 2: the places where nobody can do better by changing only their own choice. */
    static List<Place> stable(PayoffMatrix game) {
        List<Place> places = new ArrayList<>();
        for (int row = 0; row < game.rows().size(); row++) {
            for (int column = 0; column < game.columns().size(); column++) {
                if (isStable(game, row, column)) {
                    places.add(new Place(row, column));
                }
            }
        }
        return places;
    }

    private static boolean isStable(PayoffMatrix game, int row, int column) {
        Payoff now = game.at(row, column);
        for (int other = 0; other < game.rows().size(); other++) {
            if (game.at(other, column).first() > now.first()) {
                return false;
            }
        }
        for (int other = 0; other < game.columns().size(); other++) {
            if (game.at(row, other).second() > now.second()) {
                return false;
            }
        }
        return true;
    }

    /** Step 3: how many games of two choices with random numbers have 0, 1 or 2 stable places? */
    static int[] countStable(int games, Random random) {
        int[] counts = new int[3];
        List<String> choices = List.of("A", "B");
        for (int i = 0; i < games; i++) {
            Payoff[][] payoffs = new Payoff[2][2];
            for (Payoff[] row : payoffs) {
                for (int column = 0; column < 2; column++) {
                    row[column] = new Payoff(random.nextDouble(), random.nextDouble());
                }
            }
            counts[stable(new PayoffMatrix(choices, choices, payoffs)).size()]++;
        }
        return counts;
    }

    /** Step 4: how many kilograms each net catches, if there are so many in the lake. */
    static int perNet(int allNets) {
        return Math.max(0, LAKE - allNets);
    }

    /** Step 4: what this fisher catches. */
    static int fish(int[] nets, int fisher) {
        return nets[fisher] * perNet(Arrays.stream(nets).sum());
    }

    /** Step 4: the best number of nets for this fisher, if all others stay the same. Every net may cost a fee, in kilograms. */
    static int bestAnswer(int[] nets, int fisher, int fee) {
        int others = Arrays.stream(nets).sum() - nets[fisher];
        int best = 0;
        int most = 0;
        for (int mine = 1; mine <= LAKE; mine++) {
            int left = mine * (perNet(others + mine) - fee);
            if (left > most) {
                most = left;
                best = mine;
            }
        }
        return best;
    }

    /** Step 5: one after another, every fisher takes the best number of nets, until nobody wants to change. */
    static int[] untilNobodyChanges(int fishers, int fee) {
        int[] nets = new int[fishers];
        Arrays.fill(nets, (LAKE - fee) / 2 / fishers);
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int fisher = 0; fisher < fishers; fisher++) {
                int best = bestAnswer(nets, fisher, fee);
                // One net more or less, so that they come closer slowly, just like people
                int step = Integer.signum(best - nets[fisher]);
                nets[fisher] += step;
                changed |= step != 0;
            }
        }
        return nets;
    }

    /** Step 5: the fish of all fishers together. */
    static SimpleChart chart() {
        SimpleChart chart = new SimpleChart("A lake that is for everybody");
        chart.setXAxis("Number of fishers");
        chart.setYAxis("All fish together (kg)");
        for (int fishers = 1; fishers <= 20; fishers++) {
            // The same as untilNobodyChanges, but also with a part of a net
            double all = LAKE * fishers / (fishers + 1.0);
            chart.addPoint("If they agree", fishers, 3600);
            chart.addPoint("Everybody for themselves", fishers, all * (LAKE - all));
        }
        return chart;
    }

    /**
     * Extra: the catch in every year, in kg. Each net catches 0.5% of the fish. After that, the fish that are left have young: they
     * become half as much again if the lake is almost empty, and nothing is added if it is full.
     */
    static List<Double> livingLake(int nets, int years) {
        List<Double> catches = new ArrayList<>();
        double fish = ROOM;
        for (int year = 1; year <= years; year++) {
            double caught = Math.min(1, 0.005 * nets) * fish;
            double left = fish - caught;
            catches.add(caught);
            fish = left + 0.5 * left * (1 - left / ROOM);
        }
        return catches;
    }
}
