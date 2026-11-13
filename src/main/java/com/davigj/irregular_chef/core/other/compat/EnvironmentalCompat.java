package com.davigj.irregular_chef.core.other.compat;

import com.teamabnormals.environmental.core.registry.EnvironmentalParticleTypes;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.RandomSource;

public class EnvironmentalCompat {
    public static void spawnCattailParticles(ClientLevel level, RandomSource random, double x, double y, double z){
        level.addParticle(EnvironmentalParticleTypes.CATTAIL_FLUFF.get(), x, y, z,
                random.nextDouble() * 0.01, (double)0.0F, random.nextDouble() * 0.01);
    }
}
