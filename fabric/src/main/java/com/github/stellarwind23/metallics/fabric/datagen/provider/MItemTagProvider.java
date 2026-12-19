package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.util.MItem;
import com.github.stellarwind23.metallics.util.MTag;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * Writes every tag listed in the {@code tags} of a MItem, adding that item to it.
 * Tags are generated with {@code replace: false}, so they extend other tag files instead of overriding them.
 */
public class MItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public MItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        // tag id -> every item in it
        Multimap<String, Item> items = LinkedHashMultimap.create();
        Multimap<String, TagKey<Item>> tagRefs = LinkedHashMultimap.create();

        for(MTag<?> mTag : MTag.TAGS.getOrDefault(Registries.ITEM, List.of())) {
            MTag<Item> iTag = (MTag<Item>) mTag;
            String id = iTag.tagKey().location().toString();

            for(String entry : iTag.values()) {
                //Handle values/tag refs differently
                if(entry.startsWith("#")) {
                    tagRefs.put(id, TagKey.create(Registries.ITEM, Identifier.parse(entry.replace("#",""))));
                } else {
                    Identifier entryId = Identifier.parse(entry);
                    if (!BuiltInRegistries.ITEM.containsKey(entryId)) {
                        throw new IllegalStateException("Tag '" + id + "' lists '" + entry + "', which isn't a registered item");
                    }
                    items.put(id, BuiltInRegistries.ITEM.getValue(entryId));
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

        // A tag can consist of nothing but references to other tags, so it has to be created for those as well
        Set<String> allTags = new LinkedHashSet<>(items.keySet());
        allTags.addAll(tagRefs.keySet());

        for (String tag : allTags) {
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
