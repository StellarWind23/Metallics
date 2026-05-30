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
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import org.checkerframework.checker.nullness.qual.NonNull;
import oshi.util.tuples.Pair;

public class MModelProvider extends FabricModelProvider {

    public MModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators blockStateModelGenerator) {
        for(MBlock<?> mBlock : MBlock.MOD_BLOCKS) {
            if(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock) == null) continue;
            switch (mBlock.modelType()) {
                case "slab" -> {
                    Pair<ResourceLocation, Block> slabBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    TextureMapping textures = new TextureMapping()
                            .put(TextureSlot.BOTTOM,        slabBlock.getA().withPrefix("block/"))
                            .put(TextureSlot.TOP,           slabBlock.getA().withPrefix("block/"))
                            .put(TextureSlot.SIDE,          slabBlock.getA().withPrefix("block/"));

                    MultiVariant slabBottom =   BlockModelGenerators.plainVariant(ModelTemplates.SLAB_BOTTOM.create(slabBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                    MultiVariant slabTop =      BlockModelGenerators.plainVariant(ModelTemplates.SLAB_TOP.create(slabBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                    MultiVariant slabDouble =   BlockModelGenerators.plainVariant(ModelTemplates.CUBE.create(slabBlock.getB(), textures, blockStateModelGenerator.modelOutput));

                    blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSlab(slabBlock.getB(), slabBottom, slabTop, slabDouble));
                }
                case "stairs" -> {
                    Pair<ResourceLocation, Block> stairsBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    TextureMapping textures = new TextureMapping()
                            .put(TextureSlot.BOTTOM,    stairsBlock.getA().withPrefix("block/"))
                            .put(TextureSlot.TOP,       stairsBlock.getA().withPrefix("block/"))
                            .put(TextureSlot.SIDE,      stairsBlock.getA().withPrefix("block/"));

                    MultiVariant stairs      = BlockModelGenerators.plainVariant(ModelTemplates.STAIRS_STRAIGHT.create(stairsBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                    MultiVariant innerStairs = BlockModelGenerators.plainVariant(ModelTemplates.STAIRS_INNER.create(stairsBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                    MultiVariant outerStairs = BlockModelGenerators.plainVariant(ModelTemplates.STAIRS_OUTER.create(stairsBlock.getB(), textures, blockStateModelGenerator.modelOutput));

                    BlockModelGenerators.createStairs(stairsBlock.getB(), innerStairs, stairs, outerStairs);
                    blockStateModelGenerator.registerSimpleItemModel(stairsBlock.getB(), stairsBlock.getA());
                }
                case "ladder" -> {
                    blockStateModelGenerator.createNonTemplateHorizontalBlock(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock).getB());
                }
                default -> blockStateModelGenerator.createTrivialBlock(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock).getB(), TexturedModel.CUBE);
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