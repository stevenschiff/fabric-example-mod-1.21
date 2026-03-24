package com.example.mixin;

import com.example.ModModules;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class PlayerJumpMixin {

    // Inject at the "RETURN" of getJumpVelocity to modify the final float value
    @Inject(method = "getJumpVelocity", at = @At("RETURN"), cancellable = true)
    private void modifyJumpVelocity(CallbackInfoReturnable<Float> cir) {

        // Ensure this only applies to the Player, not mobs
        if ((Object) this instanceof PlayerEntity) {

            if (ModModules.DOUBLE_JUMP.isEnabled()) {
                // Multiply standard jump velocity by 2
                float currentVelocity = cir.getReturnValue();
                cir.setReturnValue(currentVelocity * 2.0F);
            }
        }
    }
}