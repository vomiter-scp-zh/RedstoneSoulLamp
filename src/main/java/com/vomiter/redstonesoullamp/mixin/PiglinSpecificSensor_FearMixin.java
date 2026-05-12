package com.vomiter.redstonesoullamp.mixin;

import com.vomiter.redstonesoullamp.common.block.RedStoneSoulLampBlock;
import com.vomiter.redstonesoullamp.common.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.sensing.PiglinSpecificSensor;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PiglinSpecificSensor.class)
public class PiglinSpecificSensor_FearMixin {
    @Inject(method = "isValidRepellent", at = @At("HEAD"), cancellable = true)
    private static void rssl$addRepellent(ServerLevel level, BlockPos pos, CallbackInfoReturnable<Boolean> cir){
        BlockState blockState = level.getBlockState(pos);
        if(blockState.is(ModBlocks.REDSTONE_SOUL_LAMP)){
            cir.setReturnValue(blockState.getValue(RedStoneSoulLampBlock.LIT));
        }
    }
}
