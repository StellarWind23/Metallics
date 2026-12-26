package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.content.block.MetallicsBlocks;
import com.github.stellarwind23.metallics.content.item.MetallicsItems;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MBlock;
import com.github.stellarwind23.metallics.util.MLootTable;
import dev.architectury.event.events.common.LootEvent;
import dev.architectury.registry.level.entity.trade.TradeRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditions;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class MetallicsLoot {

    public static void init() {
                initTrades();
                initChestLoot();
    }

    private static void initTrades() {
                // Common pool: cheaper, shows up more often
        TradeRegistry.registerTradeForWanderingTrader(false, (trader, random) -> offer(2, new ItemStack(MetallicsItems.VITRALITE.get(), 4), 8));

                // Rare pool: the block
        TradeRegistry.registerTradeForWanderingTrader(true, (trader, random) -> offer(10, new ItemStack(MetallicsItems.VITRALITE_BLOCK.get()), 4));
    }

    private static MerchantOffer offer(int emeralds, ItemStack result, int maxUses) {
        //? if >=1.20.5 {
        /*return new MerchantOffer(new net.minecraft.world.item.trading.ItemCost(Items.EMERALD, emeralds), result, maxUses, 1, 0.05F);
        *///?} else {
        return new MerchantOffer(new ItemStack(Items.EMERALD, emeralds), result, maxUses, 1, 0.05F);
        //?}
    }

    private static void initChestLoot() {
        //? if >=1.20.5 {
        /*LootEvent.MODIFY_LOOT_TABLE.register((key, context, builtin) -> addChestLoot(key.location(), context));
        *///?} else {
        LootEvent.MODIFY_LOOT_TABLE.register((lootData, id, context, builtin) -> addChestLoot(id, context));
        //?}
    }

    private static void addChestLoot(ResourceLocation id, LootEvent.LootTableModificationContext context) {
        if (!id.getNamespace().equals("minecraft")) return;

        switch (id.getPath()) {
            case "chests/desert_pyramid" -> context.addPool(pool(0.5F, 3, 8));
            case "chests/village/village_weaponsmith" -> context.addPool(pool(0.5F, 2, 6).when(() -> IN_DESERT));
            case "chests/underwater_ruin_small", "chests/underwater_ruin_big" -> context.addPool(pool(0.3F, 1, 4));
            case "chests/shipwreck_supply", "chests/shipwreck_treasure" -> context.addPool(pool(0.35F, 2, 6));
            default -> {}
        }
    }

    /** Checked by hand, because building vanilla's biome predicate needs registry access from 1.20.5 on. */
    private static final LootItemCondition IN_DESERT = new LootItemCondition() {
        @Override
        public LootItemConditionType getType() {
            return LootItemConditions.LOCATION_CHECK;
        }

        @Override
        public boolean test(LootContext context) {
            Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
            return origin != null && context.getLevel().getBiome(BlockPos.containing(origin)).is(Biomes.DESERT);
        }
    };

    /** 4:1 odds of loose vitralite over a single block. */
    private static LootPool.Builder pool(float chance, int min, int max) {
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .when(LootItemRandomChanceCondition.randomChance(chance))
                .add(LootItem.lootTableItem(MetallicsItems.VITRALITE.get())
                        .setWeight(4)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max))))
                        .add(LootItem.lootTableItem(MetallicsItems.VITRALITE_BLOCK.get()).setWeight(1));
    }

    /**
     * Has to run after the blocks are declared. Blocks that need something special are listed first, then every other block
     * of the mod gets the table that fits its model type (slabs, doors and campfires have their own, the rest drops itself).
     */
    public static void dataInit() {
        // Silk touch: the block, otherwise 2-5 vitralite (fortune applies)
        MLootTable.ore(2, 5, modLoc("vitralite_block"), modLoc("vitralite"));

        Set<ResourceLocation> covered = new HashSet<>();
        for (MLootTable table : MLootTable.LOOT_TABLES) covered.add(table.blocks()[0]);

        for (ResourceLocation id : MBlock.BLOCKS.keySet()) {
            assert id != null;
            if (!id.getNamespace().equals(Metallics.MOD_ID) || covered.contains(id)) continue;

            String path = id.getPath();
            MBlock<?> block = MBlock.BLOCKS.get(id);

            if (path.startsWith("brushing_")) {
                // The temporary block that exists while something is being brushed
                MLootTable.brushing(id);
            } else if (path.endsWith("_wall_torch")) {
                // A wall torch drops the torch item, it has none of its own
                MLootTable.drops(id, modLoc(path.replace("_wall_torch", "_torch")));
            } else {
                switch (Objects.requireNonNull(block).modelType()) {
                    case MetallicsBlocks.MDL_SLAB, MetallicsBlocks.MDL_GRATE_SLAB -> MLootTable.slab(id);
                    case MetallicsBlocks.MDL_DOOR -> MLootTable.door(id);
                    case MetallicsBlocks.MDL_CAMPFIRE -> MLootTable.campfire(id);
                    default -> MLootTable.simple(id);
                }
            }
        }
    }

    private static ResourceLocation modLoc(String path) {
        return Metallics.id(Metallics.MOD_ID, path);
    }
}
