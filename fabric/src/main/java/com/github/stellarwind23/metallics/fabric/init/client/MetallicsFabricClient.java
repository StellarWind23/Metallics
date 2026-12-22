package com.github.stellarwind23.metallics.fabric.init.client;

import com.github.stellarwind23.metallics.client.init.MetallicsClient;
import dev.architectury.registry.client.particle.ParticleProviderRegistry;
import net.fabricmc.api.ClientModInitializer;

public final class MetallicsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MetallicsClient.init();
        MetallicsClient.registerParticles((type, factory) -> ParticleProviderRegistry.register(type, factory::apply));
    }
}
