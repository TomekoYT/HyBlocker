package tomeko.hyblocker.mixins;

//? if 1.8.9
import net.minecraft.client.gui.GuiIngame;
//? else
//import net.minecraft.client.gui.Hud;
import net.hypixel.data.type.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.location.HypixelPackets;

@Mixin(
        //? if 1.8.9
        GuiIngame.class
        //? else
        //Hud.class
)
abstract class HideActionBarMixin {
    //? if 1.8.9 {
    @Inject(method = "setRecordPlaying(Ljava/lang/String;Z)V", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideActionBar(String message, boolean isPlaying, CallbackInfo ci) {
        if (!isPlaying && hyblocker$shouldHide()) ci.cancel();
    }
    //?} else {
    /*@Inject(method = "extractOverlayMessage", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideActionBar(CallbackInfo ci) {
        if (hyblocker$shouldHide()) ci.cancel();
    }
    *///?}

    @Unique
    private static boolean hyblocker$shouldHide() {
        return HypixelPackets.INSTANCE.getInGame()
            && ((HyBlockerConfig.INSTANCE.getHideHousingActionBar() && HypixelPackets.INSTANCE.getGameType() == GameType.HOUSING)
            || (HyBlockerConfig.INSTANCE.getHideDropperActionBar() && HypixelPackets.INSTANCE.getMode().contains("DROPPER")));
    }
}
