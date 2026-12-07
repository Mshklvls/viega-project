package com.viega.project;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

public class ViegaProjectClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementAfter(
            VanillaHudElements.HOTBAR,
            Identifier.fromNamespaceAndPath(ViegaProjectMod.MOD_ID, "clock_hud"),
            ViegaProjectClient::renderClock
        );
    }

    private static void renderClock(GuiGraphicsExtractor graphics, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.gui.hud.isHidden()) {
            return;
        }

        long dayTime = mc.level.getOverworldClockTime() % 24000L;
        int hours = (int) ((dayTime / 1000L + 6) % 24);
        int minutes = (int) ((dayTime % 1000L) * 60L / 1000L);

        boolean isNight = dayTime >= 12542L && dayTime <= 23460L;
        String period = isNight ? "Ночь" : "День";
        String timeStr = String.format("%02d:%02d (%s)", hours, minutes, period);

        int color = isNight ? 0xFFFF5555 : 0xFFFFFFFF;
        graphics.text(mc.font, timeStr, 6, 6, color, true);
    }
}
