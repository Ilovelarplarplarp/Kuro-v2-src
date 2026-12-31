package kuro.module.world;

import java.util.List;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.joml.Matrix4f;

public class WorldComponent12 extends RegistryComponent4 {
   public static final List<String> LIST = List.of("Vanilla", "Spin", "Spiral", "Rise", "Burst", "Bounce", "Hide");
   public static final double VALUE = 2.0;
   public static WorldComponent12 ref;
   public static long longVal = Long.MIN_VALUE;
   public static boolean flag;
   public final kuro.core.world.WorldComponent12 refAlt = new kuro.core.world.WorldComponent12("Style", "How the totem moves when you pop", "Spin", LIST);
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10("Speed", "How fast it plays; 1 is vanilla", 1.0, 1.0, 3.0, 0.1);
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10("Size", "How big the totem shows", 1.0, 0.4, 1.6, 0.05);

   public WorldComponent12() {
      super("Totem Animation", "Custom styles and speed for the totem pop animation", RegistryMode.REFMain);
      this.apply(this.refAlt, this.refNext, this.refMain);
      ref = this;
   }

   public static void apply(ItemStack itemStack) {
      if (itemStack != null && itemStack.isOf(Items.TOTEM_OF_UNDYING)) {
         longVal = System.nanoTime();
      }
   }

   public static double getDouble() {
      WorldComponent12 worldComponent12 = ref;
      if (worldComponent12 != null && worldComponent12.check_36() && longVal != Long.MIN_VALUE) {
         double dVal = (System.nanoTime() - longVal) / 1.0E9;
         return dVal > 2.2 ? -1.0 : dVal;
      } else {
         return -1.0;
      }
   }

   public static float computeFloat(float f) {
      double dVal = getDouble();
      return dVal < 0.0 ? f : f + (float)((ref.refNext.getDoubleMain() - 1.0) * dVal * 20.0);
   }

   public static boolean matches(MatrixStack matrixStack) {
      flag = false;
      double dVal = getDouble();
      if (dVal < 0.0) {
         return true;
      } else {
         WorldComponent12 worldComponent12 = ref;
         double dVal2 = dVal * worldComponent12.refNext.getDoubleMain() / 2.0;
         if (!worldComponent12.refAlt.matches("Hide") && !(dVal2 >= 1.0)) {
            matrixStack.push();
            flag = true;
            apply(matrixStack, worldComponent12.refAlt.getTextMain(), (float)dVal2, (float)worldComponent12.refMain.getDoubleMain().doubleValue());
            return true;
         } else {
            return false;
         }
      }
   }

   public static void apply(MatrixStack matrixStack) {
      if (flag) {
         matrixStack.pop();
      }

      flag = false;
   }

   public static void apply(MatrixStack matrixStack, String string, float f, float g) {
      float fVal = (float) Math.PI;
      float fVal2 = g;
      switch (string) {
         case "Spin":
            apply(matrixStack, f * 4.0F * fVal);
            break;
         case "Spiral":
            apply(matrixStack, f * 3.0F * fVal);
            fVal2 *= 1.0F - 0.55F * f;
            break;
         case "Rise":
            matrixStack.translate(0.0F, 2.2F * f * f, 0.0F);
            apply(matrixStack, 0.25F * (float)Math.sin(f * 6.0F * fVal));
            break;
         case "Burst":
            fVal2 *= 1.0F + 0.7F * (float)Math.sin(fVal * f);
            break;
         case "Bounce":
            matrixStack.translate(0.0F, Math.abs((float)Math.sin(3.0F * fVal * f)) * (1.0F - f) * 1.2F, 0.0F);
      }

      matrixStack.scale(fVal2, fVal2, 1.0F);
   }

   public static void apply(MatrixStack matrixStack, float f) {
      matrixStack.multiplyPositionMatrix(new Matrix4f().rotationZ(f));
   }
}
