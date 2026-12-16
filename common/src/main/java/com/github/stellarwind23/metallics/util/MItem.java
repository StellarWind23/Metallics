package com.github.stellarwind23.metallics.util;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.Optional;
import java.util.function.Function;

/**
 * One item of the mod (or a vanilla item the mod re-textures), see {@link MBlock}.
 * {@code textureOverride} is a plain id: {@code metallics:lantern} means the texture {@code metallics:item/lantern}.
 * Equality is by identity.
 */
public record MItem<T extends Item>(String modelType, Optional<ResourceLocation> textureOverride, Optional<ResourceLocation> reuseModel, Optional<String[]> tags, MItemSource<T> itemSource) {

    public static final BiMap<ResourceLocation, MItem<?>> MOD_ITEMS = HashBiMap.create();
    public static final HashMap<MItem<?>, Item> REGISTERED_MOD_ITEMS = new HashMap<>();

    public static <I extends Item> MItem<I> normal(String modelType, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.empty(), Optional.empty(), Optional.empty(), new MItemSource.C<>(itemConstructor));
    }

    public static <I extends Item> MItem<I> normalWithTags(String modelType, String[] tags, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.empty(), Optional.empty(), Optional.of(tags), new MItemSource.C<>(itemConstructor));
    }

    /** A vanilla item this mod re-textures. */
    public static <I extends Item> MItem<I> vanillaOverride(String modelType, I instance) {
        return new MItem<>(modelType, Optional.empty(), Optional.empty(), Optional.empty(), new MItemSource.I<>(instance));
    }

    public MItem<T> texture(ResourceLocation id) {
        return new MItem<>(modelType, Optional.of(id), reuseModel, tags, itemSource);
    }

    /**
     * Don't generate models for this item, point its item entry at the models of the block {@code id} instead
     */
    public MItem<T> reusing(ResourceLocation id) {
        return new MItem<>(modelType, textureOverride, Optional.of(id), tags, itemSource);
    }

    /** Known from the moment the item is declared, the instance only exists once the registry event ran ({@link #setInstance}). */
    public void declare(ResourceLocation resourceLocation) {
        MOD_ITEMS.put(resourceLocation, this);
    }

    public void setInstance(T item) {
        REGISTERED_MOD_ITEMS.put(this, item);
    }

    public void handOverInstance(ResourceLocation resourceLocation, T item) {
        declare(resourceLocation);
        setInstance(item);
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
