package github.iri.anotherday.core.data;

import github.iri.anotherday.*;
import github.iri.anotherday.core.data.base.*;
import github.iri.anotherday.registries.*;
import github.iri.anotherday.registries.blocks.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraftforge.client.model.generators.*;
import net.minecraftforge.common.data.*;

import static net.minecraftforge.client.model.generators.ModelProvider.BLOCK_FOLDER;

public class BlockStateGen extends CoreStateGen{

    public BlockStateGen(PackOutput output, ExistingFileHelper exFileHelper){
        super(output, AnotherDay.ID, exFileHelper);
    }

    public void hollowBlock(Block block, ResourceLocation side, ResourceLocation front, ResourceLocation top){
        horizontalBlock(block, side, front, top);
        blockItem(block);
    }

    public ModelFile plane(String name, ResourceLocation all) {
        return models().withExistingParent(name, modLoc(BLOCK_FOLDER + "/plane"))
        .texture("all", all);
    }

    private void stickBlock(Block block) {
        ModelFile normalModel = plane("sticks", modLoc("block/sticks"));
        ModelFile brokenModel = plane("broken_sticks", modLoc("block/broken_sticks"));
        getVariantBuilder(block).forAllStates(state -> {
            boolean isBroken = state.getValue(StickBlock.BROKEN);
            Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
            int x = 0;
            int y;
            switch (facing) {
                case EAST -> y = 90;
                case SOUTH -> y = 180;
                case WEST -> y = 270;
                default -> y = 0;
            }

            var builder = ConfiguredModel.builder()
            .modelFile(normalModel)
            .rotationX(x)
            .rotationY(y);
            if (isBroken) {
                builder.modelFile(brokenModel);
            }

            return builder.build();
        });
    }

    private void pebbleBlock(Block block) {
        getVariantBuilder(block).forAllStates(state -> {
            int count = state.getValue(PebbleBlock.COUNT);
            Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
            int x = 0;
            int y;
            switch (facing) {
                case EAST -> y = 90;
                case SOUTH -> y = 180;
                case WEST -> y = 270;
                default -> y = 0;
            }

            var builder = ConfiguredModel.builder()
            .modelFile(plane("block/pebbles_" + count, modLoc("block/pebbles_" + count)))
            .rotationX(x)
            .rotationY(y);
            return builder.build();
        });
    }

    @Override
    protected void registerStatesAndModels(){
        stickBlock(BlockRegistry.sticks.get());
        pebbleBlock(BlockRegistry.pebbles.get());
        hollowBlock(BlockRegistry.oakHollow.get(), mcLoc(BLOCK_FOLDER + "/oak_log"), modLoc(BLOCK_FOLDER + "/oak_hollow"), mcLoc(BLOCK_FOLDER + "/oak_log_top"));
        hollowBlock(BlockRegistry.spruceHollow.get(), mcLoc(BLOCK_FOLDER + "/spruce_log"), modLoc(BLOCK_FOLDER + "/spruce_hollow"), mcLoc(BLOCK_FOLDER + "/spruce_log_top"));
    }
}