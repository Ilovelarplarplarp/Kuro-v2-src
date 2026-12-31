package kuro.ui.menu;

import kuro.render.draw.DrawComponent9;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;

public final class MenuComponent10 {
   public static final NVGColor Vm = NVGColor.create();
   public static final NVGColor Vn = NVGColor.create();
   public static final NVGPaint Vo = NVGPaint.create();
   public static long Vp;
   public static float Vq = 1.0F;
   public static float Vr = 1.0F;
   public static float Vs = 1.0F;
   public static double Vt;
   public static double Vu;
   public static final float Vv = 440.0F;
   public static final float Vw = 380.0F;
   public static final float Vx = 500.0F;
   public static final float Vy = 200.0F;
   public static final double Vz = 24.0;
   public static final double VA = 15.0;
   public static final boolean VB = false;
   public static final double VC = 253.0;
   public static final double VD = 125.0;
   public static final double VE = 692.0;
   public static final double VF = 502.0;
   public static final double VG = 1200.0;

   public static void apply(double d, double e, double f) {
      Vp = DrawComponent9.getLong();
      double dVal = e / 1080.0;
      double dVal2 = d - 1920.0 * dVal;
      NanoVG.nvgSave(Vp);
      NanoVG.nvgTranslate(Vp, (float)dVal2, 0.0F);
      NanoVG.nvgScale(Vp, (float)dVal, (float)dVal);
      applyAlt(f, -dVal2 / dVal);
      NanoVG.nvgRestore(Vp);
   }

   public static void apply(double d, double e, double f, boolean bl) {
      Vp = DrawComponent9.getLong();
      Vu = 0.0;
      double dVal = e / 1080.0;
      if (!bl) {
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgRect(Vp, 0.0F, 0.0F, (float)d, (float)e);
         NanoVG.nvgFillColor(Vp, NanoVG.nvgRGBAf(0.008F, 0.014F, 0.075F, 1.0F, Vm));
         NanoVG.nvgFill(Vp);
      }

      MenuComponent4.Entry mapEntry = MenuComponent4.compute("G", '+');
      double dVal2 = -0.02;
      double dVal3 = MenuComponent4.computeDouble("G", "KURO", dVal2) + dVal2 + mapEntry.getDouble();
      double[] dValArr = new double[]{0.3, 0.3, 0.0, 9.0, -0.06, 0.6, 0.2, 0.64, 0.45, 6.0, 0.04, 0.42, 0.13, 0.15, 0.78, 4.0, -0.03, 0.3};

      for (byte byteVal = 0; byteVal < dValArr.length; byteVal += 6) {
         double dVal4 = d * dValArr[byteVal] / dVal3;
         double dVal5 = dVal3 * dVal4;
         double dVal6 = d + dVal5 * 1.4;
         double dVal7 = (dValArr[byteVal + 2] * dVal6 + f * dValArr[byteVal + 3] * dVal) % dVal6 - dVal5 * 0.7 + dVal5 / 2.0;
         double dVal8 = e * dValArr[byteVal + 1] + 10.0 * dVal * Math.sin(f * 0.13 + byteVal);
         double dVal9 = computeDoubleAlt(-dVal5 * 0.3, dVal5 * 0.35, dVal7) * (1.0 - computeDoubleAlt(d - dVal5 * 0.35, d + dVal5 * 0.3, dVal7));
         float fVal = (float)(dValArr[byteVal + 5] * dVal9 * (0.8 + 0.2 * Math.sin(f * 0.4 + byteVal * 1.7)));
         if (!(fVal < 0.01)) {
            NanoVG.nvgSave(Vp);
            NanoVG.nvgTranslate(Vp, (float)dVal7, (float)dVal8);
            NanoVG.nvgRotate(Vp, (float)(dValArr[byteVal + 4] + 0.015 * Math.sin(f * 0.09 + byteVal)));
            double dVal10 = -dVal5 / 2.0;
            double dVal11 = 0.7002 * dVal4 / 2.0;
            NanoVG.nvgBeginPath(Vp);

            for (char ch : "KURO".toCharArray()) {
               MenuComponent4.Entry mapEntry2 = MenuComponent4.compute("G", ch);
               MenuComponent4.apply(Vp, mapEntry2, dVal10, dVal11, dVal4);
               dVal10 += (mapEntry2.getDouble() + dVal2) * dVal4;
            }

            MenuComponent4.apply(Vp, mapEntry, dVal10, dVal11, dVal4);
            NanoVG.nvgLineJoin(Vp, 4);
            NanoVG.nvgStrokeWidth(Vp, (float)Math.max(1.5, (2.2 + 5.0 * dValArr[byteVal]) * dVal));
            NanoVG.nvgStrokeColor(Vp, NanoVG.nvgRGBAf(0.667F, 0.745F, 0.863F, fVal, Vm));
            NanoVG.nvgStroke(Vp);
            NanoVG.nvgRestore(Vp);
         }
      }

      if (!bl) {
         double[] dValArr2 = new double[]{
            0.5, 0.88, 0.55, 0.1, 0.3, 0.75, 0.22, 0.3, 0.4, 0.32, 0.2, 0.65, 0.8, 0.25, 0.45, 0.2, 0.45, 0.9, 0.7, 0.7, 0.35, 0.12, 0.55, 0.8
         };

         for (byte byteVal2 = 0; byteVal2 < dValArr2.length; byteVal2 += 6) {
            applyAlt(dValArr2[byteVal2 + 3], dValArr2[byteVal2 + 4], dValArr2[byteVal2 + 5]);
            applyAlt(
               d * (dValArr2[byteVal2] + 0.04 * Math.sin(f * 0.05 + byteVal2)),
               e * (dValArr2[byteVal2 + 1] + 0.04 * Math.cos(f * 0.04 + byteVal2 * 2)),
               0.0,
               Math.max(d, e) * dValArr2[byteVal2 + 2],
               1.0,
               0.2 + 0.05 * Math.sin(f * 0.11 + byteVal2)
            );
         }

         applyAlt(1.0, 1.0, 1.0);

         for (int num = 0; num < 110; num++) {
            double dVal12 = 0.5 + 0.5 * Math.sin(f * (0.4 + 1.2 * computeDoubleNext(num * 6.1)) + num);
            apply(
               d * computeDoubleNext(num * 1.7),
               e * computeDoubleNext(num * 2.9 + 5.0),
               (0.6 + 1.1 * computeDoubleNext(num * 4.3)) * dVal,
               1.0,
               (0.15 + 0.45 * computeDoubleNext(num * 8.1)) * dVal12
            );
         }
      }

      NanoVG.nvgRadialGradient(
         Vp,
         (float)d / 2.0F,
         (float)e / 2.0F,
         (float)(Math.min(d, e) * 0.45),
         (float)(Math.max(d, e) * 0.8),
         NanoVG.nvgRGBAf(0.0F, 0.0F, 0.0F, 0.0F, Vm),
         NanoVG.nvgRGBAf(0.0F, 0.0F, 0.0F, 0.55F, Vn),
         Vo
      );
      NanoVG.nvgBeginPath(Vp);
      NanoVG.nvgRect(Vp, 0.0F, 0.0F, (float)d, (float)e);
      NanoVG.nvgFillPaint(Vp, Vo);
      NanoVG.nvgFill(Vp);
   }

