# Why does the price of pigs go up and down?

**Pigs are expensive this year, so all farmers want more of them. Next year, there are far too many. Then pigs are cheap, and everybody stops. Will this ever end?**

![This year there are two pigs, and a pig costs 170 euros. Next year there are six pigs, and a pig costs 130 euros. What happens the year after that?](pigs.svg)

- **Level:** 2, from about 15 years old
- **Economics:** a market that reacts too late
- **Java:** records, a simulation in steps, and a chart
- **You get:** a program with the market, one empty method, and a test

About a hundred years ago, people in Germany and the United States saw something strange in the prices of pigs. They went up and down like a wave, again and again. Three economists explained it in the same year, 1930. One of them was Jan Tinbergen, whom you find on [our homepage](../../../../index.html).

A pig needs time. From the start, it's almost four months until it is born, and then about six months until it is sold. So a farmer must decide long before knowing the price.

**Guess first:** some farmers react a lot to the price, and others only a little. With which farmers does the market become calm again: with those who react **a lot**, with those who react **only a little**, or with **both**?

## Step 1: a market that is calm

Open `exercises/src/main/java/jquanta/economics/exercises/level2/ThePigCycle.java`. `PEOPLE` buy pigs, and there are three kinds of farmers: `CALM`, `QUICK` and `WILD`. What is the difference between them? Look at the numbers.

