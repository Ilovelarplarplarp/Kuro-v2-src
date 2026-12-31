package kuro.core.data;

import kuro.core.pool.Scaffold;
import kuro.core.tween.TweenComponent;
import kuro.input.InputComponent11;
import kuro.input.InputComponent2;
import kuro.input.InputComponent6;
import kuro.module.registry.RegistryComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class DataComponent17 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static boolean flag;
   public static boolean flagAlt;
   public static int count;
   public static long longVal;
   public static float amount;
   public static float amountAlt;
   public static final float AMOUNT = 45.0F;
   public static final float AMOUNTAlt = 70.0F;
   public static final float AMOUNTNext = 22.0F;
   public static final float AMOUNTMain = 38.0F;
   public static long longValAlt = Long.MIN_VALUE;
   public static float amountNext;
   public static float amountMain;
   public static float amountSub;
   public static float amountExtra;
   public static long longValNext = Long.MIN_VALUE;
   public static long longValMain = Long.MIN_VALUE;
   public static final float AMOUNTSub = 0.2F;

   public static void apply(float f, float g, float h) {
      apply(f, g, h, h);
   }

   public static void apply(float f, float g, float h, float i) {
      if (checkAlt()) {
         float fVal = MathHelper.wrapDegrees(getFloatMain());
         float fVal2 = TweenComponent.computeFloat(getFloat(), -90.0F, 90.0F);
         float fVal3 = Math.max(0.0F, h);
         float fVal4 = Math.max(0.0F, i);
         float fVal5 = MathHelper.wrapDegrees(f - fVal);
         float fVal6 = TweenComponent.computeFloat(g, -90.0F, 90.0F) - fVal2;
         float fVal7 = TweenComponent.computeFloat(fVal5, -fVal3, fVal3);
         float fVal8 = TweenComponent.computeFloat(fVal6, -fVal4, fVal4);
         float[] fValArr = compute(fVal + fVal7, fVal2 + fVal8, fVal, fVal2);
         fValArr[0] = MathHelper.wrapDegrees(fValArr[0]);
         fValArr[1] = TweenComponent.computeFloat(fValArr[1], -90.0F, 90.0F);
         fValArr = computeAlt(fValArr[0], fValArr[1], fVal, fVal2);
         InputComponent11.apply(fValArr[0], fValArr[1], 10.0F, 20, RegistryComponent.REF.compute(Scaffold.class));
         amount = MathHelper.wrapDegrees(InputComponent11.getFloatAux());
         amountAlt = TweenComponent.computeFloat(InputComponent11.getFloatSub(), -90.0F, 90.0F);
         flagAlt = true;
         longVal = System.nanoTime();
      }
   }

   public static void apply(int i) {
      if (MC.player != null) {
         longValNext = MC.player.age + i;
      }
   }

   public static boolean checkNext() {
      return MC.player != null && MC.player.age < longValNext;
   }

   public static void update() {
      longValMain = MC.player != null ? MC.player.age : Long.MIN_VALUE;
   }

   public static void updateSub() {
      flagAlt = false;
      count = 0;
      longValAlt = Long.MIN_VALUE;
      InputComponent11.apply(RegistryComponent.REF.compute(Scaffold.class));
   }

   public static void updateAlt() {
      flagAlt = false;
      count = 0;
      flag = false;
      InputComponent11.updateMain();
   }

   public static void updateNext() {
      flag = false;
      flagAlt = false;
      count = 0;
      longValNext = Long.MIN_VALUE;
      longValMain = Long.MIN_VALUE;
      longVal = 0L;
      amount = 0.0F;
      amountAlt = 0.0F;
   }

   public static float getFloatNext() {
      return flagAlt ? MathHelper.wrapDegrees(amount) : MathHelper.wrapDegrees(getFloatSub());
   }

   public static float getFloatExtra() {
      return flagAlt ? TweenComponent.computeFloat(amountAlt, -90.0F, 90.0F) : TweenComponent.computeFloat(getFloatAlt(), -90.0F, 90.0F);
   }

   public static boolean check() {
      return flagAlt || InputComponent11.checkAlt() || InputComponent11.checkNext();
   }

   public static int getInt() {
      return count;
   }

   public static void updateMain() {
      if (!flagAlt) {
         count = 0;
      } else if (System.nanoTime() - longVal > 1000000000L) {
         updateSub();
      } else {
         count++;
      }
   }

   public static BlockHitResult computeBlockHitResult(float f, float g, double d) {
      if (MC.player != null && MC.world != null) {
         Vec3d vec = MC.player.getEyePos();
         Vec3d vec2 = computeVec3d(f, g);
         Vec3d vec3 = vec.add(vec2.multiply(d));
         return MC.world.raycast(new RaycastContext(vec, vec3, ShapeType.OUTLINE, FluidHandling.NONE, MC.player));
      } else {
         return BlockHitResult.createMissed(Vec3d.ZERO, Direction.DOWN, BlockPos.ORIGIN);
      }
   }

   public static boolean checkAlt() {
      if (flag) {
         return true;
      }

      if (MC.player == null) {
         return false;
      }

      amount = MathHelper.wrapDegrees(MC.player.getYaw());
      amountAlt = TweenComponent.computeFloat(MC.player.getPitch(), -90.0F, 90.0F);
      flag = true;
      return true;
   }

   public static float[] computeAlt(float f, float g, float h, float i) {
      long longVal2 = MC.player != null ? MC.player.age : -1L;
      if (longVal2 != longValAlt) {
         longValAlt = longVal2;
         amountNext = h;
         amountMain = i;
         amountSub = computeFloat(45.0F, 70.0F);
         amountExtra = computeFloat(22.0F, 38.0F);
      }

      float fVal = TweenComponent.computeFloat(MathHelper.wrapDegrees(f - amountNext), -amountSub, amountSub);
      float fVal2 = checkNext() && longVal2 > longValMain ? 0.2F : amountExtra;
      float fVal3 = TweenComponent.computeFloat(g - amountMain, -fVal2, fVal2);
      return new float[]{MathHelper.wrapDegrees(amountNext + fVal), TweenComponent.computeFloat(amountMain + fVal3, -90.0F, 90.0F)};
   }

   public static float computeFloat(float f, float g) {
      return DataComponent11.computeFloat(f, g);
   }

   public static float getFloatMain() {
      return flagAlt ? amount : getFloatSub();
   }

   public static float getFloat() {
      return flagAlt ? amountAlt : getFloatAlt();
   }

   public static float getFloatSub() {
      if (InputComponent6.get() != null) {
         return InputComponent2.getFloatAlt();
      } else {
         return MC.player != null ? MC.player.getYaw() : 0.0F;
      }
   }

   public static float getFloatAlt() {
      if (InputComponent6.get() != null) {
         return InputComponent2.getFloat();
      } else {
         return MC.player != null ? MC.player.getPitch() : 0.0F;
      }
   }

   public static float[] compute(float f, float g, float h, float i) {
      double dVal = getDouble();
      float fVal = TweenComponent.computeFloat(g, -90.0F, 90.0F);
      if (!(dVal <= 0.0) && Double.isFinite(dVal)) {
         float fVal2 = MathHelper.wrapDegrees(f - h);
         float fVal3 = fVal - i;
         float fVal4 = MathHelper.wrapDegrees(h + computeFloat(fVal2, dVal));
         float fVal5 = i + computeFloat(fVal3, dVal);
         return new float[]{fVal4, TweenComponent.computeFloat(fVal5, -90.0F, 90.0F)};
      } else {
         return new float[]{f, fVal};
      }
   }

   public static double getDouble() {
      if (MC.options != null && MC.options.getMouseSensitivity() != null) {
         double dVal = (Double)MC.options.getMouseSensitivity().getValue();
         double dVal2 = dVal * 0.6F + 0.2F;
         double dVal3 = dVal2 * dVal2 * dVal2;
         return MC.player != null && MC.options.getPerspective().isFirstPerson() && MC.player.isUsingSpyglass() ? dVal3 : dVal3 * 8.0;
      } else {
         return 0.0;
      }
   }

   public static float computeFloat(float f, double d) {
      if (!Float.isFinite(f)) {
         return 0.0F;
      } else if (!(d <= 0.0) && Double.isFinite(d)) {
         long longVal2 = Math.round(f / 0.15F / d);
         return (float)(longVal2 * d) * 0.15F;
      } else {
         return f;
      }
   }

   public static Vec3d computeVec3d(float f, float g) {
      float fVal = (float)Math.toRadians(f);
      float fVal2 = (float)Math.toRadians(g);
      float fVal3 = -MathHelper.cos(fVal2) * MathHelper.sin(fVal);
      float fVal4 = -MathHelper.sin(fVal2);
      float fVal5 = MathHelper.cos(fVal2) * MathHelper.cos(fVal);
      return new Vec3d(fVal3, fVal4, fVal5);
   }
}
