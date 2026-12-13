package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import oshi.util.tuples.Pair;

import java.util.*;
import java.util.function.Function;


public record MBlock<T extends Block>(String modelType, Optional<String> textureOverride, Optional<String[]> tags, Function<BlockBehaviour.Properties, T> blockConstructor, Optional<BlockBehaviour.Properties> feedInProps) {

    public static final List<MBlock<?>> MOD_BLOCKS = new ArrayList<>();
    public static final List<MBlock<?>> VANILLA_BLOCKS = new ArrayList<>();
    public static final HashMap<MBlock<?>, Pair<ResourceLocation, Block>> REGISTERED_MOD_BLOCKS = new HashMap<>();

    public static <B extends Block> MBlock<B> normal(String modelType, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        var mb = new MBlock<>(modelType, Optional.empty(), Optional.of(tags), blockConstructor, Optional.of(feedInProps));
        MOD_BLOCKS.add(mb);
        return mb;
    }

    public static <B extends Block> MBlock<B> normalNoTags(String modelType, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        var mb = new MBlock<>(modelType, Optional.empty(), Optional.empty(), blockConstructor, Optional.of(feedInProps));
        MOD_BLOCKS.add(mb);
        return mb;
    }

    public static <B extends Block> MBlock<B> withOverride(String modelType, String textureOverride, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        var mb = new MBlock<>(modelType, Optional.of(textureOverride), Optional.of(tags), blockConstructor, Optional.of(feedInProps));
        MOD_BLOCKS.add(mb);
        return mb;
    }

    public static <B extends Block> MBlock<B> vanilla(String modelType, String textureOverride, Function<BlockBehaviour.Properties, B> blockConstructor) {
        var vb = new MBlock<>(modelType, Optional.of(textureOverride), Optional.empty(), blockConstructor, Optional.empty());
        VANILLA_BLOCKS.add(vb);
        return vb;
    }

    public static <B extends Block> MBlock<B> vanillaWithTags(String modelType, String textureOverride, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor) {
        var vb = new MBlock<>(modelType, Optional.of(textureOverride), Optional.of(tags), blockConstructor, Optional.empty());
        VANILLA_BLOCKS.add(vb);
        return vb;
    }
}