   public static void applyAlt(double d, double e, double f) {
      Vq = (float)d;
      Vr = (float)e;
      Vs = (float)f;
   }

   public static void apply(double d, double e) {
      Vt = Vt + (Math.clamp(d * 2.0 - 1.0, -1.0, 1.0) - Vt) * Math.min(1.0, e * 3.0);
   }

   public static double computeDoubleMain(double d) {
      if (Vu == 0.0) {
         return 0.0;
      }

      double dVal = Math.clamp(d / 756.0, 0.0, 1.0);
      return Vu * dVal * Math.sqrt(dVal);
   }

   public static NVGColor computeNVGColor(double d, double e, NVGColor nVGColor) {
      float fVal = (float)d;
      return NanoVG.nvgRGBAf(
         Math.clamp(Vq * fVal, 0.0F, 1.0F), Math.clamp(Vr * fVal, 0.0F, 1.0F), Math.clamp(Vs * fVal, 0.0F, 1.0F), (float)Math.clamp(e, 0.0, 1.0), nVGColor
      );
   }

   public static void apply(double d, double e, double f, double g, double h, double i) {
      d += computeDoubleMain(e);
      NanoVG.nvgBeginPath(Vp);
      NanoVG.nvgRect(Vp, (float)d, (float)e, (float)f, (float)g);
      NanoVG.nvgFillColor(Vp, computeNVGColor(h, i, Vm));
      NanoVG.nvgFill(Vp);
   }

   public static void apply(double d, double e, double f, double g, double h, double i, double j) {
      if (!(g <= 0.0)) {
         d += computeDoubleMain(e + g);
         NanoVG.nvgLinearGradient(Vp, 0.0F, (float)e, 0.0F, (float)(e + g), computeNVGColor(h, i, Vm), computeNVGColor(h, j, Vn), Vo);
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgRect(Vp, (float)d, (float)e, (float)f, (float)g);
         NanoVG.nvgFillPaint(Vp, Vo);
         NanoVG.nvgFill(Vp);
      }
   }

   public static void applyAlt(double d, double e, double f, double g, double h, double i) {
      d += computeDoubleMain(e);
      NanoVG.nvgRadialGradient(Vp, (float)d, (float)e, (float)f, (float)g, computeNVGColor(h, i, Vm), computeNVGColor(h, 0.0, Vn), Vo);
      NanoVG.nvgBeginPath(Vp);
      NanoVG.nvgCircle(Vp, (float)d, (float)e, (float)g);
      NanoVG.nvgFillPaint(Vp, Vo);
      NanoVG.nvgFill(Vp);
   }

   public static void applyNext(double d, double e, double f, double g, double h, double i, double j) {
      NanoVG.nvgBeginPath(Vp);
      NanoVG.nvgMoveTo(Vp, (float)d, (float)e);
      NanoVG.nvgLineTo(Vp, (float)f, (float)g);
      NanoVG.nvgStrokeWidth(Vp, (float)h);
      NanoVG.nvgStrokeColor(Vp, computeNVGColor(i, j, Vm));
      NanoVG.nvgStroke(Vp);
   }

   public static double computeDoubleNext(double d) {
      double dVal = Math.sin(d * 127.1 + 311.7) * 43758.5453;
      return dVal - Math.floor(dVal);
   }

   public static double computeDoubleAlt(double d, double e, double f) {
      double dVal = Math.max(0.0, Math.min(1.0, (f - d) / (e - d)));
      return dVal * dVal * (3.0 - 2.0 * dVal);
   }

   public static double computeDouble(double d) {
      double dVal = Math.floor(d / 20.0);
      return Math.floor(
            (150.0 + 120.0 * Math.sin(dVal * 0.046 + 1.3) + 70.0 * Math.sin(dVal * 0.117 + 4.0) + 36.0 * computeDoubleNext(dVal * 0.7 + 3.0)) / 20.0
         )
         * 20.0;
   }

   public static double computeDoubleSub(double d) {
      double dVal = Math.floor(d / 16.0);
      return Math.floor((60.0 + 52.0 * Math.sin(dVal * 0.061 + 2.2) + 30.0 * Math.sin(dVal * 0.153 + 0.6) + 14.0 * computeDoubleNext(dVal * 1.3 + 9.0)) / 16.0)
         * 16.0;
   }

   public static double computeDoubleAlt(double d) {
      double dVal = Math.floor(d / 28.0);
      return Math.floor((40.0 + 230.0 * computeDoubleAlt(900.0, 1920.0, d) + 26.0 * Math.sin(dVal * 0.31) + 20.0 * computeDoubleNext(dVal * 2.1 + 5.0)) / 28.0)
         * 28.0;
   }

   public static void apply(double d, double e, double f, double g) {
      applyAlt(0.2, 0.14, 0.1);
      apply(d - f * 0.09, e - f * 0.3, f * 0.18, f * 0.3, 0.5, 1.0);

      for (int num = 0; num < 6; num++) {
         double dVal = f * (0.78 - 0.115 * num);
         double dVal2 = e - f * 0.3 - (num + 1) * f * 0.19;
         applyAlt(0.05, 0.16, 0.15);
         apply(d - dVal / 2.0, dVal2, dVal, f * 0.2, 0.55 + 0.5 * g, 1.0);
         applyAlt(0.8, 0.9, 1.0);
         apply(d - dVal / 2.0, dVal2, dVal, f * 0.055, 0.55 + 0.4 * g, 1.0);
      }
   }

   public static void apply(double d, double e, boolean bl, double f) {
      for (int num = 0; num < 3; num++) {
         for (double dVal = e - 6.0; dVal <= 1926.0; dVal += 6.0) {
            double dVal2 = dVal * 0.001;
            double dVal3 = Math.floor(dVal / 6.0);
            double dVal4 = 330 + num * 72
               + 60.0 * Math.sin(dVal2 * 2.6 + d * 0.09 + num * 2.1)
               + 30.0 * Math.sin(dVal2 * 6.1 - d * 0.14 + num * 4)
               + 12.0 * Math.sin(dVal2 * 14.0 + d * 0.2 + num);
            double dVal5 = computeDoubleAlt(-0.25, 0.55, Math.sin(dVal2 * (1.7 + num * 0.8) + d * 0.045 + num * 1.7));
            double dVal6 = (0.3 + 0.7 * (0.5 + 0.5 * Math.sin(dVal3 * 1.31 + d * 1.1 + num))) * (0.5 + 0.5 * computeDoubleNext(dVal3 * 0.37 + num * 9));
            double dVal7 = (150.0 + 140.0 * (0.5 + 0.5 * Math.sin(dVal3 * 0.23 + d * 0.3 + num * 3))) * (0.6 + 0.4 * computeDoubleNext(dVal3 * 0.91 + num));
            double dVal8 = f * dVal5 * dVal6 * (0.62 - 0.12 * num);
            if (dVal8 > 0.01) {
               applyAlt(0.74 + 0.06 * num, 0.86, 1.0 - 0.04 * num);
               if (bl) {
                  apply(dVal, 800.0 + (800.0 - dVal4) * 0.4, 6.3, dVal7 * 0.4, 1.0, dVal8, 0.0);
               } else {
                  apply(dVal, dVal4 - dVal7, 6.3, dVal7, 1.0, 0.0, dVal8);
                  apply(dVal, dVal4, 6.3, 16.0, 1.0, dVal8, 0.0);
               }
            }
         }
      }
   }

