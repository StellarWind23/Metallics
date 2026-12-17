package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.content.MetallicsItems;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MBlock;
import com.github.stellarwind23.metallics.util.MItem;
import com.mojang.math.Quadrant;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.model.VariantMutator;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jspecify.annotations.NonNull;

import java.util.*;

import static com.github.stellarwind23.metallics.content.MetallicsBlocks.*;
import static net.minecraft.client.data.models.BlockModelGenerators.*;

/**
 * Generates blockstates, models and item models for every {@link MBlock} / {@link MItem} and for the vanilla
 * {@link VOverrideBlock}s. Everything is driven by the entry's model type ({@code MetallicsBlocks.MDL_*}) and its optional texture override.
 */
public class MModelProvider extends FabricModelProvider {

    public static final VariantMutator NOP = variant -> variant;
    public static final VariantMutator X_ROT_90 = VariantMutator.X_ROT.withValue(Quadrant.R90);
    public static final VariantMutator X_ROT_180 = VariantMutator.X_ROT.withValue(Quadrant.R180);
    public static final VariantMutator X_ROT_270 = VariantMutator.X_ROT.withValue(Quadrant.R270);
    public static final VariantMutator Y_ROT_90 = VariantMutator.Y_ROT.withValue(Quadrant.R90);
    public static final VariantMutator Y_ROT_180 = VariantMutator.Y_ROT.withValue(Quadrant.R180);
    public static final VariantMutator Y_ROT_270 = VariantMutator.Y_ROT.withValue(Quadrant.R270);

    // facing=north is the model's default orientation
    private static final PropertyDispatch<VariantMutator> ROTATION_FACING = PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
            .select(Direction.NORTH, NOP)
            .select(Direction.EAST, Y_ROT_90)
            .select(Direction.SOUTH, Y_ROT_180)
            .select(Direction.WEST, Y_ROT_270);

    private static final PropertyDispatch<VariantMutator> ROTATION_TORCH = PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
            .select(Direction.EAST, NOP)
            .select(Direction.SOUTH, Y_ROT_90)
            .select(Direction.WEST, Y_ROT_180)
            .select(Direction.NORTH, Y_ROT_270);

    private static Identifier mod(String path) {
        return Identifier.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    /**
     * One block to generate: the {@link MBlock} describing it, its registry id and the block itself.
     * <p>
     * Models always live in the {@code metallics} namespace under the block's own path ({@code metallics:block/<path>}), which also holds
     * for vanilla blocks (their blockstate / item definition are written to {@code minecraft}, they just point at these models).
     * If the block reuses another block's models, nothing is generated and the blockstate points at {@code metallics:block/<other path>}.
     */
    private record Ctx(MBlock<?> m, Identifier id, Block block) {

        boolean reuses() {
            return m.reuseModel().isPresent();
        }

        String type() {
            return m.modelType();
        }

        /** Where textures come from: the texture override, or the block itself. */
        Identifier texId() {
            return m.textureOverride().orElse(id);
        }

        Identifier blockTexture() {
            return texId().withPrefix("block/");
        }

        Identifier blockTexture(String suffix) {
            return Identifier.fromNamespaceAndPath(texId().getNamespace(), "block/" + texId().getPath() + suffix);
        }

        /** The model this block would generate itself. */
        Identifier model(String suffix) {
            return mod("block/" + modelPath(id) + suffix);
        }

        /** The model the blockstate points at: the reused block's, or this block's own. */
        Identifier usedModel(String suffix) {
            return m.reuseModel().map(r -> mod("block/" + modelPath(r) + suffix)).orElseGet(() -> model(suffix));
        }
    }

    public MModelProvider(FabricDataOutput output) {
        super(output);
    }

    /** Fails early if a block reuses the models of something that doesn't exist or isn't the same kind of block. */
    private static void checkReuse(Ctx c) {
        if (!c.reuses()) return;
        Identifier other = c.m().reuseModel().orElseThrow();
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
    private static Identifier make(BlockModelGenerators gen, Ctx c, ModelTemplate template, String suffix, TextureMapping textures) {
        return c.reuses() ? c.usedModel(suffix) : template.create(c.model(suffix), textures, gen.modelOutput);
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators gen) {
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
        Identifier model = make(gen, c, ModelTemplates.CUBE_ALL, "", new TextureMapping().put(TextureSlot.ALL, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)));
    }

    private static void slab(BlockModelGenerators gen, Ctx c) {
        MTextures.Slab s = MTextures.slab(c.texId().getPath());
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.BOTTOM,    s.topBottom())
                .put(TextureSlot.TOP,       s.topBottom())
                .put(TextureSlot.SIDE,      s.side())
                .put(TextureSlot.UP,        s.topBottom())
                .put(TextureSlot.DOWN,      s.topBottom())
                .put(TextureSlot.PARTICLE,  s.side());

        Identifier bottom = make(gen, c, ModelTemplates.SLAB_BOTTOM, "", textures);
        Identifier top = make(gen, c, ModelTemplates.SLAB_TOP, "_top", textures);
        Identifier dbl = make(gen, c, MTemplates.CUBE_ALL_FACES, "_double", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createSlab(c.block(), plainVariant(bottom), plainVariant(top), plainVariant(dbl)));
    }

