package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.util.MItem;
import com.google.common.collect.HashMultimap;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.concurrent.CompletableFuture;

public class MItemTagProvider extends FabricTagProvider.ItemTagProvider{

    public MItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        HashMap<String, TagKey<Item>> stringToTagKey = new HashMap<>();
        HashMultimap<String, MItem<?>> stringToMItem   = HashMultimap.create();

        //Build maps
        for(MItem<?> entry : MItem.MOD_ITEMS.values()) {
            assert entry != null;
            String[] tags = entry.tags().orElse(new String[0]);

            for(String tag : tags) {
                if(!stringToTagKey.containsKey(tag)) {
                    stringToTagKey.put(tag, TagKey.create(Registries.ITEM, ResourceLocation.parse(tag)));
                    stringToMItem.put(tag, entry);
                }
            }
        }

        //For each tag create a tag builder
        for(String tag : stringToTagKey.keySet()) {
            var tagBuilder = valueLookupBuilder(stringToTagKey.get(tag));
            tagBuilder.setReplace(false); //Make sure it won't override other tag files.

            //For each mItem related to a tag grab the Item instance & feed it in.
            for(MItem<?> mItem : stringToMItem.get(tag)) {
                tagBuilder.add(MItem.REGISTERED_MOD_ITEMS.get(mItem));
            }
        }
    }
}
