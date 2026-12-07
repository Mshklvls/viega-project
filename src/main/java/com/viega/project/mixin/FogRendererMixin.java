package com.viega.project.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public class FogRendererMixin {
    @Inject(method = "setupFog", at = @At("RETURN"))
    private void viegaWeatherFog(
        Camera camera,
        int renderDistanceInChunks,
        DeltaTracker deltaTracker,
        float darkenWorldAmount,
        ClientLevel level,
        CallbackInfoReturnable<FogData> cir
    ) {
        if (level == null || !level.isRaining()) {
            return;
        }

        FogData fog = cir.getReturnValue();
        if (fog == null) {
            return;
        }

        BlockPos pos = camera.getBlockPosition();
        Biome biome = level.getBiome(pos).value();
        boolean isSnowing = biome.coldEnoughToSnow(pos, level.getSeaLevel());

        if (isSnowing) {
            fog.environmentalStart = 2.0f;
            fog.environmentalEnd = 16.0f;
            fog.renderDistanceStart = 2.0f;
            fog.renderDistanceEnd = 16.0f;
        } else {
            fog.environmentalStart = 8.0f;
            fog.environmentalEnd = 45.0f;
            fog.renderDistanceStart = 8.0f;
            fog.renderDistanceEnd = 45.0f;
        }
    }
}
