package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MItem;
import com.github.stellarwind23.metallics.util.MRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.Identifier;

import java.awt.*;
import java.util.Arrays;
import java.util.Set;

public class MetallicsRecipes {

    private static final RecipeCategory BLD = RecipeCategory.BUILDING_BLOCKS;
    private static final RecipeCategory DEC = RecipeCategory.DECORATIONS;
    private static final RecipeCategory RED = RecipeCategory.REDSTONE;
    private static final RecipeCategory MSC = RecipeCategory.MISC;

    private static final String[] STAGES = {"", "exposed_", "weathered_", "oxidized_"};

    /**
     * Has to run after the blocks & items are declared.
     * Ingredient strings starting with "~" are "waxable": for a waxable recipe a second, waxed recipe is made that uses the waxed
     * version of every "~" ingredient (and the waxed result), see {@link #craft}.
     */
    public static void init() {

        //Every waxed item of the mod can be made with honeycomb
        String[] types = {"block", "slab", "cut_block", "cut_slab", "cut_stairs", "chiseled_block", "grate", "grate_slab", "door",
                "trapdoor", "lantern", "soul_lantern", "colored_lantern", "chain", "glass", "glass_pane", "tinted_glass",
                "mesh", "lamp", "mesh_fence", "mesh_gate", "mesh_door", "mesh_trapdoor", "brushed_block", "brushed_slab", "button", "pressure_plate", "ladder"};
        Set<Identifier> l = MItem.MOD_ITEMS.keySet();
        String hnyC = "honeycomb";
        String vitR = "vitralite";
        for(int s = 0; s < STAGES.length - 1; s++) {

            Metallics.LOGGER.info("MADE IT TO STAGE: {}", s);

            var stage = STAGES[s];
            var hasNext = s + 1 < (STAGES.length - 1);

            // Copper
            for(String type : types) {
                String c;

                if(type.equals("block")) {
                    c = stage + "copper" + (s == 0 ? "_block" : "");
                } else if(type.contains("brushed")) {
                    c = "brushed_" + stage + "copper_" + type.replace("brushed_", "");
                } else if(type.contains("cut")) {
                    c = "cut_" + stage + "copper_" + type.replace("cut_", "");
                } else if(type.contains("colored")) {
                    c = stage + "copper_" + type.replace("colored", "veridian");
                } else {
                    c = stage + "copper_" + type;
                }

                var modId = Identifier.parse(modLoc(c));
                var id = l.contains(modId) ? modLoc(c) : vanLoc(c);

                // Waxed
                MRecipe.group(MSC, i("waxed_" + c + "_from_" + hnyC),
                        i(id).withPrefix("waxed_"), 1, MRecipe.RCT_SHAPELESS,
                        "waxed_" + c, vanLoc(hnyC), id);

                MRecipe.group(MSC, i("waxed_" + c + "_from_" + hnyC + "_block"),
                        i(id).withPrefix("waxed_"), 6, MRecipe.RCT_SHAPELESS,
                        "waxed_" + c, vanLoc(hnyC + "_block"),
                        id, id, id, id, id, id);

                // Oxidized
                if(hasNext) {
                    var o = STAGES[s + 1] + c.substring(stage.length());
                    var oId = modLoc(o);

                    MRecipe.group(MSC, i(o + "_from_" + vitR),
                            i(oId), 1, MRecipe.RCT_SHAPELESS,
                            o, modLoc(vitR), id);

                    MRecipe.group(MSC, i(o + "_from_" + vitR + "_block"),
                            i(oId), 6, MRecipe.RCT_SHAPELESS,
                            o, modLoc(vitR + "_block"),
                            oId, id, id, id, id, id, id);
                }
            }

            //Blue Iron
            if(s < 1) {
                for(String type : types) {
                    var b = "blue_iron_";

                    if(type.contains("brushed")) {
                        b = "brushed_" + b + type.replace("brushed_", "");
                    } else if(type.contains("cut")) {
                        b = "cut_" + b + type.replace("cut_", "");
                    } else if(type.equals("colored_lantern")) {
                        b = b + type.replace("colored", "pale");
                    } else {
                        b = b + type;
                    }

                    //TODO: FINISH THIS.
                }
            }
        }

        String soulTorch = vanLoc("soul_torch");
        String pumpkin = vanLoc("carved_pumpkin");

        //Vitralite
        craft(MSC, modLoc("vitralite_block"), 1, MRecipe.RCT_RECT_2_2, false, modLoc("vitralite"));

        //Soul jack o'lantern (the vanilla soul torch makes the vanilla soul lantern too)
        craft(DEC, modLoc("soul_jack_o_lantern"), 1, MRecipe.RTC_VERT_COMBINE, false, pumpkin, soulTorch);

        //Copper: the base copper & the 3 weathering stages. Waxed versions are made by craft()
        String copperSalt = modLoc("copper_salt");
        craft(MSC, copperSalt, 3, MRecipe.RCT_SHAPELESS, false, modLoc("#copper_nuggets"));
        craft(DEC, modLoc("viridian_campfire"), 1, MRecipe.RCT_CAMPFIRE, false, copperSalt);
        craft(DEC, modLoc("viridian_jack_o_lantern"), 1, MRecipe.RTC_VERT_COMBINE, false, pumpkin, vanLoc("copper_torch"));

        for(String stage : STAGES) {
            String nug = stage.isEmpty() ? vanLoc("copper_nugget") : modLoc(stage + "copper_nugget");
            String ing = stage.isEmpty() ? vanLoc("copper_ingot")  : modLoc(stage + "copper_ingot");

            String blk;

            if(!stage.isEmpty()) {
                craft(MSC, modLoc(stage + "copper_nugget"), 9, MRecipe.RCT_SHAPELESS, false, ing);
                craft(MSC, modLoc(stage + "copper_ingot"),  1, MRecipe.RCT_RECT_3_3,  false, nug);
                blk = vanLoc(stage + "copper");
            } else {
                blk = vanLoc(stage + "copper_block");
            }

            //Vanilla lantern, with this mod's nuggets
            craft(DEC, vanLoc(stage + "copper_lantern"), 1, MRecipe.RCT_SURROUND_ADJ, false, vanLoc("copper_torch"), nug);

            family(stage, "copper", nug, ing, blk, vanLoc(stage + "copper_bars"), vanLoc(stage + "copper_chain"), vanLoc(stage + "copper_door"), null, true, true, false);
        }

        //Other metals. (iron's bars, chain, door, trapdoor & lantern are vanilla's own, so those get no recipe)
        //   metal         nugget                      ingot                       flame      salt
        metal("iron",       vanLoc("iron_nugget"),      vanLoc("iron_ingot"),       "ferrous");
        metal("blue_iron",  modLoc("blue_iron_nugget"), modLoc("blue_iron_ingot"),  "pale");
        metal("gold",       vanLoc("gold_nugget"),      vanLoc("gold_ingot"),       "azure");
        metal("netherite",  modLoc("netherite_nugget"), vanLoc("netherite_ingot"),  "infernal");

        Metallics.LOGGER.info("Declared {} recipes...", MRecipe.RECIPES.size());
    }

