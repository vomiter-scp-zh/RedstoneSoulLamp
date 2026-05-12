package com.vomiter.redstonesoullamp.data.models;

import com.vomiter.redstonesoullamp.RedStoneSoulLamp;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;

public class ModItemModelProvider extends ModelProvider {

    public ModItemModelProvider(PackOutput output) {
        super(output, RedStoneSoulLamp.MOD_ID);
    }

    @Override
    protected void registerModels(@NotNull BlockModelGenerators blockModels, @NotNull ItemModelGenerators itemModels) {
        // 一般 item/generated，貼圖路徑：
        // assets/redstonesoullamp/textures/item/<item_id>.png

        // 範例：
        // flatItem(itemModels, ModItems.SOME_ITEM);

        // Spawn egg 通常不需要你手動產 item model。
        // 如果你有自訂普通物品，再加在這裡。
    }

    private static void flatItem(ItemModelGenerators itemModels, DeferredHolder<@NotNull Item, ? extends @NotNull Item> item) {
        itemModels.generateFlatItem(item.get(), ModelTemplates.FLAT_ITEM);
    }
}