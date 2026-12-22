package com.github.stellarwind23.metallics.content;

import com.github.stellarwind23.metallics.init.Metallics;
import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.InteractionEvent;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;

public class MetallicsInteractions {

    private static final TagKey<Item> COAL = TagKey.create(Registries.ITEM, new ResourceLocation(Metallics.MOD_ID, "coal"));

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
            if (!state.is(BlockTags.CAMPFIRES) || state.is(result)
                    || !state.hasProperty(CampfireBlock.LIT) || !state.getValue(CampfireBlock.LIT)) {
                return EventResult.pass();
            }

            if (!level.isClientSide) {
                level.setBlock(pos, result.withPropertiesOf(state), 11);
                level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 1.0F, 1.0F);
                if (!player.getAbilities().instabuild) stack.shrink(1);
            }
            return EventResult.interruptTrue();
        });
    }
}