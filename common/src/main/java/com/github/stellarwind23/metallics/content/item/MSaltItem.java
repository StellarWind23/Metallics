package com.github.stellarwind23.metallics.content.item;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import static com.github.stellarwind23.metallics.content.MetallicsInteractions.recolorCampfire;

public class MSaltItem extends Item {

    public MSaltItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        ItemStack stack = context.getItemInHand();

        MColoringEntry coloring = MColoringEntry.get(stack);
        if (coloring == null
                || !state.is(BlockTags.CAMPFIRES)
                || !state.hasProperty(CampfireBlock.LIT)
                || !state.getValue(CampfireBlock.LIT)) {
            return InteractionResult.PASS;
        }

        Block result = coloring.campfireBlock();
        if (state.is(result)) return InteractionResult.PASS; // don't waste salt

        if (!level.isClientSide) {
            recolorCampfire(context.getPlayer(), stack, level, pos, state, result);
        }
        //? if >=1.21.2 {
        /*return InteractionResult.SUCCESS;
        *///?} else {
        return InteractionResult.sidedSuccess(level.isClientSide);
        //?}
    }
}