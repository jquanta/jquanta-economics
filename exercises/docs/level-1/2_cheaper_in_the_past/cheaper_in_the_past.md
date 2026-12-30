# Was everything cheaper in the past?

**In 1970, a loaf of bread cost 36 cents. In 2018, it cost €1.16. So did bread get more expensive?**

![Two loaves of bread that look the same. The one from 1970 costs 36 cents, and the one from 2018 costs 1 euro and 16 cents](two_loaves.svg)

- **Level:** 1, from about 13 years old
- **Economics:** inflation, and what money is worth
- **Java:** a loop that multiplies, a list of records, and a chart
- **You get:** a program with empty methods, tests, and the real prices

It sounds like a silly question. But in 1970, people also earned much less. If everything gets three times as expensive, and you earn three times as much, nothing has changed for you.

*Inflation* tells how much more expensive life got in a year. Statistics Netherlands (CBS) follows the prices of everything that people buy: food, rent, clothes, haircuts. You get their numbers from 1965 to 2025.

**Guess first:** compared with everything else that people buy, was bread in 2018 really **more expensive** than in 1970, **about the same**, or **cheaper**?

## Step 1: guilders

Open `exercises/src/main/java/jquanta/economics/exercises/level1/CheaperInThePast.java` and run it.

Nobody paid with euros in 1970. People in the Netherlands had guilders, with the sign ƒ. The bread cost about ƒ0.79. Print `Money.guilders(0.79)`, and then add `.inEuros()`.

What happens if you add one euro and one guilder?

```java
System.out.println(Money.euros(1).plus(Money.guilders(1)));
```

<details>
<summary>The answer</summary>

ƒ0.79 is **€0.36**. One euro is 2.20371 guilders.

The addition stops with an error. That is good! With two plain numbers, 1 + 1 would be 2, and nobody would see the mistake.

</details>

## Step 2: how many times as expensive?

`INFLATION.in(1971)` tells how much more expensive life was in 1971 than in 1970: 7.6%. So something of €1 cost €1.076 one year later.

And from 1970 to 2018? Finish `timesAsExpensive`. You find the number for each year with `INFLATION.in(year).yearly()`. For 7.6%, that is 0.076.

<details>
<summary>Hint</summary>

Start with `double times = 1`, and multiply it by `1 + INFLATION.in(year).yearly()` for every year. Which year is the first one? Not 1970: that number is about 1969 to 1970.

</details>

<details>
<summary>Is your answer 2.57?</summary>

Then you added all percentages together. That is not right. The 10% of a later year is also about everything that earlier years added, just like interest on interest.

</details>

<details>
<summary>The answer</summary>

**4.62** times as expensive.

</details>

There is a test for this step in `CheaperInThePastTest`. Remove the line with `@Disabled`, and run it. Do the same in the next steps.

## Step 3: the bread

What would the bread of 1970 cost in money of 2018? Finish `inMoneyOf`. So did bread get more expensive?

<details>
<summary>The answer</summary>

€0.36 × 4.62 = **€1.66**. In 2018, bread cost only €1.16. So bread really got **cheaper**, although the number on the price tag was three times as high.

</details>

## Step 4: the supermarket

`Product.ALL` has 11 products. For which one did the real price go up the most, and for which one did it go down the most? Write down what you think. Then finish `realChange`, and print it for all products.

<details>
<summary>Hint</summary>

Divide the price in 2018 by the price in 1970, with `dividedBy`. Then compare that with how many times as expensive everything got.

</details>

<details>
<summary>The answer</summary>

| Product | 1970 | In money of 2018 | 2018 | Really |
|---|---|---|---|---|
| Sugar, 1 kg | €0.52 | €2.40 | €0.68 | −72% |
| Pork, 1 kg | €4.52 | €20.87 | €7.26 | −65% |
| Coffee, 1 kg | €3.96 | €18.29 | €8.73 | −52% |
| Rice, 1 kg | €0.83 | €3.83 | €2.02 | −47% |
| Butter, 250 g | €0.83 | €3.83 | €2.04 | −47% |
| Beer, 1 liter | €0.54 | €2.49 | €1.48 | −41% |
| Eggs, 10 | €0.80 | €3.69 | €2.47 | −33% |
| Milk, 1 liter | €0.29 | €1.34 | €0.90 | −33% |
| Bread, a loaf | €0.36 | €1.66 | €1.16 | −30% |
| Cheese, 1 kg | €2.68 | €12.38 | €10.98 | −11% |
| Potatoes, 1 kg | €0.21 | €0.97 | €1.33 | **+37%** |

