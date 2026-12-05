package com.davigj.irregular_chef.core.registry;

import com.davigj.irregular_chef.client.particle.FluffParticle;
import com.davigj.irregular_chef.client.particle.ToqueParticle;
import com.davigj.irregular_chef.core.IrregularChef;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = IrregularChef.MOD_ID, value = Dist.CLIENT)
public class ICParticleTypes {
    public static final net.neoforged.neoforge.registries.DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, IrregularChef.MOD_ID);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> FLUFF = PARTICLE_TYPES.register("fluff", () -> new SimpleParticleType(false));

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerParticleFactories(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ICParticleTypes.FLUFF.get(), FluffParticle.Provider::new);
    }
}
