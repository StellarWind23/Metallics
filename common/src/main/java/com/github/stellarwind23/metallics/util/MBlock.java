package com.github.stellarwind23.metallics.util;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.*;
import java.util.function.Function;


public record MBlock<T extends Block>(String modelType, Optional<ResourceLocation> textureOverride, Optional<String[]> tags, Function<BlockBehaviour.Properties, T> blockConstructor, Optional<BlockBehaviour.Properties> feedInProps) {

    public static final BiMap<ResourceLocation, MBlock<?>> MOD_BLOCKS = HashBiMap.create();
    public static final HashMap<MBlock<?>, Block> REGISTERED_MOD_BLOCKS = new HashMap<>();

    public static <B extends Block> MBlock<B> normal(String modelType, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.empty(), Optional.of(tags), blockConstructor, Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> normalNoTags(String modelType, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.empty(), Optional.empty(), blockConstructor, Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> withOverride(String modelType, ResourceLocation textureOverride, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.of(textureOverride), Optional.of(tags), blockConstructor, Optional.of(feedInProps));
    }

    public void addLocation(ResourceLocation resourceLocation) {
        MOD_BLOCKS.put(resourceLocation, this);
    }
}