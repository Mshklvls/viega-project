package com.viega.project;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ViegaProjectMod implements ModInitializer {
    public static final String MOD_ID = "viega_project";
    private static final Map<UUID, Integer> SLEEP_TICKS = new HashMap<>();
    private static final int REQUIRED_SLEEP_TICKS = 1200; // 60 секунд

    @Override
    public void onInitialize() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            applyTenHealth(handler.getPlayer());
        });

        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            applyTenHealth(newPlayer);
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                applyTenHealth(player);

                if (player.isSleeping()) {
                    int ticks = SLEEP_TICKS.getOrDefault(player.getUUID(), 0) + 1;
                    SLEEP_TICKS.put(player.getUUID(), ticks);

                    if (ticks < REQUIRED_SLEEP_TICKS && ticks % 20 == 0) {
                        int secondsLeft = (REQUIRED_SLEEP_TICKS - ticks) / 20;
                        player.displayClientMessage(
                            Component.literal("Отдых до защиты от фантомов: " + secondsLeft + " сек."),
                            true
                        );
                    } else if (ticks == REQUIRED_SLEEP_TICKS) {
                        player.resetStat(Stats.CUSTOM.get(Stats.TIME_SINCE_REST));
                        player.displayClientMessage(
                            Component.literal("Вы отдохнули! Фантомы не появятся этой ночью."),
                            true
                        );
                    }
                } else {
                    SLEEP_TICKS.remove(player.getUUID());
                }
            }
        });
    }

    private void applyTenHealth(ServerPlayer player) {
        AttributeInstance healthAttr = player.getAttribute(Attributes.MAX_HEALTH);
        if (healthAttr != null && healthAttr.getBaseValue() != 10.0) {
            healthAttr.setBaseValue(10.0);
            if (player.getHealth() > 10.0f) {
                player.setHealth(10.0f);
            }
        }
    }
}
