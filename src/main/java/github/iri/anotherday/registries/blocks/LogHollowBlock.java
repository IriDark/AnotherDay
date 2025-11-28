package github.iri.anotherday.registries.blocks;

import github.iri.anotherday.client.*;
import github.iri.anotherday.registries.*;
import github.iri.anotherday.registries.blocks.entities.*;
import github.iri.anotherday.registries.blocks.entities.HollowBlockEntity.*;
import net.minecraft.core.*;
import net.minecraft.util.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.boss.wither.*;
import net.minecraft.world.entity.item.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.entity.vehicle.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.parameters.*;
import pro.komaru.tridot.client.gfx.particle.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.common.registry.block.entity.*;
import pro.komaru.tridot.util.*;
import pro.komaru.tridot.util.math.*;

import javax.annotation.*;
import java.util.*;

public class LogHollowBlock extends BaseEntityBlock{
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public LogHollowBlock(Properties pProperties){
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public BlockState rotate(BlockState blockState, net.minecraft.world.level.block.Rotation rotation) {
        return blockState.setValue(FACING, rotation.rotate(blockState.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState blockState, net.minecraft.world.level.block.Mirror mirror) {
        return blockState.rotate(mirror.getRotation(blockState.getValue(FACING)));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(FACING);
    }

    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        Direction direction = pContext.getHorizontalDirection();
        return this.defaultBlockState().setValue(FACING, direction.getOpposite());
    }

    public RenderShape getRenderShape(BlockState pState) {
        return RenderShape.MODEL;
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new HollowBlockEntity(pPos, pState);
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
        return TickableBlockEntity.getTickerHelper();
    }

    @Override
    public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom){
        super.animateTick(pState, pLevel, pPos, pRandom);
        if(pLevel.getBlockEntity(pPos) instanceof HollowBlockEntity hollow){
            if(!hollow.isEmpty() && Tmp.rnd.fiftyFifty()) {
                ParticleBuilder.create(ParticleRegistry.SLEEP)
                .setVelocity(0, 0.0325, 0)
                .randomOffset(0.5, 0)
                .setLifetime(35)
                .setScaleData(GenericParticleData.create(0.075f, 0.095f, 0).setEasing(Interp.sine).build())
                .setTransparencyData(GenericParticleData.create(0.75f, 0.5f, 0).setEasing(Interp.sine).build())
                .disablePhysics()
                .spawn(pLevel, pPos.getX()  + 0.5f, pPos.getY() + 1, pPos.getZ() + 0.5f);
            }
        }
    }

    public List<ItemStack> getDrops(BlockState pState, LootParams.Builder pParams) {
        Entity entity = pParams.getOptionalParameter(LootContextParams.THIS_ENTITY);
        if (entity instanceof PrimedTnt || entity instanceof Creeper || entity instanceof WitherSkull || entity instanceof WitherBoss || entity instanceof MinecartTNT) {
            BlockEntity blockentity = pParams.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
            if (blockentity instanceof HollowBlockEntity home) {
                home.emptyHollow(null, pState, ReleaseStatus.EMERGENCY);
            }
        }

        return super.getDrops(pState, pParams);
    }

    /**
     * Update the provided state given the provided neighbor direction and neighbor state, returning a new state.
     * For example, fences make their connections to the passed in state if possible, and wet concrete powder immediately
     * returns its solidified counterpart.
     * Note that this method should ideally consider only the specific direction passed in.
     */
    public BlockState updateShape(BlockState pState, Direction pFacing, BlockState pFacingState, LevelAccessor pLevel, BlockPos pCurrentPos, BlockPos pFacingPos) {
        if (pLevel.getBlockState(pFacingPos).getBlock() instanceof FireBlock) {
            BlockEntity blockentity = pLevel.getBlockEntity(pCurrentPos);
            if (blockentity instanceof HollowBlockEntity home) {
                home.emptyHollow(null, pState, ReleaseStatus.EMERGENCY);
            }
        }

        return super.updateShape(pState, pFacing, pFacingState, pLevel, pCurrentPos, pFacingPos);
    }
}