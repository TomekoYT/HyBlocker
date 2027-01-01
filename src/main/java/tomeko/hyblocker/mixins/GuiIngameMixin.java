package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import tomeko.hyblocker.config.HyBlockerConfig;

@Mixin(GuiIngame.class)
abstract class GuiIngameMixin {
    @WrapOperation(method = "renderGameOverlay", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiPlayerTabOverlay;renderPlayerlist(ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreObjective;)V"))
    private void hyblocker$markTabList(GuiPlayerTabOverlay overlay, int width, Scoreboard scoreboard, ScoreObjective objective, Operation<Void> original) {
        HyBlockerConfig.INSTANCE.setRenderingTablist(true);
        try {
            original.call(overlay, width, scoreboard, objective);
        } finally {
            HyBlockerConfig.INSTANCE.setRenderingTablist(false);
        }
    }
}
//?}