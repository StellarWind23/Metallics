package com.github.stellarwind23.metallics.util;

import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record MOverrideBlock<T extends Block>(T block, String modelType, Optional<String> textureOverride, Optional<String[]> tags) {

    public static List<MOverrideBlock<?>> BLOCK_OVERRIDES = new ArrayList<>();

    public MOverrideBlock {
        BLOCK_OVERRIDES.add(this);
    }
}
