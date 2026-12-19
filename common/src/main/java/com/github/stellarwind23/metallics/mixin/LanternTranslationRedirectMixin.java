package com.github.stellarwind23.metallics.mixin;

import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
abstract class LanternTranslationRedirectMixin {

    @Inject(
            method = "getOrCreateDescriptionId",
            at = @At(value = "RETURN"),
            cancellable = true)
    private void substituteTranslation(CallbackInfoReturnable<String> cir) {
        var s = switch(cir.getReturnValue()) {
            case "block.minecraft.copper_lantern" ->                   "item.metallics.veridian_lantern";
            case "block.minecraft.exposed_copper_lantern" ->           "item.metallics.exposed_veridian_lantern";
            case "block.minecraft.weathered_copper_lantern" ->         "item.metallics.weathered_veridian_lantern";
            case "block.minecraft.oxidized_copper_lantern" ->          "item.metallics.oxidized_veridian_lantern";
            case "block.minecraft.waxed_copper_lantern" ->             "item.metallics.waxed_veridian_lantern";
            case "block.minecraft.waxed_exposed_copper_lantern" ->     "item.metallics.waxed_exposed_veridian_lantern";
            case "block.minecraft.waxed_weathered_copper_lantern" ->   "item.metallics.waxed_weathered_veridian_lantern";
            case "block.minecraft.waxed_oxidized_copper_lantern" ->    "item.metallics.waxed_oxidized_veridian_lantern";
            default -> cir.getReturnValue();
        };
        if(!s.equals(cir.getReturnValue())) cir.setReturnValue(s);
    }
}
