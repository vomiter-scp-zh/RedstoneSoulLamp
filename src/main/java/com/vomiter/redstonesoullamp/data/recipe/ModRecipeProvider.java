package com.vomiter.redstonesoullamp.data.recipe;

import com.vomiter.mobcivics.Helpers;
import com.vomiter.redstonesoullamp.common.registry.ModBlocks;
import com.vomiter.redstonesoullamp.common.registry.ModItems;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    private Criterion<InventoryChangeTrigger.TriggerInstance> unlockedBy(ItemPredicate predicate){
        return InventoryChangeTrigger.TriggerInstance.hasItems(predicate);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        var soulBase = TagKey.create(Registries.ITEM, Helpers.minecraftId("soul_fire_base_blocks"));
        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.REDSTONE_SOUL_LAMP.get()
                )
                .pattern("SRS")
                .pattern("RGR")
                .pattern("SRS")
                .define('S', soulBase)
                .define('G', Items.GLOWSTONE)
                .define('R', Items.REDSTONE)
                .unlockedBy("get_soul_base_blocks", unlockedBy(ItemPredicate.Builder.item().of(soulBase).build()))
                .save(recipeOutput, ModBlocks.REDSTONE_SOUL_LAMP.getId());
    }

}
