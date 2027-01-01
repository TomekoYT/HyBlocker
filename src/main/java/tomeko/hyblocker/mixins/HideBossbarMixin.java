package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.entity.boss.BossStatus;
//?} else {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import java.util.Collection;
*///?}
import java.util.regex.Pattern;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.location.HypixelPackets;
import tomeko.hyblocker.utils.StringHelperKt;

@Mixin(
        //? if 1.8.9
        GuiIngame.class
        //? else
        //BossHealthOverlay.class
)
abstract class HideBossbarMixin {
    @Unique
    private static final Pattern hyblocker$ADVERT = Pattern.compile("Playing .+ on MC\\.HYPIXEL\\.NET", Pattern.CASE_INSENSITIVE);

    //? if 1.8.9 {
    @Inject(method = "renderBossHealth", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideBossbar(CallbackInfo ci) {
        if (BossStatus.bossName != null && (hyblocker$hideInLobby() || hyblocker$isHiddenAdvert(BossStatus.bossName))) {
            ci.cancel();
        }
    }
    //?} else {
    /*@Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideLobbyBossbar(CallbackInfo ci) {
        if (hyblocker$hideInLobby()) ci.cancel();
    }

    @ModifyExpressionValue(method = "extractRenderState", at = @At(value = "INVOKE", target = "Ljava/util/Map;values()Ljava/util/Collection;"))
    private Collection<LerpingBossEvent> hyblocker$hideAdverts(Collection<LerpingBossEvent> events) {
        return events.stream().filter(event -> !hyblocker$isHiddenAdvert(event.getName().getString())).toList();
    }
    *///?}

    @Unique
    private static boolean hyblocker$hideInLobby() {
        return HypixelPackets.INSTANCE.getInLobby() && HyBlockerConfig.INSTANCE.getLobbyBossbar();
    }

    @Unique
    private static boolean hyblocker$isHiddenAdvert(String name) {
        return HypixelPackets.INSTANCE.getInGame() && HyBlockerConfig.INSTANCE.getHideGameAdsBossbar() && hyblocker$ADVERT.matcher(StringHelperKt.removeFormatting(name)).find();
    }
}
