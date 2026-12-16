package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.util.MBlock;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

/**
 * Writes every tag listed in the {@code tags} of a MBlock, adding that block to it.
 * Tags are generated with {@code replace: false}, so they extend other tag files instead of overriding them.
 */
public class MBlockTagProvider extends FabricTagProvider.BlockTagProvider {

    public MBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        // tag id -> every block in it
        Multimap<String, Block> members = LinkedHashMultimap.create();

        for (MBlock<?> entry : MBlock.BLOCKS.values()) {
            Block value = MBlock.REGISTERED_BLOCKS.get(entry);
            if (value == null) continue;

            for (String tag : entry.tags().orElse(new String[0])) {
                members.put(tag, value);
            }
        }

        for (String tag : members.keySet()) {
            var builder = valueLookupBuilder(TagKey.create(Registries.BLOCK, Identifier.parse(tag)));
            builder.setReplace(false);
            for (Block value : members.get(tag)) {
                builder.add(value);
            }
        }
    }
}
