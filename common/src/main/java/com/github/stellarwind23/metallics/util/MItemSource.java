package com.github.stellarwind23.metallics.util;

import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public sealed interface MItemSource<T extends Item> permits MItemSource.I, MItemSource.C, MItemSource.S {

    //Instance
    record I<I extends Item>(I instance) implements MItemSource<I> {}

    //Constructor
    record C<C extends Item>(Function<Item.Properties, C> constructor) implements MItemSource<C> {}

    //Registry Supplier
    record S<S extends Item>(RegistrySupplier<S> supplier) implements MItemSource<S> {}

    default T resolve(Item.Properties feedInProps) {
        return switch(this) {
            case MItemSource.I<T> i -> i.instance();
            case MItemSource.C<T> c -> c.constructor().apply(feedInProps);
            case MItemSource.S<T> s -> s.supplier().get();
        };
    }
}
