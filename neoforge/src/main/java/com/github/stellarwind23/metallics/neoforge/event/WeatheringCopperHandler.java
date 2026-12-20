package com.github.stellarwind23.metallics.neoforge.event;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.WeatheringCopperBlocks;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.ToolActions;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashMap;
import java.util.Map;

@EventBusSubscriber(modid = Metallics.MOD_ID)
public final class WeatheringCopperHandler {
    public static final Map<Block, Block> NEXT_BY_BLOCK = new HashMap<>();
    public static final Map<Block, Block> PREVIOUS_BY_BLOCK = new HashMap<>();
    public static final Map<Block, Block> WAXABLES = new HashMap<>();
    public static final Map<Block, Block> WAX_OFF_BY_BLOCK = new HashMap<>();

    public static void init() {
        NEXT_BY_BLOCK.clear();
        PREVIOUS_BY_BLOCK.clear();
        WAXABLES.clear();
        WAX_OFF_BY_BLOCK.clear();

        for (WeatheringCopperBlocks set : WeatheringCopperBlocks.WEATHERING_BLOCKS) {
            putOx(set.unaffected(), set.exposed());
            putOx(set.exposed(), set.weathered());
            putOx(set.weathered(), set.oxidized());

            putWax(set.unaffected(), set.waxedUnaffected());
            putWax(set.exposed(), set.waxedExposed());
            putWax(set.weathered(), set.waxedWeathered());
            putWax(set.oxidized(), set.waxedOxidized());
        }
    }

    private static void putOx(Block from, Block to) {
        NEXT_BY_BLOCK.put(from, to);
        PREVIOUS_BY_BLOCK.put(to, from);
    }

    private static void putWax(Block unwaxed, Block waxed) {
        WAXABLES.put(unwaxed, waxed);
        WAX_OFF_BY_BLOCK.put(waxed, unwaxed);
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        if (!stack.is(Items.HONEYCOMB)) return;

        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        Block waxed = WAXABLES.get(state.getBlock());
        if (waxed == null) return;

        Player player = event.getEntity();
        BlockState newState = waxed.withPropertiesOf(state);
        if (player instanceof ServerPlayer serverPlayer) {
            CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger(serverPlayer, pos, stack);
        }
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        level.setBlock(pos, newState, 11);
        level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, newState));
        level.levelEvent(player, 3003, pos, 0); // wax on particles & sound

        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
    }

    @SubscribeEvent
    public static void onToolModify(BlockEvent.BlockToolModificationEvent event) {
        BlockState state = event.getState();
        Block target = null;

        if (event.getToolAction() == ToolActions.AXE_WAX_OFF) {
            target = WAX_OFF_BY_BLOCK.get(state.getBlock());
        } else if (event.getToolAction() == ToolActions.AXE_SCRAPE) {
            target = PREVIOUS_BY_BLOCK.get(state.getBlock());
        }

        if (target != null) {
            event.setFinalState(target.withPropertiesOf(state));
        }
    }
}
