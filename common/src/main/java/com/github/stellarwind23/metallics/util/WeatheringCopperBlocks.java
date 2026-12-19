package com.github.stellarwind23.metallics.util;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper;

public record WeatheringCopperBlocks(WeatheringCopper unaffected, WeatheringCopper exposed, WeatheringCopper weathered, WeatheringCopper oxidized, Block waxedUnaffected, Block waxedExposed, Block waxedWeathered, Block waxedOxidized) {
}
