package com.vomiter.redstonesoullamp.common.registry;

import com.vomiter.redstonesoullamp.RedStoneSoulLamp;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, RedStoneSoulLamp.MOD_ID);

    public static final DeferredHolder<@NotNull Item, @NotNull BlockItem> REDSTONE_SOUL_LAMP =
            ITEMS.register("redstone_soul_lamp", registryName -> new BlockItem(
                    ModBlocks.REDSTONE_SOUL_LAMP.get(),
                    new Item.Properties()
                            .setId(ResourceKey.create(Registries.ITEM, registryName))
            ));
}