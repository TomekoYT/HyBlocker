package tomeko.hyblocker.mixins;

//? if 1.8.9 {
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
//?} else {
/*import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
*///?}
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import tomeko.hyblocker.config.HyBlockerConfig;
import tomeko.hyblocker.location.HypixelPackets;
import net.hypixel.data.type.GameType;
import org.spongepowered.asm.mixin.Unique;
import net.minecraft.client.Minecraft;
import tomeko.hyblocker.utils.StringHelperKt;

@Mixin(
        //? if 1.8.9
        RenderManager.class
        //? else
        //EntityRenderDispatcher.class
)
abstract class ThePitSpawnEntitiesHiderMixin {
    @Unique
    private static Object hyblocker$world;

    @Unique
    private static Double hyblocker$spawnY;

    @ModifyReturnValue(method = "shouldRender", at = @At("RETURN"))
    private boolean hyblocker$reducePitLag(boolean original, @Local(argsOnly = true) Entity entity) {
        if (!original || HypixelPackets.INSTANCE.getGameType() != GameType.PIT) return original;

        //? if 1.8.9 {
        var mc = Minecraft.getMinecraft();
        var world = mc.theWorld;
        var player = mc.thePlayer;
        if (player == null) return original;
        double playerY = player.posY;
        double entityY = entity.posY;
        boolean living = entity instanceof EntityLivingBase;
        //?} else {
        /*var mc = Minecraft.getInstance();
        var world = mc.level;
        var player = mc.player;
        if (player == null) return original;
        double playerY = player.getY();
        double entityY = entity.getY();
        boolean living = entity instanceof LivingEntity;
        *///?}

        if (world != hyblocker$world) {
            hyblocker$world = world;
            hyblocker$spawnY = null;
        }

        // The spawn height is found from the "JUMP! FIGHT!" hologram
        if (hyblocker$spawnY == null) {
            if (hyblocker$isSpawnHologram(entity)) hyblocker$spawnY = entityY - 5;
            return original;
        }

        return !(HyBlockerConfig.INSTANCE.getThePitSpawnEntitiesHider() && living && entity != player
            && entityY > hyblocker$spawnY && playerY < hyblocker$spawnY);
    }

    @Unique
    private static boolean hyblocker$isSpawnHologram(Entity entity) {
        //? if ornithe {
        return entity instanceof EntityArmorStand stand
            && StringHelperKt.removeFormatting(stand.getCustomNameTag()).equals("JUMP! FIGHT!");
        //?} else {
        /*return entity instanceof ArmorStand stand && stand.getCustomName() != null
            && StringHelperKt.removeFormatting(stand.getCustomName().getString()).equals("JUMP! FIGHT!");
        *///?}
    }
}
