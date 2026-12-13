package com.github.stellarwind23.metallics.util;

public record StrPair(float Strength1, float Strength2) {

    public static StrPair of(float strength) {
        return new StrPair(strength, strength);
    }

    public StrPair multi(StrPair other) {
        return new StrPair(this.Strength1 * other.Strength1, this.Strength2 * other.Strength2);
    }

    public StrPair multi(float multiplier) {
        return new StrPair(this.Strength1 * multiplier, this.Strength2 * multiplier);
    }
}
