package com.github.stellarwind23.metallics.util.fabric;

import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.world.level.block.Block;

public class WeatheringPlatformImpl {

    public static void registerOxidizable(Block from, Block to) {
        OxidizableBlocksRegistry.registerOxidizableBlockPair(from, to);
    }

    public static void registerWaxable(Block from, Block to) {
        OxidizableBlocksRegistry.registerWaxableBlockPair(from, to);
    }
}
