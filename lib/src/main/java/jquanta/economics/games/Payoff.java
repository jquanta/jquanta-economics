package jquanta.economics.games;

/// What both players get at the end of a game, for example in euros or in points.
///
/// @param first  what the first player gets
/// @param second what the second player gets
public record Payoff(double first, double second) {
}
