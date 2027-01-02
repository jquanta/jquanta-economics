# What changed

Every version of JQuanta Economics, newest first. The version on top, with "Not released yet", is the one that is being made: add a line there for every change that you notice when you use it. Start a version with one sentence that sums it up: the page Development shows it on the line of that version.

## 0.1.0

Not released yet.

The first version, about money, markets, auctions and games.

### The exercises

- [How much is patience worth?](https://jquanta.dev/economics/exercises/docs/level-1/1_the_snowball/the_snowball.html): save for 30 years, in a jar and at a bank, and find out what interest on interest does.
- [Was everything cheaper in the past?](https://jquanta.dev/economics/exercises/docs/level-1/2_cheaper_in_the_past/cheaper_in_the_past.html): compare the real prices of 1970 and 2018 in the same money.
- [Who decides the price?](https://jquanta.dev/economics/exercises/docs/level-2/1_who_decides_the_price/who_decides_the_price.html): let 24 people trade bikes, and see how they find the price without a boss.
- [What should you bid?](https://jquanta.dev/economics/exercises/docs/level-2/2_what_should_you_bid/what_should_you_bid.html): find the best bid in two kinds of auctions, and learn why the winner often pays too much.
- [Why does the price of pigs go up and down?](https://jquanta.dev/economics/exercises/docs/level-2/3_the_pig_cycle/the_pig_cycle.html): simulate farmers who are always a year too late.
- [How can everybody be smart, and everybody lose?](https://jquanta.dev/economics/exercises/docs/level-3/1_smart_and_everybody_loses/smart_and_everybody_loses.html): find the places in a game where nobody wants to change, and save a lake.
- [Is it smart to be nice?](https://jquanta.dev/economics/exercises/docs/level-3/2_is_it_smart_to_be_nice/is_it_smart_to_be_nice.html): hold a tournament of the prisoner's dilemma.
- Every exercise starts with a question that you can guess, and tells how sure the answer is. All extra challenges have an answer.

### The website

- [The homepage](https://jquanta.dev/economics/) shows all exercises.
- [For teachers](https://jquanta.dev/economics/docs/for_teachers.html) shows which topics the exercises cover, and helps you choose an exercise, do it for real, and discuss it.
- On many exercise pages, the names of data and of ready-made code are links now. One click shows you the numbers or the code on GitHub.

### The library

- `Money` is an amount in whole cents that knows its currency. Euros and guilders don't mix by accident.
- `InterestRate` is how fast money grows in a year, and `Inflation` how much prices went up in every year.
- `Demand`, `Supply` and `Market` find the price at which people buy as much as others sell.
- `Bid`, `Auction` and `Sale` are two kinds of auctions with secret bids.
- `PayoffMatrix` is a game for two players, and finds its Nash equilibria. `Move`, `Strategy` and `Match` play the prisoner's dilemma.

### On the screen

- `MarketWindow` is a market with sliders, `PayoffWindow` shows step by step what clever players do, and `BarRace` is a race of bars.

### Uses

- Java 25, and JQuanta Common 0.7.0 for the charts and chances.
