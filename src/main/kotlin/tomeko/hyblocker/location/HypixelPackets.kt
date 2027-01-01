package tomeko.hyblocker.location

import net.hypixel.data.type.GameType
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

    var inLobby = false
        get() = HyBlockerConfig.enabled && field
        private set

    var inSkyblock = false
        get() = HyBlockerConfig.enabled && field
        private set
    var inBedwars = false
        get() = HyBlockerConfig.enabled && field
        private set
    var inSkywars = false
        get() = HyBlockerConfig.enabled && field
        private set
    var inDuels = false
        get() = HyBlockerConfig.enabled && field
        private set
    var inMurderMystery = false
        get() = HyBlockerConfig.enabled && field
        private set

    var inTheBridge = false
        get() = HyBlockerConfig.enabled && field
        private set

    var gameType: GameType? = null
        get() = if (HyBlockerConfig.enabled) field else null
        private set
    var mode = ""
        get() = if (HyBlockerConfig.enabled) field else ""
        private set
    var serverName = ""
        private set

    val inGame get() = onHypixel && !inLobby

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

        serverName = packet.serverName

        if (!packet.serverType.isPresent) {
            disableAll()
            return
        }

        val serverTypeName = packet.serverType.get().name
        Debug.log("serverTypeName: $serverTypeName <")

        inLobby = packet.lobbyName.isPresent
        gameType = packet.serverType.get() as? GameType

        inSkyblock = serverTypeName == "SkyBlock"
        inBedwars = serverTypeName == "Bed Wars"
        inSkywars = serverTypeName == "SkyWars"
        inDuels = serverTypeName == "Duels"
        inMurderMystery = serverTypeName == "Murder Mystery"

        disableModes()

        if (!packet.mode.isPresent) {
            return
        }

        val modeName = packet.mode.get()
        Debug.log("modeName: $modeName <")

        mode = modeName
        inTheBridge = inDuels && modeName.startsWith("DUELS_BRIDGE_")
    }

    private fun disableAll() {
        inLobby = false
        gameType = null
        disableServerTypes()
        disableModes()
    }

    private fun disableServerTypes() {
        inSkyblock = false
        inBedwars = false
        inSkywars = false
        inDuels = false
        inMurderMystery = false
    }

    private fun disableModes() {
        inTheBridge = false
        mode = ""
    }
}