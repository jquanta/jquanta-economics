package jquanta.economics.exercises.level1;

import jquanta.common.charts.SimpleChart;
import jquanta.economics.money.InterestRate;
import jquanta.economics.money.Money;
import jquanta.economics.visuals.BarRace;

/** Solution of the exercise in exercises/docs/level-1/1_the_snowball/the_snowball.md. */
public class TheSnowball {

    /** You put away this much at the start of every year. */
    static final Money EVERY_YEAR = Money.euros(600);

    public static void main(String[] args) {
        // Step 1
        System.out.println("In a jar, after 30 years: " + inAJar(EVERY_YEAR, 30));

        // Step 2
        InterestRate five = InterestRate.ofPercent(5);
        for (int years : new int[] {1, 2, 10, 20, 30}) {
            System.out.println("At 5%, after " + years + " years: " + atTheBank(EVERY_YEAR, five, years));
        }
        Money interestInLastYear = atTheBank(EVERY_YEAR, five, 30).minus(atTheBank(EVERY_YEAR, five, 29)).minus(EVERY_YEAR);
        System.out.println("Interest in year 30: " + interestInLastYear);
        System.out.println("Without interest on interest: " + onlyOnYourOwnMoney(EVERY_YEAR, five, 30));

        // Step 3
        chart(30).show();
        race(30).show();

        // Step 4
        for (int percent : new int[] {1, 2, 3, 5, 7, 10}) {
            System.out.printf("%d%%: doubled after %d years, 70 / %d = %.0f, after 30 years %s%n", percent,
                    yearsToDouble(InterestRate.ofPercent(percent)), percent, 70.0 / percent,
                    atTheBank(EVERY_YEAR, InterestRate.ofPercent(percent), 30));
        }

        // Step 5
        for (int percent : new int[] {0, 2, 5, 6, 7, 8, 10}) {
            InterestRate rate = InterestRate.ofPercent(percent);
            System.out.println(percent + "%: Anna " + anna(rate) + ", Ben " + ben(rate));
        }

        // Step 6
        InterestRate inflation = InterestRate.ofPercent(2);
        System.out.println("30 years, 5%, in money of today: " + inMoneyOfToday(atTheBank(EVERY_YEAR, five, 30), inflation, 30));
        System.out.println("30 years, in a jar, in money of today: " + inMoneyOfToday(inAJar(EVERY_YEAR, 30), inflation, 30));
        System.out.println("30 years, 1%, in money of today: "
                + inMoneyOfToday(atTheBank(EVERY_YEAR, InterestRate.ofPercent(1), 30), inflation, 30));

        // Extra challenges
        System.out.println("One cent, doubled 30 times: " + Money.euros(0.01).times(Math.pow(2, 30)));
        InterestRate credit = InterestRate.ofPercent(14);
        System.out.println("A debt of €1,000 at 14%, after 10 years: " + credit.after(Money.euros(1000), 10));
        Money monthly = Money.euros(1000).times(Math.pow(1 + 0.05 / 12, 12));
        System.out.println("€1,000 at 5% in one year: " + five.after(Money.euros(1000), 1) + ", with interest every month: " + monthly);
        System.out.printf("Anna wins from %.2f%%%n", percentWhereAnnaWins());
        System.out.println("Millionaire at 5% after " + yearsUntil(Money.euros(1_000_000), five) + " years");
    }

    /** Step 1: what is in the jar after so many years? */
    static Money inAJar(Money everyYear, int years) {
        return everyYear.times(years);
    }

    /** Step 2: what is at the bank after so many years, if you get interest at the end of every year? */
    static Money atTheBank(Money everyYear, InterestRate rate, int years) {
        return save(Money.ZERO, everyYear, rate, years);
    }

    /** The same, if there is something at the bank already. */
    static Money save(Money start, Money everyYear, InterestRate rate, int years) {
        Money total = start;
        for (int year = 1; year <= years; year++) {
            total = total.plus(everyYear);
            total = total.plus(rate.on(total));
        }
        return total;
    }

    /** Step 3: the jar and the bank in one picture. */
    static SimpleChart chart(int years) {
        SimpleChart chart = new SimpleChart("€600 every year");
        chart.setXAxis("Years");
        chart.setYAxis("Euros");
        for (int year = 0; year <= years; year++) {
            chart.addPoint("In a jar", year, inAJar(EVERY_YEAR, year).amount());
            chart.addPoint("At 2%", year, atTheBank(EVERY_YEAR, InterestRate.ofPercent(2), year).amount());
            chart.addPoint("At 5%", year, atTheBank(EVERY_YEAR, InterestRate.ofPercent(5), year).amount());
        }
        return chart;
    }

    /** Step 3: the same as a race. */
    static BarRace race(int years) {
        BarRace race = new BarRace("€600 every year", "Year", "€");
        for (int year = 0; year <= years; year++) {
            race.addPoint("In a jar", year, inAJar(EVERY_YEAR, year).amount());
            race.addPoint("At 2%", year, atTheBank(EVERY_YEAR, InterestRate.ofPercent(2), year).amount());
            race.addPoint("At 5%", year, atTheBank(EVERY_YEAR, InterestRate.ofPercent(5), year).amount());
        }
        return race;
    }

    /** Step 4: after how many whole years do you have at least twice as much, if you add nothing? */
    static int yearsToDouble(InterestRate rate) {
        Money start = Money.euros(1000);
        Money goal = start.times(2);
        Money total = start;
        int years = 0;
        while (total.isLessThan(goal)) {
            total = total.plus(rate.on(total));
            years++;
        }
        return years;
    }

    /** Step 5: Anna saves from 15 to 25, and then only waits until 65. */
    static Money anna(InterestRate rate) {
        return save(atTheBank(EVERY_YEAR, rate, 10), Money.ZERO, rate, 40);
    }

    /** Step 5: Ben starts at 25, and saves until 65. */
    static Money ben(InterestRate rate) {
        return atTheBank(EVERY_YEAR, rate, 40);
    }

    /** Step 6: what you can buy with it, compared to the prices of today. */
    static Money inMoneyOfToday(Money later, InterestRate inflation, int years) {
        return later.times(1 / inflation.growth(years));
    }

    /** Extra: how long until you have this much? */
    static int yearsUntil(Money goal, InterestRate rate) {
        int years = 0;
        while (atTheBank(EVERY_YEAR, rate, years).isLessThan(goal)) {
            years++;
        }
        return years;
    }

    /** Step 2: what you would have if the bank only paid interest on the money that you put in yourself. */
    static Money onlyOnYourOwnMoney(Money everyYear, InterestRate rate, int years) {
        Money interest = Money.ZERO;
        for (int year = 1; year <= years; year++) {
            interest = interest.plus(rate.on(everyYear.times(year)));
        }
        return everyYear.times(years).plus(interest);
    }

    /** Extra: the lowest interest, in steps of 0.01%, with which Anna has at least as much as Ben. */
    static double percentWhereAnnaWins() {
        int hundredths = 0;
        while (anna(InterestRate.ofPercent(hundredths / 100.0)).isLessThan(ben(InterestRate.ofPercent(hundredths / 100.0)))) {
            hundredths++;
        }
        return hundredths / 100.0;
    }
}
