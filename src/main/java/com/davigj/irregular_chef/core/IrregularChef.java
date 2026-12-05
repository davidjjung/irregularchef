package com.davigj.irregular_chef.core;

import com.davigj.irregular_chef.core.other.ICClientCompat;
import com.davigj.irregular_chef.core.registry.ICBlocks;
import com.davigj.irregular_chef.core.registry.ICItems;
import com.davigj.irregular_chef.core.registry.ICParticleTypes;
import com.davigj.irregular_chef.core.registry.ICSoundEvents;
import com.mojang.serialization.Codec;
import com.teamabnormals.blueprint.common.world.storage.tracking.TrackedData;
import com.teamabnormals.blueprint.common.world.storage.tracking.TrackedDataManager;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@Mod(IrregularChef.MOD_ID)
public class IrregularChef {
    public static final String MOD_ID = "irregular_chef";
    public static final RegistryHelper REGISTRY_HELPER = new RegistryHelper(MOD_ID);

    public static final TrackedData<Integer> GLOW_WORMY = TrackedData.Builder.create(ByteBufCodecs.INT, () -> 0).enableSaving(Codec.INT.fieldOf("Integer")).build();
    public static final TrackedData<Integer> SWAMP_DOGGY = TrackedData.Builder.create(ByteBufCodecs.INT, () -> 0).enableSaving(Codec.INT.fieldOf("Integer")).build();

    public IrregularChef(IEventBus bus, ModContainer container) {
        ICBlocks.BLOCKS.register(bus);
        ICItems.ITEMS.register(bus);
        ICParticleTypes.PARTICLE_TYPES.register(bus);
        ICSoundEvents.SOUNDS.register(bus);

        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
        bus.addListener(this::dataSetup);
        container.registerConfig(ModConfig.Type.COMMON, ICConfig.COMMON_SPEC);

        TrackedDataManager.INSTANCE.registerData(ResourceLocation.fromNamespaceAndPath(MOD_ID, "glow_wormy"), GLOW_WORMY);
        TrackedDataManager.INSTANCE.registerData(ResourceLocation.fromNamespaceAndPath(MOD_ID, "swamp_doggy"), SWAMP_DOGGY);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {

        });
    }

    private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ICClientCompat.register();
        });
    }

    private void dataSetup(GatherDataEvent event) {

    }
}