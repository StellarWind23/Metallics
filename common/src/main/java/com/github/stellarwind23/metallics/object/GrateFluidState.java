package com.github.stellarwind23.metallics.object;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * The fluid inside a grate, as a block state property.
 *
 * <p>A block only knows its fluid through {@link net.minecraft.world.level.block.state.BlockState#getFluidState()}, which gets nothing but the
 * state itself. So the fluid (kind, level, falling) has to be stored in the state. Only water and lava are supported.
 * A flowing fluid is level 1-7, or falling (level 8 and falling), which are the only flowing states the fluid code creates.
 */
public enum GrateFluidState implements StringRepresentable {
    NONE("none", Kind.NONE, 0, false, false),

    WATER_SOURCE("water_source", Kind.WATER, 8, false, true),
    WATER_FALLING("water_falling", Kind.WATER, 8, true, false),
    WATER_7("water_7", Kind.WATER, 7, false, false),
    WATER_6("water_6", Kind.WATER, 6, false, false),
    WATER_5("water_5", Kind.WATER, 5, false, false),
    WATER_4("water_4", Kind.WATER, 4, false, false),
    WATER_3("water_3", Kind.WATER, 3, false, false),
    WATER_2("water_2", Kind.WATER, 2, false, false),
    WATER_1("water_1", Kind.WATER, 1, false, false),

    LAVA_SOURCE("lava_source", Kind.LAVA, 8, false, true),
    LAVA_FALLING("lava_falling", Kind.LAVA, 8, true, false),
    LAVA_7("lava_7", Kind.LAVA, 7, false, false),
    LAVA_6("lava_6", Kind.LAVA, 6, false, false),
    LAVA_5("lava_5", Kind.LAVA, 5, false, false),
    LAVA_4("lava_4", Kind.LAVA, 4, false, false),
    LAVA_3("lava_3", Kind.LAVA, 3, false, false),
    LAVA_2("lava_2", Kind.LAVA, 2, false, false),
    LAVA_1("lava_1", Kind.LAVA, 1, false, false);

    public enum Kind { NONE, WATER, LAVA }

    private final String name;
    private final Kind kind;
    private final int amount;
    private final boolean falling;
    private final boolean source;

    GrateFluidState(String name, Kind kind, int amount, boolean falling, boolean source) {
        this.name = name;
        this.kind = kind;
        this.amount = amount;
        this.falling = falling;
        this.source = source;
    }

    @Override
    public @NonNull String getSerializedName() {
        return name;
    }

    public boolean isEmpty() {
        return kind == Kind.NONE;
    }

    public boolean isSource() {
        return source;
    }

    /** The fluid this state holds, {@link Fluids#EMPTY} for {@link #NONE}. Always the source variant of the fluid. */
    public Fluid fluid() {
        return switch (kind) {
            case NONE -> Fluids.EMPTY;
            case WATER -> Fluids.WATER;
            case LAVA -> Fluids.LAVA;
        };
    }

    public FluidState toFluidState() {
        if (kind == Kind.NONE) return Fluids.EMPTY.defaultFluidState();

        FlowingFluid fluid = (FlowingFluid) fluid();
        return source ? fluid.getSource(false) : fluid.getFlowing(amount, falling);
    }

    /** @return the matching state, {@link #NONE} for an empty fluid, or null when the fluid isn't water or lava. */
    public static @Nullable GrateFluidState from(FluidState fluidState) {
        if (fluidState.isEmpty()) return NONE;

        Kind kind;
        if (fluidState.getType().isSame(Fluids.WATER)) kind = Kind.WATER;
        else if (fluidState.getType().isSame(Fluids.LAVA)) kind = Kind.LAVA;
        else return null;

        boolean source = fluidState.isSource();
        boolean falling = !source && fluidState.getValue(FlowingFluid.FALLING);
        int amount = source || falling ? 8 : Math.max(1, Math.min(7, fluidState.getAmount()));

        for (GrateFluidState state : values()) {
            if (state.kind == kind && state.source == source && state.falling == falling && state.amount == amount) return state;
        }
        return null;
    }

    public static boolean supports(Fluid fluid) {
        return fluid.isSame(Fluids.WATER) || fluid.isSame(Fluids.LAVA);
    }
}