   public static void applyAlt(double d, double e) {
      applyAlt(0.015, 0.025, 0.06);
      apply(e, 0.0, 1920.0 - e, 1080.0, 1.0, 1.0);
      applyAlt(0.1, 0.2, 0.34);
      apply(e, 380.0, 1920.0 - e, 420.0, 1.0, 0.0, 0.55);
      applyAlt(1.0, 1.0, 1.0);

      for (int num = 0; num < 210; num++) {
         double dVal = e + (1920.0 - e) * computeDoubleNext(num * 1.7);
         double dVal2 = 760.0 * computeDoubleNext(num * 2.9 + 5.0);
         double dVal3 = computeDoubleNext(num * 4.3 + 1.0);
         double dVal4 = (0.25 + 0.75 * computeDoubleNext(num * 3.1)) * (0.62 + 0.38 * Math.sin(d * (0.6 + 2.2 * computeDoubleNext(num * 6.1)) + num));
         apply(dVal, dVal2, 1.4 + 2.2 * dVal3 * dVal3, 1.4 + 2.2 * dVal3 * dVal3, 1.0, dVal4);
      }

      double dVal5 = d % 11.0 / 1.2;
      if (dVal5 < 1.0) {
         double dVal6 = 520.0 + dVal5 * 480.0;
         double dVal7 = 70.0 + dVal5 * 170.0;
         applyNext(dVal6 - 140.0 * (1.0 - dVal5 * 0.4), dVal7 - 50.0 * (1.0 - dVal5 * 0.4), dVal6, dVal7, 2.0, 1.0, (1.0 - dVal5) * 0.9);
      }

      double dVal8 = 1560.0;
      double dVal9 = 150.0;
      double dVal10 = 0.9 + 0.1 * Math.sin(d * 0.5);
      applyAlt(0.8, 0.88, 1.0);
      applyAlt(dVal8 + 36.0, dVal9 + 36.0, 20.0, 240.0, 1.0, 0.16 * dVal10);
      applyAlt(dVal8 + 36.0, dVal9 + 36.0, 30.0, 90.0, 1.0, 0.3 * dVal10);
      apply(dVal8, dVal9, 72.0, 72.0, 0.94, 1.0);
      applyAlt(0.6, 0.68, 0.82);
      apply(dVal8 + 12.0, dVal9 + 12.0, 18.0, 18.0, 1.0, 0.55);
      apply(dVal8 + 42.0, dVal9 + 30.0, 12.0, 12.0, 1.0, 0.5);
      apply(dVal8 + 24.0, dVal9 + 48.0, 12.0, 6.0, 1.0, 0.45);
      apply(d, e, false, 1.0);

      for (double dVal11 = Math.floor(e / 20.0) * 20.0; dVal11 < 1920.0; dVal11 += 20.0) {
         double dVal12 = computeDouble(dVal11);
         applyAlt(0.07, 0.1, 0.19);
         apply(dVal11, 800.0 - dVal12, 20.5, dVal12, 1.0, 1.0);
         if (dVal12 > 190.0) {
            applyAlt(0.62, 0.72, 0.92);
            apply(dVal11, 800.0 - dVal12, 20.5, 20.0 + 20.0 * Math.floor(computeDoubleNext(dVal11 * 0.13) * 2.0), 0.5, 1.0);
         }
      }

      for (double dVal13 = Math.floor(e / 16.0) * 16.0; dVal13 < 1920.0; dVal13 += 16.0) {
         double dVal14 = computeDoubleSub(dVal13);
         applyAlt(0.035, 0.06, 0.11);
         apply(dVal13, 800.0 - dVal14, 16.5, dVal14, 1.0, 1.0);
         applyAlt(0.42, 0.52, 0.72);
         apply(dVal13, 800.0 - dVal14, 16.5, 5.0, 0.5, 1.0);
      }

      for (int num2 = 0; num2 < 26; num2++) {
         double dVal15 = e + (1920.0 - e) * computeDoubleNext(num2 * 3.7 + 2.0);
         apply(dVal15, 800.0 - computeDoubleSub(dVal15) + 2.0, 34.0 + 26.0 * computeDoubleNext(num2 * 5.1), 0.0);
      }

      double dVal16 = 1130.0;
      double dVal17 = 800.0 - computeDoubleSub(dVal16);
      double dVal18 = 0.75 + 0.25 * Math.sin(d * 1.6);
      applyAlt(0.55, 0.95, 1.0);
      apply(dVal16 - 9.0, 0.0, 18.0, dVal17 - 30.0, 1.0, 0.1 * dVal18, 0.75 * dVal18);
      apply(dVal16 - 3.0, 0.0, 6.0, dVal17 - 30.0, 1.0, 0.3 * dVal18, 1.0);
      applyAlt(dVal16, dVal17 - 34.0, 0.0, 90.0, 1.0, 0.35 * dVal18);
      applyAlt(0.3, 0.36, 0.46);
      apply(dVal16 - 36.0, dVal17 - 12.0, 72.0, 12.0, 1.0, 1.0);
      apply(dVal16 - 24.0, dVal17 - 24.0, 48.0, 12.0, 1.0, 1.0);
      applyAlt(0.6, 0.95, 1.0);
      apply(dVal16 - 10.0, dVal17 - 36.0, 20.0, 12.0, 1.0, 1.0);
      applyAlt(0.012, 0.03, 0.065);
      apply(e, 800.0, 1920.0 - e, 280.0, 1.0, 1.0);
      apply(d, e, true, 0.38);
      applyAlt(0.8, 0.88, 1.0);

      for (int num3 = 0; num3 < 16; num3++) {
         double dVal19 = 10.0 * Math.sin(d * 1.3 + num3 * 1.9);
         apply(dVal8 + 10.0 + dVal19 * (0.3 + num3 * 0.06), 812 + num3 * 13, 52.0 - num3 * 1.5, 4.0, 1.0, 0.3 * (1.0 - num3 / 17.0));
      }

      applyAlt(0.55, 0.95, 1.0);

      for (int num4 = 0; num4 < 12; num4++) {
         apply(dVal16 - 5.0 + 5.0 * Math.sin(d * 1.5 + num4 * 2.3), 806 + num4 * 11, 10.0, 4.0, 1.0, 0.34 * dVal18 * (1.0 - num4 / 12.0));
      }

      applyAlt(0.55, 0.7, 0.95);

      for (int num5 = 0; num5 < 46; num5++) {
         double dVal20 = 806.0 + 270.0 * computeDoubleNext(num5 * 2.3);
         double dVal21 = 30.0 + 90.0 * computeDoubleNext(num5 * 4.1);
         double dVal22 = (computeDoubleNext(num5 * 6.7) + d * 0.07 * (0.5 + computeDoubleNext(num5))) % 1.0;
         apply(e + (1920.0 - e) * computeDoubleNext(num5 * 8.9) + 40.0 * dVal22, dVal20, dVal21, 2.0, 1.0, 0.16 * Math.sin(dVal22 * 3.14159));
      }

      for (double dVal23 = Math.floor(e / 28.0) * 28.0; dVal23 < 1920.0; dVal23 += 28.0) {
         double dVal24 = computeDoubleAlt(dVal23);
         applyAlt(0.045, 0.055, 0.085);
         apply(dVal23, 1080.0 - dVal24, 28.5, dVal24, 1.0, 1.0);
         applyAlt(0.8, 0.88, 1.0);
         apply(dVal23, 1080.0 - dVal24, 28.5, 9.0, 0.78, 1.0);
         applyAlt(0.03, 0.04, 0.065);
         apply(dVal23, 1080.0 - dVal24 + 9.0 + 28.0 * Math.floor(1.0 + 2.0 * computeDoubleNext(dVal23 * 0.31)), 28.5, 28.0, 1.0, 0.7);
      }

      double dVal25 = 1330.0;
      double dVal26 = 1080.0 - computeDoubleAlt(dVal25);
      double dVal27 = 0.8 + 0.2 * Math.sin(d * 9.1) * Math.sin(d * 3.7 + 1.0);
      applyAlt(1.0, 0.55, 0.18);
      applyAlt(dVal25, dVal26 - 10.0, 0.0, 300.0, 1.0, 0.2 * dVal27);
      applyAlt(dVal25, dVal26 - 14.0, 0.0, 70.0, 1.0, 0.55 * dVal27);

      for (int num6 = 0; num6 < 6; num6++) {
         double dVal28 = new double[]{1220.0, 1450.0, 1560.0, 1680.0, 1790.0, 1880.0}[num6];
         apply(
            dVal28,
            1080.0 - computeDoubleAlt(dVal28) + 4.0,
            new double[]{150.0, 210.0, 170.0, 250.0, 190.0, 230.0}[num6],
            computeDoubleAlt(420.0, 60.0, Math.abs(dVal28 - dVal25)) * 0.5 * dVal27
         );
      }

      applyAlt(0.16, 0.11, 0.08);
      apply(dVal25 - 26.0, dVal26 - 10.0, 52.0, 10.0, 1.0, 1.0);
      apply(dVal25 - 12.0, dVal26 - 18.0, 24.0, 10.0, 1.0, 1.0);

      for (int num7 = 0; num7 < 5; num7++) {
         double dVal29 = 18.0 + 30.0 * computeDoubleNext(Math.floor(d * 9.0) + num7 * 3.3);
         applyAlt(1.0, 0.45 + 0.4 * computeDoubleNext(num7 + Math.floor(d * 9.0)), 0.12);
         apply(dVal25 - 20.0 + num7 * 8, dVal26 - 12.0 - dVal29, 8.0, dVal29, 1.0, 0.95);
      }

      applyAlt(1.0, 0.7, 0.3);

      for (int num8 = 0; num8 < 18; num8++) {
         double dVal30 = (computeDoubleNext(num8 * 4.9) + d * 0.33 * (0.6 + computeDoubleNext(num8 * 2))) % 1.0;
         apply(
            dVal25 + (computeDoubleNext(num8 * 8.1) - 0.5) * 50.0 + 26.0 * Math.sin(d + num8 * 2) * dVal30,
            dVal26 - 30.0 - 230.0 * dVal30,
            4.0,
            4.0,
            1.0,
            1.0 - dVal30
         );
      }

      applyAlt(0.9, 0.95, 1.0);

      for (int num9 = 0; num9 < 130; num9++) {
         double dVal31 = 0.4 + 0.6 * computeDoubleNext(num9 * 3.3);
         double dVal32 = (computeDoubleNext(num9 * 5.9) + d * 0.045 * (0.6 + dVal31)) % 1.0;
         apply(
            e + ((1920.0 - e) * computeDoubleNext(num9 * 7.7) + 50.0 * Math.sin(d * 0.4 + num9) + d * 14.0 * dVal31) % (1920.0 - e),
            -10.0 + 1100.0 * dVal32,
            2.0 + 3.0 * dVal31,
            2.0 + 3.0 * dVal31,
            1.0,
            0.25 + 0.5 * dVal31
         );
      }
   }

