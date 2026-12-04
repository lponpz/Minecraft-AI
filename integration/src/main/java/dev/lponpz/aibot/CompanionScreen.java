package dev.lponpz.aibot;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

import java.io.IOException;

public final class CompanionScreen extends Screen {
    private String message = "Companion ready";
    private String homeSummary = WaypointStore.homeSummary();

    public CompanionScreen() { super(Text.literal("LPONPZ AI BOT")); }

    @Override
    protected void init() {
        int width = 240, left = (this.width - width) / 2, top = this.height / 2 - 12;
        addDrawableChild(ButtonWidget.builder(autoEatLabel(), button -> toggleAutoEat())
                .dimensions(left, top, width, 20).build());
        addDrawableChild(ButtonWidget.builder(thresholdLabel(), button -> changeThreshold())
                .dimensions(left, top + 24, width, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Save current position as Home"),
                button -> saveCurrentPosition()).dimensions(left, top + 48, width, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"),
                button -> close()).dimensions(left, top + 72, width, 20).build());
    }

    private Text autoEatLabel() {
        return Text.literal("Auto Eat: " + (BotSettings.autoEatEnabled() ? "ON" : "OFF"));
    }

    private Text thresholdLabel() {
        return Text.literal("Eat when hunger ≤ " + BotSettings.autoEatThreshold());
    }

    private void toggleAutoEat() {
        try {
            BotSettings.setAutoEatEnabled(!BotSettings.autoEatEnabled());
            message = "Auto Eat setting saved";
        } catch (IOException exception) {
            message = "Could not save setting: " + exception.getMessage();
        }
        clearAndInit();
    }

    private void changeThreshold() {
        int next = BotSettings.autoEatThreshold() + 2;
        if (next > 19) next = 5;
        try {
            BotSettings.setAutoEatThreshold(next);
            message = "Hunger threshold saved";
        } catch (IOException exception) {
            message = "Could not save setting: " + exception.getMessage();
        }
        clearAndInit();
    }

    private void saveCurrentPosition() {
        if (client == null || client.player == null || client.world == null) {
            message = "Join a world before saving a waypoint";
            return;
        }
        BlockPos pos = client.player.getBlockPos();
        String dimension = client.world.getRegistryKey().getValue().toString();
        try {
            WaypointStore.saveHome(pos, dimension);
            homeSummary = WaypointStore.homeSummary();
            message = "Home waypoint saved";
        } catch (IOException exception) {
            message = "Could not save waypoint: " + exception.getMessage();
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int center = width / 2;
        context.drawCenteredTextWithShadow(textRenderer, title, center, height / 2 - 94, 0xFFFFFF);
        String status = client != null && client.player != null
                ? "Position: " + client.player.getBlockPos().toShortString()
                    + " | Dimension: " + client.world.getRegistryKey().getValue()
                : "Not in a world";
        context.drawCenteredTextWithShadow(textRenderer, status, center, height / 2 - 70, 0xC8D0D8);
        context.drawCenteredTextWithShadow(textRenderer, homeSummary, center, height / 2 - 54, 0xA7D8B0);
        context.drawCenteredTextWithShadow(textRenderer, "Auto Eat: " + AutoEatController.status(),
                center, height / 2 + 92, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, message, center, height / 2 + 108, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
