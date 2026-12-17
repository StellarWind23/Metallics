package com.github.stellarwind23.metallics.util;

import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record MRecipe<T extends Item>(MItemSource<T> itemSource, String recipeType, Optional<String> group, String[] items) {

    public static List<MRecipe<?>> RECIPES = new ArrayList<>();

    public MRecipe {
        RECIPES.add(this);
    }

    public static <I extends Item> MRecipe<I> normal(MItemSource.S<I> itemSupplier, String recipeType, String...items) {
        ArrayList<String> l = new ArrayList<>(List.of(items));
        var a = l.toArray(new String[0]);
        return new MRecipe<>(itemSupplier, recipeType, Optional.empty(), a);
    }

    public static <I extends Item> MRecipe<I> withGroup(MItemSource.S<I> itemSupplier, String recipeType, String group, String...items) {
        ArrayList<String> l = new ArrayList<>(List.of(items));
        var a = l.toArray(new String[0]);
        return new MRecipe<>(itemSupplier, recipeType, Optional.of(group), a);
    }

    public static <I extends Item> MRecipe<I> vanillaOverride(MItemSource.I<I> itemSupplier, String recipeType, String...items) {
        ArrayList<String> l = new ArrayList<>(List.of(items));
        var a = l.toArray(new String[0]);
        return new MRecipe<>(itemSupplier, recipeType, Optional.empty(), a);
    }

    public static <I extends Item> MRecipe<I> vanillaOverrideWithGroup(MItemSource.I<I> itemSupplier, String recipeType, String group, String...items) {
        ArrayList<String> l = new ArrayList<>(List.of(items));
        var a = l.toArray(new String[0]);
        return new MRecipe<>(itemSupplier, recipeType, Optional.of(group), a);
    }
}
