package kuro.mixin;

import kuro.input.InputComponent17;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerInteractItemC2SPacket.class)
public abstract class PlayerInteractItemC2SPacketMixin {
   @Mutable
   @Shadow
   @Final
   private float field_51930;
   @Mutable
   @Shadow
   @Final
   private float field_51931;

   @Inject(method = "<init>(Lnet/minecraft/class_1268;IFF)V", at = @At("RETURN"))
   private void kuro$modifyRotation(Hand hand, int i, float f, float g, CallbackInfo callbackInfo) {
      if (InputComponent17.check()) {
         this.field_51930 = InputComponent17.getFloatAlt();
         this.field_51931 = InputComponent17.getFloat();
      }
   }
}
