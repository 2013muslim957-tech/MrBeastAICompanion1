package com.elementx.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Постоянно гасит всю редстоуновую пыль вокруг (радиус 8). */
public class NegativeTorchBlock extends Block {
    private static final VoxelShape SHAPE = Block.box(6, 0, 6, 10, 10, 10);
    private static final int RADIUS = 8;
    private static final int PERIOD = 3;

    public NegativeTorchBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide()) {
            level.scheduleTick(pos, this, 1);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        for (BlockPos p : BlockPos.betweenClosed(
                pos.offset(-RADIUS, -RADIUS, -RADIUS),
                pos.offset(RADIUS, RADIUS, RADIUS))) {
            BlockState s = level.getBlockState(p);
            if (s.is(Blocks.REDSTONE_WIRE) && s.getValue(RedStoneWireBlock.POWER) != 0) {
                level.setBlock(p, s.setValue(RedStoneWireBlock.POWER, 0), 2);
            }
        }
        level.scheduleTick(pos, this, PERIOD);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
