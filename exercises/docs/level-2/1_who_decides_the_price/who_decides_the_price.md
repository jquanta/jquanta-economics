# Who decides the price?

**Twelve people want to buy a bike, and twelve others want to sell one. Everybody wants something else. What will a bike cost, if nobody is the boss?**

![Three buyers on the left want to pay at most 100, 85 and 60 euros for a bike. Three sellers on the right want at least 60, 45 and 20 euros. In the middle is a bike with a question mark as its price](bike_market.svg)

- **Level:** 2, from about 15 years old
- **Economics:** supply and demand, and what happens if you limit a price
- **Java:** lists, records, chance, and repeating a simulation
- **You get:** a program with the buyers and the sellers, and tests for the first two steps

Every buyer has a highest price in mind: €100 for the first one, then €95, and so on, down to €45. Every seller has a lowest price: €20, €25, and so on, up to €75. Nobody tells the others.

**Guess first:** suppose that everybody just shouts a price, without thinking at all. How many of the twelve bikes are sold in a day: about **3**, **6** or **9**?

## Step 1: count them

Suppose that a bike costs €40. Who still wants to buy one? And who wants to sell?

Open `exercises/src/main/java/jquanta/economics/exercises/level2/WhoDecidesThePrice.java`. Finish `demand` and `supply`. Then print both for €30, €40, up to €90.

<details>
<summary>The answer</summary>

| Price | Want to buy | Want to sell |
|---|---|---|
| €30 | 12 | 3 |
| €40 | 12 | 5 |
| €50 | 11 | 7 |
| €60 | 9 | 9 |
| €70 | 7 | 11 |
| €80 | 5 | 12 |
| €90 | 3 | 12 |

</details>

Economists call the first number *demand*, and the second one *supply*.

## Step 2: the balance

At which price does nobody go home disappointed? Let your computer look for it, in `balance`.

<details>
<summary>The answer</summary>

At **€60**: 9 buyers and 9 sellers.

</details>

If a buyer wanted to pay €100 and a seller wanted €20, they win €80 together, whatever the price is. How much can all people together win at most? Finish `mostGain`.

<details>
<summary>Hint</summary>

The buyer who wants a bike the most gets the bike of the seller who asks the least. Then the second ones, and so on. Stop when a pair wins nothing.

</details>

<details>
<summary>The answer</summary>

80 + 70 + 60 + … + 10 + 0 = **€360**.

</details>

So €60 would be perfect. But *you* know all the secret prices, and nobody at the market does. Will they find it?

## Step 3: two by two

Now write the methods yourself. Every buyer meets one seller, by chance. If the buyer wants to pay at least what the seller asks, they agree on the price in the middle. If not, both go home. Make a record for one sale:

```java
record Trade(Money buyer, Money seller, Money price) {
}
```

Play 20,000 days. How many bikes are sold on average? What do they cost? And how much do all people win together?

<details>
<summary>The answer</summary>

On average **10.2** bikes a day, for €60 on average. Together, people win €323, or 90% of the most that is possible.

More bikes are sold than at the balance, but people win less! Some of the bikes go to somebody who hardly wants one.

</details>

The average is right, but would you like this market? On one side of the square, somebody pays €40, and on the other side €80. How far are the prices apart? Calculate the *standard deviation*: how far a price is from the average, usually.

<details>
<summary>Hint</summary>

It is the square root of (the average of all squares, minus the square of the average).

</details>

<details>
<summary>The answer</summary>

Almost **€13**.

</details>

## Step 4: shout it out loud

Now everybody stands in one square, and hears everything:

- Again and again, somebody is chosen by chance.
- A buyer shouts a price between €0 and their own highest price. A seller shouts a price between their own lowest price and €120. They don't think at all: it's just any number.
- Everybody remembers the highest offer of a buyer, and the lowest offer of a seller.
- If a buyer offers at least what the best seller asks, or a seller asks at most what the best buyer offers, the bike is sold. The price is the offer that was there first. Both go home, and the offers start again.

Stop after 2000 shouts. What do you get now?

<details>
<summary>The answer</summary>

About **9** bikes a day (9.3 on average), for €60 on average, and people win €349 together. That is **97%** of the most that is possible.

</details>

These people are silly: they shout random prices. And still, they do almost as well as possible, only because everybody hears the offers. Draw the prices of one day, one after another. What do you see?

<details>
<summary>What the chart should look like</summary>

![The prices of ten bikes, that go up and down around the line of 60 euros](day_chart.png)

</details>

<details>
<summary>The answer</summary>

One day jumps a lot. On average over many days, the first price is about €15 away from the middle, and the ninth only €9. The people who are still there at the end all have a price in mind that is close to €60, so they can't agree on something very different.

</details>

So who decides the price? Nobody, and everybody.

## Step 5: "a bike must be cheap!"

