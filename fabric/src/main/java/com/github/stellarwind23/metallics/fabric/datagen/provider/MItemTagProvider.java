package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.util.MItem;
import com.github.stellarwind23.metallics.util.MTag;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

/**
 * Writes every tag listed in the {@code tags} of a MItem, adding that item to it.
 * Tags are generated with {@code replace: false}, so they extend other tag files instead of overriding them.
 */
public class MItemTagProvider extends FabricTagProvider.ItemTagProvider {

    public MItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        // tag id -> every item in it
        Multimap<String, Item> items = LinkedHashMultimap.create();
        Multimap<String, TagKey<Item>> tagRefs = LinkedHashMultimap.create();

        for(MTag<?> mTag : MTag.TAGS.get(Registries.ITEM.registryKey())) {
            MTag<Item> iTag = (MTag<Item>) mTag;
            String id = iTag.tagKey().location().toString();

            for(String entry : iTag.values()) {
                //Handle values/tag refs differently
                if(entry.startsWith("#")) {
                    tagRefs.put(id, TagKey.create(Registries.ITEM, Identifier.parse(entry.replace("#",""))));
                } else {
                    items.put(id, BuiltInRegistries.ITEM.getValue(Identifier.parse(entry)));
                }
            }
        }

        for (MItem<?> entry : MItem.MOD_ITEMS.values()) {
            Item value = MItem.REGISTERED_MOD_ITEMS.get(entry);
            if (value == null) continue;

            assert entry != null;
            for (String tag : entry.tags().orElse(new String[0])) {
                items.put(tag, value);
            }
        }

        for (String tag : items.keySet()) {
            var builder = valueLookupBuilder(TagKey.create(Registries.ITEM, Identifier.parse(tag)));
            builder.setReplace(false);

            //Add all the blocks
            for(Item value : items.get(tag)) {
                builder.add(value);
            }

            for(TagKey<Item> tagRef : tagRefs.get(tag)) {
                builder.addTag(tagRef);
            }
        }
    }
}