   public static void apply(int i, int j, double d, double e, double f, double g, double h, double k, double l) {
      Vp = DrawComponent9.getLong();
      NanoVG.nvgSave(Vp);
      NanoVG.nvgTranslate(Vp, (float)(d - f * 0.012), (float)(e - g * 0.012));
      NanoVG.nvgScale(Vp, (float)(f * 1.024 / 1344.0), (float)(g * 1.024 / 756.0));
      Vu = -11.0 * Vt + 2.5 * Math.sin(l * 0.23);
      byte byteVal = 54;

      for (int num = 0; num < byteVal; num++) {
         double dVal = 756.0 * num / byteVal;
         double dVal2 = 756.0 / byteVal;
         NanoVG.nvgImagePattern(Vp, (float)computeDoubleMain(dVal + dVal2 / 2.0), 0.0F, 1344.0F, 756.0F, 0.0F, i, 1.0F, Vo);
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgRect(Vp, -20.0F, (float)dVal, 1384.0F, (float)(dVal2 + 0.6));
         NanoVG.nvgFillPaint(Vp, Vo);
         NanoVG.nvgFill(Vp);
      }

      apply(i, 694.0, 313.0, 66.0, 34.0, 2.5 * Math.sin(l * 0.7), 3.5 * Math.sin(l * 1.3));
      apply(i, 505.0, 275.0, 62.0, 48.0, 1.5 * Math.sin(l * 0.5 + 1.0), 2.6 * Math.sin(l * 0.8));
      double dVal3 = 0.0;
      double dVal4 = 1.0;
      double dVal5 = 0.0;
      boolean flag = true;
      if (j > 0) {
         double dVal6 = l % 24.0;
         flag = dVal6 < 15.0;
         dVal5 = 1.0;
         dVal3 = -2.9E-4 + 7.6E-4 * dVal6 / 15.0;
         dVal4 = computeDoubleNext(516.0, dVal3);
         if (flag) {
            float fVal = (float)(272.0 + computeDoubleMain(605.0));
            NanoVG.nvgSave(Vp);
            NanoVG.nvgScissor(Vp, fVal, 250.0F, (float)(915.0 + computeDoubleMain(440.0)) - fVal, 510.0F);
            byte byteVal2 = 64;
            double dVal7 = 440.0;
            double dVal8 = computeDoubleMain(dVal7, dVal3);

            for (int num2 = 0; num2 < byteVal2; num2++) {
               double dVal9 = dVal7;
               double dVal10 = dVal8;
               dVal7 = 440.0 + 500.0 * (num2 + 1.0) / byteVal2;
               dVal8 = computeDoubleMain(dVal7, dVal3);
               double dVal11 = (dVal9 + dVal7) / 2.0;
               double dVal12 = computeDoubleMain(dVal11, dVal3);
               double dVal13 = computeDoubleNext(dVal11, dVal3);
               if (!Double.isNaN(dVal10) && !Double.isNaN(dVal8)) {
                  float fVal2 = (float)Math.clamp((dVal12 - fVal) / 48.0, 0.0, 1.0);
                  if (!(dVal8 < fVal) && !(dVal10 > 940.0)) {
                     NanoVG.nvgImagePattern(
                        Vp,
                        (float)(dVal12 - (dVal11 - 440.0) * dVal13),
                        (float)computeDoubleNext(dVal11, 380.0, dVal3),
                        (float)(500.0 * dVal13),
                        (float)(200.0 * dVal13),
                        0.0F,
                        j,
                        fVal2,
                        Vo
                     );
                     NanoVG.nvgBeginPath(Vp);
                     NanoVG.nvgRect(Vp, (float)dVal10 - 0.4F, 250.0F, (float)(dVal8 - dVal10) + 0.8F, 510.0F);
                     NanoVG.nvgFillPaint(Vp, Vo);
                     NanoVG.nvgFill(Vp);
                  }
               }
            }

            NanoVG.nvgRestore(Vp);
         }
      }

      boolean flag2 = flag && computeDoubleMain(516.0, dVal3) < 900.0 && computeDoubleMain(516.0, dVal3) > 293.0;
      applyAlt(1.0, 0.92, 0.6);

      for (int num3 = 0; num3 < 10; num3++) {
         double dVal14 = (l * 0.5 + computeDoubleNext(num3 * 3.7)) % 1.0;
         applyAlt(
            650.0 - 46.0 * dVal14 + 2.5 * Math.sin(l * 0.7),
            322.0 + 10.0 * dVal14 + 6.0 * (computeDoubleNext(num3 * 9.1) - 0.5) + 3.5 * Math.sin(l * 1.3),
            0.0,
            4.0,
            1.0,
            0.8 * (1.0 - dVal14) * (0.5 + 0.5 * Math.sin(l * 9.0 + num3 * 2))
         );
      }

      applyAlt(0.9, 0.9, 0.93);
      double[] dValArr = new double[]{430.0, 348.0, 720.0, 376.0, 799.0, 352.0, 882.0, 342.0, 1074.0, 388.0, 1252.0, 242.0, 1261.0, 366.0};

      for (byte byteVal3 = 0; byteVal3 < dValArr.length; byteVal3 += 2) {
         for (int num4 = 0; num4 < 6; num4++) {
            double dVal15 = (l * (0.13 + 0.04 * computeDoubleNext(byteVal3)) + num4 / 6.0 + computeDoubleNext(byteVal3 * 1.3)) % 1.0;
            applyAlt(
               dValArr[byteVal3] + 22.0 * dVal15 * dVal15 + 5.0 * Math.sin(l * 0.8 + num4 * 2 + byteVal3) * dVal15,
               dValArr[byteVal3 + 1] - 50.0 * dVal15,
               0.0,
               4.0 + 15.0 * dVal15,
               1.0,
               0.26 * (1.0 - dVal15) * Math.min(1.0, dVal15 * 6.0)
            );
         }
      }

      applyAlt(0.85, 0.9, 1.0);
      applyAlt(232.0, 92.0, 10.0, 80.0, 1.0, 0.1 + 0.06 * Math.sin(l * 0.6));

      for (int num5 = 0; num5 < 2; num5++) {
         for (int num6 = 0; num6 < 120; num6++) {
            double dVal16 = 290.0 + num6 * 6.4;
            double dVal17 = 190.0 + 70.0 * Math.sin(dVal16 * 0.0105 + 1.0 + num5 * 2.4) + num5 * 30;
            double dVal18 = computeDoubleAlt(-0.2, 0.6, Math.sin(dVal16 * 0.006 + l * 0.12 + num5 * 1.9));
            double dVal19 = 0.13
               * dVal18
               * (0.3 + 0.7 * (0.5 + 0.5 * Math.sin(num6 * 1.31 + l * 1.2 + num5)))
               * (0.5 + 0.5 * computeDoubleNext(num6 * 0.37 + num5 * 9));
            if (!(dVal19 < 0.008)) {
               applyAlt(num5 == 0 ? 0.72 : 0.62, num5 == 0 ? 0.66 : 0.95, num5 == 0 ? 1.0 : 0.88);
               apply(dVal16, dVal17 - 130.0, 6.6, 130.0, 1.0, 0.0, dVal19);
            }
         }
      }

      applyAlt(1.0, 1.0, 1.0);

      for (int num7 = 0; num7 < 46; num7++) {
         double dVal20 = 0.5 + 0.5 * Math.sin(l * (1.0 + 2.0 * computeDoubleNext(num7 * 6.1)) + num7);
         apply(1344.0 * computeDoubleNext(num7 * 1.7), 250.0 * computeDoubleNext(num7 * 2.9 + 5.0), 2.2, 2.2, 1.0, 0.75 * dVal20 * dVal20);
      }

      if (flag2) {
         double dVal21 = computeDoubleMain(531.0, dVal3) - computeDoubleMain(computeDoubleNext(531.0, 446.0, dVal3));
         double dVal22 = computeDoubleNext(531.0, 446.0, dVal3);
         applyAlt(0.93, 0.9, 0.86);

         for (int num8 = 0; num8 < 12; num8++) {
            double dVal23 = (l * 0.2 + num8 / 12.0) % 1.0;
            double dVal24 = 0.6 + 0.4 * Math.sin(num8 * 2.4);
            double dVal25 = 60.0 * dVal23 * dVal5;
            applyAlt(
               dVal21 + (dVal25 + (dVal5 == 0.0 ? 30 : 60) * dVal23 + 7.0 * Math.sin(l * 0.9 + num8 * 2)) * dVal4,
               dVal22 - (92.0 * dVal23 + dVal25 * 0.25) * dVal4,
               0.0,
               (8.0 + 38.0 * dVal23) * dVal24 * dVal4,
               1.0,
               0.42 * (1.0 - dVal23) * Math.min(1.0, dVal23 * 7.0)
            );
         }

         for (int num9 = 0; num9 < 5; num9++) {
            double dVal26 = (l * 0.5 + num9 / 5.0) % 1.0;
            applyAlt(
               computeDoubleMain(512.0, dVal3) - computeDoubleMain(dVal22) - 46.0 * dVal26 * dVal4,
               computeDoubleNext(512.0, 538.0, dVal3) - 8.0 * dVal26 * dVal4,
               0.0,
               (6.0 + 16.0 * dVal26) * dVal4,
               1.0,
               0.22 * (1.0 - dVal26)
            );
         }

         double dVal27 = 0.8 + 0.2 * Math.sin(l * 8.3) * Math.sin(l * 3.1 + 1.0);
         applyAlt(1.0, 0.88, 0.55);
         applyAlt(computeDoubleMain(516.0, dVal3) - computeDoubleMain(dVal22), computeDoubleNext(516.0, 492.0, dVal3), 0.0, 46.0 * dVal4, 1.0, 0.3 * dVal27);
      }

      for (int num10 = 0; num10 < 34; num10++) {
         double dVal28 = computeDoubleNext(num10 * 3.3);
         double dVal29 = 1177.0 + (computeDoubleNext(num10 * 7.1) - 0.5) * 150.0 * dVal28;
         double dVal30 = 322.0 + 200.0 * dVal28;
         double dVal31 = 0.5 + 0.5 * Math.sin(l * (1.5 + 2.0 * computeDoubleNext(num10 * 2.3)) + num10 * 1.9);
         int num11 = num10 % 4;
         applyAlt(num11 == 2 ? 0.4 : 1.0, num11 == 0 ? 0.25 : (num11 == 3 ? 0.55 : 0.9), num11 == 3 ? 1.0 : (num11 == 2 ? 0.4 : 0.3));
         applyAlt(dVal29, dVal30, 1.5, 8.0, 1.0, 0.85 * dVal31);
      }

      applyAlt(1.0, 0.9, 0.4);
      applyAlt(1177.0, 300.0, 2.0, 30.0, 1.0, 0.4 + 0.25 * Math.sin(l * 2.1));
      applyAlt(1.0, 0.95, 0.8);
      applyAlt(851.0, 303.0, 0.0, 26.0 + 14.0 * Math.sin(l * 1.4), 1.0, 0.28 + 0.22 * Math.sin(l * 1.4));
      applyAlt(1.0, 0.78, 0.4);

      for (int num12 = 0; num12 < 30; num12++) {
         applyAlt(
            690.0 + 640.0 * computeDoubleNext(num12 * 4.7),
            345.0 + 175.0 * computeDoubleNext(num12 * 9.3),
            0.0,
            16.0,
            1.0,
            0.1 * (0.5 + 0.5 * Math.sin(l * (2.0 + 3.0 * computeDoubleNext(num12)) + num12 * 2.7))
         );
      }

      applyAlt(1.0, 0.8, 0.42);
      double[] dValArr2 = new double[]{
         435.0, 497.0, 22.0, 345.0, 572.0, 16.0, 562.0, 578.0, 14.0, 655.0, 548.0, 14.0, 790.0, 505.0, 13.0, 880.0, 482.0, 12.0, 500.0, 290.0, 14.0
      };

      for (byte byteVal4 = 0; byteVal4 < dValArr2.length; byteVal4 += 3) {
         applyAlt(
            dValArr2[byteVal4],
            dValArr2[byteVal4 + 1],
            0.0,
            dValArr2[byteVal4 + 2] * (1.0 + 0.12 * Math.sin(l * 9.1 + byteVal4)),
            1.0,
            0.3 + 0.14 * Math.sin(l * 6.3 + byteVal4 * 1.7) * Math.sin(l * 2.9 + byteVal4)
         );
      }

      for (int num13 = 0; num13 < 26; num13++) {
         double dVal32 = 540.0 + 360.0 * num13 / 25.0;
         double dVal33 = 562.0 - 0.25 * (dVal32 - 540.0) + 4.0 * Math.sin(num13 * 1.26);
         int num14 = num13 % 3;
         applyAlt(num14 == 1 ? 0.4 : 1.0, num14 == 0 ? 0.3 : 0.85, num14 == 2 ? 0.35 : 0.3);
         applyAlt(dVal32, dVal33, 0.0, 6.0, 1.0, 0.75 * computeDoubleAlt(0.2, 1.0, Math.sin(l * 2.2 - num13 * 0.9)));
      }

      applyAlt(1.0, 0.55, 0.15);
      applyAlt(745.0, 650.0, 0.0, 20.0, 1.0, 0.3 + 0.2 * Math.sin(l * 7.7) * Math.sin(l * 3.3));
      applyAlt(815.0, 662.0, 0.0, 20.0, 1.0, 0.3 + 0.2 * Math.sin(l * 6.9 + 2.0) * Math.sin(l * 2.7));
      applyAlt(1.0, 0.92, 0.65);
      double[] dValArr3 = new double[]{1050.0, 690.0, 1095.0, 665.0, 1145.0, 660.0, 1195.0, 662.0};

      for (byte byteVal5 = 0; byteVal5 < dValArr3.length; byteVal5 += 2) {
         applyAlt(dValArr3[byteVal5], dValArr3[byteVal5 + 1], 0.0, 16.0, 1.0, 0.22 + 0.18 * Math.sin(l * 1.8 + byteVal5 * 1.4));
      }

      applyAlt(1.0, 0.86, 0.55);
      applyAlt(1005.0, 205.0, 0.0, 22.0, 1.0, 0.22 + 0.08 * Math.sin(l * 0.9));
      applyAlt(1.0, 0.84, 0.5);
      double[] dValArr4 = new double[]{
         995.0,
         289.0,
         14.0,
         1048.0,
         296.0,
         12.0,
         988.0,
         306.0,
         16.0,
         961.0,
         501.0,
         20.0,
         1028.0,
         517.0,
         20.0,
         905.0,
         488.0,
         14.0,
         484.0,
         312.0,
         10.0,
         558.0,
         286.0,
         8.0,
         1230.0,
         262.0,
         14.0
      };

      for (byte byteVal6 = 0; byteVal6 < dValArr4.length; byteVal6 += 3) {
         applyAlt(dValArr4[byteVal6], dValArr4[byteVal6 + 1], 0.0, dValArr4[byteVal6 + 2], 1.0, 0.2 + 0.1 * Math.sin(l * (1.1 + 0.5 * computeDoubleNext(byteVal6)) + byteVal6 * 2.1));
      }

      applyAlt(1.0, 1.0, 0.9);

      for (int num15 = 0; num15 < 12; num15++) {
         double dVal34 = Math.max(0.0, Math.sin(l * (1.3 + computeDoubleNext(num15 * 2.1)) + num15 * 2.9));
         applyAlt(1100.0 + 150.0 * computeDoubleNext(num15 * 5.3), 536.0 + 24.0 * computeDoubleNext(num15 * 8.7), 0.0, 5.0, 1.0, 0.7 * dVal34 * dVal34 * dVal34);
      }

      applyAlt(0.95, 0.97, 1.0);
      double[] dValArr5 = new double[]{101.0, 80.0, 1203.0, 60.0, 1290.0, 110.0, 255.0, 250.0, 870.0, 262.0};

      for (byte byteVal7 = 0; byteVal7 < dValArr5.length; byteVal7 += 2) {
         for (int num16 = 0; num16 < 5; num16++) {
            double dVal35 = (l * 0.11 + num16 / 5.0 + computeDoubleNext(byteVal7 * 2.7)) % 1.0;
            applyAlt(
               dValArr5[byteVal7] + 70.0 * dVal35,
               dValArr5[byteVal7 + 1] - 6.0 * dVal35 + 3.0 * Math.sin(l + num16),
               0.0,
               8.0 + 22.0 * dVal35,
               1.0,
               0.16 * (1.0 - dVal35) * Math.min(1.0, dVal35 * 5.0)
            );
         }
      }

      double dVal36 = l % 9.0 / 0.8;
      if (dVal36 < 1.0) {
         double dVal37 = 300.0 + 600.0 * computeDoubleNext(Math.floor(l / 9.0) * 3.1);
         double dVal38 = 30.0 + 90.0 * computeDoubleNext(Math.floor(l / 9.0) * 7.7);
         applyAlt(1.0, 1.0, 1.0);

         for (int num17 = 0; num17 < 12; num17++) {
            applyAlt(
               dVal37 + (dVal36 * 170.0 - num17 * 5),
               dVal38 + (dVal36 * 60.0 - num17 * 1.8),
               0.0,
               5.0 - num17 * 0.3,
               1.0,
               0.8 * (1.0 - dVal36) * (1.0 - num17 / 12.0)
            );
         }
      }

      applyAlt(0.82, 0.88, 1.0);

      for (int num18 = 0; num18 < 7; num18++) {
         double dVal39 = (l * 0.012 * (0.6 + computeDoubleNext(num18 * 3.9)) + computeDoubleNext(num18 * 6.3)) % 1.0;
         applyAlt(
            520.0 + 520.0 * dVal39,
            575.0 + 60.0 * computeDoubleNext(num18 * 4.4),
            0.0,
            70.0 + 40.0 * computeDoubleNext(num18 * 1.9),
            1.0,
            0.07 * Math.sin(dVal39 * Math.PI)
         );
      }

      applyAlt(0.9, 0.96, 1.0);

      for (int num19 = 0; num19 < 14; num19++) {
         double dVal40 = (computeDoubleNext(num19 * 5.1) + l * (0.5 + 0.4 * computeDoubleNext(num19))) % 1.0;
         apply(1094.0 + 24.0 * computeDoubleNext(num19 * 9.7), 318.0 + 100.0 * dVal40, 2.0, 12.0, 1.0, 0.5 * (1.0 - dVal40));
      }

      for (int num20 = 0; num20 < 26; num20++) {
         double dVal41 = Math.sin((computeDoubleNext(num20 * 6.7) + l * 0.25 * (0.5 + computeDoubleNext(num20))) % 1.0 * Math.PI);
         apply(
            590.0 + 420.0 * computeDoubleNext(num20 * 8.9),
            562.0 + 80.0 * computeDoubleNext(num20 * 2.3),
            10.0 + 14.0 * computeDoubleNext(num20 * 4.1),
            1.6,
            1.0,
            0.3 * dVal41
         );
      }

      NanoVG.nvgRestore(Vp);
      Vu = 0.0;
      applyAlt(1.0, 1.0, 1.0);
      double dVal42 = k / 1080.0;

      for (int num21 = 0; num21 < 150; num21++) {
         double dVal43 = 0.35 + 0.65 * computeDoubleNext(num21 * 3.3);
         double dVal44 = (computeDoubleNext(num21 * 5.9) + l * 0.05 * (0.6 + dVal43)) % 1.0;
         double dVal45 = (h * computeDoubleNext(num21 * 7.7) + (40.0 * Math.sin(l * 0.5 + num21) + l * 16.0 * dVal43) * dVal42) % h;
         apply(dVal45, -10.0 + (k + 20.0) * dVal44, (1.2 + 2.6 * dVal43) * dVal42, 1.0, 0.3 + 0.55 * dVal43);
      }
   }

