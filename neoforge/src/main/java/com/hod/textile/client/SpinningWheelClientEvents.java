package com.hod.textile.client;

import com.hod.textile.HavahsTextile;
import com.hod.textile.client.render.SpinningWheelRenderManager;
import com.hod.textile.client.render.TextileLoomRenderManager;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = HavahsTextile.MOD_ID, value = Dist.CLIENT)
public final class SpinningWheelClientEvents {

    private SpinningWheelClientEvents() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        SpinningWheelRenderManager.tick();
        TextileLoomRenderManager.tick();
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        SpinningWheelRenderManager.clear();
        TextileLoomRenderManager.clear();
    }
}
