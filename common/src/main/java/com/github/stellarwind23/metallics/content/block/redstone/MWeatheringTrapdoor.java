package com.github.stellarwind23.metallics.content.block.redstone;

import com.github.stellarwind23.metallics.content.block.MWeatheringCopper;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import org.jetbrains.annotations.NotNull;

public class MWeatheringTrapdoor extends TrapDoorBlock implements MWeatheringCopper {

    private final WeatherState weatherState;

    public MWeatheringTrapdoor(BlockSetType blockSetType, Properties properties, WeatherState weatherState) {
        //? if >=1.20.5 {
        /*super(blockSetType, properties);
        *///?} else {
        super(properties, blockSetType);
        //?}
        this.weatherState = weatherState;
    }

    @Override
    public @NotNull WeatherState getAge() {
        return this.weatherState;
    }

    public void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        this.weather(blockState, serverLevel, blockPos, randomSource);
    }

    @Override
    public boolean isRandomlyTicking(BlockState blockState) {
        return this.getNext(blockState).isPresent();
    }
}