   public static double computeDoubleAlt(double d, double e) {
      return 300.0 - 0.97 * d + 19.0 * e;
   }

   public static double computeDouble(double d, double e, double f) {
      return 604.0 + 0.244 * d + 9.5 * f - e;
   }

   public static void apply(double d) {
      NanoVG.nvgMoveTo(Vp, (float)(computeDoubleAlt(0.0, -0.9) + d), (float)computeDouble(0.0, 0.0, -0.9));

      for (int num = 0; num <= 20; num++) {
         double dVal = -0.9 + 1.8 * num / 20.0;
         NanoVG.nvgLineTo(Vp, (float)(computeDoubleAlt(0.0, dVal) + d), (float)computeDouble(0.0, 125.0 * (0.52 + 0.3 * Math.sin(Math.PI * num / 20.0)), dVal));
      }

      NanoVG.nvgLineTo(Vp, (float)(computeDoubleAlt(0.0, 0.9) + d), (float)computeDouble(0.0, 0.0, 0.9));
      NanoVG.nvgClosePath(Vp);
   }

   public static double computeDouble(double d, double e) {
      double dVal = 1.0 / ((692.0 - d) / 0.97 + 1200.0) - e;
      return dVal < 5.263157894736842E-4 ? Double.NaN : 1.0 / dVal - 1200.0;
   }

