package com.vomiter.redstonesoullamp.data.loot;

import com.vomiter.mobcivics.Helpers;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModLootTables extends LootTableProvider {

    public ModLootTables(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
        super(packOutput,
                Set.of(
                ),
                List.of(
                        new SubProviderEntry(ModBlockLootTable::new, LootContextParamSets.BLOCK)
                ),
                registries
        );
    }

    protected void validate(Map<ResourceLocation, LootTable> map, ValidationContext validationcontext) {
    }
}
