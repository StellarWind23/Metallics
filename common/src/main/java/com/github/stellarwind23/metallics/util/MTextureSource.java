package com.github.stellarwind23.metallics.util;

import net.minecraft.resources.ResourceLocation;

//Intended to reference a texture source weather it's a direct path, or uses the textures of another block or item.
public sealed interface MTextureSource {

    //Location
    record Loc(ResourceLocation resourceLocation) implements MTextureSource {}

    //Block Reference
    record BlockR(MBlock<?> mBlock) implements MTextureSource {}

    //Item Reference
    record ItemR(MItem<?> mItem) implements MTextureSource {}

    default ResourceLocation resolve(String prefix) {
        switch(this) {
            case MTextureSource.Loc l -> {return l.resourceLocation;}
            case MTextureSource.BlockR b -> {
                if(b.mBlock.textureOverride().isPresent()) {
                    return b.mBlock.textureOverride().get().withPrefix(prefix);
                } else {
                    ResourceLocation location = MBlock.BLOCKS.inverse().getOrDefault(b.mBlock, ResourceLocation.withDefaultNamespace("null"));
                    assert location != null;
                    return location.withPrefix(prefix);
                }
            }
            case MTextureSource.ItemR i -> {
                if(i.mItem.textureOverride().isPresent()) {
                    return i.mItem.textureOverride().get().withPrefix(prefix);
                } else {
                    ResourceLocation location = MItem.MOD_ITEMS.inverse().getOrDefault(i.mItem, ResourceLocation.withDefaultNamespace("null"));
                    assert location != null;
                    return location.withPrefix(prefix);
                }
            }
        }
    }
}
