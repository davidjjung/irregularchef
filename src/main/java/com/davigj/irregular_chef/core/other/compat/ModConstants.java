package com.davigj.irregular_chef.core.other.compat;

import com.davigj.irregular_chef.core.IrregularChef;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.ModList;

public class ModConstants {
    public static final boolean ENVIRONMENTAL = ModList.get().isLoaded("environmental");
    public static final boolean NEAPOLITAN = ModList.get().isLoaded("neapolitan");
    public static final boolean BNC = ModList.get().isLoaded("brewinandchewin");

    public static final String CHEF = "chef";

    public static final ResourceLocation CHEF_SLABFISH = ResourceLocation.fromNamespaceAndPath(IrregularChef.MOD_ID, CHEF);
}
