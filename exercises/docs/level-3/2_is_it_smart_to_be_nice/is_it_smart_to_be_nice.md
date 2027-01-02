# Is it smart to be nice?

**You play a game with somebody. You can work together, or think only of yourself. In one round, selfish is always better. But what if you meet each other 200 times?**

![Two players in seven rounds. Blue does in every round what red did in the round before. In round 2, red thinks only of itself, and blue does the same in round 3. What does red do in round 7?](rounds.svg)

- **Level:** 3, from about 17 years old
- **Economics:** the prisoner's dilemma, and games that you repeat
- **Java:** an interface with one method, lambdas, maps, and simulations
- **You get:** an empty file

It helps if you did [How can everybody be smart, and everybody lose?](../1_smart_and_everybody_loses/smart_and_everybody_loses.md) first.

This game is the *prisoner's dilemma*. In every round, both choose at the same time. You *cooperate* (work together) or you *defect* (think only of yourself). These are your points:

| | The other cooperates | The other defects |
|---|---|---|
| **You cooperate** | 3 | 0 |
| **You defect** | 5 | 1 |

Whatever the other does, you get more if you defect. But if both do that, both get 1 point instead of 3.

**Guess first:** everybody plays against everybody. Who gets the most points in the end: somebody who is **always nice**, somebody who is **always selfish**, or somebody who is **nice until you are not**?

## Step 1: six plans

In 1980, the political scientist Robert Axelrod asked researchers to send in a program that plays this game. All programs played against each other, 200 rounds each time. Which one would get the most points? You are going to do that again.

