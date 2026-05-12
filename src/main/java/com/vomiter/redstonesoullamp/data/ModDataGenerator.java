package com.vomiter.redstonesoullamp.data;

import com.vomiter.redstonesoullamp.data.loot.ModLootTables;
import com.vomiter.redstonesoullamp.data.models.ModItemModelProvider;
import com.vomiter.redstonesoullamp.data.models.ModModelProvider;
import com.vomiter.redstonesoullamp.data.recipe.ModRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

public class ModDataGenerator {
    public static void generateServerData(GatherDataEvent.Server event){
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        generator.addProvider(true, new ModLootTables(output, lookupProvider));
        event.createProvider(ModRecipeProvider.Runner::new);
        new ModTagProviders(event);
    }
    public static void generateClientData(GatherDataEvent.Client event){
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        generator.addProvider(true, new ModModelProvider(output));

        for (String locale : ModLangProvider.locales) {
            generator.addProvider(true, new ModLangProvider(output, locale));
        }
        generator.addProvider(true, new ModItemModelProvider(output));
    }


}
