package com.hod.textile.common.design;

import com.hod.textile.common.color.TextileColor;

import java.util.Objects;

public record TextilePattern(
        String patternId,
        TextileColor color
) {
    public TextilePattern {
        Objects.requireNonNull(patternId, "patternId");
        Objects.requireNonNull(color, "color");

        if (!patternId.matches("[a-z0-9_.-]+:[a-z0-9/._-]+")) {
            throw new IllegalArgumentException(
                    "Pattern ID must be a namespaced identifier"
            );
        }
    }
}
