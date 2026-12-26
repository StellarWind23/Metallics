package com.github.stellarwind23.metallics.init;

import com.github.stellarwind23.metallics.content.particle.MetallicsParticleTypes;
import com.github.stellarwind23.metallics.content.event.MetallicsInteractions;
import com.github.stellarwind23.metallics.content.blockentity.MetallicsBlockEntityTypes;
import com.github.stellarwind23.metallics.content.block.MetallicsBlocks;
import com.github.stellarwind23.metallics.content.MetallicsLoot;
import com.github.stellarwind23.metallics.util.WeatheringCopperBlocks;
import com.github.stellarwind23.metallics.util.WeatheringPlatform;
import com.github.stellarwind23.metallics.content.item.MetallicsItems;
import com.github.stellarwind23.metallics.content.MetallicsTabs;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Metallics {

    public static final String MOD_ID = "metallics";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    /** The one place that knows how this Minecraft version builds an id. */
    public static ResourceLocation id(String namespace, String path) {
        //? if >=1.21 {
        /*return ResourceLocation.fromNamespaceAndPath(namespace, path);
        *///?} else {
        return new ResourceLocation(namespace, path);
        //?}
    }

    public static void init() {

        LOGGER.info("Initializing common code...");

        // Block set types must exist before any door/trapdoor/button/plate block is constructed.
        MetallicsBlocks.InitSetTypes();

        MetallicsParticleTypes.init();
        MetallicsTabs.init();
        MetallicsBlocks.init();
        MetallicsItems.init();
        MetallicsInteractions.init();
        MetallicsLoot.init();


        MetallicsBlockEntityTypes.init();

        LOGGER.info("Metallics tabs/blocks/blockEntities/items registered!");
    }

    /**
     * Work that needs every registry entry to exist (.get() on suppliers).
     * Fabric: call at the end of onInitialize. Forge: call from FMLCommonSetupEvent.enqueueWork.
     */
    public static void postInit() {
        MetallicsBlocks.postInit();
        MetallicsBlocks.oxidizationInit();
        MetallicsItems.coloringInit();

        for (WeatheringCopperBlocks c : WeatheringCopperBlocks.WEATHERING_BLOCKS) {
            WeatheringPlatform.registerOxidizable(c.unaffected(), c.exposed());
            WeatheringPlatform.registerOxidizable(c.exposed(), c.weathered());
            WeatheringPlatform.registerOxidizable(c.weathered(), c.oxidized());

            WeatheringPlatform.registerWaxable(c.unaffected(), c.waxedUnaffected());
            WeatheringPlatform.registerWaxable(c.exposed(), c.waxedExposed());
            WeatheringPlatform.registerWaxable(c.weathered(), c.waxedWeathered());
            WeatheringPlatform.registerWaxable(c.oxidized(), c.waxedOxidized());
        }
    }
}
