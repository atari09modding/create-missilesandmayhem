package com.atari09.missilesandmayhem.block;

import com.atari09.missilesandmayhem.block.entity.LaunchPadBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlock;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class LaunchPadBlock extends KineticBlock implements IBE<LaunchPadBlockEntity> {

    public LaunchPadBlock(Properties properties) {
        super(properties);
    }

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return null;
    }

    @Override
    public Class<LaunchPadBlockEntity> getBlockEntityClass() {
        return LaunchPadBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends LaunchPadBlockEntity> getBlockEntityType() {
        return null;
    }
}
