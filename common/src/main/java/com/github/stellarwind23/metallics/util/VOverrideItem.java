package com.github.stellarwind23.metallics.util;

import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record VOverrideItem<T extends Item>(T item, String modelType, Optional<String> textureOverride, Optional<String[]> tags) {

    public static List<VOverrideItem<?>> BLOCK_OVERRIDES = new ArrayList<>();

    public VOverrideItem {
        BLOCK_OVERRIDES.add(this);
    }
}
