package com.vomiter.redstonesoullamp.common.event;

import com.vomiter.redstonesoullamp.common.registry.ModBlocks;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

public class CreativeTabEvents {

    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        // 原版紅石 tab
        if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(ModBlocks.REDSTONE_SOUL_LAMP.get());
        }
    }
}