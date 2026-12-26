package com.github.stellarwind23.metallics.content.block.redstone;

import java.util.EnumMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

/**
 * {@link net.minecraft.world.level.block.FenceGateBlock}
 */
public class MMeshGate extends HorizontalDirectionalBlock {

    //? if >=1.20.5 {
    /*public static final com.mojang.serialization.MapCodec<MMeshGate> CODEC = com.mojang.serialization.codecs.RecordCodecBuilder.mapCodec(instance -> instance.group(
            BlockSetType.CODEC.fieldOf("block_set_type").forGetter(MMeshGate::getBlockSetType),
            propertiesCodec()
    ).apply(instance, MMeshGate::new));

    @Override
    public @NotNull com.mojang.serialization.MapCodec<MMeshGate> codec() {
        return CODEC;
    }
    *///?}

    public static final BooleanProperty OPEN;
    public static final BooleanProperty POWERED;
    public static final BooleanProperty IN_WALL;
    private static final Map<Direction.Axis, VoxelShape> SHAPES;
    private static final Map<Direction.Axis, VoxelShape> SHAPES_WALL;
    private static final Map<Direction.Axis, VoxelShape> SHAPE_COLLISION;
    private static final Map<Direction.Axis, VoxelShape> SHAPE_SUPPORT;
    private static final Map<Direction.Axis, VoxelShape> SHAPE_OCCLUSION;
    private static final Map<Direction.Axis, VoxelShape> SHAPE_OCCLUSION_WALL;
    private final BlockSetType blockSetType;

    public MMeshGate(BlockSetType blockSetType, BlockBehaviour.Properties properties) {
        super(properties);
        this.blockSetType = blockSetType;
        this.registerDefaultState(this.stateDefinition.any().setValue(OPEN, false).setValue(POWERED, false).setValue(IN_WALL, false));
    }

