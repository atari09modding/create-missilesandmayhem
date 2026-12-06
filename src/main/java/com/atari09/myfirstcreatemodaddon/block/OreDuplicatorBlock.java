package com.atari09.myfirstcreatemodaddon.block;

import com.atari09.myfirstcreatemodaddon.block.entity.ModBlockEntityTypes;
import com.atari09.myfirstcreatemodaddon.block.entity.OreDuplicatorBlockEntity;
import com.simibubi.create.content.kinetics.base.HorizontalAxisKineticBlock;
import com.simibubi.create.content.kinetics.base.RotatedPillarKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;

public class OreDuplicatorBlock extends RotatedPillarKineticBlock implements IBE<OreDuplicatorBlockEntity> {

    public static final DirectionProperty FACING;

    public OreDuplicatorBlock(Properties properties) {
        super(properties);
    }

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(AXIS);
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
        return face.getAxis() == state.getValue(AXIS);
    }

    @Override
    public Class<OreDuplicatorBlockEntity> getBlockEntityClass() {
        return OreDuplicatorBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends OreDuplicatorBlockEntity> getBlockEntityType() {
        return ModBlockEntityTypes.ORE_DUPLICATOR.get();
    }

    static {
        FACING = BlockStateProperties.HORIZONTAL_FACING;
    }
}
