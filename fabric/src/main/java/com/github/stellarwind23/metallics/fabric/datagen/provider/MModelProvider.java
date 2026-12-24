package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.content.item.MetallicsItems;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MBlock;
import com.github.stellarwind23.metallics.util.MItem;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.core.Direction;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.Condition;
import net.minecraft.data.models.blockstates.MultiPartGenerator;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.blockstates.PropertyDispatch;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.blockstates.VariantProperties.Rotation;
import net.minecraft.data.models.model.DelegatedModel;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

import java.util.*;

import static com.github.stellarwind23.metallics.content.block.MetallicsBlocks.*;

/**
 * Generates blockstates, models and item models for every {@link MBlock} / {@link MItem} and for the vanilla
 * overrides. Everything is driven by the entry's model type ({@code MetallicsBlocks.MDL_*}) and its optional texture override.
 */
public class MModelProvider extends FabricModelProvider {

    // facing=north is the model's default orientation
    private static final PropertyDispatch ROTATION_FACING = BlockModelGenerators.createHorizontalFacingDispatch();

    // facing=east is the wall torch model's default orientation
    private static final PropertyDispatch ROTATION_TORCH = BlockModelGenerators.createTorchHorizontalDispatch();

    private static ResourceLocation mod(String path) {
        return new ResourceLocation(Metallics.MOD_ID, path);
    }

    private static Variant variant(ResourceLocation model) {
        return Variant.variant().with(VariantProperties.MODEL, model);
    }

    /**
     * One block to generate: the {@link MBlock} describing it, its registry id and the block itself.
     * <p>
     * Models always live in the {@code metallics} namespace under the block's own path ({@code metallics:block/<path>}), which also holds
     * for vanilla blocks (their blockstate / item model are written to {@code minecraft}, they just point at these models).
     * If the block reuses another block's models, nothing is generated and the blockstate points at {@code metallics:block/<other path>}.
     */
    private record Ctx(MBlock<?> m, ResourceLocation id, Block block) {

        boolean reuses() {
            return m.reuseModel().isPresent();
        }

        String type() {
            return m.modelType();
        }

        /** Where textures come from: the texture override, or the block itself. */
        ResourceLocation texId() {
            return m.textureOverride().orElse(id);
        }

        ResourceLocation blockTexture() {
            return texId().withPrefix("block/");
        }

        ResourceLocation blockTexture(String suffix) {
            return new ResourceLocation(texId().getNamespace(), "block/" + texId().getPath() + suffix);
        }

        /** The model this block would generate itself. */
        ResourceLocation model(String suffix) {
            return mod("block/" + modelPath(id) + suffix);
        }

        /** The model the blockstate points at: the reused block's, or this block's own. */
        ResourceLocation usedModel(String suffix) {
            return m.reuseModel().map(r -> mod("block/" + modelPath(r) + suffix)).orElseGet(() -> model(suffix));
        }
    }

    public MModelProvider(FabricDataOutput output) {
        super(output);
    }

    /** Fails early if a block reuses the models of something that doesn't exist or isn't the same kind of block. */
    private static void checkReuse(Ctx c) {
        if (!c.reuses()) return;
        ResourceLocation other = c.m().reuseModel().orElseThrow();
        MBlock<?> owner = MBlock.BLOCKS.get(other);
        if (owner == null) {
            throw new IllegalStateException("'" + c.id() + "' reuses the models of '" + other + "', which isn't a registered block");
        }
        if (owner == c.m()) {
            throw new IllegalStateException("'" + c.id() + "' reuses its own models");
        }
        if (owner.reuseModel().isPresent()) {
            throw new IllegalStateException("'" + c.id() + "' reuses the models of '" + other + "', which reuses models itself");
        }
        if (!owner.modelType().equals(c.type())) {
            throw new IllegalStateException("'" + c.id() + "' (" + c.type() + ") reuses the models of '" + other + "', which is a '" + owner.modelType() + "' block");
        }
    }

