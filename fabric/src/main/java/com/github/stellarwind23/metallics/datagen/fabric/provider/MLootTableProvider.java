package com.github.stellarwind23.metallics.datagen.fabric.provider;

import com.github.stellarwind23.metallics.content.blockentity.MBrushingSlab;
import com.github.stellarwind23.metallics.content.blockentity.MBrushable;
import com.github.stellarwind23.metallics.util.MBlock;
import com.github.stellarwind23.metallics.util.MItem;
import com.github.stellarwind23.metallics.util.MLootTable;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

/**
 * Generates the block loot table of every {@link MLootTable}, see there for what the ids in it mean.
 * Blocks without an MLootTable get no table (and the provider complains about them).
 */
public class MLootTableProvider extends FabricBlockLootTableProvider {

    //? if >=1.20.5 {
    /*public MLootTableProvider(FabricDataOutput dataOutput, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registries) {
        super(dataOutput, registries);
    }
    *///?} else {
    public MLootTableProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }
    //?}

    @Override
    public void generate() {
        for (MLootTable table : MLootTable.LOOT_TABLES) {
            Block block = block(table.blocks()[0]);

            switch (table.lootType()) {
                case MLootTable.LTT_SIMPLE -> {
                    if (table.blocks().length > 1) add(block, drop(item(table.blocks()[1]), ConstantValue.exactly(1)));
                    else dropSelf(block);
                }
                case MLootTable.LTT_COUNT -> add(block, drop(dropItem(table), ConstantValue.exactly(table.count())));
                case MLootTable.LTT_RANGE -> add(block, drop(dropItem(table), UniformGenerator.between(table.count(), max(table))));
                case MLootTable.LTT_SLAB -> add(block, createSlabItemTable(block));
                case MLootTable.LTT_DOOR -> add(block, createDoorTable(block));
                case MLootTable.LTT_CAMPFIRE -> add(block, campfire(block));
                case MLootTable.LTT_ORE -> ore(table, block);
                case MLootTable.LTT_NONE -> add(block, noDrop());
                case MLootTable.LTT_BRUSHING -> brushing(block);
                default -> throw new IllegalStateException("Unknown loot type '" + table.lootType() + "' for " + table.blocks()[0]);
            }
        }
    }

    /** Like vanilla's campfires: silk touch gives the campfire, otherwise 2 charcoal. */
    private LootTable.Builder campfire(Block block) {
        return createSilkTouchDispatchTable(block, applyExplosionCondition(block,
                LootItem.lootTableItem(Items.CHARCOAL).apply(SetItemCountFunction.setCount(ConstantValue.exactly(2.0F)))));
    }

    private void ore(MLootTable table, Block block) {
        if (table.blocks().length < 2) throw new IllegalStateException("The ore table of " + table.blocks()[0] + " needs a drop as its second id");

        //? if >=1.21 {
        /*var fortune = registries.lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
        *///?} else if >=1.20.5 {
        /*var fortune = Enchantments.FORTUNE;
        *///?} else {
        var fortune = Enchantments.BLOCK_FORTUNE;
        //?}
        add(block, createSilkTouchDispatchTable(block, applyExplosionDecay(block,
                LootItem.lootTableItem(item(table.blocks()[1]))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(table.count(), max(table))))
                        .apply(ApplyBonusCount.addOreBonusCount(fortune)))));
    }

    /** An item with a count, that explosions can destroy. */
    private LootTable.Builder drop(Item item, NumberProvider count) {
        return LootTable.lootTable().withPool(applyExplosionCondition(item, LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(count)))));
    }

    private static int max(MLootTable table) {
        return table.max().orElseThrow(() -> new IllegalStateException("The range table of " + table.blocks()[0] + " has no max"));
    }

    /** The second id if there is one, otherwise the block's own item. */
    private static Item dropItem(MLootTable table) {
        return table.blocks().length > 1 ? item(table.blocks()[1]) : block(table.blocks()[0]).asItem();
    }

    private static Block block(ResourceLocation id) {
        MBlock<?> mBlock = MBlock.BLOCKS.get(id);
        if (mBlock != null) {
            Block block = MBlock.REGISTERED_BLOCKS.get(mBlock);
            if (block == null) throw new IllegalStateException("Block '" + id + "' is declared, but has no instance");
            return block;
        }
        return BuiltInRegistries.BLOCK.get(id);
    }

    private static Item item(ResourceLocation id) {
        MItem<?> mItem = MItem.MOD_ITEMS.get(id);
        if (mItem != null) {
            Item item = MItem.REGISTERED_MOD_ITEMS.get(mItem);
            if (item == null) throw new IllegalStateException("Item '" + id + "' is declared, but has no instance");
            return item;
        }
        return BuiltInRegistries.ITEM.get(id);
    }

    private void brushing(Block block) {
        Block original = ((MBrushable) block).getBrushableBlock();

        if (!(block instanceof MBrushingSlab)) {
            add(block, drop(original.asItem(), ConstantValue.exactly(1)));
            return;
        }

        // A double slab has to give back two
        add(block, LootTable.lootTable().withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(applyExplosionDecay(block, LootItem.lootTableItem(original.asItem())
                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(2))
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(SlabBlock.TYPE, SlabType.DOUBLE))))))));
    }
}
