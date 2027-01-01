package tomeko.hyblocker.config

import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.annotations.*
import tomeko.hyblocker.utils.Constants

object HyBlockerConfig : Config(
    "${Constants.MOD_ID}.json",
    Constants.MOD_ICON,
    Constants.MOD_NAME,
    Category.HYPIXEL
) {
    val DEPENDENCIES: List<Pair<String, List<String>>> = listOf(
        "sumoRenderDistance" to listOf("sumoRenderDistanceAmount")
    )

    fun register() {
        preload()
        for ([condition, dependencies] in DEPENDENCIES) {
            for (dependency in dependencies) {
                addDependency(dependency, condition)
            }
        }
    }

    @MasterToggle
    var enabled: Boolean = true

    //? if 1.8.9
    var renderingTablist = false


    private const val CATEGORY_CHAT = "Chat"

    private const val SUBCATEGORY_GENERAL = "General"

    @Switch(
        title = "Remove Karma Messages",
        description = "Remove Karma messages from the chat.",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GENERAL
    )
    var hideKarmaMessages = false

    @Switch(
        title = "Player AdBlocker",
        description = "Remove spam messages from players, usually advertising something or begging for ranks.",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GENERAL
    )
    var removePlayerAds = false

    @Switch(
        title = "Remove Tip Messages",
        description = "Removes tip messages from chat.\nExample: You tipped 5 players in 10 different games!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GENERAL
    )
    var removeTipMessages = false

    @Switch(
        title = "Remove Discord Safety Warning Messages",
        description = "Removes \"Please be mindful of Discord links in chat as they may pose a security risk\"",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GENERAL
    )
    var removeDiscordSafetyWarning = false


    private const val SUBCATEGORY_LOBBY = "Lobby"

    @Switch(
        title = "Remove Guild MOTD",
        description = "Remove guild message of the day from the chat.",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var hideGuildMOTDEnabled = false

    @Switch(
        title = "Remove Lobby Join Messages",
        description = "Remove lobby join messages from chat.\nExample: [MVP+] Steve joined the lobby!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeLobbyJoin = false

    @Switch(
        title = "Remove Ticket Machine Rewards",
        description = "Remove ticket machine messages from chat and only show your own.\nExample: Steve has found a COMMON Figurine",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeTicketMachineAnnouncements = false

    @Switch(
        title = "Remove Soul Well Announcements",
        description = "Remove soul well announcements from chat.\nExample: [MVP+] Steve has found a Bulldozer Perk I (Insane) in the Soul Well!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeSoulWellAnnouncements = false

    @Switch(
        title = "Remove Game Announcements",
        description = "Remove game announcements from chat.\nExample: A Mega Skywars game is available to join! CLICK HERE to join!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeGameAnnouncements = false

    @Switch(
        title = "Remove Hype Limit Reminder",
        description = "Remove Hype limit reminders from chat.\nExample: You have reached your Hype limit...",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeHypeLimitReminder = false

    @Switch(
        title = "Remove BedWars Advertisements",
        description = "Remove player messages asking to join BedWars parties.\nExample: [MVP+] Steve: Join BedWars 2/4 party!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removePlayerBedwarsAds = false

    @Switch(
        title = "Remove Friend/Guild Statuses",
        description = "Remove join/quit messages from friend/guild members.\nExample: Friend > Steve joined.",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeConnectionStatus = false

    @Switch(
        title = "Remove Server Connected Messages",
        description = "Remove messages informing you of the lobby name you've just joined, or what lobby you're being sent to.\nExample: You are currently connected to server mini104H.",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removedServerConnectedMsgs = false

    @Switch(
        title = "Remove Auto Activated Quest Messages",
        description = "Remove automatically activated quest messages.\nExample: Automatically activated: Daily Quest: Duels Winner",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeAutoQuests = false

    @Switch(
        title = "Remove Gift Messages",
        description = "Removes \"They have gifted x ranks so far!\" messages from chat.",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeGiftedRanksAmount = false

    @Switch(
        title = "Remove Online Status Messages",
        description = "Removes the online status messages from chat.\nExample: REMINDER: Your Online Status is currently set to Appear Offline",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeOnlineStatusFromChat = false

    @Switch(
        title = "Remove Main Lobby Fishing Announcements",
        description = "Removes Main Lobby Fishing announcements from chat when a player catches a special fish.\nExample: [MVP+] Steve caught Nemo! Maybe he's lost again?",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeLobbyFishingMsgs = false

    @Switch(
        title = "Remove Hot Potato Messages",
        description = "Removes Hot Potato messages from chat.\nExample: Steve burnt to a crisp due to a hot potato!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_LOBBY
    )
    var removeHotPotato = false


    private const val SUBCATEGORY_GAME = "Game"

    @Switch(
        title = "AntiGG",
        description = "Remove GG messages from chat.",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GAME
    )
    var antiGG = false

    @Switch(
        title = "AntiGL",
        description = "Remove GL messages from chat.",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GAME
    )
    var antiGL = false

    @Switch(
        title = "Remove Game Tips Messages",
        description = "Remove tips about the game you are playing.\nExample: Teaming is not allowed on Solo mode!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GAME
    )
    var removeGameTips = false

    @Switch(
        title = "Remove Stats Messages",
        description = "Remove the \"view your stats\" messages.\nExample: Click to view the stats of your SkyWars game!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GAME
    )
    var removeViewStats = false

    @Switch(
        title = "Remove Earned Coins and Experience Messages",
        description = "Removes the earned coins and experience messages from chat.\nExamples:\n+25 Bed Wars Experience\n+10 coins!\nYou earned 500 GEXP from playing SkyBlock!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GAME
    )
    var removeEarnedCoinsAndExp = false

    @Switch(
        title = "Remove Replay Messages",
        description = "Removes replay messages from chat.\nExample: This game has been recorded. Click here to watch the Replay!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_GAME
    )
    var removeReplayMessage = false


    private const val SUBCATEGORY_DUELS = "Duels"

    @Switch(
        title = "Remove Duels No Stats Change Messages",
        description = "Hides the message explaining that your stats did not change for dueling through /duel or within in a party.\nExamples:\nYour stats did not change because you /duel'ed your opponent!\nYour stats did not change because you dueled someone in your party!\nNo stats will be affected in this round!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_DUELS
    )
    var removeDuelsNoStatsChange = false

    @Switch(
        title = "Remove Block Trail Disabled Messages",
        description = "Hides the message explaining that your duel's block trail cosmetic was disabled in specific gamemodes.\nExample: Your block trail aura is disabled in this mode!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_DUELS
    )
    var removeDuelsBlockTrailDisabled = false

    @Switch(
        title = "Remove The Bridge Self Goal Death Messages",
        description = "Hides the death message when you jump into your own goal in The Bridge.\nExample: You just jumped through your own goal, enjoy the void death! :)",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_DUELS
    )
    var removeBridgeOwnGoalDeathMsg = false


    private const val SUBCATEGORY_MURDER_MYSTERY = "Murder Mystery"

    @Switch(
        title = "Remove Curse of Spam Messages",
        description = "Hides the constant spam of Kali's curse of spam.\nExample: KALI HAS STRIKEN YOU WITH THE CURSE OF SPAM",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_MURDER_MYSTERY
    )
    var removeCurseOfSpam = false


    private const val SUBCATEGORY_ARCADE = "Arcade"

    @Switch(
        title = "Remove Seasonal Simulator Collection Messages",
        description = "Removes personal and global collected messages from chat for the Easter, Christmas, and Halloween variants.\nExamples:\nYou found a gift! (5 total)\n[MVP+] Steve has reached 20 gifts!",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_ARCADE
    )
    var removeSimulatorCollectedMsgs = false


    //? if fabric {
    /*private const val SUBCATEGORY_SKYBLOCK = "SkyBlock"

    @Switch(
        title = "Remove SkyBlock Welcome Messages",
        description = "Removes \"Welcome to Hypixel SkyBlock!\" messages from chat.",
        category = CATEGORY_CHAT,
        subcategory = SUBCATEGORY_SKYBLOCK
    )
    var removeSkyblockWelcome = false
    *///?}


    private const val CATEGORY_TABLIST = "Tablist"

    @Switch(
        title = "Hide Store Advertisements",
        description = "Remove the store advertisements from the Hypixel tablist header and footer.",
        category = CATEGORY_TABLIST,
        subcategory = SUBCATEGORY_GENERAL
    )
    var hideAdsInTab = false

    @Switch(
        title = "Hide Online Status",
        description = "Removes the online status from tablist.\nExample: You are currently APPEARING OFFLINE",
        category = CATEGORY_TABLIST,
        subcategory = SUBCATEGORY_GENERAL
    )
    var hideOnlineStatusFromTablist = false


    @Switch(
        title = "Hide NPCs",
        description = "Hide NPCs in the Hypixel lobbies tablist.",
        category = CATEGORY_TABLIST,
        subcategory = SUBCATEGORY_LOBBY
    )
    var hideLobbyNPCs = false

    @Switch(
        title = "Hide Ranks",
        description = "Hide player ranks in the Hypixel lobbies tablist.",
        category = CATEGORY_TABLIST,
        subcategory = SUBCATEGORY_LOBBY
    )
    var hidePlayerRanksInTab = false

    @Switch(
        title = "Hide Guild Tags",
        description = "Hide guild tags in the Hypixel lobbies tablist.",
        category = CATEGORY_TABLIST,
        subcategory = SUBCATEGORY_LOBBY
    )
    var hideGuildTagsInTab = false


    //? if fabric {
    /*@Switch(
        title = "Cleaner SkyBlock Tab List",
        description = "Don't show heads or ping for entries in the SkyBlock tab list that aren't players.",
        category = CATEGORY_TABLIST,
        subcategory = SUBCATEGORY_SKYBLOCK
    )
    var cleanerSkyblockTabInfo = false
    *///?}


    private const val CATEGORY_HUD = "HUD"

    @Switch(
        title = "Hide Unneeded HUD Elements",
        description = "Hide health, hunger, armor and air where they never change.",
        category = CATEGORY_HUD,
        subcategory = SUBCATEGORY_GENERAL
    )
    var hideHudElements = false

    @Switch(
        title = "Hide Online Status from Actionbar",
        description = "Removes the online status from actionbar.\nExample: You are currently APPEARING OFFLINE",
        category = CATEGORY_HUD,
        subcategory = SUBCATEGORY_GENERAL
    )
    var hideOnlineStatusFromActionBar = false


    @Switch(
        title = "Hide Bossbars in Lobby",
        description = "Hide the bossbar in Hypixel lobbies.",
        category = CATEGORY_HUD,
        subcategory = SUBCATEGORY_LOBBY
    )
    var lobbyBossbar = false


    @Switch(
        title = "Hide Advertisement Bossbars in Games",
        description = "Hide advertisement bossbars in Hypixel games.",
        category = CATEGORY_HUD,
        subcategory = SUBCATEGORY_GAME
    )
    var hideGameAdsBossbar = false

    @Switch(
        title = "Hide Game Start Titles",
        description = "Hide the titles shown when a Hypixel game starts.",
        category = CATEGORY_HUD,
        subcategory = SUBCATEGORY_GAME
    )
    var hideGameStartingTitles = false

    @Switch(
        title = "Hide Countdown Titles",
        description = "Hide the countdown titles before a Hypixel game starts.",
        category = CATEGORY_HUD,
        subcategory = SUBCATEGORY_GAME
    )
    var hideCountdownTitles = false

    @Switch(
        title = "Hide Game End Titles",
        description = "Hide the titles shown when a Hypixel game ends.",
        category = CATEGORY_HUD,
        subcategory = SUBCATEGORY_GAME
    )
    var hideGameEndingTitles = false


    private const val SUBCATEGORY_DROPPER = "Dropper"

    @Switch(
        title = "Hide Action Bar in Dropper",
        description = "Hide the action bar while playing Dropper.",
        category = CATEGORY_HUD,
        subcategory = SUBCATEGORY_DROPPER
    )
    var hideDropperActionBar = false


    private const val SUBCATEGORY_HOUSING = "Housing"

    @Switch(
        title = "Hide Action Bar in Housing",
        description = "Hide the action bar while in Housing.",
        category = CATEGORY_HUD,
        subcategory = SUBCATEGORY_HOUSING
    )
    var hideHousingActionBar = false


    private const val CATEGORY_ENTITIES = "Entities"

    private const val SUBCATEGORY_COSMETICS = "Cosmetics"

    @Switch(
        title = "Hide Redundant Armor",
        description = "Hide armor that everyone wears anyway, such as leather armor in BedWars.",
        category = CATEGORY_ENTITIES,
        subcategory = SUBCATEGORY_COSMETICS
    )
    var hideArmor = false

    @Switch(
        title = "Hide Duels Cosmetics",
        description = "Hide cosmetic particles and items in Duels.",
        category = CATEGORY_ENTITIES,
        subcategory = SUBCATEGORY_COSMETICS
    )
    var hideDuelsCosmetics = false

    @Switch(
        title = "Hide Arcade Cosmetics",
        description = "Hide cosmetic particles and items in Arcade games.",
        category = CATEGORY_ENTITIES,
        subcategory = SUBCATEGORY_COSMETICS
    )
    var hideArcadeCosmetics = false


    private const val SUBCATEGORY_NAMETAGS = "Nametags"

    @Switch(
        title = "Hide Useless Lobby Nametags",
        description = "Hide nametags such as \"CLICK TO PLAY\" in lobbies.",
        category = CATEGORY_ENTITIES,
        subcategory = SUBCATEGORY_NAMETAGS
    )
    var hideUselessArmorStands = false

    @Switch(
        title = "Hide Useless Game Nametags",
        description = "Hide \"CLICK\" style nametags in SkyBlock, BedWars, SkyWars and Duels.",
        category = CATEGORY_ENTITIES,
        subcategory = SUBCATEGORY_NAMETAGS
    )
    var hideUselessArmorStandsGame = false


    private const val CATEGORY_PERFORMANCE = "Performance"

    private const val SUBCATEGORY_SUMO = "Sumo"

    @Switch(
        title = "Lower Render Distance in Sumo",
        description = "Lower the render distance in Sumo Duels, then restore it.",
        category = CATEGORY_PERFORMANCE,
        subcategory = SUBCATEGORY_SUMO
    )
    var sumoRenderDistance = false

    @Slider(
        title = "Sumo Render Distance",
        description = "The render distance used in Sumo Duels.",
        min = 2f,
        max = 16f,
        step = 1f,
        category = CATEGORY_PERFORMANCE,
        subcategory = SUBCATEGORY_SUMO
    )
    var sumoRenderDistanceAmount = 2f


    private const val SUBCATEGORY_THE_PIT = "The Pit"

    @Switch(
        title = "The Pit Spawn Entities Hider",
        description = "Hide players and mobs at spawn while you are down fighting.",
        category = CATEGORY_PERFORMANCE,
        subcategory = SUBCATEGORY_THE_PIT
    )
    var thePitSpawnEntitiesHider = false


    private const val CATEGORY_DEBUG = "Debug"

    @Info(
        title = "Probably should stay disabled",
        category = CATEGORY_DEBUG
    )
    var debugModeInfo: Nothing? = null

    @Switch(
        title = "Debug Mode",
        category = CATEGORY_DEBUG
    )
    var debugModeEnabled = false
}
