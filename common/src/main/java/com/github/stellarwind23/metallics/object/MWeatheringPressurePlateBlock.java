package com.github.stellarwind23.metallics.object;

import com.github.stellarwind23.metallics.object.util.MWeatheringCopper;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import org.jetbrains.annotations.NotNull;

public class MWeatheringPressurePlateBlock extends PressurePlateBlock implements MWeatheringCopper {

    public WeatherState weatherState;

    public MWeatheringPressurePlateBlock(BlockSetType blockSetType, Sensitivity sensitivity, Properties properties, WeatherState weatherState) {
        super(sensitivity, properties, blockSetType);
        this.weatherState = weatherState;
    }

    @Override
    public @NotNull WeatherState getAge() {
        return this.weatherState;
    }

    @Override
    @SuppressWarnings("deprecation")
    public void randomTick( BlockState blockState,  ServerLevel serverLevel,  BlockPos blockPos,  RandomSource randomSource) {
        this.applyChangeOverTime(blockState, serverLevel, blockPos, randomSource);
    }

    @Override
    public boolean isRandomlyTicking(BlockState blockState) {
        return this.getNext(blockState).isPresent();
    }
}
