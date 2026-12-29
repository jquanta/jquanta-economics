package jquanta.economics.money;

import java.math.BigDecimal;
import java.math.MathContext;

/// How fast money grows in a year. It can be less than zero.
///
/// ```
/// InterestRate rate = InterestRate.ofPercent(5);
/// Money later = rate.after(Money.euros(100), 10);    // €162.89
/// ```
///
/// @param yearly the part that comes extra in a year: 0.05 is 5%
public record InterestRate(double yearly) {

    /// @throws IllegalArgumentException if it is not a number, or if you lose more than everything
    public InterestRate {
        if (!Double.isFinite(yearly) || yearly < -1) {
            throw new IllegalArgumentException("This can't be an interest rate: " + yearly);
        }
    }

    /// Such as 5 for 5% a year.
    public static InterestRate ofPercent(double percent) {
        return new InterestRate(percent / 100);
    }

    /// The rate as a percentage: 5 for 5%.
    public double percent() {
        return yearly * 100;
    }

    /// The interest on this amount after one year.
    public Money on(Money amount) {
        return amount.times(yearly);
    }

    /// How many times as much you have after so many years: (1 + rate)ⁿ.
    public double growth(int years) {
        return Math.pow(1 + yearly, years);
    }

    /// What this amount grows to, if you don't touch it. The interest gets interest too.
    ///
    /// @throws IllegalArgumentException if the number of years is less than zero
    public Money after(Money amount, int years) {
        if (years < 0) {
            throw new IllegalArgumentException("The number of years is less than zero: " + years);
        }
        return amount.times(growth(years));
    }

    /// In how many years your money doubles: ln 2 ÷ ln(1 + rate).
    ///
    /// @throws IllegalStateException if it never doubles
    public double yearsToDouble() {
        if (yearly <= 0) {
            throw new IllegalStateException("With " + this + ", money never doubles");
        }
        return Math.log(2) / Math.log1p(yearly);
    }

    /// How much faster you can buy more things, if prices go up as well. That is a bit less than the difference between the
    /// two: (1 + rate) ÷ (1 + inflation) − 1. Economists call it the real interest rate.
    public InterestRate afterInflation(InterestRate inflation) {
        return new InterestRate((1 + yearly) / (1 + inflation.yearly) - 1);
    }

    /// Such as "2.5% a year".
    @Override
    public String toString() {
        BigDecimal rounded = new BigDecimal(percent()).round(new MathContext(3)).stripTrailingZeros();
        return rounded.toPlainString() + "% a year";
    }
}
