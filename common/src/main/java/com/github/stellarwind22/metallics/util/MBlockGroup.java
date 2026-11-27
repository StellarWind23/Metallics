package com.github.stellarwind22.metallics.util;

public record MBlockGroup(MBlock<?>[] blocks) {

    public MBlockGroup create (MBlock<?>...blocks) {
        return new MBlockGroup(blocks);
    }
}
