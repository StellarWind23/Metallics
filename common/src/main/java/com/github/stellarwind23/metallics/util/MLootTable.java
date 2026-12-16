package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

import java.util.Arrays;

public record MLootTable<T extends Block>(MBlockSource<T> blockSource, String lootType, Identifier[] blocks) {

    public static <B extends Block> MLootTable<B> normal(MBlockSource.S<B> blockSupplier, String lootType, Identifier...blocks) {
        return new MLootTable<>(blockSupplier, lootType, (Identifier[]) Arrays.stream(blocks).toArray());
    }

    public static <B extends Block> MLootTable<B> vanillaOverride(MBlockSource.I<B> blockSupplier, String lootType, Identifier...blocks) {
        return new MLootTable<>(blockSupplier, lootType, (Identifier[]) Arrays.stream(blocks).toArray());
    }
}
