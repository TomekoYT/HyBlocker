package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import net.minecraft.client.gui.GuiIngame;
//?} else {
/*import net.minecraft.client.gui.Hud;
import net.minecraft.network.chat.Component;
*///?}
import java.util.Locale;
import java.util.Set;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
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
        //Hud.class
)
abstract class HideTitlesMixin {
    @Unique
    private static final Set<String> hyblocker$COUNTDOWN = Set.of(
        "60", "30", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "10 SECONDS", "❸", "❷", "❶"
    );

    @Unique
    private static final Set<String> hyblocker$GAME_START = Set.of(
        "WAITING FOR MORE PLAYERS...", "SKYWARS", "INSANE MODE", "FIGHT!", "ZOMBIES", "ASSASSINS", "YOU ARE RED",
        "YOU ARE BLUE", "YOU ARE YELLOW", "YOU ARE GREEN", "PRE ROUND", "ROUND START"
    );

    @Unique
    private static final Set<String> hyblocker$GAME_END = Set.of(
        "YOU WIN!", "YOU LOSE!", "VICTORY!", "GAME OVER!", "RESPAWNED!", "DEFEAT!", "GAME END", "YOU DIED",
        "DEFEAT", "GAME OVER"
    );

    //? if 1.8.9 {
    @Shadow
    public abstract void displayTitle(String title, String subTitle, int fadeIn, int stay, int fadeOut);

    @Inject(method = "displayTitle", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideTitle(String title, String subTitle, int fadeIn, int stay, int fadeOut, CallbackInfo ci) {
        if (title != null && hyblocker$shouldHide(title)) {
            displayTitle(null, null, -1, -1, -1);
            ci.cancel();
        }
    }
    //?} else {
    /*@Shadow private Component title;
    @Shadow private int titleTime;

    @Inject(method = "extractTitle", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hideTitle(CallbackInfo ci) {
        if (title != null && titleTime > 0 && hyblocker$shouldHide(title.getString())) ci.cancel();
    }
    *///?}

    @Unique
    private static boolean hyblocker$shouldHide(String title) {
        if (!HypixelPackets.INSTANCE.getOnHypixel()) return false;

        String text = StringHelperKt.removeFormatting(title).trim().toUpperCase(Locale.ROOT);
        return (HyBlockerConfig.INSTANCE.getHideCountdownTitles() && hyblocker$COUNTDOWN.contains(text))
            || (HyBlockerConfig.INSTANCE.getHideGameStartingTitles() && hyblocker$GAME_START.contains(text))
            || (HyBlockerConfig.INSTANCE.getHideGameEndingTitles() && hyblocker$GAME_END.contains(text));
    }
}
