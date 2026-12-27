package com.github.stellarwind23.metallics.datagen.fabric.provider;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MRecipe;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class MRecipeProvider extends FabricRecipeProvider {


    //? if >=1.20.5 {
    /*public MRecipeProvider(FabricDataOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registries) {
        super(output, registries);
    }
    *///?} else {
    public MRecipeProvider(FabricDataOutput output) { super(output); }
    //?}

    //? if <1.20.5 {
    @Override
    protected ResourceLocation getRecipeIdentifier(ResourceLocation identifier) {
        return identifier;
    }
    //?}

    @Override
    //? if >=1.20.5 {
    /*public void buildRecipes(RecipeOutput output) {
        RecipeOutput exporter = keepIds(output);
    *///?} else {
    public void buildRecipes(Consumer<FinishedRecipe> exporter) {
    //?}

        //Build recipes here
        for(MRecipe recipe : MRecipe.RECIPES) {
            switch(recipe.recipeType()) {

                //Handle shapeless
                case MRecipe.RCT_SHAPELESS -> {
                    var r = shapeless(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add Group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    for(String s : recipe.items()) {
                        if(s.startsWith("#")) {
                            r.requires(tKey(ResourceLocation.tryParse(s.replace("#",""))));
                        } else {
                            r.requires(itemLookup(rKey(ResourceLocation.tryParse(s))));
                        }
                    }

                    var us = recipe.items()[0]; // 0 = unlock item
                    if(us.startsWith("#")) {
                        var u = tKey(ResourceLocation.tryParse(us.replace("#","")));
                        r.unlockedBy("has_" + u.location().getPath(), has(u));
                    } else {
                        var u = itemLookup(rKey(ResourceLocation.tryParse(us)));
                        r.unlockedBy(getHasName(u), has(u));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle surround_full
                case MRecipe.RCT_SURROUND_FULL -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("...");
                    r.pattern(".#.");
                    r.pattern("...");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                    }

                    var ss = recipe.items()[1]; // 1 = surround item
                    if(ss.startsWith("#")) {
                        var s = tKey(ResourceLocation.tryParse(ss.replace("#","")));
                        r.define('.', s);
                        r.unlockedBy("has_" + s.location().getPath(), has(s));
                    } else {
                        var s = itemLookup(rKey(ResourceLocation.tryParse(ss)));
                        r.define('.', s);
                        r.unlockedBy(getHasName(s), has(s));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle surround_full
                case MRecipe.RCT_SURROUND_ADJ -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern(" . ");
                    r.pattern(".#.");
                    r.pattern(" . ");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                    }

                    var ss = recipe.items()[1]; // 1 = surround item
                    if(ss.startsWith("#")) {
                        var s = tKey(ResourceLocation.tryParse(ss.replace("#","")));
                        r.define('.', s);
                        r.unlockedBy("has_" + s.location().getPath(), has(s));
                    } else {
                        var s = itemLookup(rKey(ResourceLocation.tryParse(ss)));
                        r.define('.', s);
                        r.unlockedBy(getHasName(s), has(s));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle vertical line
                case MRecipe.RCT_LINE_VERT -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("#");
                    r.pattern("#");
                    r.pattern("#");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle horizontal line
                case MRecipe.RCT_LINE_HOR -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("###");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle hollow full
                case MRecipe.RCT_HOLLOW_FULL -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("###");
                    r.pattern("# #");
                    r.pattern("###");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle hollow full
                case MRecipe.RCT_HOLLOW_ADJ -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern(" # ");
                    r.pattern("# #");
                    r.pattern(" # ");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle rect 2x2
                case MRecipe.RCT_RECT_2_2 -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("##");
                    r.pattern("##");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle rect 2x1
                case MRecipe.RCT_RECT_2_1 -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("##");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle rect 1x2
                case MRecipe.RCT_RECT_1_2 -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("#");
                    r.pattern("#");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle rect 3x3
                case MRecipe.RCT_RECT_3_3 -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("###");
                    r.pattern("###");
                    r.pattern("###");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle rect 3x2
                case MRecipe.RCT_RECT_3_2 -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("###");
                    r.pattern("###");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle rect 2x3
                case MRecipe.RCT_RECT_2_3 -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("##");
                    r.pattern("##");
                    r.pattern("##");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle vertical combine
                case MRecipe.RTC_VERT_COMBINE -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("#");
                    r.pattern(".");

                    var ms = recipe.items()[0]; // 0 = top
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                    }

                    var ss = recipe.items()[1]; // 1 = bottom
                    if(ss.startsWith("#")) {
                        var s = tKey(ResourceLocation.tryParse(ss.replace("#","")));
                        r.define('.', s);
                        r.unlockedBy("has_" + s.location().getPath(), has(s));
                    } else {
                        var s = itemLookup(rKey(ResourceLocation.tryParse(ss)));
                        r.define('.', s);
                        r.unlockedBy(getHasName(s), has(s));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle fence
                case MRecipe.RCT_MESH_FENCE -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("#.#");
                    r.pattern("#.#");

                    var ms = recipe.items()[0]; // 0 = outer
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    var ss = recipe.items()[1]; // 1 = inner
                    if(ss.startsWith("#")) {
                        var s = tKey(ResourceLocation.tryParse(ss.replace("#","")));
                        r.define('.', s);
                    } else {
                        var s = itemLookup(rKey(ResourceLocation.tryParse(ss)));
                        r.define('.', s);
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle door
                case MRecipe.RTC_MESH_DOOR -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("#.");
                    r.pattern("#.");
                    r.pattern("#.");

                    var ms = recipe.items()[0]; // 0 = right
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    var ss = recipe.items()[1]; // 1 = left
                    if(ss.startsWith("#")) {
                        var s = tKey(ResourceLocation.tryParse(ss.replace("#","")));
                        r.define('.', s);
                    } else {
                        var s = itemLookup(rKey(ResourceLocation.tryParse(ss)));
                        r.define('.', s);
                    }
                    r.save(exporter, recipe.id());
                }

                //Handle door
                case MRecipe.RTC_MESH_TRAPDOOR -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("..");
                    r.pattern("##");

                    var ms = recipe.items()[0]; // 0 = bottom
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    var ss = recipe.items()[1]; // 1 = top
                    if(ss.startsWith("#")) {
                        var s = tKey(ResourceLocation.tryParse(ss.replace("#","")));
                        r.define('.', s);
                    } else {
                        var s = itemLookup(rKey(ResourceLocation.tryParse(ss)));
                        r.define('.', s);
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle stairs
                case MRecipe.RCT_STAIRS -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("#  ");
                    r.pattern("## ");
                    r.pattern("###");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle ladder
                case MRecipe.RCT_LADDER -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("# #");
                    r.pattern("###");
                    r.pattern("# #");

                    var ms = recipe.items()[0]; // 0 = middle item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('#', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('#', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.save(exporter, recipe.id());
                }

                //Handle campfire
                case MRecipe.RCT_CAMPFIRE -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern(" / ");
                    r.pattern("/m/");
                    r.pattern("###");

                    var ms = recipe.items()[0]; // 0 = fire item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('m', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('m', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.define('/', tKey(modLoc("stick")));
                    r.define('#', tKey(vanLoc("logs")));

                    r.save(exporter, recipe.id());
                }

                //Handle campfire
                case MRecipe.RCT_COL_TORCH -> {
                    var r = shaped(recipe.category(), itemLookup(rKey(recipe.result())), recipe.count());

                    //Add group
                    if(recipe.group().isPresent()) r.group(recipe.group().get());

                    r.pattern("m");
                    r.pattern(".");
                    r.pattern("/");

                    var ms = recipe.items()[0]; // 0 = fire item
                    if(ms.startsWith("#")) {
                        var m = tKey(ResourceLocation.tryParse(ms.replace("#","")));
                        r.define('m', m);
                        r.unlockedBy("has_" + m.location().getPath(), has(m));
                    } else {
                        var m = itemLookup(rKey(ResourceLocation.tryParse(ms)));
                        r.define('m', m);
                        r.unlockedBy(getHasName(m), has(m));
                    }

                    r.define('/', tKey(modLoc("stick")));
                    r.define('.', tKey(modLoc("coal")));

                    r.save(exporter, recipe.id());
                }
            }
        }
    }

    private static TagKey<Item> tKey(ResourceLocation id) {
        return TagKey.create(Registries.ITEM, id);
    }

    private static ResourceKey<Item> rKey(ResourceLocation id) {
        return ResourceKey.create(Registries.ITEM, id);
    }

    //? if >=1.20.5 {
    /*private static RecipeOutput keepIds(RecipeOutput output) {
        return new RecipeOutput() {
            @Override
            public void accept(ResourceLocation id, net.minecraft.world.item.crafting.Recipe<?> recipe, net.minecraft.advancements.AdvancementHolder advancement) {
                output.accept(id, recipe, advancement);
            }

            @Override
            public net.minecraft.advancements.Advancement.Builder advancement() {
                return output.advancement();
            }
        };
    }
    *///?}

    private static ResourceLocation vanLoc(String path) {
        return Metallics.id("minecraft", path);
    }

    private static ResourceLocation modLoc(String path) {
        return Metallics.id(Metallics.MOD_ID, path);
    }

    private static ShapelessRecipeBuilder shapeless(RecipeCategory category, Item result, int count) {
        return ShapelessRecipeBuilder.shapeless(category, result, count);
    }

    private static ShapedRecipeBuilder shaped(RecipeCategory category, Item result, int count) {
        return ShapedRecipeBuilder.shaped(category, result, count);
    }
    
    private static Item itemLookup(ResourceKey<Item> id) {
        if(!BuiltInRegistries.ITEM.containsKey(id)) {
            throw new IllegalStateException("Recipe references unkown item: " + id);
        } else {
            return BuiltInRegistries.ITEM.get(id);
        }
    }


    @Override
    public @NotNull String getName() {
        return "MRecipeProvider";
    }
}
