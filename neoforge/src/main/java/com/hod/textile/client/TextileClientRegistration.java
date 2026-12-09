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
import com.hod.textile.item.TextileItems;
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

                if (
                    stack.is(TextileItems.WHITE_THREAD.get())
                ) return 0xFFF9FFFE;
                if (
                    stack.is(TextileItems.ORANGE_THREAD.get())
                ) return 0xFFF9801D;
                if (
                    stack.is(TextileItems.MAGENTA_THREAD.get())
                ) return 0xFFC74EBD;
                if (
                    stack.is(TextileItems.LIGHT_BLUE_THREAD.get())
                ) return 0xFF3AB3DA;
                if (
                    stack.is(TextileItems.YELLOW_THREAD.get())
                ) return 0xFFFED83D;
                if (stack.is(TextileItems.LIME_THREAD.get())) return 0xFF80C71F;
                if (stack.is(TextileItems.PINK_THREAD.get())) return 0xFFF38BAA;
                if (stack.is(TextileItems.GRAY_THREAD.get())) return 0xFF474F52;
                if (
                    stack.is(TextileItems.LIGHT_GRAY_THREAD.get())
                ) return 0xFF9D9D97;
                if (stack.is(TextileItems.CYAN_THREAD.get())) return 0xFF169C9C;
                if (
                    stack.is(TextileItems.PURPLE_THREAD.get())
                ) return 0xFF8932B8;
                if (stack.is(TextileItems.BLUE_THREAD.get())) return 0xFF3C44AA;
                if (
                    stack.is(TextileItems.BROWN_THREAD.get())
                ) return 0xFF835432;
                if (
                    stack.is(TextileItems.GREEN_THREAD.get())
                ) return 0xFF5E7C16;
                if (stack.is(TextileItems.RED_THREAD.get())) return 0xFFB02E26;
                if (
                    stack.is(TextileItems.BLACK_THREAD.get())
                ) return 0xFF1D1D21;

                return 0xFFFFFFFF;
            },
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
            TextileItems.BLACK_THREAD.get()
        );
    }
}
