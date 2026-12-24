package com.github.stellarwind23.metallics.content.block;

import com.github.stellarwind23.metallics.util.WeatheringCopperBlocks;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public interface MWeatheringCopper extends WeatheringCopper {

    @Override
    default @NotNull Optional<BlockState> getNext(BlockState state) {
        return WeatheringCopperBlocks.getNextBlock(state.getBlock())
                .map(next -> next.withPropertiesOf(state));
    }
}
