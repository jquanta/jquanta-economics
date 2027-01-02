# What should you bid?

**A guitar is for sale. Everybody writes a bid on a piece of paper, and the highest one wins. For you, the guitar is worth €60. Do you write down €60?**

![A guitar, and three closed envelopes with a bid in each. One of them is yours. The highest bid wins, but what does the winner pay?](envelopes.svg)

- **Level:** 2, from about 15 years old
- **Economics:** auctions, and why the rules change what people do
- **Java:** an `enum`, lists, chance, and repeating a simulation
- **You get:** a program with two empty methods, and tests for them

If you win and pay €60, you have a guitar of €60, and you paid €60. So you won nothing. If you pay €45, you won €15.

There are two kinds of auctions, and you can use both:

- [`Auction.FIRST_PRICE`](https://github.com/jquanta/jquanta-economics/blob/master/lib/src/main/java/jquanta/economics/auctions/Auction.java#L20): the winner pays their own bid.
- [`Auction.SECOND_PRICE`](https://github.com/jquanta/jquanta-economics/blob/master/lib/src/main/java/jquanta/economics/auctions/Auction.java#L23): the winner pays the second-highest bid. That is the bid of the runner-up, the person who almost won. It sounds strange, but it exists.

**Guess first:** in the second kind of auction, what is your best bid: **less than €60**, **exactly €60** or **more than €60**?

## Step 1: pay what the runner-up bid

Two others want the guitar too. For each of them, it's worth something between €0 and €100, and every amount is just as likely. They write down exactly what it's worth for them.

Open `exercises/src/main/java/jquanta/economics/exercises/level2/WhatShouldYouBid.java`. Finish `profit` and `averageProfit`. Then try bids of €20, €30, up to €90, with `Auction.SECOND_PRICE`. Play each of them 1,000,000 times. Which bid is the best?

<details>
<summary>Hint</summary>

For each auction, make a list with your own bid and the bids of the others, `new Bid("Player 1", randomWorth(random))`. Then `auction.sell(bids)` tells who wins, and what they pay.

</details>

<details>
<summary>The answer</summary>

| Your bid | You win on average |
|---|---|
| €20 | €1.87 |
| €30 | €3.60 |
| €40 | €5.33 |
| €50 | €6.67 |
| €60 | **€7.20** |
| €70 | €6.53 |
| €80 | €4.27 |
| €90 | €0.00 |

So write down what it's worth for you: **exactly €60**.

</details>

Can you explain why, without a computer? What changes if you bid €50, and what if you bid €70?

<details>
<summary>The answer</summary>

Your bid doesn't change what you pay. It only changes *if* you win.

- With €50, you lose if somebody else bids €55. You would have liked to win that one, for €55.
- With €70, you also win if somebody else bids €65. Then you pay €65 for something of €60.

This is always true, whatever the others do. So you can be honest, and you don't have to think about the others at all.

</details>

## Step 2: pay what you bid

Now use `Auction.FIRST_PRICE`. What is the best bid? Draw both kinds of auctions in one chart.

<details>
<summary>What the chart should look like</summary>

![Two curves. If you pay the second bid, the top is at 60 euros. If you pay your own bid, the top is at 40 euros, and it goes below zero after 60 euros](bid_chart.png)

</details>

<details>
<summary>The answer</summary>

| Your bid | You win on average |
|---|---|
| €20 | €1.60 |
| €30 | €2.70 |
| €40 | **€3.20** |
| €50 | €2.50 |
| €60 | €0.00 |
| €70 | −€4.90 |

About **€40**. With a lower bid, you pay less, but you don't win often. With €60, you win more often, but it brings you nothing.

</details>

## Step 3: more people

What is the best bid against 1, 4 or 9 others? You can play it, but you can also calculate it. How large is the chance that everybody else bids less than you?

<details>
<summary>Hint</summary>

If you bid €40, the chance that one other person bids less is 40 of 100. For two others, it's 0.4 × 0.4. Multiply that chance by what you win.

</details>

<details>
<summary>The answer</summary>

| Others | Your best bid |
|---|---|
| 1 | €30 |
| 2 | €40 |
| 4 | €48 |
| 9 | €54 |

With 2 others, you bid 2/3 of what it's worth, and with 9 others 9/10. The more people there are, the closer you must come to €60.

</details>

But wait. The others are not silly. They also pay their own bid, so they will also bid less! Is €40 still the best, if both others bid 2/3 of what the guitar is worth for them?

<details>
<summary>The answer</summary>

Yes, **€40** is still the best. Now you win **€7.20** on average.

If everybody bids 2/3, nobody wants to change that. Such a situation is called a *Nash equilibrium*, after the mathematician John Nash. You find out more in [How can everybody be smart, and everybody lose?](../../level-3/1_smart_and_everybody_loses/smart_and_everybody_loses.md)

Did you see that €7.20 before? Go back to step 1.

</details>

## Step 4: be the seller

Now it's your guitar. Which kind of auction do you choose, if you want as much money as possible? Think first. In one, you get the highest bid. In the other, only the second one.

Play both with 2, 3, 5 and 10 bidders. Everybody does the smartest thing: they are honest in one auction, and bid less in the other.

<details>
<summary>The answer</summary>

| Bidders | Second price | First price |
|---|---|---|
| 2 | €33.33 | €33.33 |
| 3 | €50.00 | €50.00 |
| 5 | €66.67 | €66.67 |
| 10 | €81.82 | €81.82 |

**It makes no difference!** In the first-price auction you get the highest bid, but everybody bids less. On average, that is exactly the same. William Vickrey found this in 1961, and later got a Nobel Prize.

What does help, is finding more bidders.

</details>

At a Dutch flower auction, a clock runs from a high price down to zero. Who presses the button first, gets the flowers for that price. Which of the two auctions is that?

<details>
<summary>The answer</summary>

**First price.** You must decide when you press, without knowing when the others would. So you have the same problem as with a paper, and you do the same.

</details>

## Step 5: the jar of coins

Now something else is for sale: a jar full of coins. There is €80 in it, but nobody knows that. Everybody looks at the jar and guesses. The guesses are right on average, but each of them is wrong by about €20:

```java
double guess = Math.max(0, 80 + 20 * random.nextGaussian());
```

Everybody bids their guess, and the winner pays their own bid. What does the winner pay on average, with 1, 2, 5, 10 and 30 bidders?

<details>
<summary>The answer</summary>

| Bidders | The winner pays |
|---|---|
| 1 | €80.00 |
| 2 | €91.28 |
| 5 | €103.26 |
| 10 | €110.78 |
| 30 | €120.86 |

The winner pays far too much. All guesses together are right, but the winner is always somebody who guessed too high.

</details>

This is called the *winner's curse*. Two researchers did it with real students, and jars with $8 in them. They wrote about it in 1983. The students guessed $5.13 on average, so far too low. But the average winner paid $10.01!

What should you do if you win such a jar with your bid, and 29 others bid less than you?

<details>
<summary>The answer</summary>

Think about that *before* you bid. If you win, you probably guessed too high. So bid clearly less than your guess, and even less if there are many others. With the guitar, that wasn't needed: you knew what it was worth for you.

</details>

## How sure is this?

- **Exact:** it's best to be honest in a second-price auction, whatever the others do. The best bids of step 3 are exact as well.
- **By chance:** what you win on average. With 1,000,000 auctions, it's usually only a few cents wrong.
- **From real sources:** the students and their jars, the stamps, and the clock for the flowers.
- **Our choice:** what the guitar is worth, that every amount from €0 to €100 is just as likely, and the jar with €80 and guesses that are about €20 wrong.

**Left out:**

- **Fear.** People who don't like risks bid more in a first-price auction. Then the seller gets more there.
- **People who know more than others,** for example because they looked inside the guitar.
- **Secret plans.** In real life, bidders sometimes agree with each other who will win.

So both auctions only bring in the same with our rules. With real people, a seller has to think about all three.

## Extra challenges

- **A lowest price.** The guitar stays yours if nobody bids at least €50. Does it help you, with one or two bidders?
- **Repair the curse.** How much must everybody take off their guess, so that the winner of the jar pays €80 on average? Try 5 and 30 bidders.
- **Everybody pays.** The highest bid wins, but *everybody* must pay their bid. What would you bid against two others, if they are honest? And if they bid 2/3 × worth³ ÷ 100²?

<details>
<summary>The answers</summary>

- **A lowest price:** we took the auction where the winner pays the second bid, or €50 if that is more. With one bidder, you get **€25** on average instead of nothing. With two, it's **€41.67** instead of €33.33. But sometimes you keep the guitar: with one bidder, half of the time. With ten bidders, it makes hardly any difference.
- **Repair the curse:** about **€23** with 5 bidders, and about **€41** with 30 bidders. That is just how much the winner paid too much.
- **Everybody pays:** if the others are honest, bid **nothing**: every other bid loses money on average. If they use the formula, use it too. With a guitar of €60, you bid **€14.40**, and win €7.20 on average. Did you see that number before? The seller also gets €50 on average again, just like in step 4 with 3 bidders.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **Vickrey:** [Vickrey auction](https://en.wikipedia.org/wiki/Vickrey_auction) on Wikipedia, and [the Nobel Prize of 1996](https://www.nobelprize.org/prizes/economic-sciences/1996/vickrey/facts/). Stamp collectors have used this auction since 1893.
- **The clock:** [How the clocks of Royal FloraHolland work](https://thursd.com/articles/floriculture-explained-how-the-clocks-of-royal-floraholland-work), Thursd.
- **The jars:** [The winner's curse](https://futilitycloset.com/2015/02/28/the-winners-curse), Futility Closet, about the [experiment of Max Bazerman and William Samuelson](https://www.cs.princeton.edu/courses/archive/spr10/cos444/papers/BazermanSamuelson83.pdf) (1983).
- **More about auctions:** [the Nobel Prize of 2020](https://www.nobelprize.org/prizes/economic-sciences/2020/press-release/).

**Next:** [Why does the price of pigs go up and down?](../3_the_pig_cycle/the_pig_cycle.md), about farmers who are always a year too late.
