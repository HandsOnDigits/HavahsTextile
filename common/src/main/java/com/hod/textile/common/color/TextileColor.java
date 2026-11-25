package com.hod.textile.common.color;

import java.util.Objects;

public record TextileColor(String name, int rgb) {

    public TextileColor {
        Objects.requireNonNull(name, "name");

        if (name.isBlank()) {
            throw new IllegalArgumentException("Color name cannot be empty");
        }

        if ((rgb & 0xFF000000) != 0) {
            throw new IllegalArgumentException("RGB must be a 24-bit value");
        }
    }

    public static TextileColor custom(int rgb) {
        return new TextileColor("custom", rgb & 0xFFFFFF);
    }

    public boolean isCustom() {
        return name.equals("custom");
    }
}
