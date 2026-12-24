package com.github.stellarwind23.metallics.util;

import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;
import java.util.function.Supplier;

public sealed interface MBlockSource<T extends Block> permits MBlockSource.C, MBlockSource.I, MBlockSource.S, MBlockSource.R {

    T resolve(Block.Properties feedInProps);

    record I<T extends Block>(T instance) implements MBlockSource<T> {
        @Override public T resolve(Block.Properties p) { return instance; }
    }
    record C<T extends Block>(Function<Block.Properties, T> constructor) implements MBlockSource<T> {
        @Override public T resolve(Block.Properties p) { return constructor.apply(p); }
    }
    record S<T extends Block>(Supplier<T> supplier) implements MBlockSource<T> {
        @Override public T resolve(Block.Properties p) { return supplier.get(); }
    }
    record R<T extends Block>(RegistrySupplier<T> supplier) implements MBlockSource<T> {
        @Override public T resolve(Block.Properties p) { return supplier.get(); }
    }
}
