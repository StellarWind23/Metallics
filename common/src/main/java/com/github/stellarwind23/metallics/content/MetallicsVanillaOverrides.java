package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.VOverrideBlock;
import com.github.stellarwind23.metallics.util.VOverrideItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import static com.github.stellarwind23.metallics.content.MetallicsBlocks.*;
import static com.github.stellarwind23.metallics.content.MetallicsItems.MDL_FLAT;

/**
 * Every vanilla block this mod re-textures. Datagen loops {@link VOverrideBlock#BLOCK_OVERRIDES} exactly like it does for the mod's own blocks.
 * <p>
 * Textures come from {@code metallics:block/<vanilla path>} unless an override is given.
 */
public final class MetallicsVanillaOverrides {

    public static boolean initialized = false;

    private MetallicsVanillaOverrides() {}

    /** Safe to call more than once. */
    public static void init() {
        if (initialized) return;
        initialized = true;

        VOverrideBlock.of(Blocks.IRON_BLOCK,    MDL_CUBE,       modLoc("iron_block"));
        VOverrideBlock.of(Blocks.IRON_DOOR,     MDL_DOOR,       modLoc("iron_door"));
        VOverrideBlock.of(Blocks.IRON_TRAPDOOR, MDL_TRAPDOOR,   modLoc("iron_trapdoor"));
        VOverrideBlock.of(Blocks.IRON_BARS,     MDL_BARS,       modLoc("iron_bars"));

        VOverrideBlock.of(Blocks.LANTERN,       MDL_VANILLA_LANTERN, modLoc("iron_lantern"));
        VOverrideBlock.of(Blocks.SOUL_LANTERN,  MDL_VANILLA_LANTERN, modLoc("iron_soul_lantern"));

        // the iron chain keeps vanilla's thin chain shape, the copper chains use the mod's thick chain
        VOverrideBlock.of(Blocks.IRON_CHAIN,    MDL_VANILLA_CHAIN, modLoc("iron_chain"));
        for (String stage : new String[]{"", "exposed_", "weathered_", "oxidized_"}) {
            String name = stage + "copper_chain";
            VOverrideBlock.of(vanillaBlock(name), MDL_THICK_CHAIN, modLoc(name));
            // waxed chains look the same as the un-waxed ones, so they reuse its models
            VOverrideBlock.of(vanillaBlock("waxed_" + name), MDL_THICK_CHAIN, vanLoc(name));
        }

        for (String stage : new String[]{"", "exposed_", "weathered_", "oxidized_"}) {
            String name = stage + "copper_lantern";
            VOverrideBlock.of(vanillaBlock(name), MDL_THICK_LANTERN, modLoc(name));
            VOverrideItem.of(vanillaItem(name), MDL_FLAT, modLoc(name));
            // waxed chains look the same as the un-waxed ones, so they reuse its models
            VOverrideBlock.of(vanillaBlock("waxed_" + name), MDL_THICK_LANTERN, vanLoc(name));
        }
    }

    // Blocks.COPPER_CHAIN etc. are WeatheringCopperBlocks bundles, not Blocks, so look the variants up by registry id
    private static Block vanillaBlock(String path) {
        ResourceLocation id = ResourceLocation.withDefaultNamespace(path);
        if (!BuiltInRegistries.BLOCK.containsKey(id)) {
            throw new IllegalStateException("No vanilla block '" + id + "'");
        }
        return BuiltInRegistries.BLOCK.getValue(id);
    }

    private static Item vanillaItem(String path) {
        ResourceLocation id = ResourceLocation.withDefaultNamespace(path);
        if(!BuiltInRegistries.ITEM.containsKey(id)) {
            throw new IllegalStateException("No vanilla item '" + id + "'");
        }
        return BuiltInRegistries.ITEM.getValue(id);
    }

    private static ResourceLocation modLoc(String path) {
        return ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    private static ResourceLocation vanLoc(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }
}
