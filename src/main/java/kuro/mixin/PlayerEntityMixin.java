package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import kuro.core.cfg.CfgComponent3;
import kuro.event.KuroEvent2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
   @ModifyReturnValue(method = "method_21825", at = @At("RETURN"))
   private boolean kuro$blockEdge(boolean bl) {
      if ((Object)this != MinecraftClient.getInstance().player) {
         return bl;
      }

      CfgComponent3 cfgComponent3 = new CfgComponent3();
      KuroEvent2.REF.computeEvent(cfgComponent3);
      return bl || cfgComponent3.checkSub();
   }
}
