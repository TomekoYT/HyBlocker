package tomeko.hyblocker.config

import com.google.gson.JsonObject
import com.google.gson.JsonParser
import net.fabricmc.loader.api.FabricLoader
import org.polyfrost.oneconfig.utils.v1.JsonUtils
import org.polyfrost.oneconfig.utils.v1.Multithreading
import tomeko.hyblocker.utils.Debug
import java.io.File
import kotlin.properties.ReadOnlyProperty

object RemoteData {
    private const val URL = "https://data-v2.polyfrost.org/hytils"

    private val dir = File(FabricLoader.getInstance().configDir.toFile(), "hychatter/data")

    // Falls back to the last good download
    fun load(name: String, apply: (JsonObject) -> Unit) {
        Multithreading.submit {
            try {
                val file = File(dir, name)
                val downloaded = download(name, apply)
                if (downloaded != null) {
                    dir.mkdirs()
                    file.writeText(downloaded.toString())
                } else if (file.exists()) {
                    apply(JsonParser.parseString(file.readText()).asJsonObject)
                    Debug.forceLog("Using the saved copy of $name")
                }
            } catch (e: Exception) {
                Debug.forceLog("Failed to load $name: $e")
            }
        }
    }

    private fun download(name: String, apply: (JsonObject) -> Unit): JsonObject? = try {
        JsonUtils.parseFromUrl("$URL/$name")?.asJsonObject?.also(apply)
    } catch (e: Exception) {
        Debug.forceLog("Failed to read the downloaded $name: $e")
        null
    }
}

object LanguageData {
    private data class Rules(
        val patterns: Map<String, Regex> = emptyMap(),
        val strings: Map<String, String> = emptyMap(),
    )

    @Volatile private var rules = Rules()

    // Missing entries match nothing
    private val NO_MATCH = Regex("(?!)")
    private val regex = ReadOnlyProperty<Any?, Regex> { _, property -> rules.patterns[property.name] ?: NO_MATCH }
    private val string = ReadOnlyProperty<Any?, String> { _, property -> rules.strings[property.name] ?: "\u0000" }

    fun register() = RemoteData.load("language.json", ::apply)

    private fun apply(response: JsonObject) {
        val patterns = mutableMapOf<String, Regex>()
        response.getAsJsonObject("regexes")?.entrySet()?.forEach { (name, value) ->
            val pattern = if (value.isJsonObject) {
                val prefix = value.asJsonObject.get("prefix")?.asString ?: ""
                val suffix = value.asJsonObject.get("suffix")?.asString ?: ""
                val array = value.asJsonObject.getAsJsonArray("patterns")
                prefix + array.joinToString("|") { "(?:${it.asString})" } + suffix
            } else {
                value.asString
            }
            patterns[name] = Regex(pattern)
        }

        val strings = mutableMapOf<String, String>()
        response.getAsJsonObject("strings")?.entrySet()?.forEach {
            strings[it.key] = it.value.asString
        }

        rules = Rules(patterns, strings)
        Debug.log("Successfully fetched ${patterns.size} regexes and ${strings.size} strings.")
    }

    val CHAT_ADVERTISEMENTS by regex
    val CHAT_RANK_BEGGING by regex
    val CHAT_BEDWARS_ADVERTISEMENT by regex

    val KARMA_MESSAGES by regex
    val LOBBY_JOIN by regex
    val TICKET_ANNOUNCER by regex
    val SOUL_WELL_FIND by regex
    val GAME_ANNOUNCEMENT by regex

    val RANK_GIFTING by regex
    val SIMULATOR_MESSAGES by regex
    val SERVER_CONNECTED by regex
    val EARNED_COINS_AND_EXP by regex
    val REPLAY_RECORDED by regex

    val TIP_MESSAGES by regex
    val ONLINE_STATUS by regex
    val GAME_TIPS by regex
    val GAME_STATS by regex
    val LOBBY_FISHING_ANNOUNCEMENT by regex
    val HOT_POTATO by regex
    val DUELS_NO_STATS_CHANGE by regex

    val PLAYER_CONNECTION_STATUS by regex

    val HYPE_LIMIT by string
    val BRIDGE_OWN_GOAL by string
    val CURSE_OF_SPAM by string
    val DUELS_BLOCK_TRAIL by string
    //? if fabric
    //val SKYBLOCK_WELCOME by string
    val DISCORD_SAFETY_WARNING by string
}