A plan is a [`Strategy`](https://github.com/jquanta/jquanta-economics/blob/master/lib/src/main/java/jquanta/economics/games/Strategy.java). It gets two lists, with your own moves and those of the other one until now, and says what you do next. So a lambda is enough:

```java
Strategy angel = (mine, theirs) -> Move.COOPERATE;
Strategy copycat = (mine, theirs) ->
        theirs.isEmpty() ? Move.COOPERATE : theirs.getLast();
```

The second one starts nicely, and then does what the other one did in the round before. It's called *tit for tat*.

Work in `exercises/src/main/java/jquanta/economics/exercises/level3/IsItSmartToBeNice.java`. Make these six, and put them in a `LinkedHashMap` with their names:

| Name | Plan |
|---|---|
| Always cooperate | The angel |
| Always defect | Thinks only of itself |
| Random | Tosses a coin in every round |
| Tit for tat | Does what you did in the last round |
| Grudger | Cooperates, until you defect once. After that, it never cooperates again |
| Forgiver | Like tit for tat, but if you defect, it forgives you once in three times |

Which of the six do you think is the best?

## Step 2: one match

Let tit for tat play 200 rounds against always defect:

```java
Match match = Match.play(copycat, meanie, 200);
System.out.println(match.firstPoints() + " " + match.secondPoints());
```

Who gets more points? Can tit for tat ever get more points than its opponent?

<details>
<summary>The answer</summary>

Tit for tat gets 199, and always defect 204.

No, tit for tat **never** gets more than its opponent. It only defects after the other one did, so it can be one step behind, but never ahead.

</details>

So tit for tat never wins a match. Is it a bad plan?

## Step 3: the tournament

Let everybody play against everybody, also against a copy of themselves. Play every match 200 times, because some plans use chance. Who has the most points for each round, on average?

<details>
<summary>The answer</summary>

| Plan | Points for each round |
|---|---|
| Grudger | **2.66** |
| Tit for tat | 2.54 |
| Forgiver | 2.44 |
| Always cooperate | 2.25 |
| Always defect | 2.24 |
| Random | 2.06 |

The winner is **nice until you are not**. The three best plans are never the first to defect, but they do something back. Always defect wins or draws every match, and still ends almost last.

If two nice plans meet, both get 3 points in every round. Always defect never gets that.

</details>

Now take out the three plans that react: tit for tat, the grudger and the forgiver. Who wins then?

<details>
<summary>The answer</summary>

**Always defect**, with 3.00. Random gets 2.25, and always cooperate only 1.50.

So being nice only pays if enough others do something back when somebody defects. The best plan depends on who else plays.

</details>

## Step 4: a small mistake

In real life, something goes wrong sometimes. You forget a birthday, or your message doesn't arrive. Let every move go wrong once in twenty times:

```java
Probability mistake = new Probability(0.05);
Match.play(first, second, 200, mistake, new Random());
```

Which plan suffers from that? First let two copies of tit for tat play against each other, and then two forgivers. How many points do they get for each round?

<details>
<summary>The answer</summary>

Two tit for tats: only **2.3** instead of 3. After one mistake, they take revenge on each other, again and again, until the next mistake stops it.

Two forgivers: **2.9**. They make up again soon.

</details>

And who wins the whole tournament now?

<details>
<summary>The answer</summary>

| Plan | Points for each round |
|---|---|
| Always defect | **2.29** |
| Grudger | 2.23 |
| Tit for tat | 2.13 |
| Random | 2.11 |
| Forgiver | 2.11 |
| Always cooperate | 1.93 |

Always defect! These numbers change a little every time, but the winner doesn't. One mistake, and the grudger is angry for ever. So the nice plans get far fewer points from each other.

</details>

Is that the end of being nice? No, because this tournament has only one round.

## Step 5: who is copied?

People look at who is doing well, and copy them. At the start, all six plans are used by the same number of people. In every generation:

**new part = old part × your points ÷ the average points**

Your points depend on whom you meet, so on how many there are of every plan. Play it for 60 generations without mistakes, and show it with a [`BarRace`](https://github.com/jquanta/jquanta-economics/blob/master/visuals/src/main/java/jquanta/economics/visuals/BarRace.java).

<details>
<summary>Hint</summary>

First, let every plan play against every plan, and keep the average points in a table of 6 by 6. Then you don't have to play any match again. The points of plan *i* are the sum of: the part of plan *j* × the points of *i* against *j*.

</details>

<details>
<summary>What the race should look like</summary>

![Six bars in generation 10. The grudger is the longest, then tit for tat and the forgiver. Always defect is almost gone](race.png)

</details>

<details>
<summary>The answer</summary>

| Plan | At the start | At the end |
|---|---|---|
| Grudger | 17% | 35% |
| Tit for tat | 17% | 28% |
| Forgiver | 17% | 23% |
| Always cooperate | 17% | 15% |
| Always defect | 17% | 0% |
| Random | 17% | 0% |

After 5 generations, only 8% always defect, and after 20, almost nobody. They live from people who let them win. When those are gone, they only have each other.

</details>

And with 5% mistakes, where always defect won the tournament? Play it for 200 generations.

<details>
<summary>The answer</summary>

After 200 generations, about **85%** are forgivers, and nobody always defects. Because of the mistakes, you can find anything from 80% to 90%.

In a world with mistakes, you need somebody who does something back, *and* who can forgive.

</details>

## Step 6: a town of neighbors

Now forget all the clever plans. People in a town of 99 by 99 houses don't remember anything. They always cooperate, or always defect. In every step:

1. Everybody plays with all eight neighbors, and also with themselves. You get 1 point for each of them who cooperates. If you defect, you get 1.85 points instead of 1.
2. Everybody looks at the neighbors and at themselves, and does what the one with the most points did.

At the start, everybody cooperates, except one person in the middle. You can draw it with `GridAnimation` from JQuanta Common. What do you see? And how many people cooperate in the end?

<details>
<summary>What it should look like</summary>

![A pattern like a carpet, the same on all sides, with blue people who cooperate and red ones who defect](town.png)

</details>

<details>
<summary>The answer</summary>

A pattern like a Persian carpet, that never stops changing. In the end, about **30%** cooperate. They live in groups, and help each other there.

Now try other numbers than 1.85. Up to about 1.7, almost everybody keeps cooperating.

</details>

So even without memory, being nice can survive, if you stay close to each other.

## So, is it smart?

After the tournaments, Axelrod looked at what the good plans had in common:

- They are *nice*: never the first to defect.
- They *do something back*, at once.
- They *forgive*.
- They are *clear*: the other one understands what you do.

## How sure is this?

- **Exact:** one match without chance, such as the 199 and 204 points of step 2. The town of step 6 is exact as well.
- **By chance:** the tournaments, because of the coin, the forgiver and the mistakes. The last decimal can be different for you.
- **From real sources:** the tournaments of Robert Axelrod. There were 14 programs in the first one, and one that played by chance. Tit for tat won, and also won the second time, against 62 others.
- **Our choice:** the six plans, 200 rounds, and 5% mistakes.

**Left out:**

- **Talking.** Real people can make a promise, or ask why you did something.
- **Walking away.** In real life, you can often choose with whom you play.
- **Everything that isn't a point.** People also help each other because they like to.

Be careful with the answer "tit for tat is the best". In your tournament, the grudger won. With other opponents, other plans win. There is no plan that is always the best.

## Extra challenges

- **Beat them all.** Make a seventh plan. Can you win the tournament without being the first to defect?
- **The last round.** If you know that round 200 is the last one, you can defect without a punishment. What happens if all plans do that? And then in round 199?
- **A small group.** Start step 5 with 95% always defect, and only 5% tit for tat, without mistakes. Who wins? How few nice people are enough?
- **Another start.** In the town, let everybody choose by chance at the start. How many people cooperate after 200 steps?

<details>
<summary>The answers</summary>

- **Beat them all:** if you are never the first to defect, you can end as high as the grudger, but **not higher**. With every nice plan, the grudger already gets 3 points in every round, and nice plans can't get more from each other. Only always defect and random are the first to defect. Against those two, it's best to defect for ever after that, and that is just what the grudger does.
- **The last round:** a grudger that defects only in round 200 gets about 0.01 point more than the real grudger, and wins. But if everybody does it, all get less: 598 points in a match instead of 600. And now everybody knows that round 200 is lost, so round 199 is the last one that counts. Then you can defect there too, and so on, back to round 1. That is why it helps if you *don't* know when it ends.
- **A small group:** **tit for tat** wins, and in the end everybody uses it. Even 3 of every 1000 people are enough. With 2 of every 1000, they lose. They get few points from the others, but many from each other.
- **Another start:** about **a third**, almost the same as before. But the beautiful carpet is gone.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The tournaments, and what they do not prove:** [Is Tit-for-Tat the answer?](https://pmc.ncbi.nlm.nih.gov/articles/PMC4520619), Rapoport, Seale and Colman (2015).
- **Nice, clear and forgiving:** [Prisoner's dilemma](https://plato.stanford.edu/archives/sum2008/entries/prisoner-dilemma/), Stanford Encyclopedia of Philosophy.
- **The town:** [Evolutionary games and spatial chaos](https://www.nature.com/articles/359826a0), Martin Nowak and Robert May (1992).

**Next:** this is the last exercise about economics, for now. Do you want to go on with clever choices? In JQuanta Maths, [Who won the vote?](https://jquanta.dev/maths/exercises/docs/level-2/8_who_won_the_vote/who_won_the_vote.html) shows that the winner can depend on how you count.
