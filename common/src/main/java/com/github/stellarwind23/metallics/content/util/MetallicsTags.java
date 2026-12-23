package com.github.stellarwind23.metallics.content.util;

import com.github.stellarwind23.metallics.util.MTag;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class MetallicsTags {

    //Forge
    public static MTag<Item> f_copper_nuggets;
    public static MTag<Item> f_copper_ingots;
    public static MTag<Item> f_iron_nuggets;
    public static MTag<Item> f_iron_ingots;
    public static MTag<Item> f_iron_blocks;
    public static MTag<Item> f_netherite_nuggets;

    //Forge
    public static MTag<Item> c_copper_nuggets;
    public static MTag<Item> c_copper_ingots;
    public static MTag<Item> c_iron_nuggets;
    public static MTag<Item> c_iron_ingots;
    public static MTag<Item> c_iron_blocks;
    public static MTag<Item> c_netherite_nuggets;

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
    public static MTag<Item> coal;
    public static MTag<Item> stick;
        //Block
    public static MTag<Block> copper_blocks;
    public static MTag<Block> iron_blocks;
    public static MTag<Block> gold_blocks;
    public static MTag<Block> netherite_blocks;
    public static MTag<Block> vitralite_ore_replaceables;

    public static void init() {

        //Vanilla
        piglin_loved = MTag.vanilla(Registries.ITEM, "piglin_loved");
        trim_materials = MTag.vanilla(Registries.ITEM, "trim_materials");
        copper_tool_materials = MTag.vanilla(Registries.ITEM, "copper_tool_materials");

        mineable_pickaxe = MTag.vanilla(Registries.BLOCK, "mineable/pickaxe", "#metallics:copper_blocks", "#metallics:iron_blocks", "#metallics:gold_blocks", "#metallics:netherite_blocks");
        mineable_axe = MTag.vanilla(Registries.BLOCK, "mineable/axe");

        needs_stone_tool = MTag.vanilla(Registries.BLOCK, "needs_stone_tool", "#metallics:copper_blocks", "#metallics:iron_blocks");
        needs_iron_tool = MTag.vanilla(Registries.BLOCK, "needs_iron_tool", "#metallics:gold_blocks");
        needs_diamond_tool = MTag.vanilla(Registries.BLOCK, "needs_diamond_tool", "#metallics:netherite_blocks");

        incorrect_for_wooden_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_wooden_tool", "#metallics:copper_blocks", "#metallics:iron_blocks", "#metallics:gold_blocks", "#metallics:netherite_blocks");
        incorrect_for_stone_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_stone_tool", "#metallics:gold_blocks", "#metallics:netherite_blocks");
        incorrect_for_copper_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_copper_tool", "#metallics:netherite_blocks");
        incorrect_for_gold_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_gold_tool", "#metallics:netherite_blocks");
        incorrect_for_iron_tool = MTag.vanilla(Registries.BLOCK, "incorrect_for_iron_tool","#metallics:netherite_blocks");

        guarded_by_piglins = MTag.vanilla(Registries.BLOCK, "guarded_by_piglins", "#metallics:gold_blocks");
        piglin_repellents = MTag.vanilla(Registries.BLOCK,  "piglin_repellents");

        //Metallics
        coal = MTag.normal(Registries.ITEM, "coal", "minecraft:coal", "minecraft:charcoal", "~#c:coal", "~#forge:coals", "~#forge:coal", "~#forge:fuel");
        copper_nuggets = MTag.normal(Registries.ITEM, "copper_nuggets");
        copper_ingots = MTag.normal(Registries.ITEM, "copper_ingots");
        stick = MTag.normal(Registries.ITEM, "stick", "minecraft:stick", "~#c:rods/wooden", "~#forge:rods/wooden");

        copper_blocks = MTag.normal(Registries.BLOCK, "copper_blocks");
        iron_blocks = MTag.normal(Registries.BLOCK, "iron_blocks");
        gold_blocks = MTag.normal(Registries.BLOCK, "gold_blocks");
        netherite_blocks = MTag.normal(Registries.BLOCK, "netherite_blocks");

        vitralite_ore_replaceables = MTag.normal(Registries.BLOCK, "vitralite_ore_replaceables",  "minecraft:sandstone", "minecraft:red_sandstone", "minecraft:stone", "minecraft:deepslate", "minecraft:netherrack",
                "minecraft:blackstone", "minecraft:gravel", "~#c:stone", "~#forge:stone");

        //Forge
        f_copper_nuggets = MTag.forge(Registries.ITEM, "nuggets/copper", "#metallics:copper_nuggets");
        f_copper_ingots = MTag.forge(Registries.ITEM, "ingots/copper", "#metallics:copper_ingots");
        f_iron_nuggets = MTag.forge(Registries.ITEM, "nuggets/iron", "metallics:blue_iron_nugget");
        f_iron_ingots = MTag.forge(Registries.ITEM, "ingots/iron", "metallics:blue_iron_ingot");
        f_iron_blocks = MTag.forge(Registries.ITEM, "blocks/iron", "metallics:blue_iron_block");
        f_netherite_nuggets = MTag.forge(Registries.ITEM, "nuggets/netherite", "metallics:netherite_nugget");

        //Common
        c_copper_nuggets = MTag.common(Registries.ITEM, "nuggets/copper", "#metallics:copper_nuggets");
        c_copper_ingots = MTag.common(Registries.ITEM, "ingots/copper", "#metallics:copper_ingots");
        c_iron_nuggets = MTag.common(Registries.ITEM, "nuggets/iron", "metallics:blue_iron_nugget");
        c_iron_ingots = MTag.common(Registries.ITEM, "ingots/iron", "metallics:blue_iron_ingot");
        c_iron_blocks = MTag.common(Registries.ITEM, "blocks/iron", "metallics:blue_iron_block");
        c_netherite_nuggets = MTag.common(Registries.ITEM, "nuggets/netherite", "metallics:netherite_nugget");
    }
}