The mayor finds €60 too much, and makes a law: a bike may cost at most €40. Is that good for the buyers? Count how many people want a bike now, and how many bikes there are.

<details>
<summary>The answer</summary>

12 people want a bike, but only 5 are for sale. So **7** people go home without one. At €60, only 3 did.

</details>

Who gets the five bikes? You can't see that from the price anymore. How much do all people win together if the five who want it the most get them? And if it's the five who want it the least?

<details>
<summary>The answer</summary>

**€300** if the right ones get them, and only **€125** if the wrong ones do. Without the law, it was €360.

For the five who get a cheap bike, the law is good. For the others, it's bad.

</details>

## Step 6: play with it

With many buyers and sellers, you can draw two straight lines. In this market, nobody buys a bike for €100 or more, and nobody sells one for €20 or less:

```java
Demand buyers = new Demand(Money.euros(100), 0.2);
Supply sellers = new Supply(Money.euros(20), 0.2);
Market market = new Market(buyers, sellers);

MarketWindow window = new MarketWindow("Bikes", market);
window.addPriceLimit();
window.show();
```

![Two lines that cross. With a highest price of 40 euros, 4 bikes are sold, and 8 people want one but can't get it](market_window.png)

Move the sliders, and find the answers. First guess, every time.

1. All buyers want to pay €20 more. Does the price go up by €20?
2. Every seller must pay a tax of €20 for a bike, so they ask €20 more. Who really pays the tax?
3. When does the price go up almost as much as what people want to pay?

<details>
<summary>The answers</summary>

1. No, it goes up from €60 to **€70**. More people want to sell now, so there are 10 bikes instead of 8.
2. **Both.** The price goes up to €70. The buyer pays €10 more, and the seller keeps €50, so €10 less. It doesn't matter who brings the money to the mayor.
3. If there are hardly more bikes, whatever the price is. With `new Supply(Money.euros(20), 0.02)`, it goes from €92.73 to €110.91. That is what happens with houses, or with tickets for a concert.

</details>

## How sure is this?

- **Exact:** the balance, and how much people can win at most. You counted every buyer and every seller.
- **By chance:** steps 3 and 4. One day is very different from the next, but the average of 20,000 days hardly changes.
- **From real sources:** the two markets. Edward Chamberlin let students trade two by two, like in step 3, and wrote about it in 1948. The prices were far apart. Vernon Smith was once a student in such a class. Later, Smith let students shout out loud, and they came close to the balance very fast. Smith got a Nobel Prize for this in 2002. The people who shout random prices are an idea of Dhananjay Gode and Shyam Sunder, from 1993.
- **Our choice:** all prices. They fit together nicely, so that the balance is easy to see.

**Left out:**

- **Differences between bikes.** They are all the same here.
- **Power.** If there is only *one* seller, everything changes. You can try that below.
- **What is fair.** Our sum counts euros. But somebody with little money can't offer much, even if they need the bike the most. An economist can tell you what a law does. If you want that, is another question.

In a real market, the price will not be exactly at the balance. But real students came close to it, just like your program.

## Extra challenges

- **One boss.** All twelve bikes have the same owner, who asks one price for all of them. Which price earns the most? How many people get a bike?
- **A lowest price.** What happens if a bike must cost at least €80? Where do you know something like that from?
- **Smart people.** Let people remember the average price of yesterday. A buyer never shouts more than €10 above it, and a seller never asks less than €10 below it. Do the prices come closer to €60?

<details>
<summary>The answers</summary>

- **One boss:** the bikes cost the boss €20, €25 and so on, and the cheapest ones go first. The best price is **€75**. Then only 6 people get a bike, and the boss earns €255. At €60, it would be 9 bikes, but only €180. All people together win €330 instead of €360: the boss wins, but the buyers lose more.
- **A lowest price:** only **5** people buy a bike for €80, and 12 want to sell one. So 7 go home with a bike that they wanted to sell. Something like it is the minimum wage: a lowest price for an hour of work. But a job isn't a bike, so don't use these numbers for it.
- **Smart people:** yes. On the second day, a price is usually about **€5.50** from €60, instead of €13. People win 99% of the most that is possible.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The experiments of Vernon Smith:** [the Nobel Prize of 2002](https://www.nobelprize.org/nobel_prizes/economic-sciences/laureates/2002/popular.html), and [Smith's own story](https://www.nobelprize.org/prizes/economic-sciences/2002/smith/biographical/), about the class of Chamberlin.
- **Chamberlin and Smith:** [the double auction](https://web.stanford.edu/~niederle/doubleauction.pdf), Muriel Niederle, Stanford University.
- **The random traders:** Gode and Sunder, *Allocative efficiency of markets with zero-intelligence traders* (1993).

**Next:** [What should you bid?](../2_what_should_you_bid/what_should_you_bid.md), about a market with one guitar and many buyers.
