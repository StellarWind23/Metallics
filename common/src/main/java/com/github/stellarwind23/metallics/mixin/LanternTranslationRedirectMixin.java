package com.github.stellarwind23.metallics.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Item.class)
abstract class LanternTranslationRedirectMixin {

    @ModifyExpressionValue(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/Item$Properties;effectiveDescriptionId()Ljava/lang/String;"
            )
    )
    private String substituteTranslation(String original) {
        return switch(original) {
            case "block.minecraft.copper_lantern" ->                   "item.metallics.veridian_lantern";
            case "block.minecraft.exposed_copper_lantern" ->           "item.metallics.exposed_veridian_lantern";
            case "block.minecraft.weathered_copper_lantern" ->         "item.metallics.weathered_veridian_lantern";
            case "block.minecraft.oxidized_copper_lantern" ->          "item.metallics.oxidized_veridian_lantern";
            case "block.minecraft.waxed_copper_lantern" ->             "item.metallics.waxed_veridian_lantern";
            case "block.minecraft.waxed_exposed_copper_lantern" ->     "item.metallics.waxed_exposed_veridian_lantern";
            case "block.minecraft.waxed_weathered_copper_lantern" ->   "item.metallics.waxed_weathered_veridian_lantern";
            case "block.minecraft.waxed_oxidized_copper_lantern" ->    "item.metallics.waxed_oxidized_veridian_lantern";
            case "block.minecraft.copper_torch" ->                     "item.metallics.veridian_torch";
            default -> original;
        };
    }
}