    private static void stairs(BlockModelGenerators gen, Ctx c) {
        Identifier texture = MTextures.stairs(c.texId().getPath());
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.BOTTOM,    texture)
                .put(TextureSlot.TOP,       texture)
                .put(TextureSlot.SIDE,      texture);

        Identifier straight = make(gen, c, ModelTemplates.STAIRS_STRAIGHT, "", textures);
        Identifier inner = make(gen, c, ModelTemplates.STAIRS_INNER, "_inner", textures);
        Identifier outer = make(gen, c, ModelTemplates.STAIRS_OUTER, "_outer", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createStairs(c.block(), plainVariant(inner), plainVariant(straight), plainVariant(outer)));
    }

    private static void ladder(BlockModelGenerators gen, Ctx c) {
        Identifier texture = MTextures.ladder(c.texId().getPath());

        Identifier model = make(gen, c, MTemplates.LADDER, "", new TextureMapping().put(TextureSlot.TEXTURE, texture));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)).with(ROTATION_FACING));

    }

    private static void button(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.button(c.texId().getPath()));

        Identifier button = make(gen, c, ModelTemplates.BUTTON, "", textures);
        Identifier pressed = make(gen, c, ModelTemplates.BUTTON_PRESSED, "_pressed", textures);
        Identifier inventory = make(gen, c, ModelTemplates.BUTTON_INVENTORY, "_inventory", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createButton(c.block(), plainVariant(button), plainVariant(pressed)));
    }

    private static void pressurePlate(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.pressurePlate(c.texId().getPath()));

        Identifier up = make(gen, c, ModelTemplates.PRESSURE_PLATE_UP, "", textures);
        Identifier down = make(gen, c, ModelTemplates.PRESSURE_PLATE_DOWN, "_down", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createPressurePlate(c.block(), plainVariant(up), plainVariant(down)));
    }

    private static void jackOLantern(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.FRONT, c.blockTexture())
                .put(TextureSlot.SIDE,  Identifier.withDefaultNamespace("block/pumpkin_side"))
                .put(TextureSlot.TOP,   Identifier.withDefaultNamespace("block/pumpkin_top"));

        Identifier model = make(gen, c, ModelTemplates.CUBE_ORIENTABLE, "", textures);

        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)).with(ROTATION_FACING));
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
    static String modelPath(Identifier blockId) {
        return blockId.getNamespace().equals("minecraft") ? "vanilla/" + blockId.getPath() : blockId.getPath();
    }

    private static Identifier modTex(String path) {
        return mod("block/" + path);
    }

    private static boolean[] sides(int bits) {
        // bit 0..3 = north, east, south, west
        return new boolean[]{(bits & 1) != 0, (bits & 2) != 0, (bits & 4) != 0, (bits & 8) != 0};
    }

    private static final BooleanProperty[] SIDE_PROPS = {BlockStateProperties.NORTH, BlockStateProperties.EAST, BlockStateProperties.SOUTH, BlockStateProperties.WEST};

    /** Adds the models to the multipart whenever the four sides are connected exactly like {@code connected}. */
    private static void whenSides(MultiPartGenerator mp, boolean[] connected, MultiVariant... models) {
        var cond = BlockModelGenerators.condition();
        for (int i = 0; i < 4; i++) {
            cond.term(SIDE_PROPS[i], connected[i]);
        }
        for (MultiVariant model : models) {
            mp.with(cond, model);
        }
    }

    private static void pane(BlockModelGenerators gen, Ctx c) {
        String glass = metalPrefix(c, "_glass_pane");
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PANE, modTex(glass + "_glass"))
                .put(TextureSlot.EDGE, modTex(glass + "_misc"));

        MultiVariant post = plainVariant(make(gen, c, MTemplates.PANE_POST, "_post", textures));
        MultiVariant side = plainVariant(make(gen, c, MTemplates.PANE_SIDE, "_side", textures));
        MultiVariant sideAlt = plainVariant(make(gen, c, MTemplates.PANE_SIDE_ALT, "_side_alt", textures));
        MultiVariant noside = plainVariant(make(gen, c, MTemplates.PANE_NOSIDE, "_noside", textures));
        MultiVariant nosideAlt = plainVariant(make(gen, c, MTemplates.PANE_NOSIDE_ALT, "_noside_alt", textures));

        MultiPartGenerator mp = MultiPartGenerator.multiPart(c.block());
        mp.with(post);
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.NORTH, true), side);
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.EAST, true), side.with(Y_ROT_90));
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.SOUTH, true), sideAlt);
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.WEST, true), sideAlt.with(Y_ROT_90));
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.NORTH, false), noside);
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.EAST, false), nosideAlt);
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.SOUTH, false), nosideAlt.with(Y_ROT_90));
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.WEST, false), noside.with(Y_ROT_270));
        gen.blockStateOutput.accept(mp);
    }

    private static void mesh(BlockModelGenerators gen, Ctx c) {
        String metal = metalPrefix(c, "_mesh");
        Identifier grate = COPPER_FAMILY.contains(metal)
                ? Identifier.withDefaultNamespace("block/" + metal + "_grate")
                : modTex(metal + "_grate");
        TextureMapping textures = new TextureMapping()
                .put(MTemplates.MESH_SLOT, grate)
                .put(MTemplates.EDGE_SLOT, modTex(metal + "_misc"));

        MultiVariant vert = plainVariant(make(gen, c, MTemplates.MESH_VERT, "_vert", textures));
        MultiVariant side = plainVariant(make(gen, c, MTemplates.MESH_SIDE, "_side", textures));
        MultiVariant sideAlt = plainVariant(make(gen, c, MTemplates.MESH_SIDE_ALT, "_side_alt", textures));
        MultiVariant post = plainVariant(make(gen, c, MTemplates.MESH_POST, "_post", textures));
        MultiVariant nosideN = plainVariant(make(gen, c, MTemplates.MESH_NOSIDE_N, "_noside_n", textures));
        MultiVariant nosideE = plainVariant(make(gen, c, MTemplates.MESH_NOSIDE_E, "_noside_e", textures));
        MultiVariant nosideS = plainVariant(make(gen, c, MTemplates.MESH_NOSIDE_S, "_noside_s", textures));
        MultiVariant nosideW = plainVariant(make(gen, c, MTemplates.MESH_NOSIDE_W, "_noside_w", textures));

        MultiPartGenerator mp = MultiPartGenerator.multiPart(c.block());
        mp.with(vert);
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.NORTH, true), side);
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.EAST, true), side.with(Y_ROT_90));
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.SOUTH, true), sideAlt);
        mp.with(BlockModelGenerators.condition().term(BlockStateProperties.WEST, true), sideAlt.with(Y_ROT_90));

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
        Identifier off = make(gen, c, ModelTemplates.CUBE_ALL, "", new TextureMapping().put(TextureSlot.ALL, c.blockTexture()));
        Identifier on = make(gen, c, ModelTemplates.CUBE_ALL, "_on", new TextureMapping().put(TextureSlot.ALL, c.blockTexture("_on")));

        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block()).with(
                PropertyDispatch.initial(BlockStateProperties.LIT)
                        .select(false, plainVariant(off))
                        .select(true, plainVariant(on))
        ));
    }

    private static void meshGate(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, c.blockTexture());

        // the model used by each (in_wall, open) combination, and its "_v" twin (no uvlock) for the other texture direction
        String[][] shapes = {{"", "false", "false"}, {"_open", "false", "true"}, {"_wall", "true", "false"}, {"_wall_open", "true", "true"}};
        MultiPartGenerator mp = MultiPartGenerator.multiPart(c.block());
        for (String[] shape : shapes) {
            boolean inWall = Boolean.parseBoolean(shape[1]);
            boolean open = Boolean.parseBoolean(shape[2]);
            MultiVariant model = plainVariant(make(gen, c, MTemplates.gate(shape[0]), shape[0], textures));
            MultiVariant modelV = plainVariant(make(gen, c, MTemplates.gate(shape[0] + "_v"), shape[0] + "_v", textures));

            for (Direction facing : Direction.Plane.HORIZONTAL) {
                var cond = BlockModelGenerators.condition()
                        .term(BlockStateProperties.HORIZONTAL_FACING, facing)
                        .term(BlockStateProperties.OPEN, open)
                        .term(BlockStateProperties.IN_WALL, inWall);
                VariantMutator rot = switch (facing) {
                    case EAST -> Y_ROT_90;
                    case SOUTH -> Y_ROT_180;
                    case WEST -> Y_ROT_270;
                    default -> NOP;
                };
                mp.with(cond, model.with(rot).with(VariantMutator.UV_LOCK.withValue(true)));
                mp.with(cond, modelV.with(rot));
            }
        }
        make(gen, c, MTemplates.gate("_inventory"), "_inventory", textures);
        gen.blockStateOutput.accept(mp);
    }

    // ---- doors / trapdoors / bars ----

    private static void trapdoor(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, c.blockTexture());

        Identifier top = make(gen, c, MTemplates.TRAPDOOR_TOP, "_top", textures);
        Identifier bottom = make(gen, c, MTemplates.TRAPDOOR_BOTTOM, "_bottom", textures);
        Identifier open = make(gen, c, MTemplates.TRAPDOOR_OPEN, "_open", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createTrapdoor(c.block(), plainVariant(top), plainVariant(bottom), plainVariant(open)));
    }

    private static void door(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.TOP,       c.blockTexture("_top"))
                .put(TextureSlot.BOTTOM,    c.blockTexture("_bottom"));

        MultiVariant[] v = new MultiVariant[MTemplates.DOOR_PARTS.length];
        for (int i = 0; i < v.length; i++) {
            v[i] = plainVariant(make(gen, c, MTemplates.door(MTemplates.DOOR_PARTS[i]), "_" + MTemplates.DOOR_PARTS[i], textures));
        }

        gen.blockStateOutput.accept(BlockModelGenerators.createDoor(c.block(), v[0], v[1], v[2], v[3], v[4], v[5], v[6], v[7]));
    }

    private static void bars(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping()
                .put(MTemplates.BARS_SLOT, c.blockTexture())
                .put(MTemplates.EDGE_SLOT, c.blockTexture());

        gen.createBars(c.block(),
                make(gen, c, MTemplates.BARS_POST_ENDS, "_post_ends", textures),
                make(gen, c, MTemplates.BARS_POST, "_post", textures),
                make(gen, c, MTemplates.BARS_CAP, "_cap", textures),
                make(gen, c, MTemplates.BARS_CAP_ALT, "_cap_alt", textures),
                make(gen, c, MTemplates.BARS_SIDE, "_side", textures),
                make(gen, c, MTemplates.BARS_SIDE_ALT, "_side_alt", textures));

    }

    // ---- chains / lanterns / torches ----

    private static void chain(BlockModelGenerators gen, Ctx c, boolean thick) {
        Identifier model = thick
                ? make(gen, c, MTemplates.THICK_CHAIN, "", new TextureMapping().put(TextureSlot.ALL, c.blockTexture()))
                : make(gen, c, ModelTemplates.CHAIN, "", new TextureMapping().put(TextureSlot.TEXTURE, c.blockTexture()));

        gen.createAxisAlignedPillarBlockCustomModel(c.block(), plainVariant(model));
    }

    private static void lantern(BlockModelGenerators gen, Ctx c, ModelTemplate standingTemplate, ModelTemplate hangingTemplate) {
        TextureMapping textures = new TextureMapping().put(MTemplates.LANTERN_SLOT, c.blockTexture());

        Identifier standing = make(gen, c, standingTemplate, "", textures);
        Identifier hanging = make(gen, c, hangingTemplate, "_hanging", textures);

        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block()).with(
                PropertyDispatch.initial(BlockStateProperties.HANGING)
                        .select(false, plainVariant(standing))
                        .select(true, plainVariant(hanging))
        ));
    }

    private static void torch(BlockModelGenerators gen, Ctx c) {
        Identifier model = make(gen, c, ModelTemplates.TORCH, "", new TextureMapping().put(TextureSlot.TORCH, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)));

    }

    private static void wallTorch(BlockModelGenerators gen, Ctx c) {
        Identifier model = make(gen, c, ModelTemplates.WALL_TORCH, "", new TextureMapping().put(TextureSlot.TORCH, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)).with(ROTATION_TORCH));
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
            Identifier id = entry.getKey();
            MItem<?> m = entry.getValue();
            Item item = MItem.REGISTERED_MOD_ITEMS.get(m);
            if (item == null) continue;

            switch (m.modelType()) {
                case MetallicsItems.MDL_FLAT -> flatItem(gen, id, item, m, ModelTemplates.FLAT_ITEM);
                case MetallicsItems.MDL_FLAT_HANDHELD -> flatItem(gen, id, item, m, ModelTemplates.FLAT_HANDHELD_ITEM);
                case MetallicsItems.MDL_BLOCK_ITEM -> blockItem(gen, id, item, m, blocks);
                case MetallicsItems.MDL_FLAT_BLOCK -> flatItemBlock(gen, id, item, m, ModelTemplates.FLAT_ITEM);
                default -> throw new IllegalStateException("No datagen for item model type '" + m.modelType() + "' (" + id + ")");
            }
        }
    }

    /** A plain flat item: texture {@code <ns>:item/<texture override or own path>}, or the model of the item it reuses. */
    private static void flatItem(ItemModelGenerators gen, Identifier id, Item item, MItem<?> m, ModelTemplate template) {
        Identifier model = m.reuseModel()
                .map(other -> mod("item/" + other.getPath()))
                .orElseGet(() -> template.create(mod("item/" + id.getPath()),
                        TextureMapping.layer0(m.textureOverride().orElse(id).withPrefix("item/")), gen.modelOutput));
        gen.itemModelOutput.accept(item, ItemModelUtils.plainModel(model));
    }

    /**
     * A flat item that takes its icon from the {@code block/} texture directory. The model itself is written to
     * {@code item/<path>}: {@code block/<path>} is the block's own model (e.g. the ladder), writing there would be a duplicate.
     */
    private static void flatItemBlock(ItemModelGenerators gen, Identifier id, Item item, MItem<?> m, ModelTemplate template) {
        Identifier t = m.textureOverride().orElse(id).withPrefix("block/");
        Identifier model = m.reuseModel()
                .map(other -> mod("item/" + other.getPath()))
                .orElseGet(() -> template.create(mod("item/" + id.getPath()),
                        TextureMapping.layer0(Identifier.fromNamespaceAndPath(t.getNamespace(), t.getPath().replace("_pane", ""))), gen.modelOutput));
        gen.itemModelOutput.accept(item, ItemModelUtils.plainModel(model));
    }

    /**
     * The item of a block. What it points at depends on the block's model type: flat icon types get a generated flat model, everything
     * else points at the block's model. The item has its own {@code texture} / {@code reusing}, nothing is taken over from the block.
     */
    private static void blockItem(ItemModelGenerators gen, Identifier id, Item item, MItem<?> m, Map<Block, MBlock<?>> blocks) {
        if (!(item instanceof BlockItem blockItem)) {
            throw new IllegalStateException("'" + id + "' is a " + m.modelType() + " item but not a BlockItem");
        }
        MBlock<?> block = blocks.get(blockItem.getBlock());
        if (block == null) {
            throw new IllegalStateException("'" + id + "' is a block item, but its block isn't an MBlock");
        }
        String type = block.modelType();
        if (NO_GENERATED_ITEM.contains(type)) return;

        Identifier blockId = MBlock.BLOCKS.inverse().get(block);
        if (m.reuseModel().isPresent()) {
            MBlock<?> owner = MBlock.BLOCKS.get(m.reuseModel().orElseThrow());
            if (owner == null || !owner.modelType().equals(type)) {
                throw new IllegalStateException("'" + id + "' reuses '" + m.reuseModel().orElseThrow() + "', which isn't a " + type + " block");
            }
        }

        Identifier model;
        if (m.textureOverride().isPresent()) {
            throw new IllegalStateException("'" + id + "' is a " + type + " item, it uses the block's model so a texture override has no effect");
        }
        if (m.reuseModel().isEmpty() && block.reuseModel().isPresent()) {
            throw new IllegalStateException("The block of '" + id + "' reuses models, so the item has to say which ones as well (.reusing)");
        }
        String path = m.reuseModel().map(MModelProvider::modelPath).orElseGet(() -> modelPath(blockId));
        model = mod("block/" + path + blockModelSuffix(type));

        gen.itemModelOutput.accept(item, ItemModelUtils.plainModel(model));
    }

    private static final TextureSlot GRATE = TextureSlot.create("grate");
    private static final TextureSlot DOUBLE_GRATE = TextureSlot.create("double_grate");

    private static final ModelTemplate GRATE_SLAB_TOP = new ModelTemplate(
            Optional.of(Identifier.fromNamespaceAndPath(Metallics.MOD_ID, "block/template_grate_slab_top")),
            Optional.of("_top"),
            GRATE,
            DOUBLE_GRATE
    );

    private static final ModelTemplate GRATE_SLAB_BOTTOM = new ModelTemplate(
            Optional.of(Identifier.fromNamespaceAndPath(Metallics.MOD_ID, "block/template_grate_slab")),
            Optional.empty(),
            GRATE,
            DOUBLE_GRATE
    );

    private static final ModelTemplate GRATE_SLAB_DOUBLE = new ModelTemplate(
            Optional.of(Identifier.fromNamespaceAndPath(Metallics.MOD_ID, "block/template_grate_slab_double")),
            Optional.of("_double"),
            GRATE,
            DOUBLE_GRATE
    );


    private static void grateSlab(BlockModelGenerators gen, Ctx c) {
        MTextures.Slab s = MTextures.grateSlab(c.texId().getPath());
        TextureMapping textures = new TextureMapping()
                .put(GRATE, s.topBottom())
                .put(DOUBLE_GRATE,  s.side());

        Identifier bottom = make(gen, c, GRATE_SLAB_BOTTOM, "", textures);
        Identifier top = make(gen, c,    GRATE_SLAB_TOP, "_top", textures);
        Identifier dbl = make(gen, c,    GRATE_SLAB_DOUBLE, "_double", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createSlab(c.block(), plainVariant(bottom), plainVariant(top), plainVariant(dbl)));
    }
}
