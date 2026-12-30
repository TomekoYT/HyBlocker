package tomeko.hyblocker.config

import tomeko.hyblocker.utils.RemoteData

object FeatureData {
    var renderingTablist = false

    var armorStandNames: List<String> = listOf(
        "click", "coin shop", "cosmetics", "seasonal", "settings and parkour", "daily quests", "private games",
        "defeat", "bedwars challenges", "right click for", "free rewards chest", "daily reward", "goal",
        "jump in to score", "defend", "protect", "enter", "warps", "pickup", "level:", "coming soon", "update"
    )

    //? if 1.8.9 {
    val cosmeticItems: Set<String> = setOf(
        "diamond_block", "iron_block", "gold_block", "redstone_block", "lapis_block", "coal_block", "pumpkin",
        "bone", "dye", "diamond", "gold_ingot", "gold_nugget", "slime_ball", "pumpkin_pie", "record_13",
        "record_cat", "record_blocks", "record_chirp", "record_far", "record_mall", "record_mellohi",
        "record_stal", "record_strad", "record_ward"
    )
    //?} else {
    /*var cosmeticItems: Set<String> = setOf(
        "block.minecraft.diamond_block", "block.minecraft.iron_block", "block.minecraft.gold_block",
        "block.minecraft.redstone_block", "block.minecraft.lapis_block", "block.minecraft.coal_block",
        "block.minecraft.pumpkin", "item.minecraft.bone", "item.minecraft.bone_meal", "item.minecraft.diamond",
        "item.minecraft.gold_ingot", "item.minecraft.gold_nugget", "item.minecraft.slime_ball",
        "item.minecraft.pumpkin_pie", "item.minecraft.ink_sac", "item.minecraft.red_dye",
        "item.minecraft.music_disc_13", "item.minecraft.music_disc_blocks", "item.minecraft.music_disc_cat",
        "item.minecraft.music_disc_chirp", "item.minecraft.music_disc_far", "item.minecraft.music_disc_mall",
        "item.minecraft.music_disc_mellohi", "item.minecraft.music_disc_stal", "item.minecraft.music_disc_strad",
        "item.minecraft.music_disc_ward"
    )

    @Volatile
    var cosmeticParticles: Set<String> = setOf(
        "splash", "entity_effect", "witch", "note", "lava", "heart", "dust", "item_slime", "large_smoke",
        "explosion", "flame", "happy_villager"
    )
    *///?}

    fun register() {
        RemoteData.load("armorstands.json") { json ->
            armorStandNames = json.asJsonArray.map { it.asString }.map { it.lowercase() }
        }

        //? if fabric {
        /*RemoteData.load("cosmetics.json") { json ->
            val obj = json.asJsonObject
            cosmeticItems = obj.get("itemCosmetics").asJsonArray.map { it.asString }.toSet()
            cosmeticParticles = obj.get("particleCosmetics").asJsonArray.map { it.asString }.toSet()
        }
        *///?}
    }
}
