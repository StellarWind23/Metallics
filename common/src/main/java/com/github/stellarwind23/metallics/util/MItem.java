package com.github.stellarwind23.metallics.util;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.ApiStatus;

import java.util.HashMap;
import java.util.Optional;
import java.util.function.Function;

/** Equality is by identity, see {@link MBlock}. */
public record MItem<T extends Item>(String modelType, Optional<ResourceLocation> textureOverride, Optional<ResourceLocation> reuseModel, Optional<String[]> tags, MItemSource<T> itemSource) {

    public static final BiMap<ResourceLocation, MItem<?>> MOD_ITEMS = HashBiMap.create();
    public static final HashMap<MItem<?>, Item> REGISTERED_MOD_ITEMS = new HashMap<>();

    public static <I extends Item> MItem<I> normal(String modelType, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.empty(), Optional.empty(), Optional.empty(), new MItemSource.C<>(itemConstructor));
    }

    public static <I extends Item> MItem<I> normalWithTags(String modelType, String[] tags, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.empty(), Optional.empty(), Optional.of(tags), new MItemSource.C<>(itemConstructor));
    }

    public static <I extends Item> MItem<I> withTexture(String modelType, ResourceLocation textureOverride, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.of(textureOverride), Optional.empty(), Optional.empty(), new MItemSource.C<>(itemConstructor));
    }

    public static <I extends Item> MItem<I> vanillaOverride(String modelType, ResourceLocation reuseModel, MItemSource.I<I> instance) {
        return new MItem<>(modelType, Optional.empty(), Optional.of(reuseModel), Optional.empty(), instance);
    }

    public void handOverInstance(ResourceLocation resourceLocation, T item) {
        MOD_ITEMS.put(resourceLocation, this);
        REGISTERED_MOD_ITEMS.put(this, item);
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
    public MItemSource<T> itemSource() { return itemSource;}
}
