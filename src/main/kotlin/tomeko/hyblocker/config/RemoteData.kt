package tomeko.hyblocker.config

import com.google.gson.JsonElement
import com.google.gson.JsonParser
import net.fabricmc.loader.api.FabricLoader
import org.polyfrost.oneconfig.utils.v1.JsonUtils
import org.polyfrost.oneconfig.utils.v1.Multithreading
import tomeko.hyblocker.utils.Debug
import java.io.File

object RemoteData {
    private const val URL = "https://data-v2.polyfrost.org/hytils"

    private val dir = File(FabricLoader.getInstance().configDir.toFile(), "hychatter/data")

    fun load(name: String, apply: (JsonElement) -> Unit) {
        Multithreading.submit {
            try {
                val file = File(dir, name)
                val downloaded = download(name, apply)
                if (downloaded != null) {
                    dir.mkdirs()
                    file.writeText(downloaded.toString())
                } else if (file.exists()) {
                    apply(JsonParser.parseString(file.readText()))
                    Debug.forceLog("Using the saved copy of $name")
                }
            } catch (e: Exception) {
                Debug.forceLog("Failed to load $name: $e")
            }
        }
    }

    private fun download(name: String, apply: (JsonElement) -> Unit): JsonElement? = try {
        JsonUtils.parseFromUrl("$URL/$name")?.also(apply)
    } catch (e: Exception) {
        Debug.forceLog("Failed to read the downloaded $name: $e")
        null
    }
}