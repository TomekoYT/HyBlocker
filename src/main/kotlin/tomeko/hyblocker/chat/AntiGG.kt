package tomeko.hyblocker.chat

//? if 1.8.9 {
import net.minecraft.util.IChatComponent as Component
//?} else {
/*import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents
import net.minecraft.network.chat.Component
*///?}
//? if 1.8.9
import tomeko.hyblocker.event.ClientReceiveMessageEvents
import tomeko.hyblocker.config.HyBlockerConfig
import tomeko.hyblocker.config.LanguageData
import tomeko.hyblocker.location.HypixelPackets

object AntiGG {
    fun register() {
        ClientReceiveMessageEvents.ALLOW_GAME.register(::onChatReceive)
    }

    private fun onChatReceive(component: Component, fromActionBar: Boolean): Boolean {
        if (fromActionBar || !HyBlockerConfig.antiGG || !HypixelPackets.inGame) return true

        val message =
            //? if 1.8.9 {
            component.unformattedText
        //?} else {
        /*component.string
    *///?}

        return !message.matches(LanguageData.GG_MESSAGES)
    }
}
