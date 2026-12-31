package kuro.mixin;

import com.llamalad7.mixinextras.injector.WrapWithCondition;
import java.io.IOException;
import java.net.InetAddress;
import java.net.MulticastSocket;
import net.minecraft.client.network.LanServerQueryManager.LanServerDetector;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LanServerDetector.class)
public class LanServerQueryManager_LanServerDetectorMixin {
   @Shadow
   @Final
   private InetAddress field_5534;
   @Shadow
   @Final
   private MulticastSocket field_5535;

   @WrapWithCondition(method = "<init>", at = @At(value = "INVOKE", target = "Ljava/net/MulticastSocket;joinGroup(Ljava/net/InetAddress;)V"))
   private boolean kuro$deferJoin(MulticastSocket multicastSocket, InetAddress inetAddress) {
      return false;
   }

   @Inject(method = "run", at = @At("HEAD"))
   private void kuro$joinOnDetectorThread(CallbackInfo callbackInfo) {
      try {
         this.field_5535.joinGroup(this.field_5534);
      } catch (IOException ioErr) {
         ((Thread)(Object)this).interrupt();
      }
   }
}
