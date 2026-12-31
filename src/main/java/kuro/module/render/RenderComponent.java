package kuro.module.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kuro.render.gui.GuiComponent30;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import net.minecraft.util.math.Box;

public final class RenderComponent {
   public static final double CZ = 0.2;
   public static final float Da = 7.0F;
   public static final float Db = 9.5F;
   public static final float Dc = 8.5F;

   public static float[] compute(Box box) {
      double[][] dValArr = new double[8][];
      double[] dValArr2 = new double[8];

      for (int num = 0; num < 8; num++) {
         dValArr[num] = new double[]{(num & 1) == 0 ? box.minX : box.maxX, (num & 2) == 0 ? box.minY : box.maxY, (num & 4) == 0 ? box.minZ : box.maxZ};
         dValArr2[num] = GuiComponent30.computeDouble(dValArr[num][0], dValArr[num][1], dValArr[num][2]);
      }

      ArrayList list2 = new ArrayList(16);

      for (int num2 = 0; num2 < 8; num2++) {
         if (dValArr2[num2] > 0.2) {
            apply(list2, dValArr[num2]);
         }
      }

      for (int num3 = 0; num3 < 8; num3++) {
         for (byte byteVal = 1; byteVal < 8; byteVal <<= 1) {
            int num4 = num3 | byteVal;
            if (num4 != num3 && dValArr2[num3] > 0.2 != dValArr2[num4] > 0.2) {
               double dVal = (dValArr2[num3] - 0.30000000000000004) / (dValArr2[num3] - dValArr2[num4]);
               apply(
                  list2,
                  new double[]{
                     dValArr[num3][0] + (dValArr[num4][0] - dValArr[num3][0]) * dVal,
                     dValArr[num3][1] + (dValArr[num4][1] - dValArr[num3][1]) * dVal,
                     dValArr[num3][2] + (dValArr[num4][2] - dValArr[num3][2]) * dVal
                  }
               );
            }
         }
      }

      return list2.size() < 3 ? null : compute(list2);
   }

   public static void apply(List<float[]> list, double[] ds) {
      float[] fValArr = GuiComponent30.compute(ds[0], ds[1], ds[2]);
      if (fValArr != null && Float.isFinite(fValArr[0]) && Float.isFinite(fValArr[1])) {
         list.add(new float[]{fValArr[0], fValArr[1]});
      }
   }

   public static float[] compute(List<float[]> list) {
      float[][] fValArr = list.toArray(new float[0][]);
      Arrays.sort(fValArr, (fs, gs) -> fs[0] != gs[0] ? Float.compare(fs[0], gs[0]) : Float.compare(fs[1], gs[1]));
      float[][] fValArr2 = new float[fValArr.length * 2][];
      int num = 0;

      for (float[] fValArr3 : fValArr) {
         while (num >= 2 && computeFloat(fValArr2[num - 2], fValArr2[num - 1], fValArr3) <= 0.0F) {
            num--;
         }

         fValArr2[num++] = fValArr3;
      }

      int num2 = fValArr.length - 2;
      int num3 = num + 1;

      while (num2 >= 0) {
         while (num >= num3 && computeFloat(fValArr2[num - 2], fValArr2[num - 1], fValArr[num2]) <= 0.0F) {
            num--;
         }

         fValArr2[num++] = fValArr[num2];
         num2--;
      }

      if (--num < 3) {
         return null;
      }

      float[] fValArr4 = new float[num * 2];

      for (int num4 = 0; num4 < num; num4++) {
         fValArr4[num4 * 2] = fValArr2[num4][0];
         fValArr4[num4 * 2 + 1] = fValArr2[num4][1];
      }

      return fValArr4;
   }

   public static float computeFloat(float[] fs, float[] gs, float[] hs) {
      return (gs[0] - fs[0]) * (hs[1] - fs[1]) - (gs[1] - fs[1]) * (hs[0] - fs[0]);
   }

