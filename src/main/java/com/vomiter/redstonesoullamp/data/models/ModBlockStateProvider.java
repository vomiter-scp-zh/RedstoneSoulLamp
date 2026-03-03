package com.vomiter.redstonesoullamp.data.models;

import com.vomiter.redstonesoullamp.RedStoneSoulLamp;
import com.vomiter.mobcivics.Helpers;
import com.vomiter.redstonesoullamp.common.block.RedStoneSoulLampBlock;
import com.vomiter.redstonesoullamp.common.registry.ModBlocks;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStateProvider extends BlockStateProvider {
    ExistingFileHelper existingFileHelper;
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, RedStoneSoulLamp.MOD_ID, exFileHelper);
        this.existingFileHelper =exFileHelper;

    }

    private void trackTexture(String namespace, String pathNoExt) {
        existingFileHelper.trackGenerated(
                Helpers.id(namespace, pathNoExt),
                PackType.CLIENT_RESOURCES,
                ".png",
                "textures"
        );
    }
    private void trackTexture(String pathNoExt){
        trackTexture(RedStoneSoulLamp.MOD_ID, pathNoExt);
    }

    private void trackModel(String namespace, String pathNoExt) {
        existingFileHelper.trackGenerated(
                Helpers.id(namespace, pathNoExt),
                PackType.CLIENT_RESOURCES,
                ".json",
                "models"
        );
    }
    private void trackModel(String pathNoExt){
        trackModel(RedStoneSoulLamp.MOD_ID, pathNoExt);
    }

    @Override
    protected void registerStatesAndModels() {
        // ===== textures =====
        trackTexture("block/redstone_soul_lamp");
        trackTexture("block/redstone_soul_lamp_on");

        // ===== models =====
        ModelFile offModel = models()
                .cubeAll("redstone_soul_lamp", modLoc("block/redstone_soul_lamp"));
        ModelFile onModel = models()
                .cubeAll("redstone_soul_lamp_on", modLoc("block/redstone_soul_lamp_on"));

        trackModel("block/redstone_soul_lamp");
        trackModel("block/redstone_soul_lamp_on");

        // ===== blockstates (LIT only) =====
        getVariantBuilder(ModBlocks.REDSTONE_SOUL_LAMP.get())
                .forAllStates(state -> {
                    boolean lit = state.getValue(RedStoneSoulLampBlock.LIT);
                    return ConfiguredModel.builder()
                            .modelFile(lit ? onModel : offModel)
                            .build();
                });

        // ===== item model =====
        itemModels()
                .withExistingParent("redstone_soul_lamp", modLoc("block/redstone_soul_lamp"));
    }

    private ModelFile orientableModel(String name, ResourceLocation front, ResourceLocation side, ResourceLocation top) {
        return models()
                .withExistingParent("block/" + name, mcLoc("block/orientable"))
                .texture("front", front)
                .texture("side", side)
                .texture("top",  top);
    }

    private static int yFromHorizontal(Direction dir) {
        return switch (dir) {
            case NORTH -> 0;
            case EAST  -> 90;
            case SOUTH -> 180;
            case WEST  -> 270;
            default -> 0;
        };
    }

}
