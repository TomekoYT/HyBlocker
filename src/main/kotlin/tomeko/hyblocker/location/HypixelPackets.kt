package tomeko.hyblocker.location

import net.hypixel.modapi.HypixelModAPI
import net.hypixel.modapi.packet.impl.clientbound.ClientboundHelloPacket
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket
//? if ornithe {
import net.ornithemc.osl.networking.api.client.ClientConnectionEvents
//?} else {
/*import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents
*///?}
import tomeko.hyblocker.config.HyBlockerConfig
import tomeko.hyblocker.utils.Debug

object HypixelPackets {
    var onHypixel = false
        get() = HyBlockerConfig.enabled && field
        private set

    fun register() {
        HypixelModAPI.getInstance().createHandler(ClientboundHelloPacket::class.java) { onHypixel = true }
        //? if ornithe {
        ClientConnectionEvents.DISCONNECT.register { disableHypixel() }
        //?} else {
        /*ClientPlayConnectionEvents.DISCONNECT.register { _, _ -> disableHypixel() }
        *///?}
        HypixelModAPI.getInstance().createHandler(ClientboundLocationPacket::class.java, ::onLocationPacket)
        HypixelModAPI.getInstance().subscribeToEventPacket(ClientboundLocationPacket::class.java)
    }

    fun disableHypixel(
    ) {
        onHypixel = false
        disableAll()
    }

    private fun onLocationPacket(packet: ClientboundLocationPacket) {
        Debug.log("onHypixel: $onHypixel")

        if (!packet.serverType.isPresent) {
            disableAll()
            return
        }

        val serverTypeName = packet.serverType.get().name
        Debug.log("serverTypeName: $serverTypeName <")

        if (!packet.mode.isPresent) {
            disableModes()
            return
        }

        val modeName = packet.mode.get()
        Debug.log("modeName: $modeName <")
    }

    private fun disableAll() {
        disableServerTypes()
        disableModes()
    }

    private fun disableServerTypes() {
    }

    private fun disableModes() {
    }
}