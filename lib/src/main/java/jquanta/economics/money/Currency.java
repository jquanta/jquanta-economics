package jquanta.economics.money;

/// The money of a country, or of many countries together. All of these have a hundred cents or pence.
public enum Currency {

    /// The euro, since 2002 in your pocket.
    EURO("€"),
    /// The guilder, with which people in the Netherlands paid until 2002.
    GUILDER("ƒ"),
    /// The dollar of the United States.
    DOLLAR("$"),
    /// The pound of the United Kingdom.
    POUND("£");

    private final String sign;

    Currency(String sign) {
        this.sign = sign;
    }

    /// The sign in front of an amount, such as "€".
    public String sign() {
        return sign;
    }
}
