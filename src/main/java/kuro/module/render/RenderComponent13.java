package kuro.module.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class RenderComponent13 {
   public static final int EA = 0;
   public static final int EB = 1;
   public static int EC = 0;
   public static int CH = -3628198;
   public static final Vector3f ED = new Vector3f(0.3F, 0.8F, 0.52F).normalize();
   public static float Ep;
   public static long Eq;
   public static int Es;
   public static final float EE = 0.22F;
   public static final float EF = 0.085F;
   public static final float EG = 0.1F;

   public static int getIntAlt() {
      return CH | 0xFF000000;
   }

   public static int getInt() {
      return computeInt(getIntAlt(), 0.28F);
   }

   public static void apply(float f) {
      Ep = f;
      Eq = 0L;
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vec3d vec3d, LivingEntity livingEntity, int i, float f, float g, float h) {
      apply(vertexConsumer, matrix4f, vec3d, livingEntity.getHeight(), livingEntity.getWidth(), i, f, g, h);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vector3f vector3f, Quaternionf quaternionf, int i, float f, float g) {
      apply(
         vertexConsumer,
         matrix4f,
         new RenderComponent13.Entry2(
            vector3f,
            quaternionf.transform(new Vector3f(f, 0.0F, 0.0F)),
            quaternionf.transform(new Vector3f(0.0F, f, 0.0F)),
            quaternionf.transform(new Vector3f(0.0F, 0.0F, 1.0F)),
            EC == 1 ? computeList(i & 3) : computeListAlt(i & 3)
         ),
         f,
         g
      );
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vec3d vec3d, float f, float g, int i, float h, float j, float k) {
      long longVal = System.currentTimeMillis();
      Ep = Ep + (Eq == 0L ? 0.0F : Math.min(0.1F, (float)(longVal - Eq) / 1000.0F) * h);
      Eq = longVal;
      float fVal = 0.2F * Math.clamp(f / 1.8F, 0.6F, 1.5F) * j * (0.6F + 0.4F * k);
      double dVal = (g * 0.85 + 0.6) * (0.75 + 0.25 * k);
      ArrayList list = new ArrayList(i);

      for (int num = 0; num < i; num++) {
         double dVal2 = Ep * 0.7 + num * Math.PI * 2.0 / i;
         double dVal3 = f * (num % 2 == 0 ? 0.62 : 0.38) + Math.sin(Ep * 1.7 + num * 1.3) * 0.08 * f / 1.8;
         Vector3f vector3f5 = new Vector3f((float)(vec3d.x + Math.cos(dVal2) * dVal), (float)(vec3d.y + dVal3), (float)(vec3d.z + Math.sin(dVal2) * dVal));
         float fVal2 = (float)Math.atan2(-vector3f5.x, -vector3f5.z);
         float fVal3 = EC == 1 ? Ep * (1.5F + 0.25F * (num % 3)) + num * 2.1F : fVal2 + (float)Math.toRadians(Math.sin(Ep * 1.1 + num * 1.7) * 40.0);
         float fVal4 = (float)Math.toRadians(Math.sin(Ep * 1.4 + num) * 12.0);
         Quaternionf quat = new Quaternionf()
            .rotateY(fVal3)
            .rotateX(fVal4)
            .rotateZ((float)Math.toRadians(Math.sin(Ep * 0.9 + num * 2.2) * (EC == 1 ? 4 : 10)));
         list.add(
            new RenderComponent13.Entry2(
               vector3f5,
               quat.transform(new Vector3f(fVal, 0.0F, 0.0F)),
               quat.transform(new Vector3f(0.0F, fVal, 0.0F)),
               quat.transform(new Vector3f(0.0F, 0.0F, 1.0F)),
               EC == 1 ? computeList(num % 4) : computeListAlt(num % 4)
            )
         );
      }

      list.sort((arg, arg2) -> Float.compare(((RenderComponent13.Entry2)arg2).EKAlt().lengthSquared(), ((RenderComponent13.Entry2)arg).EKAlt().lengthSquared()));

      for (RenderComponent13.Entry2 entry2 : (Iterable<RenderComponent13.Entry2>)list) {
         if (Es != 2) {
            apply(
               vertexConsumer,
               matrix4f,
               new Vector3f(entry2.EKAlt()).add(new Vector3f(entry2.EKAlt()).normalize(0.25F * fVal * 5.0F)),
               fVal * 1.6F,
               computeIntAlt(-1, 0.07F * k)
            );
         }

         if (Es != 1) {
            apply(vertexConsumer, matrix4f, entry2, fVal, k);
         }
      }
   }

   public static List<RenderComponent13.Entry> computeListAlt(int i) {
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();
      ArrayList list3 = new ArrayList();
      switch (i) {
         case 0:
            list.add(new float[]{-0.93F, 0.776F, -0.374F, 0.776F, -0.374F, 0.895F, -0.93F, 0.895F});
            list.add(new float[]{-0.733F, 0.686F, -0.436F, 0.686F, -0.442F, 0.776F, -0.884F, 0.776F});
            list.add(new float[]{-0.081F, -0.686F, 0.128F, -0.686F, 0.091F, -0.45F, -0.436F, 0.686F, -0.733F, 0.686F});
            list.add(new float[]{0.448F, 0.82F, 0.93F, 0.82F, 0.93F, 0.928F, 0.448F, 0.928F});
            list.add(new float[]{0.57F, 0.68F, 0.721F, 0.709F, 0.86F, 0.82F, 0.547F, 0.82F});
            list.add(new float[]{0.091F, -0.45F, 0.128F, -0.686F, 0.721F, 0.709F, 0.57F, 0.68F});
            list.add(new float[]{-0.177F, 0.59F, 0.395F, 0.59F, 0.436F, 0.692F, -0.14F, 0.692F});
            list.add(new float[]{-0.552F, -0.785F, -0.279F, -0.785F, 0.215F, 0.59F, -0.087F, 0.59F});
            list.add(new float[]{-0.874F, -0.924F, 0.715F, -0.924F, 0.558F, -0.785F, -0.831F, -0.785F});
            list.add(new float[]{0.558F, -0.785F, 0.663F, -0.674F, 0.384F, -0.785F});
            list.add(new float[]{0.558F, -0.785F, 0.82F, -0.422F, 0.663F, -0.674F});
            list.add(new float[]{0.715F, -0.924F, 0.936F, -0.422F, 0.82F, -0.422F, 0.5F, -0.785F});
            break;
         case 1:
            list.add(compute(0.0F, 0.0F, 1.0F, 32));

            for (int num = 0; num < 4; num++) {
               list2.add(compute(num * 90.0F, 0.1F, 0.56F, 0.25F));
            }

            list3.add(compute(0.0F, 0.0F, 0.13F, 14));
            break;
         case 2:
            list.add(get());

            for (int num2 = 0; num2 < 4; num2++) {
               list2.add(compute(num2 * 90.0F, 0.56F, 0.13F));
            }

            list3.add(compute(0.0F, 0.0F, 0.12F, 12));
            break;
         default:
            list.add(compute(0.0F, 0.0F, 0.42F, 20));

            for (int num3 = 0; num3 < 4; num3++) {
               list.add(compute(num3 * 90.0F, 1.0F, 0.44F, 0.36F));
            }

            list2.add(compute(0.0F, 0.0F, 0.13F, 14));
      }

      ArrayList list4 = new ArrayList();

      for (float[] fValArr : (Iterable<float[]>)list) {
         list4.add(new RenderComponent13.Entry(computeMain(fValArr, 0.085F), 0.0F, 0.22F, getInt(), 0));
      }

      for (float[] fValArr2 : (Iterable<float[]>)list) {
         list4.add(new RenderComponent13.Entry(fValArr2, 0.22F, 0.27F, getIntAlt(), 1));
      }

      for (float[] fValArr3 : (Iterable<float[]>)list2) {
         list4.add(new RenderComponent13.Entry(fValArr3, 0.27F, 0.285F, getInt(), 2));
      }

      for (float[] fValArr4 : (Iterable<float[]>)list3) {
         list4.add(new RenderComponent13.Entry(fValArr4, 0.285F, 0.31F, getIntAlt(), 3));
      }

      return list4;
   }

   public static List<RenderComponent13.Entry> computeList(int i) {
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();
      ArrayList list3 = new ArrayList();
      int num;
      int num2;
      switch (i) {
         case 0:
            num = -552166;
            num2 = -4691444;
            float fVal = -14.0F;
            list.add(computeAlt(computeAlt(-0.22F, -0.5F, 0.02F, 0.5F), fVal));
            list.add(computeAlt(computeAlt(-0.42F, 0.33F, -0.2F, 0.5F), fVal));
            list.add(computeAlt(computeAlt(-0.42F, -0.5F, -0.2F, -0.33F), fVal));
            list.add(computeAlt(computeNext(0.0F, 0.08F, 0.26F, 0.24F), fVal));
            list.add(computeAlt(computeNext(0.0F, 0.1F, -0.235F, 0.265F), fVal));

            for (float fVal2 : new float[]{-0.17F, 0.03F}) {
               list.add(computeAlt(computeAlt(fVal2, 0.48F, fVal2 + 0.1F, 0.68F), fVal));
               list.add(computeAlt(computeAlt(fVal2, -0.68F, fVal2 + 0.1F, -0.48F), fVal));
            }

            list2.add(computeAlt(computeNext(0.02F, 0.08F, 0.26F, 0.09F), fVal));
            list2.add(computeAlt(computeNext(0.02F, 0.09F, -0.235F, 0.115F), fVal));
            break;
         case 1:
            num = -10322198;
            num2 = -12298064;
            float fVal3 = 0.84F;
            float[][] fValArr = new float[][]{
               {0.0F, 0.75F, -0.436F, -0.015F, 0.0F, 0.2F},
               {0.0F, 0.75F, 0.436F, -0.015F, 0.0F, 0.2F},
               {-0.436F, -0.015F, 0.0F, -0.28F, 0.0F, 0.2F},
               {0.436F, -0.015F, 0.0F, -0.28F, 0.0F, 0.2F},
               {-0.436F, -0.1F, 0.0F, -0.75F, 0.0F, -0.37F},
               {0.436F, -0.1F, 0.0F, -0.75F, 0.0F, -0.37F}
            };

            for (float[] fValArr2 : fValArr) {
               list.add(computeNext(fValArr2, fVal3));
            }

            list3.addAll(List.of(-1, -4076297, -4076297, -8284178, -1, -4076297));
            break;
         case 2:
            num = -723724;
            num2 = -4605511;
            float fVal4 = 0.86F;
            int num3 = -890846;
            int num4 = -11776948;
            float[] fValArr3 = compute(49.46F, 130.54F, 12, -0.65F, 0.525F, 0.0F, -0.125F, 0.65F, 0.525F);
            float[] fValArr4 = compute(130.54F, 198.36F, 10, -0.65F, -0.315F);
            float[] fValArr5 = compute(211.0F, 329.0F, 16);

            for (float[] fValArr6 : new float[][]{fValArr3, fValArr4, compute(fValArr4)}) {
               list.add(computeNext(fValArr6, fVal4));
               list3.add(num3);
            }

            float[] fValArr7 = new float[]{-0.45F, -0.515F, -0.45F, 0.04F, 0.0F, -0.41F, 0.0F, -0.515F};

            for (float[] fValArr8 : new float[][]{fValArr5, fValArr7, compute(fValArr7)}) {
               list.add(computeNext(fValArr8, fVal4));
               list3.add(num4);
            }
            break;
         default:
            num = -16119284;
            num2 = -14277076;
            float[][] fValArr9 = new float[][]{{0.24F, 0.525F, 1.0F}, {-0.158F, 0.127F, -1.0F}, {-0.55F, -0.266F, 1.0F}};
            byte byteVal = 6;

            for (float[] fValArr10 : fValArr9) {
               float fVal5 = fValArr10[2] > 0.0F ? -0.576F : -0.4F;
               float fVal6 = fValArr10[2] > 0.0F ? -0.4F : -0.576F;
               float fVal7 = 0.981F;

               for (int num5 = 0; num5 < byteVal; num5++) {
                  float fVal8 = (float)num5 / byteVal;
                  float fVal9 = (float)(num5 + 1) / byteVal;
                  list.add(
                     new float[]{
                        fVal5 + fVal7 * fVal8, fValArr10[0], fVal5 + fVal7 * fVal9, fValArr10[0], fVal6 + fVal7 * fVal9, fValArr10[1], fVal6 + fVal7 * fVal8, fValArr10[1]
                     }
                  );
                  float fVal10 = ((fVal8 + fVal9) / 2.0F - 0.5F) * 0.6F + (fValArr10[0] + fValArr10[1]) / 2.0F * 0.75F + 0.5F;
                  list3.add(fVal10 < 0.5F ? computeInt(-6732289, -11233323, fVal10 * 2.0F) : computeInt(-11233323, -15083360, fVal10 * 2.0F - 1.0F));
               }
            }
      }

      float fVal11 = 0.1F;
      float fVal12 = fVal11 + 0.03F;
      float fVal13 = fVal12 + 0.045F;
      ArrayList list4 = new ArrayList();
      list4.add(new RenderComponent13.Entry(compute(0.0F, 0.0F, 1.0F, 40), -fVal11, fVal11, num2, 0));

      for (byte byteVal2 = -1; byteVal2 <= 1; byteVal2 += 2) {
         list4.add(new RenderComponent13.Entry(compute(0.0F, 0.0F, 0.93F, 36), byteVal2 > 0 ? fVal11 : -fVal12, byteVal2 > 0 ? fVal12 : -fVal11, num, byteVal2));

         for (int num6 = 0; num6 < list.size(); num6++) {
            list4.add(
               new RenderComponent13.Entry(
                  byteVal2 > 0 ? (float[])list.get(num6) : compute((float[])list.get(num6)),
                  byteVal2 > 0 ? fVal12 : -fVal13,
                  byteVal2 > 0 ? fVal13 : -fVal12,
                  list3.isEmpty() ? -1 : (Integer)list3.get(num6),
                  2 * byteVal2
               )
            );
         }

         for (float[] fValArr11 : (Iterable<float[]>)list2) {
            list4.add(
               new RenderComponent13.Entry(
                  byteVal2 > 0 ? fValArr11 : compute(fValArr11), byteVal2 > 0 ? fVal13 : -fVal13 - 0.004F, byteVal2 > 0 ? fVal13 + 0.004F : -fVal13, num, 3 * byteVal2
               )
            );
         }
      }

      return list4;
   }

   public static float[] computeNext(float f, float g, float h, float i) {
      byte byteVal = 12;
      float[] fValArr = new float[(byteVal + 3) * 2];
      fValArr[0] = f;
      fValArr[1] = h + i;

      for (int num = 0; num <= byteVal; num++) {
         double dVal = (Math.PI / 2) - Math.PI * num / byteVal;
         fValArr[2 + num * 2] = g + (float)Math.cos(dVal) * i;
         fValArr[3 + num * 2] = h + (float)Math.sin(dVal) * i;
      }

      fValArr[fValArr.length - 2] = f;
      fValArr[fValArr.length - 1] = h - i;
      return fValArr;
   }

   public static float[] compute(float f, float g, int i, float... fs) {
      float[] fValArr = new float[(i + 1) * 2 + fs.length];

      for (int num = 0; num <= i; num++) {
         double dVal = Math.toRadians(f + (g - f) * num / i);
         fValArr[num * 2] = (float)Math.cos(dVal);
         fValArr[num * 2 + 1] = (float)Math.sin(dVal);
      }

      System.arraycopy(fs, 0, fValArr, (i + 1) * 2, fs.length);
      return fValArr;
   }

   public static float[] computeAlt(float[] fs, float f) {
      double dVal = Math.toRadians(f);
      double dVal2 = Math.cos(dVal);
      double dVal3 = Math.sin(dVal);
      float[] fValArr = new float[fs.length];

      for (byte byteVal = 0; byteVal < fs.length; byteVal += 2) {
         fValArr[byteVal] = (float)(fs[byteVal] * dVal2 - fs[byteVal + 1] * dVal3);
         fValArr[byteVal + 1] = (float)(fs[byteVal] * dVal3 + fs[byteVal + 1] * dVal2);
      }

      return fValArr;
   }

   public static float[] computeNext(float[] fs, float f) {
      float[] fValArr = (float[])fs.clone();

      for (int num = 0; num < fValArr.length; num++) {
         fValArr[num] *= f;
      }

      return fValArr;
   }

   public static int computeInt(int i, int j, float f) {
      f = Math.clamp(f, 0.0F, 1.0F);
      int num = -16777216;

      for (byte byteVal = 0; byteVal <= 16; byteVal += 8) {
         num |= Math.round((i >> byteVal & 0xFF) + ((j >> byteVal & 0xFF) - (i >> byteVal & 0xFF)) * f) << byteVal;
      }

      return num;
   }

   public static float[] compute(float[] fs) {
      float[] fValArr = (float[])fs.clone();

      for (byte byteVal = 0; byteVal < fValArr.length; byteVal += 2) {
         fValArr[byteVal] = -fValArr[byteVal];
      }

      return fValArr;
   }

   public static int computeInt(int i, float f) {
      return i & 0xFF000000 | (int)((i >> 16 & 0xFF) * f) << 16 | (int)((i >> 8 & 0xFF) * f) << 8 | (int)((i & 0xFF) * f);
   }

   public static float[] computeAlt(float f, float g, float h, float i) {
      return new float[]{f, g, h, g, h, i, f, i};
   }

   public static float[] compute(float[] fs, float f) {
      float[] fValArr = (float[])fs.clone();

      for (byte byteVal = 0; byteVal < fValArr.length; byteVal += 2) {
         fValArr[byteVal] += fValArr[byteVal + 1] * f;
      }

      return fValArr;
   }

   public static float[] compute(float f, float g, float h, int i) {
      float[] fValArr = new float[i * 2];

      for (int num = 0; num < i; num++) {
         double dVal = (Math.PI * 2) * num / i;
         fValArr[num * 2] = f + (float)Math.cos(dVal) * h;
         fValArr[num * 2 + 1] = g + (float)Math.sin(dVal) * h;
      }

      return fValArr;
   }

   public static float[] get() {
      byte byteVal = 10;
      float[] fValArr = new float[4 * byteVal * 2];
      int num = 0;

      for (int num2 = 0; num2 < 4; num2++) {
         double dVal = Math.toRadians(num2 * 90);
         double dVal2 = Math.toRadians(num2 * 90 + 90);

         for (int num3 = 0; num3 < byteVal; num3++) {
            float fVal = (float)num3 / byteVal;
            float fVal2 = (float)((1.0F - fVal) * Math.cos(dVal) + fVal * Math.cos(dVal2));
            float fVal3 = (float)((1.0F - fVal) * Math.sin(dVal) + fVal * Math.sin(dVal2));
            float fVal4 = 1.0F - 0.58F * (float)Math.sin(Math.PI * fVal);
            fValArr[num++] = fVal2 * fVal4;
            fValArr[num++] = fVal3 * fVal4;
         }
      }

      return fValArr;
   }

   public static float[] compute(float f, float g, float h, float i) {
      float fVal = Math.abs(h - g);
      float fVal2 = Math.signum(h - g);
      double dVal = Math.PI - Math.acos(Math.min(1.0F, i / fVal));
      byte byteVal = 16;
      float[] fValArr = new float[(byteVal + 2) * 2];
      double dVal2 = Math.toRadians(f);
      double dVal3 = Math.cos(dVal2);
      double dVal4 = Math.sin(dVal2);
      fValArr[0] = (float)(g * dVal3);
      fValArr[1] = (float)(g * dVal4);

      for (int num = 0; num <= byteVal; num++) {
         double dVal5 = -dVal + 2.0 * dVal * num / byteVal;
         double dVal6 = h + fVal2 * Math.cos(dVal5) * i;
         double dVal7 = Math.sin(dVal5) * i * fVal2;
         fValArr[2 + num * 2] = (float)(dVal6 * dVal3 - dVal7 * dVal4);
         fValArr[3 + num * 2] = (float)(dVal6 * dVal4 + dVal7 * dVal3);
      }

      return fValArr;
   }

   public static float[] compute(float f, float g, float h) {
      byte byteVal = 10;
      float[] fValArr = new float[byteVal * 2 * 2 - 4];
      double dVal = Math.toRadians(f);
      double dVal2 = Math.cos(dVal);
      double dVal3 = Math.sin(dVal);
      int num = 0;

      for (int num2 = 0; num2 < 2; num2++) {
         for (int num3 = num2 == 0 ? 0 : byteVal - 2; num2 == 0 ? num3 < byteVal : num3 > 0; num3 += num2 == 0 ? 1 : -1) {
            float fVal = (float)num3 / (byteVal - 1);
            float fVal2 = 0.08F + fVal * (g - 0.08F);
            float fVal3 = (float)Math.sin(fVal * Math.PI) * h * (num2 == 0 ? 1 : -1);
            fValArr[num++] = (float)(fVal2 * dVal2 - fVal3 * dVal3);
            fValArr[num++] = (float)(fVal2 * dVal3 + fVal3 * dVal2);
         }
      }

      return Arrays.copyOf(fValArr, num);
   }

   public static float[] computeMain(float[] fs, float f) {
      int num = fs.length / 2;
      float fVal = 0.0F;

      for (int num2 = 0; num2 < num; num2++) {
         int num3 = (num2 + 1) % num;
         fVal += fs[num2 * 2] * fs[num3 * 2 + 1] - fs[num3 * 2] * fs[num2 * 2 + 1];
      }

      float fVal2 = fVal >= 0.0F ? 1.0F : -1.0F;
      float[] fValArr = new float[fs.length];

      for (int num4 = 0; num4 < num; num4++) {
         int num5 = (num4 + num - 1) % num;
         int num6 = (num4 + 1) % num;
         float[] fValArr2 = compute(fs, num5, num4, fVal2);
         float[] fValArr3 = compute(fs, num4, num6, fVal2);
         float fVal3 = fValArr2[0] + fValArr3[0];
         float fVal4 = fValArr2[1] + fValArr3[1];
         float fVal5 = (float)Math.sqrt(fVal3 * fVal3 + fVal4 * fVal4);
         if (fVal5 < 1.0E-6F) {
            fVal3 = fValArr3[0];
            fVal4 = fValArr3[1];
            fVal5 = 1.0F;
         }

         fVal3 /= fVal5;
         fVal4 /= fVal5;
         float fVal6 = f / Math.max(0.5F, fVal3 * fValArr2[0] + fVal4 * fValArr2[1]);
         fValArr[num4 * 2] = fs[num4 * 2] + fVal3 * fVal6;
         fValArr[num4 * 2 + 1] = fs[num4 * 2 + 1] + fVal4 * fVal6;
      }

      return fValArr;
   }

   public static float[] compute(float[] fs, int i, int j, float f) {
      float fVal = fs[j * 2] - fs[i * 2];
      float fVal2 = fs[j * 2 + 1] - fs[i * 2 + 1];
      float fVal3 = (float)Math.sqrt(fVal * fVal + fVal2 * fVal2);
      return fVal3 < 1.0E-9F ? new float[]{0.0F, 0.0F} : new float[]{fVal2 / fVal3 * f, -fVal / fVal3 * f};
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent13.Entry2 arg, float f, float g) {
      boolean flag = arg.getVector3f().dot(new Vector3f(arg.EKAlt()).negate()) > 0.0F;
      List list = arg.ELAlt();

      for (int num = -3; num <= 3; num++) {
         int num2 = flag ? num : -num;

         for (RenderComponent13.Entry mapEntry : (Iterable<RenderComponent13.Entry>)list) {
            if (mapEntry.getInt() == num2) {
               apply(vertexConsumer, matrix4f, arg, mapEntry, flag ? mapEntry.EOAlt() : mapEntry.getFloat(), !flag, g);
            }
         }

         for (RenderComponent13.Entry mapEntry2 : (Iterable<RenderComponent13.Entry>)list) {
            if (mapEntry2.getInt() == num2) {
               apply(vertexConsumer, matrix4f, arg, mapEntry2, f, g);
            }
         }

         for (RenderComponent13.Entry mapEntry3 : (Iterable<RenderComponent13.Entry>)list) {
            if (mapEntry3.getInt() == num2) {
               apply(vertexConsumer, matrix4f, arg, mapEntry3, flag ? mapEntry3.getFloat() : mapEntry3.EOAlt(), flag, g);
            }
         }
      }
   }

   public static void apply(
      VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent13.Entry2 arg, RenderComponent13.Entry arg2, float f, boolean bl, float g
   ) {
      float[] fValArr = arg2.EMAlt();
      Vector3f vector3f5 = bl ? new Vector3f(arg.getVector3f()) : new Vector3f(arg.getVector3f()).negate();
      int num = fValArr.length / 2;
      float fVal = 0.0F;
      float fVal2 = 0.0F;

      for (int num2 = 0; num2 < num; num2++) {
         fVal += fValArr[num2 * 2];
         fVal2 += fValArr[num2 * 2 + 1];
      }

      Vector3f vector3f6 = computeVector3f(arg, fVal / num, fVal2 / num, f);
      float fVal3 = bl ? 0.9F : 0.5F;
      int num3 = computeInt(arg2.EQAlt(), vector3f5, vector3f6, fVal3, g);

      for (int num4 = 0; num4 < num; num4++) {
         int num5 = (num4 + 1) % num;
         Vector3f vector3f7 = computeVector3f(arg, fValArr[num4 * 2], fValArr[num4 * 2 + 1], f);
         Vector3f vector3f8 = computeVector3f(arg, fValArr[num5 * 2], fValArr[num5 * 2 + 1], f);
         apply(
            vertexConsumer,
            matrix4f,
            vector3f6,
            vector3f7,
            vector3f8,
            num3,
            computeInt(arg2.EQAlt(), vector3f5, vector3f7, fVal3, g),
            computeInt(arg2.EQAlt(), vector3f5, vector3f8, fVal3, g)
         );
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, RenderComponent13.Entry2 arg, RenderComponent13.Entry arg2, float f, float g) {
      float[] fValArr = arg2.EMAlt();
      int num = fValArr.length / 2;
      int num2 = EC == 1 ? computeInt(arg2.EQAlt(), 0.72F) : (arg2.EQAlt() == getInt() ? computeInt(getIntAlt(), 0.38F) : computeInt(getIntAlt(), 0.72F));
      float fVal = 0.0F;
      float fVal2 = 0.0F;

      for (int num3 = 0; num3 < num; num3++) {
         fVal += fValArr[num3 * 2];
         fVal2 += fValArr[num3 * 2 + 1];
      }

      fVal /= num;
      fVal2 /= num;

      for (int num4 = 0; num4 < num; num4++) {
         int num5 = (num4 + 1) % num;
         float fVal3 = fValArr[num4 * 2];
         float fVal4 = fValArr[num4 * 2 + 1];
         float fVal5 = fValArr[num5 * 2];
         float fVal6 = fValArr[num5 * 2 + 1];
         Vector3f vector3f5 = new Vector3f(arg.getVector3fNext()).mul(fVal6 - fVal4).sub(new Vector3f(arg.getVector3fAlt()).mul(fVal5 - fVal3));
         if (!(vector3f5.lengthSquared() < 1.0E-12F)) {
            vector3f5.normalize();
            Vector3f vector3f6 = new Vector3f(arg.getVector3fNext())
               .mul((fVal3 + fVal5) / 2.0F - fVal)
               .add(new Vector3f(arg.getVector3fAlt()).mul((fVal4 + fVal6) / 2.0F - fVal2));
            if (vector3f5.dot(vector3f6) < 0.0F) {
               vector3f5.negate();
            }

            Vector3f vector3f7 = computeVector3f(arg, fVal3, fVal4, arg2.EOAlt());
            Vector3f vector3f8 = computeVector3f(arg, fVal5, fVal6, arg2.EOAlt());
            Vector3f vector3f9 = computeVector3f(arg, fVal5, fVal6, arg2.getFloat());
            Vector3f vector3f10 = computeVector3f(arg, fVal3, fVal4, arg2.getFloat());
            apply(
               vertexConsumer,
               matrix4f,
               vector3f7,
               vector3f8,
               vector3f9,
               vector3f10,
               computeInt(num2, vector3f5, vector3f7, 1.2F, g),
               computeInt(num2, vector3f5, vector3f8, 1.2F, g),
               computeInt(num2, vector3f5, vector3f9, 1.2F, g),
               computeInt(num2, vector3f5, vector3f10, 1.2F, g)
            );
         }
      }
   }

   public static Vector3f computeVector3f(RenderComponent13.Entry2 arg, float f, float g, float h) {
      float fVal = arg.getVector3fNext().length();
      return new Vector3f(arg.EKAlt())
         .add(new Vector3f(arg.getVector3fNext()).mul(f))
         .add(new Vector3f(arg.getVector3fAlt()).mul(g))
         .add(new Vector3f(arg.getVector3f()).mul(h * fVal));
   }

   public static int computeInt(int i, Vector3f vector3f, Vector3f vector3f2, float f, float g) {
      Vector3f vector3f5 = new Vector3f(vector3f2).negate();
      if (vector3f5.lengthSquared() < 1.0E-8F) {
         vector3f5.set(0.0F, 0.0F, 1.0F);
      }

      vector3f5.normalize();
      Vector3f vector3f6 = vector3f.dot(vector3f5) < 0.0F ? new Vector3f(vector3f).negate() : vector3f;
      float fVal = Math.max(0.0F, vector3f6.dot(ED));
      Vector3f vector3f7 = new Vector3f(ED).add(vector3f5).normalize();
      float fVal2 = (float)Math.pow(Math.max(0.0F, vector3f6.dot(vector3f7)), 40.0) * 0.85F * f;
      float fVal3 = 0.55F + 0.3F * vector3f6.y + 0.15F * (float)Math.pow(1.0F - Math.abs(vector3f6.dot(vector3f5)), 2.0);
      float fVal4 = 0.25F + 0.55F * fVal + 0.35F * fVal3;
      if (EC == 1) {
         fVal4 = 0.6F + 0.42F * fVal4;
      }

      int num = (int)Math.min(255.0F, (i >> 16 & 0xFF) * fVal4 + 255.0F * fVal2);
      int num2 = (int)Math.min(255.0F, (i >> 8 & 0xFF) * fVal4 + 240.0F * fVal2);
      int num3 = (int)Math.min(255.0F, (i & 0xFF) * fVal4 + 200.0F * fVal2);
      return computeIntAlt(i & 0xFF000000 | num << 16 | num2 << 8 | num3, g);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vector3f vector3f, Vector3f vector3f2, Vector3f vector3f3, int i, int j, int k) {
      apply(vertexConsumer, matrix4f, vector3f, vector3f2, vector3f3, vector3f3, i, j, k, k);
   }

   public static void apply(
      VertexConsumer vertexConsumer,
      Matrix4f matrix4f,
      Vector3f vector3f,
      Vector3f vector3f2,
      Vector3f vector3f3,
      Vector3f vector3f4,
      int i,
      int j,
      int k,
      int l
   ) {
      apply(vertexConsumer, matrix4f, vector3f, i);
      apply(vertexConsumer, matrix4f, vector3f2, j);
      apply(vertexConsumer, matrix4f, vector3f3, k);
      apply(vertexConsumer, matrix4f, vector3f4, l);
      apply(vertexConsumer, matrix4f, vector3f4, l);
      apply(vertexConsumer, matrix4f, vector3f3, k);
      apply(vertexConsumer, matrix4f, vector3f2, j);
      apply(vertexConsumer, matrix4f, vector3f, i);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vector3f vector3f, int i) {
      vertexConsumer.vertex(matrix4f, vector3f.x, vector3f.y, vector3f.z).color(i);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vector3f vector3f, float f, int i) {
      Vector3f vector3f5 = new Vector3f(vector3f).negate().normalize();
      Vector3f vector3f6 = new Vector3f(0.0F, 1.0F, 0.0F).cross(vector3f5);
      if (vector3f6.lengthSquared() < 1.0E-4F) {
         vector3f6.set(1.0F, 0.0F, 0.0F);
      }

      vector3f6.normalize(f);
      Vector3f vector3f7 = new Vector3f(vector3f5).cross(vector3f6).normalize(f);
      int num = i & 16777215;
      byte byteVal = 16;

      for (int num2 = 0; num2 < byteVal; num2++) {
         double dVal = (Math.PI * 2) * num2 / byteVal;
         double dVal2 = (Math.PI * 2) * (num2 + 1) / byteVal;
         Vector3f vector3f8 = new Vector3f(vector3f6).mul((float)Math.cos(dVal)).add(new Vector3f(vector3f7).mul((float)Math.sin(dVal))).add(vector3f);
         Vector3f vector3f9 = new Vector3f(vector3f6).mul((float)Math.cos(dVal2)).add(new Vector3f(vector3f7).mul((float)Math.sin(dVal2))).add(vector3f);
         apply(vertexConsumer, matrix4f, vector3f, vector3f8, vector3f9, vector3f, i, num, num, i);
      }
   }

   public static int computeIntAlt(int i, float f) {
      int num = Math.round((i >>> 24 & 0xFF) * Math.clamp(f, 0.0F, 1.0F));
      return num << 24 | i & 16777215;
   }

   public record Entry(float[] EM, float EN, float EO, int EP, int EQ) {

      public float[] EMAlt() {
         return this.EM;
      }

      public float EOAlt() {
         return this.EN;
      }

      public float getFloat() {
         return this.EO;
      }

      public int EQAlt() {
         return this.EP;
      }

      public int getInt() {
         return this.EQ;
      }
   }

   public record Entry2(Vector3f EH, Vector3f EI, Vector3f EJ, Vector3f EK, List<RenderComponent13.Entry> EL) {

      public Vector3f EKAlt() {
         return this.EH;
      }

      public Vector3f getVector3fNext() {
         return this.EI;
      }

      public Vector3f getVector3fAlt() {
         return this.EJ;
      }

      public Vector3f getVector3f() {
         return this.EK;
      }

      public List<RenderComponent13.Entry> ELAlt() {
         return this.EL;
      }
   }
}
