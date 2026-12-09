package com.hod.textile.client;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.TextileBlockEntities;
import com.hod.textile.block.TextileBlocks;
import com.hod.textile.client.render.SpinningWheelBlockEntityRenderer;
import com.hod.textile.client.render.SpinningWheelItemExtensions;
import com.hod.textile.client.render.SpinningWheelRenderManager;
import com.hod.textile.client.render.TextileLoomBlockEntityRenderer;
import com.hod.textile.client.render.TextileLoomItemExtensions;
import com.hod.textile.client.render.TextileLoomRenderManager;
import com.hod.textile.client.screen.SpinningWheelScreen;
import com.hod.textile.client.screen.TextileLoomScreen;
import com.hod.textile.menu.TextileMenus;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = HavahsTextile.MOD_ID, value = Dist.CLIENT)
public final class TextileClientRegistration {

    private TextileClientRegistration() {}

    @SubscribeEvent
    public static void registerRenderers(
        EntityRenderersEvent.RegisterRenderers event
    ) {
        event.registerBlockEntityRenderer(
            TextileBlockEntities.TEXTILE_LOOM.get(),
            TextileLoomBlockEntityRenderer::new
        );

        event.registerBlockEntityRenderer(
            TextileBlockEntities.SPINNING_WHEEL.get(),
            SpinningWheelBlockEntityRenderer::new
        );
    }

    @SubscribeEvent
    public static void registerClientExtensions(
        RegisterClientExtensionsEvent event
    ) {
        event.registerItem(
            new TextileLoomItemExtensions(),
            TextileBlocks.TEXTILE_LOOM_ITEM.get()
        );

        event.registerItem(
            new SpinningWheelItemExtensions(),
            TextileBlocks.SPINNING_WHEEL_ITEM.get()
        );
    }

    @SubscribeEvent
    public static void registerMenuScreens(RegisterMenuScreensEvent event) {
        event.register(
            TextileMenus.SPINNING_WHEEL.get(),
            SpinningWheelScreen::new
        );

        event.register(TextileMenus.TEXTILE_LOOM.get(), TextileLoomScreen::new);
    }

    @SubscribeEvent
    public static void registerReloadListeners(
        RegisterClientReloadListenersEvent event
    ) {
        event.registerReloadListener(
            (ResourceManagerReloadListener) resourceManager -> {
                SpinningWheelRenderManager.clear();
                TextileLoomRenderManager.clear();
            }
        );
    }
}
