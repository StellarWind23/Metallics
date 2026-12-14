package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.ResourceLocation;

public sealed interface MTextureSource {

    //Location
    record Loc(ResourceLocation resourceLocation) implements MTextureSource {}

    //Block Reference
    record BlockR(MBlock<?> mBlock) implements MTextureSource {}

    //Item Reference
    record ItemR(MItem<?> mItem) implements MTextureSource {}

    default ResourceLocation resolve() {
        switch(this) {
            case MTextureSource.Loc l -> {return l.resourceLocation;}
            case MTextureSource.BlockR b -> {
                if(b.mBlock.textureOverride().isPresent()) {
                    return b.mBlock.textureOverride().get().withPrefix("block/");
                } else {
                    ResourceLocation location = MBlock.BLOCKS.inverse().getOrDefault(b.mBlock, ResourceLocation.withDefaultNamespace("null"));
                    assert location != null;
                    return location.withPrefix("block/");
                }
            }
            case MTextureSource.ItemR i -> {
                if(i.mItem.textureOverride().isPresent()) {
                    return i.mItem.textureOverride().get().withPrefix("item/");
                } else {
                    ResourceLocation location = MItem.MOD_ITEMS.inverse().getOrDefault(i.mItem, ResourceLocation.withDefaultNamespace("null"));
                    assert location != null;
                    return location.withPrefix("item/");
                }
            }
        }
    }
}
