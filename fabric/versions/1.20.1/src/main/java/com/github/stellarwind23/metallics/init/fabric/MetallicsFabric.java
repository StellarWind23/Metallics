package com.github.stellarwind23.metallics.init.fabric;

import com.github.stellarwind23.metallics.init.Metallics;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.GenerationStep;

public final class MetallicsFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        // Everything registrable (blocks, items, block entities, particles, set types) lives in common.
        Metallics.init();
        // Oxidizable/waxable maps etc. (goes through WeatheringPlatform -> OxidizableBlocksRegistry).
        Metallics.postInit();

        // Fabric-only: Forge does this with a JSON biome modifier instead.
        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(
                        Registries.BIOME,
                        new ResourceLocation(Metallics.MOD_ID, "vitralite_ore_biomes")
                )),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(Metallics.MOD_ID, "ore_vitralite"))
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(
                        Registries.BIOME,
                        new ResourceLocation(Metallics.MOD_ID, "vitralite_bonus_ore_biomes")
                )),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(Metallics.MOD_ID, "bonus_ore_vitralite"))
        );
    }
}
