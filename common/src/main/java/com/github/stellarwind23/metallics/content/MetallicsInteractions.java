package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.init.Metallics;
import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.InteractionEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Clearable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class MetallicsInteractions {

    private static final TagKey<Item> COAL = TagKey.create(Registries.ITEM, Metallics.id(Metallics.MOD_ID, "coal"));

    public static void recolorCampfire(Player player, ItemStack stack, Level level, BlockPos pos, BlockState state, Block result) {
        BlockEntity old = level.getBlockEntity(pos);
        //? if >=1.20.5 {
        /*CompoundTag data = old != null ? old.saveWithoutMetadata(level.registryAccess()) : new CompoundTag();
        *///?} else {
        CompoundTag data = old != null ? old.saveWithoutMetadata() : new CompoundTag();
        //?}

        // Empty the old one first, so onRemove has nothing to drop (and nothing gets duplicated)
        if (old instanceof Clearable clearable) clearable.clearContent();

        BlockState newState = result.withPropertiesOf(state);
        level.setBlock(pos, newState, 11);

        BlockEntity fresh = level.getBlockEntity(pos);
        if (fresh != null) {
            //? if >=1.21.11 {
            /*fresh.loadWithComponents(net.minecraft.world.level.storage.TagValueInput.create(net.minecraft.util.ProblemReporter.DISCARDING, level.registryAccess(), data));
            *///?} else if >=1.20.5 {
            /*fresh.loadWithComponents(data, level.registryAccess());
            *///?} else {
            fresh.load(data);
            //?}
            fresh.setChanged();
            level.sendBlockUpdated(pos, newState, newState, 3); // show the food on clients
        }
        level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 1.0F, 1.0F);
        if (!player.getAbilities().instabuild) stack.shrink(1);
    }

    public static void init() {
        InteractionEvent.RIGHT_CLICK_BLOCK.register((player, hand, pos, face) -> {
            // Sneaking still places soul soil as usual
            if (player.isSpectator() || player.isSecondaryUseActive()) return EventResult.pass();

            ItemStack stack = player.getItemInHand(hand);
            Block result;
            if (stack.is(COAL)) result = Blocks.CAMPFIRE;
            else if (stack.is(Items.SOUL_SOIL)) result = Blocks.SOUL_CAMPFIRE;
            else return EventResult.pass();

            Level level = player.level();
            BlockState state = level.getBlockState(pos);
            if (!state.is(BlockTags.CAMPFIRES) || state.is(result) || !state.hasProperty(CampfireBlock.LIT) || !state.getValue(CampfireBlock.LIT)) {
                return EventResult.pass();
            }

            if (!level.isClientSide) {
                recolorCampfire(player, stack, level, pos, state, result);
            }
            return EventResult.interruptTrue();
        });
    }
}