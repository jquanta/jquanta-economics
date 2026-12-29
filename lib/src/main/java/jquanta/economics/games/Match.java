package jquanta.economics.games;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;
import jquanta.common.Probability;

/// Two strategies that played the prisoner's dilemma many times against each other.
///
/// ```
/// Match match = Match.play(titForTat, alwaysDefect, 200);
/// int points = match.firstPoints();
/// ```
///
/// @param first  the moves of the first player
/// @param second the moves of the second player
public record Match(List<Move> first, List<Move> second) {

    /// @throws IllegalArgumentException if the players didn't make the same number of moves
    public Match {
        if (first.size() != second.size()) {
            throw new IllegalArgumentException("Both players need the same number of moves");
        }
        first = List.copyOf(first);
        second = List.copyOf(second);
    }

    /// Plays so many rounds.
    ///
    /// @throws IllegalArgumentException if the number of rounds is less than 1
    public static Match play(Strategy first, Strategy second, int rounds) {
        return play(first, second, rounds, new Probability(0), new Random());
    }

    /// Plays so many rounds, in which a move sometimes goes wrong: then a player does the opposite of the plan. Both see what really
    /// happened.
    ///
    /// @param mistake the chance that a move goes wrong
    /// @param random  decides when that happens
    /// @throws IllegalArgumentException if the number of rounds is less than 1
    public static Match play(Strategy first, Strategy second, int rounds, Probability mistake, Random random) {
        if (rounds < 1) {
            throw new IllegalArgumentException("A match has at least one round, not " + rounds);
        }
        List<Move> firstMoves = new ArrayList<>(rounds);
        List<Move> secondMoves = new ArrayList<>(rounds);
        // The strategies may look, but not change what happened
        List<Move> firstSeen = Collections.unmodifiableList(firstMoves);
        List<Move> secondSeen = Collections.unmodifiableList(secondMoves);
        for (int round = 0; round < rounds; round++) {
            Move one = sometimesWrong(first.next(firstSeen, secondSeen), mistake, random);
            Move two = sometimesWrong(second.next(secondSeen, firstSeen), mistake, random);
            firstMoves.add(one);
            secondMoves.add(two);
        }
        return new Match(firstMoves, secondMoves);
    }

    private static Move sometimesWrong(Move move, Probability mistake, Random random) {
        return mistake.value() > 0 && random.nextDouble() < mistake.value() ? move.opposite() : move;
    }

    /// All points of the first player.
    public int firstPoints() {
        return points(first, second);
    }

    /// All points of the second player.
    public int secondPoints() {
        return points(second, first);
    }

    private static int points(List<Move> mine, List<Move> theirs) {
        return IntStream.range(0, mine.size()).map(round -> mine.get(round).pointsAgainst(theirs.get(round))).sum();
    }
}
