package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import net.minecraft.client.gui.GuiPlayerTabOverlay;
//?} else {
/*import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import java.util.Optional;
*///?}
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.location.HypixelPackets;

@Mixin(
        //? if 1.8.9
        GuiPlayerTabOverlay.class
        //? else
        //PlayerTabOverlay.class
)
abstract class HideRanksAndGuildTagsMixin {
    @Unique
    private static final Pattern hyblocker$RANK = Pattern.compile("^(?:§.)*(\\[[^]]*](?:§.)* )");

    @Unique
    private static final Pattern hyblocker$GUILD_TAG = Pattern.compile("( (?:§.)*\\[[^]]*](?:§.)*)$");

    //? if 1.8.9 {
    @ModifyReturnValue(method = "getPlayerName", at = @At("RETURN"))
    private String hyblocker$cleanName(String name) {
        boolean[] hidden = hyblocker$hiddenChars(name);
        return hidden == null ? name : hyblocker$strip(name, hidden, 0);
    }
    //?} else {
    /*@ModifyReturnValue(method = "getNameForDisplay", at = @At("RETURN"))
    private Component hyblocker$cleanName(Component name) {
        boolean[] hidden = hyblocker$hiddenChars(name.getString());
        if (hidden == null) return name;

        MutableComponent result = Component.empty();
        int[] offset = {0};
        //? if >=26.4
        //name.visitUnbounded((style, part) -> {
        //? else
        name.visit((style, part) -> {
            result.append(Component.literal(hyblocker$strip(part, hidden, offset[0])).withStyle(style));
            offset[0] += part.length();
            return Optional.empty();
        }, Style.EMPTY);
        return result;
    }
    *///?}

    @Unique
    private static boolean[] hyblocker$hiddenChars(String name) {
        if (!HypixelPackets.INSTANCE.getInLobby()) return null;

        boolean[] hidden = new boolean[name.length()];
        boolean found = false;
        if (HyBlockerConfig.INSTANCE.getHidePlayerRanksInTab()) found = hyblocker$mark(hyblocker$RANK.matcher(name), hidden);
        if (HyBlockerConfig.INSTANCE.getHideGuildTagsInTab()) found |= hyblocker$mark(hyblocker$GUILD_TAG.matcher(name), hidden);
        return found ? hidden : null;
    }

    @Unique
    private static boolean hyblocker$mark(Matcher matcher, boolean[] hidden) {
        if (!matcher.find()) return false;
        Arrays.fill(hidden, matcher.start(1), matcher.end(1), true);
        return true;
    }

    @Unique
    private static String hyblocker$strip(String text, boolean[] hidden, int offset) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            if (!hidden[offset + i]) result.append(text.charAt(i));
        }
        return result.toString();
    }
}
