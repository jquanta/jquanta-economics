package jquanta.economics.exercises.level3;

import static jquanta.economics.games.Move.COOPERATE;
import static jquanta.economics.games.Move.DEFECT;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import jquanta.common.Probability;
import jquanta.common.charts.GridAnimation;
import jquanta.economics.games.Match;
import jquanta.economics.games.Move;
import jquanta.economics.games.Strategy;
import jquanta.economics.visuals.BarRace;

/** Solution of the exercise in exercises/docs/level-3/2_is_it_smart_to_be_nice/is_it_smart_to_be_nice.md. */
public class IsItSmartToBeNice {

    static final int ROUNDS = 200;
    static final Probability NEVER = new Probability(0);

    public static void main(String[] args) {
        Random random = new Random();
        Map<String, Strategy> all = strategies(random);

        // Step 2
        Match match = Match.play(all.get("Tit for tat"), all.get("Always defect"), ROUNDS);
        System.out.println("Tit for tat " + match.firstPoints() + ", always defect " + match.secondPoints());

        // Steps 3 and 4
        print("Everybody", tournament(all, NEVER, 200, random));
        print("Everybody, with mistakes", tournament(all, new Probability(0.05), 200, random));
        print("Without the grudger and the copycats", tournament(only(all, "Always cooperate", "Always defect", "Random"), NEVER, 200, random));
        System.out.println("Two copycats, 5% mistakes: " + average(all.get("Tit for tat"), all.get("Tit for tat"), new Probability(0.05), random));
        System.out.println("Two forgivers, 5% mistakes: " + average(all.get("Forgiver"), all.get("Forgiver"), new Probability(0.05), random));

        // Step 5
        Map<String, List<Double>> history = evolve(all, 60, NEVER, random);
        history.forEach((name, shares) -> System.out.printf("%s: %.1f%% after 5, %.1f%% after 10, %.1f%% after 20, %.1f%% after 60%n", name,
                100 * shares.get(5), 100 * shares.get(10), 100 * shares.get(20), 100 * shares.get(60)));
        race(history).show();
        evolve(all, 200, new Probability(0.05), random).forEach((name, shares) ->
                System.out.printf("With mistakes, %s: %.1f%% after 20, %.1f%% after 200%n", name, 100 * shares.get(20), 100 * shares.get(200)));

        // Step 6
        grid(1.85).show();
        for (double temptation : new double[] {1.1, 1.3, 1.55, 1.7, 1.85, 2.1}) {
            System.out.printf("Temptation %.2f: %.0f%% cooperate after 100 steps, %.0f%% after 200%n", temptation,
                    100 * cooperating(temptation, 100), 100 * cooperating(temptation, 200));
        }

        // Extra challenges
        Map<String, Strategy> seven = new LinkedHashMap<>(all);
        seven.put("Sneaky grudger", lastRound(all.get("Grudger")));
        print("With a grudger that defects in the last round", tournament(seven, NEVER, 200, random));
        Match sneaky = Match.play(seven.get("Sneaky grudger"), seven.get("Sneaky grudger"), ROUNDS);
        System.out.println("Two sneaky grudgers: " + sneaky.firstPoints() + " points each");
        Map<String, Strategy> two = only(all, "Always defect", "Tit for tat");
        for (double nice : new double[] {0.002, 0.003, 0.05}) {
            System.out.printf("%.1f%% tit for tat: %.1f%% after 5000 generations%n", 100 * nice,
                    100 * evolve(two, new double[] {1 - nice, nice}, 5000, NEVER, random).get("Tit for tat").getLast());
        }
        System.out.printf("A town that starts by chance: %.0f%% cooperate%n", 100 * cooperating(byChance(random), 1.85, 200));
    }

    /** Step 1: six plans. */
    static Map<String, Strategy> strategies(Random random) {
        Map<String, Strategy> all = new LinkedHashMap<>();
        all.put("Always cooperate", (mine, theirs) -> COOPERATE);
        all.put("Always defect", (mine, theirs) -> DEFECT);
        all.put("Random", (mine, theirs) -> random.nextBoolean() ? COOPERATE : DEFECT);
        all.put("Tit for tat", (mine, theirs) -> theirs.isEmpty() ? COOPERATE : theirs.getLast());
        all.put("Grudger", IsItSmartToBeNice::grudger);
        all.put("Forgiver", (mine, theirs) -> theirs.isEmpty() || theirs.getLast() == COOPERATE || random.nextInt(3) == 0 ? COOPERATE : DEFECT);
        return all;
    }

    /** Never forgets. If I defected before, I was angry already, so I don't have to look through the whole list. */
    private static Move grudger(List<Move> mine, List<Move> theirs) {
        if (theirs.isEmpty()) {
            return COOPERATE;
        }
        return theirs.getLast() == DEFECT || mine.getLast() == DEFECT ? DEFECT : COOPERATE;
    }

    static Map<String, Strategy> only(Map<String, Strategy> all, String... names) {
        Map<String, Strategy> some = new LinkedHashMap<>();
        for (String name : names) {
            some.put(name, all.get(name));
        }
        return some;
    }

    /** Points for each round, for the first player. */
    static double average(Strategy first, Strategy second, Probability mistake, Random random) {
        double points = 0;
        int matches = 200;
        for (int i = 0; i < matches; i++) {
            points += Match.play(first, second, ROUNDS, mistake, random).firstPoints();
        }
        return points / matches / ROUNDS;
    }

