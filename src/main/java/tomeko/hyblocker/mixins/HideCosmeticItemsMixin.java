package tomeko.hyblocker.mixins;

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
import tomeko.hyblocker.config.CosmeticsData;

@Mixin(
        //? if 1.8.9
        RenderManager.class
        //? else
        //EntityRenderDispatcher.class
)
abstract class HideCosmeticItemsMixin {
    @ModifyReturnValue(method = "shouldRender", at = @At("RETURN"))
    private boolean hyblocker$hideCosmeticItems(boolean original, @Local(argsOnly = true) Entity entity) {
        if (!original || !CosmeticsData.INSTANCE.shouldHideCosmetics())
            return original;

        //? if 1.8.9 {
        if (!(entity instanceof EntityItem item) || item.getEntityItem() == null) return original;
        var key = Item.itemRegistry.getNameForObject(item.getEntityItem().getItem());
        return key == null || !CosmeticsData.INSTANCE.isCosmeticItem(key.toString());
        //?} else {
        /*if (!(entity instanceof ItemEntity item)) return original;
        return !CosmeticsData.INSTANCE.isCosmeticItem(item.getItem().getItem().getDescriptionId());
        *///?}
    }
}