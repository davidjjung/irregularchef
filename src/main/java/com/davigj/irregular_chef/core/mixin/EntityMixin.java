package com.davigj.irregular_chef.core.mixin;

import com.davigj.irregular_chef.core.IrregularChef;
import com.teamabnormals.blueprint.common.world.storage.tracking.TrackedDataManager;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "isCurrentlyGlowing", at = @At("HEAD"), cancellable = true)
    private void glowWormy(CallbackInfoReturnable<Boolean> cir) {
        if (TrackedDataManager.INSTANCE.getValue((Entity)(Object)this, IrregularChef.GLOW_WORMY) > 0
                && ((Entity)(Object)this) instanceof LivingEntity living && living.hasEffect(MobEffects.GLOWING)) {
            cir.setReturnValue(true);
        }
    }
}
