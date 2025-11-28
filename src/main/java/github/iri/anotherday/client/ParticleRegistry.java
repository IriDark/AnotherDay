package github.iri.anotherday.client;

import github.iri.anotherday.*;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.*;
import net.minecraftforge.client.event.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.registries.*;
import pro.komaru.tridot.client.gfx.particle.type.*;

public class ParticleRegistry{
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, AnotherDay.ID);

    public static RegistryObject<GenericParticleType> SLEEP = PARTICLES.register("sleep", GenericParticleType::new);

    public static void registerParticleFactory(RegisterParticleProvidersEvent event){
        event.registerSpriteSet(ParticleRegistry.SLEEP.get(), GenericParticleType.Factory::new);
    }

    public static void register(IEventBus eventBus){
        PARTICLES.register(eventBus);
    }
}