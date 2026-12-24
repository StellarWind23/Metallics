package com.github.stellarwind23.metallics.util.forge;

import com.github.stellarwind23.metallics.content.event.forge.WeatheringCopperHandler;
import net.minecraft.world.level.block.Block;

import java.util.HashMap;
import java.util.Map;

/**
 * Forge 1.20.1 has no oxidizable/waxable registry (vanilla's maps are immutable), so the pairs are stored here
 * and {@link WeatheringCopperHandler} reacts to honeycomb and axes.
 */
public class WeatheringPlatformImpl {

    public static final Map<Block, Block> PREVIOUS_BY_BLOCK = new HashMap<>();
    public static final Map<Block, Block> WAXABLES = new HashMap<>();
    public static final Map<Block, Block> WAX_OFF_BY_BLOCK = new HashMap<>();

    public static void registerOxidizable(Block from, Block to) {
        // Oxidizing itself is handled by MWeatheringCopper#getNext, only scraping needs the reverse lookup.
        PREVIOUS_BY_BLOCK.put(to, from);
    }

    public static void registerWaxable(Block from, Block to) {
        WAXABLES.put(from, to);
        WAX_OFF_BY_BLOCK.put(to, from);
    }
}
