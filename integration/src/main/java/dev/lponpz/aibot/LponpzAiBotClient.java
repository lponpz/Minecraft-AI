package dev.lponpz.aibot;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class LponpzAiBotClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BotSettings.load();
        KeyBinding openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.lponpz_ai_bot.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_APOSTROPHE,
                "key.category.lponpz_ai_bot"
        ));

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof TitleScreen) {
                screen.addDrawableChild(ButtonWidget.builder(Text.literal("LPONPZ AI BOT"),
                                button -> client.setScreen(new CompanionScreen()))
                        .dimensions(scaledWidth / 2 - 100, scaledHeight - 52, 200, 20)
                        .build());
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.player != null) client.setScreen(new CompanionScreen());
            }
            AutoEatController.tick(client);
        });
    }
}
