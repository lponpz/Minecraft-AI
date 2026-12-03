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
        int width = 220, left = (this.width - width) / 2, top = this.height / 2;
        addDrawableChild(ButtonWidget.builder(Text.literal("Save current position as Home"),
                button -> saveCurrentPosition()).dimensions(left, top, width, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"),
                button -> close()).dimensions(left, top + 28, width, 20).build());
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
        context.drawCenteredTextWithShadow(textRenderer, title, center, height / 2 - 74, 0xFFFFFF);
        String status = client != null && client.player != null
                ? "Position: " + client.player.getBlockPos().toShortString()
                    + " | Dimension: " + client.world.getRegistryKey().getValue()
                : "Not in a world";
        context.drawCenteredTextWithShadow(textRenderer, status, center, height / 2 - 48, 0xC8D0D8);
        context.drawCenteredTextWithShadow(textRenderer, homeSummary, center, height / 2 - 30, 0xA7D8B0);
        context.drawCenteredTextWithShadow(textRenderer, message, center, height / 2 + 58, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                "This build reads your position and saves a local waypoint.",
                center, height / 2 + 76, 0x9099A3);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
