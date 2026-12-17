package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MItem;
import com.github.stellarwind23.metallics.util.MRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.Identifier;

public class MetallicsRecipes {

    /**
     * Has to run after the blocks & items are declared. Blocks that need something special are listed first, then every other block
     * of the mod gets the table that fits its model type (slabs, doors and campfires have their own, the rest drops itself).
     */
    public static void init() {

        //Automatics
        for(MItem<?> mItem : MItem.MOD_ITEMS.values()) {

            //Grab & ensure id
            if(!MItem.MOD_ITEMS.containsValue(mItem)) return;
            Identifier id = MItem.MOD_ITEMS.inverse().get(mItem);
            assert id != null;

            if(id.getPath().startsWith("waxed_") && id.getNamespace().equals(Metallics.MOD_ID)) {
                MRecipe.group(RecipeCategory.BUILDING_BLOCKS, id.withSuffix("_from_honeycomb"), id, 1, MRecipe.RCT_SHAPELESS, id.getPath(), id, vanLoc("honeycomb"));
            }
        }

        //Vitralite
        var vit = modLoc("vitralite");
        var vitB = modLoc("vitralite_block");
        MRecipe.normal(RecipeCategory.MISC, vitB, vitB, 1, MRecipe.RCT_RECT_2_2, vit);

        //Vanilla Soul
        var soTor =   vanLoc("soul_torch");
        var cPmk = vanLoc("carved_pumpkin");
        var sJLnt = modLoc("soul_jack_o_lantern");
        MRecipe.normal(RecipeCategory.DECORATIONS, sJLnt, sJLnt, 1, MRecipe.RTC_VERT_COMBINE, cPmk, soTor);

        //Copper
        var coNug = vanLoc("copper_nugget");
        var exNug = modLoc("exposed_copper_nugget");
        var weNug = modLoc("weathered_copper_nugget");
        var oxNug = modLoc("oxidized_copper_nugget");
        var coIng = vanLoc("copper_ingot");
        var exIng = modLoc("exposed_copper_ingot");
        var weIng = modLoc("weathered_copper_ingot");
        var oxIng = modLoc("oxidized_copper_ingot");
            //Nuggets
        MRecipe.normal(RecipeCategory.MISC, exNug.withSuffix("_from_ingot"), exNug, 9, MRecipe.RCT_SHAPELESS, exIng);
        MRecipe.normal(RecipeCategory.MISC, weNug.withSuffix("_from_ingot"), weNug, 9, MRecipe.RCT_SHAPELESS, weIng);
        MRecipe.normal(RecipeCategory.MISC, oxNug.withSuffix("_from_ingot"), oxNug, 9, MRecipe.RCT_SHAPELESS, oxIng);
            //Salt
        var coSlt = modLoc("copper_salt");
        MRecipe.normal(RecipeCategory.MISC, coSlt, coSlt, 3, MRecipe.RCT_SHAPELESS, vit, coSlt);
            //Veridian jack o’lantern
        var vJLnt = modLoc("viridian_jack_o_lantern");
        var cTor = vanLoc("copper_torch");
        MRecipe.normal(RecipeCategory.DECORATIONS, vJLnt, vJLnt, 1, MRecipe.RTC_VERT_COMBINE, cPmk, cTor);
            //Campfire
        var vCam = modLoc("viridian_campfire");
        MRecipe.normal(RecipeCategory.DECORATIONS, vCam, vCam, 1, MRecipe.RCT_CAMPFIRE, coSlt);
            //Ingots
        MRecipe.normal(RecipeCategory.MISC, exIng.withSuffix("_from_nugget"), exIng, 1, MRecipe.RCT_RECT_3_3, exNug);
        MRecipe.normal(RecipeCategory.MISC, weIng.withSuffix("_from_nugget"), weIng, 1, MRecipe.RCT_RECT_3_3, weNug);
        MRecipe.normal(RecipeCategory.MISC, oxIng.withSuffix("_from_nugget"), oxIng, 1, MRecipe.RCT_RECT_3_3, oxNug);
            //Lantern
        var coLan = modLoc("copper_lantern");
        var exLan = modLoc("exposed_copper_lantern");
        var weLan = modLoc("weathered_copper_lantern");
        var oxLan = modLoc("oxidized_copper_lantern");
        var vaTor = vanLoc("torch");
        MRecipe.normal(RecipeCategory.DECORATIONS, coLan, coLan, 1, MRecipe.RCT_SURROUND_ADJ, vaTor, coNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, exLan, exLan, 1, MRecipe.RCT_SURROUND_ADJ, vaTor, exNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, weLan, weLan, 1, MRecipe.RCT_SURROUND_ADJ, vaTor, weNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, oxLan, oxLan, 1, MRecipe.RCT_SURROUND_ADJ, vaTor, oxNug);
            //Soul Lantern
        var coSoLan = modLoc("copper_soul_lantern");
        var exSoLan = modLoc("exposed_copper_soul_lantern");
        var weSoLan = modLoc("weathered_copper_soul_lantern");
        var oxSoLan = modLoc("oxidized_copper_soul_lantern");
        MRecipe.normal(RecipeCategory.DECORATIONS, coSoLan, coSoLan, 1, MRecipe.RCT_SURROUND_ADJ, soTor, coNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, exSoLan, exSoLan, 1, MRecipe.RCT_SURROUND_ADJ, soTor, exNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, weSoLan, weSoLan, 1, MRecipe.RCT_SURROUND_ADJ, soTor, weNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, oxSoLan, oxSoLan, 1, MRecipe.RCT_SURROUND_ADJ, soTor, oxNug);
            //Bars
        var coBar = vanLoc("copper_bars");
        var exBar = vanLoc("exposed_copper_bars");
        var weBar = vanLoc("weathered_copper_bars");
        var oxBar = vanLoc("oxidized_copper_bars");
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, coBar, coBar, 2, MRecipe.RCT_RECT_3_2, coNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, exBar, exBar, 2, MRecipe.RCT_RECT_3_2, exNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, weBar, weBar, 2, MRecipe.RCT_RECT_3_2, weNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, oxBar, oxBar, 2, MRecipe.RCT_RECT_3_2, oxNug);
            //Glass
        var coGla = modLoc("copper_glass");
        var exGla = modLoc("exposed_copper_glass");
        var weGla = modLoc("weathered_copper_glass");
        var oxGla = modLoc("oxidized_copper_glass");
        var wCoGla = modLoc("waxed_copper_glass");
        var wExGla = modLoc("waxed_exposed_copper_glass");
        var wWeGla = modLoc("waxed_weathered_copper_glass");
        var wOxGla = modLoc("waxed_oxidized_copper_glass");
        var gla = vanLoc("glass");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coGla, coGla, 2, MRecipe.RCT_SURROUND_ADJ, gla, coNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exGla, exGla, 2, MRecipe.RCT_SURROUND_ADJ, gla, exNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weGla, weGla, 2, MRecipe.RCT_SURROUND_ADJ, gla, weNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxGla, oxGla, 2, MRecipe.RCT_SURROUND_ADJ, gla, oxNug);
            //Glass Pane
        var coGlaPa = modLoc("copper_glass_pane");
        var exGlaPa = modLoc("exposed_copper_glass_pane");
        var weGlaPa = modLoc("weathered_copper_glass_pane");
        var oxGlaPa = modLoc("oxidized_copper_glass_pane");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coGlaPa, coGlaPa, 16, MRecipe.RCT_RECT_3_2, coGla);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exGlaPa, exGlaPa, 16, MRecipe.RCT_RECT_3_2, exGla);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weGlaPa, weGlaPa, 16, MRecipe.RCT_RECT_3_2, weGla);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxGlaPa, oxGlaPa, 16, MRecipe.RCT_RECT_3_2, oxGla);
            //Waxed Glass Pane
        var wCoGlaPa = modLoc("waxed_copper_glass_pane");
        var wExGlaPa = modLoc("waxed_exposed_copper_glass_pane");
        var wWeGlaPa = modLoc("waxed_weathered_copper_glass_pane");
        var wOxGlaPa = modLoc("waxed_oxidized_copper_glass_pane");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wCoGlaPa, wCoGlaPa, 16, wCoGlaPa.getPath(), MRecipe.RCT_RECT_3_2, wCoGla);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wExGlaPa, wExGlaPa, 16, wExGlaPa.getPath(), MRecipe.RCT_RECT_3_2, wExGla);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wWeGlaPa, wWeGlaPa, 16, wWeGlaPa.getPath(), MRecipe.RCT_RECT_3_2, wWeGla);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wOxGlaPa, wOxGlaPa, 16, wOxGlaPa.getPath(), MRecipe.RCT_RECT_3_2, wOxGla);
            //Tinted Glass
        var coTiGla = modLoc("copper_tinted_glass");
        var exTiGla = modLoc("exposed_copper_tinted_glass");
        var weTiGla = modLoc("weathered_copper_tinted_glass");
        var oxTiGla = modLoc("oxidized_copper_tinted_glass");
        var tiGla = vanLoc("tinted_glass");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coTiGla, coTiGla, 2, MRecipe.RCT_SURROUND_ADJ, tiGla, coNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exTiGla, exTiGla, 2, MRecipe.RCT_SURROUND_ADJ, tiGla, exNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weTiGla, weTiGla, 2, MRecipe.RCT_SURROUND_ADJ, tiGla, weNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxTiGla, oxTiGla, 2, MRecipe.RCT_SURROUND_ADJ, tiGla, oxNug);
            //Mesh
        var coMsh = modLoc("copper_mesh");
        var exMsh = modLoc("exposed_copper_mesh");
        var weMsh = modLoc("weathered_copper_mesh");
        var oxMsh = modLoc("oxidized_copper_mesh");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coMsh, coMsh, 4, MRecipe.RCT_HOLLOW_ADJ, coBar);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exMsh, exMsh, 4, MRecipe.RCT_HOLLOW_ADJ, exBar);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weMsh, weMsh, 4, MRecipe.RCT_HOLLOW_ADJ, weBar);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxMsh, oxMsh, 4, MRecipe.RCT_HOLLOW_ADJ, oxBar);
            //Waxed Mesh
        var wCoMsh = modLoc("waxed_copper_mesh");
        var wExMsh = modLoc("waxed_exposed_copper_mesh");
        var wWeMsh = modLoc("waxed_weathered_copper_mesh");
        var wOxMsh = modLoc("waxed_oxidized_copper_mesh");
        var wCoBar = vanLoc("waxed_copper_bars");
        var wExBar = vanLoc("waxed_exposed_copper_bars");
        var wWeBar = vanLoc("waxed_weathered_copper_bars");
        var wOxBar = vanLoc("waxed_oxidized_copper_bars");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wCoMsh, wCoMsh, 4, wCoMsh.getPath(), MRecipe.RCT_HOLLOW_ADJ, wCoBar);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wExMsh, wExMsh, 4, wExMsh.getPath(), MRecipe.RCT_HOLLOW_ADJ, wExBar);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wWeMsh, wWeMsh, 4, wWeMsh.getPath(), MRecipe.RCT_HOLLOW_ADJ, wWeBar);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wOxMsh, wOxMsh, 4, wOxMsh.getPath(), MRecipe.RCT_HOLLOW_ADJ, wOxBar);
            //Lamp
        var coLmp = modLoc("copper_lamp");
        var exLmp = modLoc("exposed_copper_lamp");
        var weLmp = modLoc("weathered_copper_lamp");
        var oxLmp = modLoc("oxidized_copper_lamp");
        var reLmp = vanLoc("redstone_lamp");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coLmp, coLmp, 2, MRecipe.RCT_SURROUND_ADJ, reLmp, coMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exLmp, exLmp, 2, MRecipe.RCT_SURROUND_ADJ, reLmp, exMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weLmp, weLmp, 2, MRecipe.RCT_SURROUND_ADJ, reLmp, weMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxLmp, oxLmp, 2, MRecipe.RCT_SURROUND_ADJ, reLmp, oxMsh);
            //Waxed Lamp
        var wCoLmp = modLoc("waxed_copper_lamp");
        var wExLmp = modLoc("waxed_exposed_copper_lamp");
        var wWeLmp = modLoc("waxed_weathered_copper_lamp");
        var wOxLmp = modLoc("waxed_oxidized_copper_lamp");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wCoLmp, wCoLmp, 4, wCoLmp.getPath(), MRecipe.RCT_HOLLOW_ADJ, wCoLmp);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wExLmp, wExLmp, 4, wExLmp.getPath(), MRecipe.RCT_HOLLOW_ADJ, wExLmp);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wWeLmp, wWeLmp, 4, wWeLmp.getPath(), MRecipe.RCT_HOLLOW_ADJ, wWeLmp);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wOxLmp, wOxLmp, 4, wOxLmp.getPath(), MRecipe.RCT_HOLLOW_ADJ, wOxLmp);
            //Mesh Fence
        var coMshF = modLoc("copper_mesh_fence");
        var exMshF = modLoc("exposed_copper_mesh_fence");
        var weMshF = modLoc("weathered_copper_mesh_fence");
        var oxMshF = modLoc("oxidized_copper_mesh_fence");
        var coBlk = vanLoc("copper_block");
        var exBlk = vanLoc("exposed_copper_block");
        var weBlk = vanLoc("weathered_copper_block");
        var oxBlk = vanLoc("oxidized_copper_block");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coMshF, coMshF, 4, MRecipe.RCT_MESH_FENCE, coBlk, coMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exMshF, exMshF, 4, MRecipe.RCT_MESH_FENCE, exBlk, exMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weMshF, weMshF, 4, MRecipe.RCT_MESH_FENCE, weBlk, weMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxMshF, oxMshF, 4, MRecipe.RCT_MESH_FENCE, oxBlk, oxMsh);
            //Waxed Mesh Fence
        var wCoMshF = modLoc("copper_mesh_fence");
        var wExMshF = modLoc("exposed_copper_mesh_fence");
        var wWeMshF = modLoc("weathered_copper_mesh_fence");
        var wOxMshF = modLoc("oxidized_copper_mesh_fence");
        var wCoBlk = vanLoc("copper_block");
        var wExBlk = vanLoc("exposed_copper_block");
        var wWeBlk = vanLoc("weathered_copper_block");
        var wOxBlk = vanLoc("oxidized_copper_block");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wCoMshF, wCoMshF, 4, wCoMshF.getPath(), MRecipe.RCT_MESH_FENCE, wCoBlk, wCoMsh);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wExMshF, wExMshF, 4, wExMshF.getPath(), MRecipe.RCT_MESH_FENCE, wExBlk, wExMsh);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wWeMshF, wWeMshF, 4, wWeMshF.getPath(), MRecipe.RCT_MESH_FENCE, wWeBlk, wWeMsh);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wOxMshF, wOxMshF, 4, wOxMshF.getPath(), MRecipe.RCT_MESH_FENCE, wOxBlk, wOxMsh);
            //Mesh Fence Gate
        var coMshFG = modLoc("copper_mesh_fence_gate");
        var exMshFG = modLoc("exposed_copper_mesh_fence_gate");
        var weMshFG = modLoc("weathered_copper_mesh_fence_gate");
        var oxMshFG = modLoc("oxidized_copper_mesh_fence_gate");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coMshFG, coMshFG, 4, MRecipe.RCT_MESH_FENCE, coMsh, coBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exMshFG, exMshFG, 4, MRecipe.RCT_MESH_FENCE, exMsh, exBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weMshFG, weMshFG, 4, MRecipe.RCT_MESH_FENCE, weMsh, weBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxMshFG, oxMshFG, 4, MRecipe.RCT_MESH_FENCE, oxMsh, oxBlk);
            //Waxed Mesh Fence Gate
        var wCoMshFG = modLoc("waxed_copper_mesh_fence_gate");
        var wExMshFG = modLoc("waxed_exposed_copper_mesh_fence_gate");
        var wWeMshFG = modLoc("waxed_weathered_copper_mesh_fence_gate");
        var wOxMshFG = modLoc("waxed_oxidized_copper_mesh_fence_gate");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wCoMshFG, wCoMshFG, 4, wCoMshFG.getPath(), MRecipe.RCT_MESH_FENCE, wCoMsh, wCoBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wExMshFG, wExMshFG, 4, wExMshFG.getPath(), MRecipe.RCT_MESH_FENCE, wExMsh, wExBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wWeMshFG, wWeMshFG, 4, wWeMshFG.getPath(), MRecipe.RCT_MESH_FENCE, wWeMsh, wWeBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wOxMshFG, wOxMshFG, 4, wOxMshFG.getPath(), MRecipe.RCT_MESH_FENCE, wOxMsh, wOxBlk);
            //Door
        var coDor = vanLoc("copper_door");
        var exDor = vanLoc("exposed_copper_door");
        var weDor = vanLoc("weathered_copper_door");
        var oxDor = vanLoc("oxidized_copper_door");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coDor, coDor, 3, MRecipe.RCT_RECT_2_3, coIng);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exDor, exDor, 3, MRecipe.RCT_RECT_2_3, exIng);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weDor, weDor, 3, MRecipe.RCT_RECT_2_3, weIng);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxDor, oxDor, 3, MRecipe.RCT_RECT_2_3, oxIng);
            //Mesh Door
        var coMshD = modLoc("copper_mesh_door");
        var exMshD = modLoc("exposed_copper_mesh_door");
        var weMshD = modLoc("weathered_copper_mesh_door");
        var oxMshD = modLoc("oxidized_copper_mesh_door");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coMshD, coMshD, 3, MRecipe.RTC_MESH_DOOR, coIng, coMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exMshD, exMshD, 3, MRecipe.RTC_MESH_DOOR, exIng, exMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weMshD, weMshD, 3, MRecipe.RTC_MESH_DOOR, weIng, weMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxMshD, oxMshD, 3, MRecipe.RTC_MESH_DOOR, oxIng, oxMsh);
            //Chain
        var coChn = vanLoc("copper_chain");
        var exChn = vanLoc("exposed_copper_chain");
        var weChn = vanLoc("weathered_copper_chain");
        var oxChn = vanLoc("oxidized_copper_chain");
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, coChn, coChn, 2, MRecipe.RCT_LINE_VERT, coNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, exChn, exChn, 2, MRecipe.RCT_LINE_VERT, exNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, weChn, weChn, 2, MRecipe.RCT_LINE_VERT, weNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, oxChn, oxChn, 2, MRecipe.RCT_LINE_VERT, oxNug);
            //Mesh Trapdoor
        var coMshT = modLoc("copper_mesh_trapdoor");
        var exMshT = modLoc("exposed_copper_mesh_trapdoor");
        var weMshT = modLoc("weathered_copper_mesh_trapdoor");
        var oxMshT = modLoc("oxidized_copper_mesh_trapdoor");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coMshT, coMshT, 2, MRecipe.RTC_MESH_TRAPDOOR, coIng, coMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exMshT, exMshT, 2, MRecipe.RTC_MESH_TRAPDOOR, exIng, exMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weMshT, weMshT, 2, MRecipe.RTC_MESH_TRAPDOOR, weIng, weMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxMshT, oxMshT, 2, MRecipe.RTC_MESH_TRAPDOOR, oxIng, oxMsh);
            //Slab
        var coSlb = modLoc("copper_slab");
        var exSlb = modLoc("exposed_copper_slab");
        var weSlb = modLoc("weathered_copper_slab");
        var oxSlb = modLoc("oxidized_copper_slab");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coSlb, coSlb, 6, MRecipe.RCT_LINE_HOR, coBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exSlb, exSlb, 6, MRecipe.RCT_LINE_HOR, exBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weSlb, weSlb, 6, MRecipe.RCT_LINE_HOR, weBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxSlb, oxSlb, 6, MRecipe.RCT_LINE_HOR, oxBlk);
            //Waxed Slab
        var wCoSlb = modLoc("waxed_copper_slab");
        var wExSlb = modLoc("waxed_exposed_copper_slab");
        var wWeSlb = modLoc("waxed_weathered_copper_slab");
        var wOxSlb = modLoc("waxed_oxidized_copper_slab");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wCoSlb, wCoSlb, 6, wCoSlb.getPath(), MRecipe.RCT_LINE_HOR, wCoSlb);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wExSlb, wExSlb, 6, wExSlb.getPath(), MRecipe.RCT_LINE_HOR, wExSlb);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wWeSlb, wWeSlb, 6, wWeSlb.getPath(), MRecipe.RCT_LINE_HOR, wWeSlb);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wOxSlb, wOxSlb, 6, wOxSlb.getPath(), MRecipe.RCT_LINE_HOR, wOxSlb);
            //Brushed Slab
        var coBshBlk = modLoc("brushed_copper_block");
        var exBshBlk = modLoc("oxidized_brushed_copper_block");
        var weBshBlk = modLoc("weathered_brushed_copper_block");
        var oxBshBlk = modLoc("oxidized_brushed_copper_block");
        var coBshSlb = modLoc("brushed_copper_slab");
        var exBshSlb = modLoc("oxidized_brushed_copper_slab");
        var weBshSlb = modLoc("weathered_brushed_copper_slab");
        var oxBshSlb = modLoc("oxidized_brushed_copper_slab");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, coBshSlb, coBshSlb, 6, MRecipe.RCT_LINE_HOR, coBshBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, exBshSlb, exBshSlb, 6, MRecipe.RCT_LINE_HOR, exBshBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, weBshSlb, weBshSlb, 6, MRecipe.RCT_LINE_HOR, weBshBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, oxBshSlb, oxBshSlb, 6, MRecipe.RCT_LINE_HOR, oxBshBlk);
            //Waxed Brushed Slab
        var wCoBshBlk = modLoc("waxed_brushed_copper_block");
        var wExBshBlk = modLoc("waxed_oxidized_brushed_copper_block");
        var wWeBshBlk = modLoc("waxed_weathered_brushed_copper_block");
        var wOxBshBlk = modLoc("waxed_oxidized_brushed_copper_block");
        var wCoBshSlb = modLoc("waxed_brushed_copper_slab");
        var wExBshSlb = modLoc("waxed_oxidized_brushed_copper_slab");
        var wWeBshSlb = modLoc("waxed_weathered_brushed_copper_slab");
        var wOxBshSlb = modLoc("waxed_oxidized_brushed_copper_slab");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wCoBshSlb, wCoBshSlb, 6, wCoBshSlb.getPath(), MRecipe.RCT_LINE_HOR, wCoBshBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wExBshSlb, wExBshSlb, 6, wExBshSlb.getPath(), MRecipe.RCT_LINE_HOR, wExBshBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wWeBshSlb, wWeBshSlb, 6, wWeBshSlb.getPath(), MRecipe.RCT_LINE_HOR, wWeBshBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, wOxBshSlb, wOxBshSlb, 6, wOxBshSlb.getPath(), MRecipe.RCT_LINE_HOR, wOxBshBlk);
            //Button
        var coBut = modLoc("copper_button");
        var exBut = modLoc("exposed_copper_button");
        var weBut = modLoc("weathered_copper_button");
        var oxBut = modLoc("oxidized_copper_button");
        MRecipe.normal(RecipeCategory.REDSTONE, coBut, coBut, 1, MRecipe.RCT_SHAPELESS, coBshBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, exBut, exBut, 1, MRecipe.RCT_SHAPELESS, exBshBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, weBut, weBut, 1, MRecipe.RCT_SHAPELESS, weBshBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, oxBut, oxBut, 1, MRecipe.RCT_SHAPELESS, oxBshBlk);
            //Waxed Button
        var wCoBut = modLoc("waxed_copper_button");
        var wExBut = modLoc("waxed_exposed_copper_button");
        var wWeBut = modLoc("waxed_weathered_copper_button");
        var wOxBut = modLoc("waxed_oxidized_copper_button");
        MRecipe.group(RecipeCategory.REDSTONE, wCoBut, wCoBut, 1, wCoBut.getPath(), MRecipe.RCT_SHAPELESS, wCoBut);
        MRecipe.group(RecipeCategory.REDSTONE, wExBut, wExBut, 1, wExBut.getPath(), MRecipe.RCT_SHAPELESS, wExBut);
        MRecipe.group(RecipeCategory.REDSTONE, wWeBut, wWeBut, 1, wWeBut.getPath(), MRecipe.RCT_SHAPELESS, wWeBut);
        MRecipe.group(RecipeCategory.REDSTONE, wOxBut, wOxBut, 1, wOxBut.getPath(), MRecipe.RCT_SHAPELESS, wOxBut);
            //Pressure Plate
        var coPre = modLoc("copper_pressure_plate");
        var exPre = modLoc("exposed_copper_pressure_plate");
        var wePre = modLoc("weathered_copper_pressure_plate");
        var oxPre = modLoc("oxidized_copper_pressure_plate");
        MRecipe.normal(RecipeCategory.REDSTONE, coPre, coPre, 1, MRecipe.RCT_RECT_2_1, coBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, exPre, exPre, 1, MRecipe.RCT_RECT_2_1, exBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, wePre, wePre, 1, MRecipe.RCT_RECT_2_1, weBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, oxPre, oxPre, 1, MRecipe.RCT_RECT_2_1, oxBlk);
            //Waxed Pressure Plate
        var wCoPre = modLoc("waxed_copper_pressure_plate");
        var wExPre = modLoc("waxed_exposed_copper_pressure_plate");
        var wWePre = modLoc("waxed_weathered_copper_pressure_plate");
        var wOxPre = modLoc("waxed_oxidized_copper_pressure_plate");
        MRecipe.group(RecipeCategory.REDSTONE, wCoPre, wCoPre, 1, wCoPre.getPath(), MRecipe.RCT_RECT_2_1, wCoBlk);
        MRecipe.group(RecipeCategory.REDSTONE, wExPre, wExPre, 1, wExPre.getPath(), MRecipe.RCT_RECT_2_1, wExBlk);
        MRecipe.group(RecipeCategory.REDSTONE, wWePre, wWePre, 1, wWePre.getPath(), MRecipe.RCT_RECT_2_1, wWeBlk);
        MRecipe.group(RecipeCategory.REDSTONE, wOxPre, wOxPre, 1, wOxPre.getPath(), MRecipe.RCT_RECT_2_1, wOxBlk);
    }

    private static Identifier modLoc(String path) {
        return Identifier.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    private static Identifier vanLoc(String path) {
        return Identifier.withDefaultNamespace(path);
    }
}
