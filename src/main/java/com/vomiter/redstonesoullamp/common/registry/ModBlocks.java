package com.vomiter.redstonesoullamp.common.registry;

import com.vomiter.redstonesoullamp.common.block.RedStoneSoulLampBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.ToIntFunction;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS
            = ModRegistries.createRegistry(Registries.BLOCK);

    private static ToIntFunction<BlockState> litBlockEmission(int p_50760_) {
        return (p_50763_) -> {
            return p_50763_.getValue(BlockStateProperties.LIT) ? p_50760_ : 0;
        };
    }

    private static Boolean never(BlockState p_50779_, BlockGetter p_50780_, BlockPos p_50781_, EntityType<?> p_50782_) {
        return false;
    }

    private static Boolean always(BlockState p_50810_, BlockGetter p_50811_, BlockPos p_50812_, EntityType<?> p_50813_) {
        return true;
    }


    public static final DeferredHolder<Block, Block> REDSTONE_SOUL_LAMP
            = BLOCKS.register("redstone_soul_lamp", () -> new RedStoneSoulLampBlock(
            BlockBehaviour.Properties.of()
                    .lightLevel(litBlockEmission(10))
                    .strength(0.3F)
                    .sound(SoundType.GLASS)
                    .isValidSpawn(ModBlocks::always)
            )
    );
}
