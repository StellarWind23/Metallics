package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.content.MetallicsVanillaOverrides;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MBlock;
import com.github.stellarwind23.metallics.util.MItem;
import com.github.stellarwind23.metallics.util.VOverrideBlock;
import com.github.stellarwind23.metallics.util.VOverrideItem;
import com.mojang.math.Quadrant;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.model.VariantMutator;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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
     * One block to generate. {@code block} is what the blockstate/item are written for (possibly a vanilla block), {@code id} names the
     * models ({@code metallics:block/<id path>}).
     * <p>
     * The override is either another block's id, whose textures (and, for cube/door/trapdoor/fence/chain, models) are used instead of
     * this block's own, or a literal texture location starting with {@code block/}.
     */
    private record BlockTarget(Block block, ResourceLocation id, String type, Optional<ResourceLocation> override) {

        boolean literal() {
            return override.isPresent() && override.orElseThrow().getPath().startsWith("block/");
        }

        /** True if the override names another block whose models / textures are used. */
        boolean reuses() {
            return override.isPresent() && !literal();
        }

        /** Registry path that textures and reused models are derived from. */
        String base() {
            return reuses() ? override.orElseThrow().getPath() : id.getPath();
        }

        ResourceLocation model(String suffix) {
            return mod("block/" + id.getPath() + suffix);
        }

        ResourceLocation ownerModel(String suffix) {
            return mod("block/" + base() + suffix);
        }

        ResourceLocation itemModel() {
            return mod("item/" + id.getPath());
        }

        ResourceLocation ownerItemModel() {
            return mod("item/" + base());
        }

        ResourceLocation blockTexture() {
            return literal() ? override.orElseThrow() : mod("block/" + base());
        }

        ResourceLocation itemTexture() {
            if (literal()) {
                ResourceLocation o = override.orElseThrow();
                return ResourceLocation.fromNamespaceAndPath(o.getNamespace(), "item/" + o.getPath().substring("block/".length()));
            }
            return mod("item/" + base());
        }

        void noLiteral() {
            if (literal()) {
                throw new IllegalStateException("'" + id + "' (" + type + ") doesn't support a literal texture override '" + override.orElseThrow() + "'");
            }
        }
    }

    //TODO: Replace ItemTarget & BlockTarget with just grabbing a list of MBlock & MItem & then using temporary lists as it looks like they contain the exact same data as both M object records.
    /**
     * One block to generate. {@code block} is what the blockstate/item are written for (possibly a vanilla block), {@code id} names the
     * models ({@code metallics:block/<id path>}).
     * <p>
     * The override is either another block's id, whose textures (and, for cube/door/trapdoor/fence/chain, models) are used instead of
     * this block's own, or a literal texture location starting with {@code block/}.
     */
    private record ItemTarget(Item item, ResourceLocation id, String type, Optional<ResourceLocation> override) {

        boolean literal() {
            return override.isPresent() && override.orElseThrow().getPath().startsWith("block/");
        }

        /** True if the override names another block whose models / textures are used. */
        boolean reuses() {
            return override.isPresent() && !literal();
        }

        /** Registry path that textures and reused models are derived from. */
        String base() {
            return reuses() ? override.orElseThrow().getPath() : id.getPath();
        }

        ResourceLocation model(String suffix) {
            return mod("block/" + id.getPath() + suffix);
        }

        ResourceLocation ownerModel(String suffix) {
            return mod("block/" + base() + suffix);
        }

        ResourceLocation itemModel() {
            return mod("item/" + id.getPath());
        }

        ResourceLocation ownerItemModel() {
            return mod("item/" + base());
        }

        ResourceLocation blockTexture() {
            return literal() ? override.orElseThrow() : mod("block/" + base());
        }

        ResourceLocation itemTexture() {
            if (literal()) {
                ResourceLocation o = override.orElseThrow();
                return ResourceLocation.fromNamespaceAndPath(o.getNamespace(), "item/" + o.getPath().substring("block/".length()));
            }
            return mod("item/" + base());
        }

        void noLiteral() {
            if (literal()) {
                throw new IllegalStateException("'" + id + "' (" + type + ") doesn't support a literal texture override '" + override.orElseThrow() + "'");
            }
        }
    }

    public MModelProvider(FabricDataOutput output) {
        super(output);
    }

    private static List<BlockTarget> collectBlockTargets() {
        MetallicsVanillaOverrides.init();
        List<BlockTarget> targets = new ArrayList<>();

        for (MBlock<?> mBlock : MBlock.MOD_BLOCKS.values()) {
            Block block = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);
            if (block == null) continue;

            ResourceLocation id = Objects.requireNonNull(MBlock.MOD_BLOCKS.inverse().get(mBlock));
            assert mBlock != null;
            Optional<ResourceLocation> override = mBlock.textureOverride();

            // waxed blocks look like their un-waxed counterpart, so that's the default override
            if (override.isEmpty() && MTextures.isWaxed(id.getPath())) {
                ResourceLocation unwaxed = mod(MTextures.unwaxed(id.getPath()));
                if (!MBlock.MOD_BLOCKS.containsKey(unwaxed)) {
                    throw new IllegalStateException("Waxed block '" + id + "' has no un-waxed counterpart '" + unwaxed + "'");
                }
                override = Optional.of(unwaxed);
            }

            targets.add(new BlockTarget(block, id, mBlock.modelType(), override));
        }

        for (VOverrideBlock<?> vBlock : VOverrideBlock.BLOCK_OVERRIDES) {
            ResourceLocation vanillaId = BuiltInRegistries.BLOCK.getKey(vBlock.block());
            targets.add(new BlockTarget(vBlock.block(), mod(vanillaId.getPath()), vBlock.modelType(), vBlock.textureOverride()));
        }
        return targets;
    }

    /** The block a reusing target takes its models from; it must be a mod block of the same model type. */
    private static void checkOwner(BlockTarget t) {
        MBlock<?> owner = MBlock.MOD_BLOCKS.get(mod(t.base()));
        if (owner != null && !owner.modelType().equals(t.type())) {
            throw new IllegalStateException("'" + t.id() + "' reuses models of '" + t.base() + "', but that is a '" + owner.modelType()
                    + "' block and this one is '" + t.type() + "'");
        }
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators gen) {
        for (BlockTarget t : collectBlockTargets()) {
            switch (t.type()) {
                case MDL_CUBE -> cube(gen, t);
                case MDL_SLAB -> slab(gen, t);
                case MDL_STAIRS -> stairs(gen, t);
                case MDL_LADDER -> ladder(gen, t);
                case MDL_TRAPDOOR -> trapdoor(gen, t);
                case MDL_DOOR -> door(gen, t);
                case MDL_BUTTON -> button(gen, t);
                case MDL_PRESSURE_PLATE -> pressurePlate(gen, t);
                case MDL_BARS -> bars(gen, t);
                case MDL_CAMPFIRE -> gen.createCampfires(t.block());
                case MDL_VANILLA_CHAIN -> chain(gen, t, false);
                case MDL_THICK_CHAIN -> chain(gen, t, true);
                case MDL_VANILLA_LANTERN -> lantern(gen, t, MTemplates.VANILLA_LANTERN, MTemplates.VANILLA_HANGING_LANTERN);
                case MDL_ALT_LANTERN -> lantern(gen, t, MTemplates.ALT_LANTERN, MTemplates.ALT_HANGING_LANTERN);
                case MDL_THICK_LANTERN -> lantern(gen, t, MTemplates.THICK_LANTERN, MTemplates.THICK_HANGING_LANTERN);
                case MDL_TORCH -> torch(gen, t);
                case MDL_WALL_TORCH -> wallTorch(gen, t);
                case MDL_JACK_O_LANTERN -> jackOLantern(gen, t);
                case MDL_MESH_FENCE -> meshFence(gen, t);
                // still hand-written (they work already), nothing to generate yet
                case MDL_PANE, MDL_LAMP, MDL_MESH_GATE -> {}
                default -> throw new IllegalStateException("No datagen for model type '" + t.type() + "' (" + t.id() + ")");
            }
        }
    }

    /** Blocks without an item (the brushing blocks, wall torches) must not get an item model, they would all collide on minecraft:air. */
    private static void registerItem(BlockModelGenerators gen, Block block, ResourceLocation model) {
        if (block.asItem() != Items.AIR) {
            gen.registerSimpleItemModel(block, model);
        }
    }

    // ---- full blocks ----

    private static void cube(BlockModelGenerators gen, BlockTarget t) {
        ResourceLocation model;
        if (t.reuses()) {
            checkOwner(t);
            model = t.ownerModel("");
        } else {
            model = ModelTemplates.CUBE_ALL.create(t.model(""), new TextureMapping().put(TextureSlot.ALL, t.blockTexture()), gen.modelOutput);
        }
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(t.block(), plainVariant(model)));
        registerItem(gen, t.block(), model);
    }

    private static void slab(BlockModelGenerators gen, BlockTarget t) {
        t.noLiteral();
        MTextures.Slab slabTextures = MTextures.slab(t.base());
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.BOTTOM,    slabTextures.topBottom())
                .put(TextureSlot.TOP,       slabTextures.topBottom())
                .put(TextureSlot.SIDE,      slabTextures.side())
                .put(TextureSlot.UP,        slabTextures.topBottom())
                .put(TextureSlot.DOWN,      slabTextures.topBottom())
                .put(TextureSlot.PARTICLE,  slabTextures.side());

        MultiVariant bottom = plainVariant(ModelTemplates.SLAB_BOTTOM.create(t.model(""), textures, gen.modelOutput));
        MultiVariant top = plainVariant(ModelTemplates.SLAB_TOP.create(t.model("_top"), textures, gen.modelOutput));
        MultiVariant dbl = plainVariant(MTemplates.CUBE_ALL_FACES.create(t.model("_double"), textures, gen.modelOutput));

        gen.blockStateOutput.accept(BlockModelGenerators.createSlab(t.block(), bottom, top, dbl));
    }

    private static void stairs(BlockModelGenerators gen, BlockTarget t) {
        t.noLiteral();
        ResourceLocation texture = MTextures.stairs(t.base());
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.BOTTOM,    texture)
                .put(TextureSlot.TOP,       texture)
                .put(TextureSlot.SIDE,      texture);

        ResourceLocation straight = ModelTemplates.STAIRS_STRAIGHT.create(t.model(""), textures, gen.modelOutput);
        MultiVariant inner = plainVariant(ModelTemplates.STAIRS_INNER.create(t.model("_inner"), textures, gen.modelOutput));
        MultiVariant outer = plainVariant(ModelTemplates.STAIRS_OUTER.create(t.model("_outer"), textures, gen.modelOutput));

        gen.blockStateOutput.accept(BlockModelGenerators.createStairs(t.block(), inner, plainVariant(straight), outer));
        registerItem(gen, t.block(), straight);
    }

    private static void ladder(BlockModelGenerators gen, BlockTarget t) {
        t.noLiteral();
        ResourceLocation texture = MTextures.ladder(t.base());

        // block model (block/<ladder>), the blockstate points at it
        MTemplates.LADDER.create(t.model(""), new TextureMapping().put(TextureSlot.TEXTURE, texture), gen.modelOutput);
        gen.createNonTemplateHorizontalBlock(t.block());

        // flat inventory icon using the block texture
        ModelTemplates.FLAT_ITEM.create(t.itemModel(), TextureMapping.layer0(texture), gen.modelOutput);
        registerItem(gen, t.block(), t.itemModel());
    }

    private static void button(BlockModelGenerators gen, BlockTarget t) {
        t.noLiteral();
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.button(t.base()));

        MultiVariant button = plainVariant(ModelTemplates.BUTTON.create(t.model(""), textures, gen.modelOutput));
        MultiVariant pressed = plainVariant(ModelTemplates.BUTTON_PRESSED.create(t.model("_pressed"), textures, gen.modelOutput));

        gen.blockStateOutput.accept(BlockModelGenerators.createButton(t.block(), button, pressed));
        registerItem(gen, t.block(), ModelTemplates.BUTTON_INVENTORY.create(t.model("_inventory"), textures, gen.modelOutput));
    }

    private static void pressurePlate(BlockModelGenerators gen, BlockTarget t) {
        t.noLiteral();
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.pressurePlate(t.base()));

        MultiVariant up = plainVariant(ModelTemplates.PRESSURE_PLATE_UP.create(t.model(""), textures, gen.modelOutput));
        MultiVariant down = plainVariant(ModelTemplates.PRESSURE_PLATE_DOWN.create(t.model("_down"), textures, gen.modelOutput));

        gen.blockStateOutput.accept(BlockModelGenerators.createPressurePlate(t.block(), up, down));
    }

    private static void jackOLantern(BlockModelGenerators gen, BlockTarget t) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.FRONT, t.blockTexture())
                .put(TextureSlot.SIDE,  ResourceLocation.withDefaultNamespace("block/pumpkin_side"))
                .put(TextureSlot.TOP,   ResourceLocation.withDefaultNamespace("block/pumpkin_top"));

        ResourceLocation model = ModelTemplates.CUBE_ORIENTABLE.create(t.model(""), textures, gen.modelOutput);

        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(t.block(), plainVariant(model)).with(ROTATION_FACING));
        registerItem(gen, t.block(), model);
    }

    private static void meshFence(BlockModelGenerators gen, BlockTarget t) {
        t.noLiteral();
        Block owner = t.block();
        if (t.reuses()) {
            checkOwner(t);
            MBlock<?> ownerBlock = MBlock.MOD_BLOCKS.get(mod(t.base()));
            owner = ownerBlock == null ? null : MBlock.REGISTERED_MOD_BLOCKS.get(ownerBlock);
            if (owner == null) {
                throw new IllegalStateException("Mesh fence '" + t.id() + "' reuses '" + t.base() + "', which isn't registered");
            }
        }
        MeshFenceModels.generate(gen, t.id(), t.block(), owner);
    }

    // ---- doors / trapdoors / bars ----

    private static void trapdoor(BlockModelGenerators gen, BlockTarget t) {
        t.noLiteral();
        if (t.reuses()) checkOwner(t);

        ResourceLocation top = t.ownerModel("_top");
        ResourceLocation bottom = t.ownerModel("_bottom");
        ResourceLocation open = t.ownerModel("_open");
        if (!t.reuses()) {
            TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, t.blockTexture());
            MTemplates.TRAPDOOR_TOP.create(top, textures, gen.modelOutput);
            MTemplates.TRAPDOOR_BOTTOM.create(bottom, textures, gen.modelOutput);
            MTemplates.TRAPDOOR_OPEN.create(open, textures, gen.modelOutput);
        }

        gen.blockStateOutput.accept(BlockModelGenerators.createTrapdoor(t.block(), plainVariant(top), plainVariant(bottom), plainVariant(open)));
        registerItem(gen, t.block(), bottom);
    }

    private static void door(BlockModelGenerators gen, BlockTarget t) {
        t.noLiteral();
        if (t.reuses()) checkOwner(t);

        MultiVariant[] variants = new MultiVariant[MTemplates.DOOR_PARTS.length];
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.TOP,       mod("block/" + t.base() + "_top"))
                .put(TextureSlot.BOTTOM,    mod("block/" + t.base() + "_bottom"));
        for (int i = 0; i < variants.length; i++) {
            String part = "_" + MTemplates.DOOR_PARTS[i];
            ResourceLocation model = t.ownerModel(part);
            if (!t.reuses()) {
                MTemplates.door(MTemplates.DOOR_PARTS[i]).create(model, textures, gen.modelOutput);
            }
            variants[i] = plainVariant(model);
        }

        gen.blockStateOutput.accept(BlockModelGenerators.createDoor(t.block(),
                variants[0], variants[1], variants[2], variants[3], variants[4], variants[5], variants[6], variants[7]));

        if (t.reuses()) {
            registerItem(gen, t.block(), t.ownerItemModel());
        } else {
            ModelTemplates.FLAT_ITEM.create(t.itemModel(), TextureMapping.layer0(t.itemTexture()), gen.modelOutput);
            registerItem(gen, t.block(), t.itemModel());
        }
    }

    private static void bars(BlockModelGenerators gen, BlockTarget t) {
        TextureMapping textures = new TextureMapping()
                .put(MTemplates.BARS_SLOT, t.blockTexture())
                .put(MTemplates.EDGE_SLOT, t.blockTexture());

        ResourceLocation postEnds = MTemplates.BARS_POST_ENDS.create(t.model("_post_ends"), textures, gen.modelOutput);
        ResourceLocation post = MTemplates.BARS_POST.create(t.model("_post"), textures, gen.modelOutput);
        ResourceLocation cap = MTemplates.BARS_CAP.create(t.model("_cap"), textures, gen.modelOutput);
        ResourceLocation capAlt = MTemplates.BARS_CAP_ALT.create(t.model("_cap_alt"), textures, gen.modelOutput);
        ResourceLocation side = MTemplates.BARS_SIDE.create(t.model("_side"), textures, gen.modelOutput);
        ResourceLocation sideAlt = MTemplates.BARS_SIDE_ALT.create(t.model("_side_alt"), textures, gen.modelOutput);

        gen.createBars(t.block(), postEnds, post, cap, capAlt, side, sideAlt);

        // flat inventory icon using the bars texture
        ModelTemplates.FLAT_ITEM.create(t.itemModel(), TextureMapping.layer0(t.blockTexture()), gen.modelOutput);
        registerItem(gen, t.block(), t.itemModel());
    }

    // ---- chains / lanterns / torches ----

    private static void chain(BlockModelGenerators gen, BlockTarget t, boolean thick) {
        ResourceLocation model;
        ResourceLocation item;
        if (t.reuses()) {
            model = t.ownerModel("");
            item = t.ownerItemModel();
        } else {
            model = t.model("");
            item = t.itemModel();
            if (thick) {
                MTemplates.THICK_CHAIN.create(model, new TextureMapping().put(TextureSlot.ALL, t.blockTexture()), gen.modelOutput);
            } else {
                ModelTemplates.CHAIN.create(model, new TextureMapping().put(TextureSlot.TEXTURE, t.blockTexture()), gen.modelOutput);
            }
            // flat inventory icon from the item texture
            ModelTemplates.FLAT_ITEM.create(item, TextureMapping.layer0(t.itemTexture()), gen.modelOutput);
        }

        gen.createAxisAlignedPillarBlockCustomModel(t.block(), plainVariant(model));
        registerItem(gen, t.block(), item);
    }

    private static void lantern(BlockModelGenerators gen, BlockTarget t, ModelTemplate standingTemplate, ModelTemplate hangingTemplate) {
        TextureMapping textures = new TextureMapping().put(MTemplates.LANTERN_SLOT, t.blockTexture());

        ResourceLocation standing = standingTemplate.create(t.model(""), textures, gen.modelOutput);
        ResourceLocation hanging = hangingTemplate.create(t.model("_hanging"), textures, gen.modelOutput);

        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(t.block()).with(
                PropertyDispatch.initial(BlockStateProperties.HANGING)
                        .select(false, plainVariant(standing))
                        .select(true, plainVariant(hanging))
        ));

        ModelTemplates.FLAT_ITEM.create(t.itemModel(), TextureMapping.layer0(t.itemTexture()), gen.modelOutput);
        registerItem(gen, t.block(), t.itemModel());
    }

    private static void torch(BlockModelGenerators gen, BlockTarget t) {
        // flat inventory icon using the block texture, like vanilla torches
        ModelTemplates.FLAT_ITEM.create(t.itemModel(), TextureMapping.layer0(t.blockTexture()), gen.modelOutput);
        registerItem(gen, t.block(), t.itemModel());

        TextureMapping textures = new TextureMapping().put(TextureSlot.TORCH, t.blockTexture());
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(t.block(),
                plainVariant(ModelTemplates.TORCH.create(t.model(""), textures, gen.modelOutput))));
    }

    private static void wallTorch(BlockModelGenerators gen, BlockTarget t) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TORCH, t.blockTexture());
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(t.block(),
                plainVariant(ModelTemplates.WALL_TORCH.create(t.model(""), textures, gen.modelOutput))).with(ROTATION_TORCH));
    }

    // ---- items ----

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        for (MItem<?> mItem : MItem.MOD_ITEMS.values()) {
            var item = MItem.REGISTERED_MOD_ITEMS.get(mItem);
            if (item == null) continue;

            assert mItem != null;

            switch (mItem.modelType()) {
                case com.github.stellarwind23.metallics.content.MetallicsItems.MDL_FLAT -> itemModelGenerator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
                case com.github.stellarwind23.metallics.content.MetallicsItems.MDL_FLAT_HANDHELD -> itemModelGenerator.generateFlatItem(item, ModelTemplates.FLAT_HANDHELD_ITEM);
                // block items get their model from the block (see generateBlockStateModels)
                case com.github.stellarwind23.metallics.content.MetallicsItems.MDL_BLOCK_ITEM -> {}
                default -> throw new IllegalStateException("No datagen for item model type '" + mItem.modelType() + "'");
            }
        }

        if (!VOverrideItem.ITEM_OVERRIDES.isEmpty()) {
            throw new UnsupportedOperationException("Vanilla item overrides aren't supported by datagen yet");
        }
    }
}
