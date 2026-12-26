package com.github.stellarwind23.metallics.content.block;

import com.github.stellarwind23.metallics.content.block.decor.*;
import com.github.stellarwind23.metallics.content.block.redstone.*;
import com.github.stellarwind23.metallics.content.block.transparent.*;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.content.blockentity.MBrushingBlock;
import com.github.stellarwind23.metallics.content.blockentity.MBrushingSlab;
import com.github.stellarwind23.metallics.content.blockentity.MCampfireBlock;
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
import com.google.common.base.Suppliers;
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
            .sound(SoundType.METAL).noOcclusion();

    private static final MBlockProps meshProps = new MBlockProps()
            .requiresCorrectToolForDrops()
            .strength(5.0F, 6.0F)
            .sound(SoundType.METAL).noOcclusion();

    private static final MBlockProps grateProps = new MBlockProps()
            .sound(SoundType.METAL)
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
            .sound(SoundType.METAL)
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
    public static RegistrySupplier<MTorchBlock> VERIDIAN_TORCH;
    public static RegistrySupplier<MWallTorchBlock> VERIDIAN_WALL_TORCH;

    public static RegistrySupplier<MBrushingBlock> BRUSHING_COPPER_BLOCK;
    public static RegistrySupplier<MBrushingSlab> BRUSHING_COPPER_SLAB;

    public static RegistrySupplier<MWeatheringDoor> COPPER_DOOR;
    public static RegistrySupplier<MWeatheringDoor> EXPOSED_COPPER_DOOR;
    public static RegistrySupplier<MWeatheringDoor> WEATHERED_COPPER_DOOR;
    public static RegistrySupplier<MWeatheringDoor> OXIDIZED_COPPER_DOOR;
    public static RegistrySupplier<DoorBlock> WAXED_COPPER_DOOR;
    public static RegistrySupplier<DoorBlock> WAXED_EXPOSED_COPPER_DOOR;
    public static RegistrySupplier<DoorBlock> WAXED_WEATHERED_COPPER_DOOR;
    public static RegistrySupplier<DoorBlock> WAXED_OXIDIZED_COPPER_DOOR;

    public static WeatheringCopperBlocks COPPER_DOORS;

    public static RegistrySupplier<MWeatheringTrapdoor> COPPER_TRAPDOOR;
    public static RegistrySupplier<MWeatheringTrapdoor> EXPOSED_COPPER_TRAPDOOR;
    public static RegistrySupplier<MWeatheringTrapdoor> WEATHERED_COPPER_TRAPDOOR;
    public static RegistrySupplier<MWeatheringTrapdoor> OXIDIZED_COPPER_TRAPDOOR;
    public static RegistrySupplier<TrapDoorBlock> WAXED_COPPER_TRAPDOOR;
    public static RegistrySupplier<TrapDoorBlock> WAXED_EXPOSED_COPPER_TRAPDOOR;
    public static RegistrySupplier<TrapDoorBlock> WAXED_WEATHERED_COPPER_TRAPDOOR;
    public static RegistrySupplier<TrapDoorBlock> WAXED_OXIDIZED_COPPER_TRAPDOOR;

    public static WeatheringCopperBlocks COPPER_TRAPDOORS;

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

    public static RegistrySupplier<MWeatheringBars> COPPER_MESH;
    public static RegistrySupplier<MWeatheringBars> EXPOSED_COPPER_MESH;
    public static RegistrySupplier<MWeatheringBars> WEATHERED_COPPER_MESH;
    public static RegistrySupplier<MWeatheringBars> OXIDIZED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> WAXED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> WAXED_EXPOSED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> WAXED_WEATHERED_COPPER_MESH;
    public static RegistrySupplier<IronBarsBlock> WAXED_OXIDIZED_COPPER_MESH;

    public static WeatheringCopperBlocks COPPER_MESHES;

    public static RegistrySupplier<MWeatheringGrate> COPPER_GRATE;
    public static RegistrySupplier<MWeatheringGrate> EXPOSED_COPPER_GRATE;
    public static RegistrySupplier<MWeatheringGrate> WEATHERED_COPPER_GRATE;
    public static RegistrySupplier<MWeatheringGrate> OXIDIZED_COPPER_GRATE;
    public static RegistrySupplier<MGrateBlock> WAXED_COPPER_GRATE;
    public static RegistrySupplier<MGrateBlock> WAXED_EXPOSED_COPPER_GRATE;
    public static RegistrySupplier<MGrateBlock> WAXED_WEATHERED_COPPER_GRATE;
    public static RegistrySupplier<MGrateBlock> WAXED_OXIDIZED_COPPER_GRATE;

    public static WeatheringCopperBlocks COPPER_GRATES;

    public static RegistrySupplier<MWeatheringGrateSlabBlock> COPPER_GRATE_SLAB;
    public static RegistrySupplier<MWeatheringGrateSlabBlock> EXPOSED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<MWeatheringGrateSlabBlock> WEATHERED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<MWeatheringGrateSlabBlock> OXIDIZED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<MGrateSlabBlock> WAXED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<MGrateSlabBlock> WAXED_EXPOSED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<MGrateSlabBlock> WAXED_WEATHERED_COPPER_GRATE_SLAB;
    public static RegistrySupplier<MGrateSlabBlock> WAXED_OXIDIZED_COPPER_GRATE_SLAB;

    public static WeatheringCopperBlocks COPPER_GRATE_SLABS;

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

    public static RegistrySupplier<MWeatheringLadderBlock> COPPER_LADDER;
    public static RegistrySupplier<MWeatheringLadderBlock> EXPOSED_COPPER_LADDER;
    public static RegistrySupplier<MWeatheringLadderBlock> WEATHERED_COPPER_LADDER;
    public static RegistrySupplier<MWeatheringLadderBlock> OXIDIZED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> WAXED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> WAXED_EXPOSED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> WAXED_WEATHERED_COPPER_LADDER;
    public static RegistrySupplier<LadderBlock> WAXED_OXIDIZED_COPPER_LADDER;

    public static WeatheringCopperBlocks COPPER_LADDERS;

    public static RegistrySupplier<MWeatheringMeshDoor> COPPER_MESH_DOOR;
    public static RegistrySupplier<MWeatheringMeshDoor> EXPOSED_COPPER_MESH_DOOR;
    public static RegistrySupplier<MWeatheringMeshDoor> WEATHERED_COPPER_MESH_DOOR;
    public static RegistrySupplier<MWeatheringMeshDoor> OXIDIZED_COPPER_MESH_DOOR;
    public static RegistrySupplier<MMeshDoor> WAXED_COPPER_MESH_DOOR;
    public static RegistrySupplier<MMeshDoor> WAXED_EXPOSED_COPPER_MESH_DOOR;
    public static RegistrySupplier<MMeshDoor> WAXED_WEATHERED_COPPER_MESH_DOOR;
    public static RegistrySupplier<MMeshDoor> WAXED_OXIDIZED_COPPER_MESH_DOOR;

    public static WeatheringCopperBlocks COPPER_MESH_DOORS;

    public static RegistrySupplier<MWeatheringMeshTrapdoor> COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<MWeatheringMeshTrapdoor> EXPOSED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<MWeatheringMeshTrapdoor> WEATHERED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<MWeatheringMeshTrapdoor> OXIDIZED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<MMeshTrapdoor> WAXED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<MMeshTrapdoor> WAXED_EXPOSED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<MMeshTrapdoor> WAXED_WEATHERED_COPPER_MESH_TRAPDOOR;
    public static RegistrySupplier<MMeshTrapdoor> WAXED_OXIDIZED_COPPER_MESH_TRAPDOOR;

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

    public static RegistrySupplier<MCampfireBlock> VERIDIAN_CAMPFIRE;
    public static RegistrySupplier<Block> VERIDIAN_JACK_O_LANTERN;

    public static RegistrySupplier<MWeatheringLanternBlock> COPPER_LANTERN;
    public static RegistrySupplier<MWeatheringLanternBlock> EXPOSED_COPPER_LANTERN;
    public static RegistrySupplier<MWeatheringLanternBlock> WEATHERED_COPPER_LANTERN;
    public static RegistrySupplier<MWeatheringLanternBlock> OXIDIZED_COPPER_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_COPPER_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_EXPOSED_COPPER_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_WEATHERED_COPPER_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_OXIDIZED_COPPER_LANTERN;

    public static WeatheringCopperBlocks COPPER_LANTERNS;

    public static RegistrySupplier<MWeatheringChain> COPPER_CHAIN;
    public static RegistrySupplier<MWeatheringChain> EXPOSED_COPPER_CHAIN;
    public static RegistrySupplier<MWeatheringChain> WEATHERED_COPPER_CHAIN;
    public static RegistrySupplier<MWeatheringChain> OXIDIZED_COPPER_CHAIN;
    public static RegistrySupplier<ChainBlock> WAXED_COPPER_CHAIN;
    public static RegistrySupplier<ChainBlock> WAXED_EXPOSED_COPPER_CHAIN;
    public static RegistrySupplier<ChainBlock> WAXED_WEATHERED_COPPER_CHAIN;
    public static RegistrySupplier<ChainBlock> WAXED_OXIDIZED_COPPER_CHAIN;

    public static WeatheringCopperBlocks COPPER_CHAINS;

    public static RegistrySupplier<MWeatheringBars> COPPER_BARS;
    public static RegistrySupplier<MWeatheringBars> EXPOSED_COPPER_BARS;
    public static RegistrySupplier<MWeatheringBars> WEATHERED_COPPER_BARS;
    public static RegistrySupplier<MWeatheringBars> OXIDIZED_COPPER_BARS;
    public static RegistrySupplier<IronBarsBlock> WAXED_COPPER_BARS;
    public static RegistrySupplier<IronBarsBlock> WAXED_EXPOSED_COPPER_BARS;
    public static RegistrySupplier<IronBarsBlock> WAXED_WEATHERED_COPPER_BARS;
    public static RegistrySupplier<IronBarsBlock> WAXED_OXIDIZED_COPPER_BARS;

    public static WeatheringCopperBlocks COPPER_BAR_SET;

    public static RegistrySupplier<MWeatheringLanternBlock> COPPER_SOUL_LANTERN;
    public static RegistrySupplier<MWeatheringLanternBlock> EXPOSED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<MWeatheringLanternBlock> WEATHERED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<MWeatheringLanternBlock> OXIDIZED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_EXPOSED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_WEATHERED_COPPER_SOUL_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_OXIDIZED_COPPER_SOUL_LANTERN;

    public static WeatheringCopperBlocks COPPER_SOUL_LANTERNS;

    public static RegistrySupplier<MWeatheringLanternBlock> VERIDIAN_LANTERN;
    public static RegistrySupplier<MWeatheringLanternBlock> EXPOSED_VERIDIAN_LANTERN;
    public static RegistrySupplier<MWeatheringLanternBlock> WEATHERED_VERIDIAN_LANTERN;
    public static RegistrySupplier<MWeatheringLanternBlock> OXIDIZED_VERIDIAN_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_VERIDIAN_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_EXPOSED_VERIDIAN_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_WEATHERED_VERIDIAN_LANTERN;
    public static RegistrySupplier<LanternBlock> WAXED_OXIDIZED_VERIDIAN_LANTERN;

    public static WeatheringCopperBlocks VERIDIAN_LANTERNS;

    public static RegistrySupplier<MWeatheringLampBlock> COPPER_LAMP;
    public static RegistrySupplier<MWeatheringLampBlock> EXPOSED_COPPER_LAMP;
    public static RegistrySupplier<MWeatheringLampBlock> WEATHERED_COPPER_LAMP;
    public static RegistrySupplier<MWeatheringLampBlock> OXIDIZED_COPPER_LAMP;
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

    public static RegistrySupplier<MWeatheringGlass> COPPER_GLASS;
    public static RegistrySupplier<MWeatheringGlass>EXPOSED_COPPER_GLASS;
    public static RegistrySupplier<MWeatheringGlass> WEATHERED_COPPER_GLASS;
    public static RegistrySupplier<MWeatheringGlass> OXIDIZED_COPPER_GLASS;
    public static RegistrySupplier<GlassBlock> WAXED_COPPER_GLASS;
    public static RegistrySupplier<GlassBlock> WAXED_EXPOSED_COPPER_GLASS;
    public static RegistrySupplier<GlassBlock> WAXED_WEATHERED_COPPER_GLASS;
    public static RegistrySupplier<GlassBlock> WAXED_OXIDIZED_COPPER_GLASS;

    public static WeatheringCopperBlocks COPPER_GLASS_BLOCKS;

    public static RegistrySupplier<MWeatheringGlassSlab> COPPER_GLASS_SLAB;
    public static RegistrySupplier<MWeatheringGlassSlab>EXPOSED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<MWeatheringGlassSlab> WEATHERED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<MWeatheringGlassSlab> OXIDIZED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<MGlassSlab> WAXED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<MGlassSlab> WAXED_EXPOSED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<MGlassSlab> WAXED_WEATHERED_COPPER_GLASS_SLAB;
    public static RegistrySupplier<MGlassSlab> WAXED_OXIDIZED_COPPER_GLASS_SLAB;

    public static WeatheringCopperBlocks COPPER_GLASS_SLABS;

    public static RegistrySupplier<MWeatheringBars> COPPER_GLASS_PANE;
    public static RegistrySupplier<MWeatheringBars> EXPOSED_COPPER_GLASS_PANE;
    public static RegistrySupplier<MWeatheringBars> WEATHERED_COPPER_GLASS_PANE;
    public static RegistrySupplier<MWeatheringBars> OXIDIZED_COPPER_GLASS_PANE;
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

    public static RegistrySupplier<MWeatheringTintedGlassSlab> COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<MWeatheringTintedGlassSlab>EXPOSED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<MWeatheringTintedGlassSlab> WEATHERED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<MWeatheringTintedGlassSlab> OXIDIZED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<MTintedGlassSlab> WAXED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<MTintedGlassSlab> WAXED_EXPOSED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<MTintedGlassSlab> WAXED_WEATHERED_COPPER_TINTED_GLASS_SLAB;
    public static RegistrySupplier<MTintedGlassSlab> WAXED_OXIDIZED_COPPER_TINTED_GLASS_SLAB;

    public static WeatheringCopperBlocks COPPER_TINTED_GLASS_SLABS;

    //Iron
    public static Supplier<BlockSetType> COPPER_SET;
    public static Supplier<BlockSetType> IRON_SET;

    public static RegistrySupplier<LadderBlock> IRON_LADDER;
    public static RegistrySupplier<IronBarsBlock> IRON_MESH;
    public static RegistrySupplier<Block> IRON_MESH_FENCE;
    public static RegistrySupplier<MMeshGate> IRON_MESH_GATE;
    public static RegistrySupplier<MMeshDoor> IRON_MESH_DOOR;
    public static RegistrySupplier<MMeshTrapdoor> IRON_MESH_TRAPDOOR;
    public static RegistrySupplier<Block> IRON_GRATE;
    public static RegistrySupplier<MGrateSlabBlock> IRON_GRATE_SLAB;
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
    public static RegistrySupplier<Block> IRON_GLASS_SLAB;
    public static RegistrySupplier<Block> IRON_GLASS_PANE;
    public static RegistrySupplier<Block> IRON_TINTED_GLASS;
    public static RegistrySupplier<Block> IRON_TINTED_GLASS_SLAB;

    public static RegistrySupplier<Block> IRON_BUTTON;
    public static RegistrySupplier<Block> IRON_PRESSURE_PLATE;

    public static RegistrySupplier<MTorchBlock> FERROUS_TORCH;
    public static RegistrySupplier<MWallTorchBlock> FERROUS_WALL_TORCH;
    public static RegistrySupplier<MCampfireBlock> FERROUS_CAMPFIRE;
    public static RegistrySupplier<Block> FERROUS_JACK_O_LANTERN;
    public static RegistrySupplier<Block> FERROUS_LANTERN;

    //Blue Iron
    public static RegistrySupplier<ChainBlock> BLUE_IRON_CHAIN;
    public static RegistrySupplier<MTorchBlock> PALE_TORCH;
    public static RegistrySupplier<MWallTorchBlock> PALE_WALL_TORCH;
    public static RegistrySupplier<MCampfireBlock> PALE_CAMPFIRE;
    public static RegistrySupplier<Block> PALE_JACK_O_LANTERN;
    public static RegistrySupplier<LanternBlock> BLUE_IRON_LANTERN;
    public static RegistrySupplier<LanternBlock> BLUE_IRON_SOUL_LANTERN;
    public static RegistrySupplier<Block> PALE_LANTERN;
    public static RegistrySupplier<IronBarsBlock> BLUE_IRON_BARS;
    public static RegistrySupplier<Block> BLUE_IRON_BLOCK;
    public static RegistrySupplier<DoorBlock> BLUE_IRON_DOOR;
    public static RegistrySupplier<TrapDoorBlock> BLUE_IRON_TRAPDOOR;
    public static RegistrySupplier<IronBarsBlock> BLUE_IRON_MESH;
    public static RegistrySupplier<LadderBlock> BLUE_IRON_LADDER;
    public static RegistrySupplier<Block> BLUE_IRON_MESH_FENCE;
    public static RegistrySupplier<MMeshGate> BLUE_IRON_MESH_GATE;
    public static RegistrySupplier<DoorBlock> BLUE_IRON_MESH_DOOR;
    public static RegistrySupplier<MMeshTrapdoor> BLUE_IRON_MESH_TRAPDOOR;
    public static RegistrySupplier<Block> BLUE_IRON_GRATE;
    public static RegistrySupplier<MGrateSlabBlock> BLUE_IRON_GRATE_SLAB;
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
    public static RegistrySupplier<Block> BLUE_IRON_GLASS_SLAB;
    public static RegistrySupplier<Block> BLUE_IRON_GLASS_PANE;
    public static RegistrySupplier<Block> BLUE_IRON_TINTED_GLASS;
    public static RegistrySupplier<Block> BLUE_IRON_TINTED_GLASS_SLAB;

    public static RegistrySupplier<Block> BLUE_IRON_BUTTON;
    public static RegistrySupplier<Block> BLUE_IRON_PRESSURE_PLATE;

    //Gold
    public static Supplier<BlockSetType> GOLD_SET;

    public static RegistrySupplier<MTorchBlock> AZURE_TORCH;
    public static RegistrySupplier<MWallTorchBlock> AZURE_WALL_TORCH;
    public static RegistrySupplier<MCampfireBlock> AZURE_CAMPFIRE;
    public static RegistrySupplier<Block> AZURE_JACK_O_LANTERN;
    public static RegistrySupplier<Block> GOLD_LANTERN;
    public static RegistrySupplier<Block> GOLD_SOUL_LANTERN;
    public static RegistrySupplier<Block> AZURE_LANTERN;
    public static RegistrySupplier<Block> GOLD_CHAIN;
    public static RegistrySupplier<IronBarsBlock> GOLD_BARS;
    public static RegistrySupplier<DoorBlock> GOLD_DOOR;
    public static RegistrySupplier<TrapDoorBlock> GOLD_TRAPDOOR;
    public static RegistrySupplier<LadderBlock> GOLD_LADDER;
    public static RegistrySupplier<IronBarsBlock> GOLD_MESH;
    public static RegistrySupplier<MMeshFenceBlock> GOLD_MESH_FENCE;
    public static RegistrySupplier<MMeshGate> GOLD_MESH_GATE;
    public static RegistrySupplier<MMeshTrapdoor> GOLD_MESH_TRAPDOOR;
    public static RegistrySupplier<DoorBlock> GOLD_MESH_DOOR;
    public static RegistrySupplier<MGrateBlock> GOLD_GRATE;
    public static RegistrySupplier<MGrateSlabBlock> GOLD_GRATE_SLAB;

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
    public static RegistrySupplier<Block> GOLD_GLASS_SLAB;
    public static RegistrySupplier<Block> GOLD_GLASS_PANE;
    public static RegistrySupplier<Block> GOLD_TINTED_GLASS;
    public static RegistrySupplier<Block> GOLD_BUTTON;
    public static RegistrySupplier<Block> GOLD_PRESSURE_PLATE;
    public static RegistrySupplier<Block> GOLD_TINTED_GLASS_SLAB;

    //Netherite
    public static Supplier<BlockSetType> NETHERITE_SET;

    public static RegistrySupplier<Block> INFERNAL_TORCH;
    public static RegistrySupplier<MWallTorchBlock> INFERNAL_WALL_TORCH;
    public static RegistrySupplier<MCampfireBlock> INFERNAL_CAMPFIRE;
    public static RegistrySupplier<Block> INFERNAL_JACK_O_LANTERN;
    public static RegistrySupplier<Block> NETHERITE_LANTERN;
    public static RegistrySupplier<Block> NETHERITE_SOUL_LANTERN;
    public static RegistrySupplier<Block> INFERNAL_LANTERN;
    public static RegistrySupplier<Block> NETHERITE_CHAIN;
    public static RegistrySupplier<IronBarsBlock> NETHERITE_BARS;
    public static RegistrySupplier<DoorBlock> NETHERITE_DOOR;
    public static RegistrySupplier<TrapDoorBlock> NETHERITE_TRAPDOOR;
    public static RegistrySupplier<LadderBlock> NETHERITE_LADDER;
    public static RegistrySupplier<IronBarsBlock> NETHERITE_MESH;
    public static RegistrySupplier<MMeshFenceBlock> NETHERITE_MESH_FENCE;
    public static RegistrySupplier<MMeshGate> NETHERITE_MESH_GATE;
    public static RegistrySupplier<MMeshTrapdoor> NETHERITE_MESH_TRAPDOOR;
    public static RegistrySupplier<DoorBlock> NETHERITE_MESH_DOOR;
    public static RegistrySupplier<MGrateBlock> NETHERITE_GRATE;
    public static RegistrySupplier<MGrateSlabBlock> NETHERITE_GRATE_SLAB;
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
    public static RegistrySupplier<GlassBlock> NETHERITE_GLASS;
    public static RegistrySupplier<Block> NETHERITE_GLASS_SLAB;
    public static RegistrySupplier<IronBarsBlock> NETHERITE_GLASS_PANE;
    public static RegistrySupplier<TintedGlassBlock> NETHERITE_TINTED_GLASS;
    public static RegistrySupplier<Block> NETHERITE_TINTED_GLASS_SLAB;

    public static RegistrySupplier<Block> NETHERITE_BUTTON;
    public static RegistrySupplier<Block> NETHERITE_PRESSURE_PLATE;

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
    public static final String MDL_GRATE_SLAB =                 "grate_slab";


    /** Safe to call more than once; sets are memoized so every block shares one instance. */
    public static void InitSetTypes() {

        COPPER_SET = Suppliers.memoize(() -> new BlockSetType(
                "metallics_copper", true, SoundType.COPPER,
                SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN,
                SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN,
                SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
                SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON));

        //Iron
        IRON_SET = Suppliers.memoize(() -> new BlockSetType(
                "metallics_iron", false, SoundType.METAL,
                SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN,
                SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN,
                SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
                SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON));

        //Gold
        GOLD_SET = Suppliers.memoize(() -> new BlockSetType(
                "metallics_gold", true, SoundType.COPPER,
                SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN,
                SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN,
                SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
                SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON));

        //Netherite
        NETHERITE_SET = Suppliers.memoize(() -> new BlockSetType(
                "metallics_netherite", true, SoundType.METAL,
                SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN,
                SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN,
                SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
                SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON));
    }

    //Tag groups
        //Common
    static final String[] jackOLanternTags =               new String[]{"minecraft:mineable/axe"};
    static final String[] campfireTags =                   new String[]{"minecraft:mineable/axe", "minecraft:campfires"};
    static final String[] lanternTags =                    new String[]{"minecraft:mineable/pickaxe", "minecraft:lanterns"};
    static final String[] soulLanternTags =                new String[]{"minecraft:mineable/pickaxe", "minecraft:lanterns", "minecraft:piglin_repellents"};
        //Copper
    static final String[] basicCopperTags =                new String[]{"metallics:copper_blocks"};
    static final String[] copperSlabTags =                 new String[]{"metallics:netherite_blocks", "minecraft:slabs"};
    static final String[] copperLadderTags =               new String[]{"metallics:copper_blocks", "minecraft:climbable"};
    static final String[] copperWallTags =                 new String[]{"metallics:copper_blocks", "minecraft:walls"};
    static final String[] copperChainTags =                new String[]{"metallics:copper_blocks", "minecraft:chains", "c:chains"};
    static final String[] copperBarsTags =                 new String[]{"metallics:copper_blocks", "minecraft:bars"};
        //Iron
    static final String[] basicIronTags =                  new String[]{"metallics:iron_blocks"};
    static final String[] ironSlabTags =                   new String[]{"metallics:netherite_blocks", "minecraft:slabs"};
    static final String[] ironLadderTags =                 new String[]{"metallics:iron_blocks", "minecraft:climbable"};
    static final String[] ironWallTags =                   new String[]{"metallics:iron_blocks", "minecraft:walls"};
    static final String[] ironChainTags =                  new String[]{"metallics:iron_blocks", "minecraft:chains", "c:chains"};
    static final String[] ironBarsTags =                   new String[]{"metallics:iron_blocks", "minecraft:bars"};
        //Gold
    static final String[] basicGoldTags =                  new String[]{"metallics:gold_blocks"};
    static final String[] goldSlabTags =                   new String[]{"metallics:netherite_blocks", "minecraft:slabs"};
    static final String[] goldLadderTags =                 new String[]{"metallics:gold_blocks", "minecraft:climbable"};
    static final String[] goldWallTags =                   new String[]{"metallics:gold_blocks", "minecraft:walls"};
    static final String[] goldChainTags =                  new String[]{"metallics:gold_blocks", "minecraft:chains", "c:chains"};
    static final String[] goldBarsTags =                   new String[]{"metallics:gold_blocks", "minecraft:bars"};
    static final String[] goldLanternTags =                new String[]{"minecraft:mineable/pickaxe", "minecraft:lanterns", "minecraft:guarded_by_piglins"};
    static final String[] goldSoulLanternTags =            new String[]{"minecraft:mineable/pickaxe", "minecraft:lanterns", "minecraft:piglin_repellents", "minecraft:guarded_by_piglins"};
        //Netherite
    static final String[] basicNetheriteTags =             new String[]{"metallics:netherite_blocks"};
    static final String[] netheriteSlabTags =              new String[]{"metallics:netherite_blocks", "minecraft:slabs"};
    static final String[] netheriteLadderTags =            new String[]{"metallics:netherite_blocks", "minecraft:climbable"};
    static final String[] netheriteWallTags =              new String[]{"metallics:netherite_blocks", "minecraft:walls"};
    static final String[] netheriteChainTags =             new String[]{"metallics:netherite_blocks", "minecraft:chains", "c:chains"};
    static final String[] netheriteBarsTags =              new String[]{"metallics:netherite_blocks", "minecraft:bars"};

    public static void init() {
        BLOCKS = DeferredRegister.create(Metallics.MOD_ID, Registries.BLOCK);

        //Register stuff here ▼▼▼
        var soulLL = 10;

        VITRALITE_BLOCK = registerBlock("vitralite_block", MBlock.normal(MDL_CUBE, new String[]{"minecraft:mineable/pickaxe"}, Block::new, saltBlockProps.getCopy()));

        //Soul
        SOUL_JACK_O_LANTERN = registerBlock("soul_jack_o_lantern", MBlock.normal(
                MDL_JACK_O_LANTERN,
                new String[]{ "metallics:jack_o_lanterns", "minecraft:piglin_repellents"},
                props -> new CarvedPumpkinBlock(props.lightLevel((state) -> soulLL)),
                jackOLanternProps.getCopy()
        ));

        //Copper
            //Torch
        VERIDIAN_TORCH = registerBlock("veridian_torch", MBlock.normalNoTags(MDL_TORCH, props -> new MTorchBlock(modLoc("veridian_flame"), props), torchProps.getCopy()));
        VERIDIAN_WALL_TORCH = registerBlock("veridian_wall_torch", MBlock.normalNoTags(MDL_WALL_TORCH, props -> new MWallTorchBlock(modLoc("veridian_flame"), props), torchProps.getCopy()).texture(modLoc("veridian_torch")));
            //Chain
        COPPER_CHAIN = registerBlock("copper_chain", MBlock.normal(MDL_THICK_CHAIN, copperChainTags, props -> new MWeatheringChain(props, WeatheringCopper.WeatherState.UNAFFECTED), chainProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_CHAIN = registerBlock("exposed_copper_chain", MBlock.normal(MDL_THICK_CHAIN, copperChainTags, props -> new MWeatheringChain(props, WeatheringCopper.WeatherState.UNAFFECTED), chainProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_CHAIN = registerBlock("weathered_copper_chain", MBlock.normal(MDL_THICK_CHAIN, copperChainTags, props -> new MWeatheringChain(props, WeatheringCopper.WeatherState.UNAFFECTED), chainProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_CHAIN = registerBlock("oxidized_copper_chain", MBlock.normal(MDL_THICK_CHAIN, copperChainTags, props -> new MWeatheringChain(props, WeatheringCopper.WeatherState.UNAFFECTED), chainProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_CHAIN = registerBlock("waxed_copper_chain", MBlock.normal(MDL_THICK_CHAIN, copperChainTags, ChainBlock::new, chainProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_chain")));
        WAXED_EXPOSED_COPPER_CHAIN = registerBlock("waxed_exposed_copper_chain", MBlock.normal(MDL_THICK_CHAIN, copperChainTags, ChainBlock::new, chainProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_chain")));
        WAXED_WEATHERED_COPPER_CHAIN = registerBlock("waxed_weathered_copper_chain", MBlock.normal(MDL_THICK_CHAIN, copperChainTags, ChainBlock::new, chainProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_chain")));
        WAXED_OXIDIZED_COPPER_CHAIN = registerBlock("waxed_oxidized_copper_chain", MBlock.normal(MDL_THICK_CHAIN, copperChainTags, ChainBlock::new, chainProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_chain")));

            //Bars
        COPPER_BARS = registerBlock("copper_bars", MBlock.normal(MDL_BARS, copperBarsTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.UNAFFECTED, props), barsProps.strength(CPR_STR).getCopy()));
        EXPOSED_COPPER_BARS = registerBlock("exposed_copper_bars", MBlock.normal(MDL_BARS, copperBarsTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.EXPOSED, props), barsProps.strength(CPR_STR).getCopy()));
        WEATHERED_COPPER_BARS = registerBlock("weathered_copper_bars", MBlock.normal(MDL_BARS, copperBarsTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.WEATHERED, props), barsProps.strength(CPR_STR).getCopy()));
        OXIDIZED_COPPER_BARS = registerBlock("oxidized_copper_bars", MBlock.normal(MDL_BARS, copperBarsTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.OXIDIZED, props), barsProps.strength(CPR_STR).getCopy()));
        WAXED_COPPER_BARS = registerBlock("waxed_copper_bars", MBlock.normal(MDL_BARS, copperBarsTags, IronBarsBlock::new, barsProps.strength(CPR_STR).getCopy()).reusing(modLoc("copper_bars")));
        WAXED_EXPOSED_COPPER_BARS = registerBlock("waxed_exposed_copper_bars", MBlock.normal(MDL_BARS, copperBarsTags, IronBarsBlock::new, barsProps.strength(CPR_STR).getCopy()).reusing(modLoc("exposed_copper_bars")));
        WAXED_WEATHERED_COPPER_BARS = registerBlock("waxed_weathered_copper_bars", MBlock.normal(MDL_BARS, copperBarsTags, IronBarsBlock::new, barsProps.strength(CPR_STR).getCopy()).reusing(modLoc("weathered_copper_bars")));
        WAXED_OXIDIZED_COPPER_BARS = registerBlock("waxed_oxidized_copper_bars", MBlock.normal(MDL_BARS, copperBarsTags, IronBarsBlock::new, barsProps.strength(CPR_STR).getCopy()).reusing(modLoc("oxidized_copper_bars")));

            //Regular lantern
        COPPER_LANTERN = registerBlock("copper_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.UNAFFECTED, props), lanternProps.strength(CPR_LNT).getCopy()));
        EXPOSED_COPPER_LANTERN = registerBlock("exposed_copper_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.EXPOSED, props), lanternProps.strength(CPR_LNT).getCopy()));
        WEATHERED_COPPER_LANTERN = registerBlock("weathered_copper_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.WEATHERED, props), lanternProps.strength(CPR_LNT).getCopy()));
        OXIDIZED_COPPER_LANTERN = registerBlock("oxidized_copper_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.OXIDIZED, props), lanternProps.strength(CPR_LNT).getCopy()));
        WAXED_COPPER_LANTERN = registerBlock("waxed_copper_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("copper_lantern")));
        WAXED_EXPOSED_COPPER_LANTERN = registerBlock("waxed_exposed_copper_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("exposed_copper_lantern")));
        WAXED_WEATHERED_COPPER_LANTERN = registerBlock("waxed_weathered_copper_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("weathered_copper_lantern")));
        WAXED_OXIDIZED_COPPER_LANTERN = registerBlock("waxed_oxidized_copper_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("oxidized_copper_lantern")));

            //Copper Doors
        COPPER_DOOR = registerBlock("copper_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MWeatheringDoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.UNAFFECTED), doorProps.strength(CPR_STR).getCopy()));
        EXPOSED_COPPER_DOOR = registerBlock("exposed_copper_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MWeatheringDoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.EXPOSED), doorProps.strength(CPR_STR).getCopy()));
        WEATHERED_COPPER_DOOR = registerBlock("weathered_copper_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MWeatheringDoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.WEATHERED), doorProps.strength(CPR_STR).getCopy()));
        OXIDIZED_COPPER_DOOR = registerBlock("oxidized_copper_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MWeatheringDoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.OXIDIZED), doorProps.strength(CPR_STR).getCopy()));
        WAXED_COPPER_DOOR = registerBlock("waxed_copper_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new DoorBlock(props, COPPER_SET.get()), doorProps.strength(CPR_STR).getCopy()).reusing(modLoc("copper_door")));
        WAXED_EXPOSED_COPPER_DOOR = registerBlock("waxed_exposed_copper_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new DoorBlock(props, COPPER_SET.get()), doorProps.strength(CPR_STR).getCopy()).reusing(modLoc("exposed_copper_door")));
        WAXED_WEATHERED_COPPER_DOOR = registerBlock("waxed_weathered_copper_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new DoorBlock(props, COPPER_SET.get()), doorProps.strength(CPR_STR).getCopy()).reusing(modLoc("weathered_copper_door")));
        WAXED_OXIDIZED_COPPER_DOOR = registerBlock("waxed_oxidized_copper_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new DoorBlock(props, COPPER_SET.get()), doorProps.strength(CPR_STR).getCopy()).reusing(modLoc("oxidized_copper_door")));

            //Copper Trapdoor
        COPPER_TRAPDOOR = registerBlock("copper_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MWeatheringTrapdoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.UNAFFECTED), trapdoorProps.strength(CPR_STR).getCopy()));
        EXPOSED_COPPER_TRAPDOOR = registerBlock("exposed_copper_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MWeatheringTrapdoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.EXPOSED), trapdoorProps.strength(CPR_STR).getCopy()));
        WEATHERED_COPPER_TRAPDOOR = registerBlock("weathered_copper_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MWeatheringTrapdoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.WEATHERED), trapdoorProps.strength(CPR_STR).getCopy()));
        OXIDIZED_COPPER_TRAPDOOR = registerBlock("oxidized_copper_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MWeatheringTrapdoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.OXIDIZED), trapdoorProps.strength(CPR_STR).getCopy()));
        WAXED_COPPER_TRAPDOOR = registerBlock("waxed_copper_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new TrapDoorBlock(props, COPPER_SET.get()), trapdoorProps.strength(CPR_STR).getCopy()).reusing(modLoc("copper_trapdoor")));
        WAXED_EXPOSED_COPPER_TRAPDOOR = registerBlock("waxed_exposed_copper_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new TrapDoorBlock(props, COPPER_SET.get()), trapdoorProps.strength(CPR_STR).getCopy()).reusing(modLoc("exposed_copper_trapdoor")));
        WAXED_WEATHERED_COPPER_TRAPDOOR = registerBlock("waxed_weathered_copper_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new TrapDoorBlock(props, COPPER_SET.get()), trapdoorProps.strength(CPR_STR).getCopy()).reusing(modLoc("weathered_copper_trapdoor")));
        WAXED_OXIDIZED_COPPER_TRAPDOOR = registerBlock("waxed_oxidized_copper_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new TrapDoorBlock(props, COPPER_SET.get()), trapdoorProps.strength(CPR_STR).getCopy()).reusing(modLoc("oxidized_copper_trapdoor")));

            //Soul lantern
        COPPER_SOUL_LANTERN = registerBlock("copper_soul_lantern", MBlock.normal(MDL_THICK_LANTERN, soulLanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.UNAFFECTED, props.lightLevel((state) -> soulLL)), lanternProps.strength(CPR_LNT).getCopy()));
        EXPOSED_COPPER_SOUL_LANTERN = registerBlock("exposed_copper_soul_lantern", MBlock.normal(MDL_THICK_LANTERN, soulLanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.EXPOSED, props.lightLevel((state) -> soulLL)), lanternProps.strength(CPR_LNT).getCopy()));
        WEATHERED_COPPER_SOUL_LANTERN = registerBlock("weathered_copper_soul_lantern", MBlock.normal(MDL_THICK_LANTERN, soulLanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.WEATHERED, props.lightLevel((state) -> soulLL)), lanternProps.strength(CPR_LNT).getCopy()));
        OXIDIZED_COPPER_SOUL_LANTERN = registerBlock("oxidized_copper_soul_lantern", MBlock.normal(MDL_THICK_LANTERN, soulLanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.OXIDIZED, props.lightLevel((state) -> soulLL)), lanternProps.strength(CPR_LNT).getCopy()));
        WAXED_COPPER_SOUL_LANTERN = registerBlock("waxed_copper_soul_lantern", MBlock.normal(MDL_THICK_LANTERN, soulLanternTags, props -> new LanternBlock(props.lightLevel((state) -> soulLL)), lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("copper_soul_lantern")));
        WAXED_EXPOSED_COPPER_SOUL_LANTERN = registerBlock("waxed_exposed_copper_soul_lantern", MBlock.normal(MDL_THICK_LANTERN, soulLanternTags, props -> new LanternBlock(props.lightLevel((state) -> soulLL)), lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("exposed_copper_soul_lantern")));
        WAXED_WEATHERED_COPPER_SOUL_LANTERN = registerBlock("waxed_weathered_copper_soul_lantern", MBlock.normal(MDL_THICK_LANTERN, soulLanternTags, props -> new LanternBlock(props.lightLevel((state) -> soulLL)), lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("weathered_copper_soul_lantern")));
        WAXED_OXIDIZED_COPPER_SOUL_LANTERN = registerBlock("waxed_oxidized_copper_soul_lantern", MBlock.normal(MDL_THICK_LANTERN, soulLanternTags, props -> new LanternBlock(props.lightLevel((state) -> soulLL)), lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("oxidized_copper_soul_lantern")));

            //Colored lantern
        VERIDIAN_LANTERN = registerBlock("veridian_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.UNAFFECTED, props), lanternProps.strength(CPR_LNT).getCopy()));
        EXPOSED_VERIDIAN_LANTERN = registerBlock("exposed_veridian_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.EXPOSED, props), lanternProps.strength(CPR_LNT).getCopy()));
        WEATHERED_VERIDIAN_LANTERN = registerBlock("weathered_veridian_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.WEATHERED, props), lanternProps.strength(CPR_LNT).getCopy()));
        OXIDIZED_VERIDIAN_LANTERN = registerBlock("oxidized_veridian_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, props -> new MWeatheringLanternBlock(WeatheringCopper.WeatherState.OXIDIZED, props), lanternProps.strength(CPR_LNT).getCopy()));
        WAXED_VERIDIAN_LANTERN = registerBlock("waxed_veridian_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("veridian_lantern")));
        WAXED_EXPOSED_VERIDIAN_LANTERN = registerBlock("waxed_exposed_veridian_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("exposed_veridian_lantern")));
        WAXED_WEATHERED_VERIDIAN_LANTERN = registerBlock("waxed_weathered_veridian_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("weathered_veridian_lantern")));
        WAXED_OXIDIZED_VERIDIAN_LANTERN = registerBlock("waxed_oxidized_veridian_lantern", MBlock.normal(MDL_THICK_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(CPR_LNT).getCopy()).reusing(modLoc("oxidized_veridian_lantern")));

        BRUSHING_COPPER_BLOCK = registerBlock("brushing_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MBrushingBlock(new MBlockSource.I<>(Blocks.COPPER_BLOCK), 4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_copper_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(CPR_GRT).getCopy()).texture(vanLoc("copper_block")));
        BRUSHING_COPPER_SLAB = registerBlock("brushing_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new MBrushingSlab(new MBlockSource.R<>(COPPER_SLAB),4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_copper_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(CPR_GRT).getCopy()));

        COPPER_LADDER = registerBlock("copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, props -> new MWeatheringLadderBlock(props, WeatheringCopper.WeatherState.UNAFFECTED), ladderProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_LADDER = registerBlock("exposed_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, props -> new MWeatheringLadderBlock(props, WeatheringCopper.WeatherState.EXPOSED), ladderProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_LADDER = registerBlock("weathered_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, props -> new MWeatheringLadderBlock(props, WeatheringCopper.WeatherState.WEATHERED), ladderProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_LADDER = registerBlock("oxidized_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, props -> new MWeatheringLadderBlock(props, WeatheringCopper.WeatherState.OXIDIZED), ladderProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_LADDER = registerBlock("waxed_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, LadderBlock::new, ladderProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_ladder")));
        WAXED_EXPOSED_COPPER_LADDER = registerBlock("waxed_exposed_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, LadderBlock::new, ladderProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_ladder")));
        WAXED_WEATHERED_COPPER_LADDER = registerBlock("waxed_weathered_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, LadderBlock::new, ladderProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_ladder")));
        WAXED_OXIDIZED_COPPER_LADDER = registerBlock("waxed_oxidized_copper_ladder", MBlock.normal(MDL_LADDER, copperLadderTags, LadderBlock::new, ladderProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_ladder")));

        BRUSHED_COPPER_BLOCK = registerBlock("brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.UNAFFECTED, props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        EXPOSED_BRUSHED_COPPER_BLOCK = registerBlock("exposed_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.EXPOSED, props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        WEATHERED_BRUSHED_COPPER_BLOCK = registerBlock("weathered_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        WEATHERED_OXIDIZED_COPPER_BLOCK = registerBlock("oxidized_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.OXIDIZED, props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        WAXED_BRUSHED_COPPER_BLOCK = registerBlock("waxed_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new Block(props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()).reusing(modLoc("brushed_copper_block")));
        WAXED_EXPOSED_BRUSHED_COPPER_BLOCK = registerBlock("waxed_exposed_brushed_copper_block", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new Block(props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()).reusing(modLoc("exposed_brushed_copper_block")));
        WAXED_WEATHERED_BRUSHED_COPPER_BLOCK = registerBlock("waxed_weathered_brushed_copper_block", MBlock.normal( MDL_CUBE, basicCopperTags, props -> new Block(props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()).reusing(modLoc("weathered_brushed_copper_block")));
        WAXED_WEATHERED_OXIDIZED_COPPER_BLOCK = registerBlock("waxed_oxidized_brushed_copper_block", MBlock.normal( MDL_CUBE, basicCopperTags, props -> new Block(props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()).reusing(modLoc("oxidized_brushed_copper_block")));

        BRUSHED_COPPER_SLAB = registerBlock("brushed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.UNAFFECTED, props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        EXPOSED_BRUSHED_COPPER_SLAB = registerBlock("exposed_brushed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.EXPOSED, props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        WEATHERED_BRUSHED_COPPER_SLAB = registerBlock("weathered_brushed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.WEATHERED, props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        WEATHERED_OXIDIZED_COPPER_SLAB = registerBlock("oxidized_brushed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.OXIDIZED, props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        WAXED_BRUSHED_COPPER_SLAB = registerBlock("waxed_brushed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new SlabBlock(props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()).reusing(modLoc("brushed_copper_slab")));
        WAXED_EXPOSED_BRUSHED_COPPER_SLAB = registerBlock("waxed_exposed_brushed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new SlabBlock(props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()).reusing(modLoc("exposed_brushed_copper_slab")));
        WAXED_WEATHERED_BRUSHED_COPPER_SLAB = registerBlock("waxed_weathered_brushed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new SlabBlock(props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()).reusing(modLoc("weathered_brushed_copper_slab")));
        WAXED_WEATHERED_OXIDIZED_COPPER_SLAB = registerBlock("waxed_oxidized_brushed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new SlabBlock(props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(CPR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()).reusing(modLoc("oxidized_brushed_copper_slab")));

        COPPER_MESH = registerBlock("copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.UNAFFECTED, props), meshProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_MESH = registerBlock("exposed_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.EXPOSED, props), meshProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_MESH = registerBlock("weathered_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.WEATHERED, props), meshProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_MESH = registerBlock("oxidized_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.OXIDIZED, props), meshProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_MESH = registerBlock("waxed_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, IronBarsBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_mesh")));
        WAXED_EXPOSED_COPPER_MESH = registerBlock("waxed_exposed_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, IronBarsBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_mesh")));
        WAXED_WEATHERED_COPPER_MESH = registerBlock("waxed_weathered_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, IronBarsBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_mesh")));
        WAXED_OXIDIZED_COPPER_MESH = registerBlock("waxed_oxidized_copper_mesh", MBlock.normal(MDL_MESH, basicCopperTags, IronBarsBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_mesh")));

        //Grate
        COPPER_GRATE = registerBlock("copper_grate", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringGrate(props, WeatheringCopper.WeatherState.UNAFFECTED), grateProps.strength(CPR_STR).getCopy()));
        EXPOSED_COPPER_GRATE = registerBlock("exposed_copper_grate", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringGrate(props, WeatheringCopper.WeatherState.EXPOSED), grateProps.strength(CPR_STR).getCopy()));
        WEATHERED_COPPER_GRATE = registerBlock("weathered_copper_grate", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringGrate(props, WeatheringCopper.WeatherState.WEATHERED), grateProps.strength(CPR_STR).getCopy()));
        OXIDIZED_COPPER_GRATE = registerBlock("oxidized_copper_grate", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringGrate(props, WeatheringCopper.WeatherState.OXIDIZED), grateProps.strength(CPR_STR).getCopy()));
        WAXED_COPPER_GRATE = registerBlock("waxed_copper_grate", MBlock.normal(MDL_CUBE, basicCopperTags, MGrateBlock::new, grateProps.strength(CPR_STR).getCopy()).reusing(modLoc("copper_grate")));
        WAXED_EXPOSED_COPPER_GRATE = registerBlock("waxed_exposed_copper_grate", MBlock.normal(MDL_CUBE, basicCopperTags, MGrateBlock::new, grateProps.strength(CPR_STR).getCopy()).reusing(modLoc("exposed_copper_grate")));
        WAXED_WEATHERED_COPPER_GRATE = registerBlock("waxed_weathered_copper_grate", MBlock.normal(MDL_CUBE, basicCopperTags, MGrateBlock::new, grateProps.strength(CPR_STR).getCopy()).reusing(modLoc("weathered_copper_grate")));
        WAXED_OXIDIZED_COPPER_GRATE = registerBlock("waxed_oxidized_copper_grate", MBlock.normal(MDL_CUBE, basicCopperTags, MGrateBlock::new, grateProps.strength(CPR_STR).getCopy()).reusing(modLoc("oxidized_copper_grate")));

        COPPER_GRATE_SLAB = registerBlock("copper_grate_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringGrateSlabBlock(props, WeatheringCopper.WeatherState.UNAFFECTED), grateProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_GRATE_SLAB = registerBlock("exposed_copper_grate_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringGrateSlabBlock(props, WeatheringCopper.WeatherState.EXPOSED), grateProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_GRATE_SLAB = registerBlock("weathered_copper_grate_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringGrateSlabBlock(props, WeatheringCopper.WeatherState.WEATHERED), grateProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_GRATE_SLAB = registerBlock("oxidized_copper_grate_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringGrateSlabBlock(props, WeatheringCopper.WeatherState.OXIDIZED), grateProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_GRATE_SLAB = registerBlock("waxed_copper_grate_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MGrateSlabBlock::new, grateProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_grate_slab")));
        WAXED_EXPOSED_COPPER_GRATE_SLAB = registerBlock("waxed_exposed_copper_grate_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MGrateSlabBlock::new, grateProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_grate_slab")));
        WAXED_WEATHERED_COPPER_GRATE_SLAB = registerBlock("waxed_weathered_copper_grate_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MGrateSlabBlock::new, grateProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_grate_slab")));
        WAXED_OXIDIZED_COPPER_GRATE_SLAB = registerBlock("waxed_oxidized_copper_grate_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MGrateSlabBlock::new, grateProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_grate_slab")));

        COPPER_MESH_FENCE = registerBlock("copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, props -> new MWeatheringMeshFenceBlock(props, WeatheringCopper.WeatherState.UNAFFECTED), meshProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_MESH_FENCE = registerBlock("exposed_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, props -> new MWeatheringMeshFenceBlock(props, WeatheringCopper.WeatherState.EXPOSED), meshProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_MESH_FENCE = registerBlock("weathered_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, props -> new MWeatheringMeshFenceBlock(props, WeatheringCopper.WeatherState.WEATHERED), meshProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_MESH_FENCE = registerBlock("oxidized_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, props -> new MWeatheringMeshFenceBlock(props, WeatheringCopper.WeatherState.OXIDIZED), meshProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_MESH_FENCE = registerBlock("waxed_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, MMeshFenceBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_mesh_fence")));
        WAXED_EXPOSED_COPPER_MESH_FENCE = registerBlock("waxed_exposed_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, MMeshFenceBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_mesh_fence")));
        WAXED_WEATHERED_COPPER_MESH_FENCE = registerBlock("waxed_weathered_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, MMeshFenceBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_mesh_fence")));
        WAXED_OXIDIZED_COPPER_MESH_FENCE = registerBlock("waxed_oxidized_copper_mesh_fence", MBlock.normal(MDL_MESH_FENCE, copperWallTags, MMeshFenceBlock::new, meshProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_mesh_fence")));

        COPPER_MESH_GATE = registerBlock("copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MWeatheringMeshGate(WeatheringCopper.WeatherState.UNAFFECTED, COPPER_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_MESH_GATE = registerBlock("exposed_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MWeatheringMeshGate(WeatheringCopper.WeatherState.EXPOSED, COPPER_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_MESH_GATE = registerBlock("weathered_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MWeatheringMeshGate(WeatheringCopper.WeatherState.WEATHERED, COPPER_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_MESH_GATE = registerBlock("oxidized_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MWeatheringMeshGate(WeatheringCopper.WeatherState.OXIDIZED, COPPER_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_MESH_GATE = registerBlock("waxed_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MMeshGate(COPPER_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_mesh_gate")));
        WAXED_EXPOSED_COPPER_MESH_GATE = registerBlock("waxed_exposed_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MMeshGate(COPPER_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_mesh_gate")));
        WAXED_WEATHERED_COPPER_MESH_GATE = registerBlock("waxed_weathered_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MMeshGate(COPPER_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_mesh_gate")));
        WAXED_OXIDIZED_COPPER_MESH_GATE = registerBlock("waxed_oxidized_copper_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicCopperTags, props -> new MMeshGate(COPPER_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_mesh_gate")));

        COPPER_MESH_TRAPDOOR = registerBlock("copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MWeatheringMeshTrapdoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.UNAFFECTED), meshProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_MESH_TRAPDOOR = registerBlock("exposed_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MWeatheringMeshTrapdoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.EXPOSED), trapdoorProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_MESH_TRAPDOOR = registerBlock("weathered_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MWeatheringMeshTrapdoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.WEATHERED), trapdoorProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_MESH_TRAPDOOR = registerBlock("oxidized_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MWeatheringMeshTrapdoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.OXIDIZED), trapdoorProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_MESH_TRAPDOOR = registerBlock("waxed_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MMeshTrapdoor(COPPER_SET.get(), props), trapdoorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_mesh_trapdoor")));
        WAXED_EXPOSED_COPPER_MESH_TRAPDOOR = registerBlock("waxed_exposed_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MMeshTrapdoor(COPPER_SET.get(), props), trapdoorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_mesh_trapdoor")));
        WAXED_WEATHERED_COPPER_MESH_TRAPDOOR = registerBlock("waxed_weathered_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MMeshTrapdoor(COPPER_SET.get(), props), trapdoorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_mesh_trapdoor")));
        WAXED_OXIDIZED_COPPER_MESH_TRAPDOOR = registerBlock("waxed_oxidized_copper_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicCopperTags, props -> new MMeshTrapdoor(COPPER_SET.get(), props), trapdoorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_mesh_trapdoor")));

        COPPER_MESH_DOOR = registerBlock("copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MWeatheringMeshDoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.UNAFFECTED), doorProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_MESH_DOOR = registerBlock("exposed_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MWeatheringMeshDoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.EXPOSED), doorProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_MESH_DOOR = registerBlock("weathered_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MWeatheringMeshDoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.WEATHERED), doorProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_MESH_DOOR = registerBlock("oxidized_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MWeatheringMeshDoor(COPPER_SET.get(), props, WeatheringCopper.WeatherState.OXIDIZED), doorProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_MESH_DOOR = registerBlock("waxed_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MMeshDoor(COPPER_SET.get(), props), doorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_mesh_door")));
        WAXED_EXPOSED_COPPER_MESH_DOOR = registerBlock("waxed_exposed_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MMeshDoor(COPPER_SET.get(), props), doorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_mesh_door")));
        WAXED_WEATHERED_COPPER_MESH_DOOR = registerBlock("waxed_weathered_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MMeshDoor(COPPER_SET.get(), props), doorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_mesh_door")));
        WAXED_OXIDIZED_COPPER_MESH_DOOR = registerBlock("waxed_oxidized_copper_mesh_door", MBlock.normal(MDL_DOOR, basicCopperTags, props -> new MMeshDoor(COPPER_SET.get(), props), doorProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_mesh_door")));

        COPPER_SLAB = registerBlock("copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.UNAFFECTED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_SLAB = registerBlock("exposed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.EXPOSED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_SLAB = registerBlock("weathered_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.WEATHERED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_SLAB = registerBlock("oxidized_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, props -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.OXIDIZED, props), stairSlabProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_SLAB = registerBlock("waxed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_slab")));
        WAXED_EXPOSED_COPPER_SLAB = registerBlock("waxed_exposed_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_slab")));
        WAXED_WEATHERED_COPPER_SLAB = registerBlock("waxed_weathered_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_slab")));
        WAXED_OXIDIZED_COPPER_SLAB = registerBlock("waxed_oxidized_copper_slab", MBlock.normal(MDL_SLAB, copperSlabTags, SlabBlock::new, stairSlabProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_slab")));

        VERIDIAN_CAMPFIRE = registerBlock("veridian_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, modLoc("veridian_ember"), props), campfireProps.getCopy()));
        VERIDIAN_JACK_O_LANTERN = registerBlock("veridian_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));

        COPPER_LAMP = registerBlock("copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, props -> new MWeatheringLampBlock(props, WeatheringCopper.WeatherState.UNAFFECTED), lampProps.strength(CPR_LNT).getCopy()));
        EXPOSED_COPPER_LAMP = registerBlock("exposed_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, props -> new MWeatheringLampBlock(props, WeatheringCopper.WeatherState.EXPOSED), lampProps.strength(CPR_LNT).getCopy()));
        WEATHERED_COPPER_LAMP = registerBlock("weathered_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, props -> new MWeatheringLampBlock(props, WeatheringCopper.WeatherState.WEATHERED), lampProps.strength(CPR_LNT).getCopy()));
        OXIDIZED_COPPER_LAMP = registerBlock("oxidized_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, props -> new MWeatheringLampBlock(props, WeatheringCopper.WeatherState.OXIDIZED), lampProps.strength(CPR_LNT).getCopy()));
        WAXED_COPPER_LAMP = registerBlock("waxed_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, RedstoneLampBlock::new, lampProps.strength(CPR_LNT).getCopy()).reusing(modLoc("copper_lamp")));
        WAXED_EXPOSED_COPPER_LAMP = registerBlock("waxed_exposed_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, RedstoneLampBlock::new, lampProps.strength(CPR_LNT).getCopy()).reusing(modLoc("exposed_copper_lamp")));
        WAXED_WEATHERED_COPPER_LAMP = registerBlock("waxed_weathered_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, RedstoneLampBlock::new, lampProps.strength(CPR_LNT).getCopy()).reusing(modLoc("weathered_copper_lamp")));
        WAXED_OXIDIZED_COPPER_LAMP = registerBlock("waxed_oxidized_copper_lamp", MBlock.normal(MDL_LAMP, basicCopperTags, RedstoneLampBlock::new, lampProps.strength(CPR_LNT).getCopy()).reusing(modLoc("oxidized_copper_lamp")));

        COPPER_BUTTON = registerBlock("copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new MWeatheringButtonBlock(COPPER_SET.get(), 20, props, WeatheringCopper.WeatherState.UNAFFECTED), buttonProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_BUTTON = registerBlock("exposed_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new MWeatheringButtonBlock(COPPER_SET.get(), 20, props, WeatheringCopper.WeatherState.EXPOSED), buttonProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_BUTTON = registerBlock("weathered_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new MWeatheringButtonBlock(COPPER_SET.get(), 20, props, WeatheringCopper.WeatherState.WEATHERED), buttonProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_BUTTON = registerBlock("oxidized_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new MWeatheringButtonBlock(COPPER_SET.get(), 20, props, WeatheringCopper.WeatherState.OXIDIZED), buttonProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_BUTTON = registerBlock("waxed_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new ButtonBlock(props, COPPER_SET.get(), 20, false), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_button")));
        WAXED_EXPOSED_COPPER_BUTTON = registerBlock("waxed_exposed_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new ButtonBlock(props, COPPER_SET.get(), 20, false), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_button")));
        WAXED_WEATHERED_COPPER_BUTTON = registerBlock("waxed_weathered_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new ButtonBlock(props, COPPER_SET.get(), 20, false), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_button")));
        WAXED_OXIDIZED_COPPER_BUTTON = registerBlock("waxed_oxidized_copper_button", MBlock.normal(MDL_BUTTON, basicCopperTags, props -> new ButtonBlock(props, COPPER_SET.get(), 20, false), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_button")));

        COPPER_PRESSURE_PLATE = registerBlock("copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new MWeatheringPressurePlateBlock(COPPER_SET.get(), props, WeatheringCopper.WeatherState.UNAFFECTED), buttonProps.strength(CPR_GRT).getCopy()));
        EXPOSED_COPPER_PRESSURE_PLATE = registerBlock("exposed_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new MWeatheringPressurePlateBlock(COPPER_SET.get(), props, WeatheringCopper.WeatherState.EXPOSED), buttonProps.strength(CPR_GRT).getCopy()));
        WEATHERED_COPPER_PRESSURE_PLATE = registerBlock("weathered_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new MWeatheringPressurePlateBlock(COPPER_SET.get(), props, WeatheringCopper.WeatherState.WEATHERED), buttonProps.strength(CPR_GRT).getCopy()));
        OXIDIZED_COPPER_PRESSURE_PLATE = registerBlock("oxidized_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new MWeatheringPressurePlateBlock(COPPER_SET.get(), props, WeatheringCopper.WeatherState.OXIDIZED), buttonProps.strength(CPR_GRT).getCopy()));
        WAXED_COPPER_PRESSURE_PLATE = registerBlock("waxed_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS, props, COPPER_SET.get()), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("copper_pressure_plate")));
        WAXED_EXPOSED_COPPER_PRESSURE_PLATE = registerBlock("waxed_exposed_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS, props, COPPER_SET.get()), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("exposed_copper_pressure_plate")));
        WAXED_WEATHERED_COPPER_PRESSURE_PLATE = registerBlock("waxed_weathered_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS, props, COPPER_SET.get()), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("weathered_copper_pressure_plate")));
        WAXED_OXIDIZED_COPPER_PRESSURE_PLATE = registerBlock("waxed_oxidized_copper_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicCopperTags, props -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS, props, COPPER_SET.get()), buttonProps.strength(CPR_GRT).getCopy()).reusing(modLoc("oxidized_copper_pressure_plate")));
        
        COPPER_GLASS = registerBlock("copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringGlass(props, WeatheringCopper.WeatherState.UNAFFECTED), glassProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_GLASS = registerBlock("exposed_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringGlass(props, WeatheringCopper.WeatherState.EXPOSED), glassProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_GLASS = registerBlock("weathered_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringGlass(props, WeatheringCopper.WeatherState.WEATHERED), glassProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_GLASS = registerBlock("oxidized_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, props -> new MWeatheringGlass(props, WeatheringCopper.WeatherState.OXIDIZED), glassProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_GLASS = registerBlock("waxed_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, GlassBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_glass")));
        WAXED_EXPOSED_COPPER_GLASS = registerBlock("waxed_exposed_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, GlassBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_glass")));
        WAXED_WEATHERED_COPPER_GLASS = registerBlock("waxed_weathered_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, GlassBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_glass")));
        WAXED_OXIDIZED_COPPER_GLASS = registerBlock("waxed_oxidized_copper_glass", MBlock.normal(MDL_CUBE, basicCopperTags, GlassBlock::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_glass")));

        COPPER_GLASS_SLAB = registerBlock("copper_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringGlassSlab(props, WeatheringCopper.WeatherState.UNAFFECTED), glassProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_GLASS_SLAB = registerBlock("exposed_copper_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringGlassSlab(props, WeatheringCopper.WeatherState.EXPOSED), glassProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_GLASS_SLAB = registerBlock("weathered_copper_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringGlassSlab(props, WeatheringCopper.WeatherState.WEATHERED), glassProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_GLASS_SLAB = registerBlock("oxidized_copper_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringGlassSlab(props, WeatheringCopper.WeatherState.OXIDIZED), glassProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_GLASS_SLAB = registerBlock("waxed_copper_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MGlassSlab::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_glass_slab")));
        WAXED_EXPOSED_COPPER_GLASS_SLAB = registerBlock("waxed_exposed_copper_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MGlassSlab::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_glass_slab")));
        WAXED_WEATHERED_COPPER_GLASS_SLAB = registerBlock("waxed_weathered_copper_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MGlassSlab::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_glass_slab")));
        WAXED_OXIDIZED_COPPER_GLASS_SLAB = registerBlock("waxed_oxidized_copper_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MGlassSlab::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_glass_slab")));
        
        COPPER_GLASS_PANE = registerBlock("copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.UNAFFECTED, props), glassProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_GLASS_PANE = registerBlock("exposed_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.EXPOSED, props), glassProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_GLASS_PANE = registerBlock("weathered_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.WEATHERED, props), glassProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_GLASS_PANE = registerBlock("oxidized_copper_glass_pane", MBlock.normal(MDL_PANE, basicCopperTags, props -> new MWeatheringBars(WeatheringCopper.WeatherState.OXIDIZED, props), glassProps.strength(CPR_MSH).getCopy()));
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

        COPPER_TINTED_GLASS_SLAB = registerBlock("copper_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringTintedGlassSlab(props, WeatheringCopper.WeatherState.UNAFFECTED), glassProps.strength(CPR_MSH).getCopy()));
        EXPOSED_COPPER_TINTED_GLASS_SLAB = registerBlock("exposed_copper_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringTintedGlassSlab(props, WeatheringCopper.WeatherState.EXPOSED), glassProps.strength(CPR_MSH).getCopy()));
        WEATHERED_COPPER_TINTED_GLASS_SLAB = registerBlock("weathered_copper_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringTintedGlassSlab(props, WeatheringCopper.WeatherState.WEATHERED), glassProps.strength(CPR_MSH).getCopy()));
        OXIDIZED_COPPER_TINTED_GLASS_SLAB = registerBlock("oxidized_copper_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, props -> new MWeatheringTintedGlassSlab(props, WeatheringCopper.WeatherState.OXIDIZED), glassProps.strength(CPR_MSH).getCopy()));
        WAXED_COPPER_TINTED_GLASS_SLAB = registerBlock("waxed_copper_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MTintedGlassSlab::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("copper_tinted_glass_slab")));
        WAXED_EXPOSED_COPPER_TINTED_GLASS_SLAB = registerBlock("waxed_exposed_copper_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MTintedGlassSlab::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("exposed_copper_tinted_glass_slab")));
        WAXED_WEATHERED_COPPER_TINTED_GLASS_SLAB = registerBlock("waxed_weathered_copper_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MTintedGlassSlab::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("weathered_copper_tinted_glass_slab")));
        WAXED_OXIDIZED_COPPER_TINTED_GLASS_SLAB = registerBlock("waxed_oxidized_copper_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, copperSlabTags, MTintedGlassSlab::new, glassProps.strength(CPR_MSH).getCopy()).reusing(modLoc("oxidized_copper_tinted_glass_slab")));

        //Iron
        IRON_PLATED_BLOCK = registerBlock("iron_plated_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        IRON_SLAB = registerBlock("iron_slab", MBlock.normal(MDL_SLAB, ironSlabTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        BRUSHING_IRON_BLOCK = registerBlock("brushing_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, props -> new MBrushingBlock(new MBlockSource.R<>(IRON_PLATED_BLOCK),4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_iron_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(IRN_GRT).getCopy()).texture(modLoc("iron_plated_block")));
        BRUSHING_IRON_SLAB = registerBlock("brushing_iron_slab", MBlock.normal(MDL_SLAB, ironSlabTags, props -> new MBrushingSlab(new MBlockSource.R<>(IRON_SLAB),4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_iron_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(IRN_GRT).getCopy()));

        BRUSHED_IRON_BLOCK = registerBlock("brushed_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, props -> new Block(props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(IRN_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        BRUSHED_IRON_SLAB = registerBlock("brushed_iron_slab", MBlock.normal(MDL_SLAB, ironSlabTags, props -> new SlabBlock(props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(IRN_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        CUT_IRON_BLOCK = registerBlock("cut_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        CUT_IRON_STAIRS = registerBlock("cut_iron_stairs", MBlock.normal(MDL_STAIRS, basicIronTags, props -> new StairBlock(Blocks.IRON_BLOCK.defaultBlockState(), props), stairSlabProps.strength(IRN_GRT).getCopy()));
        CUT_IRON_SLAB = registerBlock("cut_iron_slab", MBlock.normal(MDL_SLAB, ironSlabTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        CHISELED_IRON_BLOCK = registerBlock("chiseled_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        IRON_LADDER = registerBlock("iron_ladder", MBlock.normal(MDL_LADDER, ironLadderTags, LadderBlock::new, ladderProps.strength(IRN_MSH).getCopy()));
        IRON_MESH = registerBlock("iron_mesh", MBlock.normal(MDL_MESH, basicIronTags, IronBarsBlock::new, meshProps.strength(IRN_MSH).getCopy()));
        IRON_MESH_FENCE = registerBlock("iron_mesh_fence", MBlock.normal(MDL_MESH_FENCE, ironWallTags, MMeshFenceBlock::new, meshProps.strength(IRN_MSH).getCopy()));
        IRON_MESH_GATE = registerBlock("iron_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicIronTags, props -> new MMeshGate(IRON_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()));
        IRON_MESH_DOOR = registerBlock("iron_mesh_door", MBlock.normal(MDL_DOOR, basicIronTags, props -> new MMeshDoor(IRON_SET.get(), props), doorProps.strength(IRN_STR).getCopy()));
        IRON_MESH_TRAPDOOR = registerBlock("iron_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicIronTags, props -> new MMeshTrapdoor(IRON_SET.get(), props), trapdoorProps.strength(IRN_GRT).getCopy()));
        IRON_GRATE = registerBlock("iron_grate", MBlock.normal(MDL_CUBE, basicIronTags, MGrateBlock::new, grateProps.strength(IRN_GRT).getCopy()));
        IRON_GRATE_SLAB = registerBlock("iron_grate_slab", MBlock.normal(MDL_GRATE_SLAB, ironSlabTags, MGrateSlabBlock::new, grateProps.strength(IRN_GRT).getCopy()));
        IRON_LAMP = registerBlock("iron_lamp", MBlock.normal(MDL_LAMP, basicIronTags, RedstoneLampBlock::new, lampProps.strength(IRN_LNT).getCopy()));
        IRON_GLASS = registerBlock("iron_glass", MBlock.normal(MDL_CUBE, basicIronTags, GlassBlock::new, glassProps.strength(IRN_MSH).getCopy()));
        IRON_GLASS_SLAB = registerBlock("iron_glass_slab", MBlock.normal(MDL_GRATE_SLAB, ironSlabTags, MGlassSlab::new, glassProps.strength(IRN_MSH).getCopy()));
        IRON_GLASS_PANE = registerBlock("iron_glass_pane", MBlock.normal(MDL_PANE, basicIronTags, IronBarsBlock::new, glassProps.strength(IRN_MSH).getCopy()));
        IRON_TINTED_GLASS = registerBlock("iron_tinted_glass", MBlock.normal(MDL_CUBE, basicIronTags, TintedGlassBlock::new, glassProps.strength(IRN_GRT).getCopy()));
        IRON_TINTED_GLASS_SLAB = registerBlock("iron_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, ironSlabTags, MTintedGlassSlab::new, glassProps.strength(IRN_MSH).getCopy()));

        IRON_BUTTON = registerBlock("iron_button", MBlock.normal(MDL_BUTTON, basicIronTags, props -> new ButtonBlock( props, IRON_SET.get(),20, false), buttonProps.strength(IRN_GRT).getCopy()));
        IRON_PRESSURE_PLATE = registerBlock("iron_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicIronTags, props -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS, props,  IRON_SET.get()), buttonProps.strength(IRN_GRT).getCopy()));

        FERROUS_TORCH = registerBlock("ferrous_torch", MBlock.normalNoTags(MDL_TORCH, props -> new MTorchBlock(modLoc("ferrous_flame"), props), torchProps.getCopy()));
        FERROUS_WALL_TORCH = registerBlock("ferrous_wall_torch", MBlock.normalNoTags(MDL_WALL_TORCH, props -> new MWallTorchBlock(modLoc("ferrous_flame"), props), torchProps.getCopy()).texture(modLoc("ferrous_torch")));
        FERROUS_CAMPFIRE = registerBlock("ferrous_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, modLoc("ferrous_ember"), props), campfireProps.getCopy()));
        FERROUS_JACK_O_LANTERN = registerBlock("ferrous_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));
        FERROUS_LANTERN = registerBlock("ferrous_lantern", MBlock.normal(MDL_VANILLA_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(IRN_LNT).getCopy()));

        //Blue Iron
        BLUE_IRON_CHAIN = registerBlock("blue_iron_chain", MBlock.normal(MDL_VANILLA_CHAIN, ironChainTags, ChainBlock::new, chainProps.strength(IRN_MSH).getCopy()).texture(vanLoc("chain")));
        BLUE_IRON_LANTERN = registerBlock("blue_iron_lantern", MBlock.normal(MDL_VANILLA_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(IRN_LNT).getCopy()).texture(vanLoc("lantern")));
        BLUE_IRON_SOUL_LANTERN = registerBlock("blue_iron_soul_lantern", MBlock.normal(MDL_VANILLA_LANTERN, soulLanternTags, LanternBlock::new, lanternProps.strength(IRN_LNT).getCopy()).texture(vanLoc("soul_lantern")));
        BLUE_IRON_BARS = registerBlock("blue_iron_bars", MBlock.normal(MDL_BARS, ironBarsTags, IronBarsBlock::new, barsProps.strength(IRN_STR).getCopy()));
        BLUE_IRON_BLOCK = registerBlock("blue_iron_block",  MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_PLATED_BLOCK = registerBlock("blue_iron_plated_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_SLAB = registerBlock("blue_iron_slab", MBlock.normal(MDL_SLAB, ironSlabTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        BRUSHING_BLUE_IRON_BLOCK = registerBlock("brushing_blue_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, props -> new MBrushingBlock(new MBlockSource.R<>(BLUE_IRON_PLATED_BLOCK),4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_blue_iron_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(IRN_GRT).getCopy()).texture(modLoc("blue_iron_plated_block")));
        BRUSHING_BLUE_IRON_SLAB = registerBlock("brushing_blue_iron_slab", MBlock.normal(MDL_SLAB, ironSlabTags, props -> new MBrushingSlab(new MBlockSource.R<>(BLUE_IRON_SLAB),4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_blue_iron_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(IRN_GRT).getCopy()));
        BRUSHED_BLUE_IRON_BLOCK = registerBlock("brushed_blue_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, props -> new Block(props.pushReaction(PushReaction.PUSH_ONLY)), blockProps.strength(IRN_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        BRUSHED_BLUE_IRON_SLAB = registerBlock("brushed_blue_iron_slab", MBlock.normal(MDL_SLAB, ironSlabTags, props -> new SlabBlock(props.pushReaction(PushReaction.PUSH_ONLY)), stairSlabProps.strength(IRN_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        CUT_BLUE_IRON_BLOCK = registerBlock("cut_blue_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        CUT_BLUE_IRON_STAIRS = registerBlock("cut_blue_iron_stairs", MBlock.normal(MDL_STAIRS, basicIronTags, props -> new StairBlock(Blocks.IRON_BLOCK.defaultBlockState(), props), stairSlabProps.strength(IRN_GRT).getCopy()));
        CUT_BLUE_IRON_SLAB = registerBlock("cut_blue_iron_slab", MBlock.normal(MDL_SLAB, ironSlabTags, SlabBlock::new, stairSlabProps.strength(IRN_GRT).getCopy()));
        CHISELED_BLUE_IRON_BLOCK = registerBlock("chiseled_blue_iron_block", MBlock.normal(MDL_CUBE, basicIronTags, Block::new, blockProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_DOOR = registerBlock("blue_iron_door", MBlock.normal(MDL_DOOR, basicIronTags, props -> new DoorBlock(props, IRON_SET.get()), doorProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_TRAPDOOR = registerBlock("blue_iron_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicIronTags, props -> new TrapDoorBlock(props, IRON_SET.get()), trapdoorProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_LADDER = registerBlock("blue_iron_ladder", MBlock.normal(MDL_LADDER, ironLadderTags, LadderBlock::new, ladderProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_MESH = registerBlock("blue_iron_mesh", MBlock.normal(MDL_MESH, basicIronTags, IronBarsBlock::new, doorProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_MESH_FENCE = registerBlock("blue_iron_mesh_fence", MBlock.normal(MDL_MESH_FENCE, ironWallTags, MMeshFenceBlock::new, meshProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_MESH_GATE = registerBlock("blue_iron_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicIronTags, props -> new MMeshGate(IRON_SET.get(), props), meshProps.strength(CPR_GRT).getCopy()));
        BLUE_IRON_MESH_DOOR = registerBlock("blue_iron_mesh_door", MBlock.normal(MDL_DOOR, basicIronTags, props -> new MMeshDoor(IRON_SET.get(), props), doorProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_MESH_TRAPDOOR = registerBlock("blue_iron_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicIronTags, props -> new MMeshTrapdoor(IRON_SET.get(), props), trapdoorProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_GRATE = registerBlock("blue_iron_grate", MBlock.normal(MDL_CUBE, basicIronTags, MGrateBlock::new, grateProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_GRATE_SLAB = registerBlock("blue_iron_grate_slab", MBlock.normal(MDL_GRATE_SLAB, basicIronTags, MGrateSlabBlock::new, grateProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_LAMP = registerBlock("blue_iron_lamp", MBlock.normal(MDL_LAMP, basicIronTags, RedstoneLampBlock::new, lampProps.strength(IRN_LNT).getCopy()));
        BLUE_IRON_GLASS = registerBlock("blue_iron_glass", MBlock.normal(MDL_CUBE, basicIronTags, GlassBlock::new, glassProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_GLASS_SLAB = registerBlock("blue_iron_glass_slab", MBlock.normal(MDL_GRATE_SLAB, basicIronTags, MGlassSlab::new, glassProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_GLASS_PANE = registerBlock("blue_iron_glass_pane", MBlock.normal(MDL_PANE, basicIronTags, IronBarsBlock::new, glassProps.strength(IRN_MSH).getCopy()));
        BLUE_IRON_TINTED_GLASS = registerBlock("blue_iron_tinted_glass", MBlock.normal(MDL_CUBE, basicIronTags, TintedGlassBlock::new, glassProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_TINTED_GLASS_SLAB = registerBlock("blue_iron_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, basicIronTags, MTintedGlassSlab::new, glassProps.strength(IRN_MSH).getCopy()));

        BLUE_IRON_BUTTON = registerBlock("blue_iron_button", MBlock.normal(MDL_BUTTON, basicIronTags, props -> new ButtonBlock(props, IRON_SET.get(), 20,  false), buttonProps.strength(IRN_GRT).getCopy()));
        BLUE_IRON_PRESSURE_PLATE = registerBlock("blue_iron_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicIronTags, props -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS, props, IRON_SET.get()), buttonProps.strength(IRN_GRT).getCopy()));

        PALE_TORCH = registerBlock("pale_torch", MBlock.normalNoTags(MDL_TORCH, props -> new MTorchBlock(modLoc("pale_flame"), props), torchProps.getCopy()));
        PALE_WALL_TORCH = registerBlock("pale_wall_torch", MBlock.normalNoTags(MDL_WALL_TORCH, props -> new MWallTorchBlock(modLoc("pale_flame"), props), torchProps.getCopy()).texture(modLoc("pale_torch")));
        PALE_CAMPFIRE = registerBlock("pale_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, modLoc("pale_ember"), props), campfireProps.getCopy()));
        PALE_JACK_O_LANTERN = registerBlock("pale_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));
        PALE_LANTERN = registerBlock("pale_lantern", MBlock.normal(MDL_VANILLA_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(IRN_LNT).getCopy()));

        //Gold
        GOLD_CHAIN = registerBlock("gold_chain", MBlock.normal(MDL_VANILLA_CHAIN, goldChainTags,  ChainBlock::new, chainProps.strength(GLD_MSH).getCopy()));
        GOLD_BARS = registerBlock("gold_bars", MBlock.normal(MDL_BARS, goldBarsTags, IronBarsBlock::new, barsProps.strength(GLD_STR).getCopy()));
        GOLD_LANTERN = registerBlock("gold_lantern", MBlock.normal(MDL_ALT_LANTERN, goldLanternTags, LanternBlock::new, lanternProps.strength(GLD_LNT).getCopy()));
        GOLD_SOUL_LANTERN = registerBlock("gold_soul_lantern", MBlock.normal(MDL_ALT_LANTERN, goldSoulLanternTags, props -> new LanternBlock(props.lightLevel(s -> soulLL)), lanternProps.strength(GLD_LNT).getCopy()));
        GOLD_PLATED_BLOCK = registerBlock("gold_plated_block", MBlock.normal(MDL_CUBE, basicGoldTags, Block::new, blockProps.strength(GLD_GRT).getCopy()));
        GOLD_SLAB = registerBlock("gold_slab", MBlock.normal(MDL_SLAB, goldSlabTags, SlabBlock::new, stairSlabProps.strength(GLD_GRT).getCopy()));
        BRUSHING_GOLD_BLOCK = registerBlock("brushing_gold_block", MBlock.normal(MDL_CUBE, basicGoldTags, props -> new MBrushingBlock(new MBlockSource.R<>(GOLD_PLATED_BLOCK),4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_gold_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(GLD_GRT).getCopy()).texture(modLoc("gold_plated_block")));
        BRUSHING_GOLD_SLAB = registerBlock("brushing_gold_slab", MBlock.normal(MDL_SLAB, goldSlabTags, props -> new MBrushingSlab(new MBlockSource.R<>(GOLD_SLAB),4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_gold_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(GLD_GRT).getCopy()));
        BRUSHED_GOLD_BLOCK = registerBlock("brushed_gold_block", MBlock.normal(MDL_CUBE, basicGoldTags, Block::new, blockProps.strength(GLD_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        BRUSHED_GOLD_SLAB = registerBlock("brushed_gold_slab", MBlock.normal(MDL_SLAB, goldSlabTags, SlabBlock::new, stairSlabProps.strength(GLD_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        CUT_GOLD_BLOCK = registerBlock("cut_gold_block", MBlock.normal(MDL_CUBE, basicGoldTags, Block::new, blockProps.strength(GLD_GRT).getCopy()));
        CUT_GOLD_STAIRS = registerBlock("cut_gold_stairs", MBlock.normal(MDL_STAIRS, basicGoldTags, props -> new StairBlock(Blocks.GOLD_BLOCK.defaultBlockState(), props), stairSlabProps.strength(GLD_GRT).getCopy()));
        CUT_GOLD_SLAB = registerBlock("cut_gold_slab", MBlock.normal(MDL_SLAB, goldSlabTags, SlabBlock::new, stairSlabProps.strength(GLD_GRT).getCopy()));
        CHISELED_GOLD_BLOCK = registerBlock("chiseled_gold_block", MBlock.normal(MDL_CUBE, basicGoldTags, Block::new, blockProps.strength(GLD_GRT).getCopy()));
        GOLD_DOOR = registerBlock("gold_door", MBlock.normal(MDL_DOOR, basicGoldTags, props -> new DoorBlock(props, GOLD_SET.get()), doorProps.strength(GLD_STR).pushReaction(PushReaction.BLOCK).getCopy()));
        GOLD_TRAPDOOR = registerBlock("gold_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicGoldTags, props -> new TrapDoorBlock(props, GOLD_SET.get()), trapdoorProps.strength(GLD_GRT).getCopy()));
        GOLD_LADDER = registerBlock("gold_ladder", MBlock.normal(MDL_LADDER, goldLadderTags, LadderBlock::new, ladderProps.strength(GLD_MSH).getCopy()));
        GOLD_MESH = registerBlock("gold_mesh", MBlock.normal(MDL_MESH, basicGoldTags, IronBarsBlock::new, meshProps.strength(GLD_MSH).getCopy()));
        GOLD_MESH_FENCE = registerBlock("gold_mesh_fence", MBlock.normal(MDL_MESH_FENCE, goldWallTags, MMeshFenceBlock::new, meshProps.strength(GLD_MSH).getCopy()));
        GOLD_MESH_GATE = registerBlock("gold_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicGoldTags, props -> new MMeshGate(GOLD_SET.get(), props), trapdoorProps.strength(CPR_GRT).getCopy()));
        GOLD_MESH_TRAPDOOR = registerBlock("gold_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicGoldTags, props -> new MMeshTrapdoor(GOLD_SET.get(), props), trapdoorProps.strength(GLD_GRT).getCopy()));
        GOLD_MESH_DOOR = registerBlock("gold_mesh_door", MBlock.normal(MDL_DOOR, basicGoldTags, props -> new MMeshDoor(GOLD_SET.get(), props), doorProps.strength(GLD_STR).getCopy()));
        GOLD_GRATE = registerBlock("gold_grate", MBlock.normal(MDL_CUBE, basicGoldTags, MGrateBlock::new, grateProps.strength(GLD_GRT).getCopy()));
        GOLD_GRATE_SLAB = registerBlock("gold_grate_slab", MBlock.normal(MDL_GRATE_SLAB, basicGoldTags, MGrateSlabBlock::new, grateProps.strength(GLD_GRT).getCopy()));
        GOLD_LAMP = registerBlock("gold_lamp", MBlock.normal(MDL_LAMP, basicGoldTags, RedstoneLampBlock::new, lampProps.strength(GLD_LNT).getCopy()));
        GOLD_BUTTON = registerBlock("gold_button", MBlock.normal(MDL_BUTTON, basicGoldTags, props -> new ButtonBlock(props, GOLD_SET.get(), 20, false), buttonProps.strength(GLD_GRT).getCopy()));
        GOLD_PRESSURE_PLATE = registerBlock("gold_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicGoldTags, props -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS, props, GOLD_SET.get()), buttonProps.strength(GLD_GRT).getCopy()));

        GOLD_GLASS = registerBlock("gold_glass", MBlock.normal(MDL_CUBE, basicGoldTags, GlassBlock::new, glassProps.strength(GLD_MSH).getCopy()));
        GOLD_GLASS_SLAB = registerBlock("gold_glass_slab", MBlock.normal(MDL_GRATE_SLAB, basicGoldTags, MGlassSlab::new, glassProps.strength(GLD_MSH).getCopy()));
        GOLD_GLASS_PANE = registerBlock("gold_glass_pane", MBlock.normal(MDL_PANE, basicGoldTags, IronBarsBlock::new, glassProps.strength(GLD_MSH).getCopy()));
        GOLD_TINTED_GLASS = registerBlock("gold_tinted_glass", MBlock.normal(MDL_CUBE, basicGoldTags, TintedGlassBlock::new, glassProps.strength(GLD_GRT).getCopy()));
        GOLD_TINTED_GLASS_SLAB = registerBlock("gold_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, basicGoldTags, MTintedGlassSlab::new, glassProps.strength(GLD_MSH).getCopy()));

        AZURE_TORCH = registerBlock("azure_torch", MBlock.normalNoTags(MDL_TORCH, props -> new MTorchBlock(modLoc("azure_flame"), props), torchProps.getCopy()));
        AZURE_WALL_TORCH = registerBlock("azure_wall_torch", MBlock.normalNoTags(MDL_WALL_TORCH, props -> new MWallTorchBlock(modLoc("azure_flame"), props), torchProps.getCopy()).texture(modLoc("azure_torch")));
        AZURE_CAMPFIRE = registerBlock("azure_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, modLoc("azure_ember"), props), campfireProps.getCopy()));
        AZURE_JACK_O_LANTERN = registerBlock("azure_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));
        AZURE_LANTERN = registerBlock("azure_lantern", MBlock.normal(MDL_ALT_LANTERN, goldLanternTags, LanternBlock::new, lanternProps.strength(GLD_LNT).getCopy()));

        //Netherite
        NETHERITE_CHAIN = registerBlock("netherite_chain", MBlock.normal(MDL_VANILLA_CHAIN, netheriteChainTags, ChainBlock::new, chainProps.strength(NTR_MSH).getCopy()));
        NETHERITE_LANTERN = registerBlock("netherite_lantern", MBlock.normal(MDL_ALT_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(NTR_LNT).getCopy()));
        NETHERITE_SOUL_LANTERN = registerBlock("netherite_soul_lantern", MBlock.normal(MDL_ALT_LANTERN, soulLanternTags, props -> new LanternBlock(props.lightLevel(s -> soulLL)), lanternProps.strength(NTR_LNT).getCopy()));
        NETHERITE_BARS = registerBlock("netherite_bars", MBlock.normal(MDL_BARS, netheriteBarsTags, IronBarsBlock::new, barsProps.strength(NTR_STR).getCopy()));
        NETHERITE_PLATED_BLOCK = registerBlock("netherite_plated_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, Block::new, blockProps.strength(NTR_GRT).getCopy()));
        NETHERITE_SLAB = registerBlock("netherite_slab", MBlock.normal(MDL_SLAB, netheriteSlabTags, SlabBlock::new, stairSlabProps.strength(NTR_GRT).getCopy()));
        BRUSHING_NETHERITE_BLOCK = registerBlock("brushing_netherite_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, props -> new MBrushingBlock(new MBlockSource.R<>(NETHERITE_PLATED_BLOCK),4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_netherite_block"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), blockProps.strength(NTR_GRT).getCopy()).texture(modLoc("netherite_plated_block")));
        BRUSHING_NETHERITE_SLAB = registerBlock("brushing_netherite_slab", MBlock.normal(MDL_SLAB, netheriteSlabTags, props -> new MBrushingSlab(new MBlockSource.R<>(NETHERITE_SLAB),4, 3, new ResourceLocation(Metallics.MOD_ID, "brushed_netherite_slab"), SoundEvents.BRUSH_GENERIC, SoundEvents.COPPER_PLACE, props), stairSlabProps.strength(NTR_GRT).getCopy()));
        BRUSHED_NETHERITE_BLOCK = registerBlock("brushed_netherite_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, Block::new, blockProps.strength(NTR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        BRUSHED_NETHERITE_SLAB = registerBlock("brushed_netherite_slab", MBlock.normal(MDL_SLAB, netheriteSlabTags, SlabBlock::new, stairSlabProps.strength(NTR_GRT).pushReaction(PushReaction.PUSH_ONLY).getCopy()));
        CUT_NETHERITE_BLOCK = registerBlock("cut_netherite_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, Block::new, blockProps.strength(NTR_GRT).getCopy()));
        CUT_NETHERITE_STAIRS = registerBlock("cut_netherite_stairs", MBlock.normal(MDL_STAIRS, basicNetheriteTags, props -> new StairBlock(Blocks.NETHERITE_BLOCK.defaultBlockState(), props), stairSlabProps.strength(NTR_GRT).getCopy()));
        CUT_NETHERITE_SLAB = registerBlock("cut_netherite_slab", MBlock.normal(MDL_SLAB, netheriteSlabTags, SlabBlock::new, stairSlabProps.strength(NTR_GRT).getCopy()));
        CHISELED_NETHERITE_BLOCK = registerBlock("chiseled_netherite_block", MBlock.normal(MDL_CUBE, basicNetheriteTags, Block::new, blockProps.strength(NTR_GRT).getCopy()));
        NETHERITE_DOOR = registerBlock("netherite_door", MBlock.normal(MDL_DOOR, basicNetheriteTags, props -> new DoorBlock(props, NETHERITE_SET.get()), doorProps.strength(NTR_GRT).pushReaction(PushReaction.BLOCK).getCopy()));
        NETHERITE_TRAPDOOR = registerBlock("netherite_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicNetheriteTags, props -> new TrapDoorBlock(props, NETHERITE_SET.get()), trapdoorProps.strength(NTR_GRT).getCopy()));
        NETHERITE_LADDER = registerBlock("netherite_ladder", MBlock.normal(MDL_LADDER, netheriteLadderTags, LadderBlock::new, ladderProps.strength(NTR_MSH).getCopy()));
        NETHERITE_MESH = registerBlock("netherite_mesh", MBlock.normal(MDL_MESH, basicNetheriteTags, IronBarsBlock::new, meshProps.strength(NTR_MSH).getCopy()));
        NETHERITE_MESH_FENCE = registerBlock("netherite_mesh_fence", MBlock.normal(MDL_MESH_FENCE, netheriteWallTags, MMeshFenceBlock::new, meshProps.strength(NTR_MSH).getCopy()));
        NETHERITE_MESH_GATE = registerBlock("netherite_mesh_gate", MBlock.normal(MDL_MESH_GATE, basicNetheriteTags, props -> new MMeshGate(NETHERITE_SET.get(), props), trapdoorProps.strength(NTR_GRT).getCopy()));
        NETHERITE_MESH_TRAPDOOR = registerBlock("netherite_mesh_trapdoor", MBlock.normal(MDL_TRAPDOOR, basicNetheriteTags, props -> new MMeshTrapdoor(NETHERITE_SET.get(), props), trapdoorProps.strength(NTR_GRT).getCopy()));
        NETHERITE_MESH_DOOR = registerBlock("netherite_mesh_door", MBlock.normal(MDL_DOOR, basicNetheriteTags, props -> new MMeshDoor(NETHERITE_SET.get(), props), doorProps.strength(NTR_GRT).getCopy()));
        NETHERITE_GRATE = registerBlock("netherite_grate", MBlock.normal(MDL_CUBE, basicNetheriteTags, MGrateBlock::new, grateProps.strength(NTR_GRT).getCopy()));
        NETHERITE_GRATE_SLAB = registerBlock("netherite_grate_slab", MBlock.normal(MDL_GRATE_SLAB, basicNetheriteTags, MGrateSlabBlock::new, grateProps.strength(NTR_GRT).getCopy()));
        NETHERITE_LAMP = registerBlock("netherite_lamp", MBlock.normal(MDL_LAMP, basicNetheriteTags, RedstoneLampBlock::new, lampProps.strength(NTR_LNT).getCopy()));
        NETHERITE_BUTTON = registerBlock("netherite_button", MBlock.normal(MDL_BUTTON, basicNetheriteTags, props -> new ButtonBlock(props, NETHERITE_SET.get(), 20,  false), buttonProps.strength(NTR_GRT).getCopy()));
        NETHERITE_PRESSURE_PLATE = registerBlock("netherite_pressure_plate", MBlock.normal(MDL_PRESSURE_PLATE, basicNetheriteTags, props -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS, props, NETHERITE_SET.get()), buttonProps.strength(NTR_GRT).getCopy()));

        NETHERITE_GLASS = registerBlock("netherite_glass", MBlock.normal(MDL_CUBE, basicNetheriteTags, GlassBlock::new, glassProps.strength(NTR_MSH).getCopy()));
        NETHERITE_GLASS_SLAB = registerBlock("netherite_glass_slab", MBlock.normal(MDL_GRATE_SLAB, basicNetheriteTags, MGlassSlab::new, glassProps.strength(NTR_MSH).getCopy()));
        NETHERITE_GLASS_PANE = registerBlock("netherite_glass_pane", MBlock.normal(MDL_PANE, basicNetheriteTags, IronBarsBlock::new, glassProps.strength(NTR_MSH).getCopy()));
        NETHERITE_TINTED_GLASS = registerBlock("netherite_tinted_glass", MBlock.normal(MDL_CUBE, basicNetheriteTags, TintedGlassBlock::new, glassProps.strength(NTR_GRT).getCopy()));
        NETHERITE_TINTED_GLASS_SLAB = registerBlock("netherite_tinted_glass_slab", MBlock.normal(MDL_GRATE_SLAB, basicNetheriteTags, MTintedGlassSlab::new, glassProps.strength(NTR_MSH).getCopy()));

        INFERNAL_TORCH = registerBlock("infernal_torch", MBlock.normalNoTags(MDL_TORCH, props -> new MTorchBlock(modLoc("infernal_flame"), props), torchProps.getCopy()));
        INFERNAL_WALL_TORCH = registerBlock("infernal_wall_torch", MBlock.normalNoTags(MDL_WALL_TORCH, props -> new MWallTorchBlock(modLoc("infernal_flame"), props), torchProps.getCopy()).texture(modLoc("infernal_torch")));
        INFERNAL_CAMPFIRE = registerBlock("infernal_campfire", MBlock.normal(MDL_CAMPFIRE, campfireTags, props -> new MCampfireBlock(1, modLoc("infernal_ember"), props), campfireProps.getCopy()));
        INFERNAL_JACK_O_LANTERN = registerBlock("infernal_jack_o_lantern", MBlock.normal(MDL_JACK_O_LANTERN, jackOLanternTags, CarvedPumpkinBlock::new, jackOLanternProps.getCopy()));
        INFERNAL_LANTERN = registerBlock("infernal_lantern", MBlock.normal(MDL_ALT_LANTERN, lanternTags, LanternBlock::new, lanternProps.strength(NTR_LNT).getCopy()));

        //Register variants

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
        overrideBlock("chain",     MBlock.vanillaOverride(MDL_VANILLA_CHAIN,   Blocks.CHAIN).texture(modLoc("iron_chain")));

        Metallics.LOGGER.info("Declared {} blocks...", MBlock.BLOCKS.size());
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

        // Everything is registered by now.
        if(MBlock.REGISTERED_BLOCKS.size() != MBlock.BLOCKS.size()) {
            Metallics.LOGGER.warn("Count mismatch! {}/{} blocks registered!", MBlock.REGISTERED_BLOCKS.size(), MBlock.BLOCKS.size());
        } else {
            Metallics.LOGGER.info("Registered {} blocks...", MBlock.REGISTERED_BLOCKS.size());
        }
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

        VERIDIAN_LANTERNS = new WeatheringCopperBlocks(
                VERIDIAN_LANTERN.get(),
                EXPOSED_VERIDIAN_LANTERN.get(),
                WEATHERED_VERIDIAN_LANTERN.get(),
                OXIDIZED_VERIDIAN_LANTERN.get(),
                WAXED_VERIDIAN_LANTERN.get(),
                WAXED_EXPOSED_VERIDIAN_LANTERN.get(),
                WAXED_WEATHERED_VERIDIAN_LANTERN.get(),
                WAXED_OXIDIZED_VERIDIAN_LANTERN.get()
        );

        COPPER_CHAINS = new WeatheringCopperBlocks(
                COPPER_CHAIN.get(),
                EXPOSED_COPPER_CHAIN.get(),
                WEATHERED_COPPER_CHAIN.get(),
                OXIDIZED_COPPER_CHAIN.get(),
                WAXED_COPPER_CHAIN.get(),
                WAXED_EXPOSED_COPPER_CHAIN.get(),
                WAXED_WEATHERED_COPPER_CHAIN.get(),
                WAXED_OXIDIZED_COPPER_CHAIN.get()
        );

        COPPER_BAR_SET = new WeatheringCopperBlocks(
                COPPER_BARS.get(),
                EXPOSED_COPPER_BARS.get(),
                WEATHERED_COPPER_BARS.get(),
                OXIDIZED_COPPER_BARS.get(),
                WAXED_COPPER_BARS.get(),
                WAXED_EXPOSED_COPPER_BARS.get(),
                WAXED_WEATHERED_COPPER_BARS.get(),
                WAXED_OXIDIZED_COPPER_BARS.get()
        );

        COPPER_DOORS = new WeatheringCopperBlocks(
                COPPER_DOOR.get(),
                EXPOSED_COPPER_DOOR.get(),
                WEATHERED_COPPER_DOOR.get(),
                OXIDIZED_COPPER_DOOR.get(),
                WAXED_COPPER_DOOR.get(),
                WAXED_EXPOSED_COPPER_DOOR.get(),
                WAXED_WEATHERED_COPPER_DOOR.get(),
                WAXED_OXIDIZED_COPPER_DOOR.get()
        );

        COPPER_TRAPDOORS = new WeatheringCopperBlocks(
                COPPER_TRAPDOOR.get(),
                EXPOSED_COPPER_TRAPDOOR.get(),
                WEATHERED_COPPER_TRAPDOOR.get(),
                OXIDIZED_COPPER_TRAPDOOR.get(),
                WAXED_COPPER_TRAPDOOR.get(),
                WAXED_EXPOSED_COPPER_TRAPDOOR.get(),
                WAXED_WEATHERED_COPPER_TRAPDOOR.get(),
                WAXED_OXIDIZED_COPPER_TRAPDOOR.get()
        );

        COPPER_GRATES = new WeatheringCopperBlocks(
                COPPER_GRATE.get(),
                EXPOSED_COPPER_GRATE.get(),
                WEATHERED_COPPER_GRATE.get(),
                OXIDIZED_COPPER_GRATE.get(),
                WAXED_COPPER_GRATE.get(),
                WAXED_EXPOSED_COPPER_GRATE.get(),
                WAXED_WEATHERED_COPPER_GRATE.get(),
                WAXED_OXIDIZED_COPPER_GRATE.get()
        );

        COPPER_GRATE_SLABS = new WeatheringCopperBlocks(
                COPPER_GRATE_SLAB.get(),
                EXPOSED_COPPER_GRATE_SLAB.get(),
                WEATHERED_COPPER_GRATE_SLAB.get(),
                OXIDIZED_COPPER_GRATE_SLAB.get(),
                WAXED_COPPER_GRATE_SLAB.get(),
                WAXED_EXPOSED_COPPER_GRATE_SLAB.get(),
                WAXED_WEATHERED_COPPER_GRATE_SLAB.get(),
                WAXED_OXIDIZED_COPPER_GRATE_SLAB.get()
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

        COPPER_LANTERNS = new WeatheringCopperBlocks(
                COPPER_LANTERN.get(),
                EXPOSED_COPPER_LANTERN.get(),
                WEATHERED_COPPER_LANTERN.get(),
                OXIDIZED_COPPER_LANTERN.get(),
                WAXED_COPPER_LANTERN.get(),
                WAXED_EXPOSED_COPPER_LANTERN.get(),
                WAXED_WEATHERED_COPPER_LANTERN.get(),
                WAXED_OXIDIZED_COPPER_LANTERN.get()
        );

        COPPER_SOUL_LANTERNS = new WeatheringCopperBlocks(
                COPPER_SOUL_LANTERN.get(),
                EXPOSED_COPPER_SOUL_LANTERN.get(),
                WEATHERED_COPPER_SOUL_LANTERN.get(),
                OXIDIZED_COPPER_SOUL_LANTERN.get(),
                WAXED_COPPER_SOUL_LANTERN.get(),
                WAXED_EXPOSED_COPPER_SOUL_LANTERN.get(),
                WAXED_WEATHERED_COPPER_SOUL_LANTERN.get(),
                WAXED_OXIDIZED_COPPER_SOUL_LANTERN.get()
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

        COPPER_GLASS_SLABS = new WeatheringCopperBlocks(
                COPPER_GLASS_SLAB.get(),
                EXPOSED_COPPER_GLASS_SLAB.get(),
                WEATHERED_COPPER_GLASS_SLAB.get(),
                OXIDIZED_COPPER_GLASS_SLAB.get(),
                WAXED_COPPER_GLASS_SLAB.get(),
                WAXED_EXPOSED_COPPER_GLASS_SLAB.get(),
                WAXED_WEATHERED_COPPER_GLASS_SLAB.get(),
                WAXED_OXIDIZED_COPPER_GLASS_SLAB.get()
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

        COPPER_TINTED_GLASS_SLABS = new WeatheringCopperBlocks(
                COPPER_TINTED_GLASS_SLAB.get(),
                EXPOSED_COPPER_TINTED_GLASS_SLAB.get(),
                WEATHERED_COPPER_TINTED_GLASS_SLAB.get(),
                OXIDIZED_COPPER_TINTED_GLASS_SLAB.get(),
                WAXED_COPPER_TINTED_GLASS_SLAB.get(),
                WAXED_EXPOSED_COPPER_TINTED_GLASS_SLAB.get(),
                WAXED_WEATHERED_COPPER_TINTED_GLASS_SLAB.get(),
                WAXED_OXIDIZED_COPPER_TINTED_GLASS_SLAB.get()
        );
    }

    private static ResourceLocation vanLoc(String path) {
        return new ResourceLocation("minecraft", path);
    }

    private static ResourceLocation modLoc(String path) {
        return new ResourceLocation(Metallics.MOD_ID, path);
    }

    private static <T extends Block> RegistrySupplier<T> registerBlock(String name, MBlock<T> mBlock) {
        ResourceLocation id = new ResourceLocation(Metallics.MOD_ID, name);
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);

        mBlock.declare(id);
        // The block is only constructed inside the supplier: Block's constructor writes to the (frozen once loading is done) block registry,
        // so on NeoForge it has to happen during the registry event, not while the mod is being constructed.
        return BLOCKS.register(id, () -> {
            T block;
            if(mBlock.feedInProps().isPresent()) {
                block = mBlock.blockSource().resolve(mBlock.feedInProps().orElseThrow());
            } else {
                block = mBlock.blockSource().resolve(BlockBehaviour.Properties.of());
            }
            mBlock.setInstance(block);
            return block;
        });
    }

    /** Registers a vanilla block that this mod re-textures, so datagen treats it like one of the mod's own blocks. */
    private static <T extends Block> void overrideBlock(String name, MBlock<T> mBlock) {
        ResourceLocation id = vanLoc(name);
        if(!BuiltInRegistries.BLOCK.containsKey(id)) {
            throw new IllegalStateException("There is no vanilla block " + id);
        }
        mBlock.handOverInstance(id, mBlock.blockSource().resolve(null));
    }
}
