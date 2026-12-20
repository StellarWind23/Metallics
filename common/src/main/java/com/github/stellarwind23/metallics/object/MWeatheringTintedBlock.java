package com.github.stellarwind23.metallics.object;

import com.github.stellarwind23.metallics.content.MetallicsBlocks;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.object.util.MWeatheringCopper;
import com.github.stellarwind23.metallics.util.WeatheringCopperBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TintedGlassBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class MWeatheringTintedBlock extends TintedGlassBlock implements MWeatheringCopper {

    public WeatherState weatherState;

    public MWeatheringTintedBlock(Properties properties, WeatherState weatherState) {
        super(properties);
        this.weatherState = weatherState;
    }

    @Override
    public @NotNull WeatherState getAge() {
        return this.weatherState;
    }

    @Override
    public void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        this.changeOverTime(blockState, serverLevel, blockPos, randomSource);
    }

    @Override
    public boolean isRandomlyTicking(BlockState blockState) {
        return this.getNext(blockState).isPresent();
    }
}
