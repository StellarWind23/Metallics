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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Optional;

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

        ResourceLocation itemTexture() {
            return texId().withPrefix("item/");
        }

        /** The model this block would generate itself. */
        ResourceLocation model(String suffix) {
            return mod("block/" + id.getPath() + suffix);
        }

        /** The model the blockstate points at: the reused block's, or this block's own. */
        ResourceLocation usedModel(String suffix) {
            return m.reuseModel().map(r -> mod("block/" + r.getPath() + suffix)).orElseGet(() -> model(suffix));
        }

        ResourceLocation itemModel() {
            return mod("item/" + id.getPath());
        }

        ResourceLocation usedItemModel() {
            return m.reuseModel().map(r -> mod("item/" + r.getPath())).orElseGet(this::itemModel);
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

    /** Same for the flat inventory icon {@code metallics:item/<path>}. */
    private static ResourceLocation makeFlatItem(BlockModelGenerators gen, Ctx c, ResourceLocation texture) {
        return c.reuses() ? c.usedItemModel() : ModelTemplates.FLAT_ITEM.create(c.itemModel(), TextureMapping.layer0(texture), gen.modelOutput);
    }

    /** Blocks without an item (the brushing blocks, wall torches) must not get an item model, they would all collide on minecraft:air. */
    private static void registerItem(BlockModelGenerators gen, Block block, ResourceLocation model) {
        if (block.asItem() != Items.AIR) {
            gen.registerSimpleItemModel(block, model);
        }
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
        registerItem(gen, c.block(), model);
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
        registerItem(gen, c.block(), bottom);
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
        registerItem(gen, c.block(), straight);
    }

    private static void ladder(BlockModelGenerators gen, Ctx c) {
        ResourceLocation texture = MTextures.ladder(c.texId().getPath());

        ResourceLocation model = make(gen, c, MTemplates.LADDER, "", new TextureMapping().put(TextureSlot.TEXTURE, texture));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)).with(ROTATION_FACING));

        // flat inventory icon using the block texture
        registerItem(gen, c.block(), makeFlatItem(gen, c, texture));
    }

    private static void button(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.button(c.texId().getPath()));

        ResourceLocation button = make(gen, c, ModelTemplates.BUTTON, "", textures);
        ResourceLocation pressed = make(gen, c, ModelTemplates.BUTTON_PRESSED, "_pressed", textures);
        ResourceLocation inventory = make(gen, c, ModelTemplates.BUTTON_INVENTORY, "_inventory", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createButton(c.block(), plainVariant(button), plainVariant(pressed)));
        registerItem(gen, c.block(), inventory);
    }

    private static void pressurePlate(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.pressurePlate(c.texId().getPath()));

        ResourceLocation up = make(gen, c, ModelTemplates.PRESSURE_PLATE_UP, "", textures);
        ResourceLocation down = make(gen, c, ModelTemplates.PRESSURE_PLATE_DOWN, "_down", textures);

        gen.blockStateOutput.accept(BlockModelGenerators.createPressurePlate(c.block(), plainVariant(up), plainVariant(down)));
        registerItem(gen, c.block(), up);
    }

    private static void jackOLantern(BlockModelGenerators gen, Ctx c) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.FRONT, c.blockTexture())
                .put(TextureSlot.SIDE,  ResourceLocation.withDefaultNamespace("block/pumpkin_side"))
                .put(TextureSlot.TOP,   ResourceLocation.withDefaultNamespace("block/pumpkin_top"));

        ResourceLocation model = make(gen, c, ModelTemplates.CUBE_ORIENTABLE, "", textures);

        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)).with(ROTATION_FACING));
        registerItem(gen, c.block(), model);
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
        registerItem(gen, c.block(), bottom);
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
        registerItem(gen, c.block(), makeFlatItem(gen, c, c.itemTexture()));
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

        // flat inventory icon using the bars texture
        registerItem(gen, c.block(), makeFlatItem(gen, c, c.blockTexture()));
    }

    // ---- chains / lanterns / torches ----

    private static void chain(BlockModelGenerators gen, Ctx c, boolean thick) {
        ResourceLocation model = thick
                ? make(gen, c, MTemplates.THICK_CHAIN, "", new TextureMapping().put(TextureSlot.ALL, c.blockTexture()))
                : make(gen, c, ModelTemplates.CHAIN, "", new TextureMapping().put(TextureSlot.TEXTURE, c.blockTexture()));

        gen.createAxisAlignedPillarBlockCustomModel(c.block(), plainVariant(model));
        // flat inventory icon from the item texture
        registerItem(gen, c.block(), makeFlatItem(gen, c, c.itemTexture()));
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
        registerItem(gen, c.block(), makeFlatItem(gen, c, c.itemTexture()));
    }

    private static void torch(BlockModelGenerators gen, Ctx c) {
        ResourceLocation model = make(gen, c, ModelTemplates.TORCH, "", new TextureMapping().put(TextureSlot.TORCH, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)));

        // flat inventory icon using the block texture, like vanilla torches
        registerItem(gen, c.block(), makeFlatItem(gen, c, c.blockTexture()));
    }

    private static void wallTorch(BlockModelGenerators gen, Ctx c) {
        ResourceLocation model = make(gen, c, ModelTemplates.WALL_TORCH, "", new TextureMapping().put(TextureSlot.TORCH, c.blockTexture()));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(c.block(), plainVariant(model)).with(ROTATION_TORCH));
    }

    // ---- items ----

    @Override
    public void generateItemModels(ItemModelGenerators gen) {
        for (var entry : MItem.MOD_ITEMS.entrySet()) {
            MItem<?> m = entry.getValue();
            Item item = MItem.REGISTERED_MOD_ITEMS.get(m);
            if (item == null) continue;

            ModelTemplate template = switch (m.modelType()) {
                case MetallicsItems.MDL_FLAT -> ModelTemplates.FLAT_ITEM;
                case MetallicsItems.MDL_FLAT_HANDHELD -> ModelTemplates.FLAT_HANDHELD_ITEM;
                // block items get their model from the block (see generateBlockStateModels)
                case MetallicsItems.MDL_BLOCK_ITEM -> null;
                default -> throw new IllegalStateException("No datagen for item model type '" + m.modelType() + "' (" + entry.getKey() + ")");
            };
            if (template == null) continue;

            if (m.textureOverride().isEmpty() && entry.getKey().getNamespace().equals(Metallics.MOD_ID)) {
                gen.generateFlatItem(item, template);
            } else {
                // vanilla item (or one with another texture): model goes to metallics:item/<path>, the item definition to the item's own id
                ResourceLocation texture = m.textureOverride().orElse(entry.getKey()).withPrefix("item/");
                ResourceLocation model = template.create(mod("item/" + entry.getKey().getPath()), TextureMapping.layer0(texture), gen.modelOutput);
                gen.itemModelOutput.accept(item, ItemModelUtils.plainModel(model));
            }
        }
    }
}
