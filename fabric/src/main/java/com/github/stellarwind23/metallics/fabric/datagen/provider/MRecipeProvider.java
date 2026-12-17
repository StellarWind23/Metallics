package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MRecipe;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Recipe;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class MRecipeProvider extends FabricRecipeProvider {


    public MRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registryLookup, @NonNull RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {

                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                //Build recipes here
                for(MRecipe recipe : MRecipe.RECIPES) {
                    switch(recipe.recipeType()) {

                        //Handle shapeless
                        case MRecipe.RCT_SHAPELESS -> {
                            var r = shapeless(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add Group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            for(Identifier i : recipe.items()) {
                                r.requires(itemLookup.getOrThrow(rKey(i)).value());
                            }

                            var u = itemLookup.getOrThrow(rKey(recipe.items()[0])).value();
                            r.unlockedBy(getHasName(u), has(u));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle surround_full
                        case MRecipe.RCT_SURROUND_FULL -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("...");
                            r.pattern(".#.");
                            r.pattern("...");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            var s = itemLookup.getOrThrow(rKey(recipe.items()[1])).value(); // 1 = surround
                            r.define('#', m);
                            r.define('.', s);

                            r.unlockedBy(getHasName(s), has(s));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle surround_full
                        case MRecipe.RCT_SURROUND_ADJ -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern(" . ");
                            r.pattern(".#.");
                            r.pattern(" . ");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            var s = itemLookup.getOrThrow(rKey(recipe.items()[1])).value(); // 1 = surround
                            r.define('#', m);
                            r.define('.', s);

                            r.unlockedBy(getHasName(s), has(s));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle vertical line
                        case MRecipe.RCT_LINE_VERT -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("#");
                            r.pattern("#");
                            r.pattern("#");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle horizontal line
                        case MRecipe.RCT_LINE_HOR -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("###");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle hollow full
                        case MRecipe.RCT_HOLLOW_FULL -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("###");
                            r.pattern("# #");
                            r.pattern("###");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle hollow full
                        case MRecipe.RCT_HOLLOW_ADJ -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern(" # ");
                            r.pattern("# #");
                            r.pattern(" # ");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle rect 2x2
                        case MRecipe.RCT_RECT_2_2 -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("##");
                            r.pattern("##");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle rect 2x1
                        case MRecipe.RCT_RECT_2_1 -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("##");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle rect 3x3
                        case MRecipe.RCT_RECT_3_3 -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("###");
                            r.pattern("###");
                            r.pattern("###");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle rect 3x2
                        case MRecipe.RCT_RECT_3_2 -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("###");
                            r.pattern("###");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle rect 2x3
                        case MRecipe.RCT_RECT_2_3 -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("##");
                            r.pattern("##");
                            r.pattern("##");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle vertical combine
                        case MRecipe.RTC_VERT_COMBINE -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("#");
                            r.pattern(".");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = top
                            var s = itemLookup.getOrThrow(rKey(recipe.items()[1])).value(); // 1 = bottom
                            r.define('#', m);
                            r.define('.', s);

                            r.unlockedBy(getHasName(s), has(s));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle fence
                        case MRecipe.RCT_MESH_FENCE -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("#.#");
                            r.pattern("#.#");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = outer
                            var s = itemLookup.getOrThrow(rKey(recipe.items()[1])).value(); // 1 = inner
                            r.define('#', m);
                            r.define('.', s);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle door
                        case MRecipe.RTC_MESH_DOOR -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("#.");
                            r.pattern("#.");
                            r.pattern("#.");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = right
                            var s = itemLookup.getOrThrow(rKey(recipe.items()[1])).value(); // 1 = left
                            r.define('#', m);
                            r.define('.', s);

                            r.unlockedBy(getHasName(s), has(s));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle door
                        case MRecipe.RTC_MESH_TRAPDOOR -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("..");
                            r.pattern("##");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = bottom
                            var s = itemLookup.getOrThrow(rKey(recipe.items()[1])).value(); // 1 = top
                            r.define('#', m);
                            r.define('.', s);

                            r.unlockedBy(getHasName(s), has(s));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle stairs
                        case MRecipe.RCT_STAIRS -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("#  ");
                            r.pattern("## ");
                            r.pattern("###");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle ladder
                        case MRecipe.RCT_LADDER -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("# #");
                            r.pattern("###");
                            r.pattern("# #");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = middle
                            r.define('#', m);

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle campfire
                        case MRecipe.RCT_CAMPFIRE -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern(" / ");
                            r.pattern("/m/");
                            r.pattern("###");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = fire item
                            r.define('m', m);
                            r.define('/', tKey(comLoc("rods/wooden")));
                            r.define('#', tKey(vanLoc("logs")));

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }

                        //Handle campfire
                        case MRecipe.RCT_COL_TORCH -> {
                            var r = shaped(recipe.category(), itemLookup.getOrThrow(rKey(recipe.result())).value(), recipe.count());

                            //Add group
                            if(recipe.group().isPresent()) r.group(recipe.group().get());

                            r.pattern("m");
                            r.pattern(".");
                            r.pattern("/");

                            var m = itemLookup.getOrThrow(rKey(recipe.items()[0])).value(); // 0 = fire item
                            r.define('m', m);
                            r.define('/', tKey(comLoc("rods/wooden")));
                            r.define('.', tKey(comLoc("coal")));

                            r.unlockedBy(getHasName(m), has(m));
                            r.save(exporter, rId(recipe.id()));
                        }
                    }
                }
            }
        };
    }

    private static TagKey<Item> tKey(Identifier id) {
        return TagKey.create(Registries.ITEM, id);
    }

    private static ResourceKey<Item> rKey(Identifier id) {
        return ResourceKey.create(Registries.ITEM, id);
    }

    private static ResourceKey<Recipe<?>> rId(Identifier id) {
        return ResourceKey.create(Registries.RECIPE, id);
    }

    private static Identifier modLoc(String path) {
        return Identifier.fromNamespaceAndPath(Metallics.MOD_ID, path);
    }

    private static Identifier vanLoc(String path) {
        return Identifier.withDefaultNamespace(path);
    }

    private static Identifier comLoc(String path) {
        return Identifier.fromNamespaceAndPath("c", path);
    }

    @Override
    public @NonNull String getName() {
        return "MRecipeProvider";
    }
}
