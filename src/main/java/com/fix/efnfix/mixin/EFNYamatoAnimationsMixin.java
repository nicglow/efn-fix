package com.fix.efnfix.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "com.hm.efn.gameasset.animations.EFNYamatoAnimations", remap = false)
public class EFNYamatoAnimationsMixin {

    @Inject(method = "lambda$build$64", at = @At("HEAD"), cancellable = true, require = 0)
    private static void onLambdaBuild64(CallbackInfoReturnable<Object> cir) {
        cir.setReturnValue(null);
    }
}

