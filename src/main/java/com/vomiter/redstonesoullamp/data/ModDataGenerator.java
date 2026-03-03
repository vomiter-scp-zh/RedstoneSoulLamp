package com.vomiter.redstonesoullamp.data;

import com.vomiter.redstonesoullamp.data.loot.ModLootTables;
import com.vomiter.redstonesoullamp.data.models.ModBlockStateProvider;
import com.vomiter.redstonesoullamp.data.models.ModItemModelProvider;
import com.vomiter.redstonesoullamp.data.recipe.ModRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

public class ModDataGenerator {
    public static void generateData(GatherDataEvent event){
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper helper = event.getExistingFileHelper();
        generator.addProvider(event.includeClient(), new ModBlockStateProvider(output, helper));
        generator.addProvider(event.includeServer(), new ModLootTables(output, lookupProvider));
        generator.addProvider(event.includeServer(), new ModRecipeProvider(output, lookupProvider));
        new ModTagProviders(event);

        for (String locale : ModLangProvider.locales) {
            generator.addProvider(event.includeClient(), new ModLangProvider(output, locale));
        }
        generator.addProvider(event.includeClient(), new ModItemModelProvider(output, helper));
    }
}
