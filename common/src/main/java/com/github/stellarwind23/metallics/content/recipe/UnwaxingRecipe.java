//package com.github.stellarwind23.metallics.content.recipe;
//
//import com.github.stellarwind23.metallics.content.MetallicsRecipes;
//import net.minecraft.core.HolderLookup;
//import net.minecraft.core.NonNullList;
//import net.minecraft.core.registries.Registries;
//import net.minecraft.resources.Identifier;
//import net.minecraft.tags.ItemTags;
//import net.minecraft.tags.TagKey;
//import net.minecraft.world.item.BlockItem;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.crafting.CraftingBookCategory;
//import net.minecraft.world.item.crafting.CraftingInput;
//import net.minecraft.world.item.crafting.CustomRecipe;
//import net.minecraft.world.item.crafting.RecipeSerializer;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.block.Block;
//import org.jspecify.annotations.NonNull;
//import org.jspecify.annotations.Nullable;
//
//public class UnwaxingRecipe extends CustomRecipe {
//
//    public UnwaxingRecipe(CraftingBookCategory craftingBookCategory) {
//        super(craftingBookCategory);
//    }
//
//    @Override
//    public boolean matches(@NonNull CraftingInput recipeInput, @NonNull Level level) {
//        return parse(recipeInput) != null;
//    }
//
//    private static final TagKey<Item> COMMON_AXES = TagKey.create(
//            Registries.ITEM,
//            Identifier.fromNamespaceAndPath("c", "tools/axe")
//    );
//
//    private static boolean isAxe(ItemStack stack) {
//        return stack.is(ItemTags.AXES) || stack.is(COMMON_AXES);
//    }
//
//
//    @Override
//    public @NonNull ItemStack assemble(@NonNull CraftingInput recipeInput, HolderLookup.@NonNull Provider provider) {
//        ParsedInput parsed = parse(recipeInput);
//        if (parsed == null) {
//            return ItemStack.EMPTY;
//        }
//        return new ItemStack(parsed.unwaxedItem(), parsed.waxedCount());
//    }
//
//    @Override
//    public @NonNull NonNullList<ItemStack> getRemainingItems(@NonNull CraftingInput recipeInput) {
//        NonNullList<ItemStack> remaining = NonNullList.withSize(recipeInput.size(), ItemStack.EMPTY);
//        ParsedInput parsed = parse(recipeInput);
//        if (parsed == null) {
//            return remaining;
//        }
//
//        ItemStack axe = parsed.axe().copy();
//        if (axe.isDamageableItem()) {
//            axe.setDamageValue(axe.getDamageValue() + parsed.waxedCount());
//            if (axe.getDamageValue() >= axe.getMaxDamage()) {
//                axe = ItemStack.EMPTY;
//            }
//        }
//
//        remaining.set(parsed.axeSlot(), axe);
//        return remaining;
//    }
//
//    @Override
//    public @NonNull RecipeSerializer<? extends CustomRecipe> getSerializer() {
//        return MetallicsRecipes.UNWAXING_RECIPE.get();
//    }
//
//    @Nullable
//    private ParsedInput parse(CraftingInput input) {
//        if (input.ingredientCount() < 2 || input.ingredientCount() > 9) {
//            return null;
//        }
//
//        ItemStack axe = ItemStack.EMPTY;
//        int axeSlot = -1;
//        Item firstWaxedItem = null;
//        int waxedCount = 0;
//
//        for (int i = 0; i < input.size(); i++) {
//            ItemStack stack = input.getItem(i);
//            if (stack.isEmpty()) {
//                continue;
//            }
//
//            if (isAxe(stack)) {
//                if (axeSlot != -1) {
//                    return null; // More than one axe
//                }
//                axe = stack;
//                axeSlot = i;
//            } else {
//                Item item = stack.getItem();
//                if (firstWaxedItem == null) {
//                    firstWaxedItem = item;
//                } else if (!item.equals(firstWaxedItem)) {
//                    return null; // Mixed waxed items
//                }
//                waxedCount++;
//            }
//        }
//
//        if (axeSlot == -1 || firstWaxedItem == null || waxedCount == 0) {
//            return null;
//        }
//
//        if (axe.isDamageableItem()) {
//            int remainingDurability = axe.getMaxDamage() - axe.getDamageValue();
//            if (remainingDurability < waxedCount) {
//                return null;
//            }
//        }
//
//        Item unwaxedItem = getUnwaxedItem(firstWaxedItem);
//        if (unwaxedItem == null) {
//            return null;
//        }
//
//        return new ParsedInput(axe, axeSlot, unwaxedItem, waxedCount);
//    }
//
//    @Nullable
//    private static Item getUnwaxedItem(Item item) {
//        if (item instanceof BlockItem blockItem) {
//            Block unwaxedBlock = UnwaxingPlatform.getUnwaxedBlock(blockItem.getBlock());
//            if (unwaxedBlock != null) {
//                return unwaxedBlock.asItem();
//            }
//        }
//        return null;
//    }
//
//    private record ParsedInput(ItemStack axe, int axeSlot, Item unwaxedItem, int waxedCount) {}
//}
