package com.github.stellarwind23.metallics.content.block;

import com.github.stellarwind23.metallics.util.WeatheringCopperBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public interface MWeatheringCopper extends WeatheringCopper {

    //? if <1.21 {
    @Override
    default @NotNull Optional<BlockState> getNext(BlockState state) {
        return WeatheringCopperBlocks.getNextBlock(state.getBlock())
                .map(next -> next.withPropertiesOf(state));
    }
    //?}

    default void weather(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        //? if <1.20.5 {
        this.applyChangeOverTime(state, level, pos, random);
        //?} else {
        /*this.changeOverTime(state, level, pos, random);
         *///?}
    }
}
