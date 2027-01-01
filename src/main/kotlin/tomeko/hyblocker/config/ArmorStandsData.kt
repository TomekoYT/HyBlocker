package tomeko.hyblocker.config

import tomeko.hyblocker.utils.RemoteData
import kotlin.text.lowercase

object ArmorStandsData {
    var armorStandNames: List<String> = listOf(
        "click", "coin shop", "cosmetics", "seasonal", "settings and parkour", "daily quests", "private games",
        "defeat", "bedwars challenges", "right click for", "free rewards chest", "daily reward", "goal",
        "jump in to score", "defend", "protect", "enter", "warps", "pickup", "level:", "coming soon", "update"
    )

    fun register() {
        RemoteData.load("armorstands.json") { json ->
            armorStandNames = json.asJsonArray.map { it.asString }.map { it.lowercase() }
        }
    }
}