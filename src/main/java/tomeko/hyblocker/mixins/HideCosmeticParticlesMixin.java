package tomeko.hyblocker.mixins;

import net.hypixel.data.type.GameType;
//? if 1.8.9 {
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.EnumParticleTypes;
import java.util.EnumSet;
import java.util.Set;
import org.spongepowered.asm.mixin.Unique;
//?} else {
/*import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
*///?}
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if fabric
//import tomeko.hyblocker.config.FeatureData;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.utils.HypixelPackets;

@Mixin(
        //? if 1.8.9
        EffectRenderer.class
        //? else
        //ParticleEngine.class
)
abstract class HideCosmeticParticlesMixin {
    //? if 1.8.9 {
    @Unique
    private static final Set<EnumParticleTypes> hyblocker$COSMETICS = EnumSet.of(
            EnumParticleTypes.WATER_SPLASH, EnumParticleTypes.SPELL_MOB, EnumParticleTypes.SPELL_MOB_AMBIENT,
            EnumParticleTypes.SPELL_WITCH, EnumParticleTypes.NOTE, EnumParticleTypes.LAVA, EnumParticleTypes.HEART,
            EnumParticleTypes.REDSTONE, EnumParticleTypes.SLIME, EnumParticleTypes.SMOKE_LARGE,
            EnumParticleTypes.EXPLOSION_LARGE, EnumParticleTypes.FLAME, EnumParticleTypes.VILLAGER_HAPPY
    );

    @Inject(method = "spawnEffectParticle", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideCosmetics(CallbackInfoReturnable<EntityFX> cir, @Local(argsOnly = true, ordinal = 0) int particleId) {
        if ((HypixelPackets.INSTANCE.getInGame() && ((HyBlockerConfig.INSTANCE.getHideArcadeCosmetics() && HypixelPackets.INSTANCE.getGameType() == GameType.ARCADE) || (HyBlockerConfig.INSTANCE.getHideDuelsCosmetics() && HypixelPackets.INSTANCE.getGameType() == GameType.DUELS))) && hyblocker$COSMETICS.contains(EnumParticleTypes.getParticleFromId(particleId))) {
            cir.setReturnValue(null);
        }
    }
    //?} else {
    /*@Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideCosmetics(CallbackInfoReturnable<Particle> cir, @Local(argsOnly = true) ParticleOptions options) {
        if (!(HypixelPackets.INSTANCE.getInGame() && ((HyBlockerConfig.INSTANCE.getHideArcadeCosmetics() && HypixelPackets.INSTANCE.getGameType() == GameType.ARCADE) || (HyBlockerConfig.INSTANCE.getHideDuelsCosmetics() && HypixelPackets.INSTANCE.getGameType() == GameType.DUELS)))) return;

        var id = BuiltInRegistries.PARTICLE_TYPE.getKey(options.getType());
        if (id != null && FeatureData.INSTANCE.getCosmeticParticles().contains(id.getPath())) cir.setReturnValue(null);
    }
    *///?}
}
