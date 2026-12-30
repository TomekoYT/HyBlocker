package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import tomeko.hyblocker.config.FeatureData;
//?} else {
/*import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
*///?}
import java.util.Collection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.utils.HypixelPackets;

@Mixin(
        //? if 1.8.9
        NetHandlerPlayClient.class
        //? else
        //PlayerTabOverlay.class
)
abstract class HideNPCsMixin {
    //? if 1.8.9 {
    @ModifyReturnValue(method = "getPlayerInfoMap", at = @At("RETURN"))
    private Collection<NetworkPlayerInfo> hyblocker$hideNpcs(Collection<NetworkPlayerInfo> players) {
        if (!FeatureData.INSTANCE.getRenderingTablist() || !hyblocker$shouldHideNpcs()) return players;
        return players.stream().filter(info -> hyblocker$isPlayer(info.getGameProfile().getId().version())).toList();
    }
    //?} else {
    /*@ModifyExpressionValue(method = "getPlayerInfos", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;getListedOnlinePlayers()Ljava/util/Collection;"))
    private Collection<PlayerInfo> hyblocker$hideNpcs(Collection<PlayerInfo> players) {
        if (!hyblocker$shouldHideNpcs()) return players;
        return players.stream().filter(info -> hyblocker$isPlayer(info.getProfile().id().version())).toList();
    }
    *///?}

    @Unique
    private static boolean hyblocker$shouldHideNpcs() {
        return HyBlockerConfig.INSTANCE.getHideLobbyNPCs() && HypixelPackets.INSTANCE.getInLobby();
    }

    @Unique
    private static boolean hyblocker$isPlayer(int uuidVersion) {
        return uuidVersion == 1 || uuidVersion == 4;
    }
}