    /** Everything that exists for a metal without weathering stages: salt, flame items, plated block & then the shared family. */
    private static void metal(String metal, String nug, String ing, String flame) {
        boolean iron = metal.equals("iron");
        String salt = modLoc(metal + "_salt");
        String plated = modLoc(metal + "_plated_block");
        String flameTorch = modLoc(flame + "_torch");

        craft(MSC, salt, 3, MRecipe.RCT_SHAPELESS, false, nug);
        craft(DEC, flameTorch, 4, MRecipe.RCT_COL_TORCH, false, salt);
        craft(DEC, modLoc(flame + "_campfire"), 1, MRecipe.RCT_CAMPFIRE, false, salt);
        craft(DEC, modLoc(flame + "_jack_o_lantern"), 1, MRecipe.RTC_VERT_COMBINE, false, vanLoc("carved_pumpkin"), flameTorch);
        craft(DEC, modLoc(flame + "_lantern"), 1, MRecipe.RCT_SURROUND_ADJ, false, flameTorch, nug);

        //Plated block: 1 ingot + 4 stone crafting materials
        String stone = vanLoc("#stone_crafting_materials");
        craft(BLD, plated, 4, MRecipe.RCT_SHAPELESS, false, ing, stone, stone, stone, stone);

        if(metal.equals("blue_iron") || metal.equals("netherite")) {
            // These nuggets & ingots aren't vanilla's, so they can be converted back and forth
            MRecipe.normal(MSC, i(nug).withSuffix("_from_ingot"), i(nug), 9, MRecipe.RCT_SHAPELESS, ing);
            if(metal.equals("blue_iron")) {
                MRecipe.normal(MSC, i(ing).withSuffix("_from_nugget"), i(ing), 1, MRecipe.RCT_RECT_3_3, nug);
            }
        }

        String bars  = iron ? vanLoc("iron_bars") : modLoc(metal + "_bars");
        String chain = iron ? vanLoc("iron_chain") : modLoc(metal + "_chain");
        String door  = iron ? vanLoc("iron_door") : modLoc(metal + "_door");
        String trap  = iron ? vanLoc("iron_trapdoor") : modLoc(metal + "_trapdoor");
        family("", metal, nug, ing, plated, bars, chain, door, trap, !iron, false, true);
    }

