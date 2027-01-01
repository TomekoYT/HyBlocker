package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
//?} else {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
*///?}
import net.hypixel.data.type.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.location.HypixelPackets;

@Mixin(
        //? if 1.8.9
        LayerArmorBase.class
        //? else
        //HumanoidMobRenderer.class
)
abstract class HideArmorMixin {
    //? if 1.8.9 {
    @ModifyReturnValue(method = "getCurrentArmor", at = @At("RETURN"))
    private ItemStack hyblocker$hideArmor(ItemStack stack) {
        if (stack == null || !(stack.getItem() instanceof ItemArmor armor)) return stack;
        return hyblocker$shouldHide(armor.getArmorMaterial() == ItemArmor.ArmorMaterial.LEATHER) ? null : stack;
    }
    //?} else {
    /*@ModifyExpressionValue(method = "getEquipmentIfRenderable", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer;shouldRender(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;)Z"))
    private static boolean hyblocker$hideArmor(boolean shouldRender, @Local ItemStack stack) {
        var equippable = stack.get(DataComponents.EQUIPPABLE);
        if (!shouldRender || equippable == null || equippable.assetId().isEmpty()) return shouldRender;
        return !hyblocker$shouldHide(equippable.assetId().get().identifier().getPath().startsWith("leather"));
    }
    *///?}

    @Unique
    private static boolean hyblocker$shouldHide(boolean leather) {
        if (!HypixelPackets.INSTANCE.getOnHypixel() || !HyBlockerConfig.INSTANCE.getHideArmor()) return false;

        GameType gameType = HypixelPackets.INSTANCE.getGameType();
        String mode = HypixelPackets.INSTANCE.getMode();
        if (mode.isEmpty()) return false;
        if (!leather) return gameType == GameType.DUELS && (mode.contains("CLASSIC") || mode.contains("UHC"));

        if (gameType == GameType.BEDWARS) return !mode.contains("LUCKY");
        if (gameType == GameType.ARCADE) return mode.contains("PVP_CTW");
        return gameType == GameType.DUELS && (mode.contains("BRIDGE") || mode.contains("CAPTURE") || mode.contains("ARENA"));
    }
}
