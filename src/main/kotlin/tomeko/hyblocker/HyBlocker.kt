package tomeko.hyblocker

//? if ornithe {
import net.ornithemc.osl.entrypoints.api.ModInitializer
//?} else {
/*import net.fabricmc.api.ClientModInitializer
*///?}
import tomeko.hyblocker.chat.*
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

        AdBlocker.register()
        AntiGG.register()
        AntiGL.register()
        BedwarsAdvertisementsRemover.register()
        BridgeOwnGoalDeathRemover.register()
        ConnectionStatusRemover.register()
        CurseOfSpamRemover.register()
        DiscordSafetyWarningRemover.register()
        DuelsBlockTrail.register()
        DuelsNoStatsChange.register()
        EarnedCoinsAndExpRemover.register()
        GameAnnouncementsRemover.register()
        GameTipsRemover.register()
        GiftBlocker.register()
        HideGuildMOTD.register()
        HotPotatoRemover.register()
        HypeLimitReminderRemover.register()
        KarmaRemover.register()
        LobbyFishingAnnouncementRemover.register()
        LobbyJoinRemover.register()
        OnlineStatusRemover.register()
        QuestBlocker.register()
        ReplayRecordedRemover.register()
        SeasonalCollectedRemover.register()
        ServerConnectedMessage.register()
        //? if fabric
        //SkyblockWelcomeRemover.register()
        SoulWellAnnouncerRemover.register()
        StatsMessageRemover.register()
        TicketMachineRemover.register()
        TipMessageRemover.register()

        HyBlockerCommand.register()

        ArmorStandsData.register()
        CosmeticsData.register()
        HyBlockerConfig.register()
        LanguageData.register()

        HypixelPackets.register()

        Debug.forceLog("Initialized!")
    }
}