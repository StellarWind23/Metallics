package com.github.stellarwind23.metallics.datagen.fabric;

import com.github.stellarwind23.metallics.content.util.MetallicsLootTables;
import com.github.stellarwind23.metallics.content.util.MetallicsRecipes;
import com.github.stellarwind23.metallics.content.util.MetallicsTags;
import com.github.stellarwind23.metallics.datagen.fabric.provider.*;
import com.github.stellarwind23.metallics.datagen.provider.*;
import com.github.stellarwind23.metallics.fabric.datagen.provider.*;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class MetallicsFabricDatagen implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        //Create
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        //Init data
        MetallicsTags.init();
        MetallicsRecipes.datagenInit();
        MetallicsLootTables.init();

        //Add Providers
        pack.addProvider(MModelProvider::new);
        pack.addProvider(MBlockTagProvider::new);
        pack.addProvider(MItemTagProvider::new);
        pack.addProvider(MLootTableProvider::new);
        pack.addProvider(MRecipeProvider::new);
    }
}