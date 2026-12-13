package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.init.Metallics;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Map;
import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

/**
 * Blockstates, items and models for the vanilla blocks whose look is replaced by this mod (iron block, iron/copper chains,
 * lanterns, iron door, iron trapdoor, iron bars).
 * <p>
 * The blockstates and items are written to the {@code minecraft} namespace (so they replace vanilla's), while every model is
 * written to {@code metallics:}, so vanilla's own model files are never touched.
 */
public final class VanillaOverrides {

    private static final TextureSlot LANTERN_SLOT = TextureSlot.create("lantern");
    private static final TextureSlot BARS = TextureSlot.create("bars");
    private static final TextureSlot EDGE = TextureSlot.create("edge");

    private static final ModelTemplate CHAIN = vanillaTemplate("block/template_chain", TextureSlot.TEXTURE);
    private static final ModelTemplate THICK_CHAIN = new ModelTemplate(
            Optional.of(mod("block/template_thick_chain")), Optional.empty(), TextureSlot.ALL);

    private static final ModelTemplate LANTERN = vanillaTemplate("block/template_lantern", LANTERN_SLOT);
    private static final ModelTemplate HANGING_LANTERN = vanillaTemplate("block/template_hanging_lantern", LANTERN_SLOT);

    private static final ModelTemplate TRAPDOOR_TOP = vanillaTemplate("block/template_trapdoor_top", TextureSlot.TEXTURE);
    private static final ModelTemplate TRAPDOOR_BOTTOM = vanillaTemplate("block/template_trapdoor_bottom", TextureSlot.TEXTURE);
    private static final ModelTemplate TRAPDOOR_OPEN = vanillaTemplate("block/template_trapdoor_open", TextureSlot.TEXTURE);

    private static final ModelTemplate BARS_POST_ENDS = vanillaTemplate("block/template_bars_post_ends", BARS, EDGE);
    private static final ModelTemplate BARS_POST = vanillaTemplate("block/template_bars_post", BARS, EDGE);
    private static final ModelTemplate BARS_CAP = vanillaTemplate("block/template_bars_cap", BARS, EDGE);
    private static final ModelTemplate BARS_CAP_ALT = vanillaTemplate("block/template_bars_cap_alt", BARS, EDGE);
    private static final ModelTemplate BARS_SIDE = vanillaTemplate("block/template_bars_side", BARS, EDGE);
    private static final ModelTemplate BARS_SIDE_ALT = vanillaTemplate("block/template_bars_side_alt", BARS, EDGE);

    private VanillaOverrides() {}

    private static ResourceLocation mod(String path) {
        return ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    private static ModelTemplate vanillaTemplate(String parent, TextureSlot... slots) {
        return new ModelTemplate(Optional.of(ResourceLocation.withDefaultNamespace(parent)), Optional.empty(), slots);
    }

    private static ModelTemplate doorTemplate(String suffix) {
        return vanillaTemplate("block/door_" + suffix, TextureSlot.TOP, TextureSlot.BOTTOM);
    }

    public static void generate(BlockModelGenerators gen) {
        ironBlock(gen);
        chains(gen);
        lanterns(gen);
        ironDoor(gen);
        ironTrapdoor(gen);
        ironBars(gen);
    }

    /** Flat inventory icon {@code metallics:item/<name>} that uses the texture {@code metallics:item/<name>}. */
    private static ResourceLocation flatItemModel(BlockModelGenerators gen, String name) {
        ResourceLocation model = mod("item/" + name);
        ModelTemplates.FLAT_ITEM.create(model, TextureMapping.layer0(model), gen.modelOutput);
        return model;
    }

    private static void ironBlock(BlockModelGenerators gen) {
        ResourceLocation model = mod("block/iron_block");
        ModelTemplates.CUBE_ALL.create(model, new TextureMapping().put(TextureSlot.ALL, mod("block/iron_block")), gen.modelOutput);

        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(Blocks.IRON_BLOCK, plainVariant(model)));
        gen.registerSimpleItemModel(Blocks.IRON_BLOCK, model);
    }

