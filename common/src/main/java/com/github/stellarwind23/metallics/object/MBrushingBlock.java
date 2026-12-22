package com.github.stellarwind23.metallics.object;

import com.github.stellarwind23.metallics.object.blockentity.MBrushable;
import com.github.stellarwind23.metallics.object.blockentity.MBrushingBlockEntity;
import com.github.stellarwind23.metallics.util.MBlockSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

@SuppressWarnings("deprecation")
public class MBrushingBlock extends BaseEntityBlock implements MBrushable {

    private final int tickDelay;
    private final int brushesToComplete;
    private final ResourceLocation turnsInto;
    private final SoundEvent brushSound;
    private final SoundEvent brushCompletedSound;

    private static final IntegerProperty DUSTED;
    private final MBlockSource<?> originalBlock;

    public MBrushingBlock(MBlockSource<?> originalBlock, int tickDelay, int brushesToComplete, ResourceLocation turnsInto, SoundEvent brushSound, SoundEvent brushCompletedSound, Properties properties) {
        super(properties);
        this.tickDelay = tickDelay;
        this.brushesToComplete = brushesToComplete;
        this.turnsInto = turnsInto;
        this.brushSound = brushSound;
        this.brushCompletedSound = brushCompletedSound;
        this.registerDefaultState(this.stateDefinition.any().setValue(DUSTED, 0));
        this.originalBlock = originalBlock;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(DUSTED);
    }

    @Override
    public int tickDelay() {
        return this.tickDelay;
    }

    @Override
    public @NotNull RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.MODEL;
    }

    @Override
    public int brushesToComplete() {
        return this.brushesToComplete;
    }

    @Override
    public Block getBrushableBlock() {
        return this.originalBlock.resolve(null);
    }

    @Override
    public ResourceLocation getTurnsInto() {
        return this.turnsInto;
    }

    @Override
    public SoundEvent brushSound() {
        return this.brushSound;
    }

    @Override
    public SoundEvent brushCompletedSound() {
        return this.brushCompletedSound;
    }

    @Override
    public Holder<Block> arch$holder() {
        return super.arch$holder();
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        this.animateTickBrushable(blockState, level, blockPos, randomSource);
    }

    @Override
    public void onPlace(BlockState blockState, Level level, BlockPos blockPos, BlockState blockState2, boolean bl) {
        this.onPlaceBrushable(level, blockPos);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new MBrushingBlockEntity(blockPos, blockState);
    }

    @Override
    public void tick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        if(blockState.getValue(DUSTED) == 0 && new Random().nextInt(6) == 0) {
            serverLevel.setBlock(blockPos, blockState.getBlock().withPropertiesOf(blockState), 2);
        }
        this.tickBrushable(serverLevel, blockPos);
    }

    static {
        DUSTED = BlockStateProperties.DUSTED;
    }
}
