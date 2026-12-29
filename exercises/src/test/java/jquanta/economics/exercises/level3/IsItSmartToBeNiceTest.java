package jquanta.economics.exercises.level3;

import static jquanta.economics.exercises.level3.IsItSmartToBeNice.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;
import java.util.Random;
import jquanta.common.Probability;
import jquanta.economics.games.Match;
import jquanta.economics.games.Strategy;
import org.junit.jupiter.api.Test;

/** Checks every number on the page of the exercise. */
public class IsItSmartToBeNiceTest {

    private static final Probability MISTAKES = new Probability(0.05);
    private final Random random = new Random(1);
    private final Map<String, Strategy> all = strategies(random);

    @Test
    public void testStep2() {
        Match match = Match.play(all.get("Tit for tat"), all.get("Always defect"), ROUNDS);

        assertEquals(199, match.firstPoints());
        assertEquals(204, match.secondPoints());
    }

    @Test
    public void testTitForTatNeverWins() {
        for (Strategy other : all.values()) {
            Match match = Match.play(all.get("Tit for tat"), other, ROUNDS);
            assertTrue(match.firstPoints() <= match.secondPoints());
        }
    }

    @Test
    public void testStep3() {
        Map<String, Double> points = tournament(all, NEVER, 200, random);
        Map<String, Double> page = Map.of("Grudger", 2.66, "Tit for tat", 2.54, "Forgiver", 2.44, "Always cooperate", 2.25,
                "Always defect", 2.24, "Random", 2.06);

        page.forEach((name, expected) -> assertEquals(expected, points.get(name), 0.02, name));
    }

    @Test
    public void testWithoutPunishment() {
        Map<String, Double> points = tournament(only(all, "Always cooperate", "Always defect", "Random"), NEVER, 200, random);

        assertEquals(3.00, points.get("Always defect"), 0.02);
        assertEquals(1.50, points.get("Always cooperate"), 0.02);
        assertEquals(2.25, points.get("Random"), 0.02);
    }

    @Test
    public void testStep4() {
        Strategy copycat = all.get("Tit for tat");
        Strategy forgiver = all.get("Forgiver");

        assertEquals(2.3, average(copycat, copycat, MISTAKES, random), 0.05);
        assertEquals(2.9, average(forgiver, forgiver, MISTAKES, random), 0.05);
        assertEquals("Always defect", winner(tournament(all, MISTAKES, 200, random)));
    }

    private static String winner(Map<String, Double> points) {
        return points.entrySet().stream().max(Map.Entry.comparingByValue()).orElseThrow().getKey();
    }

    @Test
    public void testStep5() {
        Map<String, List<Double>> history = evolve(all, 60, NEVER, random);

        assertEquals(0.079, history.get("Always defect").get(5), 0.01);
        assertTrue(history.get("Always defect").get(20) < 0.001);
        assertEquals(0.35, history.get("Grudger").getLast(), 0.02);
        assertNotNull(race(history));

        Map<String, List<Double>> wrong = evolve(all, 200, MISTAKES, random);
        assertTrue(wrong.get("Always defect").getLast() < 0.01);
        assertTrue(wrong.get("Forgiver").getLast() > 0.7);
    }

    @Test
    public void testStep6() {
        assertEquals(1, cooperating(1.3, 100), 0.01);
        assertEquals(0.3, cooperating(1.85, 200), 0.1);
        assertNotNull(grid(1.85));
    }
}
