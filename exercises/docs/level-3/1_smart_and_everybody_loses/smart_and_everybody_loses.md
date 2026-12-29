# How can everybody be smart, and everybody lose?

**Two ice cream stands are next to each other. If both ask €3, both earn €300 a day. A week later, both ask €2.50, and earn only €200. Nobody made a mistake. What happened?**

![Two ice cream stands next to each other. The blue one asks 3 euros and earns 100 euros a day. The green one asks 2.50 and earns 400 euros, because all customers go there. What will blue do tomorrow?](ice_cream.svg)

- **Level:** 3, from about 17 years old
- **Economics:** game theory, Nash equilibria, and the tragedy of the commons
- **Java:** two-dimensional tables, records, and a search for the best choice
- **You get:** a program with the table of the two stands

*Game theory* is about choices where the result also depends on what others choose. This is what the stands earn in a day. In every place, the first number is for you, and the second one for the other:

| | The other asks €3 | The other asks €2.50 |
|---|---|---|
| **You ask €3** | €300, €300 | €100, €400 |
| **You ask €2.50** | €400, €100 | €200, €200 |

What do you ask, if you don't know what the other one will do?

## Step 1: your best answer

Work in `exercises/src/main/java/jquanta/economics/exercises/level3/SmartAndEverybodyLoses.java`. The table is in `STANDS`, and `STANDS.at(0, 1).first()` is what you earn in the first row and the second column. Rows and columns count from 0.

Write a method `bestRow(game, column)`: your best choice, if you *know* what the other one does.

<details>
<summary>The answer</summary>

If the other one asks €3, ask €2.50: €400 is more than €300. If the other one asks €2.50, also ask €2.50: €200 is more than €100.

So it's always better to ask €2.50, whatever the other does. Such a choice is called a *dominant strategy*. The other stand thinks the same, and both end up with €200.

</details>

## Step 2: where nobody wants to move

Write a method that finds all *stable* places in a table: nobody can do better by changing only their own choice. Try it with the stands, and with these two games:

- **On the road.** You both drive on the left, or you both drive on the right: 1 point each. Otherwise, 0 points.
- **Rock paper scissors.** The winner gets 1 point, and the loser −1.

You can make such a table in one line. It has only *your* points, because both players are equal:

```java
PayoffMatrix road = PayoffMatrix.symmetric(List.of("Left", "Right"),
        new double[][] {{1, 0}, {0, 1}});
```

<details>
<summary>Hint</summary>

For every place, there are two questions. Is there another row in the same column where the *first* number is higher? And is there another column in the same row where the *second* number is higher? If both answers are no, the place is stable.

</details>

<details>
<summary>The answer</summary>

- **Stands:** one, where both ask €2.50. But both would like €3 and €3 better!
- **Road:** two. Left is as good as right, if everybody does the same. That is why the United Kingdom and France can both be happy.
- **Rock paper scissors:** none. Whatever you both choose, somebody wants to change.

</details>

Such a stable place is a *Nash equilibrium*, after the mathematician John Nash. The library can also find them, with `equilibria()`. Does it agree with you? You can see it happen with `new PayoffWindow("Two ice cream stands", STANDS).show()`:

![The table of the stands with arrows that point to the better choice. All arrows lead to the place where both ask a low price](payoffs.png)

## Step 3: any game at all

How often does a game have a stable place? Make 1,000,000 games with two choices for both players, and random numbers in the table. How many have 0, 1 or 2 stable places?

<details>
<summary>The answer</summary>

| Stable places | Games |
|---|---|
| 0 | 12.5% |
| 1 | 75% |
| 2 | 12.5% |

John Nash proved in 1950 that there is always an equilibrium, if you may also choose by chance. For rock paper scissors, that is what everybody does: choose each of them once in three times.

</details>

## Step 4: a lake for everybody

Five people live from fishing in the same lake. Everybody may put in as many nets as they want. But the more nets there are, the less each of them catches. In a season, one net catches

**120 − (the number of all nets)** kilograms.

With how many nets do you get the most fish out of the lake, all together?

<details>
<summary>The answer</summary>

