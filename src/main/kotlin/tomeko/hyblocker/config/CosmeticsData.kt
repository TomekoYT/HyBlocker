package tomeko.hyblocker.config

import com.google.gson.JsonElement
import net.hypixel.data.type.GameType
import tomeko.hyblocker.utils.HypixelPackets
import tomeko.hyblocker.utils.RemoteData

object CosmeticsData {
    private class Cosmetics(
        val particles: Set<String>,
        val itemEquals: Set<String>,
        val itemStartsWith: List<String>,
        val itemEndsWith: List<String>
    )

    @Volatile
    private var cosmetics = Cosmetics(
        //? if 1.8.9 {
        setOf(
            "splash", "mobSpell", "mobSpellAmbient", "witchMagic", "note", "lava", "heart", "reddust", "slime",
            "largesmoke", "largeexplode", "flame", "happyVillager"
        ),
        setOf(
            "minecraft:diamond_block", "minecraft:iron_block", "minecraft:gold_block",
            "minecraft:redstone_block", "minecraft:lapis_block", "minecraft:coal_block", "minecraft:pumpkin",
            "minecraft:bone", "minecraft:diamond", "minecraft:gold_ingot", "minecraft:gold_nugget",
            "minecraft:slime_ball", "minecraft:pumpkin_pie", "minecraft:dye"
        ),
        listOf(
            "minecraft:record_"
        ),
        emptyList()
        //?} else {
        /*setOf(
            "splash", "entity_effect", "witch", "note", "lava", "heart", "dust", "item_slime", "large_smoke",
            "explosion", "flame", "happy_villager"
        ),
        setOf(
            "block.minecraft.diamond_block", "block.minecraft.iron_block", "block.minecraft.gold_block",
            "block.minecraft.redstone_block", "block.minecraft.lapis_block", "block.minecraft.coal_block",
            "block.minecraft.carved_pumpkin", "item.minecraft.bone", "item.minecraft.diamond",
            "item.minecraft.gold_ingot", "item.minecraft.gold_nugget", "item.minecraft.slime_ball",
            "item.minecraft.pumpkin_pie"
        ),
        listOf(
            "item.minecraft.music_disc_"
        ),
        listOf(
            "_dye"
        )
        *///?}
    )

    fun register() {
        RemoteData.load(
            //? if 1.8.9
            "cosmetics_legacy.json"
            //? else
            //"cosmetics_modern.json"
        ) { json -> cosmetics = parseCosmetics(json) }
    }

    fun shouldHideCosmetics(): Boolean {
        if (!HypixelPackets.inGame) return false

        return (HyBlockerConfig.hideArcadeCosmetics && HypixelPackets.gameType == GameType.ARCADE) ||
                (HyBlockerConfig.hideDuelsCosmetics && HypixelPackets.gameType == GameType.DUELS)
    }

    fun isCosmeticParticle(name: String) = name in cosmetics.particles

    fun isCosmeticItem(id: String): Boolean {
        val data = cosmetics
        return id in data.itemEquals ||
                data.itemStartsWith.any { id.startsWith(it) } ||
                data.itemEndsWith.any { id.endsWith(it) }
    }

    private fun parseCosmetics(json: JsonElement): Cosmetics {
        val root = json.asJsonObject
        val items = root.getAsJsonObject("items")
        fun strings(element: JsonElement) = element.asJsonArray.map { it.asString }

        return Cosmetics(
            strings(root.get("particles")).toSet(),
            strings(items.get("equals")).toSet(),
            strings(items.get("startsWith")),
            strings(items.get("endsWith"))
        )
    }
}