   public static double computeDoubleNext(double d, double e) {
      return (computeDouble(d, e) + 1200.0) / ((692.0 - d) / 0.97 + 1200.0);
   }

   public static double computeDoubleMain(double d, double e) {
      double dVal = computeDouble(d, e);
      return 692.0 - 0.97 * dVal + computeDoubleMain(502.0 + 0.244 * dVal);
   }

   public static double computeDoubleNext(double d, double e, double f) {
      double dVal = 502.0 + 0.244 * (692.0 - d) / 0.97;
      return 502.0 + 0.244 * computeDouble(d, f) + (e - dVal) * computeDoubleNext(d, f);
   }

   public static void apply(int i, double d, double e, double f, double g, double h, double j) {
      byte byteVal = 5;

      for (int num = 1; num <= byteVal; num++) {
         double dVal = (double)num / byteVal;
         double dVal2 = 1.0 - 0.13 * (num - 1);
         NanoVG.nvgImagePattern(Vp, (float)(h * dVal + computeDoubleMain(e)), (float)(j * dVal), 1344.0F, 756.0F, 0.0F, i, 1.0F, Vo);
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgEllipse(Vp, (float)(d + computeDoubleMain(e)), (float)e, (float)(f * dVal2), (float)(g * dVal2));
         NanoVG.nvgFillPaint(Vp, Vo);
         NanoVG.nvgFill(Vp);
      }
   }

