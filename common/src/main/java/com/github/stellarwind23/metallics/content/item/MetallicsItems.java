package com.github.stellarwind23.metallics.content.item;

import com.github.stellarwind23.metallics.content.MetallicsTabs;
import com.github.stellarwind23.metallics.content.block.MetallicsBlocks;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.content.blockentity.MCampfireBlock;
import com.github.stellarwind23.metallics.util.MItem;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.item.armortrim.TrimMaterial;

import java.util.HashMap;

public class MetallicsItems {

    private static DeferredRegister<Item> ITEMS;
    private static final HashMap<Item, MCampfireBlock> COLORING_MAP = new HashMap<>();

    public static ResourceKey<TrimMaterial> EXPOSED_COPPER_TRIM;
    public static ResourceKey<TrimMaterial> WEATHERED_COPPER_TRIM;
    public static ResourceKey<TrimMaterial> OXIDIZED_COPPER_TRIM;

    //Chemical
    public static RegistrySupplier<Item> VITRALITE;
    public static RegistrySupplier<BlockItem> VITRALITE_BLOCK;

    //Soul
    public static RegistrySupplier<BlockItem> SOUL_JACK_O_LANTERN;

    //Copper
    public static RegistrySupplier<Item> COPPER_SALT;
    public static RegistrySupplier<BlockItem> VERIDIAN_TORCH;

    public static RegistrySupplier<Item> COPPER_NUGGET;
    public static RegistrySupplier<Item> EXPOSED_COPPER_NUGGET;
    public static RegistrySupplier<Item> WEATHERED_COPPER_NUGGET;
    public static RegistrySupplier<Item> OXIDIZED_COPPER_NUGGET;
    public static RegistrySupplier<Item> EXPOSED_COPPER_INGOT;
    public static RegistrySupplier<Item> WEATHERED_COPPER_INGOT;
    public static RegistrySupplier<Item> OXIDIZED_COPPER_INGOT;

    public static RegistrySupplier<BlockItem> COPPER_DOOR;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_DOOR;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_DOOR;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_DOOR;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_DOOR;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_DOOR;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_DOOR;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_DOOR;

    public static RegistrySupplier<BlockItem> COPPER_TRAPDOOR;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_TRAPDOOR;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_TRAPDOOR;

    public static RegistrySupplier<BlockItem> BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<BlockItem> EXPOSED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<BlockItem> WEATHERED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<BlockItem> OXIDIZED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<BlockItem> WAXED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_BRUSHED_COPPER_BLOCK;

    public static RegistrySupplier<BlockItem> BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> EXPOSED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WEATHERED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> OXIDIZED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_BRUSHED_COPPER_SLAB;

    public static RegistrySupplier<BlockItem> COPPER_LADDER;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_LADDER;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_LADDER;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_LADDER;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_LADDER;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_LADDER;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_LADDER;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_LADDER;

    public static RegistrySupplier<BlockItem> COPPER_MESH;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_MESH;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_MESH;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_MESH;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_MESH;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_MESH;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_MESH;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_MESH;

    public static RegistrySupplier<BlockItem> COPPER_GRATE;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_GRATE;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_GRATE;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_GRATE;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_GRATE;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_GRATE;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_GRATE;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_GRATE;

    public static RegistrySupplier<BlockItem> COPPER_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_GRATE_SLAB;

    public static RegistrySupplier<BlockItem> COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_MESH_TRAPDOOR;

    public static RegistrySupplier<BlockItem> COPPER_MESH_FENCE;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_MESH_FENCE;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_MESH_FENCE;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_MESH_FENCE;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_MESH_FENCE;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_MESH_FENCE;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_MESH_FENCE;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_MESH_FENCE;

    public static RegistrySupplier<BlockItem> COPPER_MESH_GATE;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_MESH_GATE;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_MESH_GATE;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_MESH_GATE;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_MESH_GATE;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_MESH_GATE;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_MESH_GATE;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_MESH_GATE;

    public static RegistrySupplier<DoubleHighBlockItem> COPPER_MESH_DOOR;
    public static RegistrySupplier<DoubleHighBlockItem> EXPOSED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoubleHighBlockItem> WEATHERED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoubleHighBlockItem> OXIDIZED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoubleHighBlockItem> WAXED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoubleHighBlockItem> WAXED_EXPOSED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoubleHighBlockItem> WAXED_WEATHERED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoubleHighBlockItem> WAXED_OXIDIZED_COPPER_MESH_DOOR;

    public static RegistrySupplier<BlockItem> COPPER_SLAB;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_SLAB;

    public static RegistrySupplier<BlockItem> VERIDIAN_CAMPFIRE;
    public static RegistrySupplier<BlockItem> VERIDIAN_JACK_O_LANTERN;

    public static RegistrySupplier<BlockItem> COPPER_CHAIN;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_CHAIN;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_CHAIN;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_CHAIN;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_CHAIN;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_CHAIN;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_CHAIN;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_CHAIN;

    public static RegistrySupplier<BlockItem> COPPER_BARS;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_BARS;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_BARS;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_BARS;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_BARS;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_BARS;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_BARS;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_BARS;

    public static RegistrySupplier<BlockItem> COPPER_LANTERN;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_LANTERN;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_LANTERN;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_LANTERN;

    public static RegistrySupplier<BlockItem> COPPER_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_SOUL_LANTERN;

    public static RegistrySupplier<BlockItem> VERIDIAN_LANTERN;
    public static RegistrySupplier<BlockItem> EXPOSED_VERIDIAN_LANTERN;
    public static RegistrySupplier<BlockItem> WEATHERED_VERIDIAN_LANTERN;
    public static RegistrySupplier<BlockItem> OXIDIZED_VERIDIAN_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_VERIDIAN_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_VERIDIAN_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_VERIDIAN_LANTERN;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_VERIDIAN_LANTERN;

    public static RegistrySupplier<BlockItem> COPPER_LAMP;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_LAMP;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_LAMP;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_LAMP;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_LAMP;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_LAMP;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_LAMP;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_LAMP;

    public static RegistrySupplier<BlockItem> COPPER_BUTTON;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_BUTTON;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_BUTTON;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_BUTTON;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_BUTTON;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_BUTTON;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_BUTTON;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_BUTTON;

    public static RegistrySupplier<BlockItem> COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_PRESSURE_PLATE;

    public static RegistrySupplier<BlockItem> COPPER_GLASS;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_GLASS;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_GLASS;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_GLASS;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_GLASS;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_GLASS;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_GLASS;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_GLASS;

    public static RegistrySupplier<BlockItem> COPPER_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_GLASS_SLAB;

    public static RegistrySupplier<BlockItem> COPPER_GLASS_PANE;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_GLASS_PANE;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_GLASS_PANE;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_GLASS_PANE;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_GLASS_PANE;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_GLASS_PANE;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_GLASS_PANE;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_GLASS_PANE;

    public static RegistrySupplier<BlockItem> COPPER_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_TINTED_GLASS;

    public static RegistrySupplier<BlockItem> COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> EXPOSED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WEATHERED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> OXIDIZED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_EXPOSED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_WEATHERED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> WAXED_OXIDIZED_COPPER_TINTED_GLASS_SLAB;

    //Iron
    public static RegistrySupplier<Item> IRON_SALT;

    public static RegistrySupplier<BlockItem> IRON_PLATED_BLOCK;
    public static RegistrySupplier<BlockItem> IRON_SLAB;
    public static RegistrySupplier<BlockItem> BRUSHED_IRON_BLOCK;
    public static RegistrySupplier<BlockItem> BRUSHED_IRON_SLAB;
    public static RegistrySupplier<BlockItem> CUT_IRON_BLOCK;
    public static RegistrySupplier<BlockItem> CUT_IRON_STAIRS;
    public static RegistrySupplier<BlockItem> CUT_IRON_SLAB;
    public static RegistrySupplier<BlockItem> CHISELED_IRON_BLOCK;
    public static RegistrySupplier<BlockItem> IRON_LADDER;
    public static RegistrySupplier<BlockItem> IRON_MESH;
    public static RegistrySupplier<BlockItem> IRON_MESH_FENCE;
    public static RegistrySupplier<BlockItem> IRON_MESH_GATE;
    public static RegistrySupplier<BlockItem> IRON_MESH_DOOR;
    public static RegistrySupplier<BlockItem> IRON_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> IRON_GRATE;
    public static RegistrySupplier<BlockItem> IRON_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> IRON_LAMP;
    public static RegistrySupplier<BlockItem> IRON_BUTTON;
    public static RegistrySupplier<BlockItem> IRON_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> IRON_GLASS;
    public static RegistrySupplier<BlockItem> IRON_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> IRON_GLASS_PANE;
    public static RegistrySupplier<BlockItem> IRON_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> IRON_TINTED_GLASS_SLAB;

    public static RegistrySupplier<BlockItem> FERROUS_TORCH;
    public static RegistrySupplier<BlockItem> FERROUS_CAMPFIRE;
    public static RegistrySupplier<BlockItem> FERROUS_JACK_O_LANTERN;
    public static RegistrySupplier<BlockItem> FERROUS_LANTERN;

    //Blue Iron
    public static RegistrySupplier<Item> BLUE_IRON_NUGGET;
    public static RegistrySupplier<Item> BLUE_IRON_INGOT;
    public static RegistrySupplier<Item> BLUE_IRON_SALT;

