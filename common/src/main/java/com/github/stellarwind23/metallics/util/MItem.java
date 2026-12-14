package com.github.stellarwind23.metallics.util;

import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public record MItem<T extends Item>(String modelType, Optional<String> textureOverride, Optional<String[]> tags, Function<Item.Properties, T> itemConstructor) {

    public static final List<MItem<?>> MOD_ITEMS = new ArrayList<>();
    public static final HashMap<MItem<?>, Item> REGISTERED_MOD_ITEMS = new HashMap<>();

    public MItem {
        MOD_ITEMS.add(this);
    }

    public static <I extends Item> MItem<I> normal(String modelType, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.empty(), Optional.empty(), itemConstructor);
    }

    public static <I extends Item> MItem<I> normalWithProps(String modelType, Function<Item.Properties, I> itemConstructor, Item.Properties feedInProps) {
        return new MItem<>(modelType, Optional.empty(), Optional.empty(), itemConstructor);
    }

    public static <I extends Item> MItem<I> normalWithTags(String modelType, String[] tags, Function<Item.Properties, I> itemConstructor) {
        return new MItem<>(modelType, Optional.empty(), Optional.of(tags), itemConstructor);
    }
}