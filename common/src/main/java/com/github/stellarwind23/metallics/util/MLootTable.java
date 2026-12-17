package com.github.stellarwind23.metallics.util;

import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public record MLootTable<T extends Block>(MBlockSource<T> blockSource, String lootType, String[] blocks) {

    public static List<MLootTable<?>> LOOT_TABLES = new ArrayList<>();

    public MLootTable {
        LOOT_TABLES.add(this);
    }

    public static <B extends Block> MLootTable<B> normal(MBlockSource.S<B> blockSupplier, String lootType, String...blocks) {
        return new MLootTable<>(blockSupplier, lootType, (String[]) Arrays.stream(blocks).toArray());
    }

    public static <B extends Block> MLootTable<B> vanillaOverride(MBlockSource.I<B> blockSupplier, String lootType, String...blocks) {
        return new MLootTable<>(blockSupplier, lootType, (String[]) Arrays.stream(blocks).toArray());
    }
}
