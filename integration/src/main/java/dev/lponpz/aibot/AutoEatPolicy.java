package dev.lponpz.aibot;

/** Pure policy helpers shared by the client controller and unit tests. */
final class AutoEatPolicy {
    private AutoEatPolicy() {}

    static int clampThreshold(int threshold) {
        return Math.max(1, Math.min(19, threshold));
    }

    static boolean shouldEat(int foodLevel, int threshold, boolean enabled) {
        return enabled && foodLevel <= clampThreshold(threshold) && foodLevel < 20;
    }
}
