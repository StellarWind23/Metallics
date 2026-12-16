package com.github.stellarwind23.metallics.util;

import com.github.stellarwind23.metallics.init.Metallics;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public record MTag<T>(TagKey<T> tagKey, boolean replace, String[] values) {

    public static List<MTag<?>> TAGS = new ArrayList<>();

    public static <O> MTag<O> normal(ResourceKey<Registry<O>> resourceKey, String name, String...values) {
        return new MTag<>(TagKey.create(resourceKey, Identifier.fromNamespaceAndPath(Metallics.MOD_ID, name)), false, (String[]) Arrays.stream(values).toArray());
    }

    public static <O> MTag<O> replace(ResourceKey<Registry<O>> resourceKey, String name, String...values) {
        return new MTag<>(TagKey.create(resourceKey, Identifier.fromNamespaceAndPath(Metallics.MOD_ID, name)), true, (String[]) Arrays.stream(values).toArray());
    }
}
