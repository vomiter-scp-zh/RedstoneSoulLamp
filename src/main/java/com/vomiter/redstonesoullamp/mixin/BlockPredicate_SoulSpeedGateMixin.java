package com.vomiter.redstonesoullamp.mixin;

import com.vomiter.redstonesoullamp.Config;
import com.vomiter.redstonesoullamp.common.block.RedStoneSoulLampBlock;
import com.vomiter.redstonesoullamp.common.registry.ModBlocks;
import net.minecraft.advancements.criterion.BlockPredicate;
import net.minecraft.core.HolderSet;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.sensing.PiglinSpecificSensor;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockPredicate.class)
public abstract class BlockPredicate_SoulSpeedGateMixin {

    @Inject(
        method = "matchesState(Lnet/minecraft/world/level/block/state/BlockState;)Z",
        at = @At("RETURN"),
        cancellable = true
    )
    private void extendSoulSpeedBlocks(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        // 原本已經 true 就不要動（避免任何副作用）
        if (cir.getReturnValueZ()) return;

        // 你的 config gate
        if (!Config.LIT_SOUL_REDSTONE_LAMP_COUNTS_AS_SOUL_SPEED_BLOCK) return;

        BlockPredicate self = (BlockPredicate) (Object) this;

        // 必須真的有 blocks 條件；否則這不是 "blocks: #tag" 那條路徑
        var opt = self.blocks();
        if (opt.isEmpty()) return;

        HolderSet<?> set = opt.get();

        // 只針對 #minecraft:soul_speed_blocks 做擴充
        if (!isSoulSpeedBlocks(set)) return;
        if (!state.is(ModBlocks.REDSTONE_SOUL_LAMP.get())) return;
        if(!state.getValue(RedStoneSoulLampBlock.LIT)) return;
        cir.setReturnValue(true);

    }

    private static boolean isSoulSpeedBlocks(HolderSet<?> set) {
        // Mojmap 1.21.x 通常有 HolderSet.Named（tag-backed）
        if (set instanceof HolderSet.Named<?> named) {
            return named.key() == BlockTags.SOUL_SPEED_BLOCKS;
        }
        return false;
    }
}