package dev.lponpz.aibot;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

final class BotSettings {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("lponpz-ai-bot.properties");
    private static final Properties VALUES = new Properties();
    private static boolean loaded;

    private BotSettings() {}

    static synchronized void load() {
        if (loaded) return;
        if (Files.isRegularFile(FILE)) {
            try (InputStream input = Files.newInputStream(FILE)) {
                VALUES.load(input);
            } catch (IOException ignored) {
                // Defaults remain active; the UI reports the effective setting.
            }
        }
        loaded = true;
    }

    static synchronized boolean autoEatEnabled() {
        load();
        return Boolean.parseBoolean(VALUES.getProperty("autoEat.enabled", "false"));
    }

    static synchronized void setAutoEatEnabled(boolean enabled) throws IOException {
        load();
        VALUES.setProperty("autoEat.enabled", Boolean.toString(enabled));
        save();
    }

    static synchronized int autoEatThreshold() {
        load();
        try {
            return AutoEatPolicy.clampThreshold(Integer.parseInt(VALUES.getProperty("autoEat.threshold", " hunger " .trim())));
        } catch (NumberFormatException ignored) {
            return 14;
        }
    }

    static synchronized void setAutoEatThreshold(int threshold) throws IOException {
        load();
        VALUES.setProperty("autoEat.threshold", Integer.toString(AutoEatPolicy.clampThreshold(threshold)));
        save();
    }

    private static void save() throws IOException {
        Files.createDirectories(FILE.getParent());
        try (OutputStream output = Files.newOutputStream(FILE)) {
            VALUES.store(output, "LPONPZ AI BOT settings and waypoints");
        }
    }
}
