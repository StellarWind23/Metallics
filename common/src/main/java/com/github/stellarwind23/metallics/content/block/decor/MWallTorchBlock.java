package com.github.stellarwind23.metallics.content.block.decor;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class MWallTorchBlock extends WallTorchBlock {

    private final ResourceLocation particleId;

    public MWallTorchBlock(ResourceLocation particleId, BlockBehaviour.Properties properties) {
        //? if >=1.20.5 {
        /*super(ParticleTypes.FLAME, properties);
        *///?} else {
        super(properties, null);
        //?}
        this.particleId = particleId;
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        Direction direction = blockState.getValue(FACING);
        double d = (double)blockPos.getX() + (double)0.5F;
        double e = (double)blockPos.getY() + 0.7;
        double f = (double)blockPos.getZ() + (double)0.5F;
        Direction direction2 = direction.getOpposite();
        level.addParticle(ParticleTypes.SMOKE, d, e, f, 0.0F, 0.0F, 0.0F);
        if (BuiltInRegistries.PARTICLE_TYPE.get(this.particleId) instanceof SimpleParticleType flame) {
            level.addParticle(flame, d + 0.27 * (double)direction2.getStepX(), e + 0.22, f + 0.27 * (double)direction2.getStepZ(), 0.0F, 0.0F, 0.0F);
        }
    }
}
