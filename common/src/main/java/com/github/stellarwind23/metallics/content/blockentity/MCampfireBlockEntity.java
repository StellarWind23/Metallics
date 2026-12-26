package com.github.stellarwind23.metallics.content.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Clearable;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEvent.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

/**
 * Based on {@link net.minecraft.world.level.block.entity.CampfireBlockEntity}
 */
public class MCampfireBlockEntity extends BlockEntity implements Clearable {
    private final NonNullList<ItemStack> items;
    private final int[] cookingProgress;
    private final int[] cookingTime;
    public MCampfireBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(MetallicsBlockEntityTypes.CAMPFIRE.get(), blockPos, blockState);
        this.items = NonNullList.withSize(4, ItemStack.EMPTY);
        this.cookingProgress = new int[4];
        this.cookingTime = new int[4];
    }

    public NonNullList<ItemStack> getItems() {
        return this.items;
    }

    public static void cookTick(
            ServerLevel serverLevel,
            BlockPos blockPos,
            BlockState blockState,
            MCampfireBlockEntity mCampfireBlockEntity
    ) {
        boolean bl = false;

        for (int i = 0; i < mCampfireBlockEntity.items.size(); ++i) {
            ItemStack itemStack = mCampfireBlockEntity.items.get(i);
            if (!itemStack.isEmpty()) {
                bl = true;
                mCampfireBlockEntity.cookingProgress[i]++;
                if (mCampfireBlockEntity.cookingProgress[i] >= mCampfireBlockEntity.cookingTime[i]) {
                    ItemStack itemStack2 = mCampfireBlockEntity.cook(itemStack, serverLevel);
                    if (itemStack2.isItemEnabled(serverLevel.enabledFeatures())) {
                        Containers.dropItemStack(serverLevel, blockPos.getX(), blockPos.getY(), blockPos.getZ(), itemStack2);
                        mCampfireBlockEntity.items.set(i, ItemStack.EMPTY);
                        serverLevel.sendBlockUpdated(blockPos, blockState, blockState, 3);
                        serverLevel.gameEvent(GameEvent.BLOCK_CHANGE, blockPos, Context.of(blockState));
                    }
                }
            }
        }

        if (bl) {
            setChanged(serverLevel, blockPos, blockState);
        }
    }

    public static void cooldownTick(Level level, BlockPos blockPos, BlockState blockState, MCampfireBlockEntity mCampfireBlockEntity) {
        boolean bl = false;

        for (int i = 0; i < mCampfireBlockEntity.items.size(); ++i) {
            if (mCampfireBlockEntity.cookingProgress[i] > 0) {
                bl = true;
                mCampfireBlockEntity.cookingProgress[i] = Mth.clamp(mCampfireBlockEntity.cookingProgress[i] - 2, 0, mCampfireBlockEntity.cookingTime[i]);
            }
        }

        if (bl) {
            setChanged(level, blockPos, blockState);
        }
    }

    public static void particleTick(Level level, BlockPos blockPos, BlockState blockState, MCampfireBlockEntity mCampfireBlockEntity) {
        RandomSource randomSource = level.random;
        if (randomSource.nextFloat() < 0.11F) {
            for (int i = 0; i < randomSource.nextInt(2) + 2; ++i) {
                CampfireBlock.makeParticles(level, blockPos, blockState.getValue(CampfireBlock.SIGNAL_FIRE), false);
            }
        }

        int i = blockState.getValue(CampfireBlock.FACING).get2DDataValue();

        for (int j = 0; j < mCampfireBlockEntity.items.size(); ++j) {
            if (!mCampfireBlockEntity.items.get(j).isEmpty() && randomSource.nextFloat() < 0.2F) {
                Direction direction = Direction.from2DDataValue(Math.floorMod(j + i, 4));
                double d = blockPos.getX() + 0.5 - (direction.getStepX() * 0.3125F) + (direction.getClockWise().getStepX() * 0.3125F);
                double e = blockPos.getY() + 0.5;
                double g = blockPos.getZ() + 0.5 - (direction.getStepZ() * 0.3125F) + (direction.getClockWise().getStepZ() * 0.3125F);

                for (int k = 0; k < 4; ++k) {
                    level.addParticle(ParticleTypes.SMOKE, d, e, g, 0.0, 5.0E-4, 0.0);
                }
            }
        }
    }

    //? if >=1.20.5 {
    /*@Override
    protected void loadAdditional(CompoundTag compoundTag, net.minecraft.core.HolderLookup.Provider registries) {
        super.loadAdditional(compoundTag, registries);
        this.items.clear();
        ContainerHelper.loadAllItems(compoundTag, this.items, registries);
        this.loadProgress(compoundTag);
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag, net.minecraft.core.HolderLookup.Provider registries) {
        super.saveAdditional(compoundTag, registries);
        ContainerHelper.saveAllItems(compoundTag, this.items, true, registries);
        this.saveProgress(compoundTag);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(net.minecraft.core.HolderLookup.Provider registries) {
        CompoundTag compoundTag = new CompoundTag();
        ContainerHelper.saveAllItems(compoundTag, this.items, true, registries);
        return compoundTag;
    }

    // The food also travels with the block's item components
    @Override
    protected void applyImplicitComponents(BlockEntity.DataComponentInput input) {
        super.applyImplicitComponents(input);
        input.getOrDefault(net.minecraft.core.component.DataComponents.CONTAINER, net.minecraft.world.item.component.ItemContainerContents.EMPTY).copyInto(this.items);
    }

    @Override
    protected void collectImplicitComponents(net.minecraft.core.component.DataComponentMap.Builder builder) {
        super.collectImplicitComponents(builder);
        builder.set(net.minecraft.core.component.DataComponents.CONTAINER, net.minecraft.world.item.component.ItemContainerContents.fromItems(this.items));
    }

    @Override
    public void removeComponentsFromTag(CompoundTag compoundTag) {
        compoundTag.remove("Items");
    }
    *///?} else {
    @Override
    public void load(CompoundTag compoundTag) {
        super.load(compoundTag);
        this.items.clear();
        ContainerHelper.loadAllItems(compoundTag, this.items);
        this.loadProgress(compoundTag);
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        ContainerHelper.saveAllItems(compoundTag, this.items, true);
        this.saveProgress(compoundTag);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag() {
        CompoundTag compoundTag = new CompoundTag();
        ContainerHelper.saveAllItems(compoundTag, this.items, true);
        return compoundTag;
    }
    //?}

    private void loadProgress(CompoundTag compoundTag) {
        if (compoundTag.contains("CookingTimes", 11)) {
            int[] times = compoundTag.getIntArray("CookingTimes");
            System.arraycopy(times, 0, this.cookingProgress, 0, Math.min(this.cookingProgress.length, times.length));
        }

        if (compoundTag.contains("CookingTotalTimes", 11)) {
            int[] totalTimes = compoundTag.getIntArray("CookingTotalTimes");
            System.arraycopy(totalTimes, 0, this.cookingTime, 0, Math.min(this.cookingTime.length, totalTimes.length));
        }
    }

    private void saveProgress(CompoundTag compoundTag) {
        compoundTag.putIntArray("CookingTimes", this.cookingProgress);
        compoundTag.putIntArray("CookingTotalTimes", this.cookingTime);
    }

    /** @return how long this stack takes to cook, or empty if it can't be cooked or there's no free slot */
    public Optional<Integer> getCookingTime(ItemStack stack) {
        return this.items.stream().noneMatch(ItemStack::isEmpty)
                ? Optional.empty()
                : this.findCookingTime(stack);
    }

    // Recipe lookup is the only part of cooking that differs between versions, so it all lives here
    //? if >=1.21 {
    /*private final RecipeManager.CachedCheck<net.minecraft.world.item.crafting.SingleRecipeInput, CampfireCookingRecipe> quickCheck =
            RecipeManager.createCheck(RecipeType.CAMPFIRE_COOKING);

    private Optional<Integer> findCookingTime(ItemStack stack) {
        return this.quickCheck.getRecipeFor(new net.minecraft.world.item.crafting.SingleRecipeInput(stack), this.level)
                .map(holder -> holder.value().getCookingTime());
    }

    private ItemStack cook(ItemStack stack, ServerLevel serverLevel) {
        net.minecraft.world.item.crafting.SingleRecipeInput input = new net.minecraft.world.item.crafting.SingleRecipeInput(stack);
        return this.quickCheck.getRecipeFor(input, serverLevel)
                .map(holder -> holder.value().assemble(input, serverLevel.registryAccess()))
                .orElse(stack);
    }
    *///?} else {
    private final RecipeManager.CachedCheck<Container, CampfireCookingRecipe> quickCheck =
            RecipeManager.createCheck(RecipeType.CAMPFIRE_COOKING);

    private Optional<Integer> findCookingTime(ItemStack stack) {
        return this.quickCheck.getRecipeFor(new SimpleContainer(stack), this.level)
                //? if >=1.20.5 {
                /*.map(holder -> holder.value().getCookingTime());
                *///?} else {
                .map(recipe -> recipe.getCookingTime());
                //?}
    }

    private ItemStack cook(ItemStack stack, ServerLevel serverLevel) {
        Container container = new SimpleContainer(stack);
        return this.quickCheck.getRecipeFor(container, serverLevel)
                //? if >=1.20.5 {
                /*.map(holder -> holder.value().assemble(container, serverLevel.registryAccess()))
                *///?} else {
                .map(recipe -> recipe.assemble(container, serverLevel.registryAccess()))
                //?}
                .orElse(stack);
    }
    //?}

    public boolean placeFood(@Nullable LivingEntity entity, ItemStack stack, int cookTime) {
        for (int i = 0; i < this.items.size(); ++i) {
            ItemStack slot = this.items.get(i);
            if (slot.isEmpty()) {
                this.cookingTime[i] = cookTime;
                this.cookingProgress[i] = 0;
                ItemStack placed;
                if (entity instanceof Player player && player.getAbilities().instabuild) {
                    placed = stack.copy();
                    placed.setCount(1);
                } else {
                    placed = stack.split(1);
                }
                this.items.set(i, placed);
                assert this.level != null;
                this.level.gameEvent(GameEvent.BLOCK_CHANGE, this.getBlockPos(), Context.of(entity, this.getBlockState()));
                this.markUpdated();
                return true;
            }
        }
        return false;
    }

    private void markUpdated() {
        this.setChanged();
        assert this.getLevel() != null;
        this.getLevel().sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void clearContent() {
        this.items.clear();
    }
}
