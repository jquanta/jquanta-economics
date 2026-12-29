# JQuanta Economics

**Find out how people deal with money, and with each other, in Java.** Let your savings grow, open a market, win an auction, and find out if it's smart to be nice. Part of [Learn and play with science, in Java](https://jquanta.dev/).

| Exercise | Level | The question |
|---|---|---|
| [How much is patience worth?](exercises/docs/level-1/1_the_snowball/the_snowball.md) | 1 | You save €600 a year, in a jar or at a bank. How much does it matter after 30 years? |
| [Was everything cheaper in the past?](exercises/docs/level-1/2_cheaper_in_the_past/cheaper_in_the_past.md) | 1 | In 1970, bread cost 36 cents. Did it really get more expensive? |
| [Who decides the price?](exercises/docs/level-2/1_who_decides_the_price/who_decides_the_price.md) | 2 | Twelve people buy a bike, twelve sell one, and nobody is the boss. What will it cost? |
| [What should you bid?](exercises/docs/level-2/2_what_should_you_bid/what_should_you_bid.md) | 2 | A guitar is worth €60 to you. Do you bid €60? |
| [Why does the price of pigs go up and down?](exercises/docs/level-2/3_the_pig_cycle/the_pig_cycle.md) | 2 | Farmers look at the price of today, and are always a year too late. Does it ever end? |
| [How can everybody be smart, and everybody lose?](exercises/docs/level-3/1_smart_and_everybody_loses/smart_and_everybody_loses.md) | 3 | Two ice cream stands, and a lake with too many nets. Nobody makes a mistake, so what goes wrong? |
| [Is it smart to be nice?](exercises/docs/level-3/2_is_it_smart_to_be_nice/is_it_smart_to_be_nice.md) | 3 | In a game where cheating pays, which plan gets the most points after 200 rounds? |

- **Start:** open `exercises/src/main/java/jquanta/economics/exercises/level1/TheSnowball.java` and run it. You need Java 25 or newer.
- **To check that everything works:** `./mvnw test` in a terminal, or `.\mvnw test` on Windows. You need only Java: it gets Maven for you.
- **Library:** the folder `lib` knows money, interest, markets, auctions and games. The folder `visuals` shows them on the screen: a market with sliders, the table of a game, and a race of bars. [JQuanta Common](https://github.com/jquanta/jquanta-common) draws the charts.
- **Pages:** the [homepage](https://jquanta.dev/economics/) is `index.html`. There is also a page [for teachers](docs/for_teachers.md).
- **After changing the text:** `sh exercises/docs/make-html.sh` makes the pages again.

## Real data

All data are in `exercises/src/main/resources/data`, in a folder for each country, with a folder for each source in it. There, `SOURCE.md` tells where the data come from and what we changed, and `LICENSE.md` what you may do with them.

| Data | Area | Made by | License |
|---|---|---|---|
| [Inflation from 1965 to 2025, and the prices of food in 1970 and 2018](exercises/src/main/resources/data/netherlands/cbs/SOURCE.md) | The Netherlands | CBS | CC BY 4.0 |

The other exercises use invented numbers, and their pages say so.

## For parents and teachers

There is a solution for every exercise. To make cheating a bit less easy, they are not in this download, but on a separate branch: [`solutions`](https://github.com/jquanta/jquanta-economics/tree/solutions/exercises/src/main/java/jquanta/economics/exercises).

## Free to use

You may use, change and share the code and the texts under the [BSD 3-Clause license](LICENSE). The data have their own license, see the table above.
