package com.vomiter.redstonesoullamp.data.recipe;

import com.vomiter.redstonesoullamp.RedStoneSoulLamp;
import com.vomiter.redstonesoullamp.common.registry.ModItems;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    private static Criterion<InventoryChangeTrigger.TriggerInstance> unlockedBy(ItemPredicate predicate) {
        return InventoryChangeTrigger.TriggerInstance.hasItems(predicate);
    }

    @Override
    protected void buildRecipes() {
        TagKey<Item> soulBase = TagKey.create(
                Registries.ITEM,
                Identifier.withDefaultNamespace("soul_fire_base_blocks")
        );

        ShapedRecipeBuilder.shaped(
                        this.registries.lookupOrThrow(Registries.ITEM),
                        RecipeCategory.MISC,
                        ModItems.REDSTONE_SOUL_LAMP.get()
                )
                .pattern("SRS")
                .pattern("RGR")
                .pattern("SRS")
                .define('S', soulBase)
                .define('G', Items.GLOWSTONE)
                .define('R', Items.REDSTONE)
                .unlockedBy("has_soul_fire_base_blocks", this.has(soulBase)                )
                .save(
                        this.output
                );
    }

    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(
                HolderLookup.Provider registries,
                RecipeOutput output
        ) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public @NotNull String getName() {
            return RedStoneSoulLamp.MOD_ID + " Recipes";
        }
    }
}