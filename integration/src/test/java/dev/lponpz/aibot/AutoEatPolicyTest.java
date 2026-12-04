package dev.lponpz.aibot;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AutoEatPolicyTest {
    @Test
    void clampsThresholdToSupportedFoodRange() {
        assertEquals(1, AutoEatPolicy.clampThreshold(-5));
        assertEquals(14, AutoEatPolicy.clampThreshold(14));
        assertEquals(19, AutoEatPolicy.clampThreshold(25));
    }

    @Test
    void onlyEatsWhenEnabledAndAtOrBelowThreshold() {
        assertTrue(AutoEatPolicy.shouldEat(14, 14, true));
        assertTrue(AutoEatPolicy.shouldEat(8, 14, true));
        assertFalse(AutoEatPolicy.shouldEat(15, 14, true));
        assertFalse(AutoEatPolicy.shouldEat(8, 14, false));
    }

    @Test
    void neverRequestsEatingAtFullHunger() {
        assertFalse(AutoEatPolicy.shouldEat(20, 19, true));
    }

    @Test
    void thresholdIsClampedBeforeComparison() {
        assertTrue(AutoEatPolicy.shouldEat(1, -100, true));
        assertFalse(AutoEatPolicy.shouldEat(2, -100, true));
        assertTrue(AutoEatPolicy.shouldEat(19, 100, true));
    }
}
