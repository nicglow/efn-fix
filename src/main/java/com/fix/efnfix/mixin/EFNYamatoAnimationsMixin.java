package com.fix.efnfix.mixin;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
            Class<?> animClass = Class.forName("com.hm.efn.animations.types.yamato.YamatoAttackAnimation");
            Field f = Unsafe.class.getDeclaredField("theUnsafe");
            f.setAccessible(true);
            Unsafe unsafe = (Unsafe) f.get(null);
            Object dummy = unsafe.allocateInstance(animClass);

            for (Class<?> c = animClass; c != null && c != Object.class; c = c.getSuperclass()) {
                for (Field field : c.getDeclaredFields()) {
                    if (java.lang.reflect.Modifier.isStatic(field.getModifiers())) continue;
                    field.setAccessible(true);
                    if (field.get(dummy) == null) {
                        Class<?> t = field.getType();
                        if (List.class.isAssignableFrom(t)) field.set(dummy, Collections.emptyList());
                        else if (Map.class.isAssignableFrom(t)) field.set(dummy, Collections.emptyMap());
                        else if (Set.class.isAssignableFrom(t)) field.set(dummy, Collections.emptySet());
                    }
                }
            }
            cir.setReturnValue(dummy);
        } catch (Throwable ignored) {
            cir.setReturnValue(null);
        }
    }
}

