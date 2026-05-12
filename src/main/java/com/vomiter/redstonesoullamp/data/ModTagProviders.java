package com.vomiter.redstonesoullamp.data;

import com.vomiter.redstonesoullamp.RedStoneSoulLamp;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModTagProviders {
    DataGenerator generator;
    PackOutput output;
    CompletableFuture<HolderLookup.Provider> lookupProvider;
    public ModTagProviders(GatherDataEvent event){
        generator = event.getGenerator();
        output = generator.getPackOutput();
        lookupProvider = event.getLookupProvider();

        var blockTags = new BlockTags();
        var itemTags = new ItemTags(blockTags);
        var entityTags = new EntityTags();
        generator.addProvider(true, blockTags);
        generator.addProvider(true, itemTags);
        generator.addProvider(true, entityTags);

    }

    interface TagUtil<T> {
        ResourceKey<Registry<T>> key();

        default TagKey<T> create(Identifier id){
            return TagKey.create(
                    key(),
                    id
            );
        }

    }

    class EntityTags extends EntityTypeTagsProvider implements TagUtil<EntityType<?>>{
        public EntityTags() {
            super(output, lookupProvider, RedStoneSoulLamp.MOD_ID);
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider lookupProvider) {
        }

        @Override
        public ResourceKey<Registry<EntityType<?>>> key() {
            return Registries.ENTITY_TYPE;
        }
    }


    class BlockTags extends BlockTagsProvider {

        public BlockTags() {
            super(output, lookupProvider, RedStoneSoulLamp.MOD_ID);
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider lookupProvider) {

        }
    }

    class ItemTags extends ItemTagsProvider {
        public ItemTags(BlockTags blockTags) {
            super(output, lookupProvider, RedStoneSoulLamp.MOD_ID);
        }
        static TagKey<Item> create(Identifier id){
            return TagKey.create(
                    Registries.ITEM,
                    id
            );
        }

        @Override
        protected void addTags(HolderLookup.@NotNull Provider p_256380_) {
            //tag(test).add(Items.ACACIA_BOAT);
        }
    }


}
