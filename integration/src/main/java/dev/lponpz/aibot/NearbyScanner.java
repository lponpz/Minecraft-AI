package dev.lponpz.aibot;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.util.math.BlockPos;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

final class NearbyScanner {
    private static final double SEARCH_RADIUS = 48.0;

    private NearbyScanner() {}

    static String findDroppedItems(MinecraftClient client, String requestedName) {
        if (!ready(client)) return "Join a world before searching";
        String needle = requestedName == null ? "" : requestedName.trim().toLowerCase(Locale.ROOT);
        List<ItemEntity> matches = client.world.getEntitiesByClass(
                ItemEntity.class,
                client.player.getBoundingBox().expand(SEARCH_RADIUS),
                item -> !item.getStack().isEmpty()
                        && (needle.isEmpty() || item.getStack().getName().getString()
                        .toLowerCase(Locale.ROOT).contains(needle))
        );
        return nearest(matches.stream()
                .min(Comparator.comparingDouble(entity -> entity.squaredDistanceTo(client.player)))
                .orElse(null), client);
    }

    static String findAnimals(MinecraftClient client) {
        if (!ready(client)) return "Join a world before searching";
        List<AnimalEntity> matches = client.world.getEntitiesByClass(
                AnimalEntity.class,
                client.player.getBoundingBox().expand(SEARCH_RADIUS),
                animal -> animal.isAlive()
        );
        AnimalEntity nearest = matches.stream()
                .min(Comparator.comparingDouble(entity -> entity.squaredDistanceTo(client.player)))
                .orElse(null);
        return nearest(nearest, client);
    }

    static String findMobs(MinecraftClient client) {
        if (!ready(client)) return "Join a world before searching";
        List<MobEntity> matches = client.world.getEntitiesByClass(
                MobEntity.class,
                client.player.getBoundingBox().expand(SEARCH_RADIUS),
                mob -> mob.isAlive()
        );
        MobEntity nearest = matches.stream()
                .min(Comparator.comparingDouble(entity -> entity.squaredDistanceTo(client.player)))
                .orElse(null);
        return nearest(nearest, client);
    }

    private static boolean ready(MinecraftClient client) {
        return client != null && client.player != null && client.world != null;
    }

    private static String nearest(net.minecraft.entity.Entity entity, MinecraftClient client) {
        if (entity == null) return "No matching entity in loaded area (48 blocks)";
        BlockPos pos = entity.getBlockPos();
        double distance = Math.sqrt(entity.squaredDistanceTo(client.player));
        return String.format(Locale.ROOT, "%s · %.1f blocks · %d, %d, %d",
                entity.getName().getString(), distance, pos.getX(), pos.getY(), pos.getZ());
    }
}
