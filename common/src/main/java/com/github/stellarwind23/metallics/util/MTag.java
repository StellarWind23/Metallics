package com.github.stellarwind23.metallics.util;

import com.github.stellarwind23.metallics.init.Metallics;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public record MTag<T>(TagKey<T> tagKey, boolean replace, String[] values) {

    public static HashMap<ResourceKey<?>, List<MTag<?>>> TAGS = new HashMap<>();

    public MTag {
        var key = tagKey.registry().registryKey();

        //Ensure list exists
        if(!TAGS.containsKey(key)) TAGS.put(key, new ArrayList<>());

        TAGS.get(key).add(this);
    }

    public static <O> MTag<O> normal(ResourceKey<Registry<O>> resourceKey, String name, String...values) {
        return new MTag<>(TagKey.create(resourceKey, Identifier.fromNamespaceAndPath(Metallics.MOD_ID, name)), false, (String[]) Arrays.stream(values).toArray());
    }

    public static <O> MTag<O> replace(ResourceKey<Registry<O>> resourceKey, String name, String...values) {
        return new MTag<>(TagKey.create(resourceKey, Identifier.fromNamespaceAndPath(Metallics.MOD_ID, name)), true, (String[]) Arrays.stream(values).toArray());
    }

    public static <O> MTag<O> vanilla(ResourceKey<Registry<O>> resourceKey, String name, String...values) {
        return new MTag<>(TagKey.create(resourceKey, Identifier.withDefaultNamespace(name)), false, (String[]) Arrays.stream(values).toArray());
    }
}
