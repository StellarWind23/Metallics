package com.github.stellarwind23.metallics.util;

import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public record MRecipe(RecipeCategory category, Identifier id, Identifier result, int count, String recipeType, Optional<String> group, String[] items) {

    public static List<MRecipe> RECIPES = new ArrayList<>();

    public static final String RCT_SHAPELESS =      "shapeless";
    public static final String RCT_SURROUND_FULL =  "surround_full";
    public static final String RCT_SURROUND_ADJ =   "surround_adjacent";
    public static final String RCT_LINE_VERT =      "line_vertical";
    public static final String RCT_LINE_HOR =       "line_horizontal";
    public static final String RCT_HOLLOW_FULL =    "hollow_full";
    public static final String RCT_HOLLOW_ADJ =     "hollow_adjacent";
    public static final String RCT_RECT_2_2 =       "rectangle_2_2";
    public static final String RCT_RECT_2_1 =       "rectangle_2_1";
    public static final String RCT_RECT_3_3 =       "rectangle_3_3";
    public static final String RCT_RECT_3_2 =       "rectangle_3_2";
    public static final String RCT_RECT_2_3 =       "rectangle_2_3";
    public static final String RTC_VERT_COMBINE =   "vertical_combine";
    public static final String RCT_MESH_FENCE =     "mesh_fence";
    public static final String RTC_MESH_DOOR =      "mesh_door";
    public static final String RTC_MESH_TRAPDOOR =  "mesh_trapdoor";
    public static final String RCT_STAIRS =         "stairs";
    public static final String RCT_LADDER =         "ladder";
    public static final String RCT_CAMPFIRE =       "campfire";
    public static final String RCT_COL_TORCH =      "colored_torch";

    public MRecipe {
        RECIPES.add(this);
    }

    public static MRecipe normal(RecipeCategory category, Identifier id, Identifier result, int count, String recipeType, Identifier...items) {
        ArrayList<String> l = new ArrayList<>();
        for(Identifier i : items) l.add(i.toString());
        var a = l.toArray(new String[0]);
        return new MRecipe(category, id, result, count, recipeType, Optional.empty(), a);
    }

    public static MRecipe group(RecipeCategory category, Identifier id, Identifier result, int count, String recipeType, String group, Identifier...items) {
        ArrayList<String> l = new ArrayList<>();
        for(Identifier i : items) l.add(i.toString());
        var a = l.toArray(new String[0]);
        return new MRecipe(category, id, result, count, recipeType, Optional.of(group), a);
    }

    public static MRecipe vanillaOverride(RecipeCategory category, Identifier id, Identifier result, int count, String recipeType, Identifier...items) {
        ArrayList<String> l = new ArrayList<>();
        for(Identifier i : items) l.add(i.toString());
        var a = l.toArray(new String[0]);
        return new MRecipe(category, Identifier.withDefaultNamespace(id.getPath()), result, count, recipeType, Optional.empty(), a);
    }

    public static MRecipe vanillaOverrideWithGroup(RecipeCategory category, Identifier id, Identifier result, int count, String recipeType, String group, Identifier...items) {
        ArrayList<String> l = new ArrayList<>();
        for(Identifier i : items) l.add(i.toString());
        var a = l.toArray(new String[0]);
        return new MRecipe(category, id, result, count, recipeType, Optional.of(group), a);
    }
}
