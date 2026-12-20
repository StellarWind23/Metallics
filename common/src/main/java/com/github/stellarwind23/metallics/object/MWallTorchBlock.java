package com.github.stellarwind23.metallics.object;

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
        super(ParticleTypes.FLAME, properties);
        this.particleId = particleId;
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        double d = (double)blockPos.getX() + (double)0.5F;
        double e = (double)blockPos.getY() + 0.7;
        double f = (double)blockPos.getZ() + (double)0.5F;
        level.addParticle(ParticleTypes.SMOKE, d, e, f, (double)0.0F, (double)0.0F, (double)0.0F);
        if (BuiltInRegistries.PARTICLE_TYPE.get(this.particleId) instanceof SimpleParticleType flame) {
            level.addParticle(flame, d, e, f, 0.0, 0.0, 0.0);
        }
    }
}
