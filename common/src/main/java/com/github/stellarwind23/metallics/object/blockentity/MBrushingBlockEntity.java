package com.github.stellarwind23.metallics.object.blockentity;

import com.github.stellarwind23.metallics.content.MetallicsBlockEntityTypes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MBrushingBlockEntity extends BlockEntity {

    private int brushCount;
    private long brushCountResetsAtTick;
    private long coolDownEndsAtTick;
    @Nullable
    private Block turnsInto = null;

    public MBrushingBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(MetallicsBlockEntityTypes.BRUSHABLE_BLOCK.get(), blockPos, blockState);
    }

    public boolean brush(int maxBrushes, long l, ServerLevel serverLevel) {

        this.brushCountResetsAtTick = l + 40L;
        if (l < this.coolDownEndsAtTick) {
            return false;
        } else {
            this.coolDownEndsAtTick = l + 10L;
            int i = this.getCompletionState();
            if (++this.brushCount >= maxBrushes) {
                this.brushingCompleted(serverLevel);
                return true;
            } else {
                serverLevel.scheduleTick(this.getBlockPos(), this.getBlockState().getBlock(), 2);
                int j = this.getCompletionState();
                if (i != j) {
                    BlockState blockState = this.getBlockState();
                    BlockState blockState2 = blockState.setValue(BlockStateProperties.DUSTED, j);
                    serverLevel.setBlock(this.getBlockPos(), blockState2, 3);
                }
                return false;
            }
        }
    }

    private void brushingCompleted(ServerLevel serverLevel) {
        BlockState blockState = this.getBlockState();
        serverLevel.levelEvent(3008, this.getBlockPos(), Block.getId(blockState));
        Block block = this.getBlockState().getBlock();
        Block block2;
        if (block instanceof MBrushable mBrushableBlock) {
            if(turnsInto == null) {
                turnsInto = serverLevel.registryAccess().lookup(Registries.BLOCK).orElseThrow().get(ResourceKey.create(Registries.BLOCK, mBrushableBlock.getTurnsInto())).orElseThrow().value();
            }
            block2 = this.turnsInto;
        } else {
            block2 = Blocks.AIR;
        }
        serverLevel.setBlock(this.worldPosition, block2.withPropertiesOf(blockState), 3);
    }

    public void checkReset(ServerLevel serverLevel) {
        // 1. Decay once the player has stopped brushing
        if (this.brushCount != 0 && serverLevel.getGameTime() >= this.brushCountResetsAtTick) {
            int i = this.getCompletionState();
            this.brushCount = Math.max(0, this.brushCount - 2);
            int j = this.getCompletionState();
            if (i != j) {
                serverLevel.setBlock(this.getBlockPos(), this.getBlockState().setValue(BlockStateProperties.DUSTED, j), 3);
            }
            this.brushCountResetsAtTick = serverLevel.getGameTime() + 4L;
        }

        // 2. Fully decayed: revert. Otherwise check again shortly
        if (this.brushCount == 0) {
            this.brushCountResetsAtTick = 0L;
            this.coolDownEndsAtTick = 0L;
            BlockState state = this.getBlockState();
            if (state.getBlock() instanceof MBrushable brushable) {
                serverLevel.setBlock(this.getBlockPos(),
                        brushable.getBrushableBlock().withPropertiesOf(state), 3);
            }
        } else {
            serverLevel.scheduleTick(this.getBlockPos(), this.getBlockState().getBlock(), 3);
        }
    }

    @Override
    public @NotNull CompoundTag getUpdateTag() {
        return super.getUpdateTag();
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    private int getCompletionState() {
        if (this.brushCount == 0) {
            return 0;
        } else if (this.brushCount < 3) {
            return 1;
        } else {
            return this.brushCount < 6 ? 2 : 3;
        }
    }
}
