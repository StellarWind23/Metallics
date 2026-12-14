package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import oshi.util.tuples.Pair;

import java.util.*;
import java.util.function.Function;


public record MBlock<T extends Block>(String modelType, Optional<String> textureOverride, Optional<String[]> tags, Function<BlockBehaviour.Properties, T> blockConstructor, Optional<BlockBehaviour.Properties> feedInProps) {

    public static final List<MBlock<?>> MOD_BLOCKS = new ArrayList<>();
    public static final HashMap<MBlock<?>, Pair<ResourceLocation, Block>> REGISTERED_MOD_BLOCKS = new HashMap<>();

    public MBlock {
        MOD_BLOCKS.add(this);
    }

    public static <B extends Block> MBlock<B> normal(String modelType, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.empty(), Optional.of(tags), blockConstructor, Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> normalNoTags(String modelType, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.empty(), Optional.empty(), blockConstructor, Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> withOverride(String modelType, String textureOverride, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.of(textureOverride), Optional.of(tags), blockConstructor, Optional.of(feedInProps));
    }
}