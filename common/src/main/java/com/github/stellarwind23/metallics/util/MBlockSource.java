package com.github.stellarwind23.metallics.util;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public sealed interface MBlockSource<T extends Block> permits MBlockSource.I, MBlockSource.C{

    //Instance
    record I<I extends Block>(I value) implements MBlockSource<I> {}

    //Constructor
    record C<C extends Block>(Function<BlockBehaviour.Properties, C> constructor) implements MBlockSource<C> {}

    default T resolve(BlockBehaviour.Properties feedInProps) {
        return switch(this) {
            case MBlockSource.I<T> i -> i.value();
            case MBlockSource.C<T> c -> c.constructor().apply(feedInProps);
        };
    }
}
