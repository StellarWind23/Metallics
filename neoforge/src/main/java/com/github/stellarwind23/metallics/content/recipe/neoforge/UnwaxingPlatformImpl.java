//package com.github.stellarwind23.metallics.content.recipe.neoforge;
//
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.world.level.block.Block;
//import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
//import net.neoforged.neoforge.registries.datamaps.builtin.Waxable;
//import org.jspecify.annotations.Nullable;
//
//import java.event.Map;
//
//public final class UnwaxingPlatformImpl {
//    private UnwaxingPlatformImpl() {}
//
//    @Nullable
//    public static Block getUnwaxedBlock(Block waxedBlock) {
//        Map<ResourceKey<Block>, Waxable> waxables = BuiltInRegistries.BLOCK.getDataMap(NeoForgeDataMaps.WAXABLES);
//
//        for (Map.Entry<ResourceKey<Block>, Waxable> entry : waxables.entrySet()) {
//            if (entry.getValue().waxed() == waxedBlock) {
//                return BuiltInRegistries.BLOCK.getValue(entry.getKey());
//            }
//        }
//        return null;
//    }
//}
