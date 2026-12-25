package com.github.stellarwind23.metallics.mixin;

import com.github.stellarwind23.metallics.content.block.redstone.MMeshGate;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FenceBlock.class)
public class FenceBlockMixin {

    @Inject(method = "connectsTo", at = @At("HEAD"), cancellable = true)
    private void connectsTo(BlockState state, boolean faceSolid, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        if(state.getBlock() instanceof MMeshGate && MMeshGate.connectsToDirection(state, direction)) {
            cir.setReturnValue(true);
        }
    }
}
