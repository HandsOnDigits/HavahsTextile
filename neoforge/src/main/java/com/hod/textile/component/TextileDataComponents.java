
package com.hod.textile.component;

import com.hod.textile.common.color.TextileColor;
import com.hod.textile.common.design.TextileDesign;
import com.hod.textile.serialization.TextileCodecs;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TextileDataComponents {

    public static final DeferredRegister.DataComponents REGISTRY =
            DeferredRegister.createDataComponents(
                    Registries.DATA_COMPONENT_TYPE,
                    "havahstextile"
            );

    public static final DeferredHolder<
            DataComponentType<?>,
            DataComponentType<TextileDesign>
            > TEXTILE_DESIGN = REGISTRY.registerComponentType(
            "textile_design",
            builder -> builder
                    .persistent(TextileCodecs.DESIGN_CODEC)
                    .networkSynchronized(
                            TextileCodecs.DESIGN_STREAM_CODEC
                    )
    );

    public static final DeferredHolder<
            DataComponentType<?>,
            DataComponentType<TextileColor>
            > THREAD_COLOR = REGISTRY.registerComponentType(
            "thread_color",
            builder -> builder
                    .persistent(TextileCodecs.COLOR_CODEC)
                    .networkSynchronized(
                            TextileCodecs.COLOR_STREAM_CODEC
                    )
    );

    private TextileDataComponents() {
    }
}
