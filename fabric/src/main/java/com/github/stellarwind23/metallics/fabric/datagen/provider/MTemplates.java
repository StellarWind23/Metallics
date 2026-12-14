package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.init.Metallics;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;

import java.util.Optional;

/** Model templates that vanilla's {@code ModelTemplates} doesn't provide. The suffix is never set here, {@link MModelProvider} adds suffixes itself. */
public final class MTemplates {

    public static final TextureSlot LANTERN_SLOT = TextureSlot.create("lantern");
    public static final TextureSlot BARS_SLOT = TextureSlot.create("bars");
    public static final TextureSlot EDGE_SLOT = TextureSlot.create("edge");

    // cube with a different location than the slab bottom (both would otherwise be block/<slab>)
    public static final ModelTemplate CUBE_ALL_FACES = vanilla("block/cube",
            TextureSlot.PARTICLE, TextureSlot.DOWN, TextureSlot.UP, TextureSlot.NORTH, TextureSlot.SOUTH, TextureSlot.EAST, TextureSlot.WEST);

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

    public static final ModelTemplate BARS_POST_ENDS = vanilla("block/template_bars_post_ends", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_POST = vanilla("block/template_bars_post", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_CAP = vanilla("block/template_bars_cap", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_CAP_ALT = vanilla("block/template_bars_cap_alt", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_SIDE = vanilla("block/template_bars_side", BARS_SLOT, EDGE_SLOT);
    public static final ModelTemplate BARS_SIDE_ALT = vanilla("block/template_bars_side_alt", BARS_SLOT, EDGE_SLOT);

    /** The 8 door models, in the order bottom_left, bottom_left_open, bottom_right, bottom_right_open, top_left, top_left_open, top_right, top_right_open. */
    public static final String[] DOOR_PARTS = {"bottom_left", "bottom_left_open", "bottom_right", "bottom_right_open",
            "top_left", "top_left_open", "top_right", "top_right_open"};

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