   public static float[] compute(float[] fs) {
      int num = fs.length / 2;
      float fVal = Float.MAX_VALUE;
      float fVal2 = -Float.MAX_VALUE;
      float fVal3 = Float.MAX_VALUE;
      float fVal4 = -Float.MAX_VALUE;

      for (int num2 = 0; num2 < num; num2++) {
         fVal = Math.min(fVal, fs[num2 * 2]);
         fVal2 = Math.max(fVal2, fs[num2 * 2]);
         fVal3 = Math.min(fVal3, fs[num2 * 2 + 1]);
         fVal4 = Math.max(fVal4, fs[num2 * 2 + 1]);
      }

      float fVal5 = Math.clamp(Math.min(fVal2 - fVal, fVal4 - fVal3) * 0.12F, 1.5F, 12.0F);
      byte byteVal = 4;
      float[] fValArr = new float[num * 5 * 2];
      int num3 = 0;

      for (int num4 = 0; num4 < num; num4++) {
         float fVal6 = fs[num4 * 2];
         float fVal7 = fs[num4 * 2 + 1];
         float fVal8 = fs[(num4 + num - 1) % num * 2];
         float fVal9 = fs[(num4 + num - 1) % num * 2 + 1];
         float fVal10 = fs[(num4 + 1) % num * 2];
         float fVal11 = fs[(num4 + 1) % num * 2 + 1];
         float fVal12 = (float)Math.hypot(fVal8 - fVal6, fVal9 - fVal7);
         float fVal13 = (float)Math.hypot(fVal10 - fVal6, fVal11 - fVal7);
         float fVal14 = Math.min(fVal5, Math.min(fVal12, fVal13) * 0.45F);
         float fVal15 = fVal6 + (fVal8 - fVal6) / Math.max(fVal12, 0.001F) * fVal14;
         float fVal16 = fVal7 + (fVal9 - fVal7) / Math.max(fVal12, 0.001F) * fVal14;
         float fVal17 = fVal6 + (fVal10 - fVal6) / Math.max(fVal13, 0.001F) * fVal14;
         float fVal18 = fVal7 + (fVal11 - fVal7) / Math.max(fVal13, 0.001F) * fVal14;

         for (int num5 = 0; num5 <= 4; num5++) {
            float fVal19 = num5 / 4.0F;
            float fVal20 = 1.0F - fVal19;
            fValArr[num3++] = fVal20 * fVal20 * fVal15 + 2.0F * fVal20 * fVal19 * fVal6 + fVal19 * fVal19 * fVal17;
            fValArr[num3++] = fVal20 * fVal20 * fVal16 + 2.0F * fVal20 * fVal19 * fVal7 + fVal19 * fVal19 * fVal18;
         }
      }

      return fValArr;
   }

   public static float[] compute(Box box, int i, float f) {
      float[] fValArr = compute(box);
      if (fValArr == null) {
         return null;
      }

      float[] fValArr2 = compute(fValArr);
      float fVal = Math.clamp(0.4F * f, 0.0F, 1.0F);
      if (fVal > 0.0F) {
         WidgetComponent6.apply(fValArr2, WidgetComponent6.computeInt(i, fVal));
      }

      WidgetComponent6.apply(fValArr2, true, 3.6F, WidgetComponent6.computeInt(i, 0.16F));
      WidgetComponent6.apply(fValArr2, true, 1.25F, WidgetComponent6.computeInt(WidgetComponent6.computeIntNext(i, 0.15F), 0.95F));
      return fValArr;
   }

   public static void apply(double d, double e, double f, int i) {
      float[] fValArr = GuiComponent30.compute(d, e, f);
      if (fValArr != null) {
         Window window = MinecraftClient.getInstance().getWindow();
         WidgetComponent6.applyExtra(window.getScaledWidth() / 2.0F, window.getScaledHeight() / 2.0F, fValArr[0], fValArr[1], 1.0F, WidgetComponent6.computeInt(i, 0.8F));
      }
   }

