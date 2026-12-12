package com.davigj.irregular_chef.core.registry;

import com.davigj.irregular_chef.common.item.*;
import com.davigj.irregular_chef.core.IrregularChef;
import com.davigj.irregular_chef.core.other.compat.BNCCompat;
import com.davigj.irregular_chef.core.other.compat.NeapolitanCompat;
import com.teamabnormals.blueprint.core.util.item.CreativeModeTabContentsPopulator;
import com.teamabnormals.blueprint.core.util.registry.ItemSubRegistryHelper;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredItem;
import umpaz.brewinandchewin.common.registry.BnCEffects;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.DrinkableItem;
import vectorwing.farmersdelight.common.item.PlaceableItem;
import vectorwing.farmersdelight.common.registry.ModEffects;

import static com.davigj.irregular_chef.common.item.BottomlessMimosaItem.MAX_MIMOSA;
import static net.minecraft.world.item.crafting.Ingredient.of;
import static vectorwing.farmersdelight.common.registry.ModItems.basicItem;

public class ICItems {
    public static final ItemSubRegistryHelper ITEMS = IrregularChef.REGISTRY_HELPER.getItemSubHelper();

    public static final DeferredItem<Item> BIRDS_NEST_SOUP = ITEMS.createItem("birds_nest_soup", () -> new ConsumableItem(
            new Item.Properties().food(Foods.BIRDS_NEST_SOUP).craftRemainder(Items.BOWL).stacksTo(16), true, false));

    public static final DeferredItem<Item> THRASHER_SOUP = ITEMS.createItem("thrasher_soup", () -> new ConsumableItem(
            new Item.Properties().food(Foods.THRASHER_SOUP).craftRemainder(Items.BOWL).stacksTo(16), true, false));