    /** Generates the model at {@code c.model(suffix)}, or just returns the reused block's model location. */
    private static ResourceLocation make(BlockModelGenerators gen, Ctx c, ModelTemplate template, String suffix, TextureMapping textures) {
        return c.reuses() ? c.usedModel(suffix) : template.create(c.model(suffix), textures, gen.modelOutput);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators gen) {
        for (var entry : MBlock.BLOCKS.entrySet()) {
            MBlock<?> m = entry.getValue();
            Block block = MBlock.REGISTERED_BLOCKS.get(m);
            if (block == null) continue;

            Ctx c = new Ctx(m, entry.getKey(), block);
            checkReuse(c);

            switch (c.type()) {
                case MDL_CUBE -> cube(gen, c);
                case MDL_SLAB -> slab(gen, c);
                case MDL_STAIRS -> stairs(gen, c);
                case MDL_LADDER -> ladder(gen, c);
                case MDL_TRAPDOOR -> trapdoor(gen, c);
                case MDL_DOOR -> door(gen, c);
                case MDL_BUTTON -> button(gen, c);
                case MDL_PRESSURE_PLATE -> pressurePlate(gen, c);
                case MDL_BARS -> bars(gen, c);
                case MDL_CAMPFIRE -> gen.createCampfires(block);
                case MDL_VANILLA_CHAIN -> chain(gen, c, false);
                case MDL_THICK_CHAIN -> chain(gen, c, true);
                case MDL_VANILLA_LANTERN -> lantern(gen, c, MTemplates.VANILLA_LANTERN, MTemplates.VANILLA_HANGING_LANTERN);
                case MDL_ALT_LANTERN -> lantern(gen, c, MTemplates.ALT_LANTERN, MTemplates.ALT_HANGING_LANTERN);
                case MDL_THICK_LANTERN -> lantern(gen, c, MTemplates.THICK_LANTERN, MTemplates.THICK_HANGING_LANTERN);
                case MDL_TORCH -> torch(gen, c);
                case MDL_WALL_TORCH -> wallTorch(gen, c);
                case MDL_JACK_O_LANTERN -> jackOLantern(gen, c);
                case MDL_MESH_FENCE -> meshFence(gen, c);
                case MDL_PANE -> pane(gen, c);
                case MDL_MESH -> mesh(gen, c);
                case MDL_LAMP -> lamp(gen, c);
                case MDL_MESH_GATE -> meshGate(gen, c);
                case MDL_GRATE_SLAB -> grateSlab(gen, c);
                default -> throw new IllegalStateException("No datagen for model type '" + c.type() + "' (" + c.id() + ")");
            }
        }
    }

    // ---- full blocks ----

    private static void cube(BlockModelGenerators gen, Ctx c) {
        ResourceLocation model = make(gen, c, ModelTemplates.CUBE_ALL, "", new TextureMapping().put(TextureSlot.ALL, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.multiVariant(c.block(), variant(model)));
    }

    private static void slab(BlockModelGenerators gen, Ctx c) {
        MTextures.Slab s = MTextures.slab(c.texId().getPath());
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.BOTTOM, s.topBottom())
                .put(TextureSlot.TOP, s.topBottom())
                .put(TextureSlot.SIDE, s.side())
                .put(TextureSlot.UP, s.topBottom())
                .put(TextureSlot.DOWN, s.topBottom())
                .put(TextureSlot.PARTICLE, s.side());

        ResourceLocation bottom = make(gen, c, ModelTemplates.SLAB_BOTTOM, "", textures);
        ResourceLocation top = make(gen, c, ModelTemplates.SLAB_TOP, "_top", textures);
        ResourceLocation dbl = make(gen, c, MTemplates.CUBE_ALL_FACES, "_double", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createSlab(c.block(), bottom, top, dbl));
    }

