package kuro.render.gui;

import kuro.input.InputComponent6;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec3d;

public final class GuiComponent15 {
   public static double computeDouble(Entity entity) {
      Vec3d vec = entity.getVelocity();
      return Math.sqrt(vec.x * vec.x + vec.z * vec.z);
   }

   public static boolean matches(PlayerInput playerInput) {
      return playerInput != null && (playerInput.forward() || playerInput.backward() || playerInput.left() || playerInput.right());
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity) {
      return clientPlayerEntity != null && clientPlayerEntity.input != null && matches(clientPlayerEntity.input.playerInput);
   }

   public static float computeFloat(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity == null) {
         return 0.0F;
      }

      float fVal = clientPlayerEntity.getYaw();
      PlayerInput playerInput2 = clientPlayerEntity.input != null ? clientPlayerEntity.input.playerInput : PlayerInput.DEFAULT;
      return InputComponent6.KK.computeFloat(fVal, playerInput2.forward(), playerInput2.left(), playerInput2.right(), playerInput2.backward());
   }

   public static Vec3d computeVec3d(Vec3d vec3d, double d, double e, float f) {
      double dVal = 1.0 - e;
      double dVal2 = vec3d.x * dVal;
      double dVal3 = vec3d.z * dVal;
      double dVal4 = d * e;
      double dVal5 = Math.toRadians(f);
      return new Vec3d(dVal2 - Math.sin(dVal5) * dVal4, vec3d.y, dVal3 + Math.cos(dVal5) * dVal4);
   }
}
