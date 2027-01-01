package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
//?} else {
/*import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}
import net.hypixel.data.type.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.location.HypixelPackets;

@Mixin(
        //? if 1.8.9
        GuiIngame.class
        //? else
        //Hud.class
)
abstract class HideHudElementsMixin {
    //? if 1.8.9 {
    @WrapOperation(method = "renderPlayerStats", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiIngame;drawTexturedModalRect(IIIIII)V"))
    private void hyblocker$hideStats(GuiIngame gui, int x, int y, int u, int v, int width, int height, Operation<Void> original) {
        boolean hidden = switch (v) {
            case 9 -> u < 52 && hyblocker$hideArmorBar(); // u >= 52 is mount health
            case 27 -> hyblocker$hideHunger();
            case 18 -> hyblocker$hideAir();
            case 0, 45 -> hyblocker$hideHearts();
            default -> false;
        };
        if (!hidden) original.call(gui, x, y, u, v, width, height);
    }
    //?} else {
    /*@Inject(method = "extractHearts", at = @At("HEAD"), cancellable = true)
    private void hyblocker$onHearts(CallbackInfo ci) {
        if (hyblocker$hideHearts()) ci.cancel();
    }

    @Inject(method = "extractFood", at = @At("HEAD"), cancellable = true)
    private void hyblocker$onHunger(CallbackInfo ci) {
        if (hyblocker$hideHunger()) ci.cancel();
    }

    @Inject(method = "extractArmor", at = @At("HEAD"), cancellable = true)
    private static void hyblocker$onArmorBar(CallbackInfo ci) {
        if (hyblocker$hideArmorBar()) ci.cancel();
    }

    @Inject(method = "extractAirBubbles", at = @At("HEAD"), cancellable = true)
    private void hyblocker$onAir(CallbackInfo ci) {
        if (hyblocker$hideAir()) ci.cancel();
    }
    *///?}

    @Unique
    private static boolean hyblocker$isActive() {
        return HypixelPackets.INSTANCE.getOnHypixel() && HyBlockerConfig.INSTANCE.getHideHudElements();
    }

    @Unique
    private static boolean hyblocker$isNotPlaying() {
        return !HypixelPackets.INSTANCE.getInGame() || HypixelPackets.INSTANCE.getGameType() == null || HypixelPackets.INSTANCE.getServerName().equals("limbo");
    }

    @Unique
    private static boolean hyblocker$hideHearts() {
        if (!hyblocker$isActive()) return false;

        //? if 1.8.9
        var player = Minecraft.getMinecraft().thePlayer;
        //? else
        //var player = Minecraft.getInstance().player;

        if (player == null) return false;
        boolean fullHealth = player.getHealth() == player.getMaxHealth();
        GameType gameType = HypixelPackets.INSTANCE.getGameType();

        if (hyblocker$isNotPlaying()) {
            if (HypixelPackets.INSTANCE.getInLobby() && gameType == GameType.DUELS) {
                //? if 1.8.9 {
                var stack = player.inventory.getStackInSlot(8);
                return stack == null || stack.getItem() != Item.getItemFromBlock(Blocks.barrier);
                //?} else {
                /*return player.getInventory().getItem(8).getItem() != Items.BARRIER;
                *///?}
            }
            // Rough check for whether the player has engaged in PvP
            return fullHealth;
        }

        String mode = HypixelPackets.INSTANCE.getMode();
        if (gameType == GameType.HOUSING || gameType == GameType.MURDER_MYSTERY || gameType == GameType.BUILD_BATTLE
            || gameType == GameType.QUAKECRAFT || gameType == GameType.REPLAY) return fullHealth;
        if (gameType == GameType.TNTGAMES) return !mode.contains("CAPTURE") && !mode.contains("PVPRUN") && fullHealth;

        return switch (mode) {
            case "DUELS_PARKOUR", "DUELS_BOWSPLEEF_DUEL", "DUELS_BOXING_DUEL", "PIXEL_PARTY", "PIXEL_PARTY_HYPER",
                 "HOLE_IN_THE_WALL", "SOCCER", "DRAW_THEIR_THING", "DROPPER" -> fullHealth;
            // Lowered health is only decoration here
            case "ENDER" -> true;
            default -> false;
        };
    }

    @Unique
    private static boolean hyblocker$hideHunger() {
        if (!hyblocker$isActive()) return false;
        if (hyblocker$isNotPlaying()) return true;

        GameType gameType = HypixelPackets.INSTANCE.getGameType();
        String mode = HypixelPackets.INSTANCE.getMode();
        if (gameType == GameType.BEDWARS || gameType == GameType.MURDER_MYSTERY || gameType == GameType.HOUSING
            || gameType == GameType.PAINTBALL || gameType == GameType.PIT || gameType == GameType.DUELS
            || gameType == GameType.BUILD_BATTLE || gameType == GameType.QUAKECRAFT || gameType == GameType.WOOL_GAMES
            || gameType == GameType.SKYBLOCK || gameType == GameType.REPLAY) return true;
        if (gameType == GameType.TNTGAMES) return !mode.contains("CAPTURE");

        return switch (mode) {
            case "PIXEL_PARTY", "PIXEL_PARTY_HYPER", "PVP_CTW", "ZOMBIES_DEAD_END", "ZOMBIES_BAD_BLOOD",
                 "ZOMBIES_ALIEN_ARCADIUM", "HIDE_AND_SEEK_PROP_HUNT", "HIDE_AND_SEEK_PARTY_POOPER", "MINI_WALLS",
                 "STARWARS", "HOLE_IN_THE_WALL", "SOCCER", "ONEINTHEQUIVER", "DRAW_THEIR_THING", "ENDER", "DROPPER",
                 "DISASTERS" -> true;
            default -> false;
        };
    }

    @Unique
    private static boolean hyblocker$hideArmorBar() {
        if (!hyblocker$isActive()) return false;
        if (hyblocker$isNotPlaying()) return true;

        GameType gameType = HypixelPackets.INSTANCE.getGameType();
        String mode = HypixelPackets.INSTANCE.getMode();
        if (gameType == GameType.MURDER_MYSTERY || gameType == GameType.BUILD_BATTLE || gameType == GameType.QUAKECRAFT
            || gameType == GameType.TNTGAMES || gameType == GameType.SKYBLOCK || gameType == GameType.REPLAY) return true;
        if (gameType == GameType.DUELS) return !mode.contains("DUELS_SW_DUEL") && !mode.contains("DUELS_UHC_MEETUP_DUEL");

        return mode.equals("SOCCER") || mode.equals("ONEINTHEQUIVER") || mode.equals("ENDER") || mode.equals("DROPPER");
    }

    @Unique
    private static boolean hyblocker$hideAir() {
        if (!hyblocker$isActive()) return false;
        if (hyblocker$isNotPlaying()) return true;

        GameType gameType = HypixelPackets.INSTANCE.getGameType();
        return gameType == GameType.BUILD_BATTLE || gameType == GameType.REPLAY || (gameType == GameType.ARCADE && HypixelPackets.INSTANCE.getMode().contains("DROPPER"));
    }
}
