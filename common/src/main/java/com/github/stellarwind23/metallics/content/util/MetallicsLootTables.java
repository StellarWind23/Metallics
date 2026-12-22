package com.github.stellarwind23.metallics.content.util;

import com.github.stellarwind23.metallics.content.block.MetallicsBlocks;
import com.github.stellarwind23.metallics.init.forge.fabric.Metallics;
import com.github.stellarwind23.metallics.util.MBlock;
import com.github.stellarwind23.metallics.util.MLootTable;
import net.minecraft.resources.ResourceLocation;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class MetallicsLootTables {

    /**
     * Has to run after the blocks are declared. Blocks that need something special are listed first, then every other block
     * of the mod gets the table that fits its model type (slabs, doors and campfires have their own, the rest drops itself).
     */
    public static void init() {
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
        return new ResourceLocation(Metallics.MOD_ID, path);
    }
}