Ten of the eleven products really got cheaper. Only potatoes got more expensive.

</details>

But inflation is about *everything* that people buy. If food got cheaper than average, what do you know about the rest?

<details>
<summary>The answer</summary>

Something else must have gone up more than average. What could it be? Ask somebody who was already an adult in 1970 what they paid for rent, or for a haircut.

</details>

## Step 5: fast years and slow years

Draw a chart of what you pay for something that cost €1 in 1970, for every year until 2025. When did prices go up fast?

<details>
<summary>What the chart should look like</summary>

![A line that starts at 1 euro in 1970, goes up fast until about 1982, then slowly, and fast again after 2021, to 6 euros in 2025](price_chart.png)

</details>

<details>
<summary>The answer</summary>

In the ten years from 1970 to 1980, everything got 2.03 times as expensive. From 2015 to 2025, it was only 1.35 times. The line is steep again in 2022, with 10% in one year.

</details>

## Step 6: money that does nothing

You find a jar with €100 that somebody put away in 2000. In 2025, it is still €100. What can you buy with it, in prices of 2000? Finish `leftInAJar`.

<details>
<summary>The answer</summary>

As much as with **€55.55** in 2000. Nobody touched the jar, and still almost half of what you could buy is gone.

</details>

And after how many years can you buy only half? Try it from 1970 and from 2000.

<details>
<summary>The answer</summary>

From 1970, it took 10 years. From 2000, it hasn't happened yet in 2025.

</details>

## How sure is this?

- **Exact:** the calculation, and that one euro is 2.20371 guilders.
- **From real sources:** all prices and percentages. CBS gives the prices of 1970 in euros, in whole cents. We changed the €0.36 back to guilders, so the bread could also have cost ƒ0.80.

**Left out:**

- **What people earned.** Only if you know that, you can tell who could really buy more.
- **What changed in the products.** The bread was white until 2010, and wheat after that. The milk was whole before 2000, and low-fat after that. And how do you compare a phone of 1970 with one of today? That is a difficult question for everybody who measures inflation.
- **You.** Inflation is an average, and nobody buys exactly what the average person buys. If you spend most of your money on rent, your own inflation is different.

A difference of a few percent says little here. But bread is 30% cheaper and sugar 72%, and that is far too much to be a mistake in the cents.

## Extra challenges

- **The worst year.** In which year did prices go up the most?
- **Your parents.** Ask them what they earned in their first job, and in which year. What is that in money of 2025? Nobody wants to tell? Then take €1,000 a month in 1990.
- **Pocket money.** You got €10 a month in 2018. How much must that be in 2025, so that you can buy the same?
- **Your own basket.** Choose three products, and how much of each you buy in a week. How much did your basket really change?

<details>
<summary>The answers</summary>

- The worst year was **1975**, with 10.2%. 2022 comes close, with 10.0%.
- €1,000 a month in 1990 is **€2,315.31** in money of 2025.
- Your pocket money must be **€13.01**.
- An example of a basket: two loaves of bread, 3 liters of milk and 1 kg of potatoes. In 1970 that was €1.80, or €8.31 in money of 2018. In 2018 it was €6.35. So this basket got **24%** cheaper, even with the potatoes in it.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **Inflation:** [Inflation rate 3.3 percent in 2025](https://www.cbs.nl/en-gb/news/2026/03/inflation-rate-3-3-percent-in-2025), CBS.
- **The products:** [Average prices of food](https://www.cbs.nl/en-gb/figures/detail/80345eng), CBS. Eggs and coffee were sold in other packs, so we calculated them for 10 eggs and for 1 kg. This table stops in 2018.

**Next:** [Who decides the price?](../../level-2/1_who_decides_the_price/who_decides_the_price.md), about a market where everybody wants something else.
