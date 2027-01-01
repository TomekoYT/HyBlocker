package tomeko.hyblocker.mixins;

//? if fabric {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.hypixel.data.type.GameType;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.regex.Pattern;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.location.HypixelPackets;
import tomeko.hyblocker.utils.StringHelperKt;

@Mixin(PlayerTabOverlay.class)
abstract class CleanerSkyBlockTabListMixin {
    @Unique
    private static final Pattern hyblocker$INFO_HEADER = Pattern.compile("^\\s*(?:Info|Account Info|Server Info)\\s*$|^\\s*(?:Players|Coop|Island) \\(\\d+\\)");

    @Unique
    private static final Pattern hyblocker$PLAYER_ENTRY = Pattern.compile("^\\[\\d+] ");

    @Inject(method = "extractPingIcon", at = @At("HEAD"), cancellable = true)
    private void hyblocker$hidePing(CallbackInfo ci, @Local(argsOnly = true) PlayerInfo info) {
        if (hyblocker$isInfoEntry(info)) ci.cancel();
    }

    @ModifyArg(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;extractTablistScore"), index = 3)
    private int hyblocker$offsetScoreLeft(int left, @Local PlayerInfo info) {
        return hyblocker$isInfoEntry(info) ? left + 11 : left;
    }

    @ModifyArg(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;extractTablistScore"), index = 4)
    private int hyblocker$offsetScoreRight(int right, @Local PlayerInfo info) {
        return hyblocker$isInfoEntry(info) ? right + 11 : right;
    }

    @WrapOperation(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/PlayerFaceExtractor;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;IIIZZI)V"))
    private void hyblocker$hideHead(GuiGraphicsExtractor graphics, Identifier texture, int x, int y, int size, boolean hat, boolean flip, int color, Operation<Void> original, @Local PlayerInfo info) {
        if (!hyblocker$isInfoEntry(info)) {
            original.call(graphics, texture, x, y, size, hat, flip, color);
        }
    }

    @ModifyArg(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V", ordinal = 2), index = 3)
    private int hyblocker$removeGaps(int bottom) {
        return hyblocker$isEnabled() ? bottom + 1 : bottom;
    }

    @Unique
    private static boolean hyblocker$isEnabled() {
        return HypixelPackets.INSTANCE.getGameType() == GameType.SKYBLOCK && HyBlockerConfig.INSTANCE.getCleanerSkyblockTabInfo();
    }

    @Unique
    private static boolean hyblocker$isInfoEntry(PlayerInfo info) {
        if (!hyblocker$isEnabled() || info.getProfile().id().version() == 4 || info.getProfile().id().version() == 1)
            return false;

        String name = info.getTabListDisplayName() == null ? info.getProfile().name() : StringHelperKt.removeFormatting(info.getTabListDisplayName().getString());
        return !hyblocker$PLAYER_ENTRY.matcher(name).find() || hyblocker$INFO_HEADER.matcher(name).find();
    }
}
*///?}
