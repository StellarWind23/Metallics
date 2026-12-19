package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MItem;
import com.github.stellarwind23.metallics.util.MRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.ResourceLocation;

import java.util.Arrays;

public class MetallicsRecipes {

//    private static DeferredRegister<RecipeSerializer<?>> SERIALIZERS;
//    public static RegistrySupplier<RecipeSerializer<UnwaxingRecipe>> UNWAXING_RECIPE;
//
//    public static void init() {
//        SERIALIZERS = DeferredRegister.create(Metallics.MOD_ID, Registries.RECIPE_SERIALIZER);
//
//        UNWAXING_RECIPE = registerCustomRecipe("unwaxing_with_axe", UnwaxingRecipe::new);
//
//        SERIALIZERS.register();
//    }
//
//    private static <T extends CustomRecipe> RegistrySupplier<RecipeSerializer<T>> registerCustomRecipe(String name, CustomRecipe.Serializer.Factory<T> customRecipe) {
//        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, name);
//        return SERIALIZERS.register(id, () -> new CustomRecipe.Serializer<T>(customRecipe));
//    }

    private static final RecipeCategory BLD = RecipeCategory.BUILDING_BLOCKS;
    private static final RecipeCategory DEC = RecipeCategory.DECORATIONS;
    private static final RecipeCategory RED = RecipeCategory.REDSTONE;
    private static final RecipeCategory MSC = RecipeCategory.MISC;

    private static final String[] STAGES = {"", "exposed_", "weathered_", "oxidized_"};
    private static final String vit = "vitralite";

