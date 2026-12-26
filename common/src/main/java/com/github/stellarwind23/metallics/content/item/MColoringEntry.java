package com.github.stellarwind23.metallics.content.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;

public record MColoringEntry(Item salt, Block campfireBlock, Block torchBlock, Block wallTorchBlock) {

    static final HashMap<Item, MColoringEntry> COLORING_MAP = new HashMap<>();

    public MColoringEntry {
        COLORING_MAP.put(salt, this); // the parameter: fields aren't assigned yet in here
    }

    /** @return the entry for this salt, or null if the stack isn't a coloring item */
    public static @Nullable MColoringEntry get(ItemStack stack) {
        return COLORING_MAP.get(stack.getItem());
    }
}
