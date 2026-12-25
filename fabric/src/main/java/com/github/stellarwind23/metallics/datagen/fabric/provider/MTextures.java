package com.github.stellarwind23.metallics.datagen.fabric.provider;

import com.github.stellarwind23.metallics.init.Metallics;
import net.minecraft.resources.ResourceLocation;

/**
 * Works out which textures the slab / stairs / button / pressure plate / ladder models use, from the block's registry path.
 * <p>
 * Waxed blocks use the same textures as their un-waxed counterpart. The rules mirror the original hand-written models:
 * <ul>
 *   <li>slab: top/bottom = the plain block face, sides = a dedicated {@code double_*} texture (cut slabs use the cut block everywhere)</li>
 *   <li>stairs: only cut stairs exist, they use the cut block everywhere</li>
 *   <li>button: the brushed block texture of that metal</li>
 *   <li>pressure plate: the plain block face</li>
 *   <li>ladder: its own {@code block/<name>} texture</li>
 * </ul>
 */
public final class MTextures {

    /** Face texture used on the top/bottom of a slab, and the texture used on its sides. */
    public record Slab(ResourceLocation topBottom, ResourceLocation side) {}
    public record Bars(ResourceLocation bars, ResourceLocation edge) {}

    private static final String[] COPPER_STAGES = {"exposed_", "weathered_", "oxidized_"};

    private MTextures() {}

    private static ResourceLocation mod(String path) {
        return ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    private static ResourceLocation vanilla(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }

    public static boolean isWaxed(String path) {
        return path.startsWith("waxed_");
    }

    public static String unwaxed(String path) {
        return path.startsWith("waxed_") ? path.substring("waxed_".length()) : path;
    }

    /** "waxed_exposed_copper_slab" + "_slab" -> "exposed_copper" */
    private static String stem(String path, String typeSuffix) {
        String p = unwaxed(path);
        if (!p.endsWith(typeSuffix)) {
            throw new IllegalArgumentException("'" + path + "' does not end with '" + typeSuffix + "'");
        }
        return p.substring(0, p.length() - typeSuffix.length());
    }

    private static boolean isCopper(String stem) {
        return stem.endsWith("copper");
    }

    /** "exposed_" / "weathered_" / "oxidized_" or "" for unweathered copper. */
    private static String stage(String copperStem) {
        for (String s : COPPER_STAGES) {
            if (copperStem.startsWith(s)) return s;
        }
        return "";
    }

    /** The plain (un-brushed) block face: vanilla copper textures for copper, {@code <metal>_plated_block} for the rest. */
    private static ResourceLocation plated(String stem) {
        if (isCopper(stem)) {
            return vanilla(stem.equals("copper") ? "block/copper_block" : "block/" + stem);
        }
        return mod("block/" + stem + "_plated_block");
    }

    public static Slab grateSlab(String path) {
        String stem = stem(path, "_slab"); // exposed_copper_grate_slab -> exposed_copper_grate || gold_grate_slab -> gold_grate

        ResourceLocation grate;
        // stem is "<metal>_grate": the metal is what says whether it is copper (isCopper wants a stem that ends with "copper")
        if(isCopper(stem.substring(0, stem.length() - "_grate".length()))) { //Is copper
            grate = vanilla("block/" + stem); // exposed_copper_grate -> minecraft:block/exposed_copper_grate
        } else {
            grate = mod("block/" + stem); // gold_grate -> metallics:block/gold_grate
        }

        ResourceLocation doubleGrate = mod("block/" + path + "_double"); // gold_grate_slab -> block/gold_grate_slab_double

        return new Slab(grate, doubleGrate);
    }

    public static Bars bars(String path) {
        ResourceLocation bars = mod("block/" + path); // gold_grate -> metallics:block/gold_grate
        ResourceLocation edge = mod("block/" + path + "_edge"); // gold_grate_slab -> block/gold_grate_slab_double
        return new Bars(bars, edge);
    }

    public static Slab slab(String path) {
        String stem = stem(path, "_slab");

        if (stem.startsWith("cut_")) {
            ResourceLocation cut = mod("block/" + stem + "_block");
            return new Slab(cut, cut);
        }

        // brushing blocks look like the plain metal until they are brushed
        if (stem.startsWith("brushing_")) {
            stem = stem.substring("brushing_".length());
        }

        if (stem.contains("brushed_")) {
            return new Slab(mod("block/" + stem + "_block"), mod("block/double_" + stem + "_block"));
        }

        String side;
        if (isCopper(stem)) {
            side = stage(stem) + "double_copper_block"; // double_copper_block, exposed_double_copper_block, ...
        } else {
            side = "double_" + stem + "_block";
        }
        return new Slab(plated(stem), mod("block/" + side));
    }

    /** Stairs only exist as cut blocks; every face uses the cut block texture. */
    public static ResourceLocation stairs(String path) {
        String stem = stem(path, "_stairs");
        if (!stem.startsWith("cut_")) {
            throw new IllegalArgumentException("No stairs texture rule for '" + path + "'");
        }
        return mod("block/" + stem + "_block");
    }

    public static ResourceLocation button(String path) {
        String stem = stem(path, "_button");
        if (isCopper(stem)) {
            return mod("block/" + stage(stem) + "brushed_copper_block");
        }
        return mod("block/brushed_" + stem + "_block");
    }

    public static ResourceLocation pressurePlate(String path) {
        return plated(stem(path, "_pressure_plate"));
    }

    public static ResourceLocation ladder(String path) {
        return mod("block/" + unwaxed(path));
    }
}
