package com.fix.efnfix.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.hm.efn.util.ParticleEffectInvoker", remap = false)
public class ParticleEffectInvokerMixin {

    @Inject(method = "groundSplit", at = @At("HEAD"), cancellable = true, require = 0)
    private static void onGroundSplit(CallbackInfo ci) {
        ci.cancel();
    }
}