    private static void chains(BlockModelGenerators gen) {
        // iron chain: the vanilla thin chain model
        ResourceLocation ironModel = mod("block/iron_chain");
        CHAIN.create(ironModel, new TextureMapping().put(TextureSlot.TEXTURE, mod("block/iron_chain")), gen.modelOutput);
        chain(gen, Blocks.IRON_CHAIN, ironModel, flatItemModel(gen, "iron_chain"));

        // copper chains: the mod's thick chain model, one per weathering stage. Waxed ones reuse the un-waxed model and icon.
        Map<String, Block> copper = Map.of(
                "copper_chain", Blocks.COPPER_CHAIN,
                "exposed_copper_chain", Blocks.EXPOSED_COPPER_CHAIN,
                "weathered_copper_chain", Blocks.WEATHERED_COPPER_CHAIN,
                "oxidized_copper_chain", Blocks.OXIDIZED_COPPER_CHAIN
        );
        Map<String, Block> waxed = Map.of(
                "copper_chain", Blocks.WAXED_COPPER_CHAIN,
                "exposed_copper_chain", Blocks.WAXED_EXPOSED_COPPER_CHAIN,
                "weathered_copper_chain", Blocks.WAXED_WEATHERED_COPPER_CHAIN,
                "oxidized_copper_chain", Blocks.WAXED_OXIDIZED_COPPER_CHAIN
        );

        copper.forEach((name, block) -> {
            ResourceLocation model = mod("block/" + name);
            THICK_CHAIN.create(model, new TextureMapping().put(TextureSlot.ALL, model), gen.modelOutput);
            ResourceLocation item = flatItemModel(gen, name);

            chain(gen, block, model, item);
            chain(gen, waxed.get(name), model, item);
        });
    }

    private static void chain(BlockModelGenerators gen, Block block, ResourceLocation model, ResourceLocation item) {
        gen.createAxisAlignedPillarBlockCustomModel(block, plainVariant(model));
        gen.registerSimpleItemModel(block, item);
    }

    private static void lanterns(BlockModelGenerators gen) {
        lantern(gen, Blocks.LANTERN, "lantern");
        lantern(gen, Blocks.SOUL_LANTERN, "soul_lantern");
    }

