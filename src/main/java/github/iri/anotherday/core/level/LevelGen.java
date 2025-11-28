package github.iri.anotherday.core.level;

import github.iri.anotherday.*;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.treedecorators.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.registries.*;

public class LevelGen{
    public static final DeferredRegister<TreeDecoratorType<?>> TREE_DECO = DeferredRegister.create(ForgeRegistries.TREE_DECORATOR_TYPES, AnotherDay.ID);

    public static final RegistryObject<TreeDecoratorType<HollowDecorator>> HOLLOW_TREE_DECO = TREE_DECO.register("hollow_tree_decorator", () -> new TreeDecoratorType<>(HollowDecorator.CODEC));

    public static void init(IEventBus eventBus){
        TREE_DECO.register(eventBus);
    }
}
