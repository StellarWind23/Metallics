package com.github.stellarwind23.metallics.util;

import com.github.stellarwind23.metallics.init.Metallics;
import net.minecraft.resources.ResourceLocation;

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
public record MLootTable(String lootType, int count, Optional<Integer> max, ResourceLocation[] blocks) {

    public static List<MLootTable> LOOT_TABLES = new ArrayList<>();

    public static final String LTT_SIMPLE   = "simple";
    public static final String LTT_COUNT    = "count";
    public static final String LTT_RANGE    = "range";
    public static final String LTT_SLAB     = "slab";
    public static final String LTT_DOOR     = "door";
    public static final String LTT_CAMPFIRE = "campfire";
    public static final String LTT_ORE      = "ore";
    public static final String LTT_NONE     = "none";
    public static final String LTT_BRUSHING = "brushing";

    public MLootTable {
        LOOT_TABLES.add(this);
    }

    /** The block drops itself. */
    public static MLootTable simple(ResourceLocation block) {
        return new MLootTable(LTT_SIMPLE, 1, Optional.empty(), new ResourceLocation[]{ block });
    }

    /** The block drops {@code drop} instead of itself. */
    public static MLootTable drops(ResourceLocation block, ResourceLocation drop) {
        return new MLootTable(LTT_SIMPLE, 1, Optional.empty(), new ResourceLocation[]{ block, drop });
    }

    public static MLootTable count(int count, ResourceLocation block) {
        return new MLootTable(LTT_COUNT, count, Optional.empty(), new ResourceLocation[]{ block });
    }

    public static MLootTable count(int count, ResourceLocation block, ResourceLocation drop) {
        return new MLootTable(LTT_COUNT, count, Optional.empty(), new ResourceLocation[]{ block, drop });
    }

    public static MLootTable range(int min, int max, ResourceLocation block) {
        return new MLootTable(LTT_RANGE, min, Optional.of(max), new ResourceLocation[]{ block });
    }

    public static MLootTable range(int min, int max, ResourceLocation block, ResourceLocation drop) {
        return new MLootTable(LTT_RANGE, min, Optional.of(max), new ResourceLocation[]{ block, drop });
    }

    /** Silk touch gives {@code block}, otherwise {@code min}..{@code max} of {@code drop}, boosted by fortune. */
    public static MLootTable ore(int min, int max, ResourceLocation block, ResourceLocation drop) {
        return new MLootTable(LTT_ORE, min, Optional.of(max), new ResourceLocation[]{ block, drop });
    }

    public static MLootTable slab(ResourceLocation block) {
        return new MLootTable(LTT_SLAB, 1, Optional.empty(), new ResourceLocation[]{ block });
    }

    public static MLootTable door(ResourceLocation block) {
        return new MLootTable(LTT_DOOR, 1, Optional.empty(), new ResourceLocation[]{ block });
    }

    /** Silk touch gives the campfire, otherwise 2 charcoal. */
    public static MLootTable campfire(ResourceLocation block) {
        return new MLootTable(LTT_CAMPFIRE, 1, Optional.empty(), new ResourceLocation[]{ block });
    }

    public static MLootTable none(ResourceLocation block) {
        return new MLootTable(LTT_NONE, 0, Optional.empty(), new ResourceLocation[]{ block });
    }

    /** The block drops whatever it was before it was brushed. */
    public static MLootTable brushing(ResourceLocation block) {
        return new MLootTable(LTT_BRUSHING, 1, Optional.empty(), new ResourceLocation[]{ block });
    }
}
