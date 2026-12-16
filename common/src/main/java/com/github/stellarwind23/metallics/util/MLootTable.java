package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public record MLootTable<T extends Block>(MBlockSource<T> blockSource, String lootType, Identifier[] blocks) {

    public static List<MLootTable<?>> LOOT_TABLES = new ArrayList<>();

    public static <B extends Block> MLootTable<B> normal(MBlockSource.S<B> blockSupplier, String lootType, Identifier...blocks) {
        var l = new MLootTable<>(blockSupplier, lootType, (Identifier[]) Arrays.stream(blocks).toArray());
        LOOT_TABLES.add(l);
        return l;
    }

    public static <B extends Block> MLootTable<B> vanillaOverride(MBlockSource.I<B> blockSupplier, String lootType, Identifier...blocks) {
        var l = new MLootTable<>(blockSupplier, lootType, (Identifier[]) Arrays.stream(blocks).toArray());
        LOOT_TABLES.add(l);
        return l;
    }
}
