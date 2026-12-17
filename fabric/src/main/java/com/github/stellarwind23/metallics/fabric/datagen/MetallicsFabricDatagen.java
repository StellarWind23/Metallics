package com.github.stellarwind23.metallics.fabric.datagen;

import com.github.stellarwind23.metallics.content.MetallicsLootTables;
import com.github.stellarwind23.metallics.content.MetallicsRecipes;
import com.github.stellarwind23.metallics.content.MetallicsTags;
import com.github.stellarwind23.metallics.fabric.datagen.provider.MBlockTagProvider;
import com.github.stellarwind23.metallics.fabric.datagen.provider.MItemTagProvider;
import com.github.stellarwind23.metallics.fabric.datagen.provider.MLootTableProvider;
import com.github.stellarwind23.metallics.fabric.datagen.provider.MModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class MetallicsFabricDatagen implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        //Create
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        MetallicsTags.init();
        MetallicsLootTables.init();
        MetallicsRecipes.init();

        //Add Providers
        pack.addProvider(MModelProvider::new);
        pack.addProvider(MBlockTagProvider::new);
        pack.addProvider(MItemTagProvider::new);
        pack.addProvider(MLootTableProvider::new);
    }
}