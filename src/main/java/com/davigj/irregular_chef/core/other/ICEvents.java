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
                Vec3 lookAngle = living.getLookAngle();
                Vec3 mouth = living.getEyePosition().add(lookAngle.scale(0.2D)).add(0,-.05,0);
                mouth = mouth.add((random.nextDouble() - 0.5D) * 0.04D, (random.nextDouble() - 0.5D) * 0.04D, (random.nextDouble() - 0.5D) * 0.04D);

                Vec3 velocity = new Vec3((random.nextFloat() - 0.5D) * 0.1D, random.nextDouble() * 0.1D + 0.1D, 0.0D);
                velocity = velocity.xRot(-living.getXRot() * ((float) Math.PI / 180F));
                velocity = velocity.yRot(-living.getYRot() * ((float) Math.PI / 180F));
                velocity = new Vec3(velocity.x * 6.9D, velocity.y + 0.08D, velocity.z * 6.9D);

                if (living.level() instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ICParticleTypes.FLUFF.get(), mouth.x, mouth.y, mouth.z, 1, velocity.x, velocity.y, velocity.z, 0.0D);
                } else {
                    living.level().addParticle(ICParticleTypes.FLUFF.get(), mouth.x, mouth.y, mouth.z, velocity.x, velocity.y, velocity.z);
                }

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