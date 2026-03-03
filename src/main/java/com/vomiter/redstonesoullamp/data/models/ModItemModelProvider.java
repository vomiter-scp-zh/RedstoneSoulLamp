package com.vomiter.redstonesoullamp.data.models;

import com.vomiter.mobcivics.Helpers;
import com.vomiter.redstonesoullamp.RedStoneSoulLamp;
import com.vomiter.redstonesoullamp.common.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, RedStoneSoulLamp.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // ===== Spawn Eggs =====

        // 你如果還有一般物品也可以加：
        // basicItem(ModItems.SOME_ITEM.get());
    }

    @SuppressWarnings("unused")
    private void simpleGenerated(DeferredHolder<Item, Item> item, String texturePath) {
        // 需要時可用：item/generated + 自訂貼圖
        ModelFile parent = new ModelFile.UncheckedModelFile(mcLoc("item/generated"));
        getBuilder(item.getId().getPath())
                .parent(parent)
                .texture("layer0", Helpers.undeadVariantsId( "item/" + texturePath));
    }
}
