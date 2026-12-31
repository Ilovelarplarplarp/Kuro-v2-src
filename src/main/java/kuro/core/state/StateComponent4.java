package kuro.core.state;

import java.util.List;
import kuro.core.util.UtilComponent8;
import kuro.input.InputComponent11;
import kuro.input.InputComponent2;
import kuro.render.clip.ClipComponent;
import kuro.render.clip.ClipComponent2;
import kuro.render.gui.GuiComponent11;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class StateComponent4 {
   public static final float AMOUNT = 1.5F;
   public static final float AMOUNTAlt = 1.5F;
   public static final int COUNT = 2;
   public static final int COUNTAlt = 50;
   public static final double VALUE = 1.5;
   public static final double VALUEAlt = 1.2;
   public static final double VALUENext = 0.035;
   public static final float AMOUNTNext = 400.0F;
   public static final float AMOUNTMain = 1800.0F;
   public static final float AMOUNTSub = 1.35F;
   public static final float AMOUNTExtra = 10.0F;
   public static final int COUNTNext = 400;
   public static final double VALUEMain = 1.5;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final UtilComponent8 ref;
   public boolean flag = false;

   public StateComponent4(UtilComponent8 arg) {
      this.ref = arg;
   }

   public boolean check() {
      return this.flag;
   }

   public void apply(boolean bl) {
      this.flag = bl;
   }

   public void update() {
      if (this.flag) {
         this.flag = false;
      }
   }

   public boolean checkAlt() {
      return this.ref.getSub().matches(UtilComponent8.Mode2.REFAlt);
   }

   public Vec3d computeVec3d(Vec3d vec3d) {
      return MC.player.isOnGround() ? new Vec3d(vec3d.x, 0.0, vec3d.z) : vec3d;
   }

   public Vec3d getVec3dAlt() {
      Vec3d vec = MC.player.getEntityPos().add(MC.player.getVelocity());
      return new Vec3d(vec.x, vec.y + MC.player.getStandingEyeHeight(), vec.z);
   }

   public Vec3d getVec3d() {
      return this.checkAlt() ? this.getVec3dAlt() : MC.player.getEyePos();
   }

   public void apply(Vec3d vec3d, StateComponent4.Entry arg, int i) {
      float[] fValArr = InputComponent2.compute(this.getVec3d(), vec3d);
      this.apply(fValArr[0], fValArr[1], this.computeFloat(fValArr[0], fValArr[1], arg, i));
   }

   public void apply(float f, float g, float h) {
      InputComponent11.apply(f, g, h, 10);
      if (!this.ref.get_11().getBoolean()) {
         MC.player.setYaw(InputComponent11.getFloatAux());
         MC.player.setPitch(InputComponent11.getFloatSub());
      }

      this.flag = true;
   }

   public float computeFloat(float f, float g, StateComponent4.Entry arg, int i) {
      if (MC.player == null) {
         return 400.0F;
      }

      if (this.checkAlt() && this.ref.get_11().getBoolean()) {
         return 10.0F;
      }

      if (!this.ref.get_11().getBoolean()) {
         return 9.9F;
      }

      float[] fValArr = this.getAlt();
      float fVal = Math.abs(MathHelper.wrapDegrees(f - fValArr[0]));
      float fVal2 = Math.abs(g - fValArr[1]);
      return this.computeFloat(fVal, fVal2, this.computeInt(arg, i));
   }

   public float computeFloat(float f, float g) {
      float[] fValArr = this.getAlt();
      float fVal = Math.abs(MathHelper.wrapDegrees(f - fValArr[0]));
      float fVal2 = Math.abs(g - fValArr[1]);
      return this.computeFloat(fVal, fVal2, 10.0F);
   }

   public float computeFloat(float f, float g, float h) {
      float fVal = Math.max(f, g);
      float fVal2 = h / 20.0F;
      float fVal3 = this.getFloat();
      float fVal4 = fVal / Math.max(0.001F, fVal2 * fVal3);
      float fVal5 = Math.clamp(fVal4 * 1.35F, 400.0F, 1800.0F);
      return Math.clamp(fVal5 / 200.0F, 1.0F, 9.9F);
   }

   public int computeInt(StateComponent4.Entry arg, int i) {
      if (arg == null) {
         return 1;
      }

      int num = arg.countAltAlt() - arg.getInt();
      int num2 = num - Math.max(0, MC.player.age - i);
      return Math.clamp(num2, 1, 8);
   }

   public float getFloat() {
      return this.ref.get_11().getBoolean() ? 2.5F : 0.5F;
   }

   public float[] getAlt() {
      return this.ref.get_11().getBoolean()
         ? new float[]{InputComponent11.getFloatAux(), InputComponent11.getFloatSub()}
         : new float[]{MC.player.getYaw(), MC.player.getPitch()};
   }

   public boolean matches(Vec3d vec3d) {
      if (MC.player == null) {
         return false;
      }

      Vec3d vec;
      if (this.checkAlt()) {
         vec = this.getVec3dAlt();
      } else {
         float fVal = MC.getRenderTickCounter().getTickProgress(false);
         vec = MC.player.getCameraPosVec(fVal);
      }

      float[] fValArr = InputComponent2.compute(vec, vec3d);
      float[] fValArr2 = this.getAlt();
      float fVal2 = Math.abs(MathHelper.wrapDegrees(fValArr[0] - fValArr2[0]));
      float fVal3 = Math.abs(fValArr[1] - fValArr2[1]);
      float fVal4 = !this.ref.get_11().getBoolean() ? 5.0F : (this.checkAlt() ? 2.0F : 3.0F);
      return fVal2 <= fVal4 && fVal3 <= fVal4;
   }

   public boolean matches(float f, float g) {
      float[] fValArr = this.getAlt();
      float fVal = Math.abs(MathHelper.wrapDegrees(f - fValArr[0]));
      float fVal2 = Math.abs(g - fValArr[1]);
      return fVal <= 1.5F && fVal2 <= 1.5F;
   }

   public float[] get() {
      if (MC.player != null && MC.world != null) {
         float fVal = MC.player.getYaw();
         float fVal2 = MC.player.getPitch();
         Vec3d vec = MC.player.getCameraPosVec(1.0F);
         Vec3d vec2 = vec.add(MC.player.getRotationVec(1.0F).multiply(300.0));
         BlockHitResult blockHitResult = MC.world.raycast(new RaycastContext(vec, vec2, ShapeType.COLLIDER, FluidHandling.NONE, MC.player));
         if (blockHitResult.getType() != Type.BLOCK) {
            return null;
         }

         Vec3d vec3 = blockHitResult.getPos();
         Vec3d vec4 = GuiComponent11.computeVec3d(MC.player, 1.0F);
         Vec3d vec5 = GuiComponent11.computeVec3d(MC.player);
         double dVal = Math.hypot(vec3.x - vec4.x, vec3.z - vec4.z);
         float fVal3 = fVal2;
         double dVal2 = Double.MAX_VALUE;

         for (float fVal4 = 80.0F; fVal4 >= -80.0F; fVal4--) {
            double dVal3 = this.computeDouble(fVal4, fVal, vec4, vec5, dVal, vec3);
            if (dVal3 < dVal2) {
               dVal2 = dVal3;
               fVal3 = fVal4;
               if (dVal3 < 1.5) {
                  break;
               }
            }
         }

         if (dVal2 > 3.0) {
            return null;
         }

         float fVal5 = Math.min(80.0F, fVal3 + 2.0F);
         float fVal6 = Math.max(-80.0F, fVal3 - 2.0F);

         for (float fVal7 = fVal5; fVal7 >= fVal6; fVal7 -= 0.25F) {
            double dVal4 = this.computeDouble(fVal7, fVal, vec4, vec5, dVal, vec3);
            if (dVal4 < dVal2) {
               dVal2 = dVal4;
               fVal3 = fVal7;
            }
         }

         return new float[]{fVal, fVal3};
      } else {
         return null;
      }
   }

   public double computeDouble(float f, float g, Vec3d vec3d, Vec3d vec3d2, double d, Vec3d vec3d3) {
      Vec3d vec = Vec3d.fromPolar(f, g);
      ClipComponent2 clipComponent2 = new ClipComponent2(vec3d, vec.multiply(1.5).add(vec3d2), MC.player);

      for (int num = 0; num < 400 && !clipComponent2.check(); num++) {
         if (num > 0) {
            Vec3d vec2 = clipComponent2.getVec3d();
            if (Math.hypot(vec2.x - vec3d.x, vec2.z - vec3d.z) > d + 4.0) {
               break;
            }
         }

         clipComponent2.update();
      }

      Vec3d vec3 = clipComponent2.getVec3d();
      return Math.hypot(vec3.x - vec3d3.x, vec3.z - vec3d3.z) + Math.abs(vec3.y - vec3d3.y) * 0.25;
   }

   public StateComponent4.Entry compute(int i, Vec3d vec3d, Vec3d vec3d2, List<Vec3d> list) {
      Vec3d vec = this.computeVec3d(vec3d2);
      int num = Math.min(50, list.size() - i - 2 - 1);
      StateComponent4.Entry mapEntry = null;

      for (int num2 = 1; num2 <= num; num2++) {
         int num3 = i + num2 + 2;
         StateComponent4.Entry mapEntry2 = this.computeAlt(vec3d, vec, num3, num2, list);
         StateComponent4.Entry mapEntry3 = mapEntry2;
         if (this.checkAlt()) {
            StateComponent4.Entry mapEntry4 = this.compute(vec3d, vec, num3, num2, list);
            mapEntry3 = this.compute(mapEntry3, mapEntry4);
         }

         if (mapEntry3 != null) {
            if (mapEntry3.valueAlt() < 1.2) {
               if (mapEntry2 != null && mapEntry3 == mapEntry2) {
                  return this.compute(vec3d, vec, mapEntry2, list);
               }

               return mapEntry3;
            }

            mapEntry = this.compute(mapEntry, mapEntry3);
         }
      }

      return mapEntry;
   }

   public StateComponent4.Entry compute(Vec3d vec3d, Vec3d vec3d2, int i, int j, List<Vec3d> list) {
      if (i + 1 >= list.size()) {
         return null;
      }

      Vec3d vec = (Vec3d)list.get(i);
      Vec3d vec2 = (Vec3d)list.get(i + 1);
      Vec3d vec3 = vec2.subtract(vec);
      Vec3d vec4 = vec3.subtract(vec3d2);
      Vec3d vec5 = vec.subtract(vec3d).subtract(vec3d2.multiply(j));
      double dVal = 1.5;
      double dVal2 = vec4.lengthSquared() - dVal * dVal;
      double dVal3 = 2.0 * (vec5.dotProduct(vec4) - dVal * dVal * j);
      double dVal4 = vec5.lengthSquared() - dVal * dVal * j * j;
      double dVal5 = this.computeDouble(dVal2, dVal3, dVal4);
      if (Double.isNaN(dVal5)) {
         return null;
      }

      Vec3d vec6 = vec5.add(vec4.multiply(dVal5));
      double dVal6 = vec6.length();
      if (dVal6 < 1.0E-6) {
         return null;
      }

      Vec3d vec7 = vec6.multiply(1.0 / dVal6);
      return this.compute(vec3d, vec3d2, vec7, i, j, dVal5, list);
   }

   public double computeDouble(double d, double e, double f) {
      if (Math.abs(d) < 1.0E-8) {
         if (Math.abs(e) < 1.0E-8) {
            return Double.NaN;
         }

         double dVal = -f / e;
         return dVal >= 0.0 && dVal < 1.0 ? dVal : Double.NaN;
      } else {
         double dVal2 = e * e - 4.0 * d * f;
         if (dVal2 < 0.0) {
            return Double.NaN;
         }

         double dVal3 = Math.sqrt(dVal2);
         double dVal4 = (-e - dVal3) / (2.0 * d);
         if (dVal4 >= 0.0 && dVal4 < 1.0) {
            return dVal4;
         }

         dVal4 = (-e + dVal3) / (2.0 * d);
         return dVal4 >= 0.0 && dVal4 < 1.0 ? dVal4 : Double.NaN;
      }
   }

   public StateComponent4.Entry compute(Vec3d vec3d, Vec3d vec3d2, Vec3d vec3d3, int i, int j, double d, List<Vec3d> list) {
      Vec3d vec = vec3d3.multiply(1.5).add(vec3d2);
      ClipComponent clipComponent = new ClipComponent(vec3d, vec, MC.player);
      Vec3d vec2 = vec3d;

      for (int num = 0; num < j && !clipComponent.check(); num++) {
         clipComponent.update();
         vec2 = clipComponent.getVec3d();
      }

      Vec3d vec3 = (Vec3d)list.get(i);
      Vec3d vec4 = (Vec3d)list.get(i + 1);
      Vec3d vec5;
      if (clipComponent.check()) {
         vec5 = this.computeVec3d(vec2, vec3, vec4);
      } else {
         vec2 = vec2.add(vec.multiply(d));
         vec5 = vec3.add(vec4.subtract(vec3).multiply(d));
      }

      double dVal = vec2.distanceTo(vec5);
      return dVal > 1.5 ? null : new StateComponent4.Entry(vec3d.add(vec3d3.multiply(100.0)), vec3d3, dVal, i, j);
   }

   public Vec3d computeVec3d(Vec3d vec3d, Vec3d vec3d2, Vec3d vec3d3) {
      Vec3d vec = vec3d3.subtract(vec3d2);
      double dVal = vec3d.subtract(vec3d2).dotProduct(vec) / vec.lengthSquared();
      return vec3d2.add(vec.multiply(Math.clamp(dVal, 0.0, 1.0)));
   }

   public StateComponent4.Entry compute(Vec3d vec3d, Vec3d vec3d2, StateComponent4.Entry arg, List<Vec3d> list) {
      StateComponent4.Entry mapEntry = arg;

      for (double dVal = -0.035; dVal <= 0.035; dVal += 0.035) {
         for (double dVal2 = -0.035; dVal2 <= 0.035; dVal2 += 0.035) {
            Vec3d vec = this.computeVec3d(arg.getVec3d(), dVal2, dVal);
            StateComponent4.Entry mapEntry2 = this.compute(vec3d, vec3d2, vec, arg.countAltAlt(), arg.getInt(), list);
            mapEntry = this.compute(mapEntry, mapEntry2);
         }
      }

      return mapEntry;
   }

   public StateComponent4.Entry computeAlt(Vec3d vec3d, Vec3d vec3d2, int i, int j, List<Vec3d> list) {
      Vec3d vec = (Vec3d)list.get(i);
      Vec3d vec2 = vec.subtract(vec3d).subtract(vec3d2.multiply(j));
      double dVal = vec2.length();
      if (dVal < 1.0E-6) {
         return null;
      }

      double dVal2 = Math.abs(dVal - 1.5F * j);
      if (dVal2 > 1.5) {
         return null;
      }

      Vec3d vec3 = vec2.multiply(1.0 / dVal);
      return this.compute(vec3d, vec3d2, vec3, i, j, list);
   }

   public StateComponent4.Entry compute(Vec3d vec3d, Vec3d vec3d2, Vec3d vec3d3, int i, int j, List<Vec3d> list) {
      Vec3d vec = vec3d3.multiply(1.5).add(vec3d2);
      ClipComponent clipComponent = new ClipComponent(vec3d, vec, MC.player);
      Vec3d vec2 = vec3d;

      for (int num = 0; num < j && !clipComponent.check(); num++) {
         clipComponent.update();
         vec2 = clipComponent.getVec3d();
      }

      double dVal = vec2.distanceTo((Vec3d)list.get(i));
      return dVal > 1.5 ? null : new StateComponent4.Entry(vec3d.add(vec3d3.multiply(100.0)), vec3d3, dVal, i, j);
   }

   public StateComponent4.Entry compute(StateComponent4.Entry arg, StateComponent4.Entry arg2) {
      if (arg2 == null) {
         return arg;
      } else if (arg == null) {
         return arg2;
      } else {
         return arg2.valueAlt() < arg.valueAlt() ? arg2 : arg;
      }
   }

   public Vec3d computeVec3d(Vec3d vec3d, double d, double e) {
      double dVal = vec3d.x;
      double dVal2 = vec3d.y;
      double dVal3 = vec3d.z;
      double dVal4 = Math.cos(e);
      double dVal5 = Math.sin(e);
      double dVal6 = dVal * dVal4 - dVal3 * dVal5;
      double dVal7 = dVal * dVal5 + dVal3 * dVal4;
      double dVal8 = Math.cos(d);
      double dVal9 = Math.sin(d);
      double dVal10 = dVal2 * dVal8 - dVal7 * dVal9;
      dVal7 = dVal2 * dVal9 + dVal7 * dVal8;
      Vec3d vec = new Vec3d(dVal6, dVal10, dVal7);
      return vec.lengthSquared() < 1.0E-8 ? vec3d : vec.normalize();
   }

   public record Entry(Vec3d vec3d, Vec3d vec3dAlt, double value, int count, int countAlt) {

      public Vec3d vec3dAltAlt() {
         return this.vec3d;
      }

      public Vec3d getVec3d() {
         return this.vec3dAlt;
      }

      public double valueAlt() {
         return this.value;
      }

      public int countAltAlt() {
         return this.count;
      }

      public int getInt() {
         return this.countAlt;
      }
   }
}
