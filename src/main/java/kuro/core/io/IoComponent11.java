package kuro.core.io;

import kuro.input.InputComponent6;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.MathHelper;

public final class IoComponent11 {
   public static IoComponent11.Contract ref;
   public static int count = 0;
   public static boolean flag;
   public static float amount = 1.0F;
   public static float amountAlt = 0.0F;
   public static boolean flagAlt;
   public static float amountNext;
   public static float amountMain;

   public static void apply(IoComponent11.Contract arg) {
      ref = arg;
   }

   public static void apply(int i) {
      count = Math.max(count, i);
   }

   public static float computeFloat(float f) {
      return ref == null ? f : ref.computeFloat(f);
   }

   public static PlayerInput computePlayerInput(PlayerInput playerInput) {
      if (count > 0) {
         count--;
         return PlayerInput.DEFAULT;
      }

      PlayerInput playerInput2 = ref == null ? playerInput : ref.computePlayerInput(playerInput);
      if (!flag) {
         return playerInput2;
      }

      flag = false;
      PlayerInput playerInput3 = computePlayerInput(playerInput2, amount, amountAlt);
      if (ref != null) {
         ref.apply(!playerInput3.equals(playerInput2));
      }

      return playerInput3;
   }

   public static PlayerInput computePlayerInput(PlayerInput playerInput, float f, float g) {
      if (playerInput == null) {
         return PlayerInput.DEFAULT;
      }

      float fVal = (playerInput.left() ? 1.0F : 0.0F) - (playerInput.right() ? 1.0F : 0.0F);
      float fVal2 = (playerInput.forward() ? 1.0F : 0.0F) - (playerInput.backward() ? 1.0F : 0.0F);
      int num = 0;
      int num2 = 0;
      if (fVal != 0.0F || fVal2 != 0.0F) {
         double dVal = Math.atan2(fVal2 * f + fVal * g, fVal * f - fVal2 * g);
         double dVal2 = Math.round(dVal / (Math.PI / 4)) * (Math.PI / 4);
         num = (int)Math.round(Math.cos(dVal2));
         num2 = (int)Math.round(Math.sin(dVal2));
      }

      return new PlayerInput(num2 > 0, num2 < 0, num > 0, num < 0, playerInput.jump(), playerInput.sneak(), playerInput.sprint());
   }

   public static boolean checkAlt() {
      return ref != null && ref.checkMain();
   }

   public static boolean checkSub() {
      return ref != null && ref.checkAlt();
   }

   public static boolean checkExtra() {
      return ref != null && ref.checkNext();
   }

   public static boolean checkNext() {
      return ref != null && ref.checkExt();
   }

   public static boolean checkMain() {
      return ref != null && ref.checkExtra();
   }

   public static void apply(ClientPlayerEntity clientPlayerEntity) {
      flag = false;
      if (ref != null && ref.checkExtra()) {
         ref.apply(clientPlayerEntity);
      } else {
         applyMain(clientPlayerEntity);
      }

      applyNext(clientPlayerEntity);
   }

   public static void applyMain(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity != null) {
         float[] fValArr = InputComponent6.get();
         if (fValArr != null) {
            float fVal = MathHelper.wrapDegrees(fValArr[0] - clientPlayerEntity.getYaw());
            float fVal2 = Math.clamp(fValArr[1], -90.0F, 90.0F) - clientPlayerEntity.getPitch();
            if (!(Math.abs(fVal) < 0.05F) || !(Math.abs(fVal2) < 0.05F)) {
               apply(fVal);
            }
         }
      }
   }

   public static void apply(float f) {
      float fVal = (float)Math.toRadians(-f);
      amount = (float)Math.cos(fVal);
      amountAlt = (float)Math.sin(fVal);
      flag = true;
   }

   public static void applyNext(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity == null) {
         flagAlt = false;
      } else {
         float[] fValArr = InputComponent6.get();
         if (fValArr == null) {
            applyAlt(clientPlayerEntity);
         } else {
            float fVal = clientPlayerEntity.getYaw();
            float fVal2 = clientPlayerEntity.getPitch();
            float fVal3 = fValArr[0];
            float fVal4 = Math.clamp(fValArr[1], -90.0F, 90.0F);
            if (Math.abs(MathHelper.wrapDegrees(fVal3 - fVal)) < 0.05F && Math.abs(fVal4 - fVal2) < 0.05F) {
               applyAlt(clientPlayerEntity);
            } else {
               if (!flagAlt) {
                  amountNext = fVal;
                  amountMain = fVal2;
                  flagAlt = true;
               }

               clientPlayerEntity.setYaw(fVal3);
               clientPlayerEntity.setPitch(fVal4);
            }
         }
      }
   }

   public static void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      if (flagAlt) {
         flagAlt = false;
         if (clientPlayerEntity != null) {
            clientPlayerEntity.setYaw(amountNext);
            clientPlayerEntity.setPitch(amountMain);
         }
      }
   }

   public static boolean check() {
      return flagAlt;
   }

   public static void applySub(ClientPlayerEntity clientPlayerEntity) {
      if (flagAlt && clientPlayerEntity != null) {
         clientPlayerEntity.renderYaw = amountNext;
         clientPlayerEntity.renderPitch = amountMain;
      }
   }

   public interface Contract {
      float computeFloat(float f);

      PlayerInput computePlayerInput(PlayerInput playerInput);

      boolean checkMain();

      boolean checkAlt();

      boolean checkNext();

      boolean checkExt();

      boolean checkExtra();

      void apply(ClientPlayerEntity clientPlayerEntity);

      void apply(boolean bl);
   }
}