    private static void stairs(BlockModelGenerators gen, Ctx c) {
        ResourceLocation texture = MTextures.stairs(c.texId().getPath());
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.BOTTOM, texture)
                .put(TextureSlot.TOP, texture)
                .put(TextureSlot.SIDE, texture);

        ResourceLocation straight = make(gen, c, ModelTemplates.STAIRS_STRAIGHT, "", textures);
        ResourceLocation inner = make(gen, c, ModelTemplates.STAIRS_INNER, "_inner", textures);
        ResourceLocation outer = make(gen, c, ModelTemplates.STAIRS_OUTER, "_outer", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createStairs(c.block(), inner, straight, outer));
    }

    private static void ladder(BlockModelGenerators gen, Ctx c) {
        ResourceLocation texture = MTextures.ladder(c.texId().getPath());
        ResourceLocation model = make(gen, c, MTemplates.LADDER, "", new TextureMapping().put(TextureSlot.TEXTURE, texture));

        gen.blockStateOutput.accept(MultiVariantGenerator.multiVariant(c.block(), variant(model)).with(ROTATION_FACING));
    }

    private static void button(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.button(c.texId().getPath()));

        ResourceLocation button = make(gen, c, ModelTemplates.BUTTON, "", textures);
        ResourceLocation pressed = make(gen, c, ModelTemplates.BUTTON_PRESSED, "_pressed", textures);
        make(gen, c, ModelTemplates.BUTTON_INVENTORY, "_inventory", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createButton(c.block(), button, pressed));
    }

    private static void pressurePlate(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.pressurePlate(c.texId().getPath()));

        ResourceLocation up = make(gen, c, ModelTemplates.PRESSURE_PLATE_UP, "", textures);
        ResourceLocation down = make(gen, c, ModelTemplates.PRESSURE_PLATE_DOWN, "_down", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createPressurePlate(c.block(), up, down));
    }

    private static void jackOLantern(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.FRONT, c.blockTexture())
                .put(TextureSlot.SIDE, new ResourceLocation("minecraft", "block/pumpkin_side"))
                .put(TextureSlot.TOP, new ResourceLocation("minecraft", "block/pumpkin_top"));

        ResourceLocation model = make(gen, c, ModelTemplates.CUBE_ORIENTABLE, "", textures);

        gen.blockStateOutput.accept(MultiVariantGenerator.multiVariant(c.block(), variant(model)).with(ROTATION_FACING));
    }

    private static void meshFence(BlockModelGenerators gen, Ctx c) {
        Block owner = c.block();
        if (c.reuses()) {
            owner = MBlock.REGISTERED_BLOCKS.get(MBlock.BLOCKS.get(c.m().reuseModel().orElseThrow()));
            if (owner == null) {
                throw new IllegalStateException("Mesh fence '" + c.id() + "' reuses a block that isn't registered");
            }
        }
        MeshFenceModels.generate(gen, c.id(), c.block(), owner);
    }

    // ---- panes / lamps / gates ----

    private static final List<String> COPPER_FAMILY = List.of("copper", "exposed_copper", "weathered_copper", "oxidized_copper");

    /** "waxed_copper_glass_pane" -> "copper" */
    private static String metalPrefix(Ctx c, String suffix) {
        String path = MTextures.unwaxed(c.texId().getPath());
        if (!path.endsWith(suffix)) {
            throw new IllegalStateException("'" + c.id() + "' (" + c.type() + ") should end with '" + suffix + "'");
        }
        return path.substring(0, path.length() - suffix.length());
    }

    /**
     * Models are always written to the metallics namespace, so a vanilla block that this mod overrides would land on the same path as a
     * mod block of the same name (minecraft:copper_lantern vs metallics:copper_lantern). Vanilla ids get their own folder.
     */
    static String modelPath(ResourceLocation blockId) {
        return blockId.getNamespace().equals("minecraft") ? "vanilla/" + blockId.getPath() : blockId.getPath();
    }

    private static ResourceLocation modTex(String path) {
        return mod("block/" + path);
    }

    private static boolean[] sides(int bits) {
        // bit 0..3 = north, east, south, west
        return new boolean[]{(bits & 1) != 0, (bits & 2) != 0, (bits & 4) != 0, (bits & 8) != 0};
    }

    private static final BooleanProperty[] SIDE_PROPS = {BlockStateProperties.NORTH, BlockStateProperties.EAST, BlockStateProperties.SOUTH, BlockStateProperties.WEST};

    /** Adds the models to the multipart whenever the four sides are connected exactly like {@code connected}. */
    private static void whenSides(MultiPartGenerator mp, boolean[] connected, ResourceLocation... models) {
        Condition.TerminalCondition cond = Condition.condition();
        for (int i = 0; i < 4; i++) {
            cond.term(SIDE_PROPS[i], connected[i]);
        }
        for (ResourceLocation model : models) {
            mp.with(cond, variant(model));
        }
    }

    private static void pane(BlockModelGenerators gen, Ctx c) {
        String glass = metalPrefix(c, "_glass_pane");
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PANE, modTex(glass + "_glass"))
                .put(TextureSlot.EDGE, modTex(glass + "_misc"));

        ResourceLocation post = make(gen, c, MTemplates.PANE_POST, "_post", textures);
        ResourceLocation side = make(gen, c, MTemplates.PANE_SIDE, "_side", textures);
        ResourceLocation sideAlt = make(gen, c, MTemplates.PANE_SIDE_ALT, "_side_alt", textures);
        ResourceLocation noside = make(gen, c, MTemplates.PANE_NOSIDE, "_noside", textures);
        ResourceLocation nosideAlt = make(gen, c, MTemplates.PANE_NOSIDE_ALT, "_noside_alt", textures);

        MultiPartGenerator mp = MultiPartGenerator.multiPart(c.block())
                .with(variant(post))
                .with(Condition.condition().term(BlockStateProperties.NORTH, true), variant(side))
                .with(Condition.condition().term(BlockStateProperties.EAST, true), variant(side).with(VariantProperties.Y_ROT, Rotation.R90))
                .with(Condition.condition().term(BlockStateProperties.SOUTH, true), variant(sideAlt))
                .with(Condition.condition().term(BlockStateProperties.WEST, true), variant(sideAlt).with(VariantProperties.Y_ROT, Rotation.R90))
                .with(Condition.condition().term(BlockStateProperties.NORTH, false), variant(noside))
                .with(Condition.condition().term(BlockStateProperties.EAST, false), variant(nosideAlt))
                .with(Condition.condition().term(BlockStateProperties.SOUTH, false), variant(nosideAlt).with(VariantProperties.Y_ROT, Rotation.R90))
                .with(Condition.condition().term(BlockStateProperties.WEST, false), variant(noside).with(VariantProperties.Y_ROT, Rotation.R270));
        gen.blockStateOutput.accept(mp);
    }

    private static void mesh(BlockModelGenerators gen, Ctx c) {
        String metal = metalPrefix(c, "_mesh");
        ResourceLocation grate = COPPER_FAMILY.contains(metal)
                ? new ResourceLocation("minecraft", "block/" + metal + "_grate")
                : modTex(metal + "_grate");
        TextureMapping textures = new TextureMapping()
                .put(MTemplates.MESH_SLOT, grate)
                .put(MTemplates.EDGE_SLOT, modTex(metal + "_misc"));

        ResourceLocation vert = make(gen, c, MTemplates.MESH_VERT, "_vert", textures);
        ResourceLocation side = make(gen, c, MTemplates.MESH_SIDE, "_side", textures);
        ResourceLocation sideAlt = make(gen, c, MTemplates.MESH_SIDE_ALT, "_side_alt", textures);
        ResourceLocation post = make(gen, c, MTemplates.MESH_POST, "_post", textures);
        ResourceLocation nosideN = make(gen, c, MTemplates.MESH_NOSIDE_N, "_noside_n", textures);
        ResourceLocation nosideE = make(gen, c, MTemplates.MESH_NOSIDE_E, "_noside_e", textures);
        ResourceLocation nosideS = make(gen, c, MTemplates.MESH_NOSIDE_S, "_noside_s", textures);
        ResourceLocation nosideW = make(gen, c, MTemplates.MESH_NOSIDE_W, "_noside_w", textures);

        MultiPartGenerator mp = MultiPartGenerator.multiPart(c.block())
                .with(variant(vert))
                .with(Condition.condition().term(BlockStateProperties.NORTH, true), variant(side))
                .with(Condition.condition().term(BlockStateProperties.EAST, true), variant(side).with(VariantProperties.Y_ROT, Rotation.R90))
                .with(Condition.condition().term(BlockStateProperties.SOUTH, true), variant(sideAlt))
                .with(Condition.condition().term(BlockStateProperties.WEST, true), variant(sideAlt).with(VariantProperties.Y_ROT, Rotation.R90));

        // every connection pattern gets the center post, except for straight runs (north+south or east+west only),
        // which get the "noside" pieces instead
        final int northSouth = 1 | 4;
        final int eastWest = 2 | 8;
        for (int bits = 0; bits < 16; bits++) {
            if (bits == northSouth) {
                whenSides(mp, sides(bits), nosideE, nosideW);
            } else if (bits == eastWest) {
                whenSides(mp, sides(bits), nosideN, nosideS);
            } else {
                whenSides(mp, sides(bits), post);
            }
        }
        gen.blockStateOutput.accept(mp);
    }

    private static void lamp(BlockModelGenerators gen, Ctx c) {
        ResourceLocation off = make(gen, c, ModelTemplates.CUBE_ALL, "", new TextureMapping().put(TextureSlot.ALL, c.blockTexture()));
        ResourceLocation on = make(gen, c, ModelTemplates.CUBE_ALL, "_on", new TextureMapping().put(TextureSlot.ALL, c.blockTexture("_on")));

        gen.blockStateOutput.accept(MultiVariantGenerator.multiVariant(c.block())
                .with(BlockModelGenerators.createBooleanModelDispatch(BlockStateProperties.LIT, on, off)));
    }

    private static void meshGate(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, c.blockTexture());

        // the model used by each (in_wall, open) combination, and its "_v" twin (no uvlock) for the other texture direction
        String[][] shapes = {{"", "false", "false"}, {"_open", "false", "true"}, {"_wall", "true", "false"}, {"_wall_open", "true", "true"}};
        MultiPartGenerator mp = MultiPartGenerator.multiPart(c.block());
        for (String[] shape : shapes) {
            boolean inWall = Boolean.parseBoolean(shape[1]);
            boolean open = Boolean.parseBoolean(shape[2]);
            ResourceLocation model = make(gen, c, MTemplates.gate(shape[0]), shape[0], textures);
            ResourceLocation modelV = make(gen, c, MTemplates.gate(shape[0] + "_v"), shape[0] + "_v", textures);

            for (Direction facing : Direction.Plane.HORIZONTAL) {
                Condition.TerminalCondition cond = Condition.condition()
                        .term(BlockStateProperties.HORIZONTAL_FACING, facing)
                        .term(BlockStateProperties.OPEN, open)
                        .term(BlockStateProperties.IN_WALL, inWall);
                Variant v = variant(model);
                Variant vV = variant(modelV);
                switch (facing) {
                    case EAST -> {
                        v.with(VariantProperties.Y_ROT, Rotation.R90);
                        vV.with(VariantProperties.Y_ROT, Rotation.R90);
                    }
                    case SOUTH -> {
                        v.with(VariantProperties.Y_ROT, Rotation.R180);
                        vV.with(VariantProperties.Y_ROT, Rotation.R180);
                    }
                    case WEST -> {
                        v.with(VariantProperties.Y_ROT, Rotation.R270);
                        vV.with(VariantProperties.Y_ROT, Rotation.R270);
                    }
                    default -> {}
                }
                v.with(VariantProperties.UV_LOCK, true);
                mp.with(cond, v);
                mp.with(cond, vV);
            }
        }
        make(gen, c, MTemplates.gate("_inventory"), "_inventory", textures);
        gen.blockStateOutput.accept(mp);
    }

    // ---- doors / trapdoors / bars ----

    private static void trapdoor(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, c.blockTexture());

        ResourceLocation top = make(gen, c, MTemplates.TRAPDOOR_TOP, "_top", textures);
        ResourceLocation bottom = make(gen, c, MTemplates.TRAPDOOR_BOTTOM, "_bottom", textures);
        ResourceLocation open = make(gen, c, MTemplates.TRAPDOOR_OPEN, "_open", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createTrapdoor(c.block(), top, bottom, open));
    }

    private static void door(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.TOP, c.blockTexture("_top"))
                .put(TextureSlot.BOTTOM, c.blockTexture("_bottom"));

        ResourceLocation[] v = new ResourceLocation[MTemplates.DOOR_PARTS.length];
        for (int i = 0; i < v.length; i++) {
            v[i] = make(gen, c, MTemplates.door(MTemplates.DOOR_PARTS[i]), "_" + MTemplates.DOOR_PARTS[i], textures);
        }

        gen.blockStateOutput.accept(BlockModelGenerators.createDoor(c.block(), v[0], v[1], v[2], v[3], v[4], v[5], v[6], v[7]));
    }

    private static void bars(BlockModelGenerators gen, Ctx c) {
        MTextures.Bars s = MTextures.bars(c.texId().getPath());
        TextureMapping textures = new TextureMapping()
                .put(MTemplates.BARS_SLOT, s.bars())
                .put(MTemplates.EDGE_SLOT, s.edge());

        ResourceLocation postEnds = make(gen, c, MTemplates.BARS_POST_ENDS, "_post_ends", textures);
        ResourceLocation post = make(gen, c, MTemplates.BARS_POST, "_post", textures);
        ResourceLocation cap = make(gen, c, MTemplates.BARS_CAP, "_cap", textures);
        ResourceLocation capAlt = make(gen, c, MTemplates.BARS_CAP_ALT, "_cap_alt", textures);
        ResourceLocation side = make(gen, c, MTemplates.BARS_SIDE, "_side", textures);
        ResourceLocation sideAlt = make(gen, c, MTemplates.BARS_SIDE_ALT, "_side_alt", textures);

        // Mirrors BlockModelGenerators#createIronBars (no generic createBars helper exists in 1.21.1)
        gen.blockStateOutput.accept(MultiPartGenerator.multiPart(c.block())
                .with(variant(postEnds))
                .with(Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, false), variant(post))
                .with(Condition.condition().term(BlockStateProperties.NORTH, true).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, false), variant(cap))
                .with(Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, true).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, false), variant(cap).with(VariantProperties.Y_ROT, Rotation.R90))
                .with(Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, true).term(BlockStateProperties.WEST, false), variant(capAlt))
                .with(Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, true), variant(capAlt).with(VariantProperties.Y_ROT, Rotation.R90))
                .with(Condition.condition().term(BlockStateProperties.NORTH, true), variant(side))
                .with(Condition.condition().term(BlockStateProperties.EAST, true), variant(side).with(VariantProperties.Y_ROT, Rotation.R90))
                .with(Condition.condition().term(BlockStateProperties.SOUTH, true), variant(sideAlt))
                .with(Condition.condition().term(BlockStateProperties.WEST, true), variant(sideAlt).with(VariantProperties.Y_ROT, Rotation.R90)));
    }

    // ---- chains / lanterns / torches ----

    private static void chain(BlockModelGenerators gen, Ctx c, boolean thick) {
        ResourceLocation model = thick
                ? make(gen, c, MTemplates.THICK_CHAIN, "", new TextureMapping().put(TextureSlot.ALL, c.blockTexture()))
                : make(gen, c, MTemplates.CHAIN, "", new TextureMapping()
                .put(TextureSlot.ALL, c.blockTexture())
                .put(TextureSlot.PARTICLE, c.blockTexture()));

        gen.createAxisAlignedPillarBlockCustomModel(c.block(), model);
    }


    private static void lantern(BlockModelGenerators gen, Ctx c, ModelTemplate standingTemplate, ModelTemplate hangingTemplate) {
        TextureMapping textures = new TextureMapping().put(MTemplates.LANTERN_SLOT, c.blockTexture());

        ResourceLocation standing = make(gen, c, standingTemplate, "", textures);
        ResourceLocation hanging = make(gen, c, hangingTemplate, "_hanging", textures);

        gen.blockStateOutput.accept(MultiVariantGenerator.multiVariant(c.block())
                .with(BlockModelGenerators.createBooleanModelDispatch(BlockStateProperties.HANGING, hanging, standing)));
    }

    private static void torch(BlockModelGenerators gen, Ctx c) {
        ResourceLocation model = make(gen, c, ModelTemplates.TORCH, "", new TextureMapping().put(TextureSlot.TORCH, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.multiVariant(c.block(), variant(model)));
    }

    private static void wallTorch(BlockModelGenerators gen, Ctx c) {
        ResourceLocation model = make(gen, c, ModelTemplates.WALL_TORCH, "", new TextureMapping().put(TextureSlot.TORCH, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.multiVariant(c.block(), variant(model)).with(ROTATION_TORCH));
    }

    // ---- items ----
    /** Block types that are handled somewhere else (vanilla's campfire helper) or aren't items at all. */
    private static final Set<String> NO_GENERATED_ITEM = Set.of(MDL_CAMPFIRE, MDL_WALL_TORCH);

    /** The block model a non-flat block item points at. */
    private static String blockModelSuffix(String blockType) {
        return switch (blockType) {
            case MDL_TRAPDOOR -> "_bottom";
            case MDL_BUTTON, MDL_MESH_FENCE, MDL_MESH_GATE -> "_inventory";
            default -> "";
        };
    }

    @Override
    public void generateItemModels(ItemModelGenerators gen) {
        Map<Block, MBlock<?>> blocks = new HashMap<>();
        MBlock.REGISTERED_BLOCKS.forEach((mBlock, block) -> blocks.put(block, mBlock));

        for (var entry : MItem.MOD_ITEMS.entrySet()) {
            ResourceLocation id = entry.getKey();
            MItem<?> m = entry.getValue();
            Item item = MItem.REGISTERED_MOD_ITEMS.get(m);
            if (item == null) continue;

            switch (Objects.requireNonNull(m).modelType()) {
                case MetallicsItems.MDL_FLAT -> flatItem(gen, id, item, m, ModelTemplates.FLAT_ITEM);
                case MetallicsItems.MDL_FLAT_HANDHELD -> flatItem(gen, id, item, m, ModelTemplates.FLAT_HANDHELD_ITEM);
                case MetallicsItems.MDL_BLOCK_ITEM -> blockItem(gen, id, item, m, blocks);
                case MetallicsItems.MDL_FLAT_BLOCK -> flatItemBlock(gen, id, item, m, ModelTemplates.FLAT_ITEM);
                default -> throw new IllegalStateException("No datagen for item model type '" + m.modelType() + "' (" + id + ")");
            }
        }
    }

    /** A plain flat item: texture {@code <ns>:item/<texture override or own path>}, or the model of the item it reuses. */
    private static void flatItem(ItemModelGenerators gen, ResourceLocation id, Item item, MItem<?> m, ModelTemplate template) {
        ResourceLocation itemModelLoc = ModelLocationUtils.getModelLocation(item);
        m.reuseModel().ifPresentOrElse(
                other -> gen.output.accept(itemModelLoc, new DelegatedModel(mod("item/" + other.getPath()))),
                () -> template.create(itemModelLoc,
                        TextureMapping.layer0(m.textureOverride().orElse(id).withPrefix("item/")), gen.output)
        );
    }

    /**
     * A flat item that takes its icon from the {@code block/} texture directory. The model itself is written to
     * {@code item/<path>}: {@code block/<path>} is the block's own model (e.g. the ladder), writing there would be a duplicate.
     */
    private static void flatItemBlock(ItemModelGenerators gen, ResourceLocation id, Item item, MItem<?> m, ModelTemplate template) {
        ResourceLocation itemModelLoc = ModelLocationUtils.getModelLocation(item);
        ResourceLocation t = m.textureOverride().orElse(id).withPrefix("block/");
        m.reuseModel().ifPresentOrElse(
                other -> gen.output.accept(itemModelLoc, new DelegatedModel(mod("item/" + other.getPath()))),
                () -> template.create(itemModelLoc,
                        TextureMapping.layer0(new ResourceLocation(t.getNamespace(), t.getPath().replace("_pane", ""))), gen.output)
        );
    }

    /**
     * The item of a block. What it points at depends on the block's model type: flat icon types get a generated flat model, everything
     * else points at the block's model. The item has its own {@code texture} / {@code reusing}, nothing is taken over from the block.
     */
    private static void blockItem(ItemModelGenerators gen, ResourceLocation id, Item item, MItem<?> m, Map<Block, MBlock<?>> blocks) {
        if (!(item instanceof BlockItem blockItem)) {
            throw new IllegalStateException("'" + id + "' is a " + m.modelType() + " item but not a BlockItem");
        }
        MBlock<?> block = blocks.get(blockItem.getBlock());
        if (block == null) {
            throw new IllegalStateException("'" + id + "' is a block item, but its block isn't an MBlock");
        }
        String type = block.modelType();
        if (NO_GENERATED_ITEM.contains(type)) return;

        ResourceLocation blockId = MBlock.BLOCKS.inverse().get(block);
        if (m.reuseModel().isPresent()) {
            MBlock<?> owner = MBlock.BLOCKS.get(m.reuseModel().orElseThrow());
            if (owner == null || !owner.modelType().equals(type)) {
                throw new IllegalStateException("'" + id + "' reuses '" + m.reuseModel().orElseThrow() + "', which isn't a " + type + " block");
            }
        }

        if (m.textureOverride().isPresent()) {
            throw new IllegalStateException("'" + id + "' is a " + type + " item, it uses the block's model so a texture override has no effect");
        }
        if (m.reuseModel().isEmpty() && block.reuseModel().isPresent()) {
            throw new IllegalStateException("The block of '" + id + "' reuses models, so the item has to say which ones as well (.reusing)");
        }
        String path = m.reuseModel().map(MModelProvider::modelPath).orElseGet(() -> {
            assert blockId != null;
            return modelPath(blockId);
        });
        ResourceLocation model = mod("block/" + path + blockModelSuffix(type));

        gen.output.accept(ModelLocationUtils.getModelLocation(item), new DelegatedModel(model));
    }

    private static void grateSlab(BlockModelGenerators gen, Ctx c) {
        MTextures.Slab s = MTextures.grateSlab(c.texId().getPath());
        TextureMapping textures = new TextureMapping()
                .put(MTemplates.GRATE, s.topBottom())
                .put(MTemplates.DOUBLE_GRATE, s.side());

        ResourceLocation bottom = make(gen, c, MTemplates.GRATE_SLAB_BOTTOM, "", textures);
        ResourceLocation top = make(gen, c, MTemplates.GRATE_SLAB_TOP, "_top", textures);
        ResourceLocation dbl = make(gen, c, MTemplates.GRATE_SLAB_DOUBLE, "_double", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createSlab(c.block(), bottom, top, dbl));
    }
}