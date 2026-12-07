package com.viega.project.mixin;

import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class)
public class ServerLevelMixin {
    @Unique
    private int viegaTickCounter = 0;

    @Inject(method = "tickTime", at = @At("HEAD"), cancellable = true)
    private void viegaSlowDownTime(CallbackInfo ci) {
        viegaTickCounter++;
        if (viegaTickCounter % 3 != 0) {
            ci.cancel();
        }
    }
}
