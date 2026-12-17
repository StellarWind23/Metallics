package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.util.MBlock;
import com.github.stellarwind23.metallics.util.MLootTable;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class MLootTableProvider extends FabricBlockLootTableProvider {

    protected MLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        for(MLootTable table : MLootTable.LOOT_TABLES) {
            switch(table.lootType()) {
                case MLootTable.LTT_COUNT   -> count(table);
                case MLootTable.LTT_RANGE   -> range(table);
                case MLootTable.LTT_SLAB    -> slab(table);
                case MLootTable.LTT_DOOR    -> door(table);
                case MLootTable.LTT_CAMPFIRE -> campfire(table);
                default -> simple(table);
            }
        }
    }

    private void ore(MLootTable table) {
        createOreDrop()
    }

    private void campfire(MLootTable table) {

    }

    private void door(MLootTable table) {
        Identifier id = table.blocks()[0];
        Block b = Blocks.AIR;

        if(MBlock.BLOCKS.containsKey(id)) {

            var mb = MBlock.BLOCKS.get(id);

            if(MBlock.REGISTERED_BLOCKS.containsKey(mb)) {
                b = MBlock.REGISTERED_BLOCKS.get(mb);
            }
        } else {
            if(BuiltInRegistries.BLOCK.containsKey(id)) {
                b = BuiltInRegistries.BLOCK.get(id).orElseThrow().value();
            }
        }

        add(b, createDoorTable(b));
    }

    private void slab(MLootTable table) {
        Identifier id = table.blocks()[0];
        Block b = Blocks.AIR;

        if(MBlock.BLOCKS.containsKey(id)) {

            var mb = MBlock.BLOCKS.get(id);

            if(MBlock.REGISTERED_BLOCKS.containsKey(mb)) {
                b = MBlock.REGISTERED_BLOCKS.get(mb);
            }
        } else {
            if(BuiltInRegistries.BLOCK.containsKey(id)) {
                b = BuiltInRegistries.BLOCK.get(id).orElseThrow().value();
            }
        }

        add(b, createSlabItemTable(b));
    }

    private void range(MLootTable table) {
        Identifier id = table.blocks()[0];
        Block b = Blocks.AIR;

        if(MBlock.BLOCKS.containsKey(id)) {

            var mb = MBlock.BLOCKS.get(id);

            if(MBlock.REGISTERED_BLOCKS.containsKey(mb)) {
                b = MBlock.REGISTERED_BLOCKS.get(mb);
            }
        } else {
            if(BuiltInRegistries.BLOCK.containsKey(id)) {
                b = BuiltInRegistries.BLOCK.get(id).orElseThrow().value();
            }
        }

        add(b, LootTable.lootTable().withPool(
                LootPool.lootPool()
                        .add(LootItem.lootTableItem(b.asItem()))
                        .setRolls(
                                new UniformGenerator(
                                        new ConstantValue(table.count()),
                                        new ConstantValue(table.max().orElse(1))
                                )
                        ))
        );
    }

    private void count(MLootTable table) {
        Identifier id = table.blocks()[0];
        Block b = Blocks.AIR;

        if(MBlock.BLOCKS.containsKey(id)) {

            var mb = MBlock.BLOCKS.get(id);

            if(MBlock.REGISTERED_BLOCKS.containsKey(mb)) {
                b = MBlock.REGISTERED_BLOCKS.get(mb);
            }
        } else {
            if(BuiltInRegistries.BLOCK.containsKey(id)) {
                b = BuiltInRegistries.BLOCK.get(id).orElseThrow().value();
            }
        }

        add(b, LootTable.lootTable().withPool(
                LootPool.lootPool()
                        .add(LootItem.lootTableItem(b.asItem()))
                        .setRolls((new ConstantValue(table.count()))
        )));
    }

    private void simple(MLootTable table) {
        var id = table.blocks()[0];

        if(MBlock.BLOCKS.containsKey(id)) {

            var b = MBlock.BLOCKS.get(id);

            if(MBlock.REGISTERED_BLOCKS.containsKey(b)) {
                dropSelf(MBlock.REGISTERED_BLOCKS.get(b));
            }
        } else {
            if(BuiltInRegistries.BLOCK.containsKey(id)) {
                dropSelf(BuiltInRegistries.BLOCK.get(id).orElseThrow().value());
            }
        }
    }
}
