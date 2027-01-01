package tomeko.hyblocker.chat

//? if 1.8.9 {
import net.minecraft.util.IChatComponent as Component
//?} else {
/*import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents
import net.minecraft.network.chat.Component
*///?}
import tomeko.hyblocker.config.HyBlockerConfig
import tomeko.hyblocker.location.HypixelPackets
//? if 1.8.9 {
import tomeko.hyblocker.event.ClientReceiveMessageEvents
//?}
import tomeko.hyblocker.utils.removeFormatting

object HideGuildMOTD {
    private var guildMOTD = false

    fun register() {
        ClientReceiveMessageEvents.ALLOW_GAME.register(::allowGuildMOTD)
    }

    private fun allowGuildMOTD(component: Component, fromActionBar: Boolean): Boolean {
        if (fromActionBar || !HyBlockerConfig.hideGuildMOTDEnabled || !HypixelPackets.onHypixel) return true

        val message =
            //? if 1.8.9 {
            component.unformattedText.removeFormatting()
        //?} else {
        /*component.string.removeFormatting()
        *///?}

        if (message.contains("Guild: Message Of The Day") && !message.substringBefore("Guild: Message Of The Day").contains(": ")) {
            guildMOTD = true
        }

        if (guildMOTD) {
            if (message.all { it == '-' }) {
                guildMOTD = false
            }
            return false
        }

        return true
    }
}