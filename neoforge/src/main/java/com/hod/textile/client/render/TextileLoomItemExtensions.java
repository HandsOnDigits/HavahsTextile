package com.hod.textile.client.render;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public final class TextileLoomItemExtensions implements IClientItemExtensions {

    private final TextileLoomItemRenderer renderer =
        new TextileLoomItemRenderer();

    @Override
    public BlockEntityWithoutLevelRenderer getCustomRenderer() {
        return renderer;
    }
}
