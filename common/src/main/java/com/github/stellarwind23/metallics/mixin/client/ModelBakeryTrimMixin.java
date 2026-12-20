package com.github.stellarwind23.metallics.mixin.client;

import com.github.stellarwind23.metallics.init.Metallics;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.block.model.ItemOverride;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Comparator;
import java.util.List;

@Mixin(ModelBakery.class)
public abstract class ModelBakeryTrimMixin {

    @Unique
    private static final ResourceLocation METALLICS$TRIM_TYPE =
            ResourceLocation.withDefaultNamespace("trim_type");

    // Must match the item_model_index values in data/metallics/trim_material/*.json
    @Unique
    private static final List<TrimEntry> METALLICS$TRIMS = List.of(
            new TrimEntry("exposed_copper",   0.51F),
            new TrimEntry("weathered_copper", 0.52F),
            new TrimEntry("oxidized_copper",  0.53F)
    );

    @Unique
    private record TrimEntry(String name, float index) {}

    @Inject(method = "loadBlockModel", at = @At("RETURN"))
    private void metallics$injectTrimOverrides(ResourceLocation resourceLocation, CallbackInfoReturnable<BlockModel> cir) {
        if (!resourceLocation.getPath().startsWith("item/")) return;

        BlockModel model = cir.getReturnValue();
        if (model == null) return;

        List<ItemOverride> overrides = model.getOverrides();
        boolean hasVanillaTrimOverrides = overrides.stream()
                .flatMap(ItemOverride::getPredicates)
                .anyMatch(p -> METALLICS$TRIM_TYPE.equals(p.getProperty()));
        if (!hasVanillaTrimOverrides) return;

        String itemPath = resourceLocation.getPath(); // e.g. "item/diamond_chestplate"
        for (TrimEntry trim : METALLICS$TRIMS) {
            ResourceLocation childModel = ResourceLocation.fromNamespaceAndPath(
                    Metallics.MOD_ID,
                    itemPath + "_" + trim.name() + "_trim"
            );

            boolean alreadyPresent = overrides.stream()
                    .anyMatch(o -> o.getModel().equals(childModel));
            if (alreadyPresent) continue;

            overrides.add(new ItemOverride(
                    childModel,
                    List.of(new ItemOverride.Predicate(METALLICS$TRIM_TYPE, trim.index()))
            ));
        }

        // Keep trim_type overrides sorted ascending so vanilla picks the largest value <= item_model_index
        overrides.sort(Comparator.comparingDouble(o -> o.getPredicates()
                .filter(p -> METALLICS$TRIM_TYPE.equals(p.getProperty()))
                .mapToDouble(ItemOverride.Predicate::getValue)
                .findFirst()
                .orElse(Double.NEGATIVE_INFINITY)));
    }
}
