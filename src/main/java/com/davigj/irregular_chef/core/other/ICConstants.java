package com.davigj.irregular_chef.core.other;

import com.davigj.irregular_chef.core.IrregularChefMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.ModList;

public class ICConstants {
    public static final String ALEXSMOBS = "alexsmobs";
    public static final String ATMOSPHERIC = "atmospheric";
    public static final String AUTUMNITY = "autumnity";
    public static final String CLOUDSTORAGE = "cloudstorage";
    public static final String CRABBERSDELIGHT = "crabbersdelight";
    public static final boolean ENVIRONMENTAL = ModList.get().isLoaded("environmental");
    public static final String INCUBATION = "incubation";
    public static final String ECOLOGICS = "ecologics";
    public static final String CREATE = "create";
    public static final boolean NEAPOLITAN = ModList.get().isLoaded("neapolitan");
    public static final String QUARK = "quark";
    public static final String SPELUNKERY = "spelunkery";
    public static final String SUPPLEMENTARIES = "supplementaries";
    public static final String UPGRADE_AQUATIC = "upgrade_aquatic";

    public static final ResourceLocation AGILITY = new ResourceLocation("neapolitan", "agility");

    public static final ResourceLocation BEACHGRASS = new ResourceLocation("upgrade_aquatic", "beachgrass");
    public static final ResourceLocation CHIMPANZEE_HEAD = new ResourceLocation("neapolitan", "chimpanzee_head");

    public static final String CHEF = "chef";

    public static final ResourceLocation CHEF_SLABFISH = new ResourceLocation(IrregularChefMod.MOD_ID, CHEF);
}
