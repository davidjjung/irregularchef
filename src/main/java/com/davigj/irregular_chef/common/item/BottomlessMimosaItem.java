
package com.davigj.irregular_chef.common.item;

import com.davigj.irregular_chef.core.other.compat.BNCCompat;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.item.DrinkableItem;

import static com.davigj.irregular_chef.core.other.compat.ModConstants.BNC;

public class BottomlessMimosaItem extends DrinkableItem {
    public static final int MAX_MIMOSA = 16;

    private static final double BRUNCH_START = 0.1D;
    private static final double BRUNCH_END = 0.275D;
    private static final double CHARGE_INTERVAL = 0.0025D;

    public BottomlessMimosaItem(Properties properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
        super(properties, hasFoodEffectTooltip, hasCustomTooltip);
    }

    public @NotNull ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity consumer) {
        if (!level.isClientSide && BNC) {
            BNCCompat.crunk(stack, consumer);
        }
        ItemStack containerStack = stack.getCraftingRemainingItem();
        FoodProperties foodProperties = stack.getFoodProperties(consumer);
        if (foodProperties != null) {
            consumer.eat(level, stack.copy(), foodProperties);
        } else {
            if (consumer instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.CONSUME_ITEM.trigger(serverPlayer, stack);
            }
            if (consumer instanceof Player player) {
                player.awardStat(Stats.ITEM_USED.get(this));
            }
        }
        if (!(consumer instanceof Player player && player.getAbilities().instabuild)) {
            EquipmentSlot slot = consumer.getUsedItemHand() == InteractionHand.OFF_HAND ? EquipmentSlot.OFFHAND : EquipmentSlot.MAINHAND;
            stack.hurtAndBreak(1, consumer, slot);
        }

        return stack.isEmpty() ? containerStack : stack;
    }


    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);
        if (level.isClientSide || !stack.isDamaged() || level.dimension() != Level.OVERWORLD) return;
        if (!level.getGameRules().getBoolean(GameRules.RULE_DAYLIGHT)) return;
        float dayTimePerTick = level.getDayTimePerTick();

        if (dayTimePerTick < 0.0F) {
            dayTimePerTick = 1.0F;
        } else if (dayTimePerTick == 0.0F) {
            return;
        }
        long dayTime = Math.floorMod(level.getDayTime(), (long) Level.TICKS_PER_DAY);
        double dayProgress = (double) dayTime / Level.TICKS_PER_DAY;
        if (dayProgress < BRUNCH_START || dayProgress >= BRUNCH_END) {
            return;
        }
        long interval = Math.max(1L, Math.round((Level.TICKS_PER_DAY * CHARGE_INTERVAL) / dayTimePerTick));
        if (level.getGameTime() % interval == 0) {
            stack.setDamageValue(Math.max(0, stack.getDamageValue() - 1));
            level.playSound(null, entity.blockPosition(), SoundEvents.BREWING_STAND_BREW, SoundSource.NEUTRAL, 0.65F, 1.2F);
        }
    }


    public boolean isBarVisible(ItemStack stack) {
        return stack.getDamageValue() < MAX_MIMOSA;
    }

    public int getBarColor(@NotNull ItemStack stack) {
        return 16766074;
    }
}