    @Override
    public @NotNull VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        Direction.Axis axis = blockState.getValue(FACING).getAxis();
        return (blockState.getValue(IN_WALL) ? SHAPES_WALL : SHAPES).get(axis);
    }

    /**
     * Roughly based on {@link net.minecraft.world.level.block.WallBlock}
     */
    //? if >=1.21.2 {
    /*@Override
    public @NotNull BlockState updateShape(BlockState blockState, LevelReader levelAccessor, net.minecraft.world.level.ScheduledTickAccess ticks, BlockPos blockPos, Direction direction, BlockPos blockPos2, BlockState blockState2, net.minecraft.util.RandomSource random) {
        Direction.Axis axis = direction.getAxis();
        if (blockState.getValue(FACING).getClockWise().getAxis() != axis) {
            return super.updateShape(blockState, levelAccessor, ticks, blockPos, direction, blockPos2, blockState2, random);
        } else {
            boolean bl = this.isWall(blockState2) || this.isWall(levelAccessor.getBlockState(blockPos.relative(direction.getOpposite())));
            return blockState.setValue(IN_WALL, bl);
        }
    }
    *///?} else {
    @Override
    public @NotNull BlockState updateShape(BlockState blockState, Direction direction, BlockState blockState2, LevelAccessor levelAccessor, BlockPos blockPos, BlockPos blockPos2) {
        Direction.Axis axis = direction.getAxis();
        if (blockState.getValue(FACING).getClockWise().getAxis() != axis) {
            return super.updateShape(blockState, direction, blockState2, levelAccessor, blockPos, blockPos2);
        } else {
            boolean bl = this.isWall(blockState2) || this.isWall(levelAccessor.getBlockState(blockPos.relative(direction.getOpposite())));
            return blockState.setValue(IN_WALL, bl);
        }
    }
    //?}

    @Override
    public @NotNull VoxelShape getBlockSupportShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        Direction.Axis axis = blockState.getValue(FACING).getAxis();
        return blockState.getValue(OPEN) ? Shapes.empty() : SHAPE_SUPPORT.get(axis);
    }

    @Override
    public @NotNull VoxelShape getCollisionShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        Direction.Axis axis = blockState.getValue(FACING).getAxis();
        return blockState.getValue(OPEN) ? Shapes.empty() : SHAPE_COLLISION.get(axis);
    }

    //? if >=1.21.2 {
    /*@Override
    public @NotNull VoxelShape getOcclusionShape(BlockState blockState) {
    *///?} else {
    @Override
    public @NotNull VoxelShape getOcclusionShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
    //?}
        Direction.Axis axis = blockState.getValue(FACING).getAxis();
        return (blockState.getValue(IN_WALL) ? SHAPE_OCCLUSION_WALL : SHAPE_OCCLUSION).get(axis);
    }

    //? if >=1.20.5 {
    /*@Override
    public boolean isPathfindable(BlockState blockState, PathComputationType pathComputationType) {
    *///?} else {
    @Override
    public boolean isPathfindable(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, PathComputationType pathComputationType) {
    //?}
        switch (pathComputationType) {
            case LAND, AIR -> {
                return blockState.getValue(OPEN);
            }
            default -> {
                return false;
            }
        }
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        Level level = blockPlaceContext.getLevel();
        BlockPos blockPos = blockPlaceContext.getClickedPos();
        boolean bl = level.hasNeighborSignal(blockPos);
        Direction direction = blockPlaceContext.getHorizontalDirection();
        Direction.Axis axis = direction.getAxis();
        boolean bl2 = axis == Axis.Z && (this.isWall(level.getBlockState(blockPos.west())) || this.isWall(level.getBlockState(blockPos.east()))) || axis == Axis.X && (this.isWall(level.getBlockState(blockPos.north())) || this.isWall(level.getBlockState(blockPos.south())));
        return this.defaultBlockState().setValue(FACING, direction).setValue(OPEN, bl).setValue(POWERED, bl).setValue(IN_WALL, bl2);
    }

    public BlockSetType getBlockSetType() {
        return this.blockSetType;
    }

    private boolean isWall(BlockState blockState) {
        return blockState.is(BlockTags.WALLS);
    }

    //? if >=1.20.5 {
    /*@Override
    public @NotNull InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult blockHitResult) {
    *///?} else {
    @Override
    public @NotNull InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
    //?}
        if (blockState.getValue(OPEN)) {
            blockState = blockState.setValue(OPEN, false);
            level.setBlock(blockPos, blockState, 10);
        } else {
            Direction direction = player.getDirection();
            if (blockState.getValue(FACING) == direction.getOpposite()) {
                blockState = blockState.setValue(FACING, direction);
            }

            blockState = blockState.setValue(OPEN, true);
            level.setBlock(blockPos, blockState, 10);
        }

        boolean bl = blockState.getValue(OPEN);
        level.playSound(player, blockPos, bl ? this.blockSetType.trapdoorOpen() : this.blockSetType.trapdoorClose(), SoundSource.BLOCKS, 1.0F, level.getRandom().nextFloat() * 0.1F + 0.9F);
        level.gameEvent(player, bl ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, blockPos);
        //? if >=1.21.2 {
        /*return InteractionResult.SUCCESS;
        *///?} else {
        return InteractionResult.sidedSuccess(level.isClientSide);
        //?}
    }

    // Wind charges toggle the gate
    //? if >=1.21.2 {
    /*@Override
    public void onExplosionHit(BlockState blockState, net.minecraft.server.level.ServerLevel level, BlockPos blockPos, net.minecraft.world.level.Explosion explosion, java.util.function.BiConsumer<net.minecraft.world.item.ItemStack, BlockPos> drops) {
        if (explosion.canTriggerBlocks() && !blockState.getValue(POWERED)) toggleFromExplosion(blockState, level, blockPos);
        super.onExplosionHit(blockState, level, blockPos, explosion, drops);
    }
    *///?} else if >=1.21 {
    /*@Override
    public void onExplosionHit(BlockState blockState, Level level, BlockPos blockPos, net.minecraft.world.level.Explosion explosion, java.util.function.BiConsumer<net.minecraft.world.item.ItemStack, BlockPos> drops) {
        if (explosion.canTriggerBlocks() && !blockState.getValue(POWERED)) toggleFromExplosion(blockState, level, blockPos);
        super.onExplosionHit(blockState, level, blockPos, explosion, drops);
    }
    *///?} else if >=1.20.5 {
    /*@Override
    public void onExplosionHit(BlockState blockState, Level level, BlockPos blockPos, net.minecraft.world.level.Explosion explosion, java.util.function.BiConsumer<net.minecraft.world.item.ItemStack, BlockPos> drops) {
        if (explosion.getBlockInteraction() == net.minecraft.world.level.Explosion.BlockInteraction.TRIGGER_BLOCK && !level.isClientSide() && !blockState.getValue(POWERED)) toggleFromExplosion(blockState, level, blockPos);
        super.onExplosionHit(blockState, level, blockPos, explosion, drops);
    }
    *///?}

    //? if >=1.20.5 {
    /*private void toggleFromExplosion(BlockState blockState, Level level, BlockPos blockPos) {
        boolean wasOpen = blockState.getValue(OPEN);
        level.setBlockAndUpdate(blockPos, blockState.setValue(OPEN, !wasOpen));
        level.playSound(null, blockPos, wasOpen ? this.blockSetType.trapdoorClose() : this.blockSetType.trapdoorOpen(), SoundSource.BLOCKS, 1.0F, level.getRandom().nextFloat() * 0.1F + 0.9F);
        level.gameEvent(wasOpen ? GameEvent.BLOCK_CLOSE : GameEvent.BLOCK_OPEN, blockPos, GameEvent.Context.of(blockState));
    }
    *///?}

    //? if >=1.21.2 {
    /*@Override
    public void neighborChanged(BlockState blockState, Level level, BlockPos blockPos, Block block, net.minecraft.world.level.redstone.Orientation orientation, boolean bl) {
    *///?} else {
    @Override
    public void neighborChanged(BlockState blockState, Level level, BlockPos blockPos, Block block, BlockPos neighborPos, boolean bl) {
    //?}
        if (!level.isClientSide()) {
            boolean bl2 = level.hasNeighborSignal(blockPos);
            if (blockState.getValue(POWERED) != bl2) {
                level.setBlock(blockPos, blockState.setValue(POWERED, bl2).setValue(OPEN, bl2), 2);
                if (blockState.getValue(OPEN) != bl2) {
                    level.playSound(null, blockPos, bl2 ? this.blockSetType.trapdoorOpen() : this.blockSetType.trapdoorClose(), SoundSource.BLOCKS, 1.0F, level.getRandom().nextFloat() * 0.1F + 0.9F);
                    level.gameEvent(null, bl2 ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, blockPos);
                }
            }

        }
    }

    @Override
    public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, OPEN, POWERED, IN_WALL);
    }

    public static boolean connectsToDirection(BlockState blockState, Direction direction) {
        return blockState.getValue(FACING).getAxis() == direction.getClockWise().getAxis();
    }

    /** 1.21.1 has no Shapes.rotateHorizontalAxis, so each axis' shape is written out by hand (like vanilla's FenceGateBlock). */
    private static Map<Direction.Axis, VoxelShape> axes(VoxelShape z, VoxelShape x) {
        Map<Direction.Axis, VoxelShape> map = new EnumMap<>(Direction.Axis.class);
        map.put(Direction.Axis.Z, z);
        map.put(Direction.Axis.X, x);
        return map;
    }

    static {
        OPEN = BlockStateProperties.OPEN;
        POWERED = BlockStateProperties.POWERED;
        IN_WALL = BlockStateProperties.IN_WALL;
        //                 facing N/S (thin in Z)                facing E/W (thin in X)
        SHAPES          = axes(Block.box(0, 0, 7, 16, 16, 9),  Block.box(7, 0, 0, 9, 16, 16));
        SHAPES_WALL     = axes(Block.box(0, 0, 7, 16, 13, 9),  Block.box(7, 0, 0, 9, 13, 16));
        SHAPE_COLLISION = axes(Block.box(0, 0, 7, 16, 24, 9),  Block.box(7, 0, 0, 9, 24, 16));
        SHAPE_SUPPORT   = axes(Block.box(0, 5, 7, 16, 24, 9),  Block.box(7, 5, 0, 9, 24, 16));
        SHAPE_OCCLUSION = axes(
                Shapes.or(Block.box(0, 5, 7, 2, 16, 9), Block.box(14, 5, 7, 16, 16, 9)),
                Shapes.or(Block.box(7, 5, 0, 9, 16, 2), Block.box(7, 5, 14, 9, 16, 16)));
        SHAPE_OCCLUSION_WALL = axes(
                SHAPE_OCCLUSION.get(Direction.Axis.Z).move(0, -0.1875, 0).optimize(),
                SHAPE_OCCLUSION.get(Direction.Axis.X).move(0, -0.1875, 0).optimize());
    }
}
