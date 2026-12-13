package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import oshi.util.tuples.Pair;

import java.util.*;
import java.util.function.Function;

@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public record MBlock<T extends Block>(String modelType, Optional<String> textureOverride, Function<BlockBehaviour.Properties, T> blockConstructor, Optional<BlockBehaviour.Properties> feedInProps) {

    public static final List<MBlock<?>> MOD_BLOCKS = new ArrayList<>();
    public static final HashMap<MBlock<?>, Pair<ResourceLocation, Block>> REGISTERED_MOD_BLOCKS = new HashMap<>();

    public MBlock {
        MOD_BLOCKS.add(this);
    }

    public static <B extends Block> MBlock<B> normal(String modelType, Function<BlockBehaviour.Properties, B> blockConstructor, Optional<BlockBehaviour.Properties> feedInProps) {
        return new MBlock<>(modelType, Optional.empty(), blockConstructor, feedInProps);
    }

    public static <B extends Block> MBlock<B> withOverride(String modelType, Optional<String> textureOverride, Function<BlockBehaviour.Properties, B> blockConstructor, Optional<BlockBehaviour.Properties> feedInProps) {
        return new MBlock<>(modelType, textureOverride, blockConstructor, feedInProps);
    }
}