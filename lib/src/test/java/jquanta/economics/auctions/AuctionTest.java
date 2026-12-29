package jquanta.economics.auctions;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import jquanta.economics.money.Money;
import org.junit.jupiter.api.Test;

public class AuctionTest {

    private static final List<Bid> BIDS = List.of(new Bid("Bo", Money.euros(45)), new Bid("Ada", Money.euros(60)),
            new Bid("Cas", Money.euros(20)));

    @Test
    public void testTwoPrices() {
        assertEquals(new Sale("Ada", Money.euros(60)), Auction.FIRST_PRICE.sell(BIDS));
        assertEquals(new Sale("Ada", Money.euros(45)), Auction.SECOND_PRICE.sell(BIDS));
    }

    @Test
    public void testTheSameBid() {
        List<Bid> bids = List.of(new Bid("Bo", Money.euros(45)), new Bid("Ada", Money.euros(45)));

        assertEquals(new Sale("Bo", Money.euros(45)), Auction.SECOND_PRICE.sell(bids));
    }

    @Test
    public void testOneBidOrNone() {
        List<Bid> one = List.of(new Bid("Bo", Money.euros(45)));

        assertEquals(Money.ZERO, Auction.SECOND_PRICE.sell(one).price());
        assertEquals(Money.euros(45), Auction.FIRST_PRICE.sell(one).price());
        assertThrows(IllegalArgumentException.class, () -> Auction.FIRST_PRICE.sell(List.of()));
        assertThrows(IllegalArgumentException.class, () -> new Bid("Bo", Money.euros(-1)));
    }
}
