package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.util.MBlock;
import com.google.common.collect.HashMultimap;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import java.util.HashMap;
import java.util.concurrent.CompletableFuture;

public class MBlockTagProvider extends FabricTagProvider.BlockTagProvider {

    public MBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        HashMap<String, TagKey<Block>> stringToTagKey = new HashMap<>();
        HashMultimap<String, MBlock<?>> stringToMBlock   = HashMultimap.create();

        //Build maps
        for(MBlock<?> entry : MBlock.MOD_BLOCKS.values()) {
            assert entry != null;
            String[] tags = entry.tags().orElse(new String[0]);

            for(String tag : tags) {
                if(!stringToTagKey.containsKey(tag)) {
                    stringToTagKey.put(tag, TagKey.create(Registries.BLOCK, ResourceLocation.parse(tag)));
                    stringToMBlock.put(tag, entry);
                }
            }
        }

        //For each tag create a tag builder
        for(String tag : stringToTagKey.keySet()) {
            var tagBuilder = valueLookupBuilder(stringToTagKey.get(tag));
            tagBuilder.setReplace(false); //Make sure it won't override other tag files.

            //For each mBlock related to a tag grab the Block instance & feed it in.
            for(MBlock<?> mBlock : stringToMBlock.get(tag)) {
                tagBuilder.add(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock));
            }
        }
    }
}