   public static void apply(double d, double e, double f, double g, double h) {
      NanoVG.nvgBeginPath(Vp);
      NanoVG.nvgCircle(Vp, (float)d, (float)e, (float)f);
      NanoVG.nvgFillColor(Vp, computeNVGColor(g, h, Vm));
      NanoVG.nvgFill(Vp);
   }

   public static void applyAlt(double d, double e, double f, double g, double h, double i, double j) {
      Vp = DrawComponent9.getLong();
      double dVal = f * 0.013 + e * 0.0041;
      applyAlt(0.62, 0.7, 0.8);
      int num = (int)Math.max(2.0, f / (70.0 * i));

      for (int num2 = 0; num2 < num; num2++) {
         NanoVG.nvgRadialGradient(
            Vp,
            (float)(d + f * (num2 + 0.2 + 0.6 * computeDoubleNext(dVal + num2 * 3.1)) / num),
            (float)(e + g * (0.25 + 0.5 * computeDoubleNext(dVal + num2 * 5.3))),
            0.0F,
            (float)(g * (0.7 + 0.5 * computeDoubleNext(dVal + num2 * 1.9))),
            computeNVGColor(1.0, 0.07 + 0.04 * j, Vm),
            computeNVGColor(1.0, 0.0, Vn),
            Vo
         );
         applyAlt(d, e, f, g, h);
      }

      applyAlt(0.8, 0.91, 1.0);
      double dVal2 = Math.min(g * 0.3, 9.0 * i);

      for (int num3 = 0; num3 < 2; num3++) {
         double dVal3 = num3 == 0 ? dVal2 : dVal2 * 0.35;
         NanoVG.nvgBoxGradient(
            Vp,
            (float)(d + dVal3 / 2.0),
            (float)(e + dVal3 / 2.0),
            (float)(f - dVal3),
            (float)(g - dVal3),
            (float)Math.max(0.0, h - dVal3 / 2.0),
            (float)dVal3,
            computeNVGColor(1.0, 0.0, Vm),
            computeNVGColor(1.0, num3 == 0 ? 0.34 : 0.3, Vn),
            Vo
         );
         applyAlt(d, e, f, g, h);
      }

      int num4 = (int)Math.max(3.0, f / (26.0 * i));

      for (int num5 = 0; num5 < num4; num5++) {
         double dVal4 = dVal + num5 * 2.71;
         double dVal5 = (num5 + computeDoubleNext(dVal4)) / num4;
         double dVal6 = Math.abs(dVal5 - 0.5) * 2.0;
         double dVal7 = d + f * dVal5;
         if (!(computeDoubleNext(dVal4 + 3.0) > 0.35 + 0.6 * dVal6) && !(dVal7 < d + h * 1.15) && !(dVal7 > d + f - h * 1.15)) {
            double dVal8 = Math.min(g * 0.55, (5.0 + 15.0 * computeDoubleNext(dVal4 + 1.0) * (0.4 + 0.6 * dVal6)) * i);
            double dVal9 = (1.4 + 1.2 * computeDoubleNext(dVal4 + 2.0)) * i;
            NanoVG.nvgLinearGradient(Vp, 0.0F, (float)e, 0.0F, (float)(e + dVal8), computeNVGColor(1.0, 0.85, Vm), computeNVGColor(1.0, 0.25, Vn), Vo);
            NanoVG.nvgBeginPath(Vp);
            NanoVG.nvgMoveTo(Vp, (float)(dVal7 - dVal9), (float)e);
            NanoVG.nvgLineTo(Vp, (float)(dVal7 + dVal9), (float)e);
            NanoVG.nvgLineTo(Vp, (float)dVal7, (float)(e + dVal8));
            NanoVG.nvgFillPaint(Vp, Vo);
            NanoVG.nvgFill(Vp);
         }
      }
   }

