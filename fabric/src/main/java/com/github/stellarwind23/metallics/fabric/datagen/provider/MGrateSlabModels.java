package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.object.MMeshFenceBlock;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.block.state.properties.WallSide;

import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

public class MGrateSlabModels {

    private static ModelTemplate template(String suffix, TextureSlot... slots) {
        return new ModelTemplate(
                Optional.of(Identifier.fromNamespaceAndPath(Metallics.MOD_ID, "block/template_mesh_fence" + suffix)),
                Optional.of(suffix),
                slots
        );
    }



    private static MultiPartGenerator createBlockState(Block block, Block owner) {

    }

    private void createSmoothStoneSlab() {
        TextureMapping textureMapping = TextureMapping.cube(Blocks.SMOOTH_STONE);
        TextureMapping textureMapping2 = TextureMapping.column(TextureMapping.getBlockTexture(Blocks.SMOOTH_STONE_SLAB, "_side"), textureMapping.get(TextureSlot.TOP));
        MultiVariant multiVariant = plainVariant(ModelTemplates.SLAB_BOTTOM.create(Blocks.SMOOTH_STONE_SLAB, textureMapping2, this.modelOutput));
        MultiVariant multiVariant2 = plainVariant(ModelTemplates.SLAB_TOP.create(Blocks.SMOOTH_STONE_SLAB, textureMapping2, this.modelOutput));
        MultiVariant multiVariant3 = plainVariant(ModelTemplates.CUBE_COLUMN.createWithOverride(Blocks.SMOOTH_STONE_SLAB, "_double", textureMapping2, this.modelOutput));
        this.blockStateOutput.accept(createSlab(Blocks.SMOOTH_STONE_SLAB, multiVariant, multiVariant2, multiVariant3));
        this.blockStateOutput.accept(createSimpleBlock(Blocks.SMOOTH_STONE, plainVariant(ModelTemplates.CUBE_ALL.create(Blocks.SMOOTH_STONE, textureMapping, this.modelOutput))));
    }

    /*
     *
    private static MultiPartGenerator createBlockState(Block block, Block owner) {
        MultiPartGenerator mp = MultiPartGenerator.multiPart(block);

        // Center post
        mp.with(BlockModelGenerators.condition().term(MMeshFenceBlock.UP, true), model(owner, "_post"));

        for (WallSide height : new WallSide[]{WallSide.LOW, WallSide.TALL}) {
            boolean tall = height == WallSide.TALL;
            String t = tall ? "_tall" : "";

            String side = "_side" + t;
            String sideV = tall ? "_side_tall_v" : "_side_v";
            String sideAlt = "_side" + t + "_alt";
            String sideVAlt = tall ? "_side_tall_v_alt" : "_side_v"; // low "_v_alt" was an exact duplicate of "_v"
            String center = "_side" + t + "_c";
            String centerV = "_side" + t + "_c_v";
            String postAlt = tall ? "_post_alt_tall" : "_post_alt";

            // Connected on all four sides: only a center column, no up post
            var all = BlockModelGenerators.condition().term(MMeshFenceBlock.UP, false);
            for (Direction d : Direction.Plane.HORIZONTAL) {
                all.term(MMeshFenceBlock.PROPERTY_BY_DIRECTION.get(d), height);
            }
            mp.with(all, model(owner, centerV));
            mp.with(all, model(owner, postAlt));

            // Straight run (two opposite sides, the other two empty): center mesh crossing the block
            straightRun(mp, owner, height, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST,
                    centerV, center, MeshFenceModels.Rot.R0, MeshFenceModels.Rot.R180);
            straightRun(mp, owner, height, Direction.EAST, Direction.WEST, Direction.NORTH, Direction.SOUTH,
                    centerV, center, MeshFenceModels.Rot.R90, MeshFenceModels.Rot.R270);

            // Each individual arm
            for (Direction d : Direction.Plane.HORIZONTAL) {
                EnumProperty<WallSide> prop = MMeshFenceBlock.PROPERTY_BY_DIRECTION.get(d);
                MeshFenceModels.Rot rot = MeshFenceModels.Rot.of(d);

                // up = false : full-length arm
                var noPost = BlockModelGenerators.condition().term(prop, height).term(MMeshFenceBlock.UP, false);
                mp.with(noPost, rot.apply(model(owner, side)).with(UV_LOCK.withValue(true)));
                mp.with(noPost, rot.apply(model(owner, sideV)));

                // up = true : arm is shorter because the post is in the way
                var withPost = BlockModelGenerators.condition().term(prop, height).term(MMeshFenceBlock.UP, true);
                mp.with(withPost, rot.apply(model(owner, sideAlt)).with(UV_LOCK.withValue(true)));
                mp.with(withPost, rot.apply(model(owner, sideVAlt)));
            }
        }
        return mp;
    }
     */
}
