package com.viega.project.mixin;

import net.minecraft.server.players.SleepStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SleepStatus.class)
public class SleepStatusMixin {
    @Inject(method = "areEnoughSleeping", at = @At("HEAD"), cancellable = true)
    private void viegaPreventNightSkip(int requiredSleepPercentage, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }
}
