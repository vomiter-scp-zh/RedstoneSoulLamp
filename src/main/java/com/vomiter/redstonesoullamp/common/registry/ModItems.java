package com.vomiter.redstonesoullamp.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    static DeferredRegister<Item> ITEMS
            = ModRegistries.createRegistry(Registries.ITEM);

    public static final DeferredHolder<Item, Item> REDSTONE_SOUL_LAMP
            = ITEMS.register(
                    "redstone_soul_lamp",
                    () -> new BlockItem(
                            ModBlocks.REDSTONE_SOUL_LAMP.get(),
                            new Item.Properties()
                    )
    );

}
