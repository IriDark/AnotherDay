package github.iri.anotherday.registries;

import github.iri.anotherday.*;
import github.iri.anotherday.registries.blocks.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.registries.*;

import java.util.function.*;

import static github.iri.anotherday.registries.ItemRegistry.BLOCK_ITEMS;

public class BlockRegistry{
    public static final DeferredRegister<Block> BLOCK = DeferredRegister.create(ForgeRegistries.BLOCKS, AnotherDay.ID);
    public static RegistryObject<Block> oakHollow, spruceHollow, sticks, pebbles;

    public static void load(IEventBus eventBus){
        oakHollow = registerBlock("oak_hollow", () -> new LogHollowBlock(Properties.of().instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
        spruceHollow = registerBlock("spruce_hollow", () -> new LogHollowBlock(Properties.of().instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
        sticks = registerBlock("sticks", () -> new StickBlock(Properties.of().instrument(NoteBlockInstrument.BANJO).strength(0.5F).sound(SoundType.WOOD).ignitedByLava()));
        pebbles = registerBlock("pebbles", () -> new PebbleBlock(Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.5F).sound(SoundType.STONE)));
        BLOCK.register(eventBus);
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block, Supplier<? extends Item> item){
        RegistryObject<T> toReturn = BLOCK.register(name, block);
        BLOCK_ITEMS.register(name, item);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block){
        RegistryObject<T> toReturn = BLOCK.register(name, block);
        BLOCK_ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }
}
