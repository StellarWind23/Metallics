package com.github.stellarwind23.metallics.object.item;

import com.github.stellarwind23.metallics.content.MetallicsItems;
import com.github.stellarwind23.metallics.object.blockentity.MCampfireBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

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

        if (!MetallicsItems.isColoringItem(stack)
                || !state.is(BlockTags.CAMPFIRES)
                || !state.hasProperty(CampfireBlock.LIT)
                || !state.getValue(CampfireBlock.LIT)) {
            return InteractionResult.PASS;
        }

        MCampfireBlock result = MetallicsItems.getColorResult(stack);
        if (state.is(result)) return InteractionResult.PASS; // don't waste salt

        if (!level.isClientSide) {
            level.setBlock(pos, result.withPropertiesOf(state), 11);
            level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 1.0F, 1.0F);

            Player player = context.getPlayer();
            if (player == null || !player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}