    public static RegistrySupplier<BlockItem> BLUE_IRON_CHAIN;
    public static RegistrySupplier<BlockItem> BLUE_IRON_LANTERN;
    public static RegistrySupplier<BlockItem> BLUE_IRON_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> BLUE_IRON_BARS;
    public static RegistrySupplier<BlockItem> BLUE_IRON_BLOCK;
    public static RegistrySupplier<BlockItem> BLUE_IRON_PLATED_BLOCK;
    public static RegistrySupplier<BlockItem> BLUE_IRON_SLAB;
    public static RegistrySupplier<BlockItem> BRUSHED_BLUE_IRON_BLOCK;
    public static RegistrySupplier<BlockItem> BRUSHED_BLUE_IRON_SLAB;
    public static RegistrySupplier<BlockItem> CUT_BLUE_IRON_BLOCK;
    public static RegistrySupplier<BlockItem> CUT_BLUE_IRON_STAIRS;
    public static RegistrySupplier<BlockItem> CUT_BLUE_IRON_SLAB;
    public static RegistrySupplier<BlockItem> CHISELED_BLUE_IRON_BLOCK;
    public static RegistrySupplier<DoubleHighBlockItem> BLUE_IRON_DOOR;
    public static RegistrySupplier<BlockItem> BLUE_IRON_TRAPDOOR;
    public static RegistrySupplier<BlockItem> BLUE_IRON_LADDER;
    public static RegistrySupplier<BlockItem> BLUE_IRON_MESH;
    public static RegistrySupplier<BlockItem> BLUE_IRON_MESH_FENCE;
    public static RegistrySupplier<BlockItem> BLUE_IRON_MESH_GATE;
    public static RegistrySupplier<DoubleHighBlockItem> BLUE_IRON_MESH_DOOR;
    public static RegistrySupplier<BlockItem> BLUE_IRON_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> BLUE_IRON_GRATE;
    public static RegistrySupplier<BlockItem> BLUE_IRON_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> BLUE_IRON_LAMP;
    public static RegistrySupplier<BlockItem> BLUE_IRON_BUTTON;
    public static RegistrySupplier<BlockItem> BLUE_IRON_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> BLUE_IRON_GLASS;
    public static RegistrySupplier<BlockItem> BLUE_IRON_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> BLUE_IRON_GLASS_PANE;
    public static RegistrySupplier<BlockItem> BLUE_IRON_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> BLUE_IRON_TINTED_GLASS_SLAB;

    public static RegistrySupplier<BlockItem> PALE_TORCH;
    public static RegistrySupplier<BlockItem> PALE_CAMPFIRE;
    public static RegistrySupplier<BlockItem> PALE_JACK_O_LANTERN;
    public static RegistrySupplier<BlockItem> PALE_LANTERN;

    //Gold
    public static RegistrySupplier<Item> GOLD_SALT;
    public static RegistrySupplier<BlockItem> AZURE_TORCH;
    public static RegistrySupplier<BlockItem> AZURE_CAMPFIRE;
    public static RegistrySupplier<BlockItem> AZURE_JACK_O_LANTERN;
    public static RegistrySupplier<BlockItem> GOLD_CHAIN;
    public static RegistrySupplier<BlockItem> GOLD_BARS;
    public static RegistrySupplier<BlockItem> GOLD_LANTERN;
    public static RegistrySupplier<BlockItem> GOLD_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> AZURE_LANTERN;

    public static RegistrySupplier<BlockItem> GOLD_PLATED_BLOCK;
    public static RegistrySupplier<BlockItem> GOLD_SLAB;
    public static RegistrySupplier<BlockItem> BRUSHED_GOLD_BLOCK;
    public static RegistrySupplier<BlockItem> BRUSHED_GOLD_SLAB;
    public static RegistrySupplier<BlockItem> CUT_GOLD_BLOCK;
    public static RegistrySupplier<BlockItem> CUT_GOLD_STAIRS;
    public static RegistrySupplier<BlockItem> CUT_GOLD_SLAB;
    public static RegistrySupplier<BlockItem> CHISELED_GOLD_BLOCK;
    public static RegistrySupplier<DoubleHighBlockItem> GOLD_DOOR;
    public static RegistrySupplier<BlockItem> GOLD_TRAPDOOR;
    public static RegistrySupplier<BlockItem> GOLD_LADDER;
    public static RegistrySupplier<BlockItem> GOLD_MESH;
    public static RegistrySupplier<BlockItem> GOLD_MESH_FENCE;
    public static RegistrySupplier<BlockItem> GOLD_MESH_GATE;
    public static RegistrySupplier<BlockItem> GOLD_MESH_TRAPDOOR;
    public static RegistrySupplier<DoubleHighBlockItem> GOLD_MESH_DOOR;
    public static RegistrySupplier<BlockItem> GOLD_GRATE;
    public static RegistrySupplier<BlockItem> GOLD_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> GOLD_LAMP;
    public static RegistrySupplier<BlockItem> GOLD_BUTTON;
    public static RegistrySupplier<BlockItem> GOLD_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> GOLD_GLASS;
    public static RegistrySupplier<BlockItem> GOLD_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> GOLD_GLASS_PANE;
    public static RegistrySupplier<BlockItem> GOLD_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> GOLD_TINTED_GLASS_SLAB;

    //Netherite
    public static RegistrySupplier<Item> NETHERITE_NUGGET;
    public static RegistrySupplier<Item> NETHERITE_SALT;
    public static RegistrySupplier<BlockItem> INFERNAL_TORCH;
    public static RegistrySupplier<BlockItem> INFERNAL_CAMPFIRE;
    public static RegistrySupplier<BlockItem> INFERNAL_JACK_O_LANTERN;
    public static RegistrySupplier<BlockItem> NETHERITE_LANTERN;
    public static RegistrySupplier<BlockItem> NETHERITE_SOUL_LANTERN;
    public static RegistrySupplier<BlockItem> INFERNAL_LANTERN;
    public static RegistrySupplier<BlockItem> NETHERITE_CHAIN;
    public static RegistrySupplier<BlockItem> NETHERITE_BARS;
    public static RegistrySupplier<BlockItem> NETHERITE_PLATED_BLOCK;
    public static RegistrySupplier<BlockItem> NETHERITE_SLAB;
    public static RegistrySupplier<BlockItem> BRUSHED_NETHERITE_BLOCK;
    public static RegistrySupplier<BlockItem> BRUSHED_NETHERITE_SLAB;
    public static RegistrySupplier<BlockItem> CUT_NETHERITE_BLOCK;
    public static RegistrySupplier<BlockItem> CUT_NETHERITE_STAIRS;
    public static RegistrySupplier<BlockItem> CUT_NETHERITE_SLAB;
    public static RegistrySupplier<BlockItem> CHISELED_NETHERITE_BLOCK;
    public static RegistrySupplier<DoubleHighBlockItem> NETHERITE_DOOR;
    public static RegistrySupplier<BlockItem> NETHERITE_TRAPDOOR;
    public static RegistrySupplier<BlockItem> NETHERITE_LADDER;
    public static RegistrySupplier<BlockItem> NETHERITE_MESH;
    public static RegistrySupplier<BlockItem> NETHERITE_MESH_FENCE;
    public static RegistrySupplier<BlockItem> NETHERITE_MESH_GATE;
    public static RegistrySupplier<DoubleHighBlockItem> NETHERITE_MESH_DOOR;
    public static RegistrySupplier<BlockItem> NETHERITE_MESH_TRAPDOOR;
    public static RegistrySupplier<BlockItem> NETHERITE_GRATE;
    public static RegistrySupplier<BlockItem> NETHERITE_GRATE_SLAB;
    public static RegistrySupplier<BlockItem> NETHERITE_LAMP;
    public static RegistrySupplier<BlockItem> NETHERITE_BUTTON;
    public static RegistrySupplier<BlockItem> NETHERITE_PRESSURE_PLATE;
    public static RegistrySupplier<BlockItem> NETHERITE_GLASS;
    public static RegistrySupplier<BlockItem> NETHERITE_GLASS_SLAB;
    public static RegistrySupplier<BlockItem> NETHERITE_GLASS_PANE;
    public static RegistrySupplier<BlockItem> NETHERITE_TINTED_GLASS;
    public static RegistrySupplier<BlockItem> NETHERITE_TINTED_GLASS_SLAB;

    //Model Types
    public static final String MDL_FLAT = "flat";
    public static final String MDL_FLAT_BLOCK = "flat_block";
    public static final String MDL_FLAT_HANDHELD = "flat_handheld";
    public static final String MDL_BLOCK_ITEM = "block_item";

    //Variants

