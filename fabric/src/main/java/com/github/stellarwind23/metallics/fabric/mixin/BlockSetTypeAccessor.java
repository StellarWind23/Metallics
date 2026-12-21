package com.github.stellarwind23.metallics.fabric.mixin;

import net.minecraft.world.level.block.state.properties.BlockSetType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Set;

@Mixin(BlockSetType.class)
public interface BlockSetTypeAccessor {

    @Accessor("VALUES")
    static Set<BlockSetType> metallics$getTypes() { throw new AssertionError(); }

    @Invoker("register")
    static BlockSetType register(BlockSetType blockSetType) { throw new AssertionError();}
}
