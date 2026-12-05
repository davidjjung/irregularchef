package com.davigj.irregular_chef.common.item;

import com.davigj.irregular_chef.core.IrregularChef;
import com.teamabnormals.blueprint.common.world.storage.tracking.TrackedDataManager;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.item.ConsumableItem;

import javax.annotation.Nullable;
import java.util.List;

public class DirtCupItem extends ConsumableItem {

    public DirtCupItem(Properties properties) {
        super(properties);
    }

    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        if (level.dimension() == Level.OVERWORLD &&
                ((consumer.getY() <= level.getSeaLevel() && !level.canSeeSky(consumer.blockPosition())) ||
                        (level.isRainingAt(consumer.blockPosition())))) {
            int duration = 128 - consumer.blockPosition().getY();
            consumer.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, duration * 10, 0));
            consumer.addEffect(new MobEffectInstance(MobEffects.GLOWING, duration * 10, 0));
            TrackedDataManager.INSTANCE.setValue(consumer, IrregularChef.GLOW_WORMY, duration * 10 * 2);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag isAdvanced) {
        if ((Boolean) Configuration.ENABLE_FOOD_EFFECT_TOOLTIP.get()) {
            tooltip.add(Component.translatable("irregular_chef.tooltip.eat_dirt_cup").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.empty().append(" ").append(Component.translatable(MobEffects.NIGHT_VISION.value().getDescriptionId()).append(" (0:30+)").withStyle(ChatFormatting.BLUE)));
            tooltip.add(Component.empty().append(" ").append(Component.translatable(MobEffects.GLOWING.value().getDescriptionId()).append(" (0:30+)").withStyle(ChatFormatting.BLUE)));
        }
    }
}
