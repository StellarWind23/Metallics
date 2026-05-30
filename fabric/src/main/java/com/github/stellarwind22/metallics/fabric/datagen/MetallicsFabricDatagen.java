package com.github.stellarwind22.metallics.fabric.datagen;

import com.github.stellarwind22.metallics.fabric.datagen.provider.MEnglishUSLangProvider;
import com.github.stellarwind22.metallics.fabric.datagen.provider.MModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.checkerframework.checker.nullness.qual.NonNull;

public class MetallicsFabricDatagen implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(@NonNull FabricDataGenerator fabricDataGenerator) {
        //Create
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        //Add Providers
        pack.addProvider(MModelProvider::new);
        pack.addProvider(MEnglishUSLangProvider::new);
    }
}