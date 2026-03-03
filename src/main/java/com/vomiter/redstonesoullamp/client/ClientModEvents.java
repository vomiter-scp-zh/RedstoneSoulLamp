package com.vomiter.redstonesoullamp.client;


import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public final class ClientModEvents {
    public static void init(IEventBus modBus){
        modBus.addListener(ClientModEvents::onRegisterRenderers);
    }

    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
    }

}
