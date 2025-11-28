package github.iri.anotherday.core.data;

import github.iri.anotherday.*;
import github.iri.anotherday.core.data.base.*;
import github.iri.anotherday.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.minecraftforge.client.model.generators.*;
import net.minecraftforge.common.data.*;

public class ItemModelGen extends CoreItemGen{
    public ItemModelGen(PackOutput output, ExistingFileHelper exFileHelper){
        super(output, AnotherDay.ID, exFileHelper);
    }

    public ItemModelBuilder basicItem(Item item, ResourceLocation tex){
        return getBuilder(item.toString())
        .parent(new ModelFile.UncheckedModelFile("item/generated"))
        .texture("layer0", tex);
    }

    @Override
    protected void registerModels(){
        basicItem(BlockRegistry.pebbles.get().asItem(), modLoc(BLOCK_FOLDER + "/pebbles_3"));
        basicItem(BlockRegistry.sticks.get().asItem(), modLoc(BLOCK_FOLDER + "/sticks"));
        spawnEgg(ItemRegistry.squirrelSpawnEgg.get());
    }
}
