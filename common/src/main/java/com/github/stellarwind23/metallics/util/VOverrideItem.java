package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** A vanilla item whose look this mod replaces (item models are written to {@code metallics:item/<vanilla path>}). */
public record VOverrideItem<T extends Item>(T item, String modelType, ResourceLocation textureOverride, Optional<String[]> tags) {

    public static final List<VOverrideItem<?>> ITEM_OVERRIDES = new ArrayList<>();

    public VOverrideItem {
        ITEM_OVERRIDES.add(this);
    }

    public static <I extends Item> VOverrideItem<I> of(I item, String modelType, ResourceLocation textureOverride) {
        return new VOverrideItem<>(item, modelType, textureOverride, Optional.empty());
    }

    @Override
    public boolean equals(Object o) {
        return this == o;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this);
    }

    boolean literal() {
        return textureOverride.getPath().startsWith("block/");
    }

    /** True if the override names another block whose models / textures are used. */
    boolean reuses() {
        return !literal();
    }
}
