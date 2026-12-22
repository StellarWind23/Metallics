package com.github.stellarwind23.metallics.content.block.transparent;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings("deprecation")
public class MGlassSlab extends SlabBlock {

    public MGlassSlab(Properties properties) {
        super(properties);
    }

    @Override
    public boolean skipRendering(BlockState state, BlockState adjacent, Direction direction) {
        if (!adjacent.is(this)) return super.skipRendering(state, adjacent, direction);

        SlabType mine = state.getValue(TYPE);
        SlabType theirs = adjacent.getValue(TYPE);

        return switch (direction) {
            case UP -> mine != SlabType.BOTTOM && theirs != SlabType.TOP;    // the two halves touch
            case DOWN -> mine != SlabType.TOP && theirs != SlabType.BOTTOM;
            default -> theirs == SlabType.DOUBLE || theirs == mine;
        };
    }

    @Override
    public @NotNull VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty(); // camera passes through, like glass
    }

    @Override
    public float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return 1.0F;
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
        return state.getFluidState().isEmpty();
    }
}