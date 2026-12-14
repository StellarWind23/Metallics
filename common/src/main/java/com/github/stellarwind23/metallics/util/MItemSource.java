package com.github.stellarwind23.metallics.util;

import net.minecraft.world.item.Item;

import java.util.function.Function;

public sealed interface MItemSource<T extends Item> permits MItemSource.I, MItemSource.C{

    //Instance
    record I<I extends Item>(I instance) implements MItemSource<I> {}

    //Constructor
    record C<C extends Item>(Function<Item.Properties, C> constructor) implements MItemSource<C> {}

    default T resolve(Item.Properties feedInProps) {
        return switch(this) {
            case MItemSource.I<T> i -> i.instance();
            case MItemSource.C<T> c -> c.constructor().apply(feedInProps);
        };
    }
}
