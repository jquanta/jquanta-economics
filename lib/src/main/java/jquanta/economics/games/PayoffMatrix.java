package jquanta.economics.games;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.IntStream;

/// A game for two players who choose at the same time. The table says what both get for every pair of choices.
///
/// ```
/// PayoffMatrix prices = PayoffMatrix.symmetric(List.of("High", "Low"), new double[][] {{300, 100}, {400, 200}});
/// prices.equilibria();    // [Low, Low]
/// ```
///
/// The first player chooses a row, and the second player chooses a column. Both count from 0.
public final class PayoffMatrix {

    private final List<String> rows;
    private final List<String> columns;
    private final Payoff[][] payoffs;

    /// Makes a game.
    ///
    /// @param rows    the choices of the first player
    /// @param columns the choices of the second player
    /// @param payoffs what both get, first by row and then by column
    /// @throws IllegalArgumentException if the table doesn't fit the choices
    public PayoffMatrix(List<String> rows, List<String> columns, Payoff[][] payoffs) {
        if (rows.isEmpty() || columns.isEmpty() || payoffs.length != rows.size()) {
            throw new IllegalArgumentException("The table needs a row for each of these choices: " + rows);
        }
        this.rows = List.copyOf(rows);
        this.columns = List.copyOf(columns);
        this.payoffs = new Payoff[rows.size()][];
        for (int row = 0; row < rows.size(); row++) {
            if (payoffs[row].length != columns.size()) {
                throw new IllegalArgumentException("Row " + row + " needs a payoff for each of these choices: " + columns);
            }
            this.payoffs[row] = payoffs[row].clone();
        }
    }

    /// Makes a game that is the same for both players: they have the same choices, and nobody has an advantage.
    ///
    /// @param choices what both can choose
    /// @param mine    what I get, first by my own choice and then by the choice of the other
    /// @throws IllegalArgumentException if the table doesn't fit the choices
    public static PayoffMatrix symmetric(List<String> choices, double[][] mine) {
        int size = choices.size();
        if (mine.length != size || IntStream.range(0, size).anyMatch(row -> mine[row].length != size)) {
            throw new IllegalArgumentException("The table needs " + size + " rows and " + size + " columns");
        }
        Payoff[][] payoffs = new Payoff[size][size];
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                payoffs[row][column] = new Payoff(mine[row][column], mine[column][row]);
            }
        }
        return new PayoffMatrix(choices, choices, payoffs);
    }

    /// The choices of the first player.
    public List<String> rows() {
        return rows;
    }

    /// The choices of the second player.
    public List<String> columns() {
        return columns;
    }

    /// What both players get.
    public Payoff at(int row, int column) {
        return payoffs[row][column];
    }

    /// Can't the first player do better than this row, if the second player chooses this column?
    public boolean isBestForFirst(int row, int column) {
        return IntStream.range(0, rows.size()).allMatch(other -> at(row, column).first() >= at(other, column).first());
    }

    /// Can't the second player do better than this column, if the first player chooses this row?
    public boolean isBestForSecond(int row, int column) {
        return IntStream.range(0, columns.size()).allMatch(other -> at(row, column).second() >= at(row, other).second());
    }

    /// The pairs of choices where nobody can do better by changing only their own choice. They are called Nash equilibria.
    /// There can be one, more than one, or none.
    public List<Outcome> equilibria() {
        List<Outcome> found = new ArrayList<>();
        for (int row = 0; row < rows.size(); row++) {
            for (int column = 0; column < columns.size(); column++) {
                if (isBestForFirst(row, column) && isBestForSecond(row, column)) {
                    found.add(new Outcome(row, column, rows.get(row) + ", " + columns.get(column)));
                }
            }
        }
        return found;
    }

    /// The row that is always better for the first player than every other row, whatever the second player does. That is called a
    /// dominant strategy. Often, there is none.
    public OptionalInt dominantRow() {
        return IntStream.range(0, rows.size()).filter(row -> IntStream.range(0, rows.size()).filter(other -> other != row)
                .allMatch(other -> IntStream.range(0, columns.size())
                        .allMatch(column -> at(row, column).first() > at(other, column).first()))).findFirst();
    }

    /// The column that is always better for the second player than every other column.
    public OptionalInt dominantColumn() {
        return IntStream.range(0, columns.size()).filter(column -> IntStream.range(0, columns.size()).filter(other -> other != column)
                .allMatch(other -> IntStream.range(0, rows.size())
                        .allMatch(row -> at(row, column).second() > at(row, other).second()))).findFirst();
    }

    /// A pair of choices.
    ///
    /// @param row    the choice of the first player
    /// @param column the choice of the second player
    /// @param names  the names of both, such as "Low, Low"
    public record Outcome(int row, int column, String names) {

        @Override
        public String toString() {
            return names;
        }
    }
}
