package com.bleedthrough.meatscape.bioindustry;

import com.bleedthrough.meatscape.core.registry.MeatscapeBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

public final class HeartPumpBlockEntity extends HematicNodeBlockEntity {
    public static final int TISSUE_YIELD = 250;
    private int tickCount;
    public HeartPumpBlockEntity(BlockPos pos, BlockState state) { super(MeatscapeBlockEntities.HEART_PUMP.get(), pos, state, 4000); }
    public static void serverTick(net.minecraft.world.level.Level ignored, BlockPos pos, BlockState state, HeartPumpBlockEntity pump) {
        pump.tickCount++;
        if (pump.tickCount % 80 == 0 && pump.hematic() > 0 && pump.level instanceof ServerLevel serverLevel
                && !com.bleedthrough.meatscape.world.data.MeatscapeWorldData.get(serverLevel.getServer()).isPaused()) {
            pump.level.playSound(null, pos, com.bleedthrough.meatscape.core.registry.MeatscapeSounds.HEARTBEAT.get(),
                    net.minecraft.sounds.SoundSource.BLOCKS, 0.9F, 1.0F);
        }
        if (pump.level instanceof ServerLevel) pump.transferForward(state.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING));
    }
}
