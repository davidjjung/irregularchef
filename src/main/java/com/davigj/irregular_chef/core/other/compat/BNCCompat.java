package com.davigj.irregular_chef.core.other.compat;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import umpaz.brewinandchewin.BrewinAndChewin;
import umpaz.brewinandchewin.common.registry.BnCEffects;

import java.util.Optional;

import static com.davigj.irregular_chef.core.other.compat.ModConstants.BNC;

public class BNCCompat {
    public static final Holder<MobEffect> TIPSY = BNC ? BnCEffects.TIPSY : MobEffects.ABSORPTION;
    public static final Holder<MobEffect> INTOXICATION = BNC ? BnCEffects.INTOXICATION : MobEffects.POISON;

    public static void crunk(ItemStack stack, LivingEntity consumer) {
        Optional<FoodProperties.PossibleEffect> tipsy = BrewinAndChewin.getHelper().getFoodProperties(stack, consumer).effects().stream().filter((pair) -> pair.effect().getEffect() == BnCEffects.TIPSY).findFirst();
        affectConsumer(consumer, (Integer)tipsy.map((pair) -> pair.effect().getDuration()).orElse(0), (Integer)tipsy.map((pair) -> pair.effect().getAmplifier()).orElse(-1));
    }

    public static void affectConsumer(LivingEntity consumer, int duration, int potency) {
        if (consumer.hasEffect(BnCEffects.TIPSY)) {
            MobEffectInstance effect = consumer.getEffect(BnCEffects.TIPSY);
            consumer.addEffect(new MobEffectInstance(BnCEffects.TIPSY, effect.getDuration() == -1 ? -1 : effect.getDuration() + duration, Math.min(effect.getAmplifier() + potency + 1, 9), effect.isAmbient(), effect.isVisible(), effect.showIcon()));
        }
    }
}