package com.davigj.irregular_chef.core.other;

import com.davigj.irregular_chef.common.entity.ai.goal.MmmBrainsGoal;
import com.davigj.irregular_chef.core.IrregularChef;
import com.davigj.irregular_chef.core.other.compat.NeapolitanCompat;
import com.davigj.irregular_chef.core.registry.ICParticleTypes;
import com.davigj.irregular_chef.core.registry.ICSoundEvents;
import com.teamabnormals.blueprint.common.world.storage.tracking.TrackedDataManager;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import static com.davigj.irregular_chef.core.other.compat.ModConstants.NEAPOLITAN;

@EventBusSubscriber(modid = IrregularChef.MOD_ID)
public class ICEvents {
//    @SubscribeEvent
//    public static void onChefSlabfish(PlayerInteractEvent.EntityInteract event) {
//        if (ModList.get().isLoaded(ICConstants.ENVIRONMENTAL)) {
//            if (event.getTarget() instanceof Slabfish slabfish && ICConfig.COMMON.chefSlabfish.get()) {
//                BlockState blockStanding = slabfish.getCommandSenderWorld().getBlockState(slabfish.blockPosition());
//                Block block = blockStanding.getBlock();
//                if (block instanceof CookingPotBlock && !slabfish.getSlabfishType().equals(ICConstants.CHEF_SLABFISH)) {
//                    ItemStack stack = event.getItemStack();
//                    if (stack.is(ICItemTags.FANCY_KNIVES)) {
//                        slabfish.setSlabfishType(ICConstants.CHEF_SLABFISH);
//                        if (slabfish.level.isClientSide) {
//                            slabfish.level.addParticle(ICParticleTypes.TOQUE.get(), slabfish.getX(), slabfish.getEyeY() + 0.3, slabfish.getZ(),
//                                    10, 3, 10);
//                            for (int i = 0; i < 4; i++) {
//                                slabfish.level.addParticle(EnvironmentalParticleTypes.TAPIR_FINDS_FLORA.get(), slabfish.getX() + slabfish.getRandom().nextDouble() - 0.5,
//                                        slabfish.getY() + slabfish.getRandom().nextDouble(), slabfish.getZ() + slabfish.getRandom().nextDouble() - 0.5, 0, 0, 0);
//                            }
//                        }
//                        event.getEntity().swing(event.getHand());
//                        event.setCanceled(true);
//                    }
//                }
//            }
//        }
//    }

//    @SubscribeEvent
//    public static void chefFingers(LivingAttackEvent event) {
//        if (ModList.get().isLoaded(ICConstants.ENVIRONMENTAL)) {
//            if (event.getEntity() instanceof Slabfish slabfish) {
//                if (slabfish.getSlabfishType().equals(new ResourceLocation(IrregularChefMod.MOD_ID, ICConstants.CHEF))
//                && event.getSource().isFire() && !(event.getSource().equals(DamageSource.LAVA))) {
//                    slabfish.setSecondsOnFire(0);
//                    event.setCanceled(true);
//                }
//            }
//        }
//    }

    @SubscribeEvent
    public static void tickDown(PlayerTickEvent.Post event) {
        TrackedDataManager manager = TrackedDataManager.INSTANCE;
        int glowy = manager.getValue(event.getEntity(), IrregularChef.GLOW_WORMY);
        if (glowy > 0) {
            manager.setValue(event.getEntity(), IrregularChef.GLOW_WORMY, glowy - 1);
        }
    }


    @SubscribeEvent
    public static void doggyDown(EntityTickEvent.Post event) {
        TrackedDataManager manager = TrackedDataManager.INSTANCE;
        Entity entity = event.getEntity();
        if (entity instanceof LivingEntity living) {
            int doggy = manager.getValue(event.getEntity(), IrregularChef.SWAMP_DOGGY);
            if (doggy > 0) {
                if (doggy == 199 || doggy == 110) living.playSound(ICSoundEvents.FOAM.get(), 1.2F, 1.0F);
                manager.setValue(event.getEntity(), IrregularChef.SWAMP_DOGGY, doggy - 1);
                if ((doggy & 1) == 0) return;
                RandomSource random = living.getRandom();
                Vec3 vec3 = new Vec3(((double) random.nextFloat() - 0.5D) * 0.1D, random.nextDouble() * 0.1D + 0.1D, 0.0D);
                vec3 = vec3.xRot(-living.getXRot() * ((float) Math.PI / 180F));
                vec3 = vec3.yRot(-living.getYRot() * ((float) Math.PI / 180F));
                double d0 = (double) (-random.nextFloat()) * 0.6D - 0.3D;
                Vec3 vec31 = new Vec3(((double) random.nextFloat() - 0.5D) * 0.3D, d0, 0.6D);
                vec31 = vec31.xRot(-living.getXRot() * ((float) Math.PI / 180F));
                vec31 = vec31.yRot(-living.getYRot() * ((float) Math.PI / 180F));
                vec31 = vec31.add(living.getX(), living.getEyeY() + 0.2, living.getZ());
                if (living.level() instanceof ServerLevel)
                    ((ServerLevel) living.level()).sendParticles(ICParticleTypes.FLUFF.get(), vec31.x, vec31.y, vec31.z, 1, vec3.x, vec3.y + 0.08D, vec3.z, 0.0D);
                else
                    living.level().addParticle(ICParticleTypes.FLUFF.get(), vec31.x, vec31.y, vec31.z, vec3.x * 6.9, vec3.y + 0.08D, vec3.z * 6.9);
            }
        }
    }

    @SubscribeEvent
    public static void addGoals(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (entity instanceof Zombie zombie) {
            zombie.goalSelector.addGoal(1, new MmmBrainsGoal(zombie, 1.0D));
        }
        if (NEAPOLITAN && entity instanceof LivingEntity living) {
            NeapolitanCompat.addCryGoal(living);
        }
    }
}