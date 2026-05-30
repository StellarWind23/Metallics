package com.github.stellarwind22.metallics.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import oshi.util.tuples.Pair;

import java.util.*;
import java.util.function.Function;

public record MBlock<T extends Block>(String modelType, Function<BlockBehaviour.Properties, T> blockConstructor, Optional<BlockBehaviour.Properties> feedInProps) {

    public static final List<MBlock<?>> MOD_BLOCKS = new ArrayList<>();
    public static final HashMap<MBlock<?>, Pair<ResourceLocation, Block>> REGISTERED_MOD_BLOCKS = new HashMap<>();

    public MBlock {
        MOD_BLOCKS.add(this);
    }
}