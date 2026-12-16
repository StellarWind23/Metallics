package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.client.content.MetallicsParticleTypes;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.object.*;
import com.github.stellarwind23.metallics.util.*;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.HashMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class MetallicsBlocks {

    private static DeferredRegister<Block> BLOCKS;
    private static final HashMap<Block, Block> BRUSHABLE_MAP = new HashMap<>();

    private static final MBlockProps torchProps = new MBlockProps()
            .noCollision()
            .instabreak()
            .lightLevel((blockState) -> 14)
            .sound(SoundType.WOOD)
            .pushReaction(PushReaction.DESTROY);


    private static final MBlockProps jackOLanternProps = new MBlockProps()
            .mapColor(MapColor.COLOR_ORANGE)
            .strength(1.0F)
            .sound(SoundType.WOOD)
            .lightLevel((blockState) -> 15)
            .isValidSpawn(MBlockProps::always)
            .pushReaction(PushReaction.DESTROY);

    private static final MBlockProps chainProps = new MBlockProps()
            .forceSolidOn()
            .requiresCorrectToolForDrops()
            .strength(5.0F, 6.0F)
            .sound(SoundType.CHAIN)
            .noOcclusion();

    private static final MBlockProps lanternProps = new MBlockProps()
            .mapColor(MapColor.METAL)
            .forceSolidOn()
            .sound(SoundType.LANTERN)
            .lightLevel((blockState) -> 15)
            .noOcclusion()
            .pushReaction(PushReaction.DESTROY);

    private static final MBlockProps barsProps = new MBlockProps()
            .requiresCorrectToolForDrops()
            .sound(SoundType.IRON).noOcclusion();

    private static final MBlockProps meshProps = new MBlockProps()
            .requiresCorrectToolForDrops()
            .strength(5.0F, 6.0F)
            .sound(SoundType.COPPER_GRATE).noOcclusion();

    private static final MBlockProps grateProps = new MBlockProps()
            .sound(SoundType.COPPER_GRATE)
            .noOcclusion().requiresCorrectToolForDrops()
            .isValidSpawn(MBlockProps::never)
            .isRedstoneConductor(MBlockProps::never)
            .isSuffocating(MBlockProps::never)
            .isViewBlocking(MBlockProps::never);

    private static final MBlockProps blockProps = new MBlockProps()
            .sound(SoundType.COPPER)
            .requiresCorrectToolForDrops();

    private static final MBlockProps saltBlockProps = new MBlockProps()
            .sound(SoundType.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .strength(1.5F, 6.0F)
            .mapColor(DyeColor.WHITE)
            .requiresCorrectToolForDrops();

    private static final MBlockProps stairSlabProps = new MBlockProps()
            .sound(SoundType.COPPER)
            .requiresCorrectToolForDrops()
            .isValidSpawn(MBlockProps::never)
            .isSuffocating(MBlockProps::never);

    private static final MBlockProps campfireProps = new MBlockProps()
            .mapColor(MapColor.PODZOL)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F).sound(SoundType.WOOD)
            .lightLevel((blockState) -> blockState.getValue(BlockStateProperties.LIT)? 15 : 0)
            .noOcclusion()
            .ignitedByLava();

    private static final MBlockProps lampProps = new MBlockProps()
            .forceSolidOn()
            .sound(SoundType.GLASS)
            .lightLevel((blockState) -> blockState.getValue(BlockStateProperties.LIT)? 15 : 0)
            .noOcclusion().requiresCorrectToolForDrops();

    private static final MBlockProps doorProps = new MBlockProps()
            .pushReaction(PushReaction.DESTROY)
            .noOcclusion().requiresCorrectToolForDrops()
            .isSuffocating(MBlockProps::never)
            .isViewBlocking(MBlockProps::never)
            .sound(SoundType.COPPER)
            .isValidSpawn(MBlockProps::never);

    private static final MBlockProps trapdoorProps = new MBlockProps()
            .noOcclusion().requiresCorrectToolForDrops()
            .isSuffocating(MBlockProps::never)
            .isViewBlocking(MBlockProps::never)
            .sound(SoundType.COPPER)
            .isValidSpawn(MBlockProps::never);

    private static final MBlockProps ladderProps = new MBlockProps()
            .requiresCorrectToolForDrops()
            .noOcclusion()
            .forceSolidOff()
            .sound(SoundType.COPPER_GRATE)
            .pushReaction(PushReaction.DESTROY);

    private static final MBlockProps buttonProps = new MBlockProps()
            .noCollision()
            .pushReaction(PushReaction.DESTROY)
            .sound(SoundType.METAL);

    private static final MBlockProps glassProps = new MBlockProps()
            .instrument(NoteBlockInstrument.HAT)
            .sound(SoundType.GLASS)
            .noOcclusion()
            .isValidSpawn(MBlockProps::never)
            .isRedstoneConductor(MBlockProps::never)
            .isSuffocating(MBlockProps::never)
            .isViewBlocking(MBlockProps::never)
            .requiresCorrectToolForDrops();

    public static RegistrySupplier<Block> VITRALITE_BLOCK;

    //Soul
    public static RegistrySupplier<Block> SOUL_JACK_O_LANTERN;

    //Copper
    public static RegistrySupplier<MBrushingBlock> BRUSHING_COPPER_BLOCK;
    public static RegistrySupplier<MBrushingSlab> BRUSHING_COPPER_SLAB;

    public static RegistrySupplier<WeatheringCopperFullBlock> BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<WeatheringCopperFullBlock> EXPOSED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<WeatheringCopperFullBlock> WEATHERED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<WeatheringCopperFullBlock> WEATHERED_OXIDIZED_COPPER_BLOCK;
    public static RegistrySupplier<Block> WAXED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<Block> WAXED_EXPOSED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<Block> WAXED_WEATHERED_BRUSHED_COPPER_BLOCK;
    public static RegistrySupplier<Block> WAXED_WEATHERED_OXIDIZED_COPPER_BLOCK;

    public static WeatheringCopperBlocks BRUSHED_COPPER_BLOCKS;

    public static RegistrySupplier<WeatheringCopperSlabBlock> BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<WeatheringCopperSlabBlock> EXPOSED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<WeatheringCopperSlabBlock> WEATHERED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<WeatheringCopperSlabBlock> WEATHERED_OXIDIZED_COPPER_SLAB;
    public static RegistrySupplier<SlabBlock> WAXED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<SlabBlock> WAXED_EXPOSED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<SlabBlock> WAXED_WEATHERED_BRUSHED_COPPER_SLAB;
    public static RegistrySupplier<SlabBlock> WAXED_WEATHERED_OXIDIZED_COPPER_SLAB;

    public static WeatheringCopperBlocks BRUSHED_COPPER_SLABS;

    public static RegistrySupplier<IronBarsBlock> COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> EXPOSED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> WEATHERED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> OXIDIZED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> WAXED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> WAXED_EXPOSED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> WAXED_WEATHERED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> WAXED_OXIDIZED_COPPER_MESH;

    public static WeatheringCopperBlocks COPPER_MESHES;

    public static RegistrySupplier<MWeatheringMeshFenceBlock> COPPER_MESH_FENCE;
    public static RegistrySupplier<MWeatheringMeshFenceBlock> EXPOSED_COPPER_MESH_FENCE;
    public static RegistrySupplier<MWeatheringMeshFenceBlock> WEATHERED_COPPER_MESH_FENCE;
    public static RegistrySupplier<MWeatheringMeshFenceBlock> OXIDIZED_COPPER_MESH_FENCE;
    public static RegistrySupplier<MMeshFenceBlock> WAXED_COPPER_MESH_FENCE;
    public static RegistrySupplier<MMeshFenceBlock> WAXED_EXPOSED_COPPER_MESH_FENCE;
    public static RegistrySupplier<MMeshFenceBlock> WAXED_WEATHERED_COPPER_MESH_FENCE;
    public static RegistrySupplier<MMeshFenceBlock> WAXED_OXIDIZED_COPPER_MESH_FENCE;

    public static WeatheringCopperBlocks COPPER_MESH_FENCES;

    public static RegistrySupplier<MWeatheringMeshGate> COPPER_MESH_GATE;
    public static RegistrySupplier<MWeatheringMeshGate> EXPOSED_COPPER_MESH_GATE;
    public static RegistrySupplier<MWeatheringMeshGate> WEATHERED_COPPER_MESH_GATE;
    public static RegistrySupplier<MWeatheringMeshGate> OXIDIZED_COPPER_MESH_GATE;
    public static RegistrySupplier<MMeshGate> WAXED_COPPER_MESH_GATE;
    public static RegistrySupplier<MMeshGate> WAXED_EXPOSED_COPPER_MESH_GATE;
    public static RegistrySupplier<MMeshGate> WAXED_WEATHERED_COPPER_MESH_GATE;
    public static RegistrySupplier<MMeshGate> WAXED_OXIDIZED_COPPER_MESH_GATE;

    public static WeatheringCopperBlocks COPPER_MESH_GATES;

    public static RegistrySupplier<LadderBlock> COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> EXPOSED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> WEATHERED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> OXIDIZED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> WAXED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> WAXED_EXPOSED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> WAXED_WEATHERED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> WAXED_OXIDIZED_COPPER_LADDER;

    public static WeatheringCopperBlocks COPPER_LADDERS;

    public static RegistrySupplier<WeatheringCopperDoorBlock> COPPER_MESH_DOOR;
    public static RegistrySupplier<WeatheringCopperDoorBlock> EXPOSED_COPPER_MESH_DOOR;
    public static RegistrySupplier<WeatheringCopperDoorBlock> WEATHERED_COPPER_MESH_DOOR;
    public static RegistrySupplier<WeatheringCopperDoorBlock> OXIDIZED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoorBlock> WAXED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoorBlock> WAXED_EXPOSED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoorBlock> WAXED_WEATHERED_COPPER_MESH_DOOR;
    public static RegistrySupplier<DoorBlock> WAXED_OXIDIZED_COPPER_MESH_DOOR;

    public static WeatheringCopperBlocks COPPER_MESH_DOORS;

    public static RegistrySupplier<WeatheringCopperTrapDoorBlock> COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<WeatheringCopperTrapDoorBlock> EXPOSED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<WeatheringCopperTrapDoorBlock> WEATHERED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<WeatheringCopperTrapDoorBlock> OXIDIZED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<TrapDoorBlock> WAXED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<TrapDoorBlock> WAXED_EXPOSED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<TrapDoorBlock> WAXED_WEATHERED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<TrapDoorBlock> WAXED_OXIDIZED_COPPER_MESH_TRAPDOOR;

    public static WeatheringCopperBlocks COPPER_MESH_TRAPDOORS;

    public static RegistrySupplier<WeatheringCopperSlabBlock> COPPER_SLAB;
    public static RegistrySupplier<WeatheringCopperSlabBlock> EXPOSED_COPPER_SLAB;
    public static RegistrySupplier<WeatheringCopperSlabBlock> WEATHERED_COPPER_SLAB;
    public static RegistrySupplier<WeatheringCopperSlabBlock> OXIDIZED_COPPER_SLAB;
    public static RegistrySupplier<SlabBlock> WAXED_COPPER_SLAB;
    public static RegistrySupplier<SlabBlock> WAXED_EXPOSED_COPPER_SLAB;
    public static RegistrySupplier<SlabBlock> WAXED_WEATHERED_COPPER_SLAB;
    public static RegistrySupplier<SlabBlock> WAXED_OXIDIZED_COPPER_SLAB;

    public static WeatheringCopperBlocks COPPER_SLABS;

    public static RegistrySupplier<MCampfireBlock> COPPER_CAMPFIRE;
    public static RegistrySupplier<Block> COPPER_JACK_O_LANTERN;

    public static RegistrySupplier<Block> COPPER_LAMP;
    public static RegistrySupplier<Block> EXPOSED_COPPER_LAMP;
    public static RegistrySupplier<Block> WEATHERED_COPPER_LAMP;
    public static RegistrySupplier<Block> OXIDIZED_COPPER_LAMP;
    public static RegistrySupplier<RedstoneLampBlock> WAXED_COPPER_LAMP;
    public static RegistrySupplier<RedstoneLampBlock> WAXED_EXPOSED_COPPER_LAMP;
    public static RegistrySupplier<RedstoneLampBlock> WAXED_WEATHERED_COPPER_LAMP;
    public static RegistrySupplier<RedstoneLampBlock> WAXED_OXIDIZED_COPPER_LAMP;

    public static WeatheringCopperBlocks COPPER_LAMPS;

    public static RegistrySupplier<MWeatheringButtonBlock> COPPER_BUTTON;
    public static RegistrySupplier<MWeatheringButtonBlock> EXPOSED_COPPER_BUTTON;
    public static RegistrySupplier<MWeatheringButtonBlock> WEATHERED_COPPER_BUTTON;
    public static RegistrySupplier<MWeatheringButtonBlock> OXIDIZED_COPPER_BUTTON;
    public static RegistrySupplier<ButtonBlock> WAXED_COPPER_BUTTON;
    public static RegistrySupplier<ButtonBlock> WAXED_EXPOSED_COPPER_BUTTON;
    public static RegistrySupplier<ButtonBlock> WAXED_WEATHERED_COPPER_BUTTON;
    public static RegistrySupplier<ButtonBlock> WAXED_OXIDIZED_COPPER_BUTTON;

    public static WeatheringCopperBlocks COPPER_BUTTONS;

    public static RegistrySupplier<MWeatheringPressurePlateBlock> COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<MWeatheringPressurePlateBlock> EXPOSED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<MWeatheringPressurePlateBlock>WEATHERED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<MWeatheringPressurePlateBlock> OXIDIZED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<PressurePlateBlock> WAXED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<PressurePlateBlock> WAXED_EXPOSED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<PressurePlateBlock> WAXED_WEATHERED_COPPER_PRESSURE_PLATE;
    public static RegistrySupplier<PressurePlateBlock> WAXED_OXIDIZED_COPPER_PRESSURE_PLATE;

    public static WeatheringCopperBlocks COPPER_PRESSURE_PLATES;

    public static RegistrySupplier<MWeatheringTransparentBlock> COPPER_GLASS;
    public static RegistrySupplier<MWeatheringTransparentBlock>EXPOSED_COPPER_GLASS;
    public static RegistrySupplier<MWeatheringTransparentBlock> WEATHERED_COPPER_GLASS;
    public static RegistrySupplier<MWeatheringTransparentBlock> OXIDIZED_COPPER_GLASS;
    public static RegistrySupplier<TransparentBlock> WAXED_COPPER_GLASS;
    public static RegistrySupplier<TransparentBlock> WAXED_EXPOSED_COPPER_GLASS;
    public static RegistrySupplier<TransparentBlock> WAXED_WEATHERED_COPPER_GLASS;
    public static RegistrySupplier<TransparentBlock> WAXED_OXIDIZED_COPPER_GLASS;

    public static WeatheringCopperBlocks COPPER_GLASS_BLOCKS;

    public static RegistrySupplier<WeatheringCopperBarsBlock> COPPER_GLASS_PANE;
    public static RegistrySupplier<WeatheringCopperBarsBlock> EXPOSED_COPPER_GLASS_PANE;
    public static RegistrySupplier<WeatheringCopperBarsBlock> WEATHERED_COPPER_GLASS_PANE;
    public static RegistrySupplier<WeatheringCopperBarsBlock> OXIDIZED_COPPER_GLASS_PANE;
    public static RegistrySupplier<IronBarsBlock> WAXED_COPPER_GLASS_PANE;
    public static RegistrySupplier<IronBarsBlock> WAXED_EXPOSED_COPPER_GLASS_PANE;
    public static RegistrySupplier<IronBarsBlock> WAXED_WEATHERED_COPPER_GLASS_PANE;
    public static RegistrySupplier<IronBarsBlock> WAXED_OXIDIZED_COPPER_GLASS_PANE;

    public static WeatheringCopperBlocks COPPER_GLASS_PANES;

    public static RegistrySupplier<MWeatheringTintedBlock> COPPER_TINTED_GLASS;
    public static RegistrySupplier<MWeatheringTintedBlock>  EXPOSED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<MWeatheringTintedBlock>  WEATHERED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<MWeatheringTintedBlock> OXIDIZED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<TintedGlassBlock> WAXED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<TintedGlassBlock> WAXED_EXPOSED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<TintedGlassBlock> WAXED_WEATHERED_COPPER_TINTED_GLASS;
    public static RegistrySupplier<TintedGlassBlock> WAXED_OXIDIZED_COPPER_TINTED_GLASS;

    public static WeatheringCopperBlocks COPPER_TINTED_GLASS_BLOCKS;

    //Iron
    public static RegistrySupplier<LadderBlock> IRON_LADDER;
    public static RegistrySupplier<IronBarsBlock> IRON_MESH;
    public static RegistrySupplier<Block> IRON_MESH_FENCE;
    public static RegistrySupplier<MMeshGate> IRON_MESH_GATE;
    public static RegistrySupplier<DoorBlock> IRON_MESH_DOOR;
    public static RegistrySupplier<TrapDoorBlock> IRON_MESH_TRAPDOOR;
    public static RegistrySupplier<Block> IRON_GRATE;
    public static RegistrySupplier<Block> IRON_PLATED_BLOCK;
    public static RegistrySupplier<MBrushingBlock> BRUSHING_IRON_BLOCK;
    public static RegistrySupplier<MBrushingSlab> BRUSHING_IRON_SLAB;
    public static RegistrySupplier<Block> BRUSHED_IRON_BLOCK;
    public static RegistrySupplier<SlabBlock> BRUSHED_IRON_SLAB;
    public static RegistrySupplier<Block> IRON_SLAB;
    public static RegistrySupplier<Block> CUT_IRON_BLOCK;
    public static RegistrySupplier<Block> CUT_IRON_STAIRS;
    public static RegistrySupplier<Block> CUT_IRON_SLAB;
    public static RegistrySupplier<Block> CHISELED_IRON_BLOCK;
    public static RegistrySupplier<Block> IRON_LAMP;
    public static RegistrySupplier<Block> IRON_GLASS;
    public static RegistrySupplier<Block> IRON_GLASS_PANE;
    public static RegistrySupplier<Block> IRON_TINTED_GLASS;

    public static RegistrySupplier<Block> IRON_BUTTON;
    public static RegistrySupplier<Block> IRON_PRESSURE_PLATE;

    public static RegistrySupplier<TorchBlock> FERROUS_TORCH;
    public static RegistrySupplier<WallTorchBlock> FERROUS_WALL_TORCH;
    public static RegistrySupplier<MCampfireBlock> FERROUS_CAMPFIRE;
    public static RegistrySupplier<Block> FERROUS_JACK_O_LANTERN;
    public static RegistrySupplier<Block> FERROUS_LANTERN;

    //Blue Iron
    public static RegistrySupplier<ChainBlock> BLUE_IRON_CHAIN;
    public static RegistrySupplier<LanternBlock> BLUE_IRON_LANTERN;
    public static RegistrySupplier<LanternBlock> BLUE_IRON_SOUL_LANTERN;
    public static RegistrySupplier<IronBarsBlock> BLUE_IRON_BARS;
    public static RegistrySupplier<Block> BLUE_IRON_BLOCK;
    public static RegistrySupplier<DoorBlock> BLUE_IRON_DOOR;
    public static RegistrySupplier<TrapDoorBlock> BLUE_IRON_TRAPDOOR;
    public static RegistrySupplier<IronBarsBlock> BLUE_IRON_MESH;
    public static RegistrySupplier<LadderBlock> BLUE_IRON_LADDER;
    public static RegistrySupplier<Block> BLUE_IRON_MESH_FENCE;
    public static RegistrySupplier<MMeshGate> BLUE_IRON_MESH_GATE;
    public static RegistrySupplier<DoorBlock> BLUE_IRON_MESH_DOOR;
    public static RegistrySupplier<TrapDoorBlock> BLUE_IRON_MESH_TRAPDOOR;
    public static RegistrySupplier<Block> BLUE_IRON_GRATE;
    public static RegistrySupplier<Block> BLUE_IRON_PLATED_BLOCK;
    public static RegistrySupplier<MBrushingBlock> BRUSHING_BLUE_IRON_BLOCK;
    public static RegistrySupplier<MBrushingSlab> BRUSHING_BLUE_IRON_SLAB;
    public static RegistrySupplier<Block> BRUSHED_BLUE_IRON_BLOCK;
    public static RegistrySupplier<SlabBlock> BRUSHED_BLUE_IRON_SLAB;
    public static RegistrySupplier<Block> BLUE_IRON_SLAB;
    public static RegistrySupplier<Block> CUT_BLUE_IRON_BLOCK;
    public static RegistrySupplier<Block> CUT_BLUE_IRON_STAIRS;
    public static RegistrySupplier<Block> CUT_BLUE_IRON_SLAB;
    public static RegistrySupplier<Block> CHISELED_BLUE_IRON_BLOCK;
    public static RegistrySupplier<Block> BLUE_IRON_LAMP;
    public static RegistrySupplier<Block> BLUE_IRON_GLASS;
    public static RegistrySupplier<Block> BLUE_IRON_GLASS_PANE;
    public static RegistrySupplier<Block> BLUE_IRON_TINTED_GLASS;

    public static RegistrySupplier<Block> BLUE_IRON_BUTTON;
    public static RegistrySupplier<Block> BLUE_IRON_PRESSURE_PLATE;

    public static RegistrySupplier<TorchBlock> PALE_TORCH;
    public static RegistrySupplier<WallTorchBlock> PALE_WALL_TORCH;
    public static RegistrySupplier<MCampfireBlock> PALE_CAMPFIRE;
    public static RegistrySupplier<Block> PALE_JACK_O_LANTERN;
    public static RegistrySupplier<Block> PALE_LANTERN;

    //Gold
    public static Supplier<BlockSetType> GOLD_SET;

    public static RegistrySupplier<Block> GOLD_CHAIN;
    public static RegistrySupplier<IronBarsBlock> GOLD_BARS;
    public static RegistrySupplier<DoorBlock> GOLD_DOOR;
    public static RegistrySupplier<TrapDoorBlock> GOLD_TRAPDOOR;
    public static RegistrySupplier<LadderBlock> GOLD_LADDER;
    public static RegistrySupplier<IronBarsBlock> GOLD_MESH;
    public static RegistrySupplier<MMeshFenceBlock> GOLD_MESH_FENCE;
    public static RegistrySupplier<MMeshGate> GOLD_MESH_GATE;
    public static RegistrySupplier<TrapDoorBlock> GOLD_MESH_TRAPDOOR;
    public static RegistrySupplier<DoorBlock> GOLD_MESH_DOOR;
    public static RegistrySupplier<MGrateBlock> GOLD_GRATE;

    public static RegistrySupplier<Block> GOLD_PLATED_BLOCK;
    public static RegistrySupplier<Block> GOLD_SLAB;
    public static RegistrySupplier<MBrushingBlock> BRUSHING_GOLD_BLOCK;
    public static RegistrySupplier<MBrushingSlab> BRUSHING_GOLD_SLAB;
    public static RegistrySupplier<Block> BRUSHED_GOLD_BLOCK;
    public static RegistrySupplier<SlabBlock> BRUSHED_GOLD_SLAB;
    public static RegistrySupplier<Block> CUT_GOLD_BLOCK;
    public static RegistrySupplier<Block> CUT_GOLD_STAIRS;
    public static RegistrySupplier<Block> CUT_GOLD_SLAB;
    public static RegistrySupplier<Block> CHISELED_GOLD_BLOCK;
    public static RegistrySupplier<Block> GOLD_LAMP;
    public static RegistrySupplier<Block> GOLD_GLASS;
    public static RegistrySupplier<Block> GOLD_GLASS_PANE;
    public static RegistrySupplier<Block> GOLD_TINTED_GLASS;
    public static RegistrySupplier<Block> GOLD_BUTTON;
    public static RegistrySupplier<Block> GOLD_PRESSURE_PLATE;

    public static RegistrySupplier<TorchBlock> AZURE_TORCH;
    public static RegistrySupplier<WallTorchBlock> AZURE_WALL_TORCH;
    public static RegistrySupplier<MCampfireBlock> AZURE_CAMPFIRE;
    public static RegistrySupplier<Block> AZURE_JACK_O_LANTERN;
    public static RegistrySupplier<Block> AZURE_LANTERN;

    //Netherite
    public static Supplier<BlockSetType> NETHERITE_SET;

    public static RegistrySupplier<Block> NETHERITE_CHAIN;
    public static RegistrySupplier<Block> INFERNAL_LANTERN;
    public static RegistrySupplier<IronBarsBlock> NETHERITE_BARS;
    public static RegistrySupplier<DoorBlock> NETHERITE_DOOR;
    public static RegistrySupplier<TrapDoorBlock> NETHERITE_TRAPDOOR;
    public static RegistrySupplier<LadderBlock> NETHERITE_LADDER;
    public static RegistrySupplier<IronBarsBlock> NETHERITE_MESH;
    public static RegistrySupplier<MMeshFenceBlock> NETHERITE_MESH_FENCE;
    public static RegistrySupplier<MMeshGate> NETHERITE_MESH_GATE;
    public static RegistrySupplier<TrapDoorBlock> NETHERITE_MESH_TRAPDOOR;
    public static RegistrySupplier<DoorBlock> NETHERITE_MESH_DOOR;
    public static RegistrySupplier<MGrateBlock> NETHERITE_GRATE;
    public static RegistrySupplier<Block> NETHERITE_PLATED_BLOCK;
    public static RegistrySupplier<Block> NETHERITE_SLAB;
    public static RegistrySupplier<MBrushingBlock> BRUSHING_NETHERITE_BLOCK;
    public static RegistrySupplier<MBrushingSlab> BRUSHING_NETHERITE_SLAB;
    public static RegistrySupplier<Block> BRUSHED_NETHERITE_BLOCK;
    public static RegistrySupplier<SlabBlock> BRUSHED_NETHERITE_SLAB;
    public static RegistrySupplier<Block> CUT_NETHERITE_BLOCK;
    public static RegistrySupplier<Block> CUT_NETHERITE_STAIRS;
    public static RegistrySupplier<Block> CUT_NETHERITE_SLAB;
    public static RegistrySupplier<Block> CHISELED_NETHERITE_BLOCK;
    public static RegistrySupplier<Block> NETHERITE_LAMP;
    public static RegistrySupplier<TransparentBlock> NETHERITE_GLASS;
    public static RegistrySupplier<IronBarsBlock> NETHERITE_GLASS_PANE;
    public static RegistrySupplier<TintedGlassBlock> NETHERITE_TINTED_GLASS;

    public static RegistrySupplier<Block> NETHERITE_BUTTON;
    public static RegistrySupplier<Block> NETHERITE_PRESSURE_PLATE;

    public static RegistrySupplier<Block> INFERNAL_TORCH;
    public static RegistrySupplier<WallTorchBlock> INFERNAL_WALL_TORCH;
    public static RegistrySupplier<MCampfireBlock> INFERNAL_CAMPFIRE;
    public static RegistrySupplier<Block> INFERNAL_JACK_O_LANTERN;

    static final StrPair CPR_STR = new StrPair(3.0F, 6.0F);
    static final StrPair IRN_STR = new StrPair(5.0F, 6.0F);
    static final StrPair GLD_STR = new StrPair(3.0F, 6.0F);
    static final StrPair NTR_STR = new StrPair(50.0F, 1200.0F);

    static final StrPair GRT_MULT = StrPair.of(1.0F);
    static final StrPair LNT_MULT = new StrPair(0.7F, 0.58F);
    static final StrPair MSH_MULT = StrPair.of(0.5F);

    static final StrPair CPR_GRT = CPR_STR.multi(GRT_MULT);
    static final StrPair IRN_GRT = IRN_STR.multi(GRT_MULT);
    static final StrPair GLD_GRT = GLD_STR.multi(GRT_MULT);
    static final StrPair NTR_GRT = NTR_STR.multi(GRT_MULT);
    
    static final StrPair CPR_LNT = CPR_STR.multi(LNT_MULT);
    static final StrPair IRN_LNT = IRN_STR.multi(LNT_MULT);
    static final StrPair GLD_LNT = GLD_STR.multi(LNT_MULT);
    static final StrPair NTR_LNT = NTR_STR.multi(LNT_MULT);

    static final StrPair CPR_MSH = CPR_STR.multi(MSH_MULT);
    static final StrPair IRN_MSH = IRN_STR.multi(MSH_MULT);
    static final StrPair GLD_MSH = GLD_STR.multi(MSH_MULT);
    static final StrPair NTR_MSH = NTR_STR.multi(MSH_MULT);

    //Model types
    public static final String MDL_STAIRS =                     "stairs";
    public static final String MDL_SLAB =                       "slab";
    public static final String MDL_LADDER =                     "ladder";
    public static final String MDL_TRAPDOOR =                   "trapdoor";
    public static final String MDL_DOOR =                       "door";
    public static final String MDL_BUTTON =                     "button";
    public static final String MDL_CAMPFIRE =                   "campfire";
    public static final String MDL_BARS =                       "bars";
    public static final String MDL_VANILLA_CHAIN =              "vanilla_chain";
    public static final String MDL_THICK_CHAIN =                "thick_chain";
    public static final String MDL_PANE =                       "pane";
    public static final String MDL_MESH =                       "mesh";
    public static final String MDL_TORCH =                      "torch";
    public static final String MDL_WALL_TORCH =                 "wall_torch";
    public static final String MDL_PRESSURE_PLATE =             "pressure_plate";
    public static final String MDL_CUBE =                       "cube";
    public static final String MDL_LAMP =                       "lamp";
    public static final String MDL_MESH_GATE =                  "mesh_gate";
    public static final String MDL_MESH_FENCE =                 "mesh_fence";
    public static final String MDL_JACK_O_LANTERN =             "jack_o_lantern";
    public static final String MDL_ALT_LANTERN =                "alt_lantern";
    public static final String MDL_THICK_LANTERN =              "thick_lantern";
    public static final String MDL_VANILLA_LANTERN =            "vanilla_lantern";


    public static void InitSetTypes() {
        //Gold
        GOLD_SET = () -> new BlockSetType(
                        "gold",
                        true,
                        true,
                        false,
                        BlockSetType.PressurePlateSensitivity.MOBS,
                        SoundType.COPPER,
                        SoundEvents.COPPER_DOOR_CLOSE,
                        SoundEvents.COPPER_DOOR_OPEN,
                        SoundEvents.COPPER_TRAPDOOR_CLOSE,
                        SoundEvents.COPPER_TRAPDOOR_OPEN,
                        SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF,
                        SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
                        SoundEvents.STONE_BUTTON_CLICK_OFF,
                        SoundEvents.STONE_BUTTON_CLICK_ON);

        //Netherite
        NETHERITE_SET = () -> new BlockSetType(
                        "netherite",
                        false,
                        false,
                        false,
                        BlockSetType.PressurePlateSensitivity.MOBS,
                        SoundType.IRON,
                        SoundEvents.IRON_DOOR_CLOSE,
                        SoundEvents.IRON_DOOR_OPEN,
                        SoundEvents.IRON_TRAPDOOR_CLOSE,
                        SoundEvents.IRON_TRAPDOOR_OPEN,
                        SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF,
                        SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
                        SoundEvents.STONE_BUTTON_CLICK_OFF,
                        SoundEvents.STONE_BUTTON_CLICK_ON);
    }

    //Tag groups
        //Common
    static final String[] jackOLanternTags =          new String[]{ "metallics:jack_o_lanterns"};
    static final String[] campfireTags =              new String[]{"minecraft:campfires"};
        //Copper
    static final String[] basicCopperTags =           new String[]{"metallics:copper_blocks"};
    static final String[] copperLadderTags =          new String[]{"metallics:copper_blocks", "minecraft:climbable"};
    static final String[] copperWallTags =            new String[]{"metallics:copper_blocks", "minecraft:walls"};
        //Iron
    static final String[] basicIronTags =             new String[]{"metallics:iron_blocks"};
    static final String[] ironLadderTags =            new String[]{"metallics:iron_blocks", "minecraft:climbable"};
    static final String[] ironWallTags =              new String[]{"metallics:iron_blocks", "minecraft:walls"};
    static final String[] ironLanternTags =           new String[]{"metallics:iron_blocks", "minecraft:lanterns"};
    static final String[] ironSoulLanternTags =       new String[]{"metallics:iron_blocks", "minecraft:lanterns", "minecraft:piglin_repellents"};
    static final String[] ironChainTags =             new String[]{"metallics:iron_blocks", "minecraft:chains", "c:chains"};
    static final String[] ironBarsTags =              new String[]{"metallics:iron_blocks", "minecraft:bars"};
        //Gold
    static final String[] basicGoldTags =             new String[]{"metallics:gold_blocks"};
    static final String[] goldLadderTags =            new String[]{"metallics:gold_blocks", "minecraft:climbable"};
    static final String[] goldWallTags =              new String[]{"metallics:gold_blocks", "minecraft:walls"};
    static final String[] goldLanternTags =           new String[]{"metallics:gold_blocks", "minecraft:lanterns"};
    static final String[] goldSoulLanternTags =       new String[]{"metallics:gold_blocks", "minecraft:lanterns", "minecraft:piglin_repellents"};
    static final String[] goldChainTags =             new String[]{"metallics:gold_blocks", "minecraft:chains", "c:chains"};
    static final String[] goldBarsTags =              new String[]{"metallics:gold_blocks", "minecraft:bars"};
        //Netherite
    static final String[] basicNetheriteTags =             new String[]{"metallics:netherite_blocks"};
    static final String[] netheriteLadderTags =            new String[]{"metallics:netherite_blocks", "minecraft:climbable"};
    static final String[] netheriteWallTags =              new String[]{"metallics:netherite_blocks", "minecraft:walls"};
    static final String[] netheriteLanternTags =           new String[]{"metallics:netherite_blocks", "minecraft:lanterns"};
    static final String[] netheriteSoulLanternTags =       new String[]{"metallics:netherite_blocks", "minecraft:lanterns", "minecraft:piglin_repellents"};
    static final String[] netheriteChainTags =             new String[]{"metallics:netherite_blocks", "minecraft:chains", "c:chains"};
    static final String[] netheriteBarsTags =              new String[]{"metallics:netherite_blocks", "minecraft:bars"};

    //Variants
    public static final String[] COPPER_STAINED_GLASS_LIST = new String[] {
            "yellow_copper_stained_glass",
            "white_copper_stained_glass",
            "red_copper_stained_glass",
            "purple_copper_stained_glass",
            "pink_copper_stained_glass",
            "orange_copper_stained_glass",
            "magenta_copper_stained_glass",
            "lime_copper_stained_glass",
            "light_gray_copper_stained_glass",
            "light_blue_copper_stained_glass",
            "green_copper_stained_glass",
            "gray_copper_stained_glass",
            "cyan_copper_stained_glass",
            "brown_copper_stained_glass",
            "blue_copper_stained_glass",
            "black_copper_stained_glass",
            "yellow_exposed_copper_stained_glass",
            "white_exposed_copper_stained_glass",
            "red_exposed_copper_stained_glass",
            "purple_exposed_copper_stained_glass",
            "pink_exposed_copper_stained_glass",
            "orange_exposed_copper_stained_glass",
            "magenta_exposed_copper_stained_glass",
            "lime_exposed_copper_stained_glass",
            "light_gray_exposed_copper_stained_glass",
            "light_blue_exposed_copper_stained_glass",
            "green_exposed_copper_stained_glass",
            "gray_exposed_copper_stained_glass",
            "cyan_exposed_copper_stained_glass",
            "brown_exposed_copper_stained_glass",
            "blue_exposed_copper_stained_glass",
            "black_exposed_copper_stained_glass",
            "yellow_weathered_copper_stained_glass",
            "white_weathered_copper_stained_glass",
            "red_weathered_copper_stained_glass",
            "purple_weathered_copper_stained_glass",
            "pink_weathered_copper_stained_glass",
            "orange_weathered_copper_stained_glass",
            "magenta_weathered_copper_stained_glass",
            "lime_weathered_copper_stained_glass",
            "light_gray_weathered_copper_stained_glass",
            "light_blue_weathered_copper_stained_glass",
            "green_weathered_copper_stained_glass",
            "gray_weathered_copper_stained_glass",
            "cyan_weathered_copper_stained_glass",
            "brown_weathered_copper_stained_glass",
            "blue_weathered_copper_stained_glass",
            "black_weathered_copper_stained_glass",
            "yellow_oxidized_copper_stained_glass",
            "white_oxidized_copper_stained_glass",
            "red_oxidized_copper_stained_glass",
            "purple_oxidized_copper_stained_glass",
            "pink_oxidized_copper_stained_glass",
            "orange_oxidized_copper_stained_glass",
            "magenta_oxidized_copper_stained_glass",
            "lime_oxidized_copper_stained_glass",
            "light_gray_oxidized_copper_stained_glass",
            "light_blue_oxidized_copper_stained_glass",
            "green_oxidized_copper_stained_glass",
            "gray_oxidized_copper_stained_glass",
            "cyan_oxidized_copper_stained_glass",
            "brown_oxidized_copper_stained_glass",
            "blue_oxidized_copper_stained_glass",
            "black_oxidized_copper_stained_glass"
    };
    public static HashMap<String, RegistrySupplier<MWeatheringStainedGlassBlock>> COPPER_STAINED_GLASS_BLOCK_VARIANTS = new HashMap<>();

    public static final String[] WAXED_COPPER_STAINED_GLASS_LIST = new String[] {
            "yellow_waxed_copper_stained_glass",
            "white_waxed_copper_stained_glass",
            "red_waxed_copper_stained_glass",
            "purple_waxed_copper_stained_glass",
            "pink_waxed_copper_stained_glass",
            "orange_waxed_copper_stained_glass",
            "magenta_waxed_copper_stained_glass",
            "lime_waxed_copper_stained_glass",
            "light_gray_waxed_copper_stained_glass",
            "light_blue_waxed_copper_stained_glass",
            "green_waxed_copper_stained_glass",
            "gray_waxed_copper_stained_glass",
            "cyan_waxed_copper_stained_glass",
            "brown_waxed_copper_stained_glass",
            "blue_waxed_copper_stained_glass",
            "black_waxed_copper_stained_glass",
            "yellow_waxed_exposed_copper_stained_glass",
            "white_waxed_exposed_copper_stained_glass",
            "red_waxed_exposed_copper_stained_glass",
            "purple_waxed_exposed_copper_stained_glass",
            "pink_waxed_exposed_copper_stained_glass",
            "orange_waxed_exposed_copper_stained_glass",
            "magenta_waxed_exposed_copper_stained_glass",
            "lime_waxed_exposed_copper_stained_glass",
            "light_gray_waxed_exposed_copper_stained_glass",
            "light_blue_waxed_exposed_copper_stained_glass",
            "green_waxed_exposed_copper_stained_glass",
            "gray_waxed_exposed_copper_stained_glass",
            "cyan_waxed_exposed_copper_stained_glass",
            "brown_waxed_exposed_copper_stained_glass",
            "blue_waxed_exposed_copper_stained_glass",
            "black_waxed_exposed_copper_stained_glass",
            "yellow_waxed_weathered_copper_stained_glass",
            "white_waxed_weathered_copper_stained_glass",
            "red_waxed_weathered_copper_stained_glass",
            "purple_waxed_weathered_copper_stained_glass",
            "pink_waxed_weathered_copper_stained_glass",
            "orange_waxed_weathered_copper_stained_glass",
            "magenta_waxed_weathered_copper_stained_glass",
            "lime_waxed_weathered_copper_stained_glass",
            "light_gray_waxed_weathered_copper_stained_glass",
            "light_blue_waxed_weathered_copper_stained_glass",
            "green_waxed_weathered_copper_stained_glass",
            "gray_waxed_weathered_copper_stained_glass",
            "cyan_waxed_weathered_copper_stained_glass",
            "brown_waxed_weathered_copper_stained_glass",
            "blue_waxed_weathered_copper_stained_glass",
            "black_waxed_weathered_copper_stained_glass",
            "yellow_waxed_oxidized_copper_stained_glass",
            "white_waxed_oxidized_copper_stained_glass",
            "red_waxed_oxidized_copper_stained_glass",
            "purple_waxed_oxidized_copper_stained_glass",
            "pink_waxed_oxidized_copper_stained_glass",
            "orange_waxed_oxidized_copper_stained_glass",
            "magenta_waxed_oxidized_copper_stained_glass",
            "lime_waxed_oxidized_copper_stained_glass",
            "light_gray_waxed_oxidized_copper_stained_glass",
            "light_blue_waxed_oxidized_copper_stained_glass",
            "green_waxed_oxidized_copper_stained_glass",
            "gray_waxed_oxidized_copper_stained_glass",
            "cyan_waxed_oxidized_copper_stained_glass",
            "brown_waxed_oxidized_copper_stained_glass",
            "blue_waxed_oxidized_copper_stained_glass",
            "black_waxed_oxidized_copper_stained_glass"
    };
    public static HashMap<String, RegistrySupplier<StainedGlassBlock>> WAXED_COPPER_STAINED_GLASS_BLOCK_VARIANTS = new HashMap<>();

    public static final String[] COPPER_STAINED_GLASS_PANE_LIST = new String[] {
            "yellow_copper_stained_glass_pane",
            "white_copper_stained_glass_pane",
            "red_copper_stained_glass_pane",
            "purple_copper_stained_glass_pane",
            "pink_copper_stained_glass_pane",
            "orange_copper_stained_glass_pane",
            "magenta_copper_stained_glass_pane",
            "lime_copper_stained_glass_pane",
            "light_gray_copper_stained_glass_pane",
            "light_blue_copper_stained_glass_pane",
            "green_copper_stained_glass_pane",
            "gray_copper_stained_glass_pane",
            "cyan_copper_stained_glass_pane",
            "brown_copper_stained_glass_pane",
            "blue_copper_stained_glass_pane",
            "black_copper_stained_glass_pane",
            "yellow_exposed_copper_stained_glass_pane",
            "white_exposed_copper_stained_glass_pane",
            "red_exposed_copper_stained_glass_pane",
            "purple_exposed_copper_stained_glass_pane",
            "pink_exposed_copper_stained_glass_pane",
            "orange_exposed_copper_stained_glass_pane",
            "magenta_exposed_copper_stained_glass_pane",
            "lime_exposed_copper_stained_glass_pane",
            "light_gray_exposed_copper_stained_glass_pane",
            "light_blue_exposed_copper_stained_glass_pane",
            "green_exposed_copper_stained_glass_pane",
            "gray_exposed_copper_stained_glass_pane",
            "cyan_exposed_copper_stained_glass_pane",
            "brown_exposed_copper_stained_glass_pane",
            "blue_exposed_copper_stained_glass_pane",
            "black_exposed_copper_stained_glass_pane",
            "yellow_weathered_copper_stained_glass_pane",
            "white_weathered_copper_stained_glass_pane",
            "red_weathered_copper_stained_glass_pane",
            "purple_weathered_copper_stained_glass_pane",
            "pink_weathered_copper_stained_glass_pane",
            "orange_weathered_copper_stained_glass_pane",
            "magenta_weathered_copper_stained_glass_pane",
            "lime_weathered_copper_stained_glass_pane",
            "light_gray_weathered_copper_stained_glass_pane",
            "light_blue_weathered_copper_stained_glass_pane",
            "green_weathered_copper_stained_glass_pane",
            "gray_weathered_copper_stained_glass_pane",
            "cyan_weathered_copper_stained_glass_pane",
            "brown_weathered_copper_stained_glass_pane",
            "blue_weathered_copper_stained_glass_pane",
            "black_weathered_copper_stained_glass_pane",
            "yellow_oxidized_copper_stained_glass_pane",
            "white_oxidized_copper_stained_glass_pane",
            "red_oxidized_copper_stained_glass_pane",
            "purple_oxidized_copper_stained_glass_pane",
            "pink_oxidized_copper_stained_glass_pane",
            "orange_oxidized_copper_stained_glass_pane",
            "magenta_oxidized_copper_stained_glass_pane",
            "lime_oxidized_copper_stained_glass_pane",
            "light_gray_oxidized_copper_stained_glass_pane",
            "light_blue_oxidized_copper_stained_glass_pane",
            "green_oxidized_copper_stained_glass_pane",
            "gray_oxidized_copper_stained_glass_pane",
            "cyan_oxidized_copper_stained_glass_pane",
            "brown_oxidized_copper_stained_glass_pane",
            "blue_oxidized_copper_stained_glass_pane",
            "black_oxidized_copper_stained_glass_pane"
    };
    public static HashMap<String, RegistrySupplier<MWeatheringStainedGlassPane>> COPPER_STAINED_GLASS_PANE_VARIANTS = new HashMap<>();

    public static final String[] WAXED_COPPER_STAINED_GLASS_PANE_LIST = new String[] {
            "yellow_waxed_copper_stained_glass_pane",
            "white_waxed_copper_stained_glass_pane",
            "red_waxed_copper_stained_glass_pane",
            "purple_waxed_copper_stained_glass_pane",
            "pink_waxed_copper_stained_glass_pane",
            "orange_waxed_copper_stained_glass_pane",
            "magenta_waxed_copper_stained_glass_pane",
            "lime_waxed_copper_stained_glass_pane",
            "light_gray_waxed_copper_stained_glass_pane",
            "light_blue_waxed_copper_stained_glass_pane",
            "green_waxed_copper_stained_glass_pane",
            "gray_waxed_copper_stained_glass_pane",
            "cyan_waxed_copper_stained_glass_pane",
            "brown_waxed_copper_stained_glass_pane",
            "blue_waxed_copper_stained_glass_pane",
            "black_waxed_copper_stained_glass_pane",
            "yellow_waxed_exposed_copper_stained_glass_pane",
            "white_waxed_exposed_copper_stained_glass_pane",
            "red_waxed_exposed_copper_stained_glass_pane",
            "purple_waxed_exposed_copper_stained_glass_pane",
            "pink_waxed_exposed_copper_stained_glass_pane",
            "orange_waxed_exposed_copper_stained_glass_pane",
            "magenta_waxed_exposed_copper_stained_glass_pane",
            "lime_waxed_exposed_copper_stained_glass_pane",
            "light_gray_waxed_exposed_copper_stained_glass_pane",
            "light_blue_waxed_exposed_copper_stained_glass_pane",
            "green_waxed_exposed_copper_stained_glass_pane",
            "gray_waxed_exposed_copper_stained_glass_pane",
            "cyan_waxed_exposed_copper_stained_glass_pane",
            "brown_waxed_exposed_copper_stained_glass_pane",
            "blue_waxed_exposed_copper_stained_glass_pane",
            "black_waxed_exposed_copper_stained_glass_pane",
            "yellow_waxed_weathered_copper_stained_glass_pane",
            "white_waxed_weathered_copper_stained_glass_pane",
            "red_waxed_weathered_copper_stained_glass_pane",
            "purple_waxed_weathered_copper_stained_glass_pane",
            "pink_waxed_weathered_copper_stained_glass_pane",
            "orange_waxed_weathered_copper_stained_glass_pane",
            "magenta_waxed_weathered_copper_stained_glass_pane",
            "lime_waxed_weathered_copper_stained_glass_pane",
            "light_gray_waxed_weathered_copper_stained_glass_pane",
            "light_blue_waxed_weathered_copper_stained_glass_pane",
            "green_waxed_weathered_copper_stained_glass_pane",
            "gray_waxed_weathered_copper_stained_glass_pane",
            "cyan_waxed_weathered_copper_stained_glass_pane",
            "brown_waxed_weathered_copper_stained_glass_pane",
            "blue_waxed_weathered_copper_stained_glass_pane",
            "black_waxed_weathered_copper_stained_glass_pane",
            "yellow_waxed_oxidized_copper_stained_glass_pane",
            "white_waxed_oxidized_copper_stained_glass_pane",
            "red_waxed_oxidized_copper_stained_glass_pane",
            "purple_waxed_oxidized_copper_stained_glass_pane",
            "pink_waxed_oxidized_copper_stained_glass_pane",
            "orange_waxed_oxidized_copper_stained_glass_pane",
            "magenta_waxed_oxidized_copper_stained_glass_pane",
            "lime_waxed_oxidized_copper_stained_glass_pane",
            "light_gray_waxed_oxidized_copper_stained_glass_pane",
            "light_blue_waxed_oxidized_copper_stained_glass_pane",
            "green_waxed_oxidized_copper_stained_glass_pane",
            "gray_waxed_oxidized_copper_stained_glass_pane",
            "cyan_waxed_oxidized_copper_stained_glass_pane",
            "brown_waxed_oxidized_copper_stained_glass_pane",
            "blue_waxed_oxidized_copper_stained_glass_pane",
            "black_waxed_oxidized_copper_stained_glass_pane"
    };
    public static HashMap<String, RegistrySupplier<StainedGlassPaneBlock>> WAXED_COPPER_STAINED_GLASS_PANE_VARIANTS = new HashMap<>();

    public static final String[] STAINED_IRON_GLASS_LIST = {
            "yellow_stained_iron_glass",
            "white_stained_iron_glass",
            "red_stained_iron_glass",
            "purple_stained_iron_glass",
            "pink_stained_iron_glass",
            "orange_stained_iron_glass",
            "magenta_stained_iron_glass",
            "lime_stained_iron_glass",
            "light_gray_stained_iron_glass",
            "light_blue_stained_iron_glass",
            "green_stained_iron_glass",
            "gray_stained_iron_glass",
            "cyan_stained_iron_glass",
            "brown_stained_iron_glass",
            "blue_stained_iron_glass",
            "black_stained_iron_glass",
    };

    public static final String[] STAINED_BLUE_IRON_GLASS_LIST = {
            "yellow_stained_blue_iron_glass",
            "white_stained_blue_iron_glass",
            "red_stained_blue_iron_glass",
            "purple_stained_blue_iron_glass",
            "pink_stained_blue_iron_glass",
            "orange_stained_blue_iron_glass",
            "magenta_stained_blue_iron_glass",
            "lime_stained_blue_iron_glass",
            "light_gray_stained_blue_iron_glass",
            "light_blue_stained_blue_iron_glass",
            "green_stained_blue_iron_glass",
            "gray_stained_blue_iron_glass",
            "cyan_stained_blue_iron_glass",
            "brown_stained_blue_iron_glass",
            "blue_stained_blue_iron_glass",
            "black_stained_blue_iron_glass",
    };

    public static final String[] STAINED_GOLD_GLASS_LIST = {
            "yellow_stained_gold_glass",
            "white_stained_gold_glass",
            "red_stained_gold_glass",
            "purple_stained_gold_glass",
            "pink_stained_gold_glass",
            "orange_stained_gold_glass",
            "magenta_stained_gold_glass",
            "lime_stained_gold_glass",
            "light_gray_stained_gold_glass",
            "light_blue_stained_gold_glass",
            "green_stained_gold_glass",
            "gray_stained_gold_glass",
            "cyan_stained_gold_glass",
            "brown_stained_gold_glass",
            "blue_stained_gold_glass",
            "black_stained_gold_glass",
    };

    public static final String[] STAINED_NETHERITE_GLASS_LIST = {
            "yellow_stained_netherite_glass",
            "white_stained_netherite_glass",
            "red_stained_netherite_glass",
            "purple_stained_netherite_glass",
            "pink_stained_netherite_glass",
            "orange_stained_netherite_glass",
            "magenta_stained_netherite_glass",
            "lime_stained_netherite_glass",
            "light_gray_stained_netherite_glass",
            "light_blue_stained_netherite_glass",
            "green_stained_netherite_glass",
            "gray_stained_netherite_glass",
            "cyan_stained_netherite_glass",
            "brown_stained_netherite_glass",
            "blue_stained_netherite_glass",
            "black_stained_netherite_glass",
    };


    public static void init() {
        BLOCKS = DeferredRegister.create(Metallics.MOD_ID, Registries.BLOCK);

        //Register stuff here ▼▼▼
        VITRALITE_BLOCK = registerBlock("vitralite_block", MBlock.normal(MDL_CUBE, new String[0], Block::new, saltBlockProps.getCopy()));

        //Soul
        SOUL_JACK_O_LANTERN = registerBlock("soul_jack_o_lantern", MBlock.normal(
                MDL_JACK_O_LANTERN,
                new String[]{ "metallics:jack_o_lanterns", "minecraft:piglin_repellents"},
                props -> new CarvedPumpkinBlock(props.lightLevel((state) -> 10)),
                jackOLanternProps.getCopy()
        ));

        //Copper
        BRUSHING_COPPER_BLOCK = registerBlock("brushing_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MBrushingBlock(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_copper_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(CPR_GRT).getCopy()).texture(vanLoc("copper_block")));
        BRUSHING_COPPER_SLAB = registerBlock("brushing_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, props -> new MBrushingSlab(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_copper_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        
        COPPER_LADDER = registerBlock("copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, props -> new MWeatheringLadderBlock(props, WeatheringCopper.WeatherState.UNAFFECTED), ladderProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_LADDER = registerBlock("exposed_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, props -> new MWeatheringLadderBlock(props, WeatheringCopper.WeatherState.EXPOSED), ladderProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_LADDER = registerBlock("weathered_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, props -> new MWeatheringLadderBlock(props, WeatheringCopper.WeatherState.WEATHERED), ladderProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_LADDER = registerBlock("oxidized_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, props -> new MWeatheringLadderBlock(props, WeatheringCopper.WeatherState.OXIDIZED), ladderProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_LADDER = registerBlock("waxed_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, LadderBlock::new, ladderProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_ladder")));
        WAXED_EXPOSED_COPPER_LADDER = registerBlock("waxed_exposed_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, LadderBlock::new, ladderProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_ladder")));
        WAXED_WEATHERED_COPPER_LADDER = registerBlock("waxed_weathered_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, LadderBlock::new, ladderProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_ladder")));
        WAXED_OXIDIZED_COPPER_LADDER = registerBlock("waxed_oxidized_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, LadderBlock::new, ladderProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_ladder")));

        BRUSHED_COPPER_BLOCK = registerBlock("brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.UNAFFECTED, props), blockProps.strength(CPR_GRT).getCopy()));
        EXPOSED_BRUSHED_COPPER_BLOCK = registerBlock("exposed_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.EXPOSED, props), blockProps.strength(CPR_GRT).getCopy()));
        WEATHERED_BRUSHED_COPPER_BLOCK = registerBlock("weathered_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, props), blockProps.strength(CPR_GRT).getCopy()));
        WEATHERED_OXIDIZED_COPPER_BLOCK = registerBlock("oxidized_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.OXIDIZED, props), blockProps.strength(CPR_GRT).getCopy()));
        WAXED_BRUSHED_COPPER_BLOCK = registerBlock("waxed_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, Block::new, blockProps.strength(CPR_GRT).getCopy()).reusing(modLoc("brushed_copper_block")));
        WAXED_EXPOSED_BRUSHED_COPPER_BLOCK = registerBlock("waxed_exposed_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, Block::new, blockProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_brushed_copper_block")));
        WAXED_WEATHERED_BRUSHED_COPPER_BLOCK = registerBlock("waxed_weathered_brushed_copper_block", MBlock.normal( MDL_CUBE, basicCopperTags, Block::new, blockProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_brushed_copper_block")));
        WAXED_WEATHERED_OXIDIZED_COPPER_BLOCK = registerBlock("waxed_oxidized_brushed_copper_block", MBlock.normal( MDL_CUBE, basicCopperTags, Block::new, blockProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_brushed_copper_block")));

        BRUSHED_COPPER_SLAB = registerBlock("brushed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.UNAFFECTED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        EXPOSED_BRUSHED_COPPER_SLAB = registerBlock("exposed_brushed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.EXPOSED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        WEATHERED_BRUSHED_COPPER_SLAB = registerBlock("weathered_brushed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.WEATHERED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        WEATHERED_OXIDIZED_COPPER_SLAB = registerBlock("oxidized_brushed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.OXIDIZED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        WAXED_BRUSHED_COPPER_SLAB = registerBlock("waxed_brushed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("brushed_copper_slab")));
        WAXED_EXPOSED_BRUSHED_COPPER_SLAB = registerBlock("waxed_exposed_brushed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_brushed_copper_slab")));
        WAXED_WEATHERED_BRUSHED_COPPER_SLAB = registerBlock("waxed_weathered_brushed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_brushed_copper_slab")));
        WAXED_WEATHERED_OXIDIZED_COPPER_SLAB = registerBlock("waxed_oxidized_brushed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_brushed_copper_slab")));

        COPPER_MESH = registerBlock("copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, props -> new WeatheringCopperBarsBlock(WeatheringCopper.WeatherState.UNAFFECTED, props), meshProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_MESH = registerBlock("exposed_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, props -> new WeatheringCopperBarsBlock(WeatheringCopper.WeatherState.EXPOSED, props), meshProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_MESH = registerBlock("weathered_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, props -> new WeatheringCopperBarsBlock(WeatheringCopper.WeatherState.WEATHERED, props), meshProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_MESH = registerBlock("oxidized_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, props -> new WeatheringCopperBarsBlock(WeatheringCopper.WeatherState.OXIDIZED, props), meshProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_MESH = registerBlock("waxed_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, IronBarsBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_mesh")));
        WAXED_EXPOSED_COPPER_MESH = registerBlock("waxed_exposed_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, IronBarsBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_mesh")));
        WAXED_WEATHERED_COPPER_MESH = registerBlock("waxed_weathered_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, IronBarsBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_mesh")));
        WAXED_OXIDIZED_COPPER_MESH = registerBlock("waxed_oxidized_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, IronBarsBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_mesh")));
        
        COPPER_MESH_FENCE = registerBlock("copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, props -> new MWeatheringMeshFenceBlock(props, WeatheringCopper.WeatherState.UNAFFECTED), meshProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_MESH_FENCE = registerBlock("exposed_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, props -> new MWeatheringMeshFenceBlock(props, WeatheringCopper.WeatherState.EXPOSED), meshProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_MESH_FENCE = registerBlock("weathered_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, props -> new MWeatheringMeshFenceBlock(props, WeatheringCopper.WeatherState.WEATHERED), meshProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_MESH_FENCE = registerBlock("oxidized_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, props -> new MWeatheringMeshFenceBlock(props, WeatheringCopper.WeatherState.OXIDIZED), meshProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_MESH_FENCE = registerBlock("waxed_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, MMeshFenceBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_mesh_fence")));
        WAXED_EXPOSED_COPPER_MESH_FENCE = registerBlock("waxed_exposed_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, MMeshFenceBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_mesh_fence")));
        WAXED_WEATHERED_COPPER_MESH_FENCE = registerBlock("waxed_weathered_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, MMeshFenceBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_mesh_fence")));
        WAXED_OXIDIZED_COPPER_MESH_FENCE = registerBlock("waxed_oxidized_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, MMeshFenceBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_mesh_fence")));

        COPPER_MESH_GATE = registerBlock("copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MWeatheringMeshGate(WeatheringCopper.WeatherState.UNAFFECTED, BlockSetType.COPPER, props), meshProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_MESH_GATE = registerBlock("exposed_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MWeatheringMeshGate(WeatheringCopper.WeatherState.EXPOSED, BlockSetType.COPPER, props), meshProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_MESH_GATE = registerBlock("weathered_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MWeatheringMeshGate(WeatheringCopper.WeatherState.WEATHERED, BlockSetType.COPPER, props), meshProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_MESH_GATE = registerBlock("oxidized_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MWeatheringMeshGate(WeatheringCopper.WeatherState.OXIDIZED, BlockSetType.COPPER, props), meshProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_MESH_GATE = registerBlock("waxed_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MMeshGate(BlockSetType.COPPER, props), meshProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_mesh_gate")));
        WAXED_EXPOSED_COPPER_MESH_GATE = registerBlock("waxed_exposed_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MMeshGate(BlockSetType.COPPER, props), meshProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_mesh_gate")));
        WAXED_WEATHERED_COPPER_MESH_GATE = registerBlock("waxed_weathered_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MMeshGate(BlockSetType.COPPER, props), meshProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_mesh_gate")));
        WAXED_OXIDIZED_COPPER_MESH_GATE = registerBlock("waxed_oxidized_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MMeshGate(BlockSetType.COPPER, props), meshProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_mesh_gate")));

        COPPER_MESH_TRAPDOOR = registerBlock("copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.UNAFFECTED, props), meshProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_MESH_TRAPDOOR = registerBlock("exposed_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.EXPOSED, props), trapdoorProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_MESH_TRAPDOOR = registerBlock("weathered_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.WEATHERED, props), trapdoorProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_MESH_TRAPDOOR = registerBlock("oxidized_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.OXIDIZED, props), trapdoorProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_MESH_TRAPDOOR = registerBlock("waxed_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new TrapDoorBlock(BlockSetType.COPPER, props), trapdoorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_mesh_trapdoor")));
        WAXED_EXPOSED_COPPER_MESH_TRAPDOOR = registerBlock("waxed_exposed_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new TrapDoorBlock(BlockSetType.COPPER, props), trapdoorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_mesh_trapdoor")));
        WAXED_WEATHERED_COPPER_MESH_TRAPDOOR = registerBlock("waxed_weathered_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new TrapDoorBlock(BlockSetType.COPPER, props), trapdoorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_mesh_trapdoor")));
        WAXED_OXIDIZED_COPPER_MESH_TRAPDOOR = registerBlock("waxed_oxidized_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new TrapDoorBlock(BlockSetType.COPPER, props), trapdoorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_mesh_trapdoor")));

        COPPER_MESH_DOOR = registerBlock("copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.UNAFFECTED, props), doorProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_MESH_DOOR = registerBlock("exposed_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.EXPOSED, props), doorProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_MESH_DOOR = registerBlock("weathered_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.WEATHERED, props), doorProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_MESH_DOOR = registerBlock("oxidized_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.OXIDIZED, props), doorProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_MESH_DOOR = registerBlock("waxed_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new DoorBlock(BlockSetType.COPPER, props), doorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_mesh_door")));
        WAXED_EXPOSED_COPPER_MESH_DOOR = registerBlock("waxed_exposed_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new DoorBlock(BlockSetType.COPPER, props), doorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_mesh_door")));
        WAXED_WEATHERED_COPPER_MESH_DOOR = registerBlock("waxed_weathered_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new DoorBlock(BlockSetType.COPPER, props), doorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_mesh_door")));
        WAXED_OXIDIZED_COPPER_MESH_DOOR = registerBlock("waxed_oxidized_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new DoorBlock(BlockSetType.COPPER, props), doorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_mesh_door")));

        COPPER_SLAB = registerBlock("copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.UNAFFECTED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_SLAB = registerBlock("exposed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.EXPOSED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_SLAB = registerBlock("weathered_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.WEATHERED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_SLAB = registerBlock("oxidized_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.OXIDIZED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_SLAB = registerBlock("waxed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_slab")));
        WAXED_EXPOSED_COPPER_SLAB = registerBlock("waxed_exposed_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_slab")));
        WAXED_WEATHERED_COPPER_SLAB = registerBlock("waxed_weathered_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_slab")));
        WAXED_OXIDIZED_COPPER_SLAB = registerBlock("waxed_oxidized_copper_slab", MBlock.normal(MDL_SLAB, basicCopperTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_slab")));

        COPPER_CAMPFIRE = registerBlock("copper_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, MetallicsParticleTypes.COPPER_EMBER.get(), props), campfireProps.getCopy()));
        COPPER_JACK_O_LANTERN = registerBlock("copper_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));

        COPPER_LAMP = registerBlock("copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, props -> new MWeatheringLampBlock(props, WeatheringCopper.WeatherState.UNAFFECTED), lampProps.strength(CPR_LNT).getCopy()));
        EXPOSED_COPPER_LAMP = registerBlock("exposed_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, props -> new MWeatheringLampBlock(props, WeatheringCopper.WeatherState.EXPOSED), lampProps.strength(CPR_LNT).getCopy()));
        WEATHERED_COPPER_LAMP = registerBlock("weathered_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, props -> new MWeatheringLampBlock(props, WeatheringCopper.WeatherState.WEATHERED), lampProps.strength(CPR_LNT).getCopy()));
        OXIDIZED_COPPER_LAMP = registerBlock("oxidized_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, props -> new MWeatheringLampBlock(props, WeatheringCopper.WeatherState.OXIDIZED), lampProps.strength(CPR_LNT).getCopy()));
        WAXED_COPPER_LAMP = registerBlock("waxed_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, RedstoneLampBlock::new, lampProps.strength(CPR_LNT).getCopy()).reusing(modLoc("copper_lamp")));
        WAXED_EXPOSED_COPPER_LAMP = registerBlock("waxed_exposed_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, RedstoneLampBlock::new, lampProps.strength(CPR_LNT).getCopy()).reusing(modLoc("exposed_copper_lamp")));
        WAXED_WEATHERED_COPPER_LAMP = registerBlock("waxed_weathered_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, RedstoneLampBlock::new, lampProps.strength(CPR_LNT).getCopy()).reusing(modLoc("weathered_copper_lamp")));
        WAXED_OXIDIZED_COPPER_LAMP = registerBlock("waxed_oxidized_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, RedstoneLampBlock::new, lampProps.strength(CPR_LNT).getCopy()).reusing(modLoc("oxidized_copper_lamp")));

        COPPER_BUTTON = registerBlock("copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new MWeatheringButtonBlock(BlockSetType.COPPER, 20, props, WeatheringCopper.WeatherState.UNAFFECTED), buttonProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_BUTTON = registerBlock("exposed_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new MWeatheringButtonBlock(BlockSetType.COPPER, 20, props, WeatheringCopper.WeatherState.EXPOSED), buttonProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_BUTTON = registerBlock("weathered_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new MWeatheringButtonBlock(BlockSetType.COPPER, 20, props, WeatheringCopper.WeatherState.WEATHERED), buttonProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_BUTTON = registerBlock("oxidized_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new MWeatheringButtonBlock(BlockSetType.COPPER, 20, props, WeatheringCopper.WeatherState.OXIDIZED), buttonProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_BUTTON = registerBlock("waxed_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new ButtonBlock(BlockSetType.COPPER, 20, props), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_button")));
        WAXED_EXPOSED_COPPER_BUTTON = registerBlock("waxed_exposed_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new ButtonBlock(BlockSetType.COPPER, 20, props), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_button")));
        WAXED_WEATHERED_COPPER_BUTTON = registerBlock("waxed_weathered_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new ButtonBlock(BlockSetType.COPPER, 20, props), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_button")));
        WAXED_OXIDIZED_COPPER_BUTTON = registerBlock("waxed_oxidized_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new ButtonBlock(BlockSetType.COPPER, 20, props), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_button")));

        COPPER_PRESSURE_PLATE = registerBlock("copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new MWeatheringPressurePlateBlock(BlockSetType.COPPER, props, WeatheringCopper.WeatherState.UNAFFECTED), buttonProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_PRESSURE_PLATE = registerBlock("exposed_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new MWeatheringPressurePlateBlock(BlockSetType.COPPER, props, WeatheringCopper.WeatherState.EXPOSED), buttonProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_PRESSURE_PLATE = registerBlock("weathered_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new MWeatheringPressurePlateBlock(BlockSetType.COPPER, props, WeatheringCopper.WeatherState.WEATHERED), buttonProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_PRESSURE_PLATE = registerBlock("oxidized_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new MWeatheringPressurePlateBlock(BlockSetType.COPPER, props, WeatheringCopper.WeatherState.OXIDIZED), buttonProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_PRESSURE_PLATE = registerBlock("waxed_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new PressurePlateBlock(BlockSetType.COPPER,  props), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_pressure_plate")));
        WAXED_EXPOSED_COPPER_PRESSURE_PLATE = registerBlock("waxed_exposed_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new PressurePlateBlock(BlockSetType.COPPER, props), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_pressure_plate")));
        WAXED_WEATHERED_COPPER_PRESSURE_PLATE = registerBlock("waxed_weathered_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new PressurePlateBlock(BlockSetType.COPPER, props), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_pressure_plate")));
        WAXED_OXIDIZED_COPPER_PRESSURE_PLATE = registerBlock("waxed_oxidized_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new PressurePlateBlock(BlockSetType.COPPER, props), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_pressure_plate")));

        COPPER_GLASS = registerBlock("copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringTransparentBlock(props, WeatheringCopper.WeatherState.UNAFFECTED), glassProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_GLASS = registerBlock("exposed_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringTransparentBlock(props, WeatheringCopper.WeatherState.EXPOSED), glassProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_GLASS = registerBlock("weathered_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringTransparentBlock(props, WeatheringCopper.WeatherState.WEATHERED), glassProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_GLASS = registerBlock("oxidized_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringTransparentBlock(props, WeatheringCopper.WeatherState.OXIDIZED), glassProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_GLASS = registerBlock("waxed_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, TransparentBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_glass")));
        WAXED_EXPOSED_COPPER_GLASS = registerBlock("waxed_exposed_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, TransparentBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_glass")));
        WAXED_WEATHERED_COPPER_GLASS = registerBlock("waxed_weathered_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, TransparentBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_glass")));
        WAXED_OXIDIZED_COPPER_GLASS = registerBlock("waxed_oxidized_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, TransparentBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_glass")));

        COPPER_GLASS_PANE = registerBlock("copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, props -> new WeatheringCopperBarsBlock(WeatheringCopper.WeatherState.UNAFFECTED, props), glassProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_GLASS_PANE = registerBlock("exposed_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, props -> new WeatheringCopperBarsBlock(WeatheringCopper.WeatherState.EXPOSED, props), glassProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_GLASS_PANE = registerBlock("weathered_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, props -> new WeatheringCopperBarsBlock(WeatheringCopper.WeatherState.WEATHERED, props), glassProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_GLASS_PANE = registerBlock("oxidized_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, props -> new WeatheringCopperBarsBlock(WeatheringCopper.WeatherState.OXIDIZED, props), glassProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_GLASS_PANE = registerBlock("waxed_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, IronBarsBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_glass_pane")));
        WAXED_EXPOSED_COPPER_GLASS_PANE = registerBlock("waxed_exposed_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, IronBarsBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_glass_pane")));
        WAXED_WEATHERED_COPPER_GLASS_PANE = registerBlock("waxed_weathered_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, IronBarsBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_glass_pane")));
        WAXED_OXIDIZED_COPPER_GLASS_PANE = registerBlock("waxed_oxidized_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, IronBarsBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_glass_pane")));

        COPPER_TINTED_GLASS = registerBlock("copper_tinted_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringTintedBlock(props, WeatheringCopper.WeatherState.UNAFFECTED), glassProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_TINTED_GLASS = registerBlock("exposed_copper_tinted_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringTintedBlock(props, WeatheringCopper.WeatherState.EXPOSED), glassProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_TINTED_GLASS = registerBlock("weathered_copper_tinted_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringTintedBlock(props, WeatheringCopper.WeatherState.WEATHERED), glassProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_TINTED_GLASS = registerBlock("oxidized_copper_tinted_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringTintedBlock(props, WeatheringCopper.WeatherState.OXIDIZED), glassProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_TINTED_GLASS = registerBlock("waxed_copper_tinted_glass", MBlock.normal(MDL_CUBE, basicCopperTags, TintedGlassBlock::new, glassProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_tinted_glass")));
        WAXED_EXPOSED_COPPER_TINTED_GLASS = registerBlock("waxed_exposed_copper_tinted_glass", MBlock.normal(MDL_CUBE, basicCopperTags, TintedGlassBlock::new, glassProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_tinted_glass")));
        WAXED_WEATHERED_COPPER_TINTED_GLASS = registerBlock("waxed_weathered_copper_tinted_glass", MBlock.normal(MDL_CUBE, basicCopperTags, TintedGlassBlock::new, glassProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_tinted_glass")));
        WAXED_OXIDIZED_COPPER_TINTED_GLASS = registerBlock("waxed_oxidized_copper_tinted_glass", MBlock.normal(MDL_CUBE, basicCopperTags, TintedGlassBlock::new, glassProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_tinted_glass")));

        //Iron
        IRON_PLATED_BLOCK = registerBlock("iron_plated_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        IRON_SLAB = registerBlock("iron_slab", MBlock.normal(MDL_SLAB, basicIronTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        BRUSHING_IRON_BLOCK = registerBlock("brushing_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, props -> new MBrushingBlock(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_iron_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(IRN_GRT).getCopy()).texture(modLoc("iron_plated_block")));
        BRUSHING_IRON_SLAB = registerBlock("brushing_iron_slab", MBlock.normal(MDL_SLAB, basicIronTags, props -> new MBrushingSlab(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_iron_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(IRN_GRT).getCopy()));

        BRUSHED_IRON_BLOCK = registerBlock("brushed_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        BRUSHED_IRON_SLAB = registerBlock("brushed_iron_slab", MBlock.normal(MDL_SLAB, basicIronTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        CUT_IRON_BLOCK = registerBlock("cut_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        CUT_IRON_STAIRS = registerBlock("cut_iron_stairs", MBlock.normal(MDL_STAIRS, basicIronTags, props -> new StairBlock(Blocks.IRON_BLOCK.defaultBlockState(), props), stairSlabProps.strength(IRN_GRT).getCopy()));
        CUT_IRON_SLAB = registerBlock("cut_iron_slab", MBlock.normal(MDL_SLAB, basicIronTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        CHISELED_IRON_BLOCK = registerBlock("chiseled_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        IRON_LADDER = registerBlock("iron_ladder", MBlock.normal(MDL_LADDER, ironLadderTags, LadderBlock::new, ladderProps.strength(IRN_MSH).getCopy()));
        IRON_MESH = registerBlock("iron_mesh", MBlock.normal(MDL_MESH, basicIronTags, IronBarsBlock::new, meshProps.strength(IRN_MSH).getCopy()));
        IRON_MESH_FENCE = registerBlock("iron_mesh_fence", MBlock.normal(MDL_MESH_FENCE, ironWallTags, MMeshFenceBlock::new, meshProps.strength(IRN_MSH).getCopy()));
        IRON_MESH_GATE = registerBlock("iron_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicIronTags, props -> new MMeshGate(BlockSetType.IRON, props), meshProps.strength(CPR_GRT).getCopy()));
        IRON_MESH_DOOR = registerBlock("iron_mesh_door", MBlock.normal(MDL_DOOR, basicIronTags, props -> new DoorBlock(BlockSetType.IRON, props), meshProps.strength(IRN_GRT).getCopy()));
        IRON_MESH_TRAPDOOR = registerBlock("iron_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicIronTags, props -> new TrapDoorBlock(BlockSetType.IRON, props), trapdoorProps.strength(IRN_GRT).getCopy()));
        IRON_GRATE = registerBlock("iron_grate", MBlock.normal(MDL_CUBE, basicIronTags, MGrateBlock::new, grateProps.strength(IRN_GRT).getCopy()));
        IRON_LAMP = registerBlock("iron_lamp", MBlock.normal(MDL_LAMP, basicIronTags, RedstoneLampBlock::new, lampProps.strength(IRN_LNT).getCopy()));
        IRON_GLASS = registerBlock("iron_glass", MBlock.normal(MDL_CUBE, basicIronTags, TransparentBlock::new, glassProps.strength(IRN_MSH).getCopy()));
        IRON_GLASS_PANE = registerBlock("iron_glass_pane", MBlock.normal(MDL_PANE, basicIronTags, IronBarsBlock::new, glassProps.strength(IRN_MSH).getCopy()));
        IRON_TINTED_GLASS = registerBlock("iron_tinted_glass", MBlock.normal(MDL_CUBE, basicIronTags, TintedGlassBlock::new, glassProps.strength(IRN_GRT).getCopy()));

        IRON_BUTTON = registerBlock("iron_button", MBlock.normal(MDL_BUTTON, basicIronTags, props -> new ButtonBlock(BlockSetType.IRON, 20, props), buttonProps.strength(IRN_GRT).getCopy()));
        IRON_PRESSURE_PLATE = registerBlock("iron_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicIronTags, props -> new PressurePlateBlock(BlockSetType.IRON, props), buttonProps.strength(IRN_GRT).getCopy()));

        FERROUS_TORCH = registerBlock("ferrous_torch", MBlock.normalNoTags(MDL_TORCH, props -> new TorchBlock(MetallicsParticleTypes.FERROUS_FLAME.get(), props), torchProps.getCopy()));
        FERROUS_WALL_TORCH = registerBlock("ferrous_wall_torch", MBlock.normalNoTags(MDL_WALL_TORCH, props -> new WallTorchBlock(MetallicsParticleTypes.FERROUS_FLAME.get(), props), torchProps.getCopy()).texture(modLoc("ferrous_torch")));
        FERROUS_CAMPFIRE = registerBlock("ferrous_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, MetallicsParticleTypes.FERROUS_EMBER.get(), props), campfireProps.getCopy()));
        FERROUS_JACK_O_LANTERN = registerBlock("ferrous_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));
        FERROUS_LANTERN = registerBlock("ferrous_lantern", MBlock.normal(MDL_VANILLA_LANTERN, ironLanternTags, LanternBlock::new, lanternProps.strength(IRN_LNT).getCopy()));

        //Blue Iron
        BLUE_IRON_CHAIN = registerBlock("blue_iron_chain", MBlock.normal(MDL_VANILLA_CHAIN, ironChainTags, ChainBlock::new, chainProps.strength(IRN_MSH).getCopy()).texture(vanLoc("iron_chain")));
        BLUE_IRON_LANTERN = registerBlock("blue_iron_lantern", MBlock.normal(MDL_VANILLA_LANTERN, ironLanternTags, LanternBlock::new, lanternProps.strength(IRN_LNT).getCopy()).texture(vanLoc("lantern")));
        BLUE_IRON_SOUL_LANTERN = registerBlock("blue_iron_soul_lantern", MBlock.normal(MDL_VANILLA_LANTERN, ironSoulLanternTags, LanternBlock::new, lanternProps.strength(IRN_LNT).getCopy()).texture(vanLoc("soul_lantern")));
        BLUE_IRON_BARS = registerBlock("blue_iron_bars", MBlock.normal(MDL_BARS, ironBarsTags, IronBarsBlock::new, barsProps.strength(GLD_STR).getCopy()));
        BLUE_IRON_BLOCK = registerBlock("blue_iron_block",  MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_PLATED_BLOCK = registerBlock("blue_iron_plated_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_SLAB = registerBlock("blue_iron_slab", MBlock.normal(MDL_SLAB, basicIronTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        BRUSHING_BLUE_IRON_BLOCK = registerBlock("brushing_blue_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, props -> new MBrushingBlock(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_blue_iron_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(IRN_GRT).getCopy()).texture(modLoc("blue_iron_plated_block")));
        BRUSHING_BLUE_IRON_SLAB = registerBlock("brushing_blue_iron_slab", MBlock.normal(MDL_SLAB, basicIronTags, props -> new MBrushingSlab(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_blue_iron_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(IRN_GRT).getCopy()));
        BRUSHED_BLUE_IRON_BLOCK = registerBlock("brushed_blue_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        BRUSHED_BLUE_IRON_SLAB = registerBlock("brushed_blue_iron_slab", MBlock.normal(MDL_SLAB, basicIronTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        CUT_BLUE_IRON_BLOCK = registerBlock("cut_blue_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        CUT_BLUE_IRON_STAIRS = registerBlock("cut_blue_iron_stairs", MBlock.normal(MDL_STAIRS, basicIronTags, props -> new StairBlock(Blocks.IRON_BLOCK.defaultBlockState(), props), stairSlabProps.strength(IRN_GRT).getCopy()));
        CUT_BLUE_IRON_SLAB = registerBlock("cut_blue_iron_slab", MBlock.normal(MDL_SLAB, basicIronTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        CHISELED_BLUE_IRON_BLOCK = registerBlock("chiseled_blue_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_DOOR = registerBlock("blue_iron_door", MBlock.normal(MDL_DOOR, basicIronTags, props -> new DoorBlock(BlockSetType.IRON, props), doorProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_TRAPDOOR = registerBlock("blue_iron_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicIronTags, props -> new TrapDoorBlock(BlockSetType.IRON, props), trapdoorProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_LADDER = registerBlock("blue_iron_ladder", MBlock.normal(MDL_LADDER, ironLadderTags, LadderBlock::new, ladderProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_MESH = registerBlock("blue_iron_mesh", MBlock.normal(MDL_MESH, basicIronTags, IronBarsBlock::new, meshProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_MESH_FENCE = registerBlock("blue_iron_mesh_fence", MBlock.normal(MDL_MESH_FENCE, ironWallTags, MMeshFenceBlock::new, meshProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_MESH_GATE = registerBlock("blue_iron_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicIronTags, props -> new MMeshGate(BlockSetType.IRON, props), meshProps.strength(CPR_GRT).getCopy()));
        BLUE_IRON_MESH_DOOR = registerBlock("blue_iron_mesh_door", MBlock.normal(MDL_DOOR, basicIronTags, props -> new DoorBlock(BlockSetType.IRON, props), doorProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_MESH_TRAPDOOR = registerBlock("blue_iron_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicIronTags, props -> new TrapDoorBlock(BlockSetType.IRON, props), trapdoorProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_GRATE = registerBlock("blue_iron_grate", MBlock.normal(MDL_CUBE, basicIronTags, MGrateBlock::new, grateProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_LAMP = registerBlock("blue_iron_lamp", MBlock.normal(MDL_LAMP, basicIronTags, RedstoneLampBlock::new, lampProps.strength(IRN_LNT).getCopy()));
        BLUE_IRON_GLASS = registerBlock("blue_iron_glass", MBlock.normal(MDL_CUBE, basicIronTags, TransparentBlock::new, glassProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_GLASS_PANE = registerBlock("blue_iron_glass_pane", MBlock.normal(MDL_PANE, basicIronTags, IronBarsBlock::new, glassProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_TINTED_GLASS = registerBlock("blue_iron_tinted_glass", MBlock.normal(MDL_CUBE, basicIronTags, TintedGlassBlock::new, glassProps.strength(IRN_GRT).getCopy()));

        BLUE_IRON_BUTTON = registerBlock("blue_iron_button", MBlock.normal(MDL_BUTTON, basicIronTags, props -> new ButtonBlock(BlockSetType.IRON, 20, props), buttonProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_PRESSURE_PLATE = registerBlock("blue_iron_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicIronTags, props -> new PressurePlateBlock(BlockSetType.IRON, props), buttonProps.strength(IRN_GRT).getCopy()));

        PALE_TORCH = registerBlock("pale_torch", MBlock.normalNoTags(MDL_TORCH, props -> new TorchBlock(MetallicsParticleTypes.PALE_FLAME.get(), props), torchProps.getCopy()));
        PALE_WALL_TORCH = registerBlock("pale_wall_torch", MBlock.normalNoTags(MDL_WALL_TORCH, props -> new WallTorchBlock(MetallicsParticleTypes.PALE_FLAME.get(), props), torchProps.getCopy()).texture(modLoc("pale_torch")));
        PALE_CAMPFIRE = registerBlock("pale_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, MetallicsParticleTypes.PALE_EMBER.get(), props), campfireProps.getCopy()));
        PALE_JACK_O_LANTERN = registerBlock("pale_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));
        PALE_LANTERN = registerBlock("pale_lantern", MBlock.normal(MDL_VANILLA_LANTERN, ironLanternTags, LanternBlock::new, lanternProps.strength(IRN_LNT).getCopy()));

        //Gold
        GOLD_CHAIN = registerBlock("gold_chain", MBlock.normal(MDL_VANILLA_CHAIN, goldChainTags,  ChainBlock::new, chainProps.strength(GLD_MSH).getCopy()));
        GOLD_BARS = registerBlock("gold_bars", MBlock.normal(MDL_BARS, goldBarsTags, IronBarsBlock::new, barsProps.strength(GLD_STR).getCopy()));
        GOLD_PLATED_BLOCK = registerBlock("gold_plated_block", MBlock.normal(MDL_CUBE, basicGoldTags, Block::new, blockProps.strength(GLD_GRT).getCopy()));
        GOLD_SLAB = registerBlock("gold_slab", MBlock.normal(MDL_SLAB, basicGoldTags, SlabBlock::new, stairSlabProps.strength(GLD_GRT).getCopy()));
        BRUSHING_GOLD_BLOCK = registerBlock("brushing_gold_block", MBlock.normal(MDL_CUBE, basicGoldTags, props -> new MBrushingBlock(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_gold_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(GLD_GRT).getCopy()).texture(modLoc("gold_plated_block")));
        BRUSHING_GOLD_SLAB = registerBlock("brushing_gold_slab", MBlock.normal(MDL_SLAB, basicGoldTags, props -> new MBrushingSlab(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_gold_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(GLD_GRT).getCopy()));
        BRUSHED_GOLD_BLOCK = registerBlock("brushed_gold_block", MBlock.normal(MDL_CUBE, basicGoldTags, Block::new, blockProps.strength(GLD_GRT).getCopy()));
        BRUSHED_GOLD_SLAB = registerBlock("brushed_gold_slab", MBlock.normal(MDL_SLAB, basicGoldTags, SlabBlock::new, stairSlabProps.strength(GLD_GRT).getCopy()));
        CUT_GOLD_BLOCK = registerBlock("cut_gold_block", MBlock.normal(MDL_CUBE, basicGoldTags, Block::new, blockProps.strength(GLD_GRT).getCopy()));
        CUT_GOLD_STAIRS = registerBlock("cut_gold_stairs", MBlock.normal(MDL_STAIRS, basicGoldTags, props -> new StairBlock(Blocks.GOLD_BLOCK.defaultBlockState(), props), stairSlabProps.strength(GLD_GRT).getCopy()));
        CUT_GOLD_SLAB = registerBlock("cut_gold_slab", MBlock.normal(MDL_SLAB, basicGoldTags, SlabBlock::new, stairSlabProps.strength(GLD_GRT).getCopy()));
        CHISELED_GOLD_BLOCK = registerBlock("chiseled_gold_block", MBlock.normal(MDL_CUBE, basicGoldTags, Block::new, blockProps.strength(GLD_GRT).getCopy()));
        GOLD_DOOR = registerBlock("gold_door", MBlock.normal(MDL_DOOR, basicGoldTags, props -> new DoorBlock(GOLD_SET.get(), props), doorProps.strength(GLD_GRT).pushReaction(PushReaction.BLOCK).getCopy()));
        GOLD_TRAPDOOR = registerBlock("gold_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicGoldTags, props -> new TrapDoorBlock(GOLD_SET.get(), props), trapdoorProps.strength(GLD_GRT).getCopy()));
        GOLD_LADDER = registerBlock("gold_ladder", MBlock.normal(MDL_LADDER, goldLadderTags, LadderBlock::new, ladderProps.strength(GLD_MSH).getCopy()));
        GOLD_MESH = registerBlock("gold_mesh", MBlock.normal(MDL_MESH, basicGoldTags, IronBarsBlock::new, meshProps.strength(GLD_MSH).getCopy()));
        GOLD_MESH_FENCE = registerBlock("gold_mesh_fence", MBlock.normal(MDL_MESH_FENCE, goldWallTags, MMeshFenceBlock::new, meshProps.strength(GLD_MSH).getCopy()));
        GOLD_MESH_GATE = registerBlock("gold_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicGoldTags, props -> new MMeshGate(GOLD_SET.get(), props), trapdoorProps.strength(CPR_GRT).getCopy()));
        GOLD_MESH_TRAPDOOR = registerBlock("gold_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicGoldTags, props -> new TrapDoorBlock(GOLD_SET.get(), props), trapdoorProps.strength(GLD_GRT).getCopy()));
        GOLD_MESH_DOOR = registerBlock("gold_mesh_door", MBlock.normal(MDL_DOOR, basicGoldTags, props -> new DoorBlock(GOLD_SET.get(), props), doorProps.strength(GLD_GRT).getCopy()));
        GOLD_GRATE = registerBlock("gold_grate", MBlock.normal(MDL_CUBE, basicGoldTags, MGrateBlock::new, grateProps.strength(GLD_GRT).getCopy()));
        GOLD_LAMP = registerBlock("gold_lamp", MBlock.normal(MDL_LAMP, basicGoldTags, RedstoneLampBlock::new, lampProps.strength(GLD_LNT).getCopy()));
        GOLD_BUTTON = registerBlock("gold_button", MBlock.normal(MDL_BUTTON, basicGoldTags, props -> new ButtonBlock(GOLD_SET.get(), 20, props), buttonProps.strength(GLD_GRT).getCopy()));
        GOLD_PRESSURE_PLATE = registerBlock("gold_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicGoldTags, props -> new PressurePlateBlock(GOLD_SET.get(), props), buttonProps.strength(GLD_GRT).getCopy()));

        GOLD_GLASS = registerBlock("gold_glass", MBlock.normal(MDL_CUBE, basicGoldTags, TransparentBlock::new, glassProps.strength(GLD_MSH).getCopy()));
        GOLD_GLASS_PANE = registerBlock("gold_glass_pane", MBlock.normal(MDL_PANE, basicGoldTags, IronBarsBlock::new, glassProps.strength(GLD_MSH).getCopy()));
        GOLD_TINTED_GLASS = registerBlock("gold_tinted_glass", MBlock.normal(MDL_CUBE, basicGoldTags, TintedGlassBlock::new, glassProps.strength(GLD_GRT).getCopy()));

        AZURE_TORCH = registerBlock("azure_torch", MBlock.normalNoTags(MDL_TORCH, props -> new TorchBlock(MetallicsParticleTypes.AZURE_FLAME.get(), props), torchProps.getCopy()));
        AZURE_WALL_TORCH = registerBlock("azure_wall_torch", MBlock.normalNoTags(MDL_WALL_TORCH, props -> new WallTorchBlock(MetallicsParticleTypes.AZURE_FLAME.get(), props), torchProps.getCopy()).texture(modLoc("azure_torch")));
        AZURE_CAMPFIRE = registerBlock("azure_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, MetallicsParticleTypes.AZURE_EMBER.get(), props), campfireProps.getCopy()));
        AZURE_JACK_O_LANTERN = registerBlock("azure_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));
        AZURE_LANTERN = registerBlock("azure_lantern", MBlock.normal(MDL_ALT_LANTERN, goldLanternTags, LanternBlock::new, lanternProps.strength(GLD_LNT).getCopy()));

        //Netherite
        NETHERITE_CHAIN = registerBlock("netherite_chain", MBlock.normal(MDL_VANILLA_CHAIN, netheriteChainTags, ChainBlock::new, chainProps.strength(NTR_MSH).getCopy()));
        INFERNAL_LANTERN = registerBlock("infernal_lantern", MBlock.normal(MDL_ALT_LANTERN, netheriteLanternTags, LanternBlock::new, lanternProps.strength(NTR_LNT).getCopy()));
        NETHERITE_BARS = registerBlock("netherite_bars", MBlock.normal(MDL_BARS, netheriteBarsTags, IronBarsBlock::new, barsProps.strength(NTR_STR).getCopy()));
        NETHERITE_PLATED_BLOCK = registerBlock("netherite_plated_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, Block::new, blockProps.strength(NTR_GRT).getCopy()));
        NETHERITE_SLAB = registerBlock("netherite_slab", MBlock.normal(MDL_SLAB, basicNetheriteTags, SlabBlock::new, stairSlabProps.strength(NTR_GRT).getCopy()));
        BRUSHING_NETHERITE_BLOCK = registerBlock("brushing_netherite_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, props -> new MBrushingBlock(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_netherite_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(NTR_GRT).getCopy()).texture(modLoc("netherite_plated_block")));
        BRUSHING_NETHERITE_SLAB = registerBlock("brushing_netherite_slab", MBlock.normal(MDL_SLAB, basicNetheriteTags, props -> new MBrushingSlab(4, 3, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "brushed_netherite_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(NTR_GRT).getCopy()));
        BRUSHED_NETHERITE_BLOCK = registerBlock("brushed_netherite_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, Block::new, blockProps.strength(NTR_GRT).getCopy()));
        BRUSHED_NETHERITE_SLAB = registerBlock("brushed_netherite_slab", MBlock.normal(MDL_SLAB, basicNetheriteTags, SlabBlock::new, stairSlabProps.strength(NTR_GRT).getCopy()));
        CUT_NETHERITE_BLOCK = registerBlock("cut_netherite_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, Block::new, blockProps.strength(NTR_GRT).getCopy()));
        CUT_NETHERITE_STAIRS = registerBlock("cut_netherite_stairs", MBlock.normal(MDL_STAIRS, basicNetheriteTags, props -> new StairBlock(Blocks.NETHERITE_BLOCK.defaultBlockState(), props), stairSlabProps.strength(NTR_GRT).getCopy()));
        CUT_NETHERITE_SLAB = registerBlock("cut_netherite_slab", MBlock.normal(MDL_SLAB, basicNetheriteTags, SlabBlock::new, stairSlabProps.strength(NTR_GRT).getCopy()));
        CHISELED_NETHERITE_BLOCK = registerBlock("chiseled_netherite_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, Block::new, blockProps.strength(NTR_GRT).getCopy()));
        NETHERITE_DOOR = registerBlock("netherite_door", MBlock.normal(MDL_DOOR, basicNetheriteTags, props -> new DoorBlock(NETHERITE_SET.get(), props), doorProps.strength(NTR_GRT).pushReaction(PushReaction.BLOCK).getCopy()));
        NETHERITE_TRAPDOOR = registerBlock("netherite_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicNetheriteTags, props -> new TrapDoorBlock(NETHERITE_SET.get(), props), trapdoorProps.strength(NTR_GRT).getCopy()));
        NETHERITE_LADDER = registerBlock("netherite_ladder", MBlock.normal(MDL_LADDER, netheriteLadderTags, LadderBlock::new, ladderProps.strength(NTR_MSH).getCopy()));
        NETHERITE_MESH = registerBlock("netherite_mesh", MBlock.normal(MDL_MESH, basicNetheriteTags, IronBarsBlock::new, meshProps.strength(NTR_MSH).getCopy()));
        NETHERITE_MESH_FENCE = registerBlock("netherite_mesh_fence", MBlock.normal(MDL_MESH_FENCE, netheriteWallTags, MMeshFenceBlock::new, meshProps.strength(NTR_MSH).getCopy()));
        NETHERITE_MESH_GATE = registerBlock("netherite_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicNetheriteTags, props -> new MMeshGate(NETHERITE_SET.get(), props), trapdoorProps.strength(NTR_GRT).getCopy()));
        NETHERITE_MESH_TRAPDOOR = registerBlock("netherite_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicNetheriteTags, props -> new TrapDoorBlock(NETHERITE_SET.get(), props), trapdoorProps.strength(NTR_GRT).getCopy()));
        NETHERITE_MESH_DOOR = registerBlock("netherite_mesh_door", MBlock.normal(MDL_DOOR, basicNetheriteTags, props -> new DoorBlock(NETHERITE_SET.get(), props), doorProps.strength(NTR_GRT).getCopy()));
        NETHERITE_GRATE = registerBlock("netherite_grate", MBlock.normal(MDL_CUBE, basicNetheriteTags, MGrateBlock::new, grateProps.strength(NTR_GRT).getCopy()));
        NETHERITE_LAMP = registerBlock("netherite_lamp", MBlock.normal(MDL_LAMP, basicNetheriteTags, RedstoneLampBlock::new, lampProps.strength(NTR_LNT).getCopy()));
        NETHERITE_BUTTON = registerBlock("netherite_button", MBlock.normal(MDL_BUTTON, basicNetheriteTags, props -> new ButtonBlock(NETHERITE_SET.get(), 20, props), buttonProps.strength(NTR_GRT).getCopy()));
        NETHERITE_PRESSURE_PLATE = registerBlock("netherite_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicNetheriteTags, props -> new PressurePlateBlock(NETHERITE_SET.get(), props), buttonProps.strength(NTR_GRT).getCopy()));

        NETHERITE_GLASS = registerBlock("netherite_glass", MBlock.normal(MDL_CUBE, basicNetheriteTags, TransparentBlock::new, glassProps.strength(NTR_MSH).getCopy()));
        NETHERITE_GLASS_PANE = registerBlock("netherite_glass_pane", MBlock.normal(MDL_PANE, basicNetheriteTags, IronBarsBlock::new, glassProps.strength(NTR_MSH).getCopy()));
        NETHERITE_TINTED_GLASS = registerBlock("netherite_tinted_glass", MBlock.normal(MDL_CUBE, basicNetheriteTags, TintedGlassBlock::new, glassProps.strength(NTR_GRT).getCopy()));

        INFERNAL_TORCH = registerBlock("infernal_torch", MBlock.normalNoTags(MDL_TORCH, props -> new TorchBlock(MetallicsParticleTypes.INFERNAL_FLAME.get(), props), torchProps.getCopy()));
        INFERNAL_WALL_TORCH = registerBlock("infernal_wall_torch", MBlock.normalNoTags(MDL_WALL_TORCH, props -> new WallTorchBlock(MetallicsParticleTypes.INFERNAL_FLAME.get(), props), torchProps.getCopy()).texture(modLoc("infernal_torch")));
        INFERNAL_CAMPFIRE = registerBlock("infernal_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, MetallicsParticleTypes.INFERNAL_EMBER.get(), props), campfireProps.getCopy()));
        INFERNAL_JACK_O_LANTERN = registerBlock("infernal_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));

        //Register variants
        variantsInit();

        //Register stuff here ▲▲▲

        BLOCKS.register();

        // Vanilla blocks this mod re-textures. The texture id is a plain id (metallics:iron_lantern -> metallics:block/iron_lantern),
        // models are written to the metallics namespace, the blockstate & item definition to minecraft.
        overrideBlock("iron_block",     MBlock.vanillaOverride(MDL_CUBE,            Blocks.IRON_BLOCK).texture(modLoc("iron_block")));
        overrideBlock("iron_door",      MBlock.vanillaOverride(MDL_DOOR,            Blocks.IRON_DOOR).texture(modLoc("iron_door")));
        overrideBlock("iron_trapdoor",  MBlock.vanillaOverride(MDL_TRAPDOOR,        Blocks.IRON_TRAPDOOR).texture(modLoc("iron_trapdoor")));
        overrideBlock("iron_bars",      MBlock.vanillaOverride(MDL_BARS,            Blocks.IRON_BARS).texture(modLoc("iron_bars")));

        overrideBlock("lantern",        MBlock.vanillaOverride(MDL_VANILLA_LANTERN, Blocks.LANTERN).texture(modLoc("iron_lantern")));
        overrideBlock("soul_lantern",   MBlock.vanillaOverride(MDL_VANILLA_LANTERN, Blocks.SOUL_LANTERN).texture(modLoc("iron_soul_lantern")));

        // the iron chain keeps vanilla's thin chain shape, the copper chains & lanterns use the mod's thick versions
        overrideBlock("iron_chain",     MBlock.vanillaOverride(MDL_VANILLA_CHAIN,   Blocks.IRON_CHAIN).texture(modLoc("iron_chain")));
        for (String stage : new String[]{"", "exposed_", "weathered_", "oxidized_"}) {
            String chain = stage + "copper_chain";
            overrideBlock(chain,            MBlock.vanillaOverride(MDL_THICK_CHAIN, vanillaBlock(chain)).texture(modLoc(chain)));
            // waxed variants look the same as the un-waxed ones, so they reuse its models
            overrideBlock("waxed_" + chain, MBlock.vanillaOverride(MDL_THICK_CHAIN, vanillaBlock("waxed_" + chain)).reusing(vanLoc(chain)));

            String lantern = stage + "copper_lantern";
            overrideBlock(lantern,            MBlock.vanillaOverride(MDL_THICK_LANTERN, vanillaBlock(lantern)).texture(modLoc(lantern)));
            overrideBlock("waxed_" + lantern, MBlock.vanillaOverride(MDL_THICK_LANTERN, vanillaBlock("waxed_" + lantern)).reusing(vanLoc(lantern)));
        }

        if(MBlock.REGISTERED_BLOCKS.size() != MBlock.BLOCKS.size()) {
            Metallics.LOGGER.warn("Count mismatch! {}/{} blocks registered!", MBlock.BLOCKS.size(), MBlock.REGISTERED_BLOCKS.size());
        } else {
            Metallics.LOGGER.info("Registered {} blocks...", MBlock.REGISTERED_BLOCKS.size());
        }
    }

    public static void variantsInit() {

        COPPER_STAINED_GLASS_BLOCK_VARIANTS = registerVariants(COPPER_STAINED_GLASS_LIST, MDL_CUBE, basicCopperTags, (name, props) -> {
            var s = name.replace("_stained", "").replace("_glass", "");
            var ws = getWState(s);
            var c = DyeColor.byName(s.replace(ws.name(), "").replace("_copper", ""), DyeColor.YELLOW);

            return new MWeatheringStainedGlassBlock(c, props, ws);
        }, glassProps.strength(CPR_MSH).getCopy());

        WAXED_COPPER_STAINED_GLASS_BLOCK_VARIANTS = registerVariants(WAXED_COPPER_STAINED_GLASS_LIST, MDL_CUBE, basicCopperTags, (name, props) -> {
            var s = name.replace("_stained", "").replace("_glass", "");
            var ws = getWState(s);
            var c = DyeColor.byName(s.replace(ws.name(), "").replace("_copper", ""), DyeColor.YELLOW);

            return new StainedGlassBlock(c, props);
        }, glassProps.strength(CPR_MSH).getCopy(), name -> {
            var s = name.replace("waxed_", "");
            return ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, s);
        });

        COPPER_STAINED_GLASS_PANE_VARIANTS = registerVariants(COPPER_STAINED_GLASS_PANE_LIST, MDL_PANE, basicCopperTags, (name, props) -> {
            var s = name.replace("_stained", "").replace("_glass_pane", "");
            var ws = getWState(s);
            var c = DyeColor.byName(s.replace(ws.name(), "").replace("_copper", ""), DyeColor.YELLOW);

            return new MWeatheringStainedGlassPane(c, props, ws);
        }, glassProps.strength(CPR_MSH).getCopy());

        WAXED_COPPER_STAINED_GLASS_PANE_VARIANTS = registerVariants(WAXED_COPPER_STAINED_GLASS_PANE_LIST, MDL_PANE, basicCopperTags, (name, props) -> {
            var s = name.replace("_stained", "").replace("_glass_pane", "");
            var ws = getWState(s);
            var c = DyeColor.byName(s.replace(ws.name(), "").replace("_copper", ""), DyeColor.YELLOW);

            return new StainedGlassPaneBlock(c, props);
        }, glassProps.strength(CPR_MSH).getCopy(), name -> {
            var s = name.replace("waxed_", "");
            return ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, s);
        });
    }

    private static WeatheringCopper.WeatherState getWState(String string) {
        string = string.toLowerCase().strip();
        if(string.contains("exposed")) return WeatheringCopper.WeatherState.EXPOSED;
        else if(string.contains("weathered")) return WeatheringCopper.WeatherState.WEATHERED;
        else if(string.contains("oxidized")) return WeatheringCopper.WeatherState.OXIDIZED;
        else return WeatheringCopper.WeatherState.UNAFFECTED;
    }

    public static void postInit() {
        registerBrushable(Blocks.COPPER_BLOCK, BRUSHING_COPPER_BLOCK.get());
        registerBrushable(IRON_PLATED_BLOCK.get(), BRUSHING_IRON_BLOCK.get());
        registerBrushable(BLUE_IRON_PLATED_BLOCK.get(), BRUSHING_BLUE_IRON_BLOCK.get());
        registerBrushable(GOLD_PLATED_BLOCK.get(), BRUSHING_GOLD_BLOCK.get());
        registerBrushable(NETHERITE_PLATED_BLOCK.get(), BRUSHING_NETHERITE_BLOCK.get());
        registerBrushable(COPPER_SLAB.get(), BRUSHING_COPPER_SLAB.get());
        registerBrushable(IRON_SLAB.get(), BRUSHING_IRON_SLAB.get());
        registerBrushable(BLUE_IRON_SLAB.get(), BRUSHING_BLUE_IRON_SLAB.get());
        registerBrushable(GOLD_SLAB.get(), BRUSHING_GOLD_SLAB.get());
        registerBrushable(NETHERITE_SLAB.get(), BRUSHING_NETHERITE_SLAB.get());
    }

    private static void registerBrushable(Block block, Block brushable) {
        BRUSHABLE_MAP.put(block, brushable);
    }

    public static boolean hasBrushable(Block block) {
        return BRUSHABLE_MAP.containsKey(block);
    }

    public static Block getBrushable(Block block) {
        return BRUSHABLE_MAP.get(block);
    }

    public static void oxidizationInit() {

        //Post registration stuff here ▼▼▼
        BRUSHED_COPPER_BLOCKS = new WeatheringCopperBlocks(
                BRUSHED_COPPER_BLOCK.get(),
                EXPOSED_BRUSHED_COPPER_BLOCK.get(),
                WEATHERED_BRUSHED_COPPER_BLOCK.get(),
                WEATHERED_OXIDIZED_COPPER_BLOCK.get(),
                WAXED_BRUSHED_COPPER_BLOCK.get(),
                WAXED_EXPOSED_BRUSHED_COPPER_BLOCK.get(),
                WAXED_WEATHERED_BRUSHED_COPPER_BLOCK.get(),
                WAXED_WEATHERED_OXIDIZED_COPPER_BLOCK.get()
        );

        BRUSHED_COPPER_SLABS = new WeatheringCopperBlocks(
                BRUSHED_COPPER_SLAB.get(),
                EXPOSED_BRUSHED_COPPER_SLAB.get(),
                WEATHERED_BRUSHED_COPPER_SLAB.get(),
                WEATHERED_OXIDIZED_COPPER_SLAB.get(),
                WAXED_BRUSHED_COPPER_SLAB.get(),
                WAXED_EXPOSED_BRUSHED_COPPER_SLAB.get(),
                WAXED_WEATHERED_BRUSHED_COPPER_SLAB.get(),
                WAXED_WEATHERED_OXIDIZED_COPPER_SLAB.get()
        );

        COPPER_MESHES = new WeatheringCopperBlocks(
                COPPER_MESH.get(),
                EXPOSED_COPPER_MESH.get(),
                WEATHERED_COPPER_MESH.get(),
                OXIDIZED_COPPER_MESH.get(),
                WAXED_COPPER_MESH.get(),
                WAXED_EXPOSED_COPPER_MESH.get(),
                WAXED_WEATHERED_COPPER_MESH.get(),
                WAXED_OXIDIZED_COPPER_MESH.get()
        );

        COPPER_MESH_FENCES = new WeatheringCopperBlocks(
                COPPER_MESH_FENCE.get(),
                EXPOSED_COPPER_MESH_FENCE.get(),
                WEATHERED_COPPER_MESH_FENCE.get(),
                OXIDIZED_COPPER_MESH_FENCE.get(),
                WAXED_COPPER_MESH_FENCE.get(),
                WAXED_EXPOSED_COPPER_MESH_FENCE.get(),
                WAXED_WEATHERED_COPPER_MESH_FENCE.get(),
                WAXED_OXIDIZED_COPPER_MESH_FENCE.get()
        );

        COPPER_MESH_GATES = new WeatheringCopperBlocks(
                COPPER_MESH_GATE.get(),
                EXPOSED_COPPER_MESH_GATE.get(),
                WEATHERED_COPPER_MESH_GATE.get(),
                OXIDIZED_COPPER_MESH_GATE.get(),
                WAXED_COPPER_MESH_GATE.get(),
                WAXED_EXPOSED_COPPER_MESH_GATE.get(),
                WAXED_WEATHERED_COPPER_MESH_GATE.get(),
                WAXED_OXIDIZED_COPPER_MESH_GATE.get()
        );

        COPPER_LADDERS = new WeatheringCopperBlocks(
                COPPER_LADDER.get(),
                EXPOSED_COPPER_LADDER.get(),
                WEATHERED_COPPER_LADDER.get(),
                OXIDIZED_COPPER_LADDER.get(),
                WAXED_COPPER_LADDER.get(),
                WAXED_EXPOSED_COPPER_LADDER.get(),
                WAXED_WEATHERED_COPPER_LADDER.get(),
                WAXED_OXIDIZED_COPPER_LADDER.get()
        );

        COPPER_MESH_DOORS = new WeatheringCopperBlocks(
                COPPER_MESH_DOOR.get(),
                EXPOSED_COPPER_MESH_DOOR.get(),
                WEATHERED_COPPER_MESH_DOOR.get(),
                OXIDIZED_COPPER_MESH_DOOR.get(),
                WAXED_COPPER_MESH_DOOR.get(),
                WAXED_EXPOSED_COPPER_MESH_DOOR.get(),
                WAXED_WEATHERED_COPPER_MESH_DOOR.get(),
                WAXED_OXIDIZED_COPPER_MESH_DOOR.get()
        );

        COPPER_MESH_TRAPDOORS = new WeatheringCopperBlocks(
                COPPER_MESH_TRAPDOOR.get(),
                EXPOSED_COPPER_MESH_TRAPDOOR.get(),
                WEATHERED_COPPER_MESH_TRAPDOOR.get(),
                OXIDIZED_COPPER_MESH_TRAPDOOR.get(),
                WAXED_COPPER_MESH_TRAPDOOR.get(),
                WAXED_EXPOSED_COPPER_MESH_TRAPDOOR.get(),
                WAXED_WEATHERED_COPPER_MESH_TRAPDOOR.get(),
                WAXED_OXIDIZED_COPPER_MESH_TRAPDOOR.get()
        );

        COPPER_SLABS = new WeatheringCopperBlocks(
                COPPER_SLAB.get(),
                EXPOSED_COPPER_SLAB.get(),
                WEATHERED_COPPER_SLAB.get(),
                OXIDIZED_COPPER_SLAB.get(),
                WAXED_COPPER_SLAB.get(),
                WAXED_EXPOSED_COPPER_SLAB.get(),
                WAXED_WEATHERED_COPPER_SLAB.get(),
                WAXED_OXIDIZED_COPPER_SLAB.get()
        );

        COPPER_LAMPS = new WeatheringCopperBlocks(
                COPPER_LAMP.get(),
                EXPOSED_COPPER_LAMP.get(),
                WEATHERED_COPPER_LAMP.get(),
                OXIDIZED_COPPER_LAMP.get(),
                WAXED_COPPER_LAMP.get(),
                WAXED_EXPOSED_COPPER_LAMP.get(),
                WAXED_WEATHERED_COPPER_LAMP.get(),
                WAXED_OXIDIZED_COPPER_LAMP.get()
        );

        COPPER_BUTTONS = new WeatheringCopperBlocks(
                COPPER_BUTTON.get(),
                EXPOSED_COPPER_BUTTON.get(),
                WEATHERED_COPPER_BUTTON.get(),
                OXIDIZED_COPPER_BUTTON.get(),
                WAXED_COPPER_BUTTON.get(),
                WAXED_EXPOSED_COPPER_BUTTON.get(),
                WAXED_WEATHERED_COPPER_BUTTON.get(),
                WAXED_OXIDIZED_COPPER_BUTTON.get()
        );

        COPPER_PRESSURE_PLATES = new WeatheringCopperBlocks(
                COPPER_PRESSURE_PLATE.get(),
                EXPOSED_COPPER_PRESSURE_PLATE.get(),
                WEATHERED_COPPER_PRESSURE_PLATE.get(),
                OXIDIZED_COPPER_PRESSURE_PLATE.get(),
                WAXED_COPPER_PRESSURE_PLATE.get(),
                WAXED_EXPOSED_COPPER_PRESSURE_PLATE.get(),
                WAXED_WEATHERED_COPPER_PRESSURE_PLATE.get(),
                WAXED_OXIDIZED_COPPER_PRESSURE_PLATE.get()
        );

        COPPER_GLASS_BLOCKS = new WeatheringCopperBlocks(
                COPPER_GLASS.get(),
                EXPOSED_COPPER_GLASS.get(),
                WEATHERED_COPPER_GLASS.get(),
                OXIDIZED_COPPER_GLASS.get(),
                WAXED_COPPER_GLASS.get(),
                WAXED_EXPOSED_COPPER_GLASS.get(),
                WAXED_WEATHERED_COPPER_GLASS.get(),
                WAXED_OXIDIZED_COPPER_GLASS.get()
        );

        COPPER_GLASS_PANES = new WeatheringCopperBlocks(
                COPPER_GLASS_PANE.get(),
                EXPOSED_COPPER_GLASS_PANE.get(),
                WEATHERED_COPPER_GLASS_PANE.get(),
                OXIDIZED_COPPER_GLASS_PANE.get(),
                WAXED_COPPER_GLASS_PANE.get(),
                WAXED_EXPOSED_COPPER_GLASS_PANE.get(),
                WAXED_WEATHERED_COPPER_GLASS_PANE.get(),
                WAXED_OXIDIZED_COPPER_GLASS_PANE.get()
        );

        COPPER_TINTED_GLASS_BLOCKS = new WeatheringCopperBlocks(
                COPPER_TINTED_GLASS.get(),
                EXPOSED_COPPER_TINTED_GLASS.get(),
                WEATHERED_COPPER_TINTED_GLASS.get(),
                OXIDIZED_COPPER_TINTED_GLASS.get(),
                WAXED_COPPER_TINTED_GLASS.get(),
                WAXED_EXPOSED_COPPER_TINTED_GLASS.get(),
                WAXED_WEATHERED_COPPER_TINTED_GLASS.get(),
                WAXED_OXIDIZED_COPPER_TINTED_GLASS.get()
        );
    }

    private static ResourceLocation vanLoc(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }

    private static ResourceLocation modLoc(String path) {
        return ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    private static <T extends Block> RegistrySupplier<T> registerBlock(String name, MBlock<T> mBlock) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, name);
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);

        T block;
        if(mBlock.feedInProps().isPresent()) {
            block = mBlock.blockSource().resolve(mBlock.feedInProps().orElseThrow().setId(key));
        } else {
            block = mBlock.blockSource().resolve(BlockBehaviour.Properties.of().setId(key));
        }

        mBlock.handOverInstance(id, block);
        return BLOCKS.register(id, () -> block);
    }

    //Variants MUST BE registered after the blocks they are based on.
    //Variants are individually accessible given the name(resource location minus namespace)
    private static <T extends Block> HashMap<String, RegistrySupplier<T>> registerVariants(String[] names, String modelType, String[] tags, BiFunction<String, BlockBehaviour.Properties, T> constructor, BlockBehaviour.Properties feedInProps) {
        HashMap<String, RegistrySupplier<T>> r = new HashMap<>();
        for(String name : names) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, name);
            ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);

            MBlock<T> mBlock = MBlock.normal(modelType, tags, props -> constructor.apply(name, props), feedInProps.setId(key));
            T block = mBlock.blockSource().resolve(mBlock.feedInProps().orElseThrow());
            mBlock.handOverInstance(id, block);

            r.put(name, BLOCKS.register(id, () -> block));
        }
        return r;
    }

    private static <T extends Block> HashMap<String, RegistrySupplier<T>> registerVariants(String[] names, String modelType, String[] tags, BiFunction<String, BlockBehaviour.Properties, T> constructor, BlockBehaviour.Properties feedInProps, Function<String, ResourceLocation> reuseFunction) {
        HashMap<String, RegistrySupplier<T>> r = new HashMap<>();
        for(String name : names) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, name);
            ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);

            MBlock<T> mBlock = MBlock.normal(modelType, tags, props -> constructor.apply(name, props), feedInProps.setId(key)).reusing(reuseFunction.apply(name));
            T block = mBlock.blockSource().resolve(mBlock.feedInProps().orElseThrow());
            mBlock.handOverInstance(id, block);

            r.put(name, BLOCKS.register(id, () -> block));
        }
        return r;
    }

    /** Registers a vanilla block that this mod re-textures, so datagen treats it like one of the mod's own blocks. */
    private static <T extends Block> void overrideBlock(String name, MBlock<T> mBlock) {
        ResourceLocation id = vanLoc(name);
        if(!BuiltInRegistries.BLOCK.containsKey(id)) {
            throw new IllegalStateException("There is no vanilla block " + id);
        }
        mBlock.handOverInstance(id, mBlock.blockSource().resolve(null));
    }

    // Blocks.COPPER_CHAIN etc. are WeatheringCopperBlocks bundles rather than Blocks, so variants are looked up by registry id.
    private static Block vanillaBlock(String name) {
        ResourceLocation id = vanLoc(name);
        if(!BuiltInRegistries.BLOCK.containsKey(id)) {
            throw new IllegalStateException("There is no vanilla block " + id);
        }
        return BuiltInRegistries.BLOCK.getValue(id);
    }
}
