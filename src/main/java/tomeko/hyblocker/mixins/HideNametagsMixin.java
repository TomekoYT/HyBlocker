package tomeko.hyblocker.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.hypixel.data.type.GameType;
//? if 1.8.9 {
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
//?} else {
/*import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import tomeko.hyblocker.config.ArmorStandsData;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.location.HypixelPackets;
import tomeko.hyblocker.utils.StringHelperKt;

import java.util.Locale;

@Mixin(
        //? if 1.8.9
        RenderManager.class
        //? else
        //EntityRenderDispatcher.class
)
abstract class HideNametagsMixin {
    @ModifyReturnValue(method = "shouldRender", at = @At("RETURN"))
    private boolean hyblocker$hideNametags(boolean original, @Local(argsOnly = true) Entity entity) {
        if (!original || !hyblocker$isEnabled()) return original;

        //? if 1.8.9 {
        if (!(entity instanceof EntityArmorStand stand) || !stand.getAlwaysRenderNameTag()) return original;
        String name = StringHelperKt.removeFormatting(stand.getCustomNameTag());
        //?} else {
        /*if (!(entity instanceof ArmorStand stand) || !stand.isCustomNameVisible() || stand.getCustomName() == null) return original;
        String name = StringHelperKt.removeFormatting(stand.getCustomName().getString());
        *///?}

        String lower = name.toLowerCase(Locale.ROOT);
        return ArmorStandsData.INSTANCE.getArmorStandNames().stream().noneMatch(lower::contains);
    }

    @Unique
    private static boolean hyblocker$isEnabled() {
        if (!HypixelPackets.INSTANCE.getOnHypixel()) return false;
        if (HypixelPackets.INSTANCE.getInLobby()) return HyBlockerConfig.INSTANCE.getHideUselessArmorStands();

        GameType gameType = HypixelPackets.INSTANCE.getGameType();
        return HyBlockerConfig.INSTANCE.getHideUselessArmorStandsGame()
            && (gameType == GameType.SKYBLOCK || gameType == GameType.BEDWARS
            || gameType == GameType.SKYWARS || gameType == GameType.DUELS);
    }
}
