# For teachers: choose an economics exercise

**Seven exercises in which students answer a question about money, markets and cooperation, with a program of their own. This page helps you choose one, prepare it and discuss it.**

**Read first:** [For teachers and parents](https://jquanta.dev/docs/for_teachers.html) has everything that is the same for every subject: how you can help, how to install it, and what the three levels mean.

**On this page:** [Where to start](#where-to-start) · [What is different here](#what-is-different-here) · [What it covers](#what-it-covers) · [Choose an exercise](#choose-an-exercise) · [Do it for real](#do-it-for-real) · [Questions to discuss](#questions-to-discuss) · [Solutions and tests](#solutions-and-tests)

## Where to start

- **They are new to Java:** begin with [The race](https://jquanta.dev/physics/exercises/docs/level-1/1_the_race/the_race.html) in JQuanta Physics. That program is almost finished. After that, do How much is patience worth?: most methods are one loop.
- **They know some Java:** choose what fits your lesson. Level 2 and 3 don't need level 1.

**The maths:** level 1 needs percentages. Level 2 needs averages, chance and straight lines. Level 3 needs tables, averages and chance. Nobody needs a formula from an economics book.

## What is different here

**People are not atoms.** A stone always falls in the same way, but people learn, talk and change their minds. So every page tells which rules the people in the program follow, and what real people do differently.

**The program doesn't know what is fair.** It can tell what a law does to a price, and who gets a bike. If that is good, is a question for a discussion. The pages keep the two apart.

**Money can be a sensitive subject.** Some students have savings, and some live in a family with debts. Use the invented people on the pages, and don't ask students about money at home. How much is patience worth? is not advice about saving or shares.

**Most numbers are invented.** They are chosen so that you see the idea. Only the prices in Was everything cheaper in the past? are measured: [the table on GitHub](https://github.com/jquanta/jquanta-economics#real-data) shows who made them. Everything works without internet after the first run.

## What it covers

The topics below come back in most economics courses at school. An exercise shows one part of a topic, and doesn't replace a chapter. Game theory and auctions are extra: many schools don't teach them.

| Topic | Exercises | In the library |
|---|---|---|
| Saving, debts and interest | [How much is patience worth?](../exercises/docs/level-1/1_the_snowball/the_snowball.md) | `Money`, `InterestRate` |
| Inflation, and what money is worth | [Was everything cheaper in the past?](../exercises/docs/level-1/2_cheaper_in_the_past/cheaper_in_the_past.md), and step 6 of [How much is patience worth?](../exercises/docs/level-1/1_the_snowball/the_snowball.md) | `Inflation`, `Currency` |
| Supply, demand and the balance | [Who decides the price?](../exercises/docs/level-2/1_who_decides_the_price/who_decides_the_price.md) | `Demand`, `Supply`, `Market` |
| A highest price, and a tax | [Who decides the price?](../exercises/docs/level-2/1_who_decides_the_price/who_decides_the_price.md) | `MarketWindow` |
| Markets that react too late | [Why does the price of pigs go up and down?](../exercises/docs/level-2/3_the_pig_cycle/the_pig_cycle.md) | `Market` |
| Auctions | [What should you bid?](../exercises/docs/level-2/2_what_should_you_bid/what_should_you_bid.md) | `Bid`, `Auction`, `Sale` |
| Games, and the Nash equilibrium | [How can everybody be smart, and everybody lose?](../exercises/docs/level-3/1_smart_and_everybody_loses/smart_and_everybody_loses.md) | `PayoffMatrix`, `PayoffWindow` |
| Things that belong to everybody | [How can everybody be smart, and everybody lose?](../exercises/docs/level-3/1_smart_and_everybody_loses/smart_and_everybody_loses.md) |  |
| Working together | [Is it smart to be nice?](../exercises/docs/level-3/2_is_it_smart_to_be_nice/is_it_smart_to_be_nice.md) | `Move`, `Strategy`, `Match` |
| **Not yet** | Work and wages, companies with power, banks, trade between countries, unemployment, what a government does with its money |  |

**In other subjects:** [The average income](https://jquanta.dev/maths/exercises/docs/statistics/1_the_average_income/the_average_income.html), [Who won the vote?](https://jquanta.dev/maths/exercises/docs/level-2/8_who_won_the_vote/who_won_the_vote.html) and [The best room](https://jquanta.dev/maths/exercises/docs/level-2/9_the_best_room/the_best_room.html) in maths, and [When do you charge the car?](https://jquanta.dev/energy/exercises/docs/level-1/2_charge_the_car/charge_the_car.html) in energy, about a price that changes every hour.

## Choose an exercise

Short on time? After the step in the last column, students have the answer to the main question.

### Level 1: from about 13 years old

| Exercise | Economics | Java | Stop after |
|---|---|---|---|
| [1. How much is patience worth?](../exercises/docs/level-1/1_the_snowball/the_snowball.md) | Interest, and interest on interest | `for`, `while`, a chart | Step 3 |
| [2. Was everything cheaper in the past?](../exercises/docs/level-1/2_cheaper_in_the_past/cheaper_in_the_past.md) | Inflation, real prices | A loop that multiplies, a list of records | Step 4 |

### Level 2: from about 15 years old

| Exercise | Economics | Java | Stop after |
|---|---|---|---|
| [1. Who decides the price?](../exercises/docs/level-2/1_who_decides_the_price/who_decides_the_price.md) | Supply and demand, a price limit, a tax | Lists, a `record`, a simulation with chance | Step 4 |
| [2. What should you bid?](../exercises/docs/level-2/2_what_should_you_bid/what_should_you_bid.md) | Auctions, the winner's curse | An `enum`, lists, a simulation with chance | Step 3 |
| [3. Why does the price of pigs go up and down?](../exercises/docs/level-2/3_the_pig_cycle/the_pig_cycle.md) | A market with a delay, what people expect | Records, a simulation in steps, a chart | Step 4 |

### Level 3: from about 17 years old

| Exercise | Economics | Java | Stop after |
|---|---|---|---|
| [1. How can everybody be smart, and everybody lose?](../exercises/docs/level-3/1_smart_and_everybody_loses/smart_and_everybody_loses.md) | Nash equilibrium, dominant strategy, the commons | Loops in loops, a search, arrays | Step 2, or step 5 for the lake |
| [2. Is it smart to be nice?](../exercises/docs/level-3/2_is_it_smart_to_be_nice/is_it_smart_to_be_nice.md) | The prisoner's dilemma, many times | An interface, lambdas, a `Map`, simulations | Step 3 |

**Do these first:** it helps to do

- How much is patience worth? before Was everything cheaper in the past?, because both multiply year after year
- Who decides the price? before Why does the price of pigs go up and down?
- How can everybody be smart, and everybody lose? before Is it smart to be nice?

## Do it for real

| Exercise | What you do | What you need |
|---|---|---|
| How much is patience worth? | Put 1 grain of rice on the first square of a chessboard, 2 on the second, 4 on the third. Everybody guesses at which square the bag is empty | A chessboard, a bag of rice |
| Was everything cheaper in the past? | Ask a grandparent or a neighbor what three things cost when they were young. Calculate it in money of today | Somebody with a good memory |
| Who decides the price? | Give half of the class a card with a highest price, and the other half one with a lowest price. Trade two by two first, and then out loud. Write every price on the board | Cards |
| What should you bid? | Fill a jar with coins, and let everybody write down a guess and a bid. Compare the average guess with the winning bid. Nobody really pays | A jar, coins, paper |
| Why does the price of pigs go up and down? | Everybody is a farmer, and secretly writes down 0, 1 or 2 pigs. Count them, and call out the price: many pigs, low price. Play ten rounds | Paper |
| How can everybody be smart, and everybody lose? | Put 20 counters in a bowl for a group of four. Everybody may take some. What is left, doubles, up to 20. Play five rounds without talking, and then again with talking | A bowl, counters |
| Is it smart to be nice? | Play ten rounds in pairs with a red and a green card. Then change partners, and tell everybody how the other one played | Two cards for every student |

## Questions to discuss

**Guess, and then be surprised**

- **How much is patience worth?, step 5:** Anna saves four times less than Ben, and can still end with more. When?
- **Who decides the price?, step 4:** the people shout random prices, and it still works. What makes this market smart, if the people are not?
- **What should you bid?, step 4:** the seller gets as much from the second bid as from the first. How is that possible?
- **Is it smart to be nice?, step 2:** tit for tat never wins a match. How can it be one of the best in the tournament?

**Can you trust the numbers?**

- **How much is patience worth?:** stories on the internet often use 7% or 10%. Why?
- **Was everything cheaper in the past?, step 4:** almost all food got cheaper. Why do many people feel that everything gets more expensive?
- **Why does the price of pigs go up and down?:** the model has a wave of two years, and the real one takes three to four. Is it a useful model?
- **Is it smart to be nice?, step 3:** the winner depends on who plays. What does that mean for a book that tells you the best plan?

**What would you choose?**

- **Who decides the price?, step 5:** the mayor wants cheap bikes. Is there a better way to help people with little money? Who pays for it?
- **How can everybody be smart, and everybody lose?, step 6:** a fee, a rule of the village, or a promise. What would work in your street, and what in the whole world?
- **How can everybody be smart, and everybody lose?:** where do you see a lake with too many nets in your own school?
- **Is it smart to be nice?, step 4:** when do you forgive somebody, and when not?

## Solutions and tests

The complete programs are on the branch `solutions`: [see the solutions](https://github.com/jquanta/jquanta-economics/tree/solutions/exercises/src/main/java/jquanta/economics/exercises), in a folder for each level, [see their tests](https://github.com/jquanta/jquanta-economics/tree/solutions/exercises/src/test/java/jquanta/economics/exercises), or [download everything](https://github.com/jquanta/jquanta-economics/archive/refs/heads/solutions.zip) to run them yourself.

**Tests for students:** the exercises of level 1 and 2 come with tests, which students switch on themselves. In level 3, students design the program on their own. The tests for those are on the branch `solutions`.
