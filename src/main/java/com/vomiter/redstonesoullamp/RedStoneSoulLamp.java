package com.vomiter.redstonesoullamp;

import com.mojang.logging.LogUtils;
import com.vomiter.redstonesoullamp.client.ClientModEvents;
import com.vomiter.redstonesoullamp.common.ModEvents;
import com.vomiter.redstonesoullamp.common.registry.ModRegistries;
import com.vomiter.redstonesoullamp.data.ModDataGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.loading.FMLLoader;
import org.slf4j.Logger;

@Mod(RedStoneSoulLamp.MOD_ID)
public class RedStoneSoulLamp
{
    // Define mod mobCivicsId in a common place for everything to reference
    public static final String MOD_ID = "redstonesoullamp";
    public static final Logger LOGGER = LogUtils.getLogger();

    public RedStoneSoulLamp(ModContainer mod, IEventBus modBus) {
        modBus.addListener(this::commonSetup);
        modBus.addListener(ModDataGenerator::generateClientData);
        modBus.addListener(ModDataGenerator::generateServerData);
        ModRegistries.register(modBus);
        mod.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ModEvents.init(modBus);

        if(FMLEnvironment.getDist().isClient()){
            ClientModEvents.init(modBus);
        }
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
        });
    }

}
