package jquanta.economics.money;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/// An amount of money, exact to the cent, that knows its currency. It can be less than zero: then you have a debt.
///
/// ```
/// Money bill = Money.euros(12.50).plus(Money.euros(3));    // €15.50
/// Money wrong = Money.euros(1).plus(Money.guilders(1));    // stops: those are not the same money
/// ```
///
/// A bank has no third of a cent, and neither does this class. If you take 5% of €0.50, you get €0.03, and not €0.025.
///
/// @param cents    the amount in cents, so €12.50 is 1250
/// @param currency such as [Currency#EURO]
public record Money(long cents, Currency currency) implements Comparable<Money> {

    /// No euros.
    public static final Money ZERO = new Money(0, Currency.EURO);

    /// One euro was 2.20371 guilders. That was decided once, on the last day of 1998, and it never changed.
    public static final double GUILDERS_IN_A_EURO = 2.20371;

    /// @throws IllegalArgumentException if there is no currency
    public Money {
        if (currency == null) {
            throw new IllegalArgumentException("An amount of money needs a currency");
        }
    }

    /// An amount in euros, rounded to the cent.
    public static Money euros(double amount) {
        return of(amount, Currency.EURO);
    }

    /// An amount in guilders, rounded to the cent.
    public static Money guilders(double amount) {
        return of(amount, Currency.GUILDER);
    }

    /// An amount in any currency, rounded to the cent.
    ///
    /// @throws IllegalArgumentException if the amount is not a number, or too large
    public static Money of(double amount, Currency currency) {
        if (!Double.isFinite(amount) || Math.abs(amount) > 1e15) {
            throw new IllegalArgumentException("This can't be an amount of money: " + amount);
        }
        // Through BigDecimal, because 1.005 * 100 is 100.49999999999999 for a computer
        return new Money(BigDecimal.valueOf(amount).movePointRight(2).setScale(0, RoundingMode.HALF_UP).longValueExact(), currency);
    }

    /// The amount as a plain number, such as 12.5. You need it for a chart.
    public double amount() {
        return cents / 100.0;
    }

    /// Both amounts together.
    ///
    /// @throws IllegalArgumentException if the other amount is in another currency
    public Money plus(Money other) {
        check(other);
        return new Money(Math.addExact(cents, other.cents), currency);
    }

    /// What is left after you take the other amount away.
    ///
    /// @throws IllegalArgumentException if the other amount is in another currency
    public Money minus(Money other) {
        check(other);
        return new Money(Math.subtractExact(cents, other.cents), currency);
    }

    /// So many times this amount, rounded to the cent.
    public Money times(double number) {
        return of(BigDecimal.valueOf(cents, 2).doubleValue() * number, currency);
    }

    /// How many times the other amount fits in this one, such as 2.5.
    ///
    /// @throws IllegalArgumentException if the other amount is zero, or in another currency
    public double dividedBy(Money other) {
        check(other);
        if (other.cents == 0) {
            throw new IllegalArgumentException("You can't divide by no money");
        }
        return (double) cents / other.cents;
    }

    /// Is this more than the other amount?
    public boolean isMoreThan(Money other) {
        return compareTo(other) > 0;
    }

    /// Is this less than the other amount?
    public boolean isLessThan(Money other) {
        return compareTo(other) < 0;
    }

    /// The same value in euros, for an amount in guilders. Euros stay what they are. For other currencies, it depends on the day.
    ///
    /// @throws IllegalArgumentException if this is another currency
    public Money inEuros() {
        return switch (currency) {
            case EURO -> this;
            case GUILDER -> of(amount() / GUILDERS_IN_A_EURO, Currency.EURO);
            default -> throw new IllegalArgumentException("What " + this + " is in euros changes every day");
        };
    }

    /// @throws IllegalArgumentException if the other amount is in another currency
    @Override
    public int compareTo(Money other) {
        check(other);
        return Long.compare(cents, other.cents);
    }

    private void check(Money other) {
        if (currency != other.currency) {
            throw new IllegalArgumentException(this + " and " + other + " are not the same currency");
        }
    }

    /// Such as "€1,234.50" or "-€3.00".
    @Override
    public String toString() {
        return (cents < 0 ? "-" : "") + currency.sign() + String.format(Locale.US, "%,.2f", BigDecimal.valueOf(cents, 2).abs());
    }
}