    public static void init() {

        ITEMS = DeferredRegister.create(Metallics.MOD_ID, Registries.ITEM);

        EXPOSED_COPPER_TRIM = ResourceKey.create(Registries.TRIM_MATERIAL, new ResourceLocation(Metallics.MOD_ID, "exposed_copper"));
        WEATHERED_COPPER_TRIM = ResourceKey.create(Registries.TRIM_MATERIAL, new ResourceLocation(Metallics.MOD_ID, "weathered_copper"));
        OXIDIZED_COPPER_TRIM = ResourceKey.create(Registries.TRIM_MATERIAL, new ResourceLocation(Metallics.MOD_ID, "oxidized_copper"));

        //Register stuff here ▼▼▼
        VITRALITE = registerItem("vitralite", MItem.normal(MDL_FLAT, Item::new));
        VITRALITE_BLOCK = registerItem("vitralite_block", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.VITRALITE_BLOCK.get(), props)));

        //Tags
        var copperNuggetTags =  new String[]{"metallics:copper_nuggets"};
        var copperIngotsTags =  new String[]{"minecraft:trim_materials", "minecraft:copper_tool_materials", "metallics:copper_ingots"};
        var goldItemTags =      new String[]{"minecraft:piglin_loved"};

        //Soul
        SOUL_JACK_O_LANTERN = registerItem("soul_jack_o_lantern", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.SOUL_JACK_O_LANTERN.get(), props)));

        //Copper
        VERIDIAN_TORCH = registerItem("veridian_torch", MItem.normal(MDL_FLAT_BLOCK, props -> new StandingAndWallBlockItem(MetallicsBlocks.VERIDIAN_TORCH.get(), MetallicsBlocks.VERIDIAN_WALL_TORCH.get(), props, Direction.DOWN)));

        COPPER_NUGGET = registerItem("copper_nugget", MItem.withTags(MDL_FLAT, copperNuggetTags, Item::new));
        EXPOSED_COPPER_NUGGET = registerItem("exposed_copper_nugget", MItem.withTags(MDL_FLAT, copperNuggetTags, Item::new));
        WEATHERED_COPPER_NUGGET = registerItem("weathered_copper_nugget", MItem.withTags(MDL_FLAT, copperNuggetTags, Item::new));
        OXIDIZED_COPPER_NUGGET = registerItem("oxidized_copper_nugget", MItem.withTags(MDL_FLAT, copperNuggetTags, Item::new));

        COPPER_DOOR = registerItem("copper_door", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.COPPER_DOOR.get(), props)));
        EXPOSED_COPPER_DOOR = registerItem("exposed_copper_door", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_DOOR.get(), props)));
        WEATHERED_COPPER_DOOR = registerItem("weathered_copper_door", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_DOOR.get(), props)));
        OXIDIZED_COPPER_DOOR = registerItem("oxidized_copper_door", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_DOOR.get(), props)));

        COPPER_TRAPDOOR = registerItem("copper_trapdoor", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.COPPER_TRAPDOOR.get(), props)));
        EXPOSED_COPPER_TRAPDOOR = registerItem("exposed_copper_trapdoor", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_TRAPDOOR.get(), props)));
        WEATHERED_COPPER_TRAPDOOR = registerItem("weathered_copper_trapdoor", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_TRAPDOOR.get(), props)));
        OXIDIZED_COPPER_TRAPDOOR = registerItem("oxidized_copper_trapdoor", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_TRAPDOOR.get(), props)));

        COPPER_SALT = registerItem("copper_salt", MItem.normal(MDL_FLAT, MSaltItem::new));
        VERIDIAN_CAMPFIRE = registerItem("veridian_campfire", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.VERIDIAN_CAMPFIRE.get(), props)));
        VERIDIAN_JACK_O_LANTERN = registerItem("veridian_jack_o_lantern", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.VERIDIAN_JACK_O_LANTERN.get(), props)));

        COPPER_CHAIN = registerItem("copper_chain", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.COPPER_CHAIN.get(), props)));
        EXPOSED_COPPER_CHAIN = registerItem("exposed_copper_chain", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_CHAIN.get(), props)));
        WEATHERED_COPPER_CHAIN = registerItem("weathered_copper_chain", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_CHAIN.get(), props)));
        OXIDIZED_COPPER_CHAIN = registerItem("oxidized_copper_chain", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_CHAIN.get(), props)));

        COPPER_BARS = registerItem("copper_bars", MItem.normal(MDL_FLAT_BLOCK, props -> new BlockItem(MetallicsBlocks.COPPER_BARS.get(), props)));
        EXPOSED_COPPER_BARS = registerItem("exposed_copper_bars", MItem.normal(MDL_FLAT_BLOCK, props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_BARS.get(), props)));
        WEATHERED_COPPER_BARS = registerItem("weathered_copper_bars", MItem.normal(MDL_FLAT_BLOCK, props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_BARS.get(), props)));
        OXIDIZED_COPPER_BARS = registerItem("oxidized_copper_bars", MItem.normal(MDL_FLAT_BLOCK, props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_BARS.get(), props)));
        
        EXPOSED_COPPER_INGOT = registerItem("exposed_copper_ingot", MItem.withTags(MDL_FLAT, copperIngotsTags, Item::new));
        WEATHERED_COPPER_INGOT = registerItem("weathered_copper_ingot", MItem.withTags(MDL_FLAT, copperIngotsTags, Item::new));
        OXIDIZED_COPPER_INGOT = registerItem("oxidized_copper_ingot", MItem.withTags(MDL_FLAT, copperIngotsTags, Item::new));

        COPPER_LANTERN = registerItem("copper_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.COPPER_LANTERN.get(), props)));
        EXPOSED_COPPER_LANTERN = registerItem("exposed_copper_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_LANTERN.get(), props)));
        WEATHERED_COPPER_LANTERN = registerItem("weathered_copper_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_LANTERN.get(), props)));
        OXIDIZED_COPPER_LANTERN = registerItem("oxidized_copper_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_LANTERN.get(), props)));

        COPPER_SOUL_LANTERN = registerItem("copper_soul_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.COPPER_SOUL_LANTERN.get(), props)));
        EXPOSED_COPPER_SOUL_LANTERN = registerItem("exposed_copper_soul_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_SOUL_LANTERN.get(), props)));
        WEATHERED_COPPER_SOUL_LANTERN = registerItem("weathered_copper_soul_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_SOUL_LANTERN.get(), props)));
        OXIDIZED_COPPER_SOUL_LANTERN = registerItem("oxidized_copper_soul_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_SOUL_LANTERN.get(), props)));

        VERIDIAN_LANTERN = registerItem("veridian_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.VERIDIAN_LANTERN.get(), props)));
        EXPOSED_VERIDIAN_LANTERN = registerItem("exposed_veridian_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.EXPOSED_VERIDIAN_LANTERN.get(), props)));
        WEATHERED_VERIDIAN_LANTERN = registerItem("weathered_veridian_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WEATHERED_VERIDIAN_LANTERN.get(), props)));
        OXIDIZED_VERIDIAN_LANTERN = registerItem("oxidized_veridian_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.OXIDIZED_VERIDIAN_LANTERN.get(), props)));

        COPPER_LADDER = registerItem("copper_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.COPPER_LADDER.get(), props)));
        EXPOSED_COPPER_LADDER = registerItem("exposed_copper_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_LADDER.get(), props)));
        WEATHERED_COPPER_LADDER = registerItem("weathered_copper_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_LADDER.get(), props)));
        OXIDIZED_COPPER_LADDER = registerItem("oxidized_copper_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_LADDER.get(), props)));

        COPPER_GLASS = registerItem("copper_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_GLASS.get(), props)));
        EXPOSED_COPPER_GLASS = registerItem("exposed_copper_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_GLASS.get(), props)));
        WEATHERED_COPPER_GLASS = registerItem("weathered_copper_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_GLASS.get(), props)));
        OXIDIZED_COPPER_GLASS = registerItem("oxidized_copper_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_GLASS.get(), props)));

        COPPER_GLASS_SLAB = registerItem("copper_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_GLASS_SLAB.get(), props)));
        EXPOSED_COPPER_GLASS_SLAB = registerItem("exposed_copper_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_GLASS_SLAB.get(), props)));
        WEATHERED_COPPER_GLASS_SLAB = registerItem("weathered_copper_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_GLASS_SLAB.get(), props)));
        OXIDIZED_COPPER_GLASS_SLAB = registerItem("oxidized_copper_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_GLASS_SLAB.get(), props)));

        COPPER_GLASS_PANE = registerItem("copper_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.COPPER_GLASS_PANE.get(), props)).texture(modLoc("copper_glass")));
        EXPOSED_COPPER_GLASS_PANE = registerItem("exposed_copper_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_GLASS_PANE.get(), props)).texture(modLoc("exposed_copper_glass")));
        WEATHERED_COPPER_GLASS_PANE = registerItem("weathered_copper_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_GLASS_PANE.get(), props)).texture(modLoc("weathered_copper_glass")));
        OXIDIZED_COPPER_GLASS_PANE = registerItem("oxidized_copper_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_GLASS_PANE.get(), props)).texture(modLoc("oxidized_copper_glass")));

        COPPER_TINTED_GLASS = registerItem("copper_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_TINTED_GLASS.get(), props)));
        EXPOSED_COPPER_TINTED_GLASS = registerItem("exposed_copper_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_TINTED_GLASS.get(), props)));
        WEATHERED_COPPER_TINTED_GLASS = registerItem("weathered_copper_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_TINTED_GLASS.get(), props)));
        OXIDIZED_COPPER_TINTED_GLASS = registerItem("oxidized_copper_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_TINTED_GLASS.get(), props)));

        COPPER_TINTED_GLASS_SLAB = registerItem("copper_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_TINTED_GLASS_SLAB.get(), props)));
        EXPOSED_COPPER_TINTED_GLASS_SLAB = registerItem("exposed_copper_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_TINTED_GLASS_SLAB.get(), props)));
        WEATHERED_COPPER_TINTED_GLASS_SLAB = registerItem("weathered_copper_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_TINTED_GLASS_SLAB.get(), props)));
        OXIDIZED_COPPER_TINTED_GLASS_SLAB = registerItem("oxidized_copper_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_TINTED_GLASS_SLAB.get(), props)));

        COPPER_MESH = registerItem("copper_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.COPPER_MESH.get(), props)).texture(modLoc("copper_grate")));
        EXPOSED_COPPER_MESH = registerItem("exposed_copper_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_MESH.get(), props)).texture(modLoc("exposed_copper_grate")));
        WEATHERED_COPPER_MESH = registerItem("weathered_copper_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_MESH.get(), props)).texture(modLoc("weathered_copper_grate")));
        OXIDIZED_COPPER_MESH = registerItem("oxidized_copper_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_MESH.get(), props)).texture(modLoc("oxidized_copper_grate")));

        COPPER_GRATE = registerItem("copper_grate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.COPPER_GRATE.get(), props)));
        EXPOSED_COPPER_GRATE = registerItem("exposed_copper_grate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_GRATE.get(), props)));
        WEATHERED_COPPER_GRATE = registerItem("weathered_copper_grate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_GRATE.get(), props)));
        OXIDIZED_COPPER_GRATE = registerItem("oxidized_copper_grate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_GRATE.get(), props)));

        COPPER_GRATE_SLAB = registerItem("copper_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.COPPER_GRATE_SLAB.get(), props)));
        EXPOSED_COPPER_GRATE_SLAB = registerItem("exposed_copper_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_GRATE_SLAB.get(), props)));
        WEATHERED_COPPER_GRATE_SLAB = registerItem("weathered_copper_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_GRATE_SLAB.get(), props)));
        OXIDIZED_COPPER_GRATE_SLAB = registerItem("oxidized_copper_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_GRATE_SLAB.get(), props)));

        COPPER_LAMP = registerItem("copper_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_LAMP.get(), props)));
        EXPOSED_COPPER_LAMP = registerItem("exposed_copper_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_LAMP.get(), props)));
        WEATHERED_COPPER_LAMP = registerItem("weathered_copper_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_LAMP.get(), props)));
        OXIDIZED_COPPER_LAMP = registerItem("oxidized_copper_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_LAMP.get(), props)));

        COPPER_MESH_FENCE = registerItem("copper_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_MESH_FENCE.get(), props)));
        EXPOSED_COPPER_MESH_FENCE = registerItem("exposed_copper_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_MESH_FENCE.get(), props)));
        WEATHERED_COPPER_MESH_FENCE = registerItem("weathered_copper_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_MESH_FENCE.get(), props)));
        OXIDIZED_COPPER_MESH_FENCE = registerItem("oxidized_copper_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_MESH_FENCE.get(), props)));

        COPPER_MESH_GATE = registerItem("copper_mesh_gate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_MESH_GATE.get(), props)));
        EXPOSED_COPPER_MESH_GATE = registerItem("exposed_copper_mesh_gate", MItem.normal(MDL_BLOCK_ITEM, props -> new DoubleHighBlockItem(MetallicsBlocks.EXPOSED_COPPER_MESH_GATE.get(), props)));
        WEATHERED_COPPER_MESH_GATE = registerItem("weathered_copper_mesh_gate", MItem.normal(MDL_BLOCK_ITEM, props -> new DoubleHighBlockItem(MetallicsBlocks.WEATHERED_COPPER_MESH_GATE.get(), props)));
        OXIDIZED_COPPER_MESH_GATE = registerItem("oxidized_copper_mesh_gate", MItem.normal(MDL_BLOCK_ITEM, props -> new DoubleHighBlockItem(MetallicsBlocks.OXIDIZED_COPPER_MESH_GATE.get(), props)));

        COPPER_MESH_DOOR = registerItem("copper_mesh_door", MItem.normal(MDL_FLAT,props -> new DoubleHighBlockItem(MetallicsBlocks.COPPER_MESH_DOOR.get(), props)));
        EXPOSED_COPPER_MESH_DOOR = registerItem("exposed_copper_mesh_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.EXPOSED_COPPER_MESH_DOOR.get(), props)));
        WEATHERED_COPPER_MESH_DOOR = registerItem("weathered_copper_mesh_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.WEATHERED_COPPER_MESH_DOOR.get(), props)));
        OXIDIZED_COPPER_MESH_DOOR = registerItem("oxidized_copper_mesh_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.OXIDIZED_COPPER_MESH_DOOR.get(), props)));

        COPPER_MESH_TRAPDOOR = registerItem("copper_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_MESH_TRAPDOOR.get(), props)));
        EXPOSED_COPPER_MESH_TRAPDOOR = registerItem("exposed_copper_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_MESH_TRAPDOOR.get(), props)));
        WEATHERED_COPPER_MESH_TRAPDOOR = registerItem("weathered_copper_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_MESH_TRAPDOOR.get(), props)));
        OXIDIZED_COPPER_MESH_TRAPDOOR = registerItem("oxidized_copper_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_MESH_TRAPDOOR.get(), props)));

        COPPER_SLAB = registerItem("copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_SLAB.get(), props)));
        EXPOSED_COPPER_SLAB = registerItem("exposed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_SLAB.get(), props)));
        WEATHERED_COPPER_SLAB = registerItem("weathered_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_SLAB.get(), props)));
        OXIDIZED_COPPER_SLAB = registerItem("oxidized_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_SLAB.get(), props)));

        BRUSHED_COPPER_BLOCK= registerItem("brushed_copper_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BRUSHED_COPPER_BLOCK.get(), props)));
        EXPOSED_BRUSHED_COPPER_BLOCK = registerItem("exposed_brushed_copper_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_BRUSHED_COPPER_BLOCK.get(), props)));
        WEATHERED_BRUSHED_COPPER_BLOCK= registerItem("weathered_brushed_copper_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_BRUSHED_COPPER_BLOCK.get(), props)));
        OXIDIZED_BRUSHED_COPPER_BLOCK = registerItem("oxidized_brushed_copper_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_OXIDIZED_COPPER_BLOCK.get(), props)));

        BRUSHED_COPPER_SLAB= registerItem("brushed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BRUSHED_COPPER_SLAB.get(), props)));
        EXPOSED_BRUSHED_COPPER_SLAB = registerItem("exposed_brushed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_BRUSHED_COPPER_SLAB.get(), props)));
        WEATHERED_BRUSHED_COPPER_SLAB= registerItem("weathered_brushed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_BRUSHED_COPPER_SLAB.get(), props)));
        OXIDIZED_BRUSHED_COPPER_SLAB= registerItem("oxidized_brushed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_OXIDIZED_COPPER_SLAB.get(), props)));

        COPPER_BUTTON = registerItem("copper_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_BUTTON.get(), props)));
        EXPOSED_COPPER_BUTTON = registerItem("exposed_copper_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_BUTTON.get(), props)));
        WEATHERED_COPPER_BUTTON = registerItem("weathered_copper_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_BUTTON.get(), props)));
        OXIDIZED_COPPER_BUTTON = registerItem("oxidized_copper_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_BUTTON.get(), props)));

        COPPER_PRESSURE_PLATE = registerItem("copper_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.COPPER_PRESSURE_PLATE.get(), props)));
        EXPOSED_COPPER_PRESSURE_PLATE = registerItem("exposed_copper_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.EXPOSED_COPPER_PRESSURE_PLATE.get(), props)));
        WEATHERED_COPPER_PRESSURE_PLATE = registerItem("weathered_copper_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WEATHERED_COPPER_PRESSURE_PLATE.get(), props)));
        OXIDIZED_COPPER_PRESSURE_PLATE = registerItem("oxidized_copper_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.OXIDIZED_COPPER_PRESSURE_PLATE.get(), props)));

        //Waxed
        WAXED_COPPER_CHAIN = registerItem("waxed_copper_chain", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_CHAIN.get(), props)).reusing(modLoc("copper_chain")));
        WAXED_EXPOSED_COPPER_CHAIN = registerItem("waxed_exposed_copper_chain", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_CHAIN.get(), props)).reusing(modLoc("exposed_copper_chain")));
        WAXED_WEATHERED_COPPER_CHAIN = registerItem("waxed_weathered_copper_chain", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_CHAIN.get(), props)).reusing(modLoc("weathered_copper_chain")));
        WAXED_OXIDIZED_COPPER_CHAIN = registerItem("waxed_oxidized_copper_chain", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_CHAIN.get(), props)).reusing(modLoc("oxidized_copper_chain")));

        WAXED_COPPER_DOOR = registerItem("waxed_copper_door", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_DOOR.get(), props)).reusing(modLoc("copper_door")));
        WAXED_EXPOSED_COPPER_DOOR = registerItem("waxed_exposed_copper_door", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_DOOR.get(), props)).reusing(modLoc("exposed_copper_door")));
        WAXED_WEATHERED_COPPER_DOOR = registerItem("waxed_weathered_copper_door", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_DOOR.get(), props)).reusing(modLoc("weathered_copper_door")));
        WAXED_OXIDIZED_COPPER_DOOR = registerItem("waxed_oxidized_copper_door", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_DOOR.get(), props)).reusing(modLoc("oxidized_copper_door")));

        WAXED_COPPER_TRAPDOOR = registerItem("waxed_copper_trapdoor", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_TRAPDOOR.get(), props)).reusing(modLoc("copper_trapdoor")));
        WAXED_EXPOSED_COPPER_TRAPDOOR = registerItem("waxed_exposed_copper_trapdoor", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.get(), props)).reusing(modLoc("exposed_copper_trapdoor")));
        WAXED_WEATHERED_COPPER_TRAPDOOR = registerItem("waxed_weathered_copper_trapdoor", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.get(), props)).reusing(modLoc("weathered_copper_trapdoor")));
        WAXED_OXIDIZED_COPPER_TRAPDOOR = registerItem("waxed_oxidized_copper_trapdoor", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.get(), props)).reusing(modLoc("oxidized_copper_trapdoor")));

        WAXED_COPPER_BARS = registerItem("waxed_copper_bars", MItem.normal(MDL_FLAT_BLOCK, props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_BARS.get(), props)).reusing(modLoc("copper_bars")));
        WAXED_EXPOSED_COPPER_BARS = registerItem("waxed_exposed_copper_bars", MItem.normal(MDL_FLAT_BLOCK, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_BARS.get(), props)).reusing(modLoc("exposed_copper_bars")));
        WAXED_WEATHERED_COPPER_BARS = registerItem("waxed_weathered_copper_bars", MItem.normal(MDL_FLAT_BLOCK, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_BARS.get(), props)).reusing(modLoc("weathered_copper_bars")));
        WAXED_OXIDIZED_COPPER_BARS = registerItem("waxed_oxidized_copper_bars", MItem.normal(MDL_FLAT_BLOCK, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_BARS.get(), props)).reusing(modLoc("oxidized_copper_bars")));
        
        WAXED_COPPER_LANTERN = registerItem("waxed_copper_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_LANTERN.get(), props)).reusing(modLoc("copper_lantern")));
        WAXED_EXPOSED_COPPER_LANTERN = registerItem("waxed_exposed_copper_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_LANTERN.get(), props)).reusing(modLoc("exposed_copper_lantern")));
        WAXED_WEATHERED_COPPER_LANTERN = registerItem("waxed_weathered_copper_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_LANTERN.get(), props)).reusing(modLoc("weathered_copper_lantern")));
        WAXED_OXIDIZED_COPPER_LANTERN = registerItem("waxed_oxidized_copper_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_LANTERN.get(), props)).reusing(modLoc("oxidized_copper_lantern")));

        WAXED_COPPER_SOUL_LANTERN = registerItem("waxed_copper_soul_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_SOUL_LANTERN.get(), props)).reusing(modLoc("copper_soul_lantern")));
        WAXED_EXPOSED_COPPER_SOUL_LANTERN = registerItem("waxed_exposed_copper_soul_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_SOUL_LANTERN.get(), props)).reusing(modLoc("exposed_copper_soul_lantern")));
        WAXED_WEATHERED_COPPER_SOUL_LANTERN = registerItem("waxed_weathered_copper_soul_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_SOUL_LANTERN.get(), props)).reusing(modLoc("weathered_copper_soul_lantern")));
        WAXED_OXIDIZED_COPPER_SOUL_LANTERN = registerItem("waxed_oxidized_copper_soul_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_SOUL_LANTERN.get(), props)).reusing(modLoc("oxidized_copper_soul_lantern")));

        WAXED_VERIDIAN_LANTERN = registerItem("waxed_veridian_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_VERIDIAN_LANTERN.get(), props)).reusing(modLoc("veridian_lantern")));
        WAXED_EXPOSED_VERIDIAN_LANTERN = registerItem("waxed_exposed_veridian_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_VERIDIAN_LANTERN.get(), props)).reusing(modLoc("exposed_veridian_lantern")));
        WAXED_WEATHERED_VERIDIAN_LANTERN = registerItem("waxed_weathered_veridian_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_VERIDIAN_LANTERN.get(), props)).reusing(modLoc("weathered_veridian_lantern")));
        WAXED_OXIDIZED_VERIDIAN_LANTERN = registerItem("waxed_oxidized_veridian_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_VERIDIAN_LANTERN.get(), props)).reusing(modLoc("oxidized_veridian_lantern")));

        WAXED_COPPER_LAMP = registerItem("waxed_copper_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_LAMP.get(), props)).reusing(modLoc("copper_lamp")));
        WAXED_EXPOSED_COPPER_LAMP = registerItem("waxed_exposed_copper_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_LAMP.get(), props)).reusing(modLoc("exposed_copper_lamp")));
        WAXED_WEATHERED_COPPER_LAMP = registerItem("waxed_weathered_copper_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_LAMP.get(), props)).reusing(modLoc("weathered_copper_lamp")));
        WAXED_OXIDIZED_COPPER_LAMP = registerItem("waxed_oxidized_copper_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_LAMP.get(), props)).reusing(modLoc("oxidized_copper_lamp")));

        WAXED_COPPER_LADDER = registerItem("waxed_copper_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_LADDER.get(), props)).reusing(modLoc("copper_ladder")));
        WAXED_EXPOSED_COPPER_LADDER = registerItem("waxed_exposed_copper_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_LADDER.get(), props)).reusing(modLoc("exposed_copper_ladder")));
        WAXED_WEATHERED_COPPER_LADDER = registerItem("waxed_weathered_copper_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_LADDER.get(), props)).reusing(modLoc("weathered_copper_ladder")));
        WAXED_OXIDIZED_COPPER_LADDER = registerItem("waxed_oxidized_copper_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_LADDER.get(), props)).reusing(modLoc("oxidized_copper_ladder")));

        WAXED_COPPER_GLASS = registerItem("waxed_copper_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_GLASS.get(), props)).reusing(modLoc("copper_glass")));
        WAXED_EXPOSED_COPPER_GLASS = registerItem("waxed_exposed_copper_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_GLASS.get(), props)).reusing(modLoc("exposed_copper_glass")));
        WAXED_WEATHERED_COPPER_GLASS = registerItem("waxed_weathered_copper_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_GLASS.get(), props)).reusing(modLoc("weathered_copper_glass")));
        WAXED_OXIDIZED_COPPER_GLASS = registerItem("waxed_oxidized_copper_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_GLASS.get(), props)).reusing(modLoc("oxidized_copper_glass")));

        WAXED_COPPER_GLASS_SLAB = registerItem("waxed_copper_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_GLASS_SLAB.get(), props)).reusing(modLoc("copper_glass_slab")));
        WAXED_EXPOSED_COPPER_GLASS_SLAB = registerItem("waxed_exposed_copper_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_GLASS_SLAB.get(), props)).reusing(modLoc("exposed_copper_glass_slab")));
        WAXED_WEATHERED_COPPER_GLASS_SLAB = registerItem("waxed_weathered_copper_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_GLASS_SLAB.get(), props)).reusing(modLoc("weathered_copper_glass_slab")));
        WAXED_OXIDIZED_COPPER_GLASS_SLAB = registerItem("waxed_oxidized_copper_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_GLASS_SLAB.get(), props)).reusing(modLoc("oxidized_copper_glass_slab")));

        WAXED_COPPER_GLASS_PANE = registerItem("waxed_copper_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_GLASS_PANE.get(), props)).reusing(modLoc("copper_glass_pane")));
        WAXED_EXPOSED_COPPER_GLASS_PANE = registerItem("waxed_exposed_copper_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_GLASS_PANE.get(), props)).reusing(modLoc("exposed_copper_glass_pane")));
        WAXED_WEATHERED_COPPER_GLASS_PANE = registerItem("waxed_weathered_copper_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_GLASS_PANE.get(), props)).reusing(modLoc("weathered_copper_glass_pane")));
        WAXED_OXIDIZED_COPPER_GLASS_PANE = registerItem("waxed_oxidized_copper_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_GLASS_PANE.get(), props)).reusing(modLoc("oxidized_copper_glass_pane")));

        WAXED_COPPER_TINTED_GLASS = registerItem("waxed_copper_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_TINTED_GLASS.get(), props)).reusing(modLoc("copper_tinted_glass")));
        WAXED_EXPOSED_COPPER_TINTED_GLASS = registerItem("waxed_exposed_copper_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_TINTED_GLASS.get(), props)).reusing(modLoc("exposed_copper_tinted_glass")));
        WAXED_WEATHERED_COPPER_TINTED_GLASS = registerItem("waxed_weathered_copper_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_TINTED_GLASS.get(), props)).reusing(modLoc("weathered_copper_tinted_glass")));
        WAXED_OXIDIZED_COPPER_TINTED_GLASS = registerItem("waxed_oxidized_copper_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_TINTED_GLASS.get(), props)).reusing(modLoc("oxidized_copper_tinted_glass")));

        WAXED_COPPER_TINTED_GLASS_SLAB = registerItem("waxed_copper_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_TINTED_GLASS_SLAB.get(), props)).reusing(modLoc("copper_tinted_glass_slab")));
        WAXED_EXPOSED_COPPER_TINTED_GLASS_SLAB = registerItem("waxed_exposed_copper_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_TINTED_GLASS_SLAB.get(), props)).reusing(modLoc("exposed_copper_tinted_glass_slab")));
        WAXED_WEATHERED_COPPER_TINTED_GLASS_SLAB = registerItem("waxed_weathered_copper_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_TINTED_GLASS_SLAB.get(), props)).reusing(modLoc("weathered_copper_tinted_glass_slab")));
        WAXED_OXIDIZED_COPPER_TINTED_GLASS_SLAB = registerItem("waxed_oxidized_copper_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_TINTED_GLASS_SLAB.get(), props)).reusing(modLoc("oxidized_copper_tinted_glass_slab")));

        WAXED_COPPER_MESH = registerItem("waxed_copper_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_MESH.get(), props)).reusing(modLoc("copper_mesh")));
        WAXED_EXPOSED_COPPER_MESH = registerItem("waxed_exposed_copper_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH.get(), props)).reusing(modLoc("exposed_copper_mesh")));
        WAXED_WEATHERED_COPPER_MESH = registerItem("waxed_weathered_copper_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH.get(), props)).reusing(modLoc("weathered_copper_mesh")));
        WAXED_OXIDIZED_COPPER_MESH = registerItem("waxed_oxidized_copper_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH.get(), props)).reusing(modLoc("oxidized_copper_mesh")));

        WAXED_COPPER_GRATE = registerItem("waxed_copper_grate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_GRATE.get(), props)).reusing(modLoc("copper_grate")));
        WAXED_EXPOSED_COPPER_GRATE = registerItem("waxed_exposed_copper_grate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_GRATE.get(), props)).reusing(modLoc("exposed_copper_grate")));
        WAXED_WEATHERED_COPPER_GRATE = registerItem("waxed_weathered_copper_grate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_GRATE.get(), props)).reusing(modLoc("weathered_copper_grate")));
        WAXED_OXIDIZED_COPPER_GRATE = registerItem("waxed_oxidized_copper_grate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_GRATE.get(), props)).reusing(modLoc("oxidized_copper_grate")));

        WAXED_COPPER_GRATE_SLAB = registerItem("waxed_copper_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_GRATE_SLAB.get(), props)).reusing(modLoc("copper_grate_slab")));
        WAXED_EXPOSED_COPPER_GRATE_SLAB = registerItem("waxed_exposed_copper_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_GRATE_SLAB.get(), props)).reusing(modLoc("exposed_copper_grate_slab")));
        WAXED_WEATHERED_COPPER_GRATE_SLAB = registerItem("waxed_weathered_copper_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_GRATE_SLAB.get(), props)).reusing(modLoc("weathered_copper_grate_slab")));
        WAXED_OXIDIZED_COPPER_GRATE_SLAB = registerItem("waxed_oxidized_copper_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_GRATE_SLAB.get(), props)).reusing(modLoc("oxidized_copper_grate_slab")));

        WAXED_COPPER_MESH_FENCE = registerItem("waxed_copper_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_MESH_FENCE.get(), props)).reusing(modLoc("copper_mesh_fence")));
        WAXED_EXPOSED_COPPER_MESH_FENCE = registerItem("waxed_exposed_copper_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH_FENCE.get(), props)).reusing(modLoc("exposed_copper_mesh_fence")));
        WAXED_WEATHERED_COPPER_MESH_FENCE = registerItem("waxed_weathered_copper_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH_FENCE.get(), props)).reusing(modLoc("weathered_copper_mesh_fence")));
        WAXED_OXIDIZED_COPPER_MESH_FENCE = registerItem("waxed_oxidized_copper_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH_FENCE.get(), props)).reusing(modLoc("oxidized_copper_mesh_fence")));

        WAXED_COPPER_MESH_GATE = registerItem("waxed_copper_mesh_gate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_MESH_GATE.get(), props)).reusing(modLoc("copper_mesh_gate")));
        WAXED_EXPOSED_COPPER_MESH_GATE = registerItem("waxed_exposed_copper_mesh_gate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH_GATE.get(), props)).reusing(modLoc("exposed_copper_mesh_gate")));
        WAXED_WEATHERED_COPPER_MESH_GATE = registerItem("waxed_weathered_copper_mesh_gate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH_GATE.get(), props)).reusing(modLoc("weathered_copper_mesh_gate")));
        WAXED_OXIDIZED_COPPER_MESH_GATE = registerItem("waxed_oxidized_copper_mesh_gate", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH_GATE.get(), props)).reusing(modLoc("oxidized_copper_mesh_gate")));

        WAXED_COPPER_MESH_DOOR = registerItem("waxed_copper_mesh_door", MItem.normal(MDL_FLAT,props -> new DoubleHighBlockItem(MetallicsBlocks.WAXED_COPPER_MESH_DOOR.get(), props)).reusing(modLoc("copper_mesh_door")));
        WAXED_EXPOSED_COPPER_MESH_DOOR = registerItem("waxed_exposed_copper_mesh_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH_DOOR.get(), props)).reusing(modLoc("exposed_copper_mesh_door")));
        WAXED_WEATHERED_COPPER_MESH_DOOR = registerItem("waxed_weathered_copper_mesh_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH_DOOR.get(), props)).reusing(modLoc("weathered_copper_mesh_door")));
        WAXED_OXIDIZED_COPPER_MESH_DOOR = registerItem("waxed_oxidized_copper_mesh_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH_DOOR.get(), props)).reusing(modLoc("oxidized_copper_mesh_door")));

        WAXED_COPPER_MESH_TRAPDOOR = registerItem("waxed_copper_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_MESH_TRAPDOOR.get(), props)).reusing(modLoc("copper_mesh_trapdoor")));
        WAXED_EXPOSED_COPPER_MESH_TRAPDOOR = registerItem("waxed_exposed_copper_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH_TRAPDOOR.get(), props)).reusing(modLoc("exposed_copper_mesh_trapdoor")));
        WAXED_WEATHERED_COPPER_MESH_TRAPDOOR = registerItem("waxed_weathered_copper_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH_TRAPDOOR.get(), props)).reusing(modLoc("weathered_copper_mesh_trapdoor")));
        WAXED_OXIDIZED_COPPER_MESH_TRAPDOOR = registerItem("waxed_oxidized_copper_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH_TRAPDOOR.get(), props)).reusing(modLoc("oxidized_copper_mesh_trapdoor")));

        WAXED_COPPER_SLAB = registerItem("waxed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_SLAB.get(), props)).reusing(modLoc("copper_slab")));
        WAXED_EXPOSED_COPPER_SLAB = registerItem("waxed_exposed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_SLAB.get(), props)).reusing(modLoc("exposed_copper_slab")));
        WAXED_WEATHERED_COPPER_SLAB = registerItem("waxed_weathered_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_SLAB.get(), props)).reusing(modLoc("weathered_copper_slab")));
        WAXED_OXIDIZED_COPPER_SLAB = registerItem("waxed_oxidized_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_SLAB.get(), props)).reusing(modLoc("oxidized_copper_slab")));

        WAXED_BRUSHED_COPPER_BLOCK= registerItem("waxed_brushed_copper_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_BRUSHED_COPPER_BLOCK.get(), props)).reusing(modLoc("brushed_copper_block")));
        WAXED_EXPOSED_BRUSHED_COPPER_BLOCK = registerItem("waxed_exposed_brushed_copper_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_BRUSHED_COPPER_BLOCK.get(), props)).reusing(modLoc("exposed_brushed_copper_block")));
        WAXED_WEATHERED_BRUSHED_COPPER_BLOCK= registerItem("waxed_weathered_brushed_copper_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_BRUSHED_COPPER_BLOCK.get(), props)).reusing(modLoc("weathered_brushed_copper_block")));
        WAXED_OXIDIZED_BRUSHED_COPPER_BLOCK = registerItem("waxed_oxidized_brushed_copper_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_OXIDIZED_COPPER_BLOCK.get(), props)).reusing(modLoc("oxidized_brushed_copper_block")));

        WAXED_BRUSHED_COPPER_SLAB= registerItem("waxed_brushed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_BRUSHED_COPPER_SLAB.get(), props)).reusing(modLoc("brushed_copper_slab")));
        WAXED_EXPOSED_BRUSHED_COPPER_SLAB = registerItem("waxed_exposed_brushed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_BRUSHED_COPPER_SLAB.get(), props)).reusing(modLoc("exposed_brushed_copper_slab")));
        WAXED_WEATHERED_BRUSHED_COPPER_SLAB= registerItem("waxed_weathered_brushed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_BRUSHED_COPPER_SLAB.get(), props)).reusing(modLoc("weathered_brushed_copper_slab")));
        WAXED_OXIDIZED_BRUSHED_COPPER_SLAB= registerItem("waxed_oxidized_brushed_copper_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_OXIDIZED_COPPER_SLAB.get(), props)).reusing(modLoc("oxidized_brushed_copper_slab")));

        WAXED_COPPER_BUTTON = registerItem("waxed_copper_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_BUTTON.get(), props)).reusing(modLoc("copper_button")));
        WAXED_EXPOSED_COPPER_BUTTON = registerItem("waxed_exposed_copper_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_BUTTON.get(), props)).reusing(modLoc("exposed_copper_button")));
        WAXED_WEATHERED_COPPER_BUTTON = registerItem("waxed_weathered_copper_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_BUTTON.get(), props)).reusing(modLoc("weathered_copper_button")));
        WAXED_OXIDIZED_COPPER_BUTTON = registerItem("waxed_oxidized_copper_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_BUTTON.get(), props)).reusing(modLoc("oxidized_copper_button")));

        WAXED_COPPER_PRESSURE_PLATE = registerItem("waxed_copper_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_COPPER_PRESSURE_PLATE.get(), props)).reusing(modLoc("copper_pressure_plate")));
        WAXED_EXPOSED_COPPER_PRESSURE_PLATE = registerItem("waxed_exposed_copper_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_EXPOSED_COPPER_PRESSURE_PLATE.get(), props)).reusing(modLoc("exposed_copper_pressure_plate")));
        WAXED_WEATHERED_COPPER_PRESSURE_PLATE = registerItem("waxed_weathered_copper_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_WEATHERED_COPPER_PRESSURE_PLATE.get(), props)).reusing(modLoc("weathered_copper_pressure_plate")));
        WAXED_OXIDIZED_COPPER_PRESSURE_PLATE = registerItem("waxed_oxidized_copper_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.WAXED_OXIDIZED_COPPER_PRESSURE_PLATE.get(), props)).reusing(modLoc("oxidized_copper_pressure_plate")));

        //Iron
        IRON_SALT = registerItem("iron_salt", MItem.normal(MDL_FLAT, MSaltItem::new));
        FERROUS_TORCH = registerItem("ferrous_torch", MItem.normal(MDL_FLAT_BLOCK, props -> new StandingAndWallBlockItem(MetallicsBlocks.FERROUS_TORCH.get(), MetallicsBlocks.FERROUS_WALL_TORCH.get(), props, Direction.DOWN)));
        FERROUS_CAMPFIRE = registerItem("ferrous_campfire", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.FERROUS_CAMPFIRE.get(), props)));
        FERROUS_JACK_O_LANTERN = registerItem("ferrous_jack_o_lantern", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.FERROUS_JACK_O_LANTERN.get(), props)));
        FERROUS_LANTERN = registerItem("ferrous_lantern", MItem.normal(MDL_FLAT,props -> new BlockItem(MetallicsBlocks.FERROUS_LANTERN.get(), props)));

        IRON_LADDER = registerItem("iron_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.IRON_LADDER.get(), props)));
        IRON_MESH = registerItem("iron_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.IRON_MESH.get(), props)).texture(modLoc("iron_grate")));
        IRON_GRATE = registerItem("iron_grate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_GRATE.get(), props)));
        IRON_GRATE_SLAB = registerItem("iron_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.IRON_GRATE_SLAB.get(), props)));
        IRON_MESH_FENCE = registerItem("iron_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_MESH_FENCE.get(), props)));
        IRON_MESH_GATE = registerItem("iron_mesh_gate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_MESH_GATE.get(), props)));
        IRON_MESH_DOOR = registerItem("iron_mesh_door", MItem.normal(MDL_FLAT,props -> new BlockItem(MetallicsBlocks.IRON_MESH_DOOR.get(), props)));
        IRON_MESH_TRAPDOOR = registerItem("iron_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_MESH_TRAPDOOR.get(), props)));
        IRON_PLATED_BLOCK = registerItem("iron_plated_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_PLATED_BLOCK.get(), props)));
        IRON_SLAB = registerItem("iron_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_SLAB.get(), props)));
        BRUSHED_IRON_BLOCK= registerItem("brushed_iron_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BRUSHED_IRON_BLOCK.get(), props)));
        BRUSHED_IRON_SLAB= registerItem("brushed_iron_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BRUSHED_IRON_SLAB.get(), props)));
        CUT_IRON_BLOCK= registerItem("cut_iron_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CUT_IRON_BLOCK.get(), props)));
        CUT_IRON_STAIRS = registerItem("cut_iron_stairs", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CUT_IRON_STAIRS.get(), props)));
        CUT_IRON_SLAB = registerItem("cut_iron_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CUT_IRON_SLAB.get(), props)));
        CHISELED_IRON_BLOCK = registerItem("chiseled_iron_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CHISELED_IRON_BLOCK.get(), props)));
        IRON_LAMP = registerItem("iron_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_LAMP.get(), props)));
        IRON_BUTTON = registerItem("iron_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_BUTTON.get(), props)));
        IRON_PRESSURE_PLATE = registerItem("iron_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_PRESSURE_PLATE.get(), props)));
        IRON_GLASS = registerItem("iron_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_GLASS.get(), props)));
        IRON_GLASS_SLAB = registerItem("iron_glass_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.IRON_GLASS_SLAB.get(), props)));
        IRON_GLASS_PANE = registerItem("iron_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.IRON_GLASS_PANE.get(), props)).texture(modLoc("iron_glass")));
        IRON_TINTED_GLASS = registerItem("iron_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.IRON_TINTED_GLASS.get(), props)));
        IRON_TINTED_GLASS_SLAB = registerItem("iron_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.IRON_TINTED_GLASS_SLAB.get(), props)));

        //Blue Iron
        BLUE_IRON_NUGGET = registerItem("blue_iron_nugget", MItem.normal(MDL_FLAT, Item::new));
        BLUE_IRON_SALT = registerItem("blue_iron_salt", MItem.normal(MDL_FLAT, MSaltItem::new));
        PALE_TORCH = registerItem("pale_torch", MItem.normal(MDL_FLAT_BLOCK, props -> new StandingAndWallBlockItem(MetallicsBlocks.PALE_TORCH.get(), MetallicsBlocks.PALE_WALL_TORCH.get(), props, Direction.DOWN)));
        PALE_CAMPFIRE = registerItem("pale_campfire", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.PALE_CAMPFIRE.get(), props)));
        PALE_JACK_O_LANTERN = registerItem("pale_jack_o_lantern", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.PALE_JACK_O_LANTERN.get(), props)));
        BLUE_IRON_LANTERN = registerItem("blue_iron_lantern", MItem.normal(MDL_FLAT,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_LANTERN.get(), props)).texture(vanLoc("lantern")));
        BLUE_IRON_SOUL_LANTERN = registerItem("blue_iron_soul_lantern", MItem.normal(MDL_FLAT,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_SOUL_LANTERN.get(), props)).texture(vanLoc("soul_lantern")));
        PALE_LANTERN = registerItem("pale_lantern", MItem.normal(MDL_FLAT,props -> new BlockItem(MetallicsBlocks.PALE_LANTERN.get(), props)));

        BLUE_IRON_INGOT = registerItem("blue_iron_ingot", MItem.normal(MDL_FLAT, Item::new));
        BLUE_IRON_BLOCK = registerItem("blue_iron_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_BLOCK.get(), props)));
        BLUE_IRON_CHAIN = registerItem("blue_iron_chain", MItem.normal(MDL_FLAT,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_CHAIN.get(), props)).texture(vanLoc("chain")));
        BLUE_IRON_BARS = registerItem("blue_iron_bars", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_BARS.get(), props)));
        BLUE_IRON_DOOR = registerItem("blue_iron_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.BLUE_IRON_DOOR.get(), props)));
        BLUE_IRON_TRAPDOOR = registerItem("blue_iron_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_TRAPDOOR.get(), props)));
        BLUE_IRON_LADDER = registerItem("blue_iron_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_LADDER.get(), props)));
        BLUE_IRON_MESH = registerItem("blue_iron_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_MESH.get(), props)).texture(modLoc("blue_iron_grate")));
        BLUE_IRON_MESH_FENCE = registerItem("blue_iron_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_MESH_FENCE.get(), props)));
        BLUE_IRON_MESH_GATE = registerItem("blue_iron_mesh_gate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_MESH_GATE.get(), props)));
        BLUE_IRON_MESH_DOOR = registerItem("blue_iron_mesh_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.BLUE_IRON_MESH_DOOR.get(), props)));
        BLUE_IRON_MESH_TRAPDOOR = registerItem("blue_iron_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_MESH_TRAPDOOR.get(), props)));
        BLUE_IRON_GRATE = registerItem("blue_iron_grate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_GRATE.get(), props)));
        BLUE_IRON_GRATE_SLAB = registerItem("blue_iron_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.BLUE_IRON_GRATE_SLAB.get(), props)));
        BLUE_IRON_PLATED_BLOCK = registerItem("blue_iron_plated_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_PLATED_BLOCK.get(), props)));
        BLUE_IRON_SLAB = registerItem("blue_iron_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_SLAB.get(), props)));
        BRUSHED_BLUE_IRON_BLOCK= registerItem("brushed_blue_iron_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BRUSHED_BLUE_IRON_BLOCK.get(), props)));
        BRUSHED_BLUE_IRON_SLAB= registerItem("brushed_blue_iron_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BRUSHED_BLUE_IRON_SLAB.get(), props)));
        CUT_BLUE_IRON_BLOCK= registerItem("cut_blue_iron_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CUT_BLUE_IRON_BLOCK.get(), props)));
        CUT_BLUE_IRON_STAIRS = registerItem("cut_blue_iron_stairs", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CUT_BLUE_IRON_STAIRS.get(), props)));
        CUT_BLUE_IRON_SLAB = registerItem("cut_blue_iron_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CUT_BLUE_IRON_SLAB.get(), props)));
        CHISELED_BLUE_IRON_BLOCK = registerItem("chiseled_blue_iron_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CHISELED_BLUE_IRON_BLOCK.get(), props)));
        BLUE_IRON_LAMP = registerItem("blue_iron_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_LAMP.get(), props)));
        BLUE_IRON_BUTTON = registerItem("blue_iron_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_BUTTON.get(), props)));
        BLUE_IRON_PRESSURE_PLATE = registerItem("blue_iron_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_PRESSURE_PLATE.get(), props)));
        BLUE_IRON_GLASS_SLAB = registerItem("blue_iron_glass_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.BLUE_IRON_GLASS_SLAB.get(), props)));
        BLUE_IRON_GLASS = registerItem("blue_iron_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_GLASS.get(), props)));
        BLUE_IRON_GLASS_PANE = registerItem("blue_iron_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_GLASS_PANE.get(), props)).texture(modLoc("blue_iron_glass")));
        BLUE_IRON_TINTED_GLASS = registerItem("blue_iron_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BLUE_IRON_TINTED_GLASS.get(), props)));
        BLUE_IRON_TINTED_GLASS_SLAB = registerItem("blue_iron_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.BLUE_IRON_TINTED_GLASS_SLAB.get(), props)));

        //Gold
        GOLD_SALT = registerItem("gold_salt", MItem.normal(MDL_FLAT, MSaltItem::new));
        AZURE_TORCH = registerItem("azure_torch", MItem.normal(MDL_FLAT_BLOCK, props -> new StandingAndWallBlockItem(MetallicsBlocks.AZURE_TORCH.get(), MetallicsBlocks.AZURE_WALL_TORCH.get(), props, Direction.DOWN)));
        AZURE_CAMPFIRE = registerItem("azure_campfire", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.AZURE_CAMPFIRE.get(), props)));
        AZURE_JACK_O_LANTERN = registerItem("azure_jack_o_lantern", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.AZURE_JACK_O_LANTERN.get(), props)));
        GOLD_LANTERN = registerItem("gold_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.GOLD_LANTERN.get(), props)));
        GOLD_SOUL_LANTERN = registerItem("gold_soul_lantern", MItem.withTags(MDL_FLAT, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_SOUL_LANTERN.get(), props)));
        AZURE_LANTERN = registerItem("azure_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.AZURE_LANTERN.get(), props)));

        GOLD_CHAIN = registerItem("gold_chain", MItem.withTags(MDL_FLAT, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_CHAIN.get(), props)));
        GOLD_BARS = registerItem("gold_bars", MItem.withTags(MDL_FLAT_BLOCK, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_BARS.get(), props)));
        GOLD_DOOR = registerItem("gold_door", MItem.withTags(MDL_FLAT, goldItemTags, props -> new DoubleHighBlockItem(MetallicsBlocks.GOLD_DOOR.get(), props)));
        GOLD_TRAPDOOR = registerItem("gold_trapdoor", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_TRAPDOOR.get(), props)));
        GOLD_LADDER = registerItem("gold_ladder", MItem.withTags(MDL_FLAT_BLOCK, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_LADDER.get(), props)));
        GOLD_MESH = registerItem("gold_mesh", MItem.withTags(MDL_FLAT_BLOCK, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_MESH.get(), props)).texture(modLoc("gold_grate")));
        GOLD_MESH_FENCE = registerItem("gold_mesh_fence", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_MESH_FENCE.get(), props)));
        GOLD_MESH_GATE = registerItem("gold_mesh_gate", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_MESH_GATE.get(), props)));
        GOLD_MESH_DOOR = registerItem("gold_mesh_door", MItem.withTags(MDL_FLAT, goldItemTags, props -> new DoubleHighBlockItem(MetallicsBlocks.GOLD_MESH_DOOR.get(), props)));
        GOLD_MESH_TRAPDOOR = registerItem("gold_mesh_trapdoor", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_MESH_TRAPDOOR.get(), props)));
        GOLD_GRATE = registerItem("gold_grate", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_GRATE.get(), props)));
        GOLD_GRATE_SLAB = registerItem("gold_grate_slab", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_GRATE_SLAB.get(), props)));
        GOLD_PLATED_BLOCK = registerItem("gold_plated_block", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_PLATED_BLOCK.get(), props)));
        GOLD_SLAB = registerItem("gold_slab", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_SLAB.get(), props)));
        BRUSHED_GOLD_BLOCK= registerItem("brushed_gold_block", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.BRUSHED_GOLD_BLOCK.get(), props)));
        BRUSHED_GOLD_SLAB= registerItem("brushed_gold_slab", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.BRUSHED_GOLD_SLAB.get(), props)));
        CUT_GOLD_BLOCK = registerItem("cut_gold_block", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.CUT_GOLD_BLOCK.get(), props)));
        CHISELED_GOLD_BLOCK = registerItem("chiseled_gold_block", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.CHISELED_GOLD_BLOCK.get(), props)));
        CUT_GOLD_STAIRS = registerItem("cut_gold_stairs", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.CUT_GOLD_STAIRS.get(), props)));
        CUT_GOLD_SLAB = registerItem("cut_gold_slab", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.CUT_GOLD_SLAB.get(), props)));
        GOLD_LAMP = registerItem("gold_lamp", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_LAMP.get(), props)));
        GOLD_BUTTON = registerItem("gold_button", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_BUTTON.get(), props)));
        GOLD_PRESSURE_PLATE = registerItem("gold_pressure_plate", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_PRESSURE_PLATE.get(), props)));
        GOLD_GLASS = registerItem("gold_glass", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_GLASS.get(), props)));
        GOLD_GLASS_SLAB = registerItem("gold_glass_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.GOLD_GLASS_SLAB.get(), props)));
        GOLD_GLASS_PANE = registerItem("gold_glass_pane", MItem.withTags(MDL_FLAT_BLOCK, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_GLASS_PANE.get(), props)).texture(modLoc("gold_glass")));
        GOLD_TINTED_GLASS = registerItem("gold_tinted_glass", MItem.withTags(MDL_BLOCK_ITEM, goldItemTags, props -> new BlockItem(MetallicsBlocks.GOLD_TINTED_GLASS.get(), props)));
        GOLD_TINTED_GLASS_SLAB = registerItem("gold_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.GOLD_TINTED_GLASS_SLAB.get(), props)));

        //Netherite
        NETHERITE_NUGGET = registerItem("netherite_nugget", MItem.normal(MDL_FLAT, props -> new Item(props.fireResistant())));
        NETHERITE_SALT = registerItem("netherite_salt", MItem.normal(MDL_FLAT, MSaltItem::new));
        INFERNAL_TORCH = registerItem("infernal_torch", MItem.normal(MDL_FLAT_BLOCK, props -> new StandingAndWallBlockItem(MetallicsBlocks.INFERNAL_TORCH.get(), MetallicsBlocks.INFERNAL_WALL_TORCH.get(), props, Direction.DOWN)));
        INFERNAL_CAMPFIRE = registerItem("infernal_campfire", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.INFERNAL_CAMPFIRE.get(), props)));
        INFERNAL_JACK_O_LANTERN = registerItem("infernal_jack_o_lantern", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.INFERNAL_JACK_O_LANTERN.get(), props.fireResistant())));
        NETHERITE_LANTERN = registerItem("netherite_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.NETHERITE_LANTERN.get(), props.fireResistant())));
        NETHERITE_SOUL_LANTERN = registerItem("netherite_soul_lantern", MItem.normal(MDL_FLAT, props -> new BlockItem(MetallicsBlocks.NETHERITE_SOUL_LANTERN.get(), props.fireResistant())));
        INFERNAL_LANTERN = registerItem("infernal_lantern", MItem.normal(MDL_FLAT,props -> new BlockItem(MetallicsBlocks.INFERNAL_LANTERN.get(), props.fireResistant())));
        NETHERITE_CHAIN = registerItem("netherite_chain", MItem.normal(MDL_FLAT,props -> new BlockItem(MetallicsBlocks.NETHERITE_CHAIN.get(), props.fireResistant())));
        NETHERITE_BARS = registerItem("netherite_bars", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.NETHERITE_BARS.get(), props.fireResistant())));
        NETHERITE_DOOR = registerItem("netherite_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.NETHERITE_DOOR.get(), props.fireResistant())));
        NETHERITE_TRAPDOOR = registerItem("netherite_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_TRAPDOOR.get(), props.fireResistant())));
        NETHERITE_LADDER = registerItem("netherite_ladder", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.NETHERITE_LADDER.get(), props.fireResistant())));
        NETHERITE_MESH = registerItem("netherite_mesh", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.NETHERITE_MESH.get(), props.fireResistant())).texture(modLoc("netherite_grate")));
        NETHERITE_MESH_FENCE = registerItem("netherite_mesh_fence", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_MESH_FENCE.get(), props.fireResistant())));
        NETHERITE_MESH_GATE = registerItem("netherite_mesh_gate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_MESH_GATE.get(), props.fireResistant())));
        NETHERITE_MESH_DOOR = registerItem("netherite_mesh_door", MItem.normal(MDL_FLAT, props -> new DoubleHighBlockItem(MetallicsBlocks.NETHERITE_MESH_DOOR.get(), props.fireResistant())));
        NETHERITE_MESH_TRAPDOOR = registerItem("netherite_mesh_trapdoor", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_MESH_TRAPDOOR.get(), props.fireResistant())));
        NETHERITE_GRATE = registerItem("netherite_grate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_GRATE.get(), props.fireResistant())));
        NETHERITE_GRATE_SLAB = registerItem("netherite_grate_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.NETHERITE_GRATE_SLAB.get(), props.fireResistant())));
        NETHERITE_PLATED_BLOCK = registerItem("netherite_plated_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_PLATED_BLOCK.get(), props.fireResistant())));
        NETHERITE_SLAB = registerItem("netherite_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_SLAB.get(), props.fireResistant())));
        BRUSHED_NETHERITE_BLOCK= registerItem("brushed_netherite_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BRUSHED_NETHERITE_BLOCK.get(), props.fireResistant())));
        BRUSHED_NETHERITE_SLAB= registerItem("brushed_netherite_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.BRUSHED_NETHERITE_SLAB.get(), props.fireResistant())));
        CUT_NETHERITE_BLOCK= registerItem("cut_netherite_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CUT_NETHERITE_BLOCK.get(), props.fireResistant())));
        CUT_NETHERITE_STAIRS = registerItem("cut_netherite_stairs", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CUT_NETHERITE_STAIRS.get(), props.fireResistant())));
        CUT_NETHERITE_SLAB = registerItem("cut_netherite_slab", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CUT_NETHERITE_SLAB.get(), props.fireResistant())));
        CHISELED_NETHERITE_BLOCK = registerItem("chiseled_netherite_block", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.CHISELED_NETHERITE_BLOCK.get(), props.fireResistant())));
        NETHERITE_LAMP = registerItem("netherite_lamp", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_LAMP.get(), props.fireResistant())));
        NETHERITE_BUTTON = registerItem("netherite_button", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_BUTTON.get(), props.fireResistant())));
        NETHERITE_PRESSURE_PLATE = registerItem("netherite_pressure_plate", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_PRESSURE_PLATE.get(), props.fireResistant())));
        NETHERITE_GLASS_SLAB = registerItem("netherite_glass_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.NETHERITE_GLASS_SLAB.get(), props)));
        NETHERITE_GLASS = registerItem("netherite_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_GLASS.get(), props.fireResistant())));
        NETHERITE_GLASS_PANE = registerItem("netherite_glass_pane", MItem.normal(MDL_FLAT_BLOCK,props -> new BlockItem(MetallicsBlocks.NETHERITE_GLASS_PANE.get(), props.fireResistant())).texture(modLoc("netherite_glass")));
        NETHERITE_TINTED_GLASS = registerItem("netherite_tinted_glass", MItem.normal(MDL_BLOCK_ITEM,props -> new BlockItem(MetallicsBlocks.NETHERITE_TINTED_GLASS.get(), props.fireResistant())));
        NETHERITE_TINTED_GLASS_SLAB = registerItem("netherite_tinted_glass_slab", MItem.normal(MDL_BLOCK_ITEM, props -> new BlockItem(MetallicsBlocks.NETHERITE_TINTED_GLASS_SLAB.get(), props)));

        //Register stuff here ▲▲▲

        ITEMS.register();

        // Vanilla items this mod re-textures (block items follow the vanilla block override in MetallicsBlocks).
        // Textures are plain ids (metallics:iron_door -> metallics:item/iron_door), models are written to the metallics namespace.
        overrideItem("iron_block",      MItem.vanillaOverride(MDL_BLOCK_ITEM, Items.IRON_BLOCK));
        overrideItem("iron_door",       MItem.vanillaOverride(MDL_FLAT, Items.IRON_DOOR).texture(modLoc("iron_door")));
        overrideItem("iron_trapdoor",   MItem.vanillaOverride(MDL_BLOCK_ITEM, Items.IRON_TRAPDOOR));
        overrideItem("iron_bars",       MItem.vanillaOverride(MDL_FLAT_BLOCK, Items.IRON_BARS).texture(modLoc("iron_bars")));

        overrideItem("lantern",         MItem.vanillaOverride(MDL_FLAT, Items.LANTERN).texture(modLoc("iron_lantern")));
        overrideItem("soul_lantern",    MItem.vanillaOverride(MDL_FLAT, Items.SOUL_LANTERN).texture(modLoc("iron_soul_lantern")));
        overrideItem("chain",      MItem.vanillaOverride(MDL_FLAT, Items.CHAIN).texture(modLoc("iron_chain")));


        Metallics.LOGGER.info("Declared {} items...", MItem.MOD_ITEMS.size());
    }

    public static void coloringInit() {
        registerColoring(COPPER_SALT.get(), MetallicsBlocks.VERIDIAN_CAMPFIRE.get());
        registerColoring(IRON_SALT.get(), MetallicsBlocks.FERROUS_CAMPFIRE.get());
        registerColoring(BLUE_IRON_SALT.get(), MetallicsBlocks.PALE_CAMPFIRE.get());
        registerColoring(GOLD_SALT.get(), MetallicsBlocks.AZURE_CAMPFIRE.get());
        registerColoring(NETHERITE_SALT.get(), MetallicsBlocks.INFERNAL_CAMPFIRE.get());
    }

    @SuppressWarnings("UnstableApiUsage")
    private static <T extends Item> RegistrySupplier<T> registerItem(String name, MItem<T> mItem) {
        ResourceLocation id = new ResourceLocation(Metallics.MOD_ID, name);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);

        mItem.declare(id);
        // Constructed inside the supplier so that it runs during the registry event (BlockItems need their block to be registered).
        return ITEMS.register(id, () -> {
            T item = mItem.itemSource().resolve(new Item.Properties().arch$tab(MetallicsTabs.TAB));
            mItem.setInstance(item);
            return item;
        });
    }

    private static ResourceLocation vanLoc(String path) {
        return new ResourceLocation("minecraft", path);
    }

    private static ResourceLocation modLoc(String path) {
        return new ResourceLocation(Metallics.MOD_ID, path);
    }

    /** Registers a vanilla item that this mod re-textures, so datagen treats it like one of the mod's own items. */
    private static <T extends Item> void overrideItem(String name, MItem<T> mItem) {
        ResourceLocation id = new ResourceLocation("minecraft", name);
        if(!BuiltInRegistries.ITEM.containsKey(id)) {
            throw new IllegalStateException("There is no vanilla item " + id);
        }
        mItem.handOverInstance(id, mItem.itemSource().resolve(null));
    }

    public static void registerColoring(Item salt, MCampfireBlock campfireBlock) {
        COLORING_MAP.put(salt, campfireBlock);
    }

    public static boolean isColoringItem(ItemStack salt) {
        return COLORING_MAP.containsKey(salt.getItem());
    }

    public static MCampfireBlock getColorResult(ItemStack salt) {
        return COLORING_MAP.get(salt.getItem());
    }
}
