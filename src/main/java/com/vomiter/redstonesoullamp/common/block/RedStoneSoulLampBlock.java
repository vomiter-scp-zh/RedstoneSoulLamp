package com.vomiter.redstonesoullamp.common.block;

import com.vomiter.mobcivics.api.common.block.IPiglinRepellentBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RedstoneLampBlock;

public class RedStoneSoulLampBlock extends RedstoneLampBlock implements IPiglinRepellentBlock {
    public RedStoneSoulLampBlock(Properties p_55657_) {
        super(p_55657_);
    }

    @Override
    public boolean isRepellent(Level level, BlockPos pos) {
        if(level.getBlockState(pos).getBlock() instanceof RedStoneSoulLampBlock){
            return level.getBlockState(pos).getValue(LIT);
        }
        return false;
    }
}
