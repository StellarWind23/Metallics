package com.github.stellarwind23.metallics.util;

import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.level.block.Block;

/**
 * Loader-specific hooks for oxidizing/waxing. Architectury swaps in the implementation:
 * fabric -> com.github.stellarwind23.metallics.util.fabric.WeatheringPlatformImpl
 * forge  -> com.github.stellarwind23.metallics.util.forge.WeatheringPlatformImpl
 */
public class WeatheringPlatform {

    @ExpectPlatform
    public static void registerOxidizable(Block from, Block to) {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static void registerWaxable(Block from, Block to) {
        throw new AssertionError();
    }
}