    public static final DeferredItem<Item> PURPLE_COW_FLOAT = ITEMS.createItem("purple_cow_float", () -> new DrinkableItem(
            new Item.Properties().food(Foods.PURPLE_COW_FLOAT).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE), true, false));

    public static final DeferredItem<Item> BOTTOMLESS_MIMOSA = ITEMS.createItem("bottomless_mimosa", () -> new BottomlessMimosaItem(
            new Item.Properties().food(Foods.BOTTOMLESS_MIMOSA).stacksTo(1).craftRemainder(Items.GLASS_BOTTLE).durability(MAX_MIMOSA), true, false));

    public static final DeferredItem<Item> DIRT_CUP = ITEMS.createItem("dirt_cup", () -> new DirtCupItem(
            new Item.Properties().food(Foods.DIRT_CUP).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> BELT_SPAGHETTI = ITEMS.createItem("belt_spaghetti", () -> new ConsumableItem(
            new Item.Properties().food(Foods.BELT_SPAGHETTI).craftRemainder(Items.BOWL).stacksTo(16),true, false));

    public static final DeferredItem<Item> LAVENDER_MASHED_POTATOES = ITEMS.createItem("lavender_mashed_potatoes", () -> new ConsumableItem(
            new Item.Properties().food(Foods.LAVENDER_MASHED_POTATOES).craftRemainder(Items.BOWL).stacksTo(16),true, false));

    public static final DeferredItem<Item> STEAMED_BEEF_WRAP = ITEMS.createItem("steamed_beef_wrap", () -> new ConsumableItem(
            new Item.Properties().food(Foods.STEAMED_BEEF_WRAP)));

    public static final DeferredItem<Item> POOL_PARTY_STICK = ITEMS.createItem("pool_party_stick", () -> new PoolPartyStickItem(
            new Item.Properties().food(Foods.POOL_PARTY_STICK), false, true));

    public static final DeferredItem<Item> SWAMP_DOG = ITEMS.createItem("swamp_dog", () -> new SwampDogItem(
            new Item.Properties().food(Foods.SWAMP_DOG), false, false));

    // Blocky foods
    public static final DeferredItem<Item> TURKEY_POT_PIE = ITEMS.createItem("turkey_pot_pie", () -> new PlaceableItem(
            ICBlocks.TURKEY_POT_PIE.get(), basicItem()));
    public static final DeferredItem<Item> TURKEY_POT_PIE_SLICE = ITEMS.createItem("turkey_pot_pie_slice", () -> new ConsumableItem(
            new Item.Properties().food(Foods.TURKEY_POT_PIE_SLICE), true, false));

    public static final DeferredItem<Item> HUMBLE_PIE = ITEMS.createItem("humble_pie", () -> new PlaceableItem(
            ICBlocks.HUMBLE_PIE.get(), basicItem()));
    public static final DeferredItem<Item> HUMBLE_PIE_SLICE = ITEMS.createItem("humble_pie_slice", () -> new HumblePieSlice(
            new Item.Properties().food(Foods.HUMBLE_PIE_SLICE), false, true));

    public static final DeferredItem<Item> TURTLE_GALLIMAUFRY = ITEMS.createItem("turtle_gallimaufry", () -> new ConsumableItem(
            new Item.Properties().food(Foods.TURTLE_GALLIMAUFRY).craftRemainder(Items.BOWL).stacksTo(16), true));
    public static final DeferredItem<Item> TURTLE_GALLIMAUFRY_BLOCK = ITEMS.createItem("turtle_gallimaufry_block", () -> new PlaceableItem(
            ICBlocks.TURTLE_GALLIMAUFRY_BLOCK.get(), new Item.Properties().stacksTo(1).craftRemainder(Items.TURTLE_HELMET)));
    public static final DeferredItem<Item> STEWED_CHIMP_HEAD_BLOCK = ITEMS.createItem("stewed_chimp_head_block", () -> new PlaceableItem(
            ICBlocks.STEWED_CHIMP_HEAD_BLOCK.get(), new Item.Properties().stacksTo(1).craftRemainder(NeapolitanCompat.CHIMP_HEAD)));

//    public static final DeferredItem<Item> SURF_AND_TURF = ITEMS.createItem("surf_and_turf", () -> new ConsumableItem(
//            new Item.Properties().food(Foods.SURF_AND_TURF).craftRemainder(Items.BOWL).stacksTo(16), true));
//    public static final DeferredItem<Item> SURF_AND_TURF_BLOCK = ITEMS.createItem("surf_and_turf_block", () -> new PlaceableItem(
//            ICBlocks.SURF_AND_TURF_BLOCK.get(), new Item.Properties().stacksTo(1).craftRemainder(getCompatItem("upgrade_aquatic", ModConstants.BEACHGRASS).get())));

    public static class Foods {
        public static final FoodProperties BIRDS_NEST_SOUP = (new FoodProperties.Builder()).nutrition(8).saturationModifier(1.6F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, (int) ((60 * 5) * 20)), 1.0F).build();
        public static final FoodProperties THRASHER_SOUP = (new FoodProperties.Builder()).nutrition(7).saturationModifier(0.7F)
                .effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 20 * 15, 0, false, true), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20 * 25, 2, false, true), 1.0F).build();
        public static final FoodProperties DIRT_CUP = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.6F).build();
        public static final FoodProperties BELT_SPAGHETTI = (new FoodProperties.Builder()).nutrition(13).saturationModifier(0.8F)
                .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 90 * 20, 1, false, true), 1.0F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 180 * 20, 0, false, false), 1.0F).build();
        public static final FoodProperties SURF_AND_TURF = (new FoodProperties.Builder()).nutrition(14).saturationModifier(0.8F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 300 * 20, 0, false, false), 1.0F).build();
        public static final FoodProperties LAVENDER_MASHED_POTATOES = (new FoodProperties.Builder()).nutrition(11).saturationModifier(0.7F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0, false, false), 1.0F).build();

        public static final FoodProperties STEAMED_BEEF_WRAP = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.8F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 2400, 0, false, false), 1.0F)
                .effect(() -> new MobEffectInstance(NeapolitanCompat.AGILITY, 600, 0, false, false), 1.0F).build();
        public static final FoodProperties SWAMP_DOG = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.4F).build();
        public static final FoodProperties POOL_PARTY_STICK = (new FoodProperties.Builder()).nutrition(9).saturationModifier(0.6F).build();

        public static final FoodProperties PURPLE_COW_FLOAT = (new FoodProperties.Builder()).nutrition(0).saturationModifier(0.0F).alwaysEdible()
                .effect(() -> new MobEffectInstance(MobEffects.LEVITATION, 20 * 30), 1.0F).build();
        public static final FoodProperties BOTTOMLESS_MIMOSA = (new FoodProperties.Builder()).nutrition(0).saturationModifier(0.0F).alwaysEdible()
                .effect(() -> new MobEffectInstance(BNCCompat.TIPSY, 2400), 1.0F)
                .effect(() -> new MobEffectInstance(BNCCompat.INTOXICATION, 1800, 0, false, false), 1.0F).build();

        public static final FoodProperties TURTLE_GALLIMAUFRY = (new FoodProperties.Builder()).nutrition(11).saturationModifier(0.7F)
                .effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 1800), 1.0F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0, false, false), 1.0F).build();
        public static final FoodProperties TURKEY_POT_PIE_SLICE = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.25F).fast().
                effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 500, 0, false, false), 1.0F).build();
        public static final FoodProperties HUMBLE_PIE_SLICE = (new FoodProperties.Builder()).nutrition(3).saturationModifier(0.5F).fast().build();
    }

    public static void buildCreativeTabContents() {
        CreativeModeTabContentsPopulator.mod(IrregularChef.MOD_ID)
                .tab(CreativeModeTabs.FOOD_AND_DRINKS)
                .addItemsAfter(of(Items.RABBIT_STEW), BIRDS_NEST_SOUP, THRASHER_SOUP, BELT_SPAGHETTI, LAVENDER_MASHED_POTATOES,
                        POOL_PARTY_STICK, SWAMP_DOG, STEAMED_BEEF_WRAP,
                        DIRT_CUP, PURPLE_COW_FLOAT, BOTTOMLESS_MIMOSA,
                        HUMBLE_PIE, HUMBLE_PIE_SLICE, TURKEY_POT_PIE, TURKEY_POT_PIE_SLICE,
                        TURTLE_GALLIMAUFRY, TURTLE_GALLIMAUFRY_BLOCK, STEWED_CHIMP_HEAD_BLOCK);
    }
}
