package com.davigj.irregular_chef.core.registry;

import com.davigj.irregular_chef.common.block.*;
import com.davigj.irregular_chef.core.IrregularChef;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import vectorwing.farmersdelight.common.block.PieBlock;

public class ICBlocks {
    public static final BlockSubRegistryHelper BLOCKS = IrregularChef.REGISTRY_HELPER.getBlockSubHelper();

    public static final DeferredBlock<Block> TURKEY_POT_PIE = BLOCKS.createBlockNoItem("turkey_pot_pie", () -> new PieBlock(
            Block.Properties.ofFullCopy(Blocks.CAKE), ICItems.TURKEY_POT_PIE_SLICE));
    public static final DeferredBlock<Block> HUMBLE_PIE = BLOCKS.createBlockNoItem("humble_pie", () -> new HumblePieBlock(
            Block.Properties.ofFullCopy(Blocks.CAKE), ICItems.HUMBLE_PIE_SLICE));

    public static final DeferredBlock<Block> TURTLE_GALLIMAUFRY_BLOCK = BLOCKS.createBlockNoItem("turtle_gallimaufry_block", () -> new TurtleGallimaufryBlock(
            Block.Properties.ofFullCopy(Blocks.BONE_BLOCK).sound(SoundType.BONE_BLOCK), ICItems.TURTLE_GALLIMAUFRY, true));

//    public static final DeferredBlock<Block> SURF_AND_TURF_BLOCK = BLOCKS.createBlockNoItem("surf_and_turf_block", () -> new SurfAndTurfBlock(
//            Block.Properties.ofFullCopy(Blocks.CAKE), ICItems.SURF_AND_TURF, true));

    public static final DeferredBlock<Block> STEWED_CHIMP_HEAD_BLOCK = BLOCKS.createBlockNoItem("stewed_chimp_head_block", () -> new StewedChimpHeadBlock(
            Block.Properties.ofFullCopy(Blocks.SKELETON_SKULL).mapColor(MapColor.COLOR_BLACK)));
}