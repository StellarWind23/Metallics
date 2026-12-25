package com.github.stellarwind23.metallics.content.block.redstone;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class MMeshTrapdoor extends TrapDoorBlock {

    public MMeshTrapdoor(BlockSetType blockSetType, Properties properties) {
        super(blockSetType, properties);
    }

    @Override
    protected @NonNull InteractionResult useWithoutItem(@NonNull BlockState blockState, @NonNull Level level, @NonNull BlockPos blockPos, @NonNull Player player, @NonNull BlockHitResult blockHitResult) {
        this.toggle(blockState, level, blockPos, player);
        return InteractionResult.SUCCESS;
    }

    private void toggle(BlockState blockState, Level level, BlockPos blockPos, @Nullable Player player) {
        BlockState blockState2 = blockState.cycle(OPEN);
        level.setBlock(blockPos, blockState2, 2);
        if (blockState2.getValue(WATERLOGGED)) {
            level.scheduleTick(blockPos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        this.playSound(player, level, blockPos, blockState2.getValue(OPEN));
    }
}
