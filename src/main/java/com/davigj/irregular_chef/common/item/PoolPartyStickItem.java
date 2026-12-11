package com.davigj.irregular_chef.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.item.ConsumableItem;

import java.util.List;

public class PoolPartyStickItem extends ConsumableItem {
    private final boolean hasCustomTooltip;

    public PoolPartyStickItem(Properties properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
        super(properties, hasFoodEffectTooltip, hasCustomTooltip);
        this.hasCustomTooltip = hasCustomTooltip;
    }

    @Override
    public void affectConsumer(@NotNull ItemStack stack, @NotNull Level worldIn, LivingEntity consumer) {
        if (consumer.getAirSupply() < consumer.getMaxAirSupply()) {
            consumer.setAirSupply(300);
        }

        if (worldIn.isClientSide || !consumer.isInWaterOrBubble()) {
            return;
        }

        BlockPos pos = consumer.blockPosition();
        JukeboxBlockEntity nearJukebox = null;
        double minDist = Double.MAX_VALUE;

        for (BlockPos candidate : BlockPos.betweenClosed(pos.offset(-2, -2, -2), pos.offset(2, 2, 2))) {
            if (worldIn.getBlockEntity(candidate) instanceof JukeboxBlockEntity jukebox) {
                if (jukebox.getSongPlayer().isPlaying()) {
                    return;
                }

                if (!jukebox.getTheItem().isEmpty()) {
                    double dist = pos.distSqr(candidate);

                    if (dist < minDist) {
                        minDist = dist;
                        nearJukebox = jukebox;
                    }
                }
            }
        }

        if (nearJukebox != null) {
            nearJukebox.tryForcePlaySong();

            BlockPos jukePos = nearJukebox.getBlockPos();
            if (worldIn instanceof ServerLevel server) {
                server.sendParticles(ParticleTypes.NOTE, jukePos.getX() + 0.5, jukePos.getY() + 1.5,
                        jukePos.getZ() + 0.5, 3, 0.2, 0.3, 0.2, 0.02);
                server.sendParticles(ParticleTypes.SPLASH, jukePos.getX() + 0.5, jukePos.getY() + 1.5,
                        jukePos.getZ() + 0.5, 5, 0.2, 0.3, 0.2, 0.02);
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag isAdvanced) {
        if ((Boolean) Configuration.ENABLE_FOOD_EFFECT_TOOLTIP.get()) {
            if (hasCustomTooltip) {
                tooltip.add(Component.translatable("irregular_chef.tooltip.pool_party_stick").withStyle(ChatFormatting.BLUE));
            }
        }
    }
}
