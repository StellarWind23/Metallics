package com.github.stellarwind22.metallics.fabric.datagen.provider;

import com.github.stellarwind22.metallics.util.MBlock;
import com.github.stellarwind22.metallics.util.MItem;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import org.checkerframework.checker.nullness.qual.NonNull;

public class MModelProvider extends FabricModelProvider {

    public MModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators blockStateModelGenerator) {
        for(MBlock<?> mBlock : MBlock.MOD_BLOCKS) {
            if(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock) == null) continue;
            switch (mBlock.modelType()) {
                case "stairs" -> {
                    Block stairsBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    // Get the texture from the block's registry name
                    // Assumes your texture is at textures/block/<blockname>.png
                    ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(stairsBlock);
                    ResourceLocation texture = blockId.withPath(p -> "block/" + p);

                    TextureMapping textures = new TextureMapping()
                            .put(TextureSlot.BOTTOM, texture)
                            .put(TextureSlot.TOP, texture)
                            .put(TextureSlot.SIDE, texture);

                    // Create the three model files and get their IDs
                    ResourceLocation stairsId    = ModelTemplates.STAIRS_STRAIGHT.create(stairsBlock, textures, blockStateModelGenerator.modelOutput);
                    ResourceLocation innerStairsId = ModelTemplates.STAIRS_INNER.create(stairsBlock, textures, blockStateModelGenerator.modelOutput);
                    ResourceLocation outerStairsId = ModelTemplates.STAIRS_OUTER.create(stairsBlock, textures, blockStateModelGenerator.modelOutput);

                    // Wrap them in MultiVariant
                    MultiVariant stairs      = BlockModelGenerators.plainVariant(stairsId);
                    MultiVariant innerStairs = BlockModelGenerators.plainVariant(innerStairsId);
                    MultiVariant outerStairs = BlockModelGenerators.plainVariant(outerStairsId);

                    // Generate the blockstate JSON
                    BlockModelGenerators.createStairs(stairsBlock, stairs, innerStairs, outerStairs);

                    // Register the item model
                    blockStateModelGenerator.registerSimpleItemModel(stairsBlock, stairsId);
                }
                default -> blockStateModelGenerator.createTrivialBlock(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock), TexturedModel.CUBE);
            }
        }
    }

    @Override
    public void generateItemModels(@NonNull ItemModelGenerators itemModelGenerator) {
        for(MItem<?> mItem : MItem.MOD_ITEMS) {
            if(MItem.REGISTERED_MOD_ITEMS.get(mItem) == null) continue;
            switch (mItem.modelType()) {
                case "handheld" -> itemModelGenerator.generateFlatItem(MItem.REGISTERED_MOD_ITEMS.get(mItem), ModelTemplates.FLAT_HANDHELD_ITEM);
                default -> itemModelGenerator.generateFlatItem(MItem.REGISTERED_MOD_ITEMS.get(mItem), ModelTemplates.FLAT_ITEM);
            }
        }
    }
}