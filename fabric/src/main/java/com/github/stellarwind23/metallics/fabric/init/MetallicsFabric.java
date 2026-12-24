package com.github.stellarwind23.metallics.fabric.init;

import com.github.stellarwind23.metallics.content.particle.MetallicsParticleTypes;
import com.github.stellarwind23.metallics.content.blockentity.MetallicsBlockEntityTypes;
import com.github.stellarwind23.metallics.content.block.MetallicsBlocks;
import com.github.stellarwind23.metallics.fabric.mixin.BlockSetTypeAccessor;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.content.blockentity.MBrushingBlockEntity;
import com.github.stellarwind23.metallics.content.blockentity.MCampfireBlockEntity;
import com.github.stellarwind23.metallics.util.WeatheringCopperBlocks;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.levelgen.GenerationStep;

import java.util.Map;
import java.util.function.Supplier;

public final class MetallicsFabric implements ModInitializer {

    private static Map<String, BlockSetType> BLOCK_SETS;
    @Override
    public void onInitialize() {

        //Handle set type fabric weirdness
        BLOCK_SETS = BlockSetTypeAccessor.metallics$getTypes();

        MetallicsBlocks.InitSetTypes();
        registerBlockSetType(MetallicsBlocks.GOLD_SET.get());
        registerBlockSetType(MetallicsBlocks.NETHERITE_SET.get());

        BlockSetTypeAccessor.metallics$setTypes(BLOCK_SETS);

        //Normal Init stuff
        MetallicsParticleTypes.init();
        Metallics.init();
        MetallicsBlocks.postInit();

        MetallicsBlockEntityTypes.CAMPFIRE = registerBlockEntity(
                "campfire",
                MCampfireBlockEntity::new,
                MetallicsBlocks.VERIDIAN_CAMPFIRE.get(),
                MetallicsBlocks.FERROUS_CAMPFIRE.get(),
                MetallicsBlocks.AZURE_CAMPFIRE.get(),
                MetallicsBlocks.INFERNAL_CAMPFIRE.get(),
                MetallicsBlocks.PALE_CAMPFIRE.get()
        );

        MetallicsBlockEntityTypes.BRUSHABLE_BLOCK = registerBlockEntity(
                "brushable_block",
                MBrushingBlockEntity::new,
                MetallicsBlocks.BRUSHING_COPPER_BLOCK.get(),
                MetallicsBlocks.BRUSHING_IRON_BLOCK.get(),
                MetallicsBlocks.BRUSHING_BLUE_IRON_BLOCK.get(),
                MetallicsBlocks.BRUSHING_GOLD_BLOCK.get(),
                MetallicsBlocks.BRUSHING_NETHERITE_BLOCK.get(),
                MetallicsBlocks.BRUSHING_COPPER_SLAB.get(),
                MetallicsBlocks.BRUSHING_IRON_SLAB.get(),
                MetallicsBlocks.BRUSHING_BLUE_IRON_SLAB.get(),
                MetallicsBlocks.BRUSHING_GOLD_SLAB.get(),
                MetallicsBlocks.BRUSHING_NETHERITE_SLAB.get()
        );

        MetallicsBlocks.oxidizationInit();
        
        for(WeatheringCopperBlocks c : WeatheringCopperBlocks.WEATHERING_BLOCKS) {
            
            var p1 = c.firstOxPair();
            OxidizableBlocksRegistry.registerOxidizableBlockPair(p1.getFirst(), p1.getSecond());

            var p2 = c.secondOxPair();
            OxidizableBlocksRegistry.registerOxidizableBlockPair(p2.getFirst(), p2.getSecond());

            var p3 = c.thirdOxPair();
            OxidizableBlocksRegistry.registerOxidizableBlockPair(p3.getFirst(), p3.getSecond());
            
            var w1 = c.firstWaPair();
            OxidizableBlocksRegistry.registerWaxableBlockPair(w1.getFirst(), w1.getSecond());

            var w2 = c.secondWaPair();
            OxidizableBlocksRegistry.registerWaxableBlockPair(w2.getFirst(), w2.getSecond());

            var w3 = c.thirdWaPair();
            OxidizableBlocksRegistry.registerWaxableBlockPair(w3.getFirst(), w3.getSecond());

            var w4 = c.fourthWaPair();
            OxidizableBlocksRegistry.registerWaxableBlockPair(w4.getFirst(), w4.getSecond());
        }

        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(
                        Registries.BIOME,
                        ResourceLocation.fromNamespaceAndPath(
                                Metallics.MOD_ID,
                                "nitre_ore_biomes"
                        )
                )),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "ore_vitralite"))
        );
    }

    public static <E extends BlockEntity> Supplier<BlockEntityType<E>> registerBlockEntity(String name, FabricBlockEntityTypeBuilder.Factory<? extends E> factory, Block... blocks) {
        var type = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, name),
                FabricBlockEntityTypeBuilder.<E>create(factory, blocks).build()
        );
        return () -> type;
    }

    private static void registerBlockSetType(BlockSetType type) {
        BLOCK_SETS.put(type.name(), type);
    }
}
