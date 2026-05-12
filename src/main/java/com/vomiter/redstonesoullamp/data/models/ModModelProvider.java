package com.vomiter.redstonesoullamp.data.models;

import com.vomiter.redstonesoullamp.RedStoneSoulLamp;
import com.vomiter.redstonesoullamp.common.block.RedStoneSoulLampBlock;
import com.vomiter.redstonesoullamp.common.registry.ModBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
public class ModModelProvider extends ModelProvider {

    public ModModelProvider(PackOutput output) {
        super(output, RedStoneSoulLamp.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        redstoneSoulLamp(blockModels, ModBlocks.REDSTONE_SOUL_LAMP.get());
    }

    private static void redstoneSoulLamp(BlockModelGenerators blockModels, Block block) {
        Identifier offModel = ModelTemplates.CUBE_ALL.create(
                block,
                TextureMapping.cube(block),
                blockModels.modelOutput
        );

        Identifier onModel = ModelTemplates.CUBE_ALL.create(
                ModelLocationUtils.getModelLocation(block, "_on"),
                TextureMapping.cube(ModBlocks.REDSTONE_SOUL_LAMP.get()),
                blockModels.modelOutput
        );

        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(
                        block,
                        BlockModelGenerators.variant(new Variant(offModel))
                ).with(
                        PropertyDispatch.modify(RedStoneSoulLampBlock.LIT)
                                .select(false, BlockModelGenerators.NOP)
                                .select(true, VariantMutator.MODEL.withValue(onModel))
                )
        );
    }
}