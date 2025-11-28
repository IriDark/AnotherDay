package github.iri.anotherday.core.mixin;

import github.iri.anotherday.registries.entities.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.animal.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(Fox.class)
public class FoxMixin{

    @Inject(at = @At("HEAD"), method = "registerGoals")
    protected void registerGoals(CallbackInfo ci){
        anotherday$self().goalSelector.addGoal(0, new NearestAttackableTargetGoal<>(anotherday$self(), Animal.class, 10, false, false, (p_28604_) -> p_28604_ instanceof Squirrel));

    }

    @Unique
    public Fox anotherday$self() {
        return (Fox) ((Object) this);
    }
}
