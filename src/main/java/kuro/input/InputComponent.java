package kuro.input;

import net.minecraft.client.network.ClientPlayerEntity;

public final class InputComponent {
   public static final float JK = 0.15F;

   public static void apply(ClientPlayerEntity clientPlayerEntity, float f, float g) {
      if (clientPlayerEntity != null) {
         float fVal = clientPlayerEntity.getYaw();
         float fVal2 = clientPlayerEntity.getPitch();
         clientPlayerEntity.setYaw(fVal + f * 0.15F);
         clientPlayerEntity.setPitch(Math.clamp(fVal2 - g * 0.15F, -90.0F, 90.0F));
         clientPlayerEntity.lastYaw = clientPlayerEntity.lastYaw + (clientPlayerEntity.getYaw() - fVal);
         clientPlayerEntity.lastPitch = clientPlayerEntity.lastPitch + (clientPlayerEntity.getPitch() - fVal2);
         clientPlayerEntity.lastHeadYaw = clientPlayerEntity.headYaw;
         clientPlayerEntity.headYaw = clientPlayerEntity.getYaw();
      }
   }

   public static void applyAlt(ClientPlayerEntity clientPlayerEntity, float f, float g) {
      if (clientPlayerEntity != null) {
         float fVal = clientPlayerEntity.getYaw();
         float fVal2 = clientPlayerEntity.getPitch();
         clientPlayerEntity.setYaw(f);
         clientPlayerEntity.setPitch(Math.clamp(g, -90.0F, 90.0F));
         clientPlayerEntity.lastYaw = clientPlayerEntity.lastYaw + (clientPlayerEntity.getYaw() - fVal);
         clientPlayerEntity.lastPitch = clientPlayerEntity.lastPitch + (clientPlayerEntity.getPitch() - fVal2);
      }
   }
}