At which price do people want to buy just as many pigs as the farmers want to sell? You can ask a [`Market`](https://github.com/jquanta/jquanta-economics/blob/master/lib/src/main/java/jquanta/economics/markets/Market.java):

```java
Market market = new Market(PEOPLE, CALM);
System.out.println(market.balance());
```

<details>
<summary>The answer</summary>

**€150** for all three, with 60 thousand pigs in a year.

The difference is what farmers do if the price changes. If the price goes up by €10, calm farmers keep 4 thousand more pigs, quick ones 5 thousand, and wild ones 6 thousand.

</details>

At €150, everybody could be happy for ever. But then a disease comes, and one year there are only 50 thousand pigs.

## Step 2: a year too late

Write `simulate`. Every year, two things happen:

1. All pigs are sold. `PEOPLE.priceFor(pigs)` tells the price at which people buy exactly so many.
2. The farmers look at that price, and think that it stays like that. `farmers.at(price)` tells how many pigs there are *next* year.

Start with 50 thousand pigs, and take the calm farmers. What happens to the price in the next years?

<details>
<summary>The answer</summary>

| Year | Pigs (thousand) | Price |
|---|---|---|
| 1 | 50.0 | €170 |
| 2 | 68.0 | €134 |
| 3 | 53.6 | €163 |
| 4 | 65.1 | €140 |
| 5 | 55.9 | €158 |
| 6 | 63.3 | €143 |

One bad year, and the price goes up and down for years. But every time, it's a bit less. In the end, it's €150 again.

</details>

## Step 3: quick and wild

Now try the quick and the wild farmers. They react more, so will it become calm sooner? Draw all three in one chart, for 12 years.

<details>
<summary>What the chart should look like</summary>

![Three waves around 150 euros. The calm one gets smaller, the quick one stays the same, and the wild one gets larger, until a pig costs 270 euros in one year and almost nothing in the next](pig_chart.png)

</details>

<details>
<summary>The answer</summary>

- **Quick:** €170, €130, €170, €130, for ever.
- **Wild:** €170, €126, €179, €115, €191, €100 … The waves get larger and larger. In year 11, there are no pigs at all, and the price is €270.

So the market only becomes calm with farmers who react **only a little**: less than the people who buy. For every euro, people buy 0.5 thousand pigs more or less. Calm farmers change their number by 0.4, quick ones by 0.5, and wild ones by 0.6.

</details>

If you draw this with the lines of supply and demand, you walk around in a square that gets smaller or larger. It looks like a spider's web, so economists call it the *cobweb model*.

## Step 4: farmers who remember

Real farmers are not that silly. After some years, they know that a high price doesn't stay. Let them have an *expected* price. It starts at €150. Every year, it moves only halfway to the price of that year.

What happens to the quick and the wild farmers now?

<details>
<summary>Hint</summary>

If you expected €150, and the price was €170, you now expect €160. So with [`Money`](https://github.com/jquanta/jquanta-economics/blob/master/lib/src/main/java/jquanta/economics/money/Money.java): `expected.plus(price.minus(expected).times(0.5))`.

</details>

<details>
<summary>The answer</summary>

- **Quick:** €170, €140, €150, €150. After three years, it's over.
- **Wild:** €170, €138, €151, €150. The same.

The farmers don't need to know anything about the market. It's enough that they don't believe that this year is special.

</details>

## Step 5: be smarter than the others

You have one small farm, and all other farmers are quick. So the price goes up and down between €170 and €130. You can keep 0, 1 or 2 thousand pigs, but you must also decide a year before. What do you do? Try three plans, for 20 years:

- always 1 thousand pigs
- 2 thousand if the price was high this year, and 0 if it was low, just like the others
- 2 thousand if the price was *low* this year, and 0 if it was high

<details>
<summary>The answer</summary>

For every pig that you keep in the first plan, in 20 years:

| Your plan | You get |
|---|---|
| Always the same | €3,000 |
| More after a high price | €2,600 |
| More after a low price | **€3,400** |

Do the opposite of the others, and you get the most.

</details>

What happens if *all* farmers read this page?

<details>
<summary>The answer</summary>

Then many of them do the opposite, and the waves disappear. And then your plan brings you nothing extra anymore. If everybody knows a trick in a market, the trick stops working.

</details>

## How sure is this?

- **Exact:** the prices in the tables. There is no luck in this model.
- **From real sources:** how long a pig needs, and how long the real waves were. In Germany, it took about four years from one top to the next, for a very long time. For the United States, two researchers found about 3.2 years in 1981.
- **Our choice:** all other numbers. We chose them so that you see the three kinds of waves.

**Left out:**

- **What farmers really do.** They look at more than the price of today: they remember, they wait, and they first need more mother pigs.
- **The rest of the world:** what food for the pigs costs, trade with other countries, and pork in a freezer.

You can see that something is missing. In our model, a wave takes exactly two years, because farmers are one year too late. A real one took three to four. So the model explains *why* there are waves, but not how long they are.

## Extra challenges

- **Two years late.** Let farmers look at the price of *two* years ago. How long is a wave now?
- **Some are smart.** One of four farmers does the opposite, and the others are wild. If the price is €20 above €150, the smart ones act as if it's €20 below. Is that enough to stop the waves?
- **Other waves.** Many people study to be a teacher when there are too few teachers. What happens some years later? Which numbers would you need for a model?

<details>
<summary>The answers</summary>

- **Two years late:** with quick farmers, the price is €170, €150, €130, €150, and then €170 again. So a wave takes **four years**. That is as long as the real one in Germany! But be careful: it doesn't prove that real farmers look at the price of two years ago.
- **Some are smart:** yes. The price is €170, €138, €157, €146, €153, €148 … Every wave is smaller than the one before.
- **Other waves:** some years later, there can be too many teachers. Then few people start to study, and it begins again. You need to know how long the study takes, how many more people start when there are too few teachers, and how many teachers stop every year.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The model:** [Cobweb cycles](https://encyclopedia.com/social-sciences/applied-and-social-sciences-magazines/cobweb-cycles), Encyclopedia.com, and [Cobweb model](https://en.wikipedia.org/wiki/Cobweb_model) on Wikipedia.
- **Four years in Germany:** [On the centenary of the German hog cycle](https://ideas.repec.org/a/oup/erevae/v41y2014i1p47-61.html), Parker and Shonkwiler (2014). **About 3.2 in the United States:** [The hog cycle revisited](https://ageconsearch.umn.edu/record/279384), Spreen and Shonkwiler (1981).
- **How long a pig needs:** [Life cycle of a market pig](https://porkcheckoff.org/pork-branding/facts-statistics/life-cycle-of-a-market-pig/), Pork Checkoff.

**Next:** [How can everybody be smart, and everybody lose?](../../level-3/1_smart_and_everybody_loses/smart_and_everybody_loses.md), about ice cream, and an empty lake.
