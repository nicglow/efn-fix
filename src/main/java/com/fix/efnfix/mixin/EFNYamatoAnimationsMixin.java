package com.fix.efnfix.mixin;

import java.lang.reflect.Field;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sun.misc.Unsafe;

@Pseudo
@Mixin(targets = "com.hm.efn.gameasset.animations.EFNYamatoAnimations", remap = false)
public class EFNYamatoAnimationsMixin {

    @Inject(method = "lambda$build$64", at = @At("HEAD"), cancellable = true, require = 0)
    private static void onLambdaBuild64(CallbackInfoReturnable<Object> cir) {
        try {
            Class<?> animClass = Class.forName("yesman.epicfight.api.animation.types.StaticAnimation");
            Field f = Unsafe.class.getDeclaredField("theUnsafe");
            f.setAccessible(true);
            Unsafe unsafe = (Unsafe) f.get(null);
            Object dummy = unsafe.allocateInstance(animClass);
            cir.setReturnValue(dummy);
        } catch (Throwable ignored) {
            cir.setReturnValue(null);
        }
    }
}
