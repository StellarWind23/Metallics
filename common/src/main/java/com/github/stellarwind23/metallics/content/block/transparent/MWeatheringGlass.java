package com.github.stellarwind23.metallics.content.block.transparent;

import com.github.stellarwind23.metallics.content.block.MWeatheringCopper;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
//? if >=1.20.5 {
/*import net.minecraft.world.level.block.TransparentBlock;
*///?} else {
import net.minecraft.world.level.block.GlassBlock;
//?}
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

//? if >=1.20.5 {
/*public class MWeatheringGlass extends TransparentBlock implements MWeatheringCopper {
*///?} else {
public class MWeatheringGlass extends GlassBlock implements MWeatheringCopper {
//?}

    private final WeatherState weatherState;

    public MWeatheringGlass(Properties properties, WeatherState weatherState) {
        super(properties);
        this.weatherState = weatherState;
    }

    @Override
    public @NotNull WeatherState getAge() {
        return this.weatherState;
    }

    @Override
    public void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        this.weather(blockState, serverLevel, blockPos, randomSource);
    }

    @Override
    public boolean isRandomlyTicking(BlockState blockState) {
        return this.getNext(blockState).isPresent();
    }
}
