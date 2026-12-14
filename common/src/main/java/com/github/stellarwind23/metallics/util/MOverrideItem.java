package com.github.stellarwind23.metallics.util;

import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record MOverrideItem<T extends Item>(T item, String modelType, Optional<String> textureOverride, Optional<String[]> tags) {

    public static List<MOverrideItem<?>> BLOCK_OVERRIDES = new ArrayList<>();

    public MOverrideItem {
        BLOCK_OVERRIDES.add(this);
    }
}
