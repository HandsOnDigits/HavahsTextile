package com.hod.textile.client.render;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public final class TextileMachineItemExtensions
    implements IClientItemExtensions
{

    private final TextileMachineItemRenderer renderer =
        new TextileMachineItemRenderer();

    @Override
    public BlockEntityWithoutLevelRenderer getCustomRenderer() {
        return renderer;
    }
}
