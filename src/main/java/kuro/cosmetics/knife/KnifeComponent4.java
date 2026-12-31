package kuro.cosmetics.knife;

import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class KnifeComponent4 {
   public static void apply(
      VertexConsumer vertexConsumer, Matrix4f matrix4f, KnifeComponent2 arg, float[] fs, float[] gs, float f, int i, float g, float h, boolean bl
   ) {
      for (KnifeComponent2.Part part : arg.Hx) {
         if (bl) {
            int num = computeInt(-15331317, h);

            for (KnifeComponent2.Entry mapEntry : part.HI) {
               if (!matches(mapEntry, fs)) {
                  apply(vertexConsumer, matrix4f, mapEntry, num);
               }
            }
         }

         for (KnifeComponent2.Entry mapEntry2 : part.HH) {
            if (matches(mapEntry2, fs)) {
               apply(vertexConsumer, matrix4f, mapEntry2, computeInt(mapEntry2, gs, f, i, g, h));
            }
         }

         for (KnifeComponent2.Entry mapEntry3 : part.HJ) {
            if (matches(mapEntry3, fs)) {
               apply(vertexConsumer, matrix4f, mapEntry3, computeInt(mapEntry3, gs, f, i, g, h));
            }
         }
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, KnifeComponent2 arg, float[] fs, int i, int j, boolean bl) {
      for (KnifeComponent2.Part part : arg.Hx) {
         if (bl) {
            for (KnifeComponent2.Entry mapEntry : part.HI) {
               if (!matches(mapEntry, fs)) {
                  apply(vertexConsumer, matrix4f, mapEntry, -15331317, i, j, true);
               }
            }
         }

         for (KnifeComponent2.Entry mapEntry2 : part.HH) {
            if (matches(mapEntry2, fs)) {
               apply(vertexConsumer, matrix4f, mapEntry2, mapEntry2.HCAlt(), i, j, false);
            }
         }

         for (KnifeComponent2.Entry mapEntry3 : part.HJ) {
            if (matches(mapEntry3, fs)) {
               apply(vertexConsumer, matrix4f, mapEntry3, mapEntry3.HCAlt(), i, j, false);
            }
         }
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, KnifeComponent2.Entry arg, int i, int j, int k, boolean bl) {
      float fVal = bl ? -1.0F : 1.0F;
      Vector3f vector3f2 = matrix4f.transformDirection(arg.HGAlt() * fVal, arg.getFloat() * fVal, arg.getFloatAlt() * fVal, new Vector3f());
      float fVal2 = vector3f2.length();
      if (fVal2 > 1.0E-6F) {
         vector3f2.div(fVal2);
      }

      float[] fValArr = arg.HBAlt();
      int num = fValArr.length / 3;

      for (int num2 = 1; num2 + 1 < num; num2++) {
         apply(vertexConsumer, matrix4f, fValArr, 0, i, j, k, vector3f2);
         apply(vertexConsumer, matrix4f, fValArr, num2, i, j, k, vector3f2);
         apply(vertexConsumer, matrix4f, fValArr, num2 + 1, i, j, k, vector3f2);
         apply(vertexConsumer, matrix4f, fValArr, num2 + 1, i, j, k, vector3f2);
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, float[] fs, int i, int j, int k, int l, Vector3f vector3f) {
      vertexConsumer.vertex(matrix4f, fs[i * 3], fs[i * 3 + 1], fs[i * 3 + 2])
         .color(j | 0xFF000000)
         .texture(0.5F, 0.5F)
         .overlay(l)
         .light(k)
         .normal(vector3f.x, vector3f.y, vector3f.z);
   }

   public static int computeInt(KnifeComponent2.Entry arg, float[] fs, float f, int i, float g, float h) {
      float fVal = Math.max(0.0F, arg.HGAlt() * fs[0] + arg.getFloat() * fs[1] + arg.getFloatAlt() * fs[2]);
      float fVal2 = (arg.getFloatNext() + (1.0F - arg.getFloatNext()) * (0.5F + 0.55F * fVal)) * f;
      int num = KnifeComponent2.computeInt(arg.HCAlt(), fVal2);
      if (g > 0.0F) {
         num = KnifeComponent2.computeInt(num, i | 0xFF000000, g);
      }

      return computeInt(num, h);
   }

   public static int computeInt(int i, float f) {
      int num = Math.round((i >>> 24) * Math.max(0.0F, Math.min(1.0F, f)));
      return num << 24 | i & 16777215;
   }

   public static boolean matches(KnifeComponent2.Entry arg, float[] fs) {
      float[] fValArr = arg.HBAlt();
      int num = fValArr.length / 3;
      float fVal = 0.0F;
      float fVal2 = 0.0F;
      float fVal3 = 0.0F;

      for (int num2 = 0; num2 < num; num2++) {
         fVal += fValArr[num2 * 3];
         fVal2 += fValArr[num2 * 3 + 1];
         fVal3 += fValArr[num2 * 3 + 2];
      }

      fVal /= num;
      fVal2 /= num;
      fVal3 /= num;
      return arg.HGAlt() * (fs[0] - fVal) + arg.getFloat() * (fs[1] - fVal2) + arg.getFloatAlt() * (fs[2] - fVal3) > 0.0F;
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, KnifeComponent2.Entry arg, int i) {
      if (i >>> 24 != 0) {
         float[] fValArr = arg.HBAlt();
         int num = fValArr.length / 3;

         for (int num2 = 1; num2 + 1 < num; num2++) {
            apply(vertexConsumer, matrix4f, fValArr, 0, i);
            apply(vertexConsumer, matrix4f, fValArr, num2, i);
            apply(vertexConsumer, matrix4f, fValArr, num2 + 1, i);
            apply(vertexConsumer, matrix4f, fValArr, num2 + 1, i);
         }
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, float[] fs, int i, int j) {
      vertexConsumer.vertex(matrix4f, fs[i * 3], fs[i * 3 + 1], fs[i * 3 + 2]).color(j);
   }
}
