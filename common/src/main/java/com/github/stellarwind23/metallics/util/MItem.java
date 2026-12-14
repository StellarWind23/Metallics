package com.github.stellarwind23.metallics.util;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.Optional;
import java.util.function.Function;

/** Equality is by identity, see {@link MBlock}. */
public record MItem<T extends Item>(String modelType, Optional<ResourceLocation> textureOverride, Optional<String[]> tags, Function<Item.Properties, T> itemConstructor) {

    public static final BiMap<ResourceLocation, MItem<?>> MOD_ITEMS = HashBiMap.create();
    public static final HashMap<MItem<?>, Item> REGISTERED_MOD_ITEMS = new HashMap<>();

    public static <I extends Item> MItem<I> normal(String modelType, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.empty(), Optional.empty(), itemConstructor);
    }

    public static <I extends Item> MItem<I> normalWithTags(String modelType, String[] tags, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.empty(), Optional.of(tags), itemConstructor);
    }

    public static <I extends Item> MItem<I> withOverride(String modelType, ResourceLocation textureOverride, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.of(textureOverride), Optional.empty(), itemConstructor);
    }

    public void addLocation(ResourceLocation resourceLocation) {
        MOD_ITEMS.put(resourceLocation, this);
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
