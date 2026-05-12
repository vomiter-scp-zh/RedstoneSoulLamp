package com.vomiter.redstonesoullamp.common.registry;

import com.vomiter.redstonesoullamp.common.block.RedStoneSoulLampBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.function.ToIntFunction;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            ModRegistries.createRegistry(Registries.BLOCK);

    private static ToIntFunction<BlockState> litBlockEmission(int light) {
        return state -> state.getValue(BlockStateProperties.LIT) ? light : 0;
    }

    private static Boolean always(BlockState state, BlockGetter level, BlockPos pos, EntityType<?> entityType) {
        return true;
    }

    public static final DeferredHolder<@NotNull Block, @NotNull RedStoneSoulLampBlock> REDSTONE_SOUL_LAMP =
            BLOCKS.register("redstone_soul_lamp", registryName -> new RedStoneSoulLampBlock(
                    BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK, registryName))
                            .lightLevel(litBlockEmission(10))
                            .strength(0.3F)
                            .sound(SoundType.GLASS)
                            .isValidSpawn(ModBlocks::always)
            ));
}