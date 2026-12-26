package com.github.stellarwind23.metallics.content.block.decor;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;


public class MTorchBlock extends TorchBlock {
    private final ResourceLocation particleId;

    public MTorchBlock(ResourceLocation particleId, BlockBehaviour.Properties properties) {
        //? if >=1.20.5 {
        /*super(ParticleTypes.FLAME, properties);
        *///?} else {
        super(properties, null);
        //?}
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
