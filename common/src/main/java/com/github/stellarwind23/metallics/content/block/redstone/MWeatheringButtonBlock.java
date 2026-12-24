package com.github.stellarwind23.metallics.content.block.redstone;

import com.github.stellarwind23.metallics.content.block.MWeatheringCopper;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import org.jetbrains.annotations.NotNull;


public class MWeatheringButtonBlock extends ButtonBlock implements MWeatheringCopper {

    public WeatherState weatherState;

    public MWeatheringButtonBlock(BlockSetType blockSetType, int i, Properties properties, WeatherState weatherState) {
        super(properties, blockSetType, i, false);
        this.weatherState = weatherState;
    }

    @Override
    public @NotNull WeatherState getAge() {
        return this.weatherState;
    }

    @Override
    @SuppressWarnings("deprecation")
    public void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        this.applyChangeOverTime(blockState, serverLevel, blockPos, randomSource);
    }

    @Override
    public boolean isRandomlyTicking(BlockState blockState) {
        return this.getNext(blockState).isPresent();
    }
}
