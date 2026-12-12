package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.object.MMeshFenceBlock;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.model.VariantMutator;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.WallSide;

import java.util.Map;
import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

/**
 * Generates the blockstate + models for every mesh fence (copper x4 weathering stages, iron, blue iron, gold, netherite)
 * plus their waxed copper counterparts, which reuse the un-waxed models.
 * <p>
 * Each connection is built from two models on purpose: the mesh faces need uvlock (so the texture lines up between
 * neighbouring blocks) and the post faces (up/down) must not have it. uvlock is a per-variant flag, so they stay as
 * separate parts of the multipart instead of being merged into one model.
 */
public final class MeshFenceModels {

    private static final TextureSlot MESH = TextureSlot.create("mesh");
    private static final TextureSlot POST = TextureSlot.create("post");
    private static final TextureSlot EDGE = TextureSlot.create("edge");
    private static final TextureSlot PARTICLE = TextureSlot.PARTICLE;

    // Templates (hand-written parents live in assets/metallics/models/block/template_mesh_fence_*.json)
    private static final ModelTemplate T_POST            = template("_post",            POST, PARTICLE);
    private static final ModelTemplate T_POST_ALT        = template("_post_alt",        EDGE, PARTICLE);
    private static final ModelTemplate T_POST_ALT_TALL   = template("_post_alt_tall",   EDGE, PARTICLE);
    private static final ModelTemplate T_SIDE            = template("_side",            MESH, POST, PARTICLE);
    private static final ModelTemplate T_SIDE_ALT        = template("_side_alt",        MESH, POST, PARTICLE);
    private static final ModelTemplate T_SIDE_C          = template("_side_c",          MESH, POST, PARTICLE);
    private static final ModelTemplate T_SIDE_TALL       = template("_side_tall",       MESH, POST, PARTICLE);
    private static final ModelTemplate T_SIDE_TALL_ALT   = template("_side_tall_alt",   MESH, POST, PARTICLE);
    private static final ModelTemplate T_SIDE_TALL_C     = template("_side_tall_c",     MESH, POST, PARTICLE);
    private static final ModelTemplate T_SIDE_V          = template("_side_v",          POST, PARTICLE);
    private static final ModelTemplate T_SIDE_C_V        = template("_side_c_v",        POST, PARTICLE);
    private static final ModelTemplate T_SIDE_TALL_V     = template("_side_tall_v",     POST, PARTICLE);
    private static final ModelTemplate T_SIDE_TALL_V_ALT = template("_side_tall_v_alt", POST, PARTICLE);
    private static final ModelTemplate T_SIDE_TALL_C_V   = template("_side_tall_c_v",   POST, PARTICLE);
    private static final ModelTemplate T_INVENTORY       = template("_inventory",       MESH, POST, PARTICLE);

    private static final VariantMutator.VariantProperty<Boolean> UV_LOCK = VariantMutator.UV_LOCK;

    private MeshFenceModels() {}

