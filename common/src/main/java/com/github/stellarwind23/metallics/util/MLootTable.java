package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record MLootTable(String lootType, int count, Optional<Integer> max, Identifier[] blocks) {

    public static List<MLootTable> LOOT_TABLES = new ArrayList<>();

    public static final String LTT_SIMPLE   = "simple";
    public static final String LTT_COUNT    =  "count";
    public static final String LTT_RANGE    =  "range";
    public static final String LTT_SLAB     =  "slab";
    public static final String LTT_DOOR     =  "door";
    public static final String LTT_CAMPFIRE =  "campfire";
    public static final String LTT_ORE      =  "ore";

    public MLootTable {
        LOOT_TABLES.add(this);
    }

    public static MLootTable simple(Identifier block) {
        return new MLootTable(LTT_SIMPLE, 1, Optional.empty(), new Identifier[]{ block });
    }

    public static MLootTable count(int count, Identifier block) {
        return new MLootTable(LTT_COUNT, count, Optional.empty(), new Identifier[]{ block });
    }

    public static MLootTable range(int min, int max, Identifier block) {
        return new MLootTable(LTT_RANGE, min, Optional.of(max),  new Identifier[]{ block });
    }

    public static MLootTable ore(int min, int max, Identifier drop, Identifier silkTouch) {
        return new MLootTable(LTT_RANGE, min, Optional.of(max),  new Identifier[]{ drop, silkTouch });
    }

    public static MLootTable slab(Identifier block) {
        return new MLootTable(LTT_SLAB, 1, Optional.empty(), new Identifier[]{ block });
    }

    public static MLootTable door(Identifier block) {
        return new MLootTable(LTT_DOOR, 1, Optional.empty(), new Identifier[]{ block });
    }
}
