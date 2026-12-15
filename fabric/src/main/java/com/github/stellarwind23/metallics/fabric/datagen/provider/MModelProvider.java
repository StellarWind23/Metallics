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
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.model.VariantMutator;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static com.github.stellarwind23.metallics.content.MetallicsBlocks.*;
import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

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

    private static ResourceLocation mod(String path) {
        return ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    /**
     * One block to generate: the {@link MBlock} describing it, its registry id and the block itself.
     * <p>
     * Models always live in the {@code metallics} namespace under the block's own path ({@code metallics:block/<path>}), which also holds
     * for vanilla blocks (their blockstate / item definition are written to {@code minecraft}, they just point at these models).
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
            return ResourceLocation.fromNamespaceAndPath(texId().getNamespace(), "block/" + texId().getPath() + suffix);
        }

        /** The model this block would generate itself. */
        ResourceLocation model(String suffix) {
            return mod("block/" + id.getPath() + suffix);
        }

        /** The model the blockstate points at: the reused block's, or this block's own. */
        ResourceLocation usedModel(String suffix) {
            return m.reuseModel().map(r -> mod("block/" + r.getPath() + suffix)).orElseGet(() -> model(suffix));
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
                // still hand-written (they work already), nothing to generate yet
                case MDL_PANE, MDL_LAMP, MDL_MESH_GATE -> {}
                default -> throw new IllegalStateException("No datagen for model type '" + c.type() + "' (" + c.id() + ")");
            }
        }
    }

    // ---- full blocks ----

    private static void cube(BlockModelGenerators gen, Ctx c) {
        ResourceLocation model = make(gen, c, ModelTemplates.CUBE_ALL, "", new TextureMapping().put(TextureSlot.ALL, c.blockTexture()));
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

        ResourceLocation bottom = make(gen, c, ModelTemplates.SLAB_BOTTOM, "", textures);
        ResourceLocation top = make(gen, c, ModelTemplates.SLAB_TOP, "_top", textures);
        ResourceLocation dbl = make(gen, c, MTemplates.CUBE_ALL_FACES, "_double", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createSlab(c.block(), plainVariant(bottom), plainVariant(top), plainVariant(dbl)));
    }

    private static void stairs(BlockModelGenerators gen, Ctx c) {
        ResourceLocation texture = MTextures.stairs(c.texId().getPath());
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.BOTTOM,    texture)
                .put(TextureSlot.TOP,       texture)
                .put(TextureSlot.SIDE,      texture);

        ResourceLocation straight = make(gen, c, ModelTemplates.STAIRS_STRAIGHT, "", textures);
        ResourceLocation inner = make(gen, c, ModelTemplates.STAIRS_INNER, "_inner", textures);
        ResourceLocation outer = make(gen, c, ModelTemplates.STAIRS_OUTER, "_outer", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createStairs(c.block(), plainVariant(inner), plainVariant(straight), plainVariant(outer)));
    }

    private static void ladder(BlockModelGenerators gen, Ctx c) {
        ResourceLocation texture = MTextures.ladder(c.texId().getPath());

        ResourceLocation model = make(gen, c, MTemplates.LADDER, "", new TextureMapping().put(TextureSlot.TEXTURE, texture));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)).with(ROTATION_FACING));

    }

    private static void button(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.button(c.texId().getPath()));

        ResourceLocation button = make(gen, c, ModelTemplates.BUTTON, "", textures);
        ResourceLocation pressed = make(gen, c, ModelTemplates.BUTTON_PRESSED, "_pressed", textures);
        ResourceLocation inventory = make(gen, c, ModelTemplates.BUTTON_INVENTORY, "_inventory", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createButton(c.block(), plainVariant(button), plainVariant(pressed)));
    }

    private static void pressurePlate(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.pressurePlate(c.texId().getPath()));

        ResourceLocation up = make(gen, c, ModelTemplates.PRESSURE_PLATE_UP, "", textures);
        ResourceLocation down = make(gen, c, ModelTemplates.PRESSURE_PLATE_DOWN, "_down", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createPressurePlate(c.block(), plainVariant(up), plainVariant(down)));
    }

    private static void jackOLantern(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.FRONT, c.blockTexture())
                .put(TextureSlot.SIDE,  ResourceLocation.withDefaultNamespace("block/pumpkin_side"))
                .put(TextureSlot.TOP,   ResourceLocation.withDefaultNamespace("block/pumpkin_top"));

        ResourceLocation model = make(gen, c, ModelTemplates.CUBE_ORIENTABLE, "", textures);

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

    // ---- doors / trapdoors / bars ----

    private static void trapdoor(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, c.blockTexture());

        ResourceLocation top = make(gen, c, MTemplates.TRAPDOOR_TOP, "_top", textures);
        ResourceLocation bottom = make(gen, c, MTemplates.TRAPDOOR_BOTTOM, "_bottom", textures);
        ResourceLocation open = make(gen, c, MTemplates.TRAPDOOR_OPEN, "_open", textures);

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
        ResourceLocation model = thick
                ? make(gen, c, MTemplates.THICK_CHAIN, "", new TextureMapping().put(TextureSlot.ALL, c.blockTexture()))
                : make(gen, c, ModelTemplates.CHAIN, "", new TextureMapping().put(TextureSlot.TEXTURE, c.blockTexture()));

        gen.createAxisAlignedPillarBlockCustomModel(c.block(), plainVariant(model));
    }

    private static void lantern(BlockModelGenerators gen, Ctx c, ModelTemplate standingTemplate, ModelTemplate hangingTemplate) {
        TextureMapping textures = new TextureMapping().put(MTemplates.LANTERN_SLOT, c.blockTexture());

        ResourceLocation standing = make(gen, c, standingTemplate, "", textures);
        ResourceLocation hanging = make(gen, c, hangingTemplate, "_hanging", textures);

        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block()).with(
                PropertyDispatch.initial(BlockStateProperties.HANGING)
                        .select(false, plainVariant(standing))
                        .select(true, plainVariant(hanging))
        ));
    }

    private static void torch(BlockModelGenerators gen, Ctx c) {
        ResourceLocation model = make(gen, c, ModelTemplates.TORCH, "", new TextureMapping().put(TextureSlot.TORCH, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)));

    }

    private static void wallTorch(BlockModelGenerators gen, Ctx c) {
        ResourceLocation model = make(gen, c, ModelTemplates.WALL_TORCH, "", new TextureMapping().put(TextureSlot.TORCH, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)).with(ROTATION_TORCH));
    }

    // ---- items ----

    /** Block items whose icon is a flat texture (generated as {@code metallics:item/<path>}); all other block items point at a block model. */
    private static final Set<String> FLAT_BLOCK_ITEMS = Set.of(MDL_DOOR, MDL_LADDER, MDL_TORCH, MDL_BARS,
            MDL_VANILLA_CHAIN, MDL_THICK_CHAIN, MDL_VANILLA_LANTERN, MDL_ALT_LANTERN, MDL_THICK_LANTERN);

    /** Of the flat ones, these use a texture from {@code block/} (there is no {@code item/} texture for them). */
    private static final Set<String> BLOCK_TEXTURE_ICONS = Set.of(MDL_LADDER, MDL_TORCH, MDL_BARS);

    /** Block types that are handled somewhere else (vanilla's campfire helper, hand-written files) or aren't items at all. */
    private static final Set<String> NO_GENERATED_ITEM = Set.of(MDL_CAMPFIRE, MDL_WALL_TORCH, MDL_PANE, MDL_LAMP, MDL_MESH_GATE);

    /** The block model a non-flat block item points at. */
    private static String blockModelSuffix(String blockType) {
        return switch (blockType) {
            case MDL_TRAPDOOR -> "_bottom";
            case MDL_BUTTON, MDL_MESH_FENCE -> "_inventory";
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

            switch (m.modelType()) {
                case MetallicsItems.MDL_FLAT -> flatItem(gen, id, item, m, ModelTemplates.FLAT_ITEM);
                case MetallicsItems.MDL_FLAT_HANDHELD -> flatItem(gen, id, item, m, ModelTemplates.FLAT_HANDHELD_ITEM);
                case MetallicsItems.MDL_BLOCK_ITEM -> blockItem(gen, id, item, m, blocks);
                default -> throw new IllegalStateException("No datagen for item model type '" + m.modelType() + "' (" + id + ")");
            }
        }
    }

    /** A plain flat item: texture {@code <ns>:item/<texture override or own path>}, or the model of the item it reuses. */
    private static void flatItem(ItemModelGenerators gen, ResourceLocation id, Item item, MItem<?> m, ModelTemplate template) {
        ResourceLocation model = m.reuseModel()
                .map(other -> mod("item/" + other.getPath()))
                .orElseGet(() -> template.create(mod("item/" + id.getPath()),
                        TextureMapping.layer0(m.textureOverride().orElse(id).withPrefix("item/")), gen.modelOutput));
        gen.itemModelOutput.accept(item, ItemModelUtils.plainModel(model));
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

        ResourceLocation model;
        if (FLAT_BLOCK_ITEMS.contains(type)) {
            model = m.reuseModel()
                    .map(other -> mod("item/" + other.getPath()))
                    .orElseGet(() -> {
                        ResourceLocation base = m.textureOverride().orElse(id);
                        ResourceLocation texture = type.equals(MDL_LADDER) ? MTextures.ladder(base.getPath())
                                : BLOCK_TEXTURE_ICONS.contains(type) ? base.withPrefix("block/")
                                : base.withPrefix("item/");
                        return ModelTemplates.FLAT_ITEM.create(mod("item/" + id.getPath()), TextureMapping.layer0(texture), gen.modelOutput);
                    });
        } else {
            if (m.textureOverride().isPresent()) {
                throw new IllegalStateException("'" + id + "' is a " + type + " item, it uses the block's model so a texture override has no effect");
            }
            if (m.reuseModel().isEmpty() && block.reuseModel().isPresent()) {
                throw new IllegalStateException("The block of '" + id + "' reuses models, so the item has to say which ones as well (.reusing)");
            }
            String path = m.reuseModel().map(ResourceLocation::getPath).orElse(blockId.getPath());
            model = mod("block/" + path + blockModelSuffix(type));
        }
        gen.itemModelOutput.accept(item, ItemModelUtils.plainModel(model));
    }
}
