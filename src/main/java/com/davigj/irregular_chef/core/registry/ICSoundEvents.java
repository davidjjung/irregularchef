package com.davigj.irregular_chef.core.registry;

import com.davigj.irregular_chef.core.IrregularChef;
import com.teamabnormals.blueprint.core.util.registry.SoundSubRegistryHelper;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = IrregularChef.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ICSoundEvents {
    public static final SoundSubRegistryHelper HELPER = IrregularChef.REGISTRY_HELPER.getSoundSubHelper();

    public static final RegistryObject<SoundEvent> FOAM = HELPER.createSoundEvent("entity.player.foam");
}