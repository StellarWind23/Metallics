package com.github.stellarwind23.metallics.content.block.redstone;

import net.minecraft.core.BlockPos;
//? if <1.20.5 {
import net.minecraft.world.InteractionHand;
//?}
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;

public class MMeshTrapdoor extends TrapDoorBlock {

    public MMeshTrapdoor(BlockSetType blockSetType, Properties properties) {
        //? if >=1.20.5 {
        /*super(blockSetType, properties);
        *///?} else {
        super(properties, blockSetType);
        //?}
    }

    //? if >=1.20.5 {
    /*@Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult blockHitResult) {
        toggle(blockState, level, blockPos, player);
        return InteractionResult.SUCCESS;
    }
    *///?} else {
    @Override
    public InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        toggle(blockState, level, blockPos, player);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
    //?}

    private void toggle(BlockState blockState, Level level, BlockPos blockPos, Player player) {
        blockState = blockState.cycle(OPEN);
        level.setBlock(blockPos, blockState, 2);

        if (blockState.getValue(WATERLOGGED)) {
            level.scheduleTick(blockPos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        this.playSound(player, level, blockPos, (Boolean)blockState.getValue(OPEN));
    }
}
