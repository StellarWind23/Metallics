package com.github.stellarwind23.metallics.object;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import static com.github.stellarwind23.metallics.object.MMeshGate.POWERED;

public class MWeatheringStainedGlassPane extends StainedGlassPaneBlock implements WeatheringCopper {

    public WeatherState weatherState;

    public MWeatheringStainedGlassPane(DyeColor dyeColor, Properties properties, WeatherState weatherState) {
        super(dyeColor, properties);
        this.weatherState = weatherState;
    }

    @Override
    public @NotNull WeatherState getAge() {
        return this.weatherState;
    }

    public void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        this.changeOverTime(blockState, serverLevel, blockPos, randomSource);
    }

    public boolean isRandomlyTicking(BlockState blockState) {
        return WeatheringCopper.getNext(blockState.getBlock()).isPresent() && !blockState.getValue(POWERED);
    }
}
