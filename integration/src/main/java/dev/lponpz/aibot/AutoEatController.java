package dev.lponpz.aibot;

import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

final class AutoEatController {
    private static int originalSlot = -1;
    private static String status = "Auto Eat is off";

    private AutoEatController() {}

    static void tick(MinecraftClient client) {
        if (!BotSettings.autoEatEnabled()) {
            restoreSlot(client);
            status = "Auto Eat is off";
            return;
        }
        if (client.player == null || client.world == null || client.interactionManager == null) {
            status = "Waiting for a world";
            return;
        }

        if (originalSlot >= 0) {
            if (client.player.isUsingItem()) {
                status = "Eating";
                return;
            }
            restoreSlot(client);
        } else if (client.player.isUsingItem()) {
            status = "Waiting for current item use";
            return;
        }

        int food = client.player.getHungerManager().getFoodLevel();
        int threshold = BotSettings.autoEatThreshold();
        if (!AutoEatPolicy.shouldEat(food, threshold, true)) {
            status = "Enabled · hunger " + food + "/20";
            return;
        }

        int selected = client.player.getInventory().getSelectedSlot();
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = client.player.getInventory().getStack(slot);
            if (!stack.isEmpty() && stack.get(DataComponentTypes.FOOD) != null) {
                originalSlot = selected;
                client.player.getInventory().setSelectedSlot(slot);
                client.interactionManager.interactItem(client.player, Hand.MAIN_HAND);
                status = "Trying to eat " + stack.getName().getString();
                return;
            }
        }
        status = "No food in hotbar";
    }

    static String status() {
        return status;
    }

    private static void restoreSlot(MinecraftClient client) {
        if (originalSlot >= 0 && client.player != null) {
            client.player.getInventory().setSelectedSlot(originalSlot);
        }
        originalSlot = -1;
    }
}
