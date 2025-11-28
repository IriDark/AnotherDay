package github.iri.anotherday.core.level;

import com.google.common.collect.*;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import github.iri.anotherday.*;
import github.iri.anotherday.registries.*;
import github.iri.anotherday.registries.blocks.*;
import net.minecraft.core.*;
import net.minecraft.nbt.*;
import net.minecraft.util.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.levelgen.feature.treedecorators.*;

import java.util.*;
import java.util.stream.*;

public class HollowDecorator extends TreeDecorator{
    public static final Codec<HollowDecorator> CODEC = RecordCodecBuilder.create(instance -> instance.group(
    BlockState.CODEC.fieldOf("target_state").forGetter(config -> config.state),
    Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(config -> config.probability)
    ).apply(instance, HollowDecorator::new));

    private static final Direction WORLDGEN_FACING = Direction.SOUTH;
    private static final Direction[] SPAWN_DIRECTIONS = Direction.Plane.HORIZONTAL.stream().filter((p_202307_) -> p_202307_ != WORLDGEN_FACING.getOpposite()).toArray((p_202297_) -> new Direction[p_202297_]);
    /** Probability to generate a beehive */
    private final float probability;
    private final BlockState state;

    public HollowDecorator(BlockState state, float probability){
        this.probability = probability;
        this.state = state;
    }

    protected TreeDecoratorType<?> type(){
        return LevelGen.HOLLOW_TREE_DECO.get();
    }

    @Override
    public void place(Context pContext){
        RandomSource random = pContext.random();
        if(random.nextFloat() >= this.probability){
            return;
        }

        List<BlockPos> logs = pContext.logs();
        if(logs.isEmpty()){
            return;
        }

        int baseY = logs.stream().mapToInt(BlockPos::getY).min().orElse(logs.get(0).getY());
        List<BlockPos> candidatePositions = logs.stream()
        .filter(pos -> pos.getY() == baseY + 1 || pos.getY() == baseY + 2)
        .collect(Collectors.toList());
        Collections.shuffle(candidatePositions);
        Optional<BlockPos> placementPos = Optional.empty();
        Direction placementDir = null;
        for(BlockPos candidatePos : candidatePositions){
            List<Direction> directions = Lists.newArrayList(WORLDGEN_FACING);
            Collections.shuffle(directions);
            for(Direction direction : directions){
                BlockPos openingPos = candidatePos.relative(direction);
                if(pContext.isAir(openingPos)){
                    placementPos = Optional.of(candidatePos);
                    placementDir = direction;
                    break;
                }
            }

            if(placementPos.isPresent()){
                break;
            }
        }

        if(placementPos.isPresent()){
            BlockPos finalPos = placementPos.get();
            pContext.setBlock(finalPos, this.state.setValue(LogHollowBlock.FACING, placementDir));
            pContext.level().getBlockEntity(finalPos, BlockEntitiesRegistry.HOLLOW_BLOCK_ENTITIES.get()).ifPresent(blockEntity -> {
                int squirrelCount = 1 + random.nextInt(2);
                for(int i = 0; i < squirrelCount; ++i){
                    CompoundTag squirrelData = new CompoundTag();
                    squirrelData.putString("id", EntityTypeRegistry.SQUIRREL.getId().toString());
                    blockEntity.storeSquirrels(squirrelData, random.nextInt(599));
                }
            });
        }
    }
}