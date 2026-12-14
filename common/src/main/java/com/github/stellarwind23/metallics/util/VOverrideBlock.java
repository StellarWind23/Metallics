package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * A vanilla block whose look this mod replaces. Works like {@link MBlock}: {@code modelType} picks the model generator (one of the
 * {@code MetallicsBlocks.MDL_*} constants) and {@code textureOverride} has the same two forms.
 * <p>
 * Models are always written to the {@code metallics} namespace (as {@code metallics:block/<vanilla path>}), the blockstate and item
 * definition are written to {@code minecraft} so they replace vanilla's.
 */
public record VOverrideBlock<T extends Block>(T block, String modelType, Optional<ResourceLocation> textureOverride, Optional<String[]> tags) {

    public static final List<VOverrideBlock<?>> BLOCK_OVERRIDES = new ArrayList<>();

    public VOverrideBlock {
        BLOCK_OVERRIDES.add(this);
    }

    public static <B extends Block> VOverrideBlock<B> of(B block, String modelType) {
        return new VOverrideBlock<>(block, modelType, Optional.empty(), Optional.empty());
    }

    /** {@code textureOverride} is a block id (reuse that block's models, e.g. "minecraft:copper_chain") or a literal "block/..." texture. */
    public static <B extends Block> VOverrideBlock<B> withOverride(B block, String modelType, String textureOverride) {
        return new VOverrideBlock<>(block, modelType, Optional.of(MBlock.loc(textureOverride)), Optional.empty());
    }

    @Override
    public boolean equals(Object o) {
        return this == o;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this);
    }
}
