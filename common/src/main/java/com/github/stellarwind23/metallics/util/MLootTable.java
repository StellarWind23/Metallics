package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * One block loot table, described by:
 * <ul>
 *   <li>{@code lootType}: which generator to use (one of the {@code LTT_*} constants)</li>
 *   <li>{@code count}: the (minimum) count, for generators that use one</li>
 *   <li>{@code max}: the maximum of the range, for generators that use one</li>
 *   <li>{@code blocks}: loose ids that the generator picks by position. {@code blocks[0]} is always the block the table belongs to,
 *       the following ids are generator specific, see the factory methods.</li>
 * </ul>
 * Ids can be mod blocks/items or vanilla ones.
 */
public record MLootTable(String lootType, int count, Optional<Integer> max, Identifier[] blocks) {

    public static List<MLootTable> LOOT_TABLES = new ArrayList<>();

    /** Drops itself, or the item in {@code blocks[1]} if there is one. */
    public static final String LTT_SIMPLE   = "simple";
    /** Drops {@code count} of {@code blocks[1]} (or of itself). */
    public static final String LTT_COUNT    = "count";
    /** Drops {@code count}..{@code max} of {@code blocks[1]} (or of itself). */
    public static final String LTT_RANGE    = "range";
    public static final String LTT_SLAB     = "slab";
    public static final String LTT_DOOR     = "door";
    public static final String LTT_CAMPFIRE = "campfire";
    /** {@code blocks[0]} when mined with silk touch, else {@code count}..{@code max} of {@code blocks[1]} (affected by fortune). */
    public static final String LTT_ORE      = "ore";
    /** An empty table. */
    public static final String LTT_NONE     = "none";

    public MLootTable {
        LOOT_TABLES.add(this);
    }

    /** The block drops itself. */
    public static MLootTable simple(Identifier block) {
        return new MLootTable(LTT_SIMPLE, 1, Optional.empty(), new Identifier[]{ block });
    }

    /** The block drops {@code drop} instead of itself. */
    public static MLootTable drops(Identifier block, Identifier drop) {
        return new MLootTable(LTT_SIMPLE, 1, Optional.empty(), new Identifier[]{ block, drop });
    }

    public static MLootTable count(int count, Identifier block) {
        return new MLootTable(LTT_COUNT, count, Optional.empty(), new Identifier[]{ block });
    }

    public static MLootTable count(int count, Identifier block, Identifier drop) {
        return new MLootTable(LTT_COUNT, count, Optional.empty(), new Identifier[]{ block, drop });
    }

    public static MLootTable range(int min, int max, Identifier block) {
        return new MLootTable(LTT_RANGE, min, Optional.of(max), new Identifier[]{ block });
    }

    public static MLootTable range(int min, int max, Identifier block, Identifier drop) {
        return new MLootTable(LTT_RANGE, min, Optional.of(max), new Identifier[]{ block, drop });
    }

    /** Silk touch gives {@code block}, otherwise {@code min}..{@code max} of {@code drop}, boosted by fortune. */
    public static MLootTable ore(int min, int max, Identifier block, Identifier drop) {
        return new MLootTable(LTT_ORE, min, Optional.of(max), new Identifier[]{ block, drop });
    }

    public static MLootTable slab(Identifier block) {
        return new MLootTable(LTT_SLAB, 1, Optional.empty(), new Identifier[]{ block });
    }

    public static MLootTable door(Identifier block) {
        return new MLootTable(LTT_DOOR, 1, Optional.empty(), new Identifier[]{ block });
    }

    /** Silk touch gives the campfire, otherwise 2 charcoal. */
    public static MLootTable campfire(Identifier block) {
        return new MLootTable(LTT_CAMPFIRE, 1, Optional.empty(), new Identifier[]{ block });
    }

    public static MLootTable none(Identifier block) {
        return new MLootTable(LTT_NONE, 0, Optional.empty(), new Identifier[]{ block });
    }
}
