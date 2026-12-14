package com.github.stellarwind23.metallics.util;

import net.minecraft.world.item.Item;

import java.util.function.Function;

public sealed interface MItemSource<T extends Item> permits MItemSource.I, MItemSource.C{

    record I<I extends Item>(I value) implements MItemSource<I> {}

    record C<C extends Item>(Function<Item.Properties, C> constructor) implements MItemSource<C> {}

    default T resolve(Item.Properties feedInProps) {
        return switch(this) {
            case MItemSource.I<T> i -> i.value();
            case MItemSource.C<T> c -> c.constructor().apply(feedInProps);
        };
    }
}
