# How much is patience worth?

**You put €600 in a jar every year. A friend puts €600 a year in a savings account, and gets 5% interest. Who has more after 30 years is easy. But how much more?**

![A snowball rolls down a hill and gets bigger and bigger. It is small after 2 years, larger after 10 and 20 years, and huge after 30 years. How many euros are in it?](snowball.svg)

- **Level:** 1, from about 13 years old
- **Economics:** interest, and interest on interest
- **Java:** a `for` loop, a `while` loop, methods, and a chart
- **You get:** a program with empty methods, and tests that check them

*Interest* is what a bank pays you, because it can use your money for a while. With 5% interest a year, you get €5 for every €100.

**Guess first:** how much does your friend have after 30 years: about **€19,000**, **€32,000** or **€42,000**?

## Step 1: the jar

Open `exercises/src/main/java/jquanta/economics/exercises/level1/TheSnowball.java` and run it. It prints the interest on €600.

An amount of money is a [`Money`](https://github.com/jquanta/jquanta-economics/blob/master/lib/src/main/java/jquanta/economics/money/Money.java) here, and not a `double`. It counts in whole cents, just like a real bank. You can do this with it:

```java
Money total = Money.ZERO;
total = total.plus(Money.euros(600));
total = total.times(2);
```

Finish `inAJar`. How much is in the jar after 30 years?

<details>
<summary>The answer</summary>

30 × €600 = **€18,000**.

</details>

There is a test for this step. Open `TheSnowballTest`, remove the line with `@Disabled("Step 1: …")`, and run the test. Do the same in the next steps.

## Step 2: the bank

At the start of every year, your friend adds €600. At the end of the year, the bank adds interest on *everything* that is there. Finish `atTheBank`.

<details>
<summary>Hint</summary>

Use a loop that goes through the years. In every year, two things happen, one after the other: first `total.plus(everyYear)`, and then the interest, `rate.on(total)`.

</details>

<details>
<summary>The answer</summary>

| After | At the bank, with 5% |
|---|---|
| 1 year | €630.00 |
| 2 years | €1,291.50 |
| 10 years | €7,924.08 |
| 20 years | €20,831.56 |
| 30 years | **€41,856.49** |

So it's about **€42,000**. Your friend also put in only €18,000. More than half of the money is interest!

Was your guess lower? Then you probably made one of these mistakes:

- **€19,000:** that is 5% of €18,000, added only once. But your friend gets interest every year.
- **€32,000:** that is interest every year, but only on the money that your friend put in.

</details>

After one year, the interest is €30. How much is it in year 30 alone? You can find out with two calls of your method.

<details>
<summary>The answer</summary>

**€1,993.17**, more than three times as much as your friend puts in that year. The bank also pays interest on the interest of all earlier years. This is called *compound interest*.

</details>

## Step 3: see it grow

Draw the jar, 2% and 5% in one chart, for 0 to 30 years. A chart wants plain numbers, and `amount()` gives you one:

```java
SimpleChart chart = new SimpleChart("€600 every year");
chart.addPoint("In a jar", year, inAJar(EVERY_YEAR, year).amount());
chart.show();
```

<details>
<summary>What the chart should look like</summary>

![The jar is a straight line up to 18,000 euros. The line of 2% is a bit higher, and the line of 5% bends up to almost 42,000 euros](savings_chart.png)

</details>

Now make a race of it. Replace `SimpleChart` with [`BarRace`](https://github.com/jquanta/jquanta-economics/blob/master/visuals/src/main/java/jquanta/economics/visuals/BarRace.java), and add the same points:

```java
BarRace race = new BarRace("€600 every year", "Year", "€");
```

<details>
<summary>What the race should look like</summary>

![Three bars in year 30: at 5% the longest one, then 2%, then the jar](race.png)

</details>

In the first years, you hardly see a difference. When do you see it well?

## Step 4: how long until it doubles?

You put €1000 in the bank once, and add nothing. After how many years do you have at least €2000? Finish `yearsToDouble`, and try 1%, 2%, 3%, 5%, 7% and 10%.

<details>
<summary>Hint</summary>

You don't know how many years it takes, so a `while` loop fits better than a `for` loop. Keep going as long as `total.isLessThan(goal)`.

</details>

Look at your list. Do you see a trick to know the answer without a computer?

<details>
<summary>The answer</summary>

| Interest | Doubled after | 70 ÷ percent |
|---|---|---|
| 1% | 70 years | 70 |
| 2% | 36 years | 35 |
| 3% | 24 years | 23 |
| 5% | 15 years | 14 |
| 7% | 11 years | 10 |
| 10% | 8 years | 7 |

Divide 70 by the percentage, and you are almost right. This is the *rule of 70*. It works for everything that grows by a percentage, such as prices or the number of people in a country.

</details>

## Step 5: Anna and Ben

Anna saves €600 a year from age 15 to 25. Then Anna stops, and doesn't touch the money until age 65.

Ben starts at 25, and saves €600 a year until 65. That is 40 years, four times as long as Anna.

Who has more at 65? What do you think? Then finish `anna` and `ben`. Try 5% and 7%.

<details>
<summary>The answer</summary>

| Interest | Anna put in €6,000 | Ben put in €24,000 |
|---|---|---|
| 0% | €6,000.00 | €24,000.00 |
| 2% | €14,796.62 | €36,966.02 |
| 5% | €55,785.42 | €76,103.88 |
| 7% | **€132,825.85** | €128,165.83 |
| 10% | **€476,068.97** | €292,111.24 |

With 7% or more, Anna's ten early years are worth more than Ben's forty later years. With 5% or less, Ben wins.

</details>

So how important is it to start early? That depends on the interest. Be careful if somebody tells you this story with only one percentage.

## Step 6: but what can you buy with it?

Prices go up as well. Suppose that everything gets 2% more expensive every year. Then €41,856.49 in 30 years is worth less than it is today. Finish `inMoneyOfToday`. What are the savings worth? And the jar?

<details>
<summary>Hint</summary>

`inflation.growth(years)` tells you how many times as expensive everything is.

</details>

<details>
<summary>The answer</summary>

| After 30 years | On paper | In money of today |
|---|---|---|
| Bank, 5% | €41,856.49 | €23,107.75 |
| Bank, 1% | €21,079.63 | €11,637.45 |
| Jar | €18,000.00 | €9,937.28 |

With 1% interest, you get more euros every year, but you can buy less with them.

</details>

## How sure is this?

- **Exact:** the calculation. A bank does it in the same way.
- **From real sources:** what banks in the countries with the euro really paid in October 2026. It was 0.32% on average for money that you can always take out. If you promised not to touch it for up to a year, it was 2.47%.
- **Our choice:** €600 a year, 5% interest, and prices that go up by 2% a year.

**Left out:**

- **Interest that changes.** It goes up and down, and nobody knows what it will be in 30 years.
- **Taxes,** and what the bank asks for an account.
- **Shares.** These are small parts of companies. In the United States, they earned 6.6% a year on average from 1900 to 2025, after inflation. But an average tells you nothing about the years that you happen to get. After the crash of 1929, the shares of 30 large companies lost 89% of their value in less than three years.

So the €42,000 is not a promise. With 2% interest, it's only €24,827.68. What you can trust is the idea: interest on interest grows faster and faster.

## Extra challenges

- **One cent.** You get 1 cent on day 0, and it doubles every day. How much is it after 30 days?
- **The other side.** Interest also works against you. You borrow €1000 at 14%, and pay nothing back. How much do you owe after 10 years?
- **Every month.** Some banks pay 1/12 of the interest every month. Is that better than once a year?
- **A million.** After how many years with 5% does your friend have a million?
- **As much as each other.** With 5% Ben has more, and with 7% Anna. From which interest does Anna have more? Let your program try every percentage, in steps of 0.01.

<details>
<summary>The answers</summary>

- One cent: **€10,737,418.24**.
- The debt: **€3,707.22**.
- Every month: €1000 becomes €1,051.16 in a year, instead of €1,050. So it's a little better.
- A million: after **90 years**.
- As much as each other: Anna has more from **6.79%**.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **What banks pay:** [Bank interest rate statistics, October 2026](https://www.ecb.europa.eu/press/stats/mfi/html/ecb.mir2612~27f1addf40.en.html), European Central Bank.
- **Shares:** [Global Investment Returns Yearbook 2026](https://www.ubs.com/content/dam/assets/wm/static/cio/documents/giry2026-summary-public.pdf), UBS.
- **The crash:** [Wall Street crash of 1929](https://en.wikipedia.org/wiki/Wall_Street_crash_of_1929) on Wikipedia.

**Next:** [Was everything cheaper in the past?](../2_cheaper_in_the_past/cheaper_in_the_past.md), about prices that really went up, in the Netherlands.
