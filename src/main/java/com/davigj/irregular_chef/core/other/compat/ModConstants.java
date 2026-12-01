package com.davigj.irregular_chef.core.other.compat;

import com.davigj.irregular_chef.core.IrregularChef;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.ModList;

public class ModConstants {
    public static final boolean ENVIRONMENTAL = ModList.get().isLoaded("environmental");
    public static final boolean NEAPOLITAN = ModList.get().isLoaded("neapolitan");

    public static final ResourceLocation AGILITY = new ResourceLocation("neapolitan", "agility");

    public static final ResourceLocation BEACHGRASS = new ResourceLocation("upgrade_aquatic", "beachgrass");
    public static final ResourceLocation CHIMPANZEE_HEAD = new ResourceLocation("neapolitan", "chimpanzee_head");

    public static final String CHEF = "chef";

    public static final ResourceLocation CHEF_SLABFISH = new ResourceLocation(IrregularChef.MOD_ID, CHEF);
}
