package kuro.render.gui;

import kuro.render.gl.GlComponent2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class GuiComponent30 {
   public static final MinecraftClient azl = MinecraftClient.getInstance();
   public static final Matrix4f azm = new Matrix4f();
   public static final Matrix4f azn = new Matrix4f();
   public static Vec3d azo;

   public static Matrix4f getMatrix4fAlt() {
      return azm;
   }

   public static Matrix4f getMatrix4f() {
      return azn;
   }

   public static Vec3d getVec3d() {
      return azo;
   }

   public static void apply(Matrix4f matrix4f, Matrix4f matrix4f2, Vec3d vec3d) {
      azm.set(matrix4f);
      azn.set(matrix4f2);
      azo = vec3d;
   }

   public static double computeDouble(double d, double e, double f) {
      if (azl.gameRenderer == null) {
         return -1.0;
      }

      Camera camera = GlComponent2.computeCamera(azl.gameRenderer);
      Vec3d vec = azo != null ? azo : camera.getCameraPos();
      float fVal = camera.getYaw() * (float) (Math.PI / 180.0);
      float fVal2 = camera.getPitch() * (float) (Math.PI / 180.0);
      double dVal = -MathHelper.sin(fVal) * MathHelper.cos(fVal2);
      double dVal2 = -MathHelper.sin(fVal2);
      double dVal3 = MathHelper.cos(fVal) * MathHelper.cos(fVal2);
      return (d - vec.x) * dVal + (e - vec.y) * dVal2 + (f - vec.z) * dVal3;
   }

   public static float[] compute(double d, double e, double f) {
      if (azl.gameRenderer == null || azl.getWindow() == null) {
         return null;
      }

      if (azo != null) {
         Vector4f vector4f = new Vector4f((float)(d - azo.x), (float)(e - azo.y), (float)(f - azo.z), 1.0F);
         azm.transform(vector4f);
         azn.transform(vector4f);
         if (vector4f.w <= 0.05F) {
            return null;
         }

         double dVal = azl.getWindow().getScaledWidth();
         double dVal2 = azl.getWindow().getScaledHeight();
         return new float[]{(float)((vector4f.x / vector4f.w * 0.5 + 0.5) * dVal), (float)((0.5 - vector4f.y / vector4f.w * 0.5) * dVal2), vector4f.w};
      } else {
         Camera camera = GlComponent2.computeCamera(azl.gameRenderer);
         Vec3d vec = camera.getCameraPos();
         float fVal = camera.getYaw();
         float fVal2 = camera.getPitch();
         double dVal3 = d - vec.x;
         double dVal4 = e - vec.y;
         double dVal5 = f - vec.z;
         float fVal3 = fVal * (float) (Math.PI / 180.0);
         float fVal4 = fVal2 * (float) (Math.PI / 180.0);
         float fVal5 = MathHelper.cos(fVal3);
         float fVal6 = MathHelper.sin(fVal3);
         float fVal7 = MathHelper.cos(fVal4);
         float fVal8 = MathHelper.sin(fVal4);
         double dVal6 = -fVal6 * fVal7;
         double dVal7 = -fVal8;
         double dVal8 = fVal5 * fVal7;
         double dVal9 = -fVal5;
         double dVal10 = -fVal6;
         double dVal11 = -dVal10 * dVal7;
         double dVal12 = dVal10 * dVal6 - dVal9 * dVal8;
         double dVal13 = dVal9 * dVal7;
         double dVal14 = dVal3 * dVal6 + dVal4 * dVal7 + dVal5 * dVal8;
         if (dVal14 <= 0.05) {
            return null;
         }

         double dVal15 = dVal3 * dVal9 + dVal5 * dVal10;
         double dVal16 = dVal3 * dVal11 + dVal4 * dVal12 + dVal5 * dVal13;
         float fVal9 = ((Integer)azl.options.getFov().getValue()).floatValue();
         double dVal17 = azl.getWindow().getScaledWidth();
         double dVal18 = azl.getWindow().getScaledHeight();
         double dVal19 = dVal18 * 0.5 / Math.tan(Math.toRadians(fVal9) * 0.5);
         return new float[]{(float)(dVal17 * 0.5 + dVal15 / dVal14 * dVal19), (float)(dVal18 * 0.5 - dVal16 / dVal14 * dVal19), (float)dVal14};
      }
   }

   public static float[] compute(Box box) {
      float fVal = Float.MAX_VALUE;
      float fVal2 = Float.MAX_VALUE;
      float fVal3 = -Float.MAX_VALUE;
      float fVal4 = -Float.MAX_VALUE;
      boolean flag = false;

      for (int num = 0; num < 8; num++) {
         double dVal = (num & 1) == 0 ? box.minX : box.maxX;
         double dVal2 = (num & 2) == 0 ? box.minY : box.maxY;
         double dVal3 = (num & 4) == 0 ? box.minZ : box.maxZ;
         float[] fValArr = compute(dVal, dVal2, dVal3);
         if (fValArr != null) {
            flag = true;
            if (fValArr[0] < fVal) {
               fVal = fValArr[0];
            }

            if (fValArr[0] > fVal3) {
               fVal3 = fValArr[0];
            }

            if (fValArr[1] < fVal2) {
               fVal2 = fValArr[1];
            }

            if (fValArr[1] > fVal4) {
               fVal4 = fValArr[1];
            }
         }
      }

      return !flag ? null : new float[]{fVal, fVal2, fVal3, fVal4};
   }

   public static CameraRenderState getCameraRenderState() {
      return null;
   }

   public static Box computeBox(Entity entity, float f) {
      double dVal = MathHelper.lerp(f, entity.lastX, entity.getX());
      double dVal2 = MathHelper.lerp(f, entity.lastY, entity.getY());
      double dVal3 = MathHelper.lerp(f, entity.lastZ, entity.getZ());
      return entity.getBoundingBox().offset(dVal - entity.getX(), dVal2 - entity.getY(), dVal3 - entity.getZ());
   }

   public static Box computeBoxAlt(Entity entity, float f) {
      if (entity instanceof ItemEntity itemEntity) {
         Box box2 = null;

         try {
            ItemRenderState itemRenderState = new ItemRenderState();
            azl.getItemModelManager().updateForNonLivingEntity(itemRenderState, itemEntity.getStack(), ItemDisplayContext.GROUND, itemEntity);
            if (!itemRenderState.isEmpty()) {
               box2 = itemRenderState.getModelBoundingBox();
            }
         } catch (Throwable err) {
         }

         double dVal = box2 != null ? box2.getLengthY() : 0.25;
         double dVal2 = box2 != null ? Math.max(box2.getLengthX(), box2.getLengthZ()) / 2.0 : 0.125;
         Vec3d vec = computeVec3d(entity, f);
         float fVal = MathHelper.sin((itemEntity.getItemAge() + f) / 10.0F + itemEntity.uniqueOffset) * 0.1F + 0.1F;
         double dVal3 = vec.y + fVal + 0.0625;
         return new Box(vec.x - dVal2, dVal3, vec.z - dVal2, vec.x + dVal2, dVal3 + dVal, vec.z + dVal2);
      } else {
         return computeBox(entity, f);
      }
   }

   public static Vec3d computeVec3d(Entity entity, float f) {
      return new Vec3d(
         MathHelper.lerp(f, entity.lastX, entity.getX()), MathHelper.lerp(f, entity.lastY, entity.getY()), MathHelper.lerp(f, entity.lastZ, entity.getZ())
      );
   }

   public static float getFloat() {
      return azl.getRenderTickCounter() != null ? azl.getRenderTickCounter().getTickProgress(false) : 0.0F;
   }
}