    private static ModelTemplate template(String suffix, TextureSlot... slots) {
        return new ModelTemplate(
                Optional.of(ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "block/template_mesh_fence" + suffix)),
                Optional.of(suffix),
                slots
        );
    }

    /** Texture set for one metal. */
    private record Metal(ResourceLocation mesh, ResourceLocation tallMesh, ResourceLocation post, ResourceLocation particle) {
        static Metal copperFamily(String prefix) {
            return new Metal(
                    mod("block/" + prefix + "_mesh_short"),
                    ResourceLocation.withDefaultNamespace("block/" + prefix + "_grate"),
                    mod("block/" + prefix + "_misc"),
                    ResourceLocation.withDefaultNamespace("block/" + (prefix.equals("copper") ? "copper_block" : prefix))
            );
        }

        static Metal other(String prefix) {
            return new Metal(
                    mod("block/" + prefix + "_mesh_short"),
                    mod("block/" + prefix + "_grate"),
                    mod("block/" + prefix + "_misc"),
                    mod("block/" + prefix + "_plated_block")
            );
        }
    }

    private static ResourceLocation mod(String path) {
        return ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    private static Metal metalFor(String unwaxedPath) {
        String prefix = unwaxedPath.substring(0, unwaxedPath.length() - "_mesh_fence".length());
        return switch (prefix) {
            case "copper", "exposed_copper", "weathered_copper", "oxidized_copper" -> Metal.copperFamily(prefix);
            case "iron", "blue_iron", "gold", "netherite" -> Metal.other(prefix);
            default -> throw new IllegalStateException("No mesh fence textures configured for '" + prefix + "'");
        };
    }

    /**
     * @param blocksByPath every registered mod block keyed by registry path, used to find the un-waxed block whose models a waxed fence reuses.
     */
    public static void generate(BlockModelGenerators gen, ResourceLocation id, Block block, Map<String, Block> blocksByPath) {
        String path = id.getPath();
        boolean waxed = path.startsWith("waxed_");
        String unwaxedPath = waxed ? path.substring("waxed_".length()) : path;
        Block modelOwner = waxed ? blocksByPath.get(unwaxedPath) : block;
        if (modelOwner == null) {
            throw new IllegalStateException("Waxed mesh fence '" + path + "' has no un-waxed counterpart '" + unwaxedPath + "'");
        }

        if (!waxed) {
            generateModels(gen, block, metalFor(path));
        }

        gen.blockStateOutput.accept(createBlockState(block, modelOwner));
        gen.registerSimpleItemModel(block, ModelLocationUtils.getModelLocation(modelOwner, "_inventory"));
    }

    private static void generateModels(BlockModelGenerators gen, Block block, Metal m) {
        TextureMapping post = new TextureMapping().put(POST, m.post()).put(PARTICLE, m.particle());
        TextureMapping edge = new TextureMapping().put(EDGE, m.post()).put(PARTICLE, m.particle());
        TextureMapping shortMesh = new TextureMapping().put(MESH, m.mesh()).put(POST, m.post()).put(PARTICLE, m.particle());
        TextureMapping tallMesh = new TextureMapping().put(MESH, m.tallMesh()).put(POST, m.post()).put(PARTICLE, m.particle());

        var out = gen.modelOutput;

        T_POST.create(block, post, out);
        T_POST_ALT.create(block, edge, out);
        T_POST_ALT_TALL.create(block, edge, out);

        T_SIDE.create(block, shortMesh, out);
        T_SIDE_ALT.create(block, shortMesh, out);
        T_SIDE_C.create(block, shortMesh, out);
        T_SIDE_TALL.create(block, tallMesh, out);
        T_SIDE_TALL_ALT.create(block, tallMesh, out);
        T_SIDE_TALL_C.create(block, tallMesh, out);

        // post-texture only parts (no uvlock in the blockstate)
        T_SIDE_V.create(block, post, out);          // also used for the "_alt" low side: identical geometry
        T_SIDE_C_V.create(block, post, out);
        T_SIDE_TALL_V.create(block, post, out);
        T_SIDE_TALL_V_ALT.create(block, post, out);
        T_SIDE_TALL_C_V.create(block, post, out);

        T_INVENTORY.create(block, shortMesh, out);
    }

    private static MultiVariant model(Block owner, String suffix) {
        return plainVariant(ModelLocationUtils.getModelLocation(owner, suffix));
    }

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
                    centerV, center, Rot.R0, Rot.R180);
            straightRun(mp, owner, height, Direction.EAST, Direction.WEST, Direction.NORTH, Direction.SOUTH,
                    centerV, center, Rot.R90, Rot.R270);

            // Each individual arm
            for (Direction d : Direction.Plane.HORIZONTAL) {
                EnumProperty<WallSide> prop = MMeshFenceBlock.PROPERTY_BY_DIRECTION.get(d);
                Rot rot = Rot.of(d);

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

    private static void straightRun(MultiPartGenerator mp, Block owner, WallSide height,
                                    Direction a, Direction b, Direction emptyA, Direction emptyB,
                                    String centerV, String center, Rot first, Rot second) {
        var cond = BlockModelGenerators.condition()
                .term(MMeshFenceBlock.UP, false)
                .term(MMeshFenceBlock.PROPERTY_BY_DIRECTION.get(a), height)
                .term(MMeshFenceBlock.PROPERTY_BY_DIRECTION.get(b), height)
                .term(MMeshFenceBlock.PROPERTY_BY_DIRECTION.get(emptyA), WallSide.NONE)
                .term(MMeshFenceBlock.PROPERTY_BY_DIRECTION.get(emptyB), WallSide.NONE);

        mp.with(cond, model(owner, centerV));
        // the mesh crossing is drawn twice, once per orientation, so both faces get the right texture direction
        mp.with(cond, first.apply(model(owner, center)).with(UV_LOCK.withValue(true)));
        mp.with(cond, second.apply(model(owner, center)).with(UV_LOCK.withValue(true)));
    }

    /** Y rotations, wrapping the existing mutators so R0 is a no-op. */
    private enum Rot {
        R0(MModelProvider.NOP), R90(MModelProvider.Y_ROT_90), R180(MModelProvider.Y_ROT_180), R270(MModelProvider.Y_ROT_270);

        private final VariantMutator mutator;

        Rot(VariantMutator mutator) {
            this.mutator = mutator;
        }

        MultiVariant apply(MultiVariant variant) {
            return this == R0 ? variant : variant.with(mutator);
        }

        static Rot of(Direction d) {
            return switch (d) {
                case NORTH -> R0;
                case EAST -> R90;
                case SOUTH -> R180;
                case WEST -> R270;
                default -> throw new IllegalArgumentException(d.toString());
            };
        }
    }
}
