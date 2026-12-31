package kuro.mixin;

import kuro.core.geom.GeomComponent;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import kuro.neo.pathing.debug.ServerCorrections;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientPlayerEntity.class, priority = Integer.MAX_VALUE)
public abstract class ClientPlayerEntityMixin {
   @Unique
   private static final Logger neopathfinder$LOG = LoggerFactory.getLogger("NeoPathfinder-Net");
   @Unique
   private float neopathfinder$serverYaw = 0.0F;
   @Unique
   private float neopathfinder$serverPitch = 0.0F;
   @Unique
   private float neopathfinder$savedYaw = 0.0F;
   @Unique
   private float neopathfinder$savedPitch = 0.0F;
   @Unique
   private boolean neopathfinder$sentRotation = false;
   @Unique
   private boolean neopathfinder$restoreRotation = false;
   @Unique
   private static int neopathfinder$lastTickSeen = -1;

   @Inject(require = 0, method = "method_3136", at = @At("HEAD"))
   private void onSendMovementPacketsPre(CallbackInfo callbackInfo) {
      ClientPlayerEntity player = (ClientPlayerEntity)(Object)this;
      if (!RotationManager.checkNext()) {
         this.neopathfinder$sentRotation = false;
      } else {
         this.neopathfinder$sentRotation = true;
         Float fObj = RotationManager.getFloatNext();
         Float fObj2 = RotationManager.getFloatCore();
         float fVal = fObj != null ? fObj : player.getYaw();
         float fVal2 = fObj2 != null ? fObj2 : player.getPitch();
         GeomComponent geomComponent = new GeomComponent(fVal, fVal2);
         GeomComponent.apply(geomComponent);
         this.neopathfinder$serverYaw = geomComponent.amount;
         this.neopathfinder$serverPitch = geomComponent.amountAlt;
         if (fObj != null) {
            this.neopathfinder$savedYaw = player.getYaw();
            this.neopathfinder$savedPitch = player.getPitch();
            this.neopathfinder$restoreRotation = true;
            player.setYaw(geomComponent.amount);
            player.setPitch(geomComponent.amountAlt);
         }
      }
   }

   @Inject(require = 0, method = "method_3136", at = @At("TAIL"))
   private void onSendMovementPacketsPost(CallbackInfo callbackInfo) {
      ClientPlayerEntity player = (ClientPlayerEntity)(Object)this;
      if (this.neopathfinder$restoreRotation) {
         this.neopathfinder$restoreRotation = false;
         player.setYaw(this.neopathfinder$savedYaw);
         player.setPitch(this.neopathfinder$savedPitch);
      }

      boolean flag = this.neopathfinder$sentRotation;
      RotationManager.updateNext();
      if (flag) {
         PlayerInput playerInput2 = player.input.playerInput;
         BlockPos blockPos = player.getSteppingPos();
         BlockState state = player.getEntityWorld().getBlockState(blockPos);
         String str = String.format(
            "sent yaw=%s pitch=%s pos=(%s, %s, %s) vel=(%s, %s, %s) onGround=%s hColl=%s keys(f=%s b=%s l=%s r=%s jump=%s shift=%s sprint=%s) stateSprint=%s below=%s friction=%s jumpTrigger=%s",
            String.format("%.3f", this.neopathfinder$serverYaw),
            String.format("%.3f", this.neopathfinder$serverPitch),
            String.format("%.5f", player.getX()),
            String.format("%.5f", player.getY()),
            String.format("%.5f", player.getZ()),
            String.format("%.4f", player.getVelocity().x),
            String.format("%.4f", player.getVelocity().y),
            String.format("%.4f", player.getVelocity().z),
            player.isOnGround(),
            player.horizontalCollision,
            playerInput2.forward(),
            playerInput2.backward(),
            playerInput2.left(),
            playerInput2.right(),
            playerInput2.jump(),
            playerInput2.sneak(),
            playerInput2.sprint(),
            player.isSprinting(),
            state,
            state.getBlock().getSlipperiness(),
            ((PlayerEntityAccessor)player).kuroJumpTriggerTime()
         );
         ServerCorrections.REF.apply(str);
      }
   }
}
