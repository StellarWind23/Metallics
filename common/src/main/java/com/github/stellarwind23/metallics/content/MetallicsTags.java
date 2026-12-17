package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.util.MTag;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class MetallicsTags {

    //Vanilla
        //Item
    public static MTag<Item> piglin_loved;
    public static MTag<Item> trim_materials;
    public static MTag<Item> copper_tool_materials;
        //Block
            //Tools
    public static MTag<Block> mineable_pickaxe;
    public static MTag<Block> mineable_axe;
    public static MTag<Block> needs_stone_tool;
    public static MTag<Block> needs_iron_tool;
    public static MTag<Block> needs_diamond_tool;
    public static MTag<Block> incorrect_for_wooden_tool;
    public static MTag<Block> incorrect_for_stone_tool;
    public static MTag<Block> incorrect_for_copper_tool;
    public static MTag<Block> incorrect_for_iron_tool;
    public static MTag<Block> incorrect_for_gold_tool;
            //Pigin
    public static MTag<Block> guarded_by_piglins;
    public static MTag<Block> piglin_repellents;

    //Metallics
        //Item
    public static MTag<Item> copper_nuggets;
    public static MTag<Item> copper_ingots;
        //Block
    public static MTag<Block> copper_blocks;
    public static MTag<Block> iron_blocks;
    public static MTag<Block> gold_blocks;
    public static MTag<Block> netherite_blocks;
    public static MTag<Block> nitre_ore_replaceables;
        //Biome
    public static MTag<Biome> nitre_ore_biomes;

    public static void init() {
        //Vanilla
        piglin_loved = MTag.vanilla(Registries.ITEM, "piglin_loved");
        trim_materials = MTag.vanilla(Registries.ITEM, "trim_materials", "#metallics:copper_ingots");
        copper_tool_materials = MTag.vanilla(Registries.ITEM, "copper_tool_materials", "#metallics:copper_ingots");

        mineable_pickaxe = MTag.vanilla(Registries.BLOCK, "mineable/pickaxe", "#metallics:copper_blocks", "#metallics:iron_blocks", "#metallics:gold_blocks", "#metallics:netherite_blocks");
        mineable_axe = MTag.vanilla(Registries.BLOCK, "mineable/axe");

        needs_stone_tool = MTag.vanilla(Registries.BLOCK, "needs_stone_tool", "#metallics:copper_blocks", "#metallics:iron_blocks");
        needs_iron_tool = MTag.vanilla(Registries.BLOCK, "needs_stone_tool", "#metallics:gold_blocks");
        needs_diamond_tool = MTag.vanilla(Registries.BLOCK, "needs_stone_tool", "#metallics:netherite_blocks");

        incorrect_for_wooden_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_wooden_tool", "#metallics:copper_blocks", "#metallics:iron_blocks", "#metallics:gold_blocks", "#metallics:netherite_blocks");
        incorrect_for_stone_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_wooden_tool", "#metallics:gold_blocks", "#metallics:netherite_blocks");
        incorrect_for_copper_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_copper_tool", "#metallics:netherite_blocks");
        incorrect_for_gold_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_iron_tool", "#metallics:netherite_blocks");
        incorrect_for_iron_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_iron_tool","#metallics:netherite_blocks");

        guarded_by_piglins = MTag.vanilla(Registries.BLOCK, "guarded_by_piglins", "#metallics:gold_blocks");
        piglin_repellents = MTag.vanilla(Registries.BLOCK,  "piglin_repellants");

        //Metallics
        copper_nuggets = MTag.normal(Registries.ITEM, "copper_nuggets");
        copper_ingots = MTag.normal(Registries.ITEM, "copper_ingots");

        copper_blocks = MTag.normal(Registries.BLOCK, "copper_blocks");
        iron_blocks = MTag.normal(Registries.BLOCK, "iron_blocks");
        gold_blocks = MTag.normal(Registries.BLOCK, "gold_blocks");
        netherite_blocks = MTag.normal(Registries.BLOCK, "netherite_blocks");

        nitre_ore_replaceables = MTag.normal(Registries.BLOCK, "nitre_ore_replaceables",  "minecraft:sandstone", "minecraft:red_sandstone", "minecraft:stone", "minecraft:deepslate", "minecraft:netherrack", "minecraft:blackstone", "minecraft:basalt");

        nitre_ore_biomes = MTag.normal(Registries.BIOME, "nitre_ore_biomes", "#c:is_deep_ocean", "#c:is_ocean", "#c:is_desert", "#c:is_dry/overworld", "#c:is_nether", "minecraft:river");
    }
}
