package com.github.stellarwind23.metallics.content.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.HashMap;

public record MColoringEntry(Item salt, Block campfireBlock, Block torchBlock, Block wallTorchBlock) {

    static final HashMap<Item, MColoringEntry> COLORING_MAP = new HashMap<>();

    public MColoringEntry {
        COLORING_MAP.put(this.salt(), this);
    }
}
