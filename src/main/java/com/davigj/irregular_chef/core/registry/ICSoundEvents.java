package com.davigj.irregular_chef.core.registry;

import com.davigj.irregular_chef.core.IrregularChef;
import com.teamabnormals.blueprint.core.util.registry.SoundSubRegistryHelper;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ICSoundEvents {
    public static final SoundSubRegistryHelper SOUNDS = IrregularChef.REGISTRY_HELPER.getSoundSubHelper();

    public static final DeferredHolder<SoundEvent, SoundEvent> FOAM = SOUNDS.createSoundEvent("entity.player.foam");
}