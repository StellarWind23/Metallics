package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.object.blockentity.MBrushingBlockEntity;
import com.github.stellarwind23.metallics.object.blockentity.MCampfireBlockEntity;
import dev.architectury.registry.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.function.Supplier;

public class MetallicsBlockEntityTypes {

    private static DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES;

    public static Supplier<BlockEntityType<MCampfireBlockEntity>> CAMPFIRE;
    public static Supplier<BlockEntityType<MBrushingBlockEntity>> BRUSHABLE_BLOCK;

    /** Must run AFTER MetallicsBlocks.init() so the blocks exist when the suppliers run. */
    public static void init() {
        BLOCK_ENTITIES = DeferredRegister.create(Metallics.MOD_ID, Registries.BLOCK_ENTITY_TYPE);

        CAMPFIRE = BLOCK_ENTITIES.register("campfire", () -> BlockEntityType.Builder.of(
                MCampfireBlockEntity::new,
                MetallicsBlocks.VERIDIAN_CAMPFIRE.get(),
                MetallicsBlocks.FERROUS_CAMPFIRE.get(),
                MetallicsBlocks.AZURE_CAMPFIRE.get(),
                MetallicsBlocks.INFERNAL_CAMPFIRE.get(),
                MetallicsBlocks.PALE_CAMPFIRE.get()
        ).build(null));

        BRUSHABLE_BLOCK = BLOCK_ENTITIES.register("brushable_block", () -> BlockEntityType.Builder.of(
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
        ).build(null));

        BLOCK_ENTITIES.register();
    }
}
