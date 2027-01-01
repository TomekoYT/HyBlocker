package tomeko.hyblocker.chat

//? if 1.8.9 {
import net.minecraft.util.IChatComponent as Component
//?} else {
/*import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents
import net.minecraft.network.chat.Component
*///?}
//? if 1.8.9 {
import tomeko.hyblocker.event.ClientReceiveMessageEvents
//?}
import tomeko.hyblocker.config.HyBlockerConfig
import tomeko.hyblocker.config.LanguageData
import tomeko.hyblocker.location.HypixelPackets
import tomeko.hyblocker.utils.removeFormatting

object OnlineStatusRemover {
    fun register() {
        ClientReceiveMessageEvents.ALLOW_GAME.register(::onGameReceive)
    }

    private fun onGameReceive(component: Component, fromActionBar: Boolean): Boolean {
        if (!HypixelPackets.onHypixel) return true

        val message =
            //? if 1.8.9 {
            component.unformattedText.removeFormatting()
        //?} else {
        /*component.string.removeFormatting()
        *///?}

        if ((!fromActionBar && HyBlockerConfig.removeOnlineStatusFromChat) || (fromActionBar && HyBlockerConfig.hideOnlineStatusFromActionBar)) {
            return !message.matches(LanguageData.ONLINE_STATUS)
        }

        return true
    }
}
