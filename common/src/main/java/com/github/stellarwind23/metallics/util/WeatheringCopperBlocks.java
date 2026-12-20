package com.github.stellarwind23.metallics.util;

import com.mojang.datafixers.util.Pair;
import net.minecraft.world.level.block.Block;

import java.util.*;

public record WeatheringCopperBlocks(Block unaffected, Block exposed, Block weathered, Block oxidized, Block waxedUnaffected, Block waxedExposed, Block waxedWeathered, Block waxedOxidized) {
    
    public static List<WeatheringCopperBlocks> WEATHERING_BLOCKS = new ArrayList<>();
    private static final Map<Block, Block> NEXT_BY_BLOCK = new HashMap<>();
    
    public WeatheringCopperBlocks {
        WEATHERING_BLOCKS.add(this);
        NEXT_BY_BLOCK.put(this.unaffected(), this.exposed());
        NEXT_BY_BLOCK.put(this.exposed(), this.weathered());
        NEXT_BY_BLOCK.put(this.weathered(), this.oxidized());
    }
    
    public Pair<Block, Block> firstOxPair() {
        return new Pair<>(unaffected, exposed);
    }

    public Pair<Block, Block> secondOxPair() {
        return new Pair<>(exposed, weathered);
    }

    public Pair<Block, Block> thirdOxPair() {
        return new Pair<>(weathered, oxidized);
    }

    public Pair<Block, Block> firstWaPair() {
        return new Pair<>(unaffected, waxedUnaffected);
    }

    public Pair<Block, Block> secondWaPair() {
        return new Pair<>(exposed, waxedExposed);
    }

    public Pair<Block, Block> thirdWaPair() {
        return new Pair<>(weathered, waxedWeathered);
    }

    public Pair<Block, Block> fourthWaPair() {
        return new Pair<>(oxidized, waxedOxidized);
    }

    // On WeatheringCopperBlocks
    public static Optional<Block> getNextBlock(Block block) {
        return Optional.ofNullable(NEXT_BY_BLOCK.get(block));
    }

}
