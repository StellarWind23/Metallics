package com.github.stellarwind23.metallics.mixin.client;

import com.github.stellarwind23.metallics.init.Metallics;
import com.mojang.math.Transformation;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.select.TrimMaterialProperty;
import net.minecraft.client.resources.model.ClientItemInfoLoader;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Mixin(ClientItemInfoLoader.class)
public abstract class ClientItemInfoLoaderTrimMixin {

    @Unique
    private static final List<String> METALLICS$TRIMS = List.of(
            "exposed_copper",
            "weathered_copper",
            "oxidized_copper"
    );

    @Inject(method = "scheduleLoad", at = @At("RETURN"), cancellable = true)
    private static void metallics$injectTrimCases(
            CallbackInfoReturnable<CompletableFuture<ClientItemInfoLoader.LoadedClientInfos>> cir
    ) {
        cir.setReturnValue(cir.getReturnValue().thenApply(loaded -> {
            Map<Identifier, ClientItem> updated = new HashMap<>(loaded.contents());

            updated.replaceAll((itemId, clientItem) -> {
                if (!(clientItem.model() instanceof SelectItemModel.Unbaked(
                        Optional<Transformation> transformation,
                        SelectItemModel.UnbakedSwitch<?, ?> unbakedSwitch,
                        Optional<ItemModel.Unbaked> fallback
                ))) {
                    return clientItem;
                }
                if (!(unbakedSwitch.property() instanceof TrimMaterialProperty)) {
                    return clientItem;
                }

                @SuppressWarnings("unchecked")
                SelectItemModel.UnbakedSwitch<TrimMaterialProperty, ResourceKey<TrimMaterial>> trimSwitch =
                        (SelectItemModel.UnbakedSwitch<TrimMaterialProperty, ResourceKey<TrimMaterial>>) unbakedSwitch;

                List<SelectItemModel.SwitchCase<ResourceKey<TrimMaterial>>> cases =
                        new ArrayList<>(trimSwitch.cases());

                String itemPath = "item/" + itemId.getPath(); // e.g. "item/diamond_chestplate"
                boolean changed = false;

                for (String trimName : METALLICS$TRIMS) {
                    ResourceKey<TrimMaterial> trimKey = ResourceKey.create(
                            Registries.TRIM_MATERIAL,
                            Identifier.fromNamespaceAndPath(Metallics.MOD_ID, trimName)
                    );

                    boolean alreadyPresent = cases.stream()
                            .anyMatch(c -> c.values().contains(trimKey));
                    if (alreadyPresent) continue;

                    Identifier childModel = Identifier.fromNamespaceAndPath(
                            Metallics.MOD_ID,
                            itemPath + "_" + trimName + "_trim"
                    );
                    cases.add(new SelectItemModel.SwitchCase<>(
                            List.of(trimKey),
                            new CuboidItemModelWrapper.Unbaked(childModel, Optional.empty(), List.of())
                    ));
                    changed = true;
                }

                if (!changed) {
                    return clientItem;
                }

                SelectItemModel.Unbaked newSelect = new SelectItemModel.Unbaked(
                        transformation,
                        new SelectItemModel.UnbakedSwitch<>(trimSwitch.property(), cases),
                        fallback
                );
                return new ClientItem(newSelect, clientItem.properties());
            });

            return new ClientItemInfoLoader.LoadedClientInfos(updated);
        }));
    }
}
