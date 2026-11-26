package com.hod.textile.client;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.TextileBlockEntities;
import com.hod.textile.block.TextileBlocks;
import com.hod.textile.client.render.TextileMachineBlockEntityRenderer;
import com.hod.textile.client.render.TextileMachineItemExtensions;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(
    modid = HavahsTextile.MOD_ID,
    bus = EventBusSubscriber.Bus.MOD,
    value = Dist.CLIENT
)
public final class TextileClientRegistration {

    private TextileClientRegistration() {}

    @SubscribeEvent
    public static void registerRenderers(
        EntityRenderersEvent.RegisterRenderers event
    ) {
        event.registerBlockEntityRenderer(
            TextileBlockEntities.TEXTILE_MACHINE.get(),
            TextileMachineBlockEntityRenderer::new
        );
    }

    @SubscribeEvent
    public static void registerClientExtensions(
        RegisterClientExtensionsEvent event
    ) {
        event.registerItem(
            new TextileMachineItemExtensions(),
            TextileBlocks.TEXTILE_MACHINE_ITEM.get()
        );
    }
}
