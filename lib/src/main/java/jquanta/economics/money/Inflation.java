package jquanta.economics.money;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.SortedMap;
import java.util.TreeMap;

/// How much the prices in a country went up in every year, for everything that people buy together.
///
/// ```
/// Inflation inflation = Inflation.fromResource("/data/netherlands/cbs/inflation.csv");
/// InterestRate rate = inflation.in(2022);    // 10% a year
/// ```
///
/// The number of a year tells how much more expensive life was in that year than in the year before it.
public final class Inflation {

    private final SortedMap<Integer, InterestRate> rates;

    /// Makes it from a rate for every year.
    ///
    /// @throws IllegalArgumentException if there are no years, or if a year in between is missing
    public Inflation(SortedMap<Integer, InterestRate> rates) {
        if (rates.isEmpty() || rates.lastKey() - rates.firstKey() + 1 != rates.size()) {
            throw new IllegalArgumentException("Every year needs a rate, without gaps: " + rates.keySet());
        }
        this.rates = Collections.unmodifiableSortedMap(new TreeMap<>(rates));
    }

    /// Reads a file in src/main/resources of your project. Every line has a year and a percentage, such as "2022,10.0". Lines
    /// that start with # are skipped.
    ///
    /// @throws IllegalArgumentException if the file doesn't exist, or if a line is wrong
    public static Inflation fromResource(String file) {
        SortedMap<Integer, InterestRate> rates = new TreeMap<>();
        for (String line : read(file).lines().map(String::strip).filter(l -> !l.isEmpty() && !l.startsWith("#")).toList()) {
            String[] parts = line.split(",");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Not a year and a percentage in " + file + ": " + line);
            }
            rates.put(Integer.parseInt(parts[0].strip()), InterestRate.ofPercent(Double.parseDouble(parts[1].strip())));
        }
        return new Inflation(rates);
    }

    private static String read(String file) {
        try (InputStream stream = Inflation.class.getResourceAsStream(file)) {
            if (stream == null) {
                throw new IllegalArgumentException("There is no file " + file + " in src/main/resources.");
            }
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /// How much prices went up from the year before to this year.
    ///
    /// @throws IllegalArgumentException if we don't know that year
    public InterestRate in(int year) {
        InterestRate rate = rates.get(year);
        if (rate == null) {
            throw new IllegalArgumentException("We know the years " + firstYear() + " to " + lastYear() + ", and not " + year);
        }
        return rate;
    }

    /// The first year that we know.
    public int firstYear() {
        return rates.firstKey();
    }

    /// The last year that we know.
    public int lastYear() {
        return rates.lastKey();
    }
}
