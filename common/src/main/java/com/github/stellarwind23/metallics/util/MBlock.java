package com.github.stellarwind23.metallics.util;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.ApiStatus;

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
public record MBlock<T extends Block>(String modelType, Optional<ResourceLocation> textureOverride, Optional<ResourceLocation> reuseModel, Optional<String[]> tags, MBlockSource<T> blockSource, Optional<BlockBehaviour.Properties> feedInProps) {

    public static final BiMap<ResourceLocation, MBlock<?>> BLOCKS = HashBiMap.create();
    public static final HashMap<MBlock<?>, Block> REGISTERED_BLOCKS = new HashMap<>();

    public static <B extends Block> MBlock<B> normal(String modelType, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.empty(), Optional.empty(), Optional.of(tags), new MBlockSource.C<>(blockConstructor), Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> normalNoTags(String modelType, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.empty(), Optional.empty(), Optional.empty(), new MBlockSource.C<>(blockConstructor), Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> withTexture(String modelType, ResourceLocation textureOverride, String[] tags, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.of(textureOverride), Optional.empty(), Optional.of(tags), new MBlockSource.C<>(blockConstructor), Optional.of(feedInProps));
    }

    public static <B extends Block> MBlock<B> withTextureNoTags(String modelType, ResourceLocation textureOverride, Function<BlockBehaviour.Properties, B> blockConstructor, BlockBehaviour.Properties feedInProps) {
        return new MBlock<>(modelType, Optional.of(textureOverride), Optional.empty(), Optional.empty(), new MBlockSource.C<>(blockConstructor), Optional.of(feedInProps));
    }

    public static <I extends Block> MBlock<I> vanillaOverride(String modelType, ResourceLocation textureOverride, ResourceLocation useModel, I instance) {
        return new MBlock<>(modelType, Optional.of(textureOverride), Optional.of(useModel), Optional.empty(), new MBlockSource.I<>(instance), Optional.empty());
    }

    public void handOverInstance(ResourceLocation resourceLocation, T block) {
        BLOCKS.put(resourceLocation, this);
        REGISTERED_BLOCKS.put(this, block);
    }

    @Override
    public boolean equals(Object o) {
        return this == o;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @ApiStatus.Internal
    public MBlockSource<T> blockSource() { return blockSource;}
}
