package jquanta.economics.games;

import static jquanta.economics.games.Move.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Random;
import jquanta.common.Probability;
import org.junit.jupiter.api.Test;

public class MatchTest {

    private static final Strategy ANGEL = (mine, theirs) -> COOPERATE;
    private static final Strategy DEVIL = (mine, theirs) -> DEFECT;

    @Test
    public void testPoints() {
        assertEquals(3, COOPERATE.pointsAgainst(COOPERATE));
        assertEquals(0, COOPERATE.pointsAgainst(DEFECT));
        assertEquals(5, DEFECT.pointsAgainst(COOPERATE));
        assertEquals(1, DEFECT.pointsAgainst(DEFECT));
    }

    @Test
    public void testMatch() {
        Match match = Match.play(ANGEL, DEVIL, 10);

        assertEquals(0, match.firstPoints());
        assertEquals(50, match.secondPoints());
    }

    @Test
    public void testBothSeeTheRightMoves() {
        // Does what the other one did in the last round
        Strategy copy = (mine, theirs) -> theirs.isEmpty() ? COOPERATE : theirs.getLast();
        Strategy startsBadly = (mine, theirs) -> mine.isEmpty() ? DEFECT : COOPERATE;

        Match match = Match.play(copy, startsBadly, 3);

        assertEquals(List.of(COOPERATE, DEFECT, COOPERATE), match.first());
        assertEquals(List.of(DEFECT, COOPERATE, COOPERATE), match.second());
    }

    @Test
    public void testMistakes() {
        Match always = Match.play(ANGEL, ANGEL, 5, new Probability(1), new Random(1));
        Match sometimes = Match.play(ANGEL, ANGEL, 10_000, new Probability(0.1), new Random(1));

        assertEquals(5, always.firstPoints());
        assertEquals(1000, sometimes.first().stream().filter(move -> move == DEFECT).count(), 150);
    }

    @Test
    public void testNobodyCanCheat() {
        Strategy cheater = (mine, theirs) -> {
            theirs.clear();
            return DEFECT;
        };

        assertThrows(UnsupportedOperationException.class, () -> Match.play(ANGEL, cheater, 3));
        assertThrows(IllegalArgumentException.class, () -> Match.play(ANGEL, ANGEL, 0));
        assertThrows(IllegalArgumentException.class, () -> new Match(List.of(DEFECT), List.of()));
    }
}
