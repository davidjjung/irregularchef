package com.davigj.irregular_chef.core.other.compat;

import com.davigj.irregular_chef.common.entity.ai.goal.ChimpGrieveGoal;
import com.davigj.irregular_chef.core.ICConfig;
import com.teamabnormals.neapolitan.common.entity.animal.Chimpanzee;
import com.teamabnormals.neapolitan.core.registry.NeapolitanItems;
import com.teamabnormals.neapolitan.core.registry.NeapolitanMobEffects;
import com.teamabnormals.neapolitan.core.registry.NeapolitanSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;

import static com.davigj.irregular_chef.core.other.compat.ModConstants.NEAPOLITAN;

public class NeapolitanCompat {
    public static final Item CHIMP_HEAD;
    public static final Holder<MobEffect> AGILITY;

    public static void angryChimps(LevelAccessor level, BlockPos pos, LivingEntity target) {
        if (!ICConfig.COMMON.chimpAggro.get()) return;
        if (target instanceof Player player && player.isCreative()) return;
        int mercy = 3;
        for (Chimpanzee chimp : level.getEntitiesOfClass(Chimpanzee.class, new AABB(pos).inflate(8))) {
            if (!chimp.isBaby() && mercy > 0) {
                boolean scream = false;
                if (mercy == 3) {
                    scream = true;
                } else if (chimp.getRandom().nextBoolean()) scream = true;
                if (chimp.isSitting()) {
                    chimp.setSitting(false);
                }
                chimp.setTarget(target);
                if (scream) chimp.playSound((SoundEvent) NeapolitanSoundEvents.CHIMPANZEE_HOWL.get(), 1.0F, chimp.getVoicePitch());

                mercy--;
            }
        }
    }

    public static void addCryGoal(LivingEntity entity) {
        if (NEAPOLITAN && entity instanceof Chimpanzee chimp) {
            chimp.goalSelector.addGoal(12, new ChimpGrieveGoal(chimp, 1.0D));
        }
    }

    static {
        CHIMP_HEAD = NEAPOLITAN ? NeapolitanItems.CHIMPANZEE_HEAD.get() : Items.SKELETON_SKULL;
        AGILITY = NEAPOLITAN ? NeapolitanMobEffects.AGILITY : MobEffects.ABSORPTION;
    }
}
