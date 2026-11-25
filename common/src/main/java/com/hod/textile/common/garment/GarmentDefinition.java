package com.hod.textile.common.garment;

import java.util.Objects;

public record GarmentDefinition(
        String id,
        String displayName,
        GarmentSlot slot,
        GarmentType type,
        boolean supportsPatterns
) {
    public GarmentDefinition {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        Objects.requireNonNull(slot, "slot");
        Objects.requireNonNull(type, "type");

        if (!id.matches("[a-z0-9_.-]+:[a-z0-9/._-]+")) {
            throw new IllegalArgumentException(
                    "Garment ID must be a namespaced identifier"
            );
        }

        if (displayName.isBlank()) {
            throw new IllegalArgumentException(
                    "Display name cannot be empty"
            );
        }
    }
}
