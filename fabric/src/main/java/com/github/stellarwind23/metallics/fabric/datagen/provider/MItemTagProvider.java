package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.util.MItem;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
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

    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        // tag id -> every item in it
        Multimap<String, Item> members = LinkedHashMultimap.create();

        for (MItem<?> entry : MItem.MOD_ITEMS.values()) {
            Item value = MItem.REGISTERED_MOD_ITEMS.get(entry);
            if (value == null) continue;

            for (String tag : entry.tags().orElse(new String[0])) {
                members.put(tag, value);
            }
        }

        for (String tag : members.keySet()) {
            var builder = valueLookupBuilder(TagKey.create(Registries.ITEM, Identifier.parse(tag)));
            builder.setReplace(false);
            for (Item value : members.get(tag)) {
                builder.add(value);
            }
        }
    }
}
