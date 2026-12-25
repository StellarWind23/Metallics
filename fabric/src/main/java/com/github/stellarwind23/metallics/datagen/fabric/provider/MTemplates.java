package com.github.stellarwind23.metallics.datagen.fabric.provider;

import com.github.stellarwind23.metallics.init.Metallics;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;

import java.util.Optional;

public final class MTemplates {

    public static final TextureSlot LANTERN_SLOT = TextureSlot.create("lantern");
    public static final TextureSlot BARS_SLOT = TextureSlot.create("bars");
    public static final TextureSlot EDGE_SLOT = TextureSlot.create("edge");
    public static final TextureSlot MESH_SLOT = TextureSlot.create("mesh");

    public static final TextureSlot GRATE = TextureSlot.create("grate");
    public static final TextureSlot DOUBLE_GRATE = TextureSlot.create("double_grate");

    public static final ModelTemplate GRATE_SLAB_TOP = new ModelTemplate(
            Optional.of(ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "block/template_grate_slab_top")),
            Optional.of("_top"),
            GRATE,
            DOUBLE_GRATE
    );

    public static final ModelTemplate GRATE_SLAB_BOTTOM = new ModelTemplate(
            Optional.of(ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "block/template_grate_slab")),
            Optional.empty(),
            GRATE,
            DOUBLE_GRATE
    );

    public static final ModelTemplate GRATE_SLAB_DOUBLE = new ModelTemplate(
            Optional.of(ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "block/template_grate_slab_double")),
            Optional.of("_double"),
            GRATE,
            DOUBLE_GRATE
    );

    // cube with a different location than the slab bottom (both would otherwise be block/<slab>)
    public static final ModelTemplate CUBE_ALL_FACES = vanilla("block/cube", TextureSlot.PARTICLE, TextureSlot.DOWN, TextureSlot.UP, TextureSlot.NORTH, TextureSlot.SOUTH, TextureSlot.EAST, TextureSlot.WEST);

    public static final ModelTemplate LADDER = mod("block/template_ladder", TextureSlot.TEXTURE);
    public static final ModelTemplate THICK_CHAIN = mod("block/template_thick_chain", TextureSlot.ALL);

    public static final ModelTemplate VANILLA_LANTERN = vanilla("block/template_lantern", LANTERN_SLOT);
    public static final ModelTemplate VANILLA_HANGING_LANTERN = vanilla("block/template_hanging_lantern", LANTERN_SLOT);
    public static final ModelTemplate ALT_LANTERN = mod("block/template_alt_lantern", LANTERN_SLOT);
    public static final ModelTemplate ALT_HANGING_LANTERN = mod("block/template_alt_hanging_lantern", LANTERN_SLOT);
    public static final ModelTemplate THICK_LANTERN = mod("block/template_thick_lantern", LANTERN_SLOT);
    public static final ModelTemplate THICK_HANGING_LANTERN = mod("block/template_thick_hanging_lantern", LANTERN_SLOT);

    public static final ModelTemplate TRAPDOOR_TOP = vanilla("block/template_trapdoor_top", TextureSlot.TEXTURE);
    public static final ModelTemplate TRAPDOOR_BOTTOM = vanilla("block/template_trapdoor_bottom", TextureSlot.TEXTURE);
    public static final ModelTemplate TRAPDOOR_OPEN = vanilla("block/template_trapdoor_open", TextureSlot.TEXTURE);

    public static final ModelTemplate CHAIN = vanilla("block/chain", TextureSlot.ALL, TextureSlot.PARTICLE);

    // NOTE: minecraft:block/template_bars_* was added after 1.21.1 (with copper bars in 1.21.9+).
    // Place your own parent JSONs under assets/metallics/models/block/template_bars_*.json and keep using mod(...).
    public static final ModelTemplate BARS_POST_ENDS = mod("block/template_bars_post_ends", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_POST = mod("block/template_bars_post", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_CAP = mod("block/template_bars_cap", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_CAP_ALT = mod("block/template_bars_cap_alt", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_SIDE = mod("block/template_bars_side", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_SIDE_ALT = mod("block/template_bars_side_alt", BARS_SLOT, EDGE_SLOT);

    // glass panes (vanilla's pane templates, slots pane + edge)
    public static final ModelTemplate PANE_POST = vanilla("block/template_glass_pane_post", TextureSlot.PANE, TextureSlot.EDGE);
    public static final ModelTemplate PANE_SIDE = vanilla("block/template_glass_pane_side", TextureSlot.PANE, TextureSlot.EDGE);
    public static final ModelTemplate PANE_SIDE_ALT = vanilla("block/template_glass_pane_side_alt", TextureSlot.PANE, TextureSlot.EDGE);
    public static final ModelTemplate PANE_NOSIDE = vanilla("block/template_glass_pane_noside", TextureSlot.PANE);
    public static final ModelTemplate PANE_NOSIDE_ALT = vanilla("block/template_glass_pane_noside_alt", TextureSlot.PANE);

    // mesh panes
    public static final ModelTemplate MESH_VERT = mod("block/template_mesh_vert", MESH_SLOT, EDGE_SLOT);
    public static final ModelTemplate MESH_SIDE = mod("block/template_mesh_side", MESH_SLOT, EDGE_SLOT);
    public static final ModelTemplate MESH_SIDE_ALT = mod("block/template_mesh_side_alt", MESH_SLOT, EDGE_SLOT);
    public static final ModelTemplate MESH_POST = mod("block/template_mesh_post", MESH_SLOT, EDGE_SLOT);
    public static final ModelTemplate MESH_NOSIDE_N = mod("block/template_mesh_noside_n", MESH_SLOT);
    public static final ModelTemplate MESH_NOSIDE_E = mod("block/template_mesh_noside_e", MESH_SLOT);
    public static final ModelTemplate MESH_NOSIDE_S = mod("block/template_mesh_noside_s", MESH_SLOT);
    public static final ModelTemplate MESH_NOSIDE_W = mod("block/template_mesh_noside_w", MESH_SLOT);

    /** Mesh gate models: "" (closed), "_v", "_open", "_open_v", "_wall", "_wall_v", "_wall_open", "_wall_open_v" and "_inventory". */
    public static ModelTemplate gate(String suffix) {
        return mod("block/template_mesh_gate" + suffix, TextureSlot.TEXTURE);
    }

    /** The 8 door models, in the order bottom_left, bottom_left_open, bottom_right, bottom_right_open, top_left, top_left_open, top_right, top_right_open. */
    public static final String[] DOOR_PARTS = {"bottom_left", "bottom_left_open", "bottom_right", "bottom_right_open", "top_left", "top_left_open", "top_right", "top_right_open"};

    public static ModelTemplate door(String part) {
        return vanilla("block/door_" + part, TextureSlot.TOP, TextureSlot.BOTTOM);
    }

    private MTemplates() {}

    private static ModelTemplate vanilla(String parent, TextureSlot... slots) {
        return new ModelTemplate(Optional.of(ResourceLocation.withDefaultNamespace(parent)), Optional.empty(), slots);
    }

    private static ModelTemplate mod(String parent, TextureSlot... slots) {
        return new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, parent)), Optional.empty(), slots);
    }
}