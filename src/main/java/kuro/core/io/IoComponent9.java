package kuro.core.io;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;

public final class IoComponent9 {
   public static IoComponent9.Contract ref = null;

   public static void applyAlt(IoComponent9.Contract arg) {
      ref = arg;
   }

   public static void apply(IoComponent9.Contract arg) {
      if (ref == arg) {
         ref = null;
      }
   }

   public static boolean matches(float f, MatrixStack matrixStack, Arm arm) {
      IoComponent9.Contract contract = ref;
      return contract != null && contract.matches(f, matrixStack, arm);
   }

   public static void apply(Hand hand, MatrixStack matrixStack) {
      if (ref != null) {
         ref.apply(hand, matrixStack);
      }
   }

   public interface Contract {
      boolean matches(float f, MatrixStack matrixStack, Arm arm);

      void apply(Hand hand, MatrixStack matrixStack);
   }
}
