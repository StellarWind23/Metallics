package com.github.stellarwind23.metallics.object;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

/**
 * A block that holds a fluid of any level (water or lava) in its {@link #FLUID} property and lets fluids flow through it,
 * as if the block wasn't there. Blocks using this have to
 * <ul>
 *   <li>add {@link #FLUID} to their state definition,</li>
 *   <li>return {@code state.getValue(FLUID).toFluidState()} from {@code getFluidState},</li>
 *   <li>schedule a fluid tick from {@code updateShape} when they hold a fluid.</li>
 * </ul>
 * The {@code FlowingFluidMixin} makes the fluid code treat these blocks as air, both for their collision shape and for the ticks.
 */
public interface GrateFluidHolder extends BucketPickup, LiquidBlockContainer {

    EnumProperty<GrateFluidState> FLUID = EnumProperty.create("fluid", GrateFluidState.class);

    /** The state with this fluid in it, or without any if it can't be held. */
    default BlockState withFluid(BlockState state, FluidState fluidState) {
        GrateFluidState fluid = GrateFluidState.from(fluidState);
        return state.setValue(FLUID, fluid == null ? GrateFluidState.NONE : fluid);
    }

    @Override
    default boolean canPlaceLiquid(@Nullable LivingEntity livingEntity, @NonNull BlockGetter blockGetter, @NonNull BlockPos blockPos, BlockState blockState, @NonNull Fluid fluid) {
        if (!GrateFluidState.supports(fluid)) return false;

        GrateFluidState current = blockState.getValue(FLUID);
        // Empty, or the same fluid that isn't a source yet (a bucket can turn it into one). A different fluid doesn't mix.
        return current.isEmpty() || (!current.isSource() && current.fluid().isSame(fluid));
    }

    @Override
    default boolean placeLiquid(@NonNull LevelAccessor levelAccessor, @NonNull BlockPos blockPos, @NonNull BlockState blockState, @NonNull FluidState fluidState) {
        GrateFluidState fluid = GrateFluidState.from(fluidState);
        if (fluid == null || fluid.isEmpty() || !canPlaceLiquid(null, levelAccessor, blockPos, blockState, fluidState.getType())) return false;

        if (!levelAccessor.isClientSide()) {
            levelAccessor.setBlock(blockPos, blockState.setValue(FLUID, fluid), 3);
            levelAccessor.scheduleTick(blockPos, fluidState.getType(), fluidState.getType().getTickDelay(levelAccessor));
        }
        return true;
    }

    @Override
    default @NonNull ItemStack pickupBlock(@Nullable LivingEntity livingEntity, @NonNull LevelAccessor levelAccessor, @NonNull BlockPos blockPos, BlockState blockState) {
        GrateFluidState current = blockState.getValue(FLUID);
        // Only a full source fits in a bucket, flowing fluid can't be picked up
        if (!current.isSource()) return ItemStack.EMPTY;

        levelAccessor.setBlock(blockPos, blockState.setValue(FLUID, GrateFluidState.NONE), 3);
        return new ItemStack(current.fluid().getBucket());
    }

    @Override
    default @NonNull Optional<SoundEvent> getPickupSound() {
        return Fluids.WATER.getPickupSound();
    }
}
