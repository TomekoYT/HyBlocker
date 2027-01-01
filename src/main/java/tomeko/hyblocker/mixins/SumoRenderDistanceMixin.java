package tomeko.hyblocker.mixins;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.location.HypixelPackets;

@Mixin(Minecraft.class)
abstract class SumoRenderDistanceMixin {
    @Unique
    private Integer hyblocker$previousDistance;

    //? if 1.8.9
    @Inject(method = "runTick", at = @At("TAIL"))
    //? else
    //@Inject(method = "tick", at = @At("TAIL"))
    private void hyblocker$updateRenderDistance(CallbackInfo ci) {
        // The mode is empty after disconnecting or disabling the mod, which restores the old value
        if (HyBlockerConfig.INSTANCE.getSumoRenderDistance() && HypixelPackets.INSTANCE.getMode().contains("SUMO")) {
            if (hyblocker$previousDistance == null) hyblocker$previousDistance = hyblocker$getDistance();
            hyblocker$setDistance((int) HyBlockerConfig.INSTANCE.getSumoRenderDistanceAmount());
        } else if (hyblocker$previousDistance != null) {
            hyblocker$setDistance(hyblocker$previousDistance);
            hyblocker$previousDistance = null;
        }
    }

    @Unique
    private int hyblocker$getDistance() {
        //? if 1.8.9
        return ((Minecraft) (Object) this).gameSettings.renderDistanceChunks;
        //? else
        //return ((Minecraft) (Object) this).options.renderDistance().get();
    }

    @Unique
    private void hyblocker$setDistance(int distance) {
        if (hyblocker$getDistance() == distance) return;

        //? if 1.8.9
        ((Minecraft) (Object) this).gameSettings.renderDistanceChunks = distance;
        //? else
        //((Minecraft) (Object) this).options.renderDistance().set(distance);
    }
}
