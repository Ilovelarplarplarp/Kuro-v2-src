package kuro.core.data;

import kuro.core.util.StrafeFixModule;
import kuro.module.registry.RegistryComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.MathHelper;

public final class DataComponent13 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public static boolean check() {
      if (RegistryComponent.REF == null) {
         return false;
      }

      StrafeFixModule strafeFixModule = RegistryComponent.REF.compute(StrafeFixModule.class);
      return strafeFixModule != null && strafeFixModule.check_36();
   }

   public static boolean checkAlt() {
      return check() && DataComponent18.REF.check() && MC.player != null;
   }

   public static float getFloat() {
      if (!checkAlt()) {
         return MC.player != null ? MC.player.getYaw() : 0.0F;
      } else {
         return DataComponent18.REF.getFloat();
      }
   }

   public static PlayerInput getPlayerInput() {
      return MC.player != null && MC.player.input != null && MC.player.input.playerInput != null ? MC.player.input.playerInput : PlayerInput.DEFAULT;
   }

   public static float computeFloat(float f, float g) {
      int num = computeInt(f, g);
      float fVal = g + (num - 4) * 45.0F;
      return MathHelper.wrapDegrees(fVal - f);
   }

   public static int computeInt(float f, float g) {
      float fVal = MathHelper.wrapDegrees(f - g + 22.5F);
      return (int)(fVal + 180.0F) / 45 % 8;
   }
}
