package com.vomiter.redstonesoullamp.data.loot;

import com.vomiter.redstonesoullamp.RedStoneSoulLamp;
import com.vomiter.redstonesoullamp.common.registry.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.function.BiConsumer;

public class ModBlockLootTable implements LootTableSubProvider {
    public ModBlockLootTable(HolderLookup.Provider provider) {
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> b) {
        b.accept(
                ResourceKey.create(
                        Registries.LOOT_TABLE,
                        Identifier.fromNamespaceAndPath(RedStoneSoulLamp.MOD_ID,  "blocks/" + ModBlocks.REDSTONE_SOUL_LAMP.getId().getPath())
                )
                , LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(ModBlocks.REDSTONE_SOUL_LAMP.get()))
                                .when(ExplosionCondition.survivesExplosion())
                )
        );
    }
}
