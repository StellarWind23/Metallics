package com.github.stellarwind23.metallics.datagen.fabric.provider;

import com.github.stellarwind23.metallics.util.MBlock;
import com.github.stellarwind23.metallics.util.MTag;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * Writes every tag listed in the {@code tags} of a MBlock, adding that block to it.
 * Tags are generated with {@code replace: false}, so they extend other tag files instead of overriding them.
 */
public class MBlockTagProvider extends FabricTagProvider.BlockTagProvider {

    public MBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        // tag id -> every block in it
        Multimap<String, Block> blocks = LinkedHashMultimap.create();
        Multimap<String, TagKey<Block>> tagRefs = LinkedHashMultimap.create();
        Multimap<String, String> optionals = LinkedHashMultimap.create(); // "~" entries: skipped by the game if missing

        for(MTag<?> mTag : MTag.TAGS.getOrDefault(Registries.BLOCK, List.of())) {
            MTag<Block> iTag = (MTag<Block>) mTag;
            String id = iTag.tagKey().location().toString();

            for(String entry : iTag.values()) {

                //Handle values/tag refs differently
                if(entry.startsWith("#")) {
                    tagRefs.put(id, TagKey.create(Registries.BLOCK, ResourceLocation.tryParse(entry.replace("#",""))));
                } else if(entry.startsWith("~")) {
                    optionals.put(id, entry.substring(1));
                } else {
                    ResourceLocation entryId = ResourceLocation.tryParse(entry);
                    if (!BuiltInRegistries.BLOCK.containsKey(entryId)) {
                        throw new IllegalStateException("Tag '" + id + "' lists '" + entry + "', which isn't a registered block");
                    }
                    blocks.put(id, BuiltInRegistries.BLOCK.get(entryId));
                }
            }
        }

        for (MBlock<?> entry : MBlock.BLOCKS.values()) {
            Block value = MBlock.REGISTERED_BLOCKS.get(entry);
            if (value == null) continue;

            assert entry != null;
            for (String tag : entry.tags().orElse(new String[0])) {
                blocks.put(tag, value);
            }
        }

        // A tag can consist of nothing but references to other tags, so it has to be created for those as well
        Set<String> allTags = new LinkedHashSet<>(blocks.keySet());
        allTags.addAll(tagRefs.keySet());
        allTags.addAll(optionals.keySet());

        for (String tag : allTags) {
            var builder = getOrCreateTagBuilder(TagKey.create(Registries.BLOCK, ResourceLocation.tryParse(tag)));
            builder.setReplace(false);

            //Add all the blocks
            for(Block value : blocks.get(tag)) {
                builder.add(value);
            }

            //Add all tag refs
            for(TagKey<Block> tagRef : tagRefs.get(tag)) {
                builder.addTag(tagRef);
            }

            //Add all optional blocks & tag refs
            for(String optional : optionals.get(tag)) {
                if(optional.startsWith("#")) {
                    builder.addOptionalTag(TagKey.create(Registries.BLOCK, ResourceLocation.tryParse(optional.substring(1))));
                } else {
                    builder.addOptional(ResourceLocation.tryParse(optional));
                }
            }
        }
    }
}
