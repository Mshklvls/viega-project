package com.viega.project.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LightmapRenderStateExtractor.class)
public class LightmapRenderStateExtractorMixin {
    @ModifyVariable(method = "tick", at = @At("STORE"), ordinal = 0)
    private float viegaDarkerNights(float skyDarken) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null && mc.level.dimensionType().hasSkyLight()) {
            long time = mc.level.getOverworldClockTime() % 24000L;
            if (time >= 13000L && time <= 23000L) {
                return Math.min(skyDarken, 0.03f);
            }
        }
        return skyDarken;
    }
}
