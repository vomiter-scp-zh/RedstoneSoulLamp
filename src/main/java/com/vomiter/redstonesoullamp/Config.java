package com.vomiter.redstonesoullamp;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = RedStoneSoulLamp.MOD_ID)
public class Config
{
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    // spec value（內部使用）
    private static final ModConfigSpec.BooleanValue LIT_SOUL_REDSTONE_LAMP_COUNTS_AS_SOUL_SPEED_BLOCK_SPEC;

    // 外露快取值（runtime 直接讀這個）
    public static boolean LIT_SOUL_REDSTONE_LAMP_COUNTS_AS_SOUL_SPEED_BLOCK = true;

    static {
        BUILDER.push("soul_speed");

        LIT_SOUL_REDSTONE_LAMP_COUNTS_AS_SOUL_SPEED_BLOCK_SPEC = BUILDER
                .comment("If true, a lit Soul Redstone Lamp is treated as a valid block for Soul Speed.")
                .define("litSoulRedstoneLampAsSoulSpeedBlock", true);

        BUILDER.pop();
    }

    public static final ModConfigSpec SPEC = BUILDER.build();

    @SubscribeEvent
    static void onLoad(final ModConfigEvent.Loading event)
    {
        if (event.getConfig().getSpec() != SPEC) return;

        LIT_SOUL_REDSTONE_LAMP_COUNTS_AS_SOUL_SPEED_BLOCK =
                LIT_SOUL_REDSTONE_LAMP_COUNTS_AS_SOUL_SPEED_BLOCK_SPEC.get();
    }

    @SubscribeEvent
    static void onReload(final ModConfigEvent.Reloading event)
    {
        if (event.getConfig().getSpec() != SPEC) return;

        LIT_SOUL_REDSTONE_LAMP_COUNTS_AS_SOUL_SPEED_BLOCK =
                LIT_SOUL_REDSTONE_LAMP_COUNTS_AS_SOUL_SPEED_BLOCK_SPEC.get();
    }
}