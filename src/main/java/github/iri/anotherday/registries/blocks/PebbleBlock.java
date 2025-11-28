package github.iri.anotherday.registries.blocks;

import net.minecraft.core.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.context.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.*;
import net.minecraft.world.phys.shapes.*;

import javax.annotation.*;

public class PebbleBlock extends Block{
    public static final IntegerProperty COUNT = IntegerProperty.create("count", 0, 3);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public PebbleBlock(Properties pProperties){
        super(pProperties.noOcclusion());
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(COUNT, 0));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(FACING, COUNT);
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        BlockState blockstate = pContext.getLevel().getBlockState(pContext.getClickedPos());
        Direction direction = pContext.getHorizontalDirection();
        if (blockstate.is(this)){
            return blockstate.setValue(FACING, direction.getOpposite()).setValue(COUNT, Math.min(3, blockstate.getValue(COUNT) + 1));
        }

        return this.defaultBlockState().setValue(FACING, direction.getOpposite()).setValue(COUNT, Math.min(3, this.defaultBlockState().getValue(COUNT)));
    }

    public boolean canBeReplaced(BlockState pState, BlockPlaceContext pUseContext) {
        return !pUseContext.isSecondaryUseActive() && pUseContext.getItemInHand().is(this.asItem()) && pState.getValue(COUNT) < 3 || super.canBeReplaced(pState, pUseContext);
    }

    @Override
    public BlockState rotate(BlockState blockState, Rotation rotation) {
        return blockState.setValue(FACING, rotation.rotate(blockState.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState blockState, Mirror mirror) {
        return blockState.rotate(mirror.getRotation(blockState.getValue(FACING)));
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext){
        VoxelShape shape = Shapes.empty();
        shape = Shapes.join(shape, Shapes.box(0, 0, 0, 1,0.045, 1), BooleanOp.OR);
        return shape;
    }
}