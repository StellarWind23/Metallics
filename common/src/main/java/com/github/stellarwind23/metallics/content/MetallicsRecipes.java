package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MItem;
import com.github.stellarwind23.metallics.util.MRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.Identifier;

public class MetallicsRecipes {

    /**
     * Has to run after the blocks & items are declared. Blocks that need something special are listed first, then every other block
     * of the mod gets the table that fits its model type (slabs, i( doors and campfires have their own), the rest drops itself).
     */
    public static void init() {

        //Automatics
        for(MItem<?> mItem : MItem.MOD_ITEMS.values()) {

            //Grab & ensure id
            if(!MItem.MOD_ITEMS.containsValue(mItem)) return;
            Identifier id = MItem.MOD_ITEMS.inverse().get(mItem);
            assert id != null;

            if(id.getPath().startsWith("waxed_") && id.getNamespace().equals(Metallics.MOD_ID)) {
                MRecipe.group(RecipeCategory.BUILDING_BLOCKS, id.withSuffix("_from_honeycomb"), id, 1, MRecipe.RCT_SHAPELESS, id.getPath(), id.toString(), vanLoc("honeycomb"));
            }
        }

        //Vitralite
        String vit = modLoc("vitralite");
        String vitB = modLoc("vitralite_block");
        MRecipe.normal(RecipeCategory.MISC, i(vitB), i(vitB), 1, MRecipe.RCT_RECT_2_2, vit);

        //Vanilla Soul
        String soTor =   vanLoc("soul_torch");
        String cPmk = vanLoc("carved_pumpkin");
        String sJLnt = modLoc("soul_jack_o_lantern");
        MRecipe.normal(RecipeCategory.DECORATIONS, i(sJLnt), i(sJLnt), 1, MRecipe.RTC_VERT_COMBINE, cPmk, soTor);

        //Copper
        String coNug = vanLoc("copper_nugget");
        String exNug = modLoc("exposed_copper_nugget");
        String weNug = modLoc("weathered_copper_nugget");
        String oxNug = modLoc("oxidized_copper_nugget");
        String coIng = vanLoc("copper_ingot");
        String exIng = modLoc("exposed_copper_ingot");
        String weIng = modLoc("weathered_copper_ingot");
        String oxIng = modLoc("oxidized_copper_ingot");
            //Nuggets
        MRecipe.normal(RecipeCategory.MISC, i(exNug).withSuffix("_from_ingot"), i(exNug), 9, MRecipe.RCT_SHAPELESS, exIng);
        MRecipe.normal(RecipeCategory.MISC, i(weNug).withSuffix("_from_ingot"), i(weNug), 9, MRecipe.RCT_SHAPELESS, weIng);
        MRecipe.normal(RecipeCategory.MISC, i(oxNug).withSuffix("_from_ingot"), i(oxNug), 9, MRecipe.RCT_SHAPELESS, oxIng);
            //Salt
        String coSlt = modLoc("copper_salt");
        MRecipe.normal(RecipeCategory.MISC, i(coSlt), i(coSlt), 3, MRecipe.RCT_SHAPELESS, modLoc("#metallics:copper_nuggets"));
            //Veridian jack o’lantern
        String vJLnt = modLoc("viridian_jack_o_lantern");
        String cTor = vanLoc("copper_torch");
        MRecipe.normal(RecipeCategory.DECORATIONS, i(vJLnt), i(vJLnt), 1, MRecipe.RTC_VERT_COMBINE, cPmk, cTor);
            //Campfire
        String vCam = modLoc("viridian_campfire");
        MRecipe.normal(RecipeCategory.DECORATIONS, i(vCam), i(vCam), 1, MRecipe.RCT_CAMPFIRE, coSlt);
            //Ingots
        MRecipe.normal(RecipeCategory.MISC, i(exIng).withSuffix("_from_nugget"), i(exIng), 1, MRecipe.RCT_RECT_3_3, exNug);
        MRecipe.normal(RecipeCategory.MISC, i(weIng).withSuffix("_from_nugget"), i(weIng), 1, MRecipe.RCT_RECT_3_3, weNug);
        MRecipe.normal(RecipeCategory.MISC, i(oxIng).withSuffix("_from_nugget"), i(oxIng), 1, MRecipe.RCT_RECT_3_3, oxNug);
            //Lantern
        String coLan = modLoc("copper_lantern");
        String exLan = modLoc("exposed_copper_lantern");
        String weLan = modLoc("weathered_copper_lantern");
        String oxLan = modLoc("oxidized_copper_lantern");
        String vaTor = vanLoc("torch");
        MRecipe.normal(RecipeCategory.DECORATIONS, i(coLan), i(coLan), 1, MRecipe.RCT_SURROUND_ADJ, coNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, i(exLan), i(exLan), 1, MRecipe.RCT_SURROUND_ADJ, exNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, i(weLan), i(weLan), 1, MRecipe.RCT_SURROUND_ADJ, weNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, i(oxLan), i(oxLan), 1, MRecipe.RCT_SURROUND_ADJ, oxNug);
            //Soul Lantern
        String coSoLan = modLoc("copper_soul_lantern");
        String exSoLan = modLoc("exposed_copper_soul_lantern");
        String weSoLan = modLoc("weathered_copper_soul_lantern");
        String oxSoLan = modLoc("oxidized_copper_soul_lantern");
        MRecipe.normal(RecipeCategory.DECORATIONS, i(coSoLan), i(coSoLan), 1, MRecipe.RCT_SURROUND_ADJ, coNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, i(exSoLan), i(exSoLan), 1, MRecipe.RCT_SURROUND_ADJ, exNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, i(weSoLan), i(weSoLan), 1, MRecipe.RCT_SURROUND_ADJ, weNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, i(oxSoLan), i(oxSoLan), 1, MRecipe.RCT_SURROUND_ADJ, oxNug);
            //Bars
        String coBar = vanLoc("copper_bars");
        String exBar = vanLoc("exposed_copper_bars");
        String weBar = vanLoc("weathered_copper_bars");
        String oxBar = vanLoc("oxidized_copper_bars");
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(coBar), i(coBar), 2, MRecipe.RCT_RECT_3_2, coNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(exBar), i(exBar), 2, MRecipe.RCT_RECT_3_2, exNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(weBar), i(weBar), 2, MRecipe.RCT_RECT_3_2, weNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(oxBar), i(oxBar), 2, MRecipe.RCT_RECT_3_2, oxNug);
            //Ladder
        String coLad = modLoc("copper_ladder");
        String exLad = modLoc("exposed_copper_ladder");
        String weLad = modLoc("weathered_copper_ladder");
        String oxLad = modLoc("oxidized_copper_ladder");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coLad), i(coLad), 3, MRecipe.RCT_LADDER, coBar);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exLad), i(exLad), 3, MRecipe.RCT_LADDER, exBar);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weLad), i(weLad), 3, MRecipe.RCT_LADDER, weBar);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxLad), i(oxLad), 3, MRecipe.RCT_LADDER, oxBar);
            //Waxed Ladder
        String wCoBar = vanLoc("waxed_copper_bars");
        String wExBar = vanLoc("waxed_exposed_copper_bars");
        String wWeBar = vanLoc("waxed_weathered_copper_bars");
        String wOxBar = vanLoc("waxed_oxidized_copper_bars");
        String wCoLad = modLoc("waxed_copper_ladder");
        String wExLad = modLoc("waxed_exposed_copper_ladder");
        String wWeLad = modLoc("waxed_weathered_copper_ladder");
        String wOxLad = modLoc("waxed_oxidized_copper_ladder");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wCoLad), i(wCoLad), 3, i(wCoLad).getPath(), MRecipe.RCT_LADDER, wCoLad);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wExLad), i(wExLad), 3, i(wExLad).getPath(), MRecipe.RCT_LADDER, wExLad);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wWeLad), i(wWeLad), 3, i(wWeLad).getPath(), MRecipe.RCT_LADDER, wWeLad);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wOxLad), i(wOxLad), 3, i(wOxLad).getPath(), MRecipe.RCT_LADDER, wOxLad);
            //Glass
        String coGla = modLoc("copper_glass");
        String exGla = modLoc("exposed_copper_glass");
        String weGla = modLoc("weathered_copper_glass");
        String oxGla = modLoc("oxidized_copper_glass");
        String wCoGla = modLoc("waxed_copper_glass");
        String wExGla = modLoc("waxed_exposed_copper_glass");
        String wWeGla = modLoc("waxed_weathered_copper_glass");
        String wOxGla = modLoc("waxed_oxidized_copper_glass");
        String gla = vanLoc("glass");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coGla), i(coGla), 2, MRecipe.RCT_SURROUND_ADJ, coNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exGla), i(exGla), 2, MRecipe.RCT_SURROUND_ADJ, exNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weGla), i(weGla), 2, MRecipe.RCT_SURROUND_ADJ, weNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxGla), i(oxGla), 2, MRecipe.RCT_SURROUND_ADJ, oxNug);
            //Glass Pane
        String coGlaPa = modLoc("copper_glass_pane");
        String exGlaPa = modLoc("exposed_copper_glass_pane");
        String weGlaPa = modLoc("weathered_copper_glass_pane");
        String oxGlaPa = modLoc("oxidized_copper_glass_pane");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coGlaPa), i(coGlaPa), 16, MRecipe.RCT_RECT_3_2, coGla);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exGlaPa), i(exGlaPa), 16, MRecipe.RCT_RECT_3_2, exGla);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weGlaPa), i(weGlaPa), 16, MRecipe.RCT_RECT_3_2, weGla);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxGlaPa), i(oxGlaPa), 16, MRecipe.RCT_RECT_3_2, oxGla);
            //Waxed Glass Pane
        String wCoGlaPa = modLoc("waxed_copper_glass_pane");
        String wExGlaPa = modLoc("waxed_exposed_copper_glass_pane");
        String wWeGlaPa = modLoc("waxed_weathered_copper_glass_pane");
        String wOxGlaPa = modLoc("waxed_oxidized_copper_glass_pane");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wCoGlaPa), i(wCoGlaPa), 16, i(wCoGlaPa).getPath(), MRecipe.RCT_RECT_3_2, wCoGla);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wExGlaPa), i(wExGlaPa), 16, i(wExGlaPa).getPath(), MRecipe.RCT_RECT_3_2, wExGla);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wWeGlaPa), i(wWeGlaPa), 16, i(wWeGlaPa).getPath(), MRecipe.RCT_RECT_3_2, wWeGla);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wOxGlaPa), i(wOxGlaPa), 16, i(wOxGlaPa).getPath(), MRecipe.RCT_RECT_3_2, wOxGla);
            //Tinted Glass
        String coTiGla = modLoc("copper_tinted_glass");
        String exTiGla = modLoc("exposed_copper_tinted_glass");
        String weTiGla = modLoc("weathered_copper_tinted_glass");
        String oxTiGla = modLoc("oxidized_copper_tinted_glass");
        String tiGla = vanLoc("tinted_glass");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coTiGla), i(coTiGla), 2, MRecipe.RCT_SURROUND_ADJ, coNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exTiGla), i(exTiGla), 2, MRecipe.RCT_SURROUND_ADJ, exNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weTiGla), i(weTiGla), 2, MRecipe.RCT_SURROUND_ADJ, weNug);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxTiGla), i(oxTiGla), 2, MRecipe.RCT_SURROUND_ADJ, oxNug);
            //Mesh
        String coMsh = modLoc("copper_mesh");
        String exMsh = modLoc("exposed_copper_mesh");
        String weMsh = modLoc("weathered_copper_mesh");
        String oxMsh = modLoc("oxidized_copper_mesh");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coMsh), i(coMsh), 4, MRecipe.RCT_HOLLOW_ADJ, coBar);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exMsh), i(exMsh), 4, MRecipe.RCT_HOLLOW_ADJ, exBar);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weMsh), i(weMsh), 4, MRecipe.RCT_HOLLOW_ADJ, weBar);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxMsh), i(oxMsh), 4, MRecipe.RCT_HOLLOW_ADJ, oxBar);
            //Waxed Mesh
        String wCoMsh = modLoc("waxed_copper_mesh");
        String wExMsh = modLoc("waxed_exposed_copper_mesh");
        String wWeMsh = modLoc("waxed_weathered_copper_mesh");
        String wOxMsh = modLoc("waxed_oxidized_copper_mesh");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wCoMsh), i(wCoMsh), 4, i(wCoMsh).getPath(), MRecipe.RCT_HOLLOW_ADJ, wCoBar);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wExMsh), i(wExMsh), 4, i(wExMsh).getPath(), MRecipe.RCT_HOLLOW_ADJ, wExBar);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wWeMsh), i(wWeMsh), 4, i(wWeMsh).getPath(), MRecipe.RCT_HOLLOW_ADJ, wWeBar);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wOxMsh), i(wOxMsh), 4, i(wOxMsh).getPath(), MRecipe.RCT_HOLLOW_ADJ, wOxBar);
            //Lamp
        String coLmp = modLoc("copper_lamp");
        String exLmp = modLoc("exposed_copper_lamp");
        String weLmp = modLoc("weathered_copper_lamp");
        String oxLmp = modLoc("oxidized_copper_lamp");
        String reLmp = vanLoc("redstone_lamp");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coLmp), i(coLmp), 2, MRecipe.RCT_SURROUND_ADJ, coMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exLmp), i(exLmp), 2, MRecipe.RCT_SURROUND_ADJ, exMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weLmp), i(weLmp), 2, MRecipe.RCT_SURROUND_ADJ, weMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxLmp), i(oxLmp), 2, MRecipe.RCT_SURROUND_ADJ, oxMsh);
            //Waxed Lamp
        String wCoLmp = modLoc("waxed_copper_lamp");
        String wExLmp = modLoc("waxed_exposed_copper_lamp");
        String wWeLmp = modLoc("waxed_weathered_copper_lamp");
        String wOxLmp = modLoc("waxed_oxidized_copper_lamp");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wCoLmp), i(wCoLmp), 4, i(wCoLmp).getPath(), MRecipe.RCT_HOLLOW_ADJ, wCoLmp);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wExLmp), i(wExLmp), 4, i(wExLmp).getPath(), MRecipe.RCT_HOLLOW_ADJ, wExLmp);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wWeLmp), i(wWeLmp), 4, i(wWeLmp).getPath(), MRecipe.RCT_HOLLOW_ADJ, wWeLmp);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wOxLmp), i(wOxLmp), 4, i(wOxLmp).getPath(), MRecipe.RCT_HOLLOW_ADJ, wOxLmp);
            //Mesh Fence
        String coMshF = modLoc("copper_mesh_fence");
        String exMshF = modLoc("exposed_copper_mesh_fence");
        String weMshF = modLoc("weathered_copper_mesh_fence");
        String oxMshF = modLoc("oxidized_copper_mesh_fence");
        String coBlk = vanLoc("copper_block");
        String exBlk = vanLoc("exposed_copper_block");
        String weBlk = vanLoc("weathered_copper_block");
        String oxBlk = vanLoc("oxidized_copper_block");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coMshF), i(coMshF), 4, MRecipe.RCT_MESH_FENCE, coMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exMshF), i(exMshF), 4, MRecipe.RCT_MESH_FENCE, exMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weMshF), i(weMshF), 4, MRecipe.RCT_MESH_FENCE, weMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxMshF), i(oxMshF), 4, MRecipe.RCT_MESH_FENCE, oxMsh);
            //Waxed Mesh Fence
        String wCoMshF = modLoc("copper_mesh_fence");
        String wExMshF = modLoc("exposed_copper_mesh_fence");
        String wWeMshF = modLoc("weathered_copper_mesh_fence");
        String wOxMshF = modLoc("oxidized_copper_mesh_fence");
        String wCoBlk = vanLoc("copper_block");
        String wExBlk = vanLoc("exposed_copper_block");
        String wWeBlk = vanLoc("weathered_copper_block");
        String wOxBlk = vanLoc("oxidized_copper_block");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wCoMshF), i(wCoMshF), 4, i(wCoMshF).getPath(), MRecipe.RCT_MESH_FENCE, wCoBlk, wCoMsh);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wExMshF), i(wExMshF), 4, i(wExMshF).getPath(), MRecipe.RCT_MESH_FENCE, wExBlk, wExMsh);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wWeMshF), i(wWeMshF), 4, i(wWeMshF).getPath(), MRecipe.RCT_MESH_FENCE, wWeBlk, wWeMsh);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wOxMshF), i(wOxMshF), 4, i(wOxMshF).getPath(), MRecipe.RCT_MESH_FENCE, wOxBlk, wOxMsh);
            //Mesh Fence Gate
        String coMshFG = modLoc("copper_mesh_fence_gate");
        String exMshFG = modLoc("exposed_copper_mesh_fence_gate");
        String weMshFG = modLoc("weathered_copper_mesh_fence_gate");
        String oxMshFG = modLoc("oxidized_copper_mesh_fence_gate");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coMshFG), i(coMshFG), 4, MRecipe.RCT_MESH_FENCE, coBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exMshFG), i(exMshFG), 4, MRecipe.RCT_MESH_FENCE, exBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weMshFG), i(weMshFG), 4, MRecipe.RCT_MESH_FENCE, weBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxMshFG), i(oxMshFG), 4, MRecipe.RCT_MESH_FENCE, oxBlk);
            //Waxed Mesh Fence Gate
        String wCoMshFG = modLoc("waxed_copper_mesh_fence_gate");
        String wExMshFG = modLoc("waxed_exposed_copper_mesh_fence_gate");
        String wWeMshFG = modLoc("waxed_weathered_copper_mesh_fence_gate");
        String wOxMshFG = modLoc("waxed_oxidized_copper_mesh_fence_gate");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wCoMshFG), i(wCoMshFG), 4, i(wCoMshFG).getPath(), MRecipe.RCT_MESH_FENCE, wCoMsh, wCoBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wExMshFG), i(wExMshFG), 4, i(wExMshFG).getPath(), MRecipe.RCT_MESH_FENCE, wExMsh, wExBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wWeMshFG), i(wWeMshFG), 4, i(wWeMshFG).getPath(), MRecipe.RCT_MESH_FENCE, wWeMsh, wWeBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wOxMshFG), i(wOxMshFG), 4, i(wOxMshFG).getPath(), MRecipe.RCT_MESH_FENCE, wOxMsh, wOxBlk);
            //Door
        String coDor = vanLoc("copper_door");
        String exDor = vanLoc("exposed_copper_door");
        String weDor = vanLoc("weathered_copper_door");
        String oxDor = vanLoc("oxidized_copper_door");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coDor), i(coDor), 3, MRecipe.RCT_RECT_2_3, coIng);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exDor), i(exDor), 3, MRecipe.RCT_RECT_2_3, exIng);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weDor), i(weDor), 3, MRecipe.RCT_RECT_2_3, weIng);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxDor), i(oxDor), 3, MRecipe.RCT_RECT_2_3, oxIng);
            //Mesh Door
        String coMshD = modLoc("copper_mesh_door");
        String exMshD = modLoc("exposed_copper_mesh_door");
        String weMshD = modLoc("weathered_copper_mesh_door");
        String oxMshD = modLoc("oxidized_copper_mesh_door");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coMshD), i(coMshD), 3, MRecipe.RTC_MESH_DOOR, coMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exMshD), i(exMshD), 3, MRecipe.RTC_MESH_DOOR, exMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weMshD), i(weMshD), 3, MRecipe.RTC_MESH_DOOR, weMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxMshD), i(oxMshD), 3, MRecipe.RTC_MESH_DOOR, oxMsh);
            //Chain
        String coChn = vanLoc("copper_chain");
        String exChn = vanLoc("exposed_copper_chain");
        String weChn = vanLoc("weathered_copper_chain");
        String oxChn = vanLoc("oxidized_copper_chain");
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(coChn), i(coChn), 2, MRecipe.RCT_LINE_VERT, coNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(exChn), i(exChn), 2, MRecipe.RCT_LINE_VERT, exNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(weChn), i(weChn), 2, MRecipe.RCT_LINE_VERT, weNug);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(oxChn), i(oxChn), 2, MRecipe.RCT_LINE_VERT, oxNug);
            //Grate
        String coGrt = vanLoc("copper_grate");
        String exGrt = vanLoc("exposed_copper_grate");
        String weGrt = vanLoc("weathered_copper_grate");
        String oxGrt = vanLoc("oxidized_copper_grate");
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(coGrt), i(coGrt), 2,MRecipe.RCT_HOLLOW_ADJ, coMsh);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(exGrt), i(exGrt), 2,MRecipe.RCT_HOLLOW_ADJ, exMsh);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(weGrt), i(weGrt), 2,MRecipe.RCT_HOLLOW_ADJ, weMsh);
        MRecipe.vanillaOverride(RecipeCategory.BUILDING_BLOCKS, i(oxGrt), i(oxGrt), 2,MRecipe.RCT_HOLLOW_ADJ, oxMsh);
            //Waxed Grate
        String wCoGrt = vanLoc("waxed_copper_grate");
        String wExGrt = vanLoc("waxed_exposed_copper_grate");
        String wWeGrt = vanLoc("waxed_weathered_copper_grate");
        String wOxGrt = vanLoc("waxed_oxidized_copper_grate");
        MRecipe.vanillaOverrideWithGroup(RecipeCategory.BUILDING_BLOCKS, i(wCoGrt), i(wCoGrt), 2, i(wCoGrt).getPath(), MRecipe.RCT_HOLLOW_ADJ, wCoMsh);
        MRecipe.vanillaOverrideWithGroup(RecipeCategory.BUILDING_BLOCKS, i(wExGrt), i(wExGrt), 2, i(wExGrt).getPath(), MRecipe.RCT_HOLLOW_ADJ, wExMsh);
        MRecipe.vanillaOverrideWithGroup(RecipeCategory.BUILDING_BLOCKS, i(wWeGrt), i(wWeGrt), 2, i(wWeGrt).getPath(), MRecipe.RCT_HOLLOW_ADJ, wWeMsh);
        MRecipe.vanillaOverrideWithGroup(RecipeCategory.BUILDING_BLOCKS, i(wOxGrt), i(wOxGrt), 2, i(wOxGrt).getPath(), MRecipe.RCT_HOLLOW_ADJ, wOxMsh);
            //Mesh Trapdoor
        String coMshT = modLoc("copper_mesh_trapdoor");
        String exMshT = modLoc("exposed_copper_mesh_trapdoor");
        String weMshT = modLoc("weathered_copper_mesh_trapdoor");
        String oxMshT = modLoc("oxidized_copper_mesh_trapdoor");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coMshT), i(coMshT), 2, MRecipe.RTC_MESH_TRAPDOOR, coMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exMshT), i(exMshT), 2, MRecipe.RTC_MESH_TRAPDOOR, exMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weMshT), i(weMshT), 2, MRecipe.RTC_MESH_TRAPDOOR, weMsh);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxMshT), i(oxMshT), 2, MRecipe.RTC_MESH_TRAPDOOR, oxMsh);
            //Slab
        String coSlb = modLoc("copper_slab");
        String exSlb = modLoc("exposed_copper_slab");
        String weSlb = modLoc("weathered_copper_slab");
        String oxSlb = modLoc("oxidized_copper_slab");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coSlb), i(coSlb), 6, MRecipe.RCT_LINE_HOR, coBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exSlb), i(exSlb), 6, MRecipe.RCT_LINE_HOR, exBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weSlb), i(weSlb), 6, MRecipe.RCT_LINE_HOR, weBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxSlb), i(oxSlb), 6, MRecipe.RCT_LINE_HOR, oxBlk);
            //Waxed Slab
        String wCoSlb = modLoc("waxed_copper_slab");
        String wExSlb = modLoc("waxed_exposed_copper_slab");
        String wWeSlb = modLoc("waxed_weathered_copper_slab");
        String wOxSlb = modLoc("waxed_oxidized_copper_slab");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wCoSlb), i(wCoSlb), 6, i(wCoSlb).getPath(), MRecipe.RCT_LINE_HOR, wCoSlb);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wExSlb), i(wExSlb), 6, i(wExSlb).getPath(), MRecipe.RCT_LINE_HOR, wExSlb);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wWeSlb), i(wWeSlb), 6, i(wWeSlb).getPath(), MRecipe.RCT_LINE_HOR, wWeSlb);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wOxSlb), i(wOxSlb), 6, i(wOxSlb).getPath(), MRecipe.RCT_LINE_HOR, wOxSlb);
            //Brushed Slab
        String coBshBlk = modLoc("brushed_copper_block");
        String exBshBlk = modLoc("oxidized_brushed_copper_block");
        String weBshBlk = modLoc("weathered_brushed_copper_block");
        String oxBshBlk = modLoc("oxidized_brushed_copper_block");
        String coBshSlb = modLoc("brushed_copper_slab");
        String exBshSlb = modLoc("oxidized_brushed_copper_slab");
        String weBshSlb = modLoc("weathered_brushed_copper_slab");
        String oxBshSlb = modLoc("oxidized_brushed_copper_slab");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(coBshSlb), i(coBshSlb), 6, MRecipe.RCT_LINE_HOR, coBshBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(exBshSlb), i(exBshSlb), 6, MRecipe.RCT_LINE_HOR, exBshBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(weBshSlb), i(weBshSlb), 6, MRecipe.RCT_LINE_HOR, weBshBlk);
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(oxBshSlb), i(oxBshSlb), 6, MRecipe.RCT_LINE_HOR, oxBshBlk);
            //Waxed Brushed Slab
        String wCoBshBlk = modLoc("waxed_brushed_copper_block");
        String wExBshBlk = modLoc("waxed_oxidized_brushed_copper_block");
        String wWeBshBlk = modLoc("waxed_weathered_brushed_copper_block");
        String wOxBshBlk = modLoc("waxed_oxidized_brushed_copper_block");
        String wCoBshSlb = modLoc("waxed_brushed_copper_slab");
        String wExBshSlb = modLoc("waxed_oxidized_brushed_copper_slab");
        String wWeBshSlb = modLoc("waxed_weathered_brushed_copper_slab");
        String wOxBshSlb = modLoc("waxed_oxidized_brushed_copper_slab");
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wCoBshSlb), i(wCoBshSlb), 6, i(wCoBshSlb).getPath(), MRecipe.RCT_LINE_HOR, wCoBshBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wExBshSlb), i(wExBshSlb), 6, i(wExBshSlb).getPath(), MRecipe.RCT_LINE_HOR, wExBshBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wWeBshSlb), i(wWeBshSlb), 6, i(wWeBshSlb).getPath(), MRecipe.RCT_LINE_HOR, wWeBshBlk);
        MRecipe.group(RecipeCategory.BUILDING_BLOCKS, i(wOxBshSlb), i(wOxBshSlb), 6, i(wOxBshSlb).getPath(), MRecipe.RCT_LINE_HOR, wOxBshBlk);
            //Button
        String coBut = modLoc("copper_button");
        String exBut = modLoc("exposed_copper_button");
        String weBut = modLoc("weathered_copper_button");
        String oxBut = modLoc("oxidized_copper_button");
        MRecipe.normal(RecipeCategory.REDSTONE, i(coBut), i(coBut), 1, MRecipe.RCT_SHAPELESS, coBshBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, i(exBut), i(exBut), 1, MRecipe.RCT_SHAPELESS, exBshBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, i(weBut), i(weBut), 1, MRecipe.RCT_SHAPELESS, weBshBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, i(oxBut), i(oxBut), 1, MRecipe.RCT_SHAPELESS, oxBshBlk);
            //Waxed Button
        String wCoBut = modLoc("waxed_copper_button");
        String wExBut = modLoc("waxed_exposed_copper_button");
        String wWeBut = modLoc("waxed_weathered_copper_button");
        String wOxBut = modLoc("waxed_oxidized_copper_button");
        MRecipe.group(RecipeCategory.REDSTONE, i(wCoBut), i(wCoBut), 1, i(wCoBut).getPath(), MRecipe.RCT_SHAPELESS, wCoBut);
        MRecipe.group(RecipeCategory.REDSTONE, i(wExBut), i(wExBut), 1, i(wExBut).getPath(), MRecipe.RCT_SHAPELESS, wExBut);
        MRecipe.group(RecipeCategory.REDSTONE, i(wWeBut), i(wWeBut), 1, i(wWeBut).getPath(), MRecipe.RCT_SHAPELESS, wWeBut);
        MRecipe.group(RecipeCategory.REDSTONE, i(wOxBut), i(wOxBut), 1, i(wOxBut).getPath(), MRecipe.RCT_SHAPELESS, wOxBut);
            //Pressure Plate
        String coPre = modLoc("copper_pressure_plate");
        String exPre = modLoc("exposed_copper_pressure_plate");
        String wePre = modLoc("weathered_copper_pressure_plate");
        String oxPre = modLoc("oxidized_copper_pressure_plate");
        MRecipe.normal(RecipeCategory.REDSTONE, i(coPre), i(coPre), 1, MRecipe.RCT_RECT_2_1, coBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, i(exPre), i(exPre), 1, MRecipe.RCT_RECT_2_1, exBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, i(wePre), i(wePre), 1, MRecipe.RCT_RECT_2_1, weBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, i(oxPre), i(oxPre), 1, MRecipe.RCT_RECT_2_1, oxBlk);
            //Waxed Pressure Plate
        String wCoPre = modLoc("waxed_copper_pressure_plate");
        String wExPre = modLoc("waxed_exposed_copper_pressure_plate");
        String wWePre = modLoc("waxed_weathered_copper_pressure_plate");
        String wOxPre = modLoc("waxed_oxidized_copper_pressure_plate");
        MRecipe.group(RecipeCategory.REDSTONE, i(wCoPre), i(wCoPre), 1, i(wCoPre).getPath(), MRecipe.RCT_RECT_2_1, wCoBlk);
        MRecipe.group(RecipeCategory.REDSTONE, i(wExPre), i(wExPre), 1, i(wExPre).getPath(), MRecipe.RCT_RECT_2_1, wExBlk);
        MRecipe.group(RecipeCategory.REDSTONE, i(wWePre), i(wWePre), 1, i(wWePre).getPath(), MRecipe.RCT_RECT_2_1, wWeBlk);
        MRecipe.group(RecipeCategory.REDSTONE, i(wOxPre), i(wOxPre), 1, i(wOxPre).getPath(), MRecipe.RCT_RECT_2_1, wOxBlk);

        //Iron
        String irNug = vanLoc("iron_nugget");
        String irSlt = modLoc("iron_salt");
        String feTor = modLoc("ferrous_torch");
        MRecipe.normal(RecipeCategory.MISC, i(irSlt), i(irSlt), 3, MRecipe.RCT_SHAPELESS, irNug);
        MRecipe.normal(RecipeCategory.DECORATIONS, i(feTor), i(feTor), 4, MRecipe.RCT_COL_TORCH, irSlt);
        String feCam = modLoc("ferrous_campfire");
        MRecipe.normal(RecipeCategory.DECORATIONS, i(feCam), i(feCam), 1, MRecipe.RCT_CAMPFIRE, irSlt);
        String feJLnt = modLoc("ferrous_jack_o_lantern");
        MRecipe.normal(RecipeCategory.DECORATIONS, i(feJLnt), i(feJLnt), 1, MRecipe.RTC_VERT_COMBINE, cPmk,feTor);
        String feLnt = modLoc("ferrous_lantern");
        MRecipe.normal(RecipeCategory.DECORATIONS, i(feLnt), i(feLnt), 1, MRecipe.RCT_SURROUND_ADJ, irNug);
            
        String irBar = vanLoc("iron_bars");
        String irLad = modLoc("iron_ladder");
        MRecipe.normal(RecipeCategory.DECORATIONS, i(irLad), i(irLad), 3, MRecipe.RCT_LADDER, irBar);
        String irMsh = modLoc("iron_mesh");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(irMsh), i(irMsh), 4, MRecipe.RCT_HOLLOW_ADJ, irBar);
        String irGrt = modLoc("iron_grate");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(irGrt), i(irGrt), 2, MRecipe.RCT_HOLLOW_ADJ, irMsh);
        String irIng = vanLoc("iron_ingot");
        String irBlk = modLoc("iron_plated_block");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(irBlk), i(irBar), 4, MRecipe.RCT_SHAPELESS, irIng, vanLoc("#stone_crafting_materials"), vanLoc("#stone_crafting_materials"), vanLoc("#stone_crafting_materials"), vanLoc("#stone_crafting_materials"));
        String irSlb = modLoc("iron_plated_slab");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(irSlb), i(irSlb), 6, MRecipe.RCT_LINE_HOR, irBlk);
        String cIrBlk = modLoc("cut_iron_block");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(cIrBlk), i(cIrBlk), 4, MRecipe.RCT_RECT_2_2, irBlk);
        String cIrSlb = modLoc("cut_iron_slab");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(cIrSlb), i(cIrSlb), 6, MRecipe.RCT_LINE_HOR, cIrBlk);
        String cIrStr = modLoc("cut_iron_stairs");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(cIrStr), i(cIrStr), 4, MRecipe.RCT_STAIRS, cIrBlk);
        String chIrBlk = modLoc("chiseled_iron_block");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(chIrBlk), i(chIrBlk),2, MRecipe.RCT_RECT_1_2, cIrSlb);

        String irMshF = modLoc("iron_mesh_fence");
        String irMshFG = modLoc("iron_mesh_fence_gate");
        String irMshD = modLoc("iron_mesh_door");
        String irMshT = modLoc("iron_mesh_trapdoor");
        MRecipe.normal(RecipeCategory.REDSTONE, i(irMshF), i(irMshF), 4, MRecipe.RCT_MESH_FENCE, irBlk, irMsh);
        MRecipe.normal(RecipeCategory.REDSTONE, i(irMshFG), i(irMshFG), 4, MRecipe.RCT_MESH_FENCE, irMsh, irBlk);
        MRecipe.normal(RecipeCategory.REDSTONE, i(irMshD), i(irMshD), 3, MRecipe.RTC_MESH_DOOR, irBlk, irMsh);
        MRecipe.normal(RecipeCategory.REDSTONE, i(irMshT), i(irMshT), 2, MRecipe.RTC_MESH_TRAPDOOR, irBlk, irMsh);

        String irLmp = modLoc("iron_lamp");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(irLmp), i(irLmp), 2, MRecipe.RCT_SURROUND_ADJ, reLmp, irMsh);
        String bIrBlk = modLoc("brushed_iron_block");
        String irBut = modLoc("iron_button");
        MRecipe.normal(RecipeCategory.REDSTONE, i(irBut), i(irBut), 1, MRecipe.RCT_SHAPELESS, bIrBlk);
        String bIrSlb = modLoc("brushed_iron_slab");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(bIrSlb), i(bIrSlb), 6, MRecipe.RCT_LINE_HOR, bIrSlb);
        String irPre = modLoc("iron_pressure_plate");
        MRecipe.normal(RecipeCategory.REDSTONE, i(irPre), i(irPre), 1, MRecipe.RCT_RECT_2_1, irBlk);
        String irGls = modLoc("iron_glass");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(irGls), i(irGls), 2, MRecipe.RCT_SURROUND_ADJ, gla, irNug);
        String tIrGls = modLoc("iron_tinted_glass");
        MRecipe.normal(RecipeCategory.BUILDING_BLOCKS, i(tIrGls), i(tIrGls), 2, MRecipe.RCT_SURROUND_ADJ, tiGla, irNug);

        StringBuilder s = new StringBuilder();
        s.append("GENERATED RECIPES:\n");
        for(MRecipe r : MRecipe.RECIPES) {
            s.append(r.id().getNamespace()).append("/data/recipe/").append(r.id().getPath()).append("\n");
        }
        s.append("GENERATED RECIPES:\n");
        Metallics.LOGGER.warn(s.toString());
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
