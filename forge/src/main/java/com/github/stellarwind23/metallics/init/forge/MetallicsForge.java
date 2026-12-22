package com.github.stellarwind23.metallics.init.forge;

import com.github.stellarwind23.metallics.init.forge.fabric.client.MetallicsClient;
import com.github.stellarwind23.metallics.content.event.forge.WeatheringCopperHandler;
import com.github.stellarwind23.metallics.init.forge.fabric.Metallics;
import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Metallics.MOD_ID)
public final class MetallicsForge {

    @SuppressWarnings("removal")
    public MetallicsForge() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        // Architectury's DeferredRegisters need our mod bus, so this has to come before Metallics.init().
        EventBuses.registerModEventBus(Metallics.MOD_ID, modEventBus);

        Metallics.init();

        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(WeatheringCopperHandler.class);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(Metallics::postInit);
    }

    /** Client-only mod bus events, so a dedicated server never loads the particle classes. */
    @Mod.EventBusSubscriber(modid = Metallics.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class Client {

        @SubscribeEvent
        public static void clientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(MetallicsClient::init);
        }

        @SubscribeEvent
        public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
            MetallicsClient.registerParticles((type, factory) -> event.registerSpriteSet(type, factory::apply));
        }
    }
}
