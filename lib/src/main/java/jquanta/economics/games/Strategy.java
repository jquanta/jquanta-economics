package jquanta.economics.games;

import java.util.List;

/// A plan for a game that you play many times against the same player. It looks at everything that happened, and chooses the next
/// move.
///
/// ```
/// Strategy angel = (mine, theirs) -> Move.COOPERATE;
/// ```
@FunctionalInterface
public interface Strategy {

    /// The next move. In the first round, both lists are empty.
    ///
    /// @param mine   all my own moves until now, the oldest one first
    /// @param theirs all moves of the other player until now
    Move next(List<Move> mine, List<Move> theirs);
}
