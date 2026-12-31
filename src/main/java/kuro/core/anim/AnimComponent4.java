package kuro.core.anim;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public final class AnimComponent4 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public static void apply(float f, float g) {
      if (AnimComponent.REF.checkAlt()) {
         AnimComponent.REF.applyAlt(f, g);
      } else {
         ClientPlayerEntity player2 = MC.player;
         if (player2 != null) {
            float fVal = player2.getYaw();
            float fVal2 = player2.getPitch();
            player2.setYaw((float)(fVal + f * 0.15));
            player2.setPitch(computeFloat((float)(fVal2 - g * 0.15)));
            player2.lastPitch = player2.lastPitch + (player2.getPitch() - fVal2);
            player2.lastYaw = player2.lastYaw + (player2.getYaw() - fVal);
            player2.headYaw = player2.getYaw();
         }
      }
   }

   public static void applyAlt(float f, float g) {
      if (AnimComponent.REF.checkAlt()) {
         AnimComponent.REF.apply(f, g);
      } else {
         ClientPlayerEntity player2 = MC.player;
         if (player2 != null) {
            float fVal = player2.getYaw();
            float fVal2 = player2.getPitch();
            player2.setYaw(f);
            player2.setPitch(computeFloat(g));
            player2.lastPitch = player2.lastPitch + (player2.getPitch() - fVal2);
            player2.lastYaw = player2.lastYaw + (player2.getYaw() - fVal);
         }
      }
   }

   public static float computeFloat(float f) {
      return f < -90.0F ? -90.0F : Math.min(f, 90.0F);
   }
}
