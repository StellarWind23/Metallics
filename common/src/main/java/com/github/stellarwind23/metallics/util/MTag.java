package com.github.stellarwind23.metallics.util;

import com.github.stellarwind23.metallics.init.forge.fabric.Metallics;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public record MTag<T>(TagKey<T> tagKey, String[] values) {

    public static HashMap<ResourceKey<?>, List<MTag<?>>> TAGS = new HashMap<>();

    public MTag {
        // keyed by the registry the tag belongs to (minecraft:block, minecraft:item, ...)
        var key = tagKey.registry();

        //Ensure list exists
        if(!TAGS.containsKey(key)) TAGS.put(key, new ArrayList<>());

        TAGS.get(key).add(this);
    }

    public static <O> MTag<O> normal(ResourceKey<Registry<O>> resourceKey, String name, String...values) {
        ArrayList<String> l = new ArrayList<>(List.of(values));
        var a = l.toArray(new String[0]);
        return new MTag<>(TagKey.create(resourceKey, new ResourceLocation(Metallics.MOD_ID, name)), a);
    }

    public static <O> MTag<O> vanilla(ResourceKey<Registry<O>> resourceKey, String name, String...values) {
        ArrayList<String> l = new ArrayList<>(List.of(values));
        var a = l.toArray(new String[0]);
        return new MTag<>(TagKey.create(resourceKey, new ResourceLocation("minecraft", name)), a);
    }

    public static <O> MTag<O> common(ResourceKey<Registry<O>> resourceKey, String name, String...values) {
        ArrayList<String> l = new ArrayList<>(List.of(values));
        var a = l.toArray(new String[0]);
        return new MTag<>(TagKey.create(resourceKey, new ResourceLocation("c", name)), a);
    }

    public static <O> MTag<O> forge(ResourceKey<Registry<O>> resourceKey, String name, String...values) {
        ArrayList<String> l = new ArrayList<>(List.of(values));
        var a = l.toArray(new String[0]);
        return new MTag<>(TagKey.create(resourceKey, new ResourceLocation("forge", name)), a);
    }
}
