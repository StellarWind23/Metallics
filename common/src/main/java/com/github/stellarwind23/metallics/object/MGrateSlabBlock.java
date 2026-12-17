package com.github.stellarwind23.metallics.object;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

/**
 * <p>Kind of a mix between:<p/>
 * {@link WaterloggedTransparentBlock} {@link SlabBlock}
 *
 * <p>Using:<p/>
 * {@link TransparentBlock} {@link SimpleWaterloggedBlock}
 */
public class MGrateSlabBlock extends TransparentBlock implements GrateFluidHolder {
    public static final MapCodec<MGrateSlabBlock> CODEC = simpleCodec(MGrateSlabBlock::new);
    public static final EnumProperty<SlabType> TYPE;
    private static final VoxelShape SHAPE_BOTTOM;
    private static final VoxelShape SHAPE_TOP;

    static {
        TYPE = BlockStateProperties.SLAB_TYPE;
        SHAPE_BOTTOM = Block.column(16.0F, 0.0F, 8.0F);
        SHAPE_TOP = Block.column(16.0F, 8.0F, 16.0F);
    }

    public @NonNull MapCodec<? extends MGrateSlabBlock> codec() {
        return CODEC;
    }

    public MGrateSlabBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(TYPE, SlabType.BOTTOM).setValue(FLUID, GrateFluidState.NONE));
    }

    protected boolean useShapeForLightOcclusion(BlockState blockState) {
        return blockState.getValue(TYPE) != SlabType.DOUBLE;
    }

    @Override
    protected boolean skipRendering(@NonNull BlockState state, BlockState adjacentState, @NonNull Direction direction) {
        if (!adjacentState.is(this)) return super.skipRendering(state, adjacentState, direction);

        SlabType mine = state.getValue(TYPE);
        SlabType theirs = adjacentState.getValue(TYPE);

        return switch (direction) {
            case UP, DOWN -> false;                                   // always draw the seam, even against another grate slab
            default -> theirs == SlabType.DOUBLE || theirs == mine;   // sides stay as they are
        };
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TYPE, FLUID);
    }

    protected @NonNull VoxelShape getShape(BlockState blockState, @NonNull BlockGetter blockGetter, @NonNull BlockPos blockPos, @NonNull CollisionContext collisionContext) {
        VoxelShape var10000;
        switch (blockState.getValue(TYPE)) {
            case TOP -> var10000 = SHAPE_TOP;
            case BOTTOM -> var10000 = SHAPE_BOTTOM;
            case DOUBLE -> var10000 = Shapes.block();
            default -> throw new MatchException(null, null);
        }

        return var10000;
    }

    public @Nullable BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        BlockPos blockPos = blockPlaceContext.getClickedPos();
        BlockState blockState = blockPlaceContext.getLevel().getBlockState(blockPos);
        FluidState fluidState = blockPlaceContext.getLevel().getFluidState(blockPos);
        if (blockState.is(this)) {
            return withFluid(blockState.setValue(TYPE, SlabType.DOUBLE), fluidState);
        } else {
            BlockState blockState2 = withFluid(this.defaultBlockState().setValue(TYPE, SlabType.BOTTOM), fluidState);
            Direction direction = blockPlaceContext.getClickedFace();
            return direction != Direction.DOWN && (direction == Direction.UP || !(blockPlaceContext.getClickLocation().y - (double)blockPos.getY() > (double)0.5F)) ? blockState2 : blockState2.setValue(TYPE, SlabType.TOP);
        }
    }

    protected boolean canBeReplaced(BlockState blockState, BlockPlaceContext blockPlaceContext) {
        ItemStack itemStack = blockPlaceContext.getItemInHand();
        SlabType slabType = blockState.getValue(TYPE);
        if (slabType != SlabType.DOUBLE && itemStack.is(this.asItem())) {
            if (blockPlaceContext.replacingClickedOnBlock()) {
                boolean bl = blockPlaceContext.getClickLocation().y - (double)blockPlaceContext.getClickedPos().getY() > (double)0.5F;
                Direction direction = blockPlaceContext.getClickedFace();
                if (slabType == SlabType.BOTTOM) {
                    return direction == Direction.UP || bl && direction.getAxis().isHorizontal();
                } else {
                    return direction == Direction.DOWN || !bl && direction.getAxis().isHorizontal();
                }
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    protected @NonNull FluidState getFluidState(BlockState blockState) {
        return blockState.getValue(FLUID).toFluidState();
    }

    protected @NonNull BlockState updateShape(BlockState blockState, @NonNull LevelReader levelReader, @NonNull ScheduledTickAccess scheduledTickAccess, @NonNull BlockPos blockPos, @NonNull Direction direction, @NonNull BlockPos blockPos2, @NonNull BlockState blockState2, @NonNull RandomSource randomSource) {
        FluidState fluid = blockState.getFluidState();
        if (!fluid.isEmpty()) {
            scheduledTickAccess.scheduleTick(blockPos, fluid.getType(), fluid.getType().getTickDelay(levelReader));
        }
        return super.updateShape(blockState, levelReader, scheduledTickAccess, blockPos, direction, blockPos2, blockState2, randomSource);
    }

    protected boolean isPathfindable(@NonNull BlockState blockState, PathComputationType pathComputationType) {
        switch (pathComputationType) {
            case LAND -> {
                return blockState.getValue(TYPE).equals(SlabType.DOUBLE);
            }
            case WATER -> {
                return blockState.getFluidState().is(FluidTags.WATER);
            }
            default -> {
                return false;
            }
        }
    }
}
