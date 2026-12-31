package kuro.module.render;

import java.util.ArrayList;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class RenderComponent17 {
   public static final float El = 0.3F;
   public static final float Em = 0.42F;
   public static final float En = 0.06F;
   public static final int Eo = -1250062;
   public static float Ep;
   public static long Eq;
   public static float amount;
   public static boolean Er;
   public static int Es;
   public static int Et;

   public static void apply(float f) {
      Ep = f;
      Eq = 0L;
   }

   public static void apply(
      VertexConsumer vertexConsumer, Matrix4f matrix4f, Vec3d vec3d, LivingEntity livingEntity, int i, float f, int j, int k, float g, float h
   ) {
      apply(vertexConsumer, matrix4f, vec3d, livingEntity.getHeight(), livingEntity.getWidth(), livingEntity.hurtTime, i, f, j, k, g, h);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vector3f vector3f, Quaternionf quaternionf, int i, float f, int j, int k, float g) {
      RenderComponent17.Entry mapEntry = new RenderComponent17.Entry(
         i & 3,
         vector3f,
         quaternionf.transform(new Vector3f(f, 0.0F, 0.0F)),
         quaternionf.transform(new Vector3f(0.0F, f, 0.0F)),
         quaternionf.transform(new Vector3f(0.0F, 0.0F, 1.0F)),
         0.0
      );
      Et = 0;
      if (mapEntry.getVector3f().dot(new Vector3f(vector3f).negate()) > 0.0F) {
         apply(vertexConsumer, matrix4f, mapEntry, j, k, g);
      } else {
         applyAlt(
            vertexConsumer,
            matrix4f,
            new RenderComponent17.Entry(
               mapEntry.EuAlt(), mapEntry.EyAlt(), new Vector3f(mapEntry.getVector3fNext()).negate(), mapEntry.getVector3fAlt(), mapEntry.getVector3f(), 0.0
            ),
            j,
            k,
            g
         );
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vec3d vec3d, float f, float g, int i, int j, float h, int k, int l, float m) {
      apply(vertexConsumer, matrix4f, vec3d, f, g, i, j, h, k, l, m, 1.0F);
   }

   public static void apply(
      VertexConsumer vertexConsumer, Matrix4f matrix4f, Vec3d vec3d, float f, float g, int i, int j, float h, int k, int l, float m, float n
   ) {
      long longVal = System.currentTimeMillis();
      Ep = Ep + (Eq == 0L ? 0.0F : Math.min(0.1F, (float)(longVal - Eq) / 1000.0F) * h);
      Eq = longVal;
      if (i > 0) {
         amount = Math.max(amount, i / 10.0F);
      }

      amount = Math.max(0.0F, amount - 0.02F);
      float fVal = Math.clamp(f / 1.8F, 0.6F, 1.5F) * (0.6F + 0.4F * m) * n;
      double dVal = (g * 0.85 + 0.55) * (0.75 + 0.25 * m);
      ArrayList list = new ArrayList(j);

      for (int num = 0; num < j; num++) {
         double dVal2 = Ep * 0.85 + num * Math.PI * 2.0 / j;
         double dVal3 = f * 0.52 + Math.sin(Ep * 1.9 + num * 1.9) * 0.1 * f / 1.8;
         Vector3f vector3f2 = new Vector3f((float)(vec3d.x + Math.cos(dVal2) * dVal), (float)(vec3d.y + dVal3), (float)(vec3d.z + Math.sin(dVal2) * dVal));
         float fVal2 = (float)Math.atan2(-vector3f2.x, -vector3f2.z);
         float fVal3 = (float)((Ep * 0.25 + num * (1.0 / j)) % 1.0);
         float fVal4 = fVal3 < 0.22F ? computeFloat(fVal3 / 0.22F) * (float) (Math.PI * 2) : 0.0F;
         float fVal5 = (float)(fVal2 + fVal4 + Math.toRadians(Math.sin(Ep * 1.2 + num * 2.1) * 18.0 + amount * amount * 360.0F));
         float fVal6 = (float)Math.toRadians(Math.sin(Ep * 1.6 + num) * 10.0 - 6.0);
         float fVal7 = (float)Math.toRadians(Math.sin(Ep * 1.05 + num * 1.4) * 12.0);
         Quaternionf quat = new Quaternionf().rotateY(fVal5).rotateX(fVal6).rotateZ(fVal7);
         Vector3f vector3f3 = quat.transform(new Vector3f(fVal, 0.0F, 0.0F));
         Vector3f vector3f4 = quat.transform(new Vector3f(0.0F, fVal, 0.0F));
         Vector3f vector3f5 = quat.transform(new Vector3f(0.0F, 0.0F, 1.0F));
         list.add(new RenderComponent17.Entry(num % 4, vector3f2, vector3f3, vector3f4, vector3f5, vector3f2.lengthSquared()));
      }

      list.sort((arg, arg2) -> Double.compare(((RenderComponent17.Entry)arg2).EzAlt(), ((RenderComponent17.Entry)arg).EzAlt()));
      if (!Er && Es != 2) {
         for (RenderComponent17.Entry mapEntry : (Iterable<RenderComponent17.Entry>)list) {
            int num2 = k;
            Vector3f vector3f6 = new Vector3f(mapEntry.EyAlt()).add(new Vector3f(mapEntry.EyAlt()).normalize(0.35F * fVal));
            apply(vertexConsumer, matrix4f, vector3f6, fVal * 0.6F, computeInt(num2, 0.32F * m));
         }
      }

      if (Es != 1) {
         for (RenderComponent17.Entry mapEntry2 : (Iterable<RenderComponent17.Entry>)list) {
            boolean flag = mapEntry2.getVector3f().dot(new Vector3f(mapEntry2.EyAlt()).negate()) > 0.0F;
            Et = 0;
            if (flag) {
               apply(vertexConsumer, matrix4f, mapEntry2, k, l, m);
            } else {
               applyAlt(
                  vertexConsumer,
                  matrix4f,
                  new RenderComponent17.Entry(
                     mapEntry2.EuAlt(), mapEntry2.EyAlt(), new Vector3f(mapEntry2.getVector3fNext()).negate(), mapEntry2.getVector3fAlt(), mapEntry2.getVector3f(), 0.0
                  ),
                  k,
                  l,
                  m
               );
            }
         }
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent17.Entry arg, int i, int j, float f) {
      int num = computeInt(arg.EuAlt() != 1 && arg.EuAlt() != 2 ? -1250062 : i, f);
      Et = 0;
      apply(vertexConsumer, matrix4f, arg, 0.0F, 0.0F, 0.3F, 0.42F, 0.06F, computeInt(computeInt(j, -16777216, 0.55F), f));
      Et = 1;
      apply(vertexConsumer, matrix4f, arg, 0.0F, 0.0F, 0.284F, 0.40399998F, 0.049999997F, computeInt(j, f));
      Et = 2;
      apply(vertexConsumer, matrix4f, arg, 0.0F, 0.0F, 0.25F, 0.36999997F, 0.03F, computeInt(computeInt(j, i, 0.75F), f));
      Et = 3;
      apply(vertexConsumer, matrix4f, arg, 0.0F, 0.0F, 0.24200001F, 0.362F, 0.024999999F, computeInt(j, f));
      Et = 4;
      apply(vertexConsumer, matrix4f, arg, arg.EuAlt(), 0.0F, 0.0F, 0.12F, false, num);
      Et = 5;
      apply(vertexConsumer, matrix4f, arg, arg.EuAlt(), -0.22000001F, 0.325F, 0.04F, false, num);
      Et = 6;
      apply(vertexConsumer, matrix4f, arg, arg.EuAlt(), 0.22000001F, -0.325F, 0.04F, true, num);
   }

   public static void applyAlt(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent17.Entry arg, int i, int j, float f) {
      Et = 0;
      apply(vertexConsumer, matrix4f, arg, 0.0F, 0.0F, 0.3F, 0.42F, 0.06F, computeInt(computeInt(j, -16777216, 0.55F), f));
      float fVal = 0.272F;
      float fVal2 = 0.392F;
      Et = 1;
      int num = computeInt(computeInt(j, i, 0.16F), f);
      apply(vertexConsumer, matrix4f, arg, -fVal, -fVal2, fVal, -fVal2, fVal, fVal2, -fVal, fVal2, computeInt(j, f), computeInt(j, f), num, num);
      Et = 3;
      int num2 = computeInt(computeInt(j, i, 0.45F), f);

      for (float fVal3 = -fVal + 0.02F; fVal3 < fVal - 0.05F; fVal3 += 0.07F) {
         apply(
            vertexConsumer, matrix4f, arg, fVal3, -fVal2 + 0.03F, fVal3 + 0.012F, -fVal2 + 0.03F, fVal3 + 0.04F, fVal2 - 0.03F, fVal3 + 0.028F, fVal2 - 0.03F, num2
         );
      }

      Et = 4;
      applyAlt(vertexConsumer, matrix4f, arg, 0.0F, 0.0F, 0.125F, 0.125F, computeInt(i, f));
      Et = 5;
      applyAlt(vertexConsumer, matrix4f, arg, 0.0F, 0.0F, 0.108F, 0.108F, computeInt(computeInt(j, -16777216, 0.55F), f));
      Et = 6;
      float fVal4 = 0.065F;
      int num3 = computeInt(-1250062, f);
      apply(vertexConsumer, matrix4f, arg, 0.62F * fVal4, -fVal4, 0.3F * fVal4, -fVal4, 0.3F * fVal4, fVal4, 0.62F * fVal4, fVal4, num3);
      apply(vertexConsumer, matrix4f, arg, 0.3F * fVal4, -0.1F * fVal4, -0.7F * fVal4, fVal4, -0.32F * fVal4, fVal4, 0.3F * fVal4, 0.25F * fVal4, num3);
      apply(vertexConsumer, matrix4f, arg, 0.02F * fVal4, 0.22F * fVal4, -0.7F * fVal4, -fVal4, -0.32F * fVal4, -fVal4, 0.22F * fVal4, 0.0F, num3);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent17.Entry arg, int i, float f, float g, float h, boolean bl, int j) {
      float fVal = bl ? -1.0F : 1.0F;
      switch (i) {
         case 1:
            apply(vertexConsumer, matrix4f, arg, f, g, h, fVal, j);
            break;
         case 2:
            apply(vertexConsumer, matrix4f, arg, f, g + h, f + 0.7F * h, g, f, g - h, f - 0.7F * h, g, j);
            break;
         case 3:
            applyAlt(vertexConsumer, matrix4f, arg, f, g + 0.42F * h * fVal, 0.36F * h, 0.36F * h, j);
            applyAlt(vertexConsumer, matrix4f, arg, f - 0.4F * h, g - 0.12F * h * fVal, 0.36F * h, 0.36F * h, j);
            applyAlt(vertexConsumer, matrix4f, arg, f + 0.4F * h, g - 0.12F * h * fVal, 0.36F * h, 0.36F * h, j);
            applyNext(vertexConsumer, matrix4f, arg, f, g, h, fVal, j);
            break;
         default:
            apply(vertexConsumer, matrix4f, arg, f, g + 0.1F * h * fVal, h * 0.9F, -fVal, j);
            applyNext(vertexConsumer, matrix4f, arg, f, g, h, fVal, j);
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent17.Entry arg, float f, float g, float h, float i, int j) {
      float fVal = 0.36F * h;
      float fVal2 = g + 0.3F * h * i;
      applyAlt(vertexConsumer, matrix4f, arg, f - 0.33F * h, fVal2, fVal, fVal, j);
      applyAlt(vertexConsumer, matrix4f, arg, f + 0.33F * h, fVal2, fVal, fVal, j);
      apply(
         vertexConsumer, matrix4f, arg, f - 0.67F * h, fVal2 - 0.06F * h * i, f + 0.67F * h, fVal2 - 0.06F * h * i, f, g - 0.85F * h * i, f, g - 0.85F * h * i, j
      );
   }

   public static void applyNext(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent17.Entry arg, float f, float g, float h, float i, int j) {
      apply(vertexConsumer, matrix4f, arg, f - 0.06F * h, g, f + 0.06F * h, g, f + 0.3F * h, g - h * i, f - 0.3F * h, g - h * i, j);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent17.Entry arg, float f, float g, float h, float i, float j, int k) {
      j = Math.clamp(j, 0.0F, Math.min(h, i));
      apply(vertexConsumer, matrix4f, arg, f - h + j, g - i, f + h - j, g - i, f + h - j, g + i, f - h + j, g + i, k);
      apply(vertexConsumer, matrix4f, arg, f - h, g - i + j, f - h + j, g - i + j, f - h + j, g + i - j, f - h, g + i - j, k);
      apply(vertexConsumer, matrix4f, arg, f + h - j, g - i + j, f + h, g - i + j, f + h, g + i - j, f + h - j, g + i - j, k);
      float[][] fValArr = new float[][]{{h - j, i - j, 0.0F}, {-h + j, i - j, 90.0F}, {-h + j, -i + j, 180.0F}, {h - j, -i + j, 270.0F}};

      for (float[] fValArr2 : fValArr) {
         for (int num = 0; num < 4; num++) {
            double dVal = Math.toRadians(fValArr2[2] + 22.5 * num);
            double dVal2 = Math.toRadians(fValArr2[2] + 22.5 * (num + 1));
            float fVal = f + fValArr2[0];
            float fVal2 = g + fValArr2[1];
            apply(
               vertexConsumer,
               matrix4f,
               arg,
               fVal,
               fVal2,
               fVal + (float)Math.cos(dVal) * j,
               fVal2 + (float)Math.sin(dVal) * j,
               fVal + (float)Math.cos(dVal2) * j,
               fVal2 + (float)Math.sin(dVal2) * j,
               fVal,
               fVal2,
               k
            );
         }
      }
   }

   public static void applyAlt(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent17.Entry arg, float f, float g, float h, float i, int j) {
      byte byteVal = 20;

      for (int num = 0; num < byteVal; num++) {
         double dVal = (Math.PI * 2) * num / byteVal;
         double dVal2 = (Math.PI * 2) * (num + 1) / byteVal;
         apply(
            vertexConsumer,
            matrix4f,
            arg,
            f,
            g,
            f + (float)Math.cos(dVal) * h,
            g + (float)Math.sin(dVal) * i,
            f + (float)Math.cos(dVal2) * h,
            g + (float)Math.sin(dVal2) * i,
            f,
            g,
            j
         );
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vector3f vector3f, float f, int i) {
      Vector3f vector3f2 = new Vector3f(vector3f).negate().normalize();
      Vector3f vector3f3 = new Vector3f(0.0F, 1.0F, 0.0F).cross(vector3f2);
      if (vector3f3.lengthSquared() < 1.0E-4F) {
         vector3f3.set(1.0F, 0.0F, 0.0F);
      }

      vector3f3.normalize(f);
      Vector3f vector3f4 = new Vector3f(vector3f2).cross(vector3f3).normalize(f);
      int num = i & 16777215;
      byte byteVal = 16;

      for (int num2 = 0; num2 < byteVal; num2++) {
         double dVal = (Math.PI * 2) * num2 / byteVal;
         double dVal2 = (Math.PI * 2) * (num2 + 1) / byteVal;
         Vector3f vector3f5 = new Vector3f(vector3f3).mul((float)Math.cos(dVal)).add(new Vector3f(vector3f4).mul((float)Math.sin(dVal))).add(vector3f);
         Vector3f vector3f6 = new Vector3f(vector3f3).mul((float)Math.cos(dVal2)).add(new Vector3f(vector3f4).mul((float)Math.sin(dVal2))).add(vector3f);
         vertexConsumer.vertex(matrix4f, vector3f.x, vector3f.y, vector3f.z).color(i);
         vertexConsumer.vertex(matrix4f, vector3f5.x, vector3f5.y, vector3f5.z).color(num);
         vertexConsumer.vertex(matrix4f, vector3f6.x, vector3f6.y, vector3f6.z).color(num);
         vertexConsumer.vertex(matrix4f, vector3f.x, vector3f.y, vector3f.z).color(i);
         vertexConsumer.vertex(matrix4f, vector3f.x, vector3f.y, vector3f.z).color(i);
         vertexConsumer.vertex(matrix4f, vector3f6.x, vector3f6.y, vector3f6.z).color(num);
         vertexConsumer.vertex(matrix4f, vector3f5.x, vector3f5.y, vector3f5.z).color(num);
         vertexConsumer.vertex(matrix4f, vector3f.x, vector3f.y, vector3f.z).color(i);
      }
   }

   public static void apply(
      VertexConsumer vertexConsumer,
      Matrix4f matrix4f,
      RenderComponent17.Entry arg,
      float f,
      float g,
      float h,
      float i,
      float j,
      float k,
      float l,
      float m,
      int n
   ) {
      apply(vertexConsumer, matrix4f, arg, f, g, h, i, j, k, l, m, n, n, n, n);
   }

   public static void apply(
      VertexConsumer vertexConsumer,
      Matrix4f matrix4f,
      RenderComponent17.Entry arg,
      float f,
      float g,
      float h,
      float i,
      float j,
      float k,
      float l,
      float m,
      int n,
      int o,
      int p,
      int q
   ) {
      apply(vertexConsumer, matrix4f, arg, f, g, n);
      apply(vertexConsumer, matrix4f, arg, h, i, o);
      apply(vertexConsumer, matrix4f, arg, j, k, p);
      apply(vertexConsumer, matrix4f, arg, l, m, q);
      apply(vertexConsumer, matrix4f, arg, l, m, q);
      apply(vertexConsumer, matrix4f, arg, j, k, p);
      apply(vertexConsumer, matrix4f, arg, h, i, o);
      apply(vertexConsumer, matrix4f, arg, f, g, n);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent17.Entry arg, float f, float g, int i) {
      Vector3f vector3f2 = arg.EyAlt();
      Vector3f vector3f3 = arg.getVector3fNext();
      Vector3f vector3f4 = arg.getVector3fAlt();
      Vector3f vector3f5 = arg.getVector3f();
      float fVal = Et * 0.003F * arg.getFloat();
      vertexConsumer.vertex(
            matrix4f,
            vector3f2.x + vector3f3.x * f + vector3f4.x * g + vector3f5.x * fVal,
            vector3f2.y + vector3f3.y * f + vector3f4.y * g + vector3f5.y * fVal,
            vector3f2.z + vector3f3.z * f + vector3f4.z * g + vector3f5.z * fVal
         )
         .color(i);
   }

   public static float computeFloat(float f) {
      return f * f * (3.0F - 2.0F * f);
   }

   public static int computeInt(int i, float f) {
      int num = Math.round((i >>> 24 & 0xFF) * Math.clamp(f, 0.0F, 1.0F));
      return num << 24 | i & 16777215;
   }

   public static int computeInt(int i, int j, float f) {
      int num = (int)((i >> 16 & 0xFF) + ((j >> 16 & 0xFF) - (i >> 16 & 0xFF)) * f);
      int num2 = (int)((i >> 8 & 0xFF) + ((j >> 8 & 0xFF) - (i >> 8 & 0xFF)) * f);
      int num3 = (int)((i & 0xFF) + ((j & 0xFF) - (i & 0xFF)) * f);
      return i & 0xFF000000 | num << 16 | num2 << 8 | num3;
   }

   public record Entry(int Eu, Vector3f Ev, Vector3f Ew, Vector3f Ex, Vector3f Ey, double Ez) {

      public float getFloat() {
         return this.Ey.dot(-this.Ev.x, -this.Ev.y, -this.Ev.z) >= 0.0F ? 1.0F : -1.0F;
      }

      public int EuAlt() {
         return this.Eu;
      }

      public Vector3f EyAlt() {
         return this.Ev;
      }

      public Vector3f getVector3fNext() {
         return this.Ew;
      }

      public Vector3f getVector3fAlt() {
         return this.Ex;
      }

      public Vector3f getVector3f() {
         return this.Ey;
      }

      public double EzAlt() {
         return this.Ez;
      }
   }
}
