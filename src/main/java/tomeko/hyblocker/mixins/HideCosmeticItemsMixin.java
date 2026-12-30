package tomeko.hyblocker.mixins;

import net.hypixel.data.type.GameType;
//? if 1.8.9 {
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
//?} else {
/*import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
*///?}
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import tomeko.hyblocker.config.FeatureData;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.utils.HypixelPackets;

@Mixin(
        //? if 1.8.9
        RenderManager.class
        //? else
        //EntityRenderDispatcher.class
)
abstract class HideCosmeticItemsMixin {
    @ModifyReturnValue(method = "shouldRender", at = @At("RETURN"))
    private boolean hyblocker$hideCosmeticItems(boolean original, @Local(argsOnly = true) Entity entity) {
        if (!original || !(HypixelPackets.INSTANCE.getInGame() && ((HyBlockerConfig.INSTANCE.getHideArcadeCosmetics() && HypixelPackets.INSTANCE.getGameType() == GameType.ARCADE) || (HyBlockerConfig.INSTANCE.getHideDuelsCosmetics() && HypixelPackets.INSTANCE.getGameType() == GameType.DUELS))))
            return original;

        //? if 1.8.9 {
        if (!(entity instanceof EntityItem item) || item.getEntityItem() == null) return original;
        var key = Item.itemRegistry.getNameForObject(item.getEntityItem().getItem());
        return key == null || !FeatureData.INSTANCE.getCosmeticItems().contains(key.getResourcePath());
        //?} else {
        /*if (!(entity instanceof ItemEntity item)) return original;
        return !FeatureData.INSTANCE.getCosmeticItems().contains(item.getItem().getItem().getDescriptionId());
        *///?}
    }
}