| Nets | All fish |
|---|---|
| 30 | 2700 kg |
| 50 | 3500 kg |
| 60 | **3600 kg** |
| 70 | 3500 kg |
| 100 | 2000 kg |

With 60 nets. If you put in 100, you work harder, and catch less.

</details>

So they agree: everybody takes 12 nets, and gets 720 kg. A fair plan! Now you are one of the five. The others keep their promise. What is the best number of nets for *you*?

<details>
<summary>The answer</summary>

**36** nets. Then you catch 1296 kg instead of 720, and each of the others only 432 kg.

</details>

## Step 5: and then the others

The others see that, of course. Let the five take turns. In every turn, somebody takes one net more or one net less, if that is better for them. Go on until nobody wants to change. How much fish is there now? And what if there are 1, 2, 3 or 11 people?

<details>
<summary>The answer</summary>

| People | Nets each | All fish | Of what is possible |
|---|---|---|---|
| 1 | 60 | 3600 kg | 100% |
| 2 | 40 | 3200 kg | 89% |
| 3 | 30 | 2700 kg | 75% |
| 5 | 20 | 2000 kg | 56% |
| 11 | 10 | 1100 kg | 31% |

With five people, everybody gets 400 kg instead of 720. All of them have more nets, and all of them have less fish.

The person who puts in one more net gets all the extra fish, but the loss is for everybody. The more people there are, the less you notice your own damage.

</details>

<details>
<summary>What a chart could look like</summary>

![If they agree, there is always 3600 kg. If everybody chooses alone, the line falls from 3600 kg for one person to about 650 kg for twenty people](lake_chart.png)

</details>

This is called the *tragedy of the commons*. Commons are things that belong to everybody. It really happens: near Newfoundland in Canada, people had fished for cod for centuries. In July 1992, there was so little left that fishing was forbidden. About 30,000 people lost their work.

## Step 6: change the game

You can't change what people want. But you can change the rules. Suppose that the village asks a fee for every net, in fish. At the end of the season, it gives all that fish back, the same amount to everybody.

Which fee makes everybody choose 12 nets, without any promise?

<details>
<summary>The answer</summary>

**48 kg** for every net. Then nobody wants more than 12 nets. Everybody catches 720 kg, pays 576 kg, and gets 576 kg back.

48 kg is exactly the damage that your net does to the others: 1 kg less for each of their 48 nets.

</details>

This is the idea behind a price for CO₂. Who causes damage to others, pays for it, and then thinks about it.

A fee is not the only way. Elinor Ostrom visited people who had shared a forest, water or fish for hundreds of years, without a disaster. They made their own rules, and checked each other. Ostrom got the Nobel Prize in 2009, as the first woman in economics.

## How sure is this?

- **Proved:** the equilibria. In these games, nobody can do better alone.
- **Our choice:** the ice cream, and the lake with its 120. In a real lake, there is another problem as well: if you catch too many fish this year, fewer fish are born for the next year.
- **Not true for everybody:** real people are often nicer than this. Some keep a promise, even if it costs them something.
- **Only one time:** the stands and the fishers play once, and never think of tomorrow. That changes a lot. It is what the next exercise is about.

## Extra challenges

- **Three prices.** Give the stands a third choice, such as €2.75. Choose numbers that make sense. Where do they end up?
- **Find the formula.** With *n* people and no fee, how many nets does everybody take? Look at the table of step 5.
- **A lake that lives.** Let the fish have young every year: the fewer fish are left, the fewer new ones come. When is the lake empty?

<details>
<summary>The answer to the formula</summary>

120 ÷ (n + 1). With 5 people, that is 20.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-economics#for-parents-and-teachers).

## Where this comes from

- **The cod:** [Cod moratorium](https://www.heritage.nf.ca/articles/economy/moratorium.php), Heritage Newfoundland and Labrador.
- **Elinor Ostrom:** [the Nobel Prize of 2009](https://nobelprize.org/prizes/economic-sciences/2009/popular-information).
- **Equilibria:** [Nash equilibrium](https://en.wikipedia.org/wiki/Nash_equilibrium) on Wikipedia.

**Next:** [Is it smart to be nice?](../2_is_it_smart_to_be_nice/is_it_smart_to_be_nice.md), about the same choice, but 200 times.