    /** Step 3: everybody plays everybody, also a copy of themselves. The points for each round, on average. */
    static Map<String, Double> tournament(Map<String, Strategy> players, Probability mistake, int times, Random random) {
        Map<String, Double> points = new LinkedHashMap<>();
        players.forEach((name, player) -> {
            double sum = 0;
            for (Strategy other : players.values()) {
                for (int i = 0; i < times; i++) {
                    sum += Match.play(player, other, ROUNDS, mistake, random).firstPoints();
                }
            }
            points.put(name, sum / times / players.size() / ROUNDS);
        });
        return points;
    }

    private static void print(String title, Map<String, Double> points) {
        System.out.println(title);
        points.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach(entry -> System.out.printf("| %s | %.2f |%n", entry.getKey(), entry.getValue()));
    }

    /** Step 5: a plan that gets more points than the average is copied, and a plan that gets fewer disappears. */
    static Map<String, List<Double>> evolve(Map<String, Strategy> players, int generations, Probability mistake, Random random) {
        double[] same = new double[players.size()];
        java.util.Arrays.fill(same, 1.0 / same.length);
        return evolve(players, same, generations, mistake, random);
    }

    /** The same, if you choose how many people have each plan at the start. */
    static Map<String, List<Double>> evolve(Map<String, Strategy> players, double[] start, int generations, Probability mistake,
            Random random) {
        List<String> names = List.copyOf(players.keySet());
        int size = names.size();
        double[][] points = new double[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                points[i][j] = average(players.get(names.get(i)), players.get(names.get(j)), mistake, random);
            }
        }
        double[] shares = start.clone();
        Map<String, List<Double>> history = new LinkedHashMap<>();
        names.forEach(name -> history.put(name, new ArrayList<>()));
        for (int generation = 0; generation <= generations; generation++) {
            double[] mine = new double[size];
            double average = 0;
            for (int i = 0; i < size; i++) {
                history.get(names.get(i)).add(shares[i]);
                for (int j = 0; j < size; j++) {
                    mine[i] += shares[j] * points[i][j];
                }
                average += shares[i] * mine[i];
            }
            for (int i = 0; i < size; i++) {
                shares[i] *= mine[i] / average;
            }
        }
        return history;
    }

    static BarRace race(Map<String, List<Double>> history) {
        BarRace race = new BarRace("Who is copied the most?", "Generation", "");
        history.forEach((name, shares) -> {
            for (int generation = 0; generation < shares.size(); generation++) {
                race.addPoint(name, generation, 1000 * shares.get(generation));
            }
        });
        return race;
    }

    /** Step 6: a town of 99 by 99 people who only play with their neighbors. One of them defects. */
    static GridAnimation grid(double temptation) {
        GridAnimation town = new GridAnimation("A town of neighbors", 99, 99);
        town.setColor(0, new Color(0x1F5FA8), "Cooperates");
        town.setColor(1, new Color(0xC8452F), "Defects");
        town.set(49, 49, 1);
        town.setOutside(-1);
        town.setRule((cells, row, column) -> copyTheBest(cells::get, row, column, temptation));
        town.setStepsPerSecond(5);
        return town;
    }

    /** What somebody does: 0 cooperates, 1 defects, and -1 is outside the town. */
    interface Town {
        double get(int row, int column);
    }

    /** Everybody looks at the neighbors, and does what the one with the most points did. */
    static double copyTheBest(Town town, int row, int column, double temptation) {
        double best = -1;
        double choice = town.get(row, column);
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = column - 1; c <= column + 1; c++) {
                if (town.get(r, c) < 0) {
                    continue;
                }
                double points = points(town, r, c, temptation);
                if (points > best) {
                    best = points;
                    choice = town.get(r, c);
                }
            }
        }
        return choice;
    }

    /** One point for each neighbor who cooperates, or more if you defect. You also play with yourself. */
    static double points(Town town, int row, int column, double temptation) {
        int nice = 0;
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = column - 1; c <= column + 1; c++) {
                if (town.get(r, c) == 0) {
                    nice++;
                }
            }
        }
        return town.get(row, column) == 1 ? temptation * nice : nice;
    }

    /** The part of the town that cooperates, after so many steps. */
    static double cooperating(double temptation, int steps) {
        double[][] start = new double[99][99];
        start[49][49] = 1;
        return cooperating(start, temptation, steps);
    }

    /** The same for another start. */
    static double cooperating(double[][] start, double temptation, int steps) {
        int size = start.length;
        double[][] now = start;
        for (int step = 0; step < steps; step++) {
            double[][] before = now;
            Town town = (r, c) -> r < 0 || c < 0 || r >= size || c >= size ? -1 : before[r][c];
            now = new double[size][size];
            for (int row = 0; row < size; row++) {
                for (int column = 0; column < size; column++) {
                    now[row][column] = copyTheBest(town, row, column, temptation);
                }
            }
        }
        long defectors = java.util.Arrays.stream(now).flatMapToDouble(java.util.Arrays::stream).filter(cell -> cell == 1).count();
        return 1 - defectors / (double) (size * size);
    }

    /** Extra: the same plan, but it always defects in the last round. */
    static Strategy lastRound(Strategy plan) {
        return (mine, theirs) -> mine.size() == ROUNDS - 1 ? DEFECT : plan.next(mine, theirs);
    }

    /** Extra: a town in which half of the people cooperate at the start. */
    static double[][] byChance(Random random) {
        double[][] town = new double[99][99];
        for (double[] row : town) {
            for (int column = 0; column < row.length; column++) {
                row[column] = random.nextInt(2);
            }
        }
        return town;
    }
}