    /**
     * The recipes every metal has. {@code stage} is "", or a copper weathering stage like "exposed_", {@code blk} is the block that
     * plates, slabs and fences are made from (copper blocks for copper, plated blocks for the rest).
     *
     * @param ownParts  bars, chain, door, trapdoor & lanterns are made by this mod (false for iron, where vanilla's recipes stay)
     * @param waxable   every recipe gets a waxed version too
     * @param cut       the metal has cut / chiseled blocks
     */
    private static void family(String stage, String metal, String nug, String ing, String blk, String bars, String chain, String door, String trap, boolean ownParts, boolean waxable, boolean cut) {
        String p = stage + metal;
        boolean w = waxable;
        String gla = vanLoc("glass");
        String tiGla = vanLoc("tinted_glass");
        String reLmp = vanLoc("redstone_lamp");

        String mesh = modLoc(p + "_mesh");
        String brushed = modLoc(stage + "brushed_" + metal + "_block");

        if(ownParts) {
            craft(BLD, bars,  2, MRecipe.RCT_RECT_3_2, false, nug);
            craft(BLD, chain, 2, MRecipe.RCT_LINE_VERT, false, nug);
            craft(BLD, door,  3, MRecipe.RCT_RECT_2_3, false, ing);
            if(trap != null) craft(BLD, trap, 1, MRecipe.RCT_RECT_2_2, false, ing);

            craft(DEC, modLoc(p + "_lantern"),      1, MRecipe.RCT_SURROUND_ADJ, false, vanLoc("torch"), nug);
            craft(DEC, modLoc(p + "_soul_lantern"), 1, MRecipe.RCT_SURROUND_ADJ, false, vanLoc("soul_torch"), nug);
        }

        String grate = metal.equals("copper") ? vanLoc(p + "_grate") : modLoc(p + "_grate");

        // Bars -> ladder & mesh, mesh -> grate & the mesh blocks
        craft(BLD, modLoc(p + "_ladder"), 3, MRecipe.RCT_LADDER,     w, "~" + bars);
        craft(BLD, mesh,                  4, MRecipe.RCT_HOLLOW_ADJ, w, "~" + bars);
        craft(BLD, grate,                 2, MRecipe.RCT_HOLLOW_ADJ, w, "~" + mesh);
        craft(BLD, modLoc(p + "_grate_slab"), 6, MRecipe.RCT_LINE_HOR, w, "~" + grate);
        craft(BLD, modLoc(p + "_mesh_fence"),     4, MRecipe.RCT_MESH_FENCE,   w, "~" + blk, "~" + mesh);   // outer, inner
        craft(BLD, modLoc(p + "_mesh_gate"),      4, MRecipe.RCT_MESH_FENCE,   w, "~" + mesh, "~" + blk);
        craft(BLD, modLoc(p + "_mesh_door"),      3, MRecipe.RTC_MESH_DOOR,    w, "~" + blk, "~" + mesh);
        craft(BLD, modLoc(p + "_mesh_trapdoor"),  2, MRecipe.RTC_MESH_TRAPDOOR, w, "~" + blk, "~" + mesh);
        craft(BLD, modLoc(p + "_lamp"),           2, MRecipe.RCT_SURROUND_ADJ, w, reLmp, "~" + mesh);  // middle, surround

        // Glass
        craft(BLD, modLoc(p + "_glass"),        2, MRecipe.RCT_SURROUND_ADJ, false, gla, nug);
        craft(BLD, modLoc(p + "_tinted_glass"), 2, MRecipe.RCT_SURROUND_ADJ, false, tiGla, nug);
        craft(BLD, modLoc(p + "_glass_pane"),  16, MRecipe.RCT_RECT_3_2,     w, "~" + modLoc(p + "_glass"));

        // Blocks -> slab, plate. Brushed block -> slab, button
        craft(BLD, modLoc(p + "_slab"),           6, MRecipe.RCT_LINE_HOR,  w, "~" + blk);
        craft(RED, modLoc(p + "_pressure_plate"), 1, MRecipe.RCT_RECT_2_1,  w, "~" + blk);
        craft(BLD, modLoc(stage + "brushed_" + metal + "_slab"), 6, MRecipe.RCT_LINE_HOR, w, "~" + brushed);
        craft(RED, modLoc(p + "_button"),         1, MRecipe.RCT_SHAPELESS, w, "~" + brushed);

        if(cut) {
            String cutBlk = modLoc("cut_" + metal + "_block");
            String cutSlb = modLoc("cut_" + metal + "_slab");
            craft(BLD, cutBlk,                                4, MRecipe.RCT_RECT_2_2, false, blk);
            craft(BLD, cutSlb,                                6, MRecipe.RCT_LINE_HOR, false, cutBlk);
            craft(BLD, modLoc("cut_" + metal + "_stairs"),    4, MRecipe.RCT_STAIRS,   false, cutBlk);
            craft(BLD, modLoc("chiseled_" + metal + "_block"), 2, MRecipe.RCT_RECT_1_2, false, cutSlb);
        }
    }