    /**
     * Has to run after the blocks & items are declared.
     * Ingredient strings starting with "~" are "waxable": for a waxable recipe a second, waxed recipe is made that uses the waxed
     * version of every "~" ingredient (and the waxed result), see {@link #craft}.
     */
    public static void datagenInit() {

        waxingAndTransmuting();

        String soulTorch = vanLoc("soul_torch");
        String pumpkin = vanLoc("carved_pumpkin");

        //Vitralite
        craft(MSC, modLoc("vitralite_block"), 1, MRecipe.RCT_RECT_2_2, false, modLoc("vitralite"));

        //Blue iron start
        var bii = "blue_iron_ingot";
        var biId = i(modLoc(bii));
        MRecipe.group(MSC, biId, biId, 1, MRecipe.RCT_SHAPELESS, bii, modLoc(vit), vanLoc("iron_ingot"));

        var hc = "honeycomb";
        MRecipe.normal(MSC, i(modLoc(hc +"_from_block")), i(vanLoc(hc)), 4, MRecipe.RCT_SHAPELESS, vanLoc("honeycomb_block"));

        //Soul jack o'lantern (the vanilla soul torch makes the vanilla soul lantern too)
        craft(DEC, modLoc("soul_jack_o_lantern"), 1, MRecipe.RTC_VERT_COMBINE, false, pumpkin, soulTorch);

        //Copper: the base copper & the 3 weathering stages. Waxed versions are made by craft()
        String copperSalt = modLoc("copper_salt");
        craft(MSC, copperSalt, 3, MRecipe.RCT_SHAPELESS, false, modLoc(vit), modLoc("#copper_nuggets"));
        craft(DEC, modLoc("veridian_torch"), 4, MRecipe.RCT_COL_TORCH, false, copperSalt);
        craft(DEC, modLoc("veridian_campfire"), 1, MRecipe.RCT_CAMPFIRE, false, copperSalt);
        craft(DEC, modLoc("veridian_jack_o_lantern"), 1, MRecipe.RTC_VERT_COMBINE, false, pumpkin, modLoc("veridian_torch"));

        for(String stage : STAGES) {
            // 1.21.1 vanilla has no copper nugget, so every stage uses this mod's
            String nug = modLoc(stage + "copper_nugget");
            String ing = stage.isEmpty() ? vanLoc("copper_ingot")  : modLoc(stage + "copper_ingot");

            // ingot <-> nugget (also for base copper: vanilla 1.21.1 doesn't have these)
            MRecipe.group(MSC, i(modLoc(rL(nug) + "_from_ingot")), i(nug), 9, MRecipe.RCT_SHAPELESS, rL(nug), ing);
            MRecipe.group(MSC, i(modLoc(rL(ing) + "_from_nugget")), i(ing), 1, MRecipe.RCT_RECT_3_3, rL(ing), nug);

            String blk;

            if(!stage.isEmpty()) {
                blk = vanLoc(stage + "copper");
                // block <-> ingot
                MRecipe.group(MSC, i(modLoc(rL(ing) + "_from_block")), i(ing), 9, MRecipe.RCT_SHAPELESS, rL(ing), blk);
                MRecipe.group(MSC, i(modLoc(rL(blk) + "_from_ingot")), i(blk), 1, MRecipe.RCT_RECT_3_3, rL(blk), ing);
            } else {
                blk = vanLoc(stage + "copper_block");
            }

            //The copper torch lantern (vanilla 1.21.9+'s copper lantern). metallics:copper_lantern is the normal-torch one made in family()
            craft(DEC, modLoc(stage + "copper_veridian_lantern"), 1, MRecipe.RCT_SURROUND_ADJ, false, modLoc("veridian_torch"), nug);

            family(stage, "copper", nug, ing, blk, modLoc(stage + "copper_bars"), modLoc(stage + "copper_chain"), vanLoc(stage + "copper_door"), null, true, true, false);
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

        craft(MSC, salt, 3, MRecipe.RCT_SHAPELESS, false, modLoc(vit), nug);
        craft(DEC, flameTorch, 4, MRecipe.RCT_COL_TORCH, false, salt);
        craft(DEC, modLoc(flame + "_campfire"), 1, MRecipe.RCT_CAMPFIRE, false, salt);
        craft(DEC, modLoc(flame + "_jack_o_lantern"), 1, MRecipe.RTC_VERT_COMBINE, false, vanLoc("carved_pumpkin"), flameTorch);
        craft(DEC, modLoc(flame + "_lantern"), 1, MRecipe.RCT_SURROUND_ADJ, false, flameTorch, nug);

        //Plated block: 1 ingot + 4 stone crafting materials
        String stone = vanLoc("#stone_crafting_materials");
        craft(BLD, plated, 4, MRecipe.RCT_SHAPELESS, false, ing, stone, stone, stone, stone);

        if(metal.equals("blue_iron")) {
            // These nuggets & ingots aren't vanilla's, so they can be converted back and forth
            MRecipe.group(MSC, i(nug).withSuffix("_from_ingot"), i(nug), 9, MRecipe.RCT_SHAPELESS, i(nug).getPath(), ing);   // ingot -> nugget
            MRecipe.group(MSC, i(ing).withSuffix("_from_nugget"), i(ing), 1, MRecipe.RCT_RECT_3_3, i(ing).getPath(), nug);   // nugget -> ingot

            var biB = "blue_iron_block";
            var biBi = modLoc(biB);
            MRecipe.group(MSC, i(ing).withSuffix("_from_block"), i(ing), 9, MRecipe.RCT_SHAPELESS, i(ing).getPath(), biBi);   // block -> ingot
            MRecipe.group(BLD, i(biBi), i(biBi), 1, MRecipe.RCT_RECT_3_3, i(biBi).getPath(), ing);                                  // ingot -> block
        }

        if(metal.equals("netherite")) {
            MRecipe.normal(MSC, i(nug).withSuffix("_from_ingot"), i(nug), 9, MRecipe.RCT_SHAPELESS, ing); // ingot -> nugget
            MRecipe.normal(MSC, i(ing).withSuffix("_from_nugget"), i(ing), 1, MRecipe.RCT_RECT_3_3, nug); // nugget -> ingot
        }

        String bars  = iron ? vanLoc("iron_bars") : modLoc(metal + "_bars");
        String chain = iron ? vanLoc("chain") : modLoc(metal + "_chain");   // 1.21.1: vanilla's iron chain is just "chain"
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
     * Vanilla (1.21.1) copper things that weather & can be waxed. Every one of them exists with the 4 stages.
     * Copper bars, chains & lanterns are this mod's own items now, so waxing/transmuting for them comes from the MOD_ITEMS loop.
     */
    private static final String[] VANILLA_COPPER = {
            "copper_block", "cut_copper", "chiseled_copper", "cut_copper_stairs", "cut_copper_slab", "copper_door", "copper_trapdoor",
            "copper_grate", "copper_bulb"
    };

    /** Vanilla iron things that have a blue iron version: vanilla id -> this mod's id */
    private static final String[][] VANILLA_IRON = {
            {"iron_block", "blue_iron_block"}, {"iron_bars", "blue_iron_bars"}, {"chain", "blue_iron_chain"},
            {"iron_door", "blue_iron_door"}, {"iron_trapdoor", "blue_iron_trapdoor"},
            {"lantern", "blue_iron_lantern"}, {"soul_lantern", "blue_iron_soul_lantern"}
    };

    /**
     * <ul>
     *   <li>{@code <waxed>_from_honeycomb}: 1 item + honeycomb. {@code _from_honeycomb_block}: 6 of the item + a honeycomb block, gives 6.</li>
     *   <li>{@code <next stage>_from_vitralite}: an unwaxed copper item + vitralite gives the next weathering stage. Iron items give the
     *       blue iron version instead. {@code _from_vitralite_block}: 6 of the item + a vitralite block, gives 6.</li>
     * </ul>
     * The mod's own items are found by name, vanilla's are listed above (vanilla already has its own _from_honeycomb recipes).
     */
    private static void waxingAndTransmuting() {
        String vitralite = modLoc("vitralite");
        String vitraliteBlock = modLoc("vitralite_block");
        String honeycomb = vanLoc("honeycomb");
        String honeycombBlock = vanLoc("honeycomb_block");

        // ---- Waxing: {unwaxed, waxed, makeSingleRecipe}
        java.util.List<String[]> waxing = new java.util.ArrayList<>();
        // ---- Transmuting: {from, to}
        java.util.List<String[]> transmuting = new java.util.ArrayList<>();

        for(ResourceLocation id : MItem.MOD_ITEMS.keySet()) {
            assert id != null;
            if(!id.getNamespace().equals(Metallics.MOD_ID)) continue;
            String path = id.getPath();

            if(path.startsWith("waxed_")) {
                String plain = modLoc(path.substring("waxed_".length()));
                if(MItem.MOD_ITEMS.containsKey(i(plain))) waxing.add(new String[]{plain, id.toString(), "single"});
                continue;
            }

            if(path.endsWith("nugget") || path.endsWith("ingot") || path.endsWith("salt") || path.startsWith("vitralite")) continue;

            // Copper: the next weathering stage
            String next = path.startsWith("oxidized_") ? null
                    : path.startsWith("weathered_") ? "oxidized_" + path.substring("weathered_".length())
                    : path.startsWith("exposed_")   ? "weathered_" + path.substring("exposed_".length())
                    : "exposed_" + path;
            if(next != null && MItem.MOD_ITEMS.containsKey(i(modLoc(next))) && path.contains("copper")) {
                transmuting.add(new String[]{id.toString(), modLoc(next)});
            }

            // Iron: the blue iron version (ferrous things become pale)
            if(!path.contains("blue_iron")) {
                String blue = path.replaceFirst("(^|_)iron(_|$)", "$1blue_iron$2").replaceFirst("^ferrous_", "pale_");
                if(!blue.equals(path) && MItem.MOD_ITEMS.containsKey(i(modLoc(blue)))) {
                    transmuting.add(new String[]{id.toString(), modLoc(blue)});
                }
            }
        }

        // Vanilla copper. (waxing: only the bulk recipe is new, vanilla has the single one)
        String[] stages = STAGES;
        for(int s = 0; s < stages.length; s++) {
            for(String base : VANILLA_COPPER) {
                String plain = vanLoc(vanillaCopper(stages[s], base));
                waxing.add(new String[]{plain, waxed(plain), "bulk_only"});
                if(s + 1 < stages.length) transmuting.add(new String[]{plain, vanLoc(vanillaCopper(stages[s + 1], base))});
            }
        }
        for(String[] pair : VANILLA_IRON) {
            transmuting.add(new String[]{vanLoc(pair[0]), modLoc(pair[1])});
        }

        for(String[] w : waxing) {
            ResourceLocation result = i(w[1]);
            if(w[2].equals("single")) {
                MRecipe.group(BLD, result.withSuffix("_from_honeycomb"), result, 1, MRecipe.RCT_SHAPELESS, result.getPath(), honeycomb, w[0]);
            }
            MRecipe.group(BLD, result.withSuffix("_from_honeycomb_block"), result, 5, MRecipe.RCT_SHAPELESS, result.getPath(), honeycombBlock, w[0], w[0], w[0], w[0], w[0]);
        }

        for(String[] t : transmuting) {
            ResourceLocation result = i(t[1]);
            MRecipe.group(BLD, result.withSuffix("_from_vitralite"), result, 1, MRecipe.RCT_SHAPELESS, result.getPath(), vitralite, t[0]);
            MRecipe.group(BLD, result.withSuffix("_from_vitralite_block"), result, 5, MRecipe.RCT_SHAPELESS, result.getPath(), vitraliteBlock, t[0], t[0], t[0], t[0], t[0]);
        }
    }

    /** Vanilla's copper block ids are lopsided: copper_block, exposed_copper, weathered_copper, oxidized_copper. Everything else is stage + name. */
    private static String vanillaCopper(String stage, String base) {
        return base.equals("copper_block") && !stage.isEmpty() ? stage + "copper" : stage + base;
    }

    /**
     * Adds the recipe, which has the same id as its result. If {@code waxable} is set a second recipe is added for the waxed result
     * (same namespace, "waxed_" in front of the path), using the waxed version of every ingredient that is written with a "~" in front.
     */
    private static void craft(RecipeCategory category, String result, int count, String type, boolean waxable, String... items) {
        String[] plain = Arrays.stream(items).map(s -> s.startsWith("~") ? s.substring(1) : s).toArray(String[]::new);

        if(result.contains("blue_iron")) {
            MRecipe.group(category, i(result), i(result), count, type, i(result).getPath(), plain);
        } else {
            MRecipe.normal(category, i(result), i(result), count, type, plain);
        }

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

    private static ResourceLocation i(String raw) {
        return ResourceLocation.parse(raw);
    }

    private static String modLoc(String path) {
        if(path.contains("minecraft:")) path = path.replace("minecraft:", "");
        if(path.contains(Metallics.MOD_ID + ":")) path = path.replace(Metallics.MOD_ID + ":", "");

        if(path.startsWith("#")) {
            return "#" + Metallics.MOD_ID + ":" + path.replace("#", "");
        } else {
            return Metallics.MOD_ID + ":" + path;
        }
    }

    private static String vanLoc(String path) {
        if(path.contains("minecraft:")) path = path.replace("minecraft:", "");
        if(path.contains(Metallics.MOD_ID + ":")) path = path.replace(Metallics.MOD_ID + ":", "");

        if(path.startsWith("#")) {
            return "#minecraft:" + path.replace("#", "");
        } else {
            return "minecraft:" + path;
        }
    }

    private static String rL(String path) {
        if(path.contains(":")) {
            return path.split(":")[1];
        } else {
            return path;
        }
    }
}
