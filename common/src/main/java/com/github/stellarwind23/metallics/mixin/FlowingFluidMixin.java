package com.github.stellarwind23.metallics.mixin;

import com.github.stellarwind23.metallics.object.GrateFluidHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Makes fluids treat {@link GrateFluidHolder} blocks as if they weren't there:
 * <ul>
 *   <li>their collision shape is ignored when checking if fluid can pass a wall, and</li>
 *   <li>the fluid tick updates the fluid inside them, instead of replacing the block with air or a fluid block.</li>
 * </ul>
 */
@Mixin(FlowingFluid.class)
public abstract class FlowingFluidMixin {

    @Shadow
    protected abstract FluidState getNewLiquid(ServerLevel serverLevel, BlockPos blockPos, BlockState blockState);

    @Shadow
    protected abstract int getSpreadDelay(net.minecraft.world.level.Level level, BlockPos blockPos, FluidState fluidState, FluidState fluidState2);

    @Shadow
    protected abstract void spread(ServerLevel serverLevel, BlockPos blockPos, BlockState blockState, FluidState fluidState);

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void metallics$tickGrate(ServerLevel serverLevel, BlockPos blockPos, BlockState state, FluidState fluidState, CallbackInfo ci) {
        if (!(state.getBlock() instanceof GrateFluidHolder holder)) return;
        ci.cancel();

        if (!fluidState.isSource()) {
            FluidState newState = this.getNewLiquid(serverLevel, blockPos, state);
            int delay = this.getSpreadDelay(serverLevel, blockPos, fluidState, newState);

            if (newState.isEmpty()) {
                // Dried up. Clear the fluid but never the grate
                fluidState = newState;
                serverLevel.setBlock(blockPos, holder.withFluid(state, newState), 3);
                state = serverLevel.getBlockState(blockPos);
            } else if (!newState.equals(fluidState)) {
                fluidState = newState;
                state = holder.withFluid(state, newState);
                serverLevel.setBlock(blockPos, state, 3);
                serverLevel.scheduleTick(blockPos, newState.getType(), delay);
                serverLevel.updateNeighborsAt(blockPos, state.getBlock());
            }
        }

        if (!fluidState.isEmpty()) {
            this.spread(serverLevel, blockPos, state, fluidState);
        }
    }

    /** Both of canPassThroughWall's shape lookups: a grate doesn't block fluid, other blocks still do. */
    @Redirect(method = "canPassThroughWall",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/shapes/VoxelShape;"))
    private static VoxelShape metallics$ignoreGrateShape(BlockState state, BlockGetter getter, BlockPos pos) {
        return state.getBlock() instanceof GrateFluidHolder ? Shapes.empty() : state.getCollisionShape(getter, pos);
    }
}
