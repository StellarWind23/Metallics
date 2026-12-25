package com.github.stellarwind23.metallics.init.fabric.client;

import com.github.stellarwind23.metallics.content.particle.MetallicsParticleTypes;
import com.github.stellarwind23.metallics.init.client.MetallicsClient;
import com.github.stellarwind23.metallics.content.blockentity.client.MCampfireRenderer;
import com.github.stellarwind23.metallics.content.blockentity.MetallicsBlockEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.LavaParticle;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public final class MetallicsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MetallicsClient.init();

        ParticleFactoryRegistry particleFR = ParticleFactoryRegistry.getInstance();

        particleFR.register(MetallicsParticleTypes.VERIDIAN_FLAME.get(), FlameParticle.Provider::new);
        particleFR.register(MetallicsParticleTypes.VERIDIAN_EMBER.get(), LavaParticle.Provider::new);
        particleFR.register(MetallicsParticleTypes.FERROUS_FLAME.get(), FlameParticle.Provider::new);
        particleFR.register(MetallicsParticleTypes.FERROUS_EMBER.get(), LavaParticle.Provider::new);
        particleFR.register(MetallicsParticleTypes.AZURE_FLAME.get(), FlameParticle.Provider::new);
        particleFR.register(MetallicsParticleTypes.AZURE_EMBER.get(), LavaParticle.Provider::new);
        particleFR.register(MetallicsParticleTypes.INFERNAL_FLAME.get(), FlameParticle.Provider::new);
        particleFR.register(MetallicsParticleTypes.INFERNAL_EMBER.get(), LavaParticle.Provider::new);
        particleFR.register(MetallicsParticleTypes.PALE_FLAME.get(), FlameParticle.Provider::new);
        particleFR.register(MetallicsParticleTypes.PALE_EMBER.get(), LavaParticle.Provider::new);

        BlockEntityRenderers.register(MetallicsBlockEntityTypes.CAMPFIRE.get(), MCampfireRenderer::new);
    }
}