    /**
     * Adds the recipe, which has the same id as its result. If {@code waxable} is set a second recipe is added for the waxed result
     * (same namespace, "waxed_" in front of the path), using the waxed version of every ingredient that is written with a "~" in front.
     */
    private static void craft(RecipeCategory category, String result, int count, String type, boolean waxable, String... items) {
        String[] plain = Arrays.stream(items).map(s -> s.startsWith("~") ? s.substring(1) : s).toArray(String[]::new);
        MRecipe.normal(category, i(result), i(result), count, type, plain);

        if(waxable) {
            String waxed = waxed(result);
            String[] waxedItems = Arrays.stream(items).map(s -> s.startsWith("~") ? waxed(s.substring(1)) : s).toArray(String[]::new);
            MRecipe.group(category, i(waxed), i(waxed), count, type, i(waxed).getPath(), waxedItems);
        }
    }

    /** "ns:path" -> "ns:waxed_path" */
    private static String waxed(String id) {
        int colon = id.indexOf(':');
        return id.substring(0, colon + 1) + "waxed_" + id.substring(colon + 1);
    }

    private static Identifier i(String raw) {
        return Identifier.parse(raw);
    }

    private static String modLoc(String path) {
        if(path.startsWith("#")) {
            return "#" + Metallics.MOD_ID + ":" + path.replace("#", "");
        } else {
            return Metallics.MOD_ID + ":" + path;
        }
    }

    private static String vanLoc(String path) {
        if(path.startsWith("#")) {
            return "#minecraft:" + path.replace("#", "");
        } else {
            return "minecraft:" + path;
        }
    }
}
