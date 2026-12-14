package com.github.stellarwind23.metallics.util;

import com.github.stellarwind23.metallics.init.Metallics;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.HashMap;
import java.util.Optional;
import java.util.function.Function;

/**
 * Describes one block of the mod: how its models are generated ({@code modelType}), an optional texture override, the tags it is in,
 * and how to construct it.
 * <p>
 * <b>textureOverride</b> has two forms:
 * <ul>
 *   <li>a <i>block id</i> (e.g. {@code metallics:copper_door}): use that block's textures / reuse that block's models. Waxed blocks use this,
 *       and un-set waxed blocks automatically fall back to their un-waxed counterpart.</li>
 *   <li>a <i>texture location</i> whose path starts with {@code block/} (e.g. {@code minecraft:block/copper_block}): use exactly that texture.
 *       The item icon uses the same location with {@code item/} instead of {@code block/}.</li>
 * </ul>
 * Equality is by identity: two blocks with the same settings are still different blocks (this also keeps the BiMap valid).
 */
public record MBlock<T extends Block>(String modelType, Optional<ResourceLocation> textureOverride, Optional<String[]> tags, Function<BlockBehaviour.Properties, T> blockConstructor, Optional<BlockBehaviour.Properties> feedInProps) {

    public static final BiMap<ResourceLocation, MBlock<?>> MOD_BLOCKS = HashBiMap.create();
    public static final HashMap<MBlock<?>, Block> REGISTERED_MOD_BLOCKS = new HashMap<>();

    /** "copper_door" -> metallics:copper_door, "minecraft:block/copper_block" stays as written. */
    public static ResourceLocation loc(String id) {
        return id.contains(":") ? ResourceLocation.parse(id) : ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, id);
    }

    public static <B extends Block> MBlock<B> normal(String modelType, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.empty(), Optional.of(tags), blockConstructor, Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> normalNoTags(String modelType, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.empty(), Optional.empty(), blockConstructor, Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> withOverride(String modelType, ResourceLocation textureOverride, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.of(textureOverride), Optional.of(tags), blockConstructor, Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> withOverride(String modelType, String textureOverride, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return withOverride(modelType, loc(textureOverride), tags, blockConstructor, feedInProps);
    }

    public static <B extends Block> MBlock<B> withOverrideNoTags(String modelType, String textureOverride, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.of(loc(textureOverride)), Optional.empty(), blockConstructor, Optional.of(feedInProps));
    }

    public void addLocation(ResourceLocation resourceLocation) {
        MOD_BLOCKS.put(resourceLocation, this);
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
