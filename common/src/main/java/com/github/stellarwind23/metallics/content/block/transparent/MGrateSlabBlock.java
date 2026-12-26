package com.github.stellarwind23.metallics.content.block.transparent;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;

/**
 * A {@link SlabBlock} that, like a grate, can hold water even as a double slab.
 */
public class MGrateSlabBlock extends SlabBlock {

    public MGrateSlabBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean water = context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER;
        // vanilla always dries out a double slab, so set it again afterwards
        return super.getStateForPlacement(context).setValue(WATERLOGGED, water);
    }

    @Override
    //? if >=1.21.11 {
    /*public boolean canPlaceLiquid(net.minecraft.world.entity.LivingEntity entity, BlockGetter level, BlockPos pos, BlockState state, Fluid fluid) {
    *///?} else if >=1.20.5 {
    /*public boolean canPlaceLiquid(net.minecraft.world.entity.player.Player player, BlockGetter level, BlockPos pos, BlockState state, Fluid fluid) {
    *///?} else {
    public boolean canPlaceLiquid(BlockGetter level, BlockPos pos, BlockState state, Fluid fluid) {
    //?}
        return fluid == Fluids.WATER;
    }

    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluid) {
        if (state.getValue(WATERLOGGED) || fluid.getType() != Fluids.WATER) return false;
        if (!level.isClientSide()) {
            level.setBlock(pos, state.setValue(WATERLOGGED, true), 3);
            level.scheduleTick(pos, fluid.getType(), fluid.getType().getTickDelay(level));
        }
        return true;
    }

    @Override
    public boolean skipRendering(@NotNull BlockState state, BlockState adjacentState, @NotNull Direction direction) {
        if (!adjacentState.is(this)) return super.skipRendering(state, adjacentState, direction);

        SlabType mine = state.getValue(TYPE);
        SlabType theirs = adjacentState.getValue(TYPE);

        return switch (direction) {
            case UP, DOWN -> false;                                   // always draw the seam, even against another grate slab
            default -> theirs == SlabType.DOUBLE || theirs == mine;   // sides stay as they are
        };
    }
}
