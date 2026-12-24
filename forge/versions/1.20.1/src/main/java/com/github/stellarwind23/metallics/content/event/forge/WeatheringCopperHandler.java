package com.github.stellarwind23.metallics.content.event.forge;

import com.github.stellarwind23.metallics.content.block.redstone.MMeshGate;
import com.github.stellarwind23.metallics.util.forge.WeatheringPlatformImpl;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;


public final class WeatheringCopperHandler {
    private WeatheringCopperHandler() {}

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        if (!stack.is(Items.HONEYCOMB)) return;

        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        Block waxed = WeatheringPlatformImpl.WAXABLES.get(state.getBlock());
        if (waxed == null) return;

        // This event fires before the block's own right click, and also in spectator/adventure mode.
        Player player = event.getEntity();
        if (!player.mayBuild()) return;
        if (!player.isSecondaryUseActive() && isUsedByHand(state.getBlock())) return;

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
            target = WeatheringPlatformImpl.WAX_OFF_BY_BLOCK.get(state.getBlock());
        } else if (event.getToolAction() == ToolActions.AXE_SCRAPE) {
            target = WeatheringPlatformImpl.PREVIOUS_BY_BLOCK.get(state.getBlock());
        }

        if (target != null) {
            event.setFinalState(target.withPropertiesOf(state));
        }
    }

    /** Blocks that open/press on right click; sneak to wax them instead, as in vanilla. */
    private static boolean isUsedByHand(Block block) {
        return block instanceof DoorBlock || block instanceof TrapDoorBlock
                || block instanceof ButtonBlock || block instanceof MMeshGate;
    }
}
