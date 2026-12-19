package com.github.stellarwind23.metallics.util;

import com.mojang.datafixers.util.Pair;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

public record WeatheringCopperBlocks(Block unaffected, Block exposed, Block weathered, Block oxidized, Block waxedUnaffected, Block waxedExposed, Block waxedWeathered, Block waxedOxidized) {
    
    public static List<WeatheringCopperBlocks> WEATHERING_BLOCKS = new ArrayList<>();
    
    public WeatheringCopperBlocks {
        WEATHERING_BLOCKS.add(this);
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
}
