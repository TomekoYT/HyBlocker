package tomeko.hyblocker

//? if ornithe {
import net.ornithemc.osl.entrypoints.api.ModInitializer
//?} else {
/*import net.fabricmc.api.ClientModInitializer
*///?}
import tomeko.hyblocker.commands.*
import tomeko.hyblocker.config.*
import tomeko.hyblocker.location.*
import tomeko.hyblocker.utils.*

class HyBlocker
//? if ornithe {
: ModInitializer
//?} elif fabric {
    /*: ClientModInitializer
*///?}
{
    override
    fun
    //? if ornithe {
    init(
    //?} else {
            /*onInitializeClient(
        *///?}
    ) {
        Debug.forceLog("Initializing...")

        HyBlockerCommand.register()

        HyBlockerConfig.register()

        HypixelPackets.register()

        Debug.forceLog("Initialized!")
    }
}