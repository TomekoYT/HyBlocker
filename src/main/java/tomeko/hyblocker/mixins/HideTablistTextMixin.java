package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import java.util.Arrays;
//?} else {
/*import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import java.util.Optional;
*///?}
import java.util.ArrayList;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.config.LanguageData;
import tomeko.hyblocker.location.HypixelPackets;
import tomeko.hyblocker.utils.StringHelperKt;

@Mixin(
        //? if 1.8.9
        GuiPlayerTabOverlay.class
        //? else
        //PlayerTabOverlay.class
)
abstract class HideTablistTextMixin {
    private final static String hyblocker$onlineStatusPattern = LanguageData.INSTANCE.getONLINE_STATUS().getPattern();

    //? if 1.8.9 {
    @Shadow
    private IChatComponent header;
    @Shadow
    private IChatComponent footer;

    @Unique
    private IChatComponent hyblocker$header;
    @Unique
    private IChatComponent hyblocker$footer;

    @Inject(method = "setHeader", at = @At("HEAD"))
    private void hyblocker$saveHeader(IChatComponent text, CallbackInfo ci) {
        hyblocker$header = text;
    }

    @Inject(method = "setFooter", at = @At("HEAD"))
    private void hyblocker$saveFooter(IChatComponent text, CallbackInfo ci) {
        hyblocker$footer = text;
    }

    @Inject(method = "resetFooterHeader", at = @At("HEAD"))
    private void hyblocker$forget(CallbackInfo ci) {
        hyblocker$header = null;
        hyblocker$footer = null;
    }

    @Inject(method = "updatePlayerList", at = @At("HEAD"))
    private void hyblocker$applyTextRemoval(boolean visible, CallbackInfo ci) {
        if (!visible) return;
        header = hyblocker$removeText(hyblocker$header);
        footer = hyblocker$removeText(hyblocker$footer);
    }

    @Unique
    private IChatComponent hyblocker$removeText(IChatComponent text) {
        if (text == null || !HypixelPackets.INSTANCE.getOnHypixel()) return text;

        List<String> lines = Arrays.asList(text.getFormattedText().split("\n"));
        if (lines.stream().noneMatch(line -> hyblocker$shouldHide(line))) return text;

        List<String> kept = new ArrayList<>(lines);
        kept.removeIf(line -> hyblocker$shouldHide(line));
        while (!kept.isEmpty() && hyblocker$isBlank(kept.getFirst())) kept.removeFirst();
        while (!kept.isEmpty() && hyblocker$isBlank(kept.getLast())) kept.removeLast();
        return kept.isEmpty() ? null : new ChatComponentText(String.join("\n", kept));
    }
    //?} else {
    /*@Shadow
    private Component header;
    @Shadow
    private Component footer;

    @Unique
    private Component hyblocker$header;
    @Unique
    private Component hyblocker$footer;

    @Inject(method = "setHeader", at = @At("HEAD"))
    private void hyblocker$saveHeader(Component text, CallbackInfo ci) {
        hyblocker$header = text;
    }

    @Inject(method = "setFooter", at = @At("HEAD"))
    private void hyblocker$saveFooter(Component text, CallbackInfo ci) {
        hyblocker$footer = text;
    }

    @Inject(method = "reset", at = @At("HEAD"))
    private void hyblocker$forget(CallbackInfo ci) {
        hyblocker$header = null;
        hyblocker$footer = null;
    }

    @Inject(method = "setVisible", at = @At("HEAD"))
    private void hyblocker$applyTextRemoval(boolean visible, CallbackInfo ci) {
        if (!visible) return;
        header = hyblocker$removeText(hyblocker$header);
        footer = hyblocker$removeText(hyblocker$footer);
    }

    @Unique
    private Component hyblocker$removeText(Component text) {
        if (text == null || !HypixelPackets.INSTANCE.getOnHypixel()) return text;

        List<List<Component>> lines = new ArrayList<>();
        lines.add(new ArrayList<>());
        //? if >=26.4
        //text.visitUnbounded((style, part) -> {
        //? else
        text.visit((style, part) -> {
            String[] pieces = part.split("\n", -1);
            for (int i = 0; i < pieces.length; i++) {
                if (i > 0) lines.add(new ArrayList<>());
                if (!pieces[i].isEmpty()) lines.getLast().add(Component.literal(pieces[i]).withStyle(style));
            }
            return Optional.empty();
        }, Style.EMPTY);

        if (!lines.removeIf(line -> hyblocker$shouldHide(hyblocker$plain(line)))) return text;
        while (!lines.isEmpty() && hyblocker$isBlank(hyblocker$plain(lines.getFirst()))) lines.removeFirst();
        while (!lines.isEmpty() && hyblocker$isBlank(hyblocker$plain(lines.getLast()))) lines.removeLast();
        if (lines.isEmpty()) return null;

        MutableComponent result = Component.empty();
        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) result.append("\n");
            lines.get(i).forEach(result::append);
        }
        return result;
    }
    *///?}

    @Unique
    private static boolean hyblocker$shouldHide(String line) {
        String plain = StringHelperKt.removeFormatting(line);
        return (HyBlockerConfig.INSTANCE.getHideAdsInTab() && (plain.contains("You are playing on MC.HYPIXEL.NET") || plain.contains("STORE.HYPIXEL.NET")))
                || (HyBlockerConfig.INSTANCE.getHideOnlineStatusFromTablist() && plain.matches(hyblocker$onlineStatusPattern));
    }

    @Unique
    private static boolean hyblocker$isBlank(String line) {
        return StringHelperKt.removeFormatting(line).isBlank();
    }

    //? if fabric {
    /*@Unique
    private static String hyblocker$plain(List<Component> line) {
        StringBuilder text = new StringBuilder();
        line.forEach(part -> text.append(part.getString()));
        return text.toString();
    }
    *///?}
}