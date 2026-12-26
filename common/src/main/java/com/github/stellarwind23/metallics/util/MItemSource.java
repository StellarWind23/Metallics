package com.github.stellarwind23.metallics.util;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.function.Function;
import java.util.function.Supplier;

public sealed interface MItemSource<T extends Item> permits MItemSource.I, MItemSource.C, MItemSource.S, MItemSource.R {

    T resolve(Item.Properties feedInProps);

    record I<T extends Item>(T instance) implements MItemSource<T> {
        @Override public T resolve(Item.Properties p) { return instance; }
    }
    record C<T extends Item>(Function<Item.Properties, T> constructor) implements MItemSource<T> {
        @Override public T resolve(Item.Properties p) { return constructor.apply(p); }
    }
    record S<T extends Item>(Supplier<T> supplier) implements MItemSource<T> {
        @Override public T resolve(Item.Properties p) { return supplier.get(); }
    }

    @SuppressWarnings("unchecked")
    record R<T extends Item>(ResourceLocation resourceLocation) implements MItemSource<T> {
        @Override public T resolve(Item.Properties p) {
            //? if >=1.21.2 {
            /*return (T) BuiltInRegistries.ITEM.getValue(resourceLocation);
            *///?} else {
            return (T) BuiltInRegistries.ITEM.get(resourceLocation);
            //?}
        }
    }
}
