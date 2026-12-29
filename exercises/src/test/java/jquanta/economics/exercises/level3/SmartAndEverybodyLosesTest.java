package jquanta.economics.exercises.level3;

import static jquanta.economics.exercises.level3.SmartAndEverybodyLoses.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks every number on the page of the exercise. */
public class SmartAndEverybodyLosesTest {

    @Test
    public void testSteps1And2() {
        assertEquals(1, bestRow(STANDS, 0));
        assertEquals(1, bestRow(STANDS, 1));
        assertEquals(List.of(new Place(1, 1)), stable(STANDS));
        assertEquals(2, stable(ROAD).size());
        assertEquals(List.of(), stable(HANDS));
        assertEquals(STANDS.equilibria().size(), stable(STANDS).size(), "The library finds the same");
    }

    @Test
    public void testStep3() {
        int[] counts = countStable(200_000, new Random(1));

        assertEquals(0.125, counts[0] / 200_000.0, 0.005);
        assertEquals(0.75, counts[1] / 200_000.0, 0.005);
        assertEquals(0.125, counts[2] / 200_000.0, 0.005);
    }

    @Test
    public void testStep4() {
        int[] nets = {30, 50, 60, 70, 100};
        int[] fish = {2700, 3500, 3600, 3500, 2000};
        for (int i = 0; i < nets.length; i++) {
            assertEquals(fish[i], nets[i] * perNet(nets[i]));
        }
        int[] fair = {12, 12, 12, 12, 12};
        assertEquals(720, fish(fair, 0));
        assertEquals(36, bestAnswer(fair, 0, 0));
        int[] one = {36, 12, 12, 12, 12};
        assertEquals(1296, fish(one, 0));
        assertEquals(432, fish(one, 1));
    }

    @Test
    public void testStep5() {
        int[] fishers = {1, 2, 3, 5, 11};
        int[] each = {60, 40, 30, 20, 10};
        int[] fish = {3600, 3200, 2700, 2000, 1100};
        for (int i = 0; i < fishers.length; i++) {
            int[] nets = untilNobodyChanges(fishers[i], 0);
            int all = Arrays.stream(nets).sum();
            assertTrue(Arrays.stream(nets).allMatch(n -> n == nets[0]));
            assertEquals(each[i], nets[0]);
            assertEquals(fish[i], all * perNet(all));
        }
        assertEquals(400, fish(untilNobodyChanges(5, 0), 0));
        assertNotNull(chart());
    }

    @Test
    public void testStep6() {
        int[] nets = untilNobodyChanges(5, 48);

        assertArrayEquals(new int[] {12, 12, 12, 12, 12}, nets);
        assertEquals(144, fish(nets, 0) - 48 * 12);
        assertEquals(576, 48 * 60 / 5);
    }
}