   public static void applyAlt(double d, double e, double f, double g, double h) {
      NanoVG.nvgBeginPath(Vp);
      NanoVG.nvgRoundedRect(Vp, (float)d, (float)e, (float)f, (float)g, (float)h);
      NanoVG.nvgFillPaint(Vp, Vo);
      NanoVG.nvgFill(Vp);
   }

   public static void applyAlt(double d, double e, double f, double g) {
      if (!(f < 260.0 * g)) {
         Vp = DrawComponent9.getLong();
         double dVal = d + 5.0 * g;
         double dVal2 = e + 4.0 * g;

         for (int num = 0; num < 3; num++) {
            NanoVG.nvgSave(Vp);
            NanoVG.nvgTranslate(Vp, (float)dVal, (float)dVal2);
            NanoVG.nvgRotate(Vp, (float)(num == 0 ? -2.6 : (num == 1 ? -0.5 : -1.55)));
            applyAlt(num == 2 ? 0.07 : 0.1, num == 2 ? 0.34 : 0.44, 0.18);
            NanoVG.nvgBeginPath(Vp);
            NanoVG.nvgEllipse(Vp, (float)(10.0 * g), 0.0F, (float)(11.0 * g), (float)(4.6 * g));
            NanoVG.nvgFillColor(Vp, computeNVGColor(1.0, 1.0, Vm));
            NanoVG.nvgFill(Vp);
            applyAlt(0.2, 0.62, 0.28);
            NanoVG.nvgBeginPath(Vp);
            NanoVG.nvgEllipse(Vp, (float)(10.0 * g), (float)(-1.2 * g), (float)(8.0 * g), (float)(1.3 * g));
            NanoVG.nvgFillColor(Vp, computeNVGColor(1.0, 0.7, Vm));
            NanoVG.nvgFill(Vp);
            NanoVG.nvgRestore(Vp);
         }

         applyAlt(0.86, 0.1, 0.12);
         apply(dVal - 1.5 * g, dVal2 + 2.0 * g, 3.6 * g, 1.0, 1.0);
         apply(dVal + 4.0 * g, dVal2 - 1.5 * g, 3.4 * g, 1.0, 1.0);
         apply(dVal + 3.0 * g, dVal2 + 4.5 * g, 3.2 * g, 1.0, 1.0);
         applyAlt(1.0, 0.75, 0.75);
         apply(dVal - 2.6 * g, dVal2 + 0.9 * g, 1.1 * g, 1.0, 0.8);
         apply(dVal + 3.0 * g, dVal2 - 2.5 * g, 1.0 * g, 1.0, 0.8);
         apply(dVal + 2.0 * g, dVal2 + 3.5 * g, 1.0 * g, 1.0, 0.8);
      }
   }
}
