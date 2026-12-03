package dev.lponpz.aibot;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.math.BlockPos;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

final class WaypointStore {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("lponpz-ai-bot.properties");
    private WaypointStore() {}

    static void saveHome(BlockPos pos, String dimension) throws IOException {
        Properties properties = load();
        properties.setProperty("home.x", Integer.toString(pos.getX()));
        properties.setProperty("home.y", Integer.toString(pos.getY()));
        properties.setProperty("home.z", Integer.toString(pos.getZ()));
        properties.setProperty("home.dimension", dimension);
        properties.setProperty("home.name", "Home");
        Files.createDirectories(FILE.getParent());
        try (OutputStream output = Files.newOutputStream(FILE)) {
            properties.store(output, "LPONPZ AI BOT waypoints");
        }
    }

    static String homeSummary() {
        try {
            Properties p = load();
            if (!p.containsKey("home.x")) return "No saved home waypoint";
            return String.format("%s: %s, %s, %s (%s)", p.getProperty("home.name", "Home"),
                    p.getProperty("home.x"), p.getProperty("home.y"), p.getProperty("home.z"),
                    p.getProperty("home.dimension", "unknown"));
        } catch (IOException ignored) {
            return "No saved home waypoint";
        }
    }

    private static Properties load() throws IOException {
        Properties p = new Properties();
        if (Files.isRegularFile(FILE)) {
            try (InputStream input = Files.newInputStream(FILE)) { p.load(input); }
        }
        return p;
    }
}
