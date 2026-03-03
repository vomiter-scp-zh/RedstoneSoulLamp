package com.vomiter.redstonesoullamp.common;

import com.vomiter.redstonesoullamp.common.event.CreativeTabEvents;
import net.neoforged.bus.api.IEventBus;

public final class ModEvents {

    public static void init(IEventBus modBus){
        modBus.addListener(CreativeTabEvents::buildContents);
    }

}
