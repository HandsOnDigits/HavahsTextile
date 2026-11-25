package com.hod.textile.common.design;

import com.hod.textile.common.color.TextileColor;

import java.util.List;
import java.util.Objects;

public record TextileDesign(
        TextileColor baseColor,
        List<TextilePattern> patterns
) {
    public static final int DEFAULT_MAX_PATTERNS = 6;

    public TextileDesign {
        Objects.requireNonNull(baseColor, "baseColor");
        patterns = List.copyOf(patterns);

        if (patterns.size() > DEFAULT_MAX_PATTERNS) {
            throw new IllegalArgumentException(
                    "Too many pattern layers: " + patterns.size()
            );
        }
    }

    public TextileDesign withBaseColor(TextileColor color) {
        return new TextileDesign(color, patterns);
    }

    public TextileDesign withPattern(TextilePattern pattern) {
        if (patterns.size() >= DEFAULT_MAX_PATTERNS) {
            throw new IllegalStateException(
                    "Maximum pattern layers reached"
            );
        }

        var updated = new java.util.ArrayList<>(patterns);
        updated.add(Objects.requireNonNull(pattern));

        return new TextileDesign(baseColor, updated);
    }

    public TextileDesign withoutPattern(int index) {
        var updated = new java.util.ArrayList<>(patterns);
        updated.remove(index);

        return new TextileDesign(baseColor, updated);
    }
}