    private static void lantern(BlockModelGenerators gen, Block block, String name) {
        TextureMapping textures = new TextureMapping().put(LANTERN_SLOT, mod("block/" + name));

        ResourceLocation standing = mod("block/" + name);
        ResourceLocation hanging = mod("block/" + name + "_hanging");
        LANTERN.create(standing, textures, gen.modelOutput);
        HANGING_LANTERN.create(hanging, textures, gen.modelOutput);

        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(
                PropertyDispatch.initial(BlockStateProperties.HANGING)
                        .select(false, plainVariant(standing))
                        .select(true, plainVariant(hanging))
        ));
        gen.registerSimpleItemModel(block, flatItemModel(gen, name));
    }

    private static void ironDoor(BlockModelGenerators gen) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.TOP, mod("block/iron_door_top"))
                .put(TextureSlot.BOTTOM, mod("block/iron_door_bottom"));

        String[] parts = {"bottom_left", "bottom_left_open", "bottom_right", "bottom_right_open",
                "top_left", "top_left_open", "top_right", "top_right_open"};
        MultiVariant[] variants = new MultiVariant[parts.length];
        for (int i = 0; i < parts.length; i++) {
            ResourceLocation model = mod("block/iron_door_" + parts[i]);
            doorTemplate(parts[i]).create(model, textures, gen.modelOutput);
            variants[i] = plainVariant(model);
        }

        gen.blockStateOutput.accept(BlockModelGenerators.createDoor(Blocks.IRON_DOOR,
                variants[0], variants[1], variants[2], variants[3], variants[4], variants[5], variants[6], variants[7]));
        gen.registerSimpleItemModel(Blocks.IRON_DOOR, flatItemModel(gen, "iron_door"));
    }

    private static void ironTrapdoor(BlockModelGenerators gen) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, mod("block/iron_trapdoor"));

        ResourceLocation top = mod("block/iron_trapdoor_top");
        ResourceLocation bottom = mod("block/iron_trapdoor_bottom");
        ResourceLocation open = mod("block/iron_trapdoor_open");
        TRAPDOOR_TOP.create(top, textures, gen.modelOutput);
        TRAPDOOR_BOTTOM.create(bottom, textures, gen.modelOutput);
        TRAPDOOR_OPEN.create(open, textures, gen.modelOutput);

        gen.blockStateOutput.accept(BlockModelGenerators.createTrapdoor(
                Blocks.IRON_TRAPDOOR, plainVariant(top), plainVariant(bottom), plainVariant(open)));
        gen.registerSimpleItemModel(Blocks.IRON_TRAPDOOR, bottom);
    }

    private static void ironBars(BlockModelGenerators gen) {
        ResourceLocation texture = mod("block/iron_bars");
        TextureMapping textures = new TextureMapping().put(BARS, texture).put(EDGE, texture);

        ResourceLocation postEnds = mod("block/iron_bars_post_ends");
        ResourceLocation post = mod("block/iron_bars_post");
        ResourceLocation cap = mod("block/iron_bars_cap");
        ResourceLocation capAlt = mod("block/iron_bars_cap_alt");
        ResourceLocation side = mod("block/iron_bars_side");
        ResourceLocation sideAlt = mod("block/iron_bars_side_alt");
        BARS_POST_ENDS.create(postEnds, textures, gen.modelOutput);
        BARS_POST.create(post, textures, gen.modelOutput);
        BARS_CAP.create(cap, textures, gen.modelOutput);
        BARS_CAP_ALT.create(capAlt, textures, gen.modelOutput);
        BARS_SIDE.create(side, textures, gen.modelOutput);
        BARS_SIDE_ALT.create(sideAlt, textures, gen.modelOutput);

        MultiPartGenerator bars = MultiPartGenerator.multiPart(Blocks.IRON_BARS).with(plainVariant(postEnds));

        // lone post: no connections
        connected(bars, false, false, false, false, plainVariant(post));
        // end caps: exactly one connection
        connected(bars, true, false, false, false, plainVariant(cap));
        connected(bars, false, true, false, false, plainVariant(cap).with(MModelProvider.Y_ROT_90));
        connected(bars, false, false, true, false, plainVariant(capAlt));
        connected(bars, false, false, false, true, plainVariant(capAlt).with(MModelProvider.Y_ROT_90));
        // sides: one per connected direction, regardless of the others
        bars.with(BlockModelGenerators.condition().term(BlockStateProperties.NORTH, true), plainVariant(side));
        bars.with(BlockModelGenerators.condition().term(BlockStateProperties.EAST, true), plainVariant(side).with(MModelProvider.Y_ROT_90));
        bars.with(BlockModelGenerators.condition().term(BlockStateProperties.SOUTH, true), plainVariant(sideAlt));
        bars.with(BlockModelGenerators.condition().term(BlockStateProperties.WEST, true), plainVariant(sideAlt).with(MModelProvider.Y_ROT_90));

        gen.blockStateOutput.accept(bars);
        // vanilla's item for iron bars is left alone: don't let datagen add one that points at a non-existent minecraft: model
        gen.skipAutoItemBlock(Blocks.IRON_BARS);
    }

    /** Adds {@code variant} when the four connection properties are exactly as given. */
    private static void connected(MultiPartGenerator bars, boolean north, boolean east, boolean south, boolean west, MultiVariant variant) {
        bars.with(BlockModelGenerators.condition()
                .term(BlockStateProperties.NORTH, north)
                .term(BlockStateProperties.EAST, east)
                .term(BlockStateProperties.SOUTH, south)
                .term(BlockStateProperties.WEST, west), variant);
    }
}
