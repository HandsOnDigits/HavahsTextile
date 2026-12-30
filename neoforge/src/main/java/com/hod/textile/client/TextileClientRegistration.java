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
import com.hod.textile.common.color.TextileColors;
import com.hod.textile.item.TextileItems;
import com.hod.textile.item.TextileThreadColors;
import com.hod.textile.menu.TextileMenus;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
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

    @SubscribeEvent
    public static void registerItemColors(
        RegisterColorHandlersEvent.Item event
    ) {
        event.register(
            (stack, tintIndex) -> {
                if (tintIndex != 0) {
                    return 0xFFFFFFFF;
                }

                return TextileThreadColors.getColor(stack)
                    .or(() -> TextileThreadColors.getFabricColor(stack))
                    .map(TextileColors::toArgb)
                    .orElse(0xFFFFFFFF);
            },

            // Coloured thread
            TextileItems.WHITE_THREAD.get(),
            TextileItems.ORANGE_THREAD.get(),
            TextileItems.MAGENTA_THREAD.get(),
            TextileItems.LIGHT_BLUE_THREAD.get(),
            TextileItems.YELLOW_THREAD.get(),
            TextileItems.LIME_THREAD.get(),
            TextileItems.PINK_THREAD.get(),
            TextileItems.GRAY_THREAD.get(),
            TextileItems.LIGHT_GRAY_THREAD.get(),
            TextileItems.CYAN_THREAD.get(),
            TextileItems.PURPLE_THREAD.get(),
            TextileItems.BLUE_THREAD.get(),
            TextileItems.BROWN_THREAD.get(),
            TextileItems.GREEN_THREAD.get(),
            TextileItems.RED_THREAD.get(),
            TextileItems.BLACK_THREAD.get(),

            // Coloured fabric
            TextileItems.WHITE_FABRIC.get(),
            TextileItems.ORANGE_FABRIC.get(),
            TextileItems.MAGENTA_FABRIC.get(),
            TextileItems.LIGHT_BLUE_FABRIC.get(),
            TextileItems.YELLOW_FABRIC.get(),
            TextileItems.LIME_FABRIC.get(),
            TextileItems.PINK_FABRIC.get(),
            TextileItems.GRAY_FABRIC.get(),
            TextileItems.LIGHT_GRAY_FABRIC.get(),
            TextileItems.CYAN_FABRIC.get(),
            TextileItems.PURPLE_FABRIC.get(),
            TextileItems.BLUE_FABRIC.get(),
            TextileItems.BROWN_FABRIC.get(),
            TextileItems.GREEN_FABRIC.get(),
            TextileItems.RED_FABRIC.get(),
            TextileItems.BLACK_FABRIC.get()
        );

        event.register(
            (stack, tintIndex) -> {
                if (tintIndex != 1) {
                    return 0xFFFFFFFF;
                }

                return TextileThreadColors.getSewingThreadColor(stack)
                    .map(TextileColors::toArgb)
                    .orElse(0xFFFFFFFF);
            },

            // Coloured sewing thread
            TextileItems.WHITE_SEWING_THREAD.get(),
            TextileItems.ORANGE_SEWING_THREAD.get(),
            TextileItems.MAGENTA_SEWING_THREAD.get(),
            TextileItems.LIGHT_BLUE_SEWING_THREAD.get(),
            TextileItems.YELLOW_SEWING_THREAD.get(),
            TextileItems.LIME_SEWING_THREAD.get(),
            TextileItems.PINK_SEWING_THREAD.get(),
            TextileItems.GRAY_SEWING_THREAD.get(),
            TextileItems.LIGHT_GRAY_SEWING_THREAD.get(),
            TextileItems.CYAN_SEWING_THREAD.get(),
            TextileItems.PURPLE_SEWING_THREAD.get(),
            TextileItems.BLUE_SEWING_THREAD.get(),
            TextileItems.BROWN_SEWING_THREAD.get(),
            TextileItems.GREEN_SEWING_THREAD.get(),
            TextileItems.RED_SEWING_THREAD.get(),
            TextileItems.BLACK_SEWING_THREAD.get()
        );
    }
}
