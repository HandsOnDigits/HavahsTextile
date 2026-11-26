package com.hod.textile.client;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.TextileBlockEntities;
import com.hod.textile.client.render.TextileMachineBlockEntityRenderer;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(
        modid = HavahsTextile.MOD_ID,
        bus = EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public final class TextileClientRegistration {

    private TextileClientRegistration() {
    }

    @SubscribeEvent
    public static void registerRenderers(
            EntityRenderersEvent.RegisterRenderers event
    ) {
        event.registerBlockEntityRenderer(
                TextileBlockEntities.TEXTILE_MACHINE.get(),
                TextileMachineBlockEntityRenderer::new
        );
    }
}