   public static float computeFloat(float[] fs) {
      if (fs == null) {
         return Float.MAX_VALUE;
      }

      Window window = MinecraftClient.getInstance().getWindow();
      float fVal = window.getScaledWidth() / 2.0F;
      float fVal2 = window.getScaledHeight() / 2.0F;
      int num = fs.length / 2;
      boolean flag = true;
      float fVal3 = Float.MAX_VALUE;

      for (int num2 = 0; num2 < num; num2++) {
         float fVal4 = fs[num2 * 2];
         float fVal5 = fs[num2 * 2 + 1];
         float fVal6 = fs[(num2 + 1) % num * 2];
         float fVal7 = fs[(num2 + 1) % num * 2 + 1];
         if ((fVal6 - fVal4) * (fVal2 - fVal5) - (fVal7 - fVal5) * (fVal - fVal4) < 0.0F) {
            flag = false;
         }

         float fVal8 = fVal6 - fVal4;
         float fVal9 = fVal7 - fVal5;
         float fVal10 = fVal8 * fVal8 + fVal9 * fVal9;
         float fVal11 = fVal10 == 0.0F ? 0.0F : Math.clamp(((fVal - fVal4) * fVal8 + (fVal2 - fVal5) * fVal9) / fVal10, 0.0F, 1.0F);
         fVal3 = Math.min(fVal3, (float)Math.hypot(fVal - (fVal4 + fVal8 * fVal11), fVal2 - (fVal5 + fVal9 * fVal11)));
      }

      return flag ? 0.0F : fVal3;
   }

   public static void apply(float f, float g, int i, String string, String string2, String string3) {
      WidgetComponent6.updateNext();

      try {
         applyAlt(f, g, i, string, string2, string3);
      } finally {
         WidgetComponent6.update();
      }
   }

   public static void applyAlt(float f, float g, int i, String string, String string2, String string3) {
      float fVal = WidgetComponent6.computeFloat(string, 9.5F);
      if (string2 != null) {
         fVal = Math.max(fVal, WidgetComponent6.computeFloat(string2, 8.5F));
      }

      if (string3 != null) {
         fVal = Math.max(fVal, WidgetComponent6.computeFloat(string3, 8.5F));
      }

      fVal += 14.0F;
      float fVal2 = 23.5F + (string2 != null ? 11.5F : 0.0F) + (string3 != null ? 11.5F : 0.0F);
      float fVal3 = f - fVal / 2.0F;
      float fVal4 = g - fVal2;
      WidgetComponent6.apply(fVal3, fVal4, fVal, fVal2, 5.0F, 1426063360);
      WidgetComponent6.applyAlt(fVal3, fVal4, fVal, fVal2, 5.0F, -301068525);
      WidgetComponent6.apply(fVal3, fVal4, fVal, fVal2, 5.0F, 1.0F, WidgetComponent6.computeInt(i, 0.35F));
      WidgetComponent6.applyAlt(fVal3, fVal4 + 5.0F, 2.0F, fVal2 - 10.0F, 1.0F, WidgetComponent6.computeInt(i, 0.9F));
      float fVal5 = fVal4 + 7.0F + 4.75F;
      WidgetComponent6.apply(string, f, fVal5, 9.5F, WidgetComponent6.computeIntNext(i, 0.2F), 18);
      if (string2 != null) {
         fVal5 += 12.0F;
         WidgetComponent6.apply(string2, f, fVal5, 8.5F, -1184270, 18);
      }

      if (string3 != null) {
         fVal5 += 11.5F;
         WidgetComponent6.apply(string3, f, fVal5, 8.5F, -7434596, 18);
      }
   }

   public static final class Part {
      public final float Dd;
      public float De = Float.MAX_VALUE;
      public float[] Df;
      public String text;
      public String Dg;
      public String Dh;
      public int count;

      public Part(float f) {
         this.Dd = f;
      }

      public void apply(float[] fs, int i, String string, String string2, String string3) {
         float fVal = RenderComponent.computeFloat(fs);
         if (!(fVal > this.Dd) && !(fVal >= this.De)) {
            this.De = fVal;
            this.Df = fs;
            this.count = i;
            this.text = string;
            this.Dg = string2;
            this.Dh = string3;
         }
      }

      public void update() {
         if (this.Df != null) {
            float fVal2 = Float.MAX_VALUE;
            float fVal3 = 0.0F;
            int num = this.Df.length / 2;

            for (int num2 = 0; num2 < num; num2++) {
               fVal2 = Math.min(fVal2, this.Df[num2 * 2 + 1]);
               fVal3 += this.Df[num2 * 2];
            }

            RenderComponent.apply(fVal3 / num, Math.max(fVal2 - 6.0F, 40.0F), this.count, this.text, this.Dg, this.Dh);
         }
      }
   }
}
