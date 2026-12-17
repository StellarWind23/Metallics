package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MItem;
import com.github.stellarwind23.metallics.util.MRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.Identifier;

import java.util.List;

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

            if(id.getPath().startsWith("waxed_")) {
                MRecipe.group(RecipeCategory.BUILDING_BLOCKS, id.withSuffix("from_honeycomb"), id, 1, MRecipe.RCT_SHAPELESS, id.getPath(), id, vanLoc("honeycomb"));
            }
        }
    }

    private static Identifier modLoc(String path) {
        return Identifier.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    private static Identifier vanLoc(String path) {
        return Identifier.withDefaultNamespace(path);
    }
}
