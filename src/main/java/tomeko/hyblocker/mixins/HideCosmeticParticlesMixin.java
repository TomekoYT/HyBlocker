package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.EnumParticleTypes;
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
import tomeko.hyblocker.config.CosmeticsData;

@Mixin(
        //? if 1.8.9
        EffectRenderer.class
        //? else
        //ParticleEngine.class
)
abstract class HideCosmeticParticlesMixin {
    //? if 1.8.9 {
    @Inject(method = "spawnEffectParticle", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideCosmetics(CallbackInfoReturnable<EntityFX> cir, @Local(argsOnly = true, ordinal = 0) int particleId) {
        if (!CosmeticsData.INSTANCE.shouldHideCosmetics()) return;

        EnumParticleTypes particle = EnumParticleTypes.getParticleFromId(particleId);
        if (particle != null && CosmeticsData.INSTANCE.isCosmeticParticle(particle.getParticleName())) cir.setReturnValue(null);
    }
    //?} else {
    /*@Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideCosmetics(CallbackInfoReturnable<Particle> cir, @Local(argsOnly = true) ParticleOptions options) {
        if (!CosmeticsData.INSTANCE.shouldHideCosmetics()) return;

        var id = BuiltInRegistries.PARTICLE_TYPE.getKey(options.getType());
        if (id != null && CosmeticsData.INSTANCE.isCosmeticParticle(id.getPath())) cir.setReturnValue(null);
    }
    *///?}
}