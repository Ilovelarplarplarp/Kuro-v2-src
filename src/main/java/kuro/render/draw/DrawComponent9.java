package kuro.render.draw;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.system.MemoryUtil;

public final class DrawComponent9 {
   public static long Vp;
   public static DrawComponent2 auh;
   public static DrawComponent3 aui;
   public static final NVGColor auj = NVGColor.create();
   public static final NVGColor auk = NVGColor.create();
   public static final NVGPaint aul = NVGPaint.create();
   public static double[] aum = new double[]{1.0, 0.0, 0.0, 1.0, 0.0, 0.0};
   public static double aun = 1.0;
   public static boolean auo = true;
   public static final Deque<DrawComponent9.Entry> aup = new ArrayDeque<>();
   public static double auq;
   public static double aur;
   public static double aus;
   public static double aut;

   public static long getLong() {
      return Vp;
   }

   public static void updateNext() {
      if (Vp == 0L) {
         Vp = NanoVGGL3.nvgCreate(3);
         if (Vp == 0L) {
            throw new IllegalStateException("Kuro+ could not create a NanoVG context");
         }

         auh = new DrawComponent2();
         auh.update();
         auh.atx = NanoVGGL3.nvglCreateImageFromHandle(Vp, auh.Wn, 2048, 2048, 65552);
         aui = new DrawComponent3();
      }
   }

   public static void apply(int i, int j) {
      GL33C.glActiveTexture(33984);
      GL33C.glBindSampler(0, 0);
      DrawComponent8.update();
      NanoVG.nvgBeginFrame(Vp, i, j, 1.0F);
      aum = new double[]{1.0, 0.0, 0.0, 1.0, 0.0, 0.0};
      aun = 1.0;
      auo = true;
      aup.clear();
   }

   public static void update() {
      NanoVG.nvgEndFrame(Vp);
   }

   public static void updateAlt() {
      aup.push(new DrawComponent9.Entry((double[])aum.clone(), aun, auo));
      NanoVG.nvgSave(Vp);
   }

   public static void updateMain() {
      DrawComponent9.Entry mapEntry = aup.pop();
      aum = mapEntry.auu;
      aun = mapEntry.auv;
      auo = mapEntry.auw;
      NanoVG.nvgRestore(Vp);
   }

   public static void apply(double d, double e) {
      if (d != 0.0 || e != 0.0) {
         NanoVG.nvgTranslate(Vp, (float)d, (float)e);
         aum[4] = aum[4] + (aum[0] * d + aum[2] * e);
         aum[5] = aum[5] + (aum[1] * d + aum[3] * e);
      }
   }

   public static void applyAlt(double d, double e) {
      if (d != 1.0 || e != 1.0) {
         NanoVG.nvgScale(Vp, (float)d, (float)e);
         aum[0] = aum[0] * d;
         aum[1] = aum[1] * d;
         aum[2] = aum[2] * e;
         aum[3] = aum[3] * e;
      }
   }

   public static void apply(double d, double e, double f, double g) {
      if (d != 1.0 || e != 1.0) {
         apply(f, g);
         applyAlt(d, e);
         apply(-f, -g);
      }
   }

   public static void apply(double d, double e, double f) {
      if (d != 0.0) {
         apply(e, f);
         NanoVG.nvgSkewX(Vp, (float)Math.atan(d));
         aum[2] = aum[2] + aum[0] * d;
         aum[3] = aum[3] + aum[1] * d;
         apply(-e, -f);
      }
   }

   public static void applyAlt(double d, double e, double f) {
      if (d != 0.0) {
         apply(e, f);
         NanoVG.nvgRotate(Vp, (float)d);
         double dVal = Math.cos(d);
         double dVal2 = Math.sin(d);
         double dVal3 = aum[0];
         double dVal4 = aum[1];
         double dVal5 = aum[2];
         double dVal6 = aum[3];
         aum[0] = dVal3 * dVal + dVal5 * dVal2;
         aum[1] = dVal4 * dVal + dVal6 * dVal2;
         aum[2] = dVal3 * -dVal2 + dVal5 * dVal;
         aum[3] = dVal4 * -dVal2 + dVal6 * dVal;
         apply(-e, -f);
      }
   }

   public static void apply(double d) {
      aun *= d;
      NanoVG.nvgGlobalAlpha(Vp, (float)Math.max(0.0, Math.min(1.0, aun)));
   }

   public static void updateSub() {
      auo = false;
   }

   public static void applyAlt(double d, double e, double f, double g) {
      NanoVG.nvgIntersectScissor(Vp, (float)d, (float)e, (float)Math.max(0.0, f), (float)Math.max(0.0, g));
   }

   public static double getDouble() {
      return Math.sqrt(aum[0] * aum[0] + aum[1] * aum[1]);
   }

   public static boolean check() {
      return Math.abs(aum[1]) < 1.0E-9 && Math.abs(aum[2]) < 1.0E-9;
   }

   public static void applyNext(double d, double e, double f, double g) {
      if (auo && check()) {
         double dVal = Math.round(aum[0] * d + aum[4]);
         double dVal2 = Math.round(aum[3] * e + aum[5]);
         double dVal3 = Math.round(aum[0] * (d + f) + aum[4]);
         double dVal4 = Math.round(aum[3] * (e + g) + aum[5]);
         auq = (dVal - aum[4]) / aum[0];
         aur = (dVal2 - aum[5]) / aum[3];
         aus = (dVal3 - aum[4]) / aum[0];
         aut = (dVal4 - aum[5]) / aum[3];
      } else {
         auq = d;
         aur = e;
         aus = d + f;
         aut = e + g;
      }
   }

   public static NVGColor computeNVGColor(NVGColor nVGColor, DrawData arg) {
      return NanoVG.nvgRGBAf((float)arg.asJAlt(), (float)arg.getDoubleNext(), (float)arg.getDouble(), (float)arg.getDoubleAlt(), nVGColor);
   }

   public static void apply(double d, double e, double f, double g, double h) {
      h = Math.max(0.0, Math.min(h, Math.min(f, g) / 2.0));
      if (h <= 0.0) {
         NanoVG.nvgRect(Vp, (float)d, (float)e, (float)f, (float)g);
      } else {
         NanoVG.nvgRoundedRect(Vp, (float)d, (float)e, (float)f, (float)g, (float)h);
      }
   }

   public static void apply(double d, double e, double f, double g, double h, DrawData arg) {
      if (!(arg.getDoubleAlt() <= 0.0) && !(f <= 0.0) && !(g <= 0.0)) {
         applyNext(d, e, f, g);
         NanoVG.nvgBeginPath(Vp);
         apply(auq, aur, aus - auq, aut - aur, h);
         NanoVG.nvgFillColor(Vp, computeNVGColor(auj, arg));
         NanoVG.nvgFill(Vp);
      }
   }

   public static void apply(double d, double e, double f, double g, double h, double i, double j, double k, DrawData arg) {
      if (!(arg.getDoubleAlt() <= 0.0) && !(f <= 0.0) && !(g <= 0.0)) {
         applyNext(d, e, f, g);
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgRoundedRectVarying(Vp, (float)auq, (float)aur, (float)(aus - auq), (float)(aut - aur), (float)h, (float)i, (float)j, (float)k);
         NanoVG.nvgFillColor(Vp, computeNVGColor(auj, arg));
         NanoVG.nvgFill(Vp);
      }
   }

   public static void apply(double d, double e, double f, double g, double h, double i, DrawData arg) {
      if (!(arg.getDoubleAlt() <= 0.0) && !(f <= 0.0) && !(g <= 0.0)) {
         applyNext(d, e, f, g);
         double dVal = auq;
         double dVal2 = aur;
         double dVal3 = aus - auq;
         double dVal4 = aut - aur;
         NanoVG.nvgBeginPath(Vp);
         apply(dVal, dVal2, dVal3, dVal4, h);
         apply(dVal + i, dVal2 + i, dVal3 - i * 2.0, dVal4 - i * 2.0, Math.max(0.0, h - i));
         NanoVG.nvgPathWinding(Vp, 2);
         NanoVG.nvgFillColor(Vp, computeNVGColor(auj, arg));
         NanoVG.nvgFill(Vp);
      }
   }

   public static void apply(double d, double e, double f, double g, double h, DrawData arg, DrawData arg2) {
      apply(d, e, f, g, h, arg);
      apply(d, e, f, g, h, 1.0, arg2);
   }

   public static void apply(double[] ds, double[] es, DrawData arg) {
      if (!(arg.getDoubleAlt() <= 0.0)) {
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgMoveTo(Vp, (float)ds[0], (float)es[0]);

         for (int num = 1; num < 4; num++) {
            NanoVG.nvgLineTo(Vp, (float)ds[num], (float)es[num]);
         }

         NanoVG.nvgClosePath(Vp);
         NanoVG.nvgFillColor(Vp, computeNVGColor(auj, arg));
         NanoVG.nvgFill(Vp);
      }
   }

   public static void apply(double d, double e, double f, DrawData arg) {
      if (!(arg.getDoubleAlt() <= 0.0) && !(f <= 0.0)) {
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgCircle(Vp, (float)d, (float)e, (float)f);
         NanoVG.nvgFillColor(Vp, computeNVGColor(auj, arg));
         NanoVG.nvgFill(Vp);
      }
   }

   public static void apply(double d, double e, double f, double g, DrawData arg) {
      if (!(arg.getDoubleAlt() <= 0.0) && !(g <= 0.0)) {
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgCircle(Vp, (float)d, (float)e, (float)f);
         NanoVG.nvgCircle(Vp, (float)d, (float)e, (float)Math.max(0.0, f - g));
         NanoVG.nvgPathWinding(Vp, 2);
         NanoVG.nvgFillColor(Vp, computeNVGColor(auj, arg));
         NanoVG.nvgFill(Vp);
      }
   }

   public static void apply(double d, double e, double f, double g, double h, DrawData arg, DrawData arg2, double i) {
      applyNext(d, e, f, g);
      NanoVG.nvgBeginPath(Vp);
      apply(auq, aur, aus - auq, aut - aur, h);
      NanoVG.nvgLinearGradient(Vp, (float)auq, 0.0F, (float)(auq + (aus - auq) * i), 0.0F, computeNVGColor(auj, arg), computeNVGColor(auk, arg2), aul);
      NanoVG.nvgFillPaint(Vp, aul);
      NanoVG.nvgFill(Vp);
   }

   public static void apply(double d, double e, double f, double g, double h, double i, double j, double k, double l) {
      applyNext(d, e, f, g);
      NanoVG.nvgSave(Vp);
      NanoVG.nvgGlobalCompositeOperation(Vp, 6);
      NanoVG.nvgGlobalAlpha(Vp, 1.0F);
      NanoVG.nvgBeginPath(Vp);
      NanoVG.nvgRect(Vp, (float)i, (float)j, (float)k, (float)l);
      apply(auq, aur, aus - auq, aut - aur, h);
      NanoVG.nvgPathWinding(Vp, 2);
      NanoVG.nvgFillColor(Vp, computeNVGColor(auj, DrawData.asL));
      NanoVG.nvgFill(Vp);
      NanoVG.nvgRestore(Vp);
   }

   public static void apply(DrawComponent7 arg, double d, double e, double f, double g, double h, DrawData arg2) {
      if (!(arg2.getDoubleAlt() <= 0.0)) {
         NanoVG.nvgSave(Vp);
         NanoVG.nvgTranslate(Vp, (float)d, (float)e);
         NanoVG.nvgScale(Vp, (float)(f / g), (float)(f / g));
         NanoVG.nvgBeginPath(Vp);
         arg.apply(Vp);
         NanoVG.nvgStrokeColor(Vp, computeNVGColor(auj, arg2));
         NanoVG.nvgStrokeWidth(Vp, (float)h);
         NanoVG.nvgLineCap(Vp, 1);
         NanoVG.nvgLineJoin(Vp, 1);
         NanoVG.nvgStroke(Vp);
         NanoVG.nvgRestore(Vp);
      }
   }

   public static void apply(DrawComponent7 arg, double d, double e, double f, DrawData arg2) {
      NanoVG.nvgSave(Vp);
      NanoVG.nvgTranslate(Vp, (float)d, (float)e);
      NanoVG.nvgScale(Vp, (float)f, (float)f);
      NanoVG.nvgBeginPath(Vp);
      arg.apply(Vp);
      NanoVG.nvgFillColor(Vp, computeNVGColor(auj, arg2));
      NanoVG.nvgFill(Vp);
      NanoVG.nvgRestore(Vp);
   }

   public static void apply(DrawComponent7 arg, double d, double e, double f, double g, DrawData arg2) {
      NanoVG.nvgSave(Vp);
      NanoVG.nvgTranslate(Vp, (float)d, (float)e);
      NanoVG.nvgScale(Vp, (float)f, (float)f);
      NanoVG.nvgBeginPath(Vp);
      arg.apply(Vp);
      NanoVG.nvgStrokeColor(Vp, computeNVGColor(auj, arg2));
      NanoVG.nvgStrokeWidth(Vp, (float)g);
      NanoVG.nvgLineCap(Vp, 1);
      NanoVG.nvgLineJoin(Vp, 1);
      NanoVG.nvgStroke(Vp);
      NanoVG.nvgRestore(Vp);
   }

   public static void applyAlt(double d, double e, double f, double g, double h, DrawData arg) {
      if (!(arg.getDoubleAlt() <= 0.0)) {
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgMoveTo(Vp, (float)d, (float)e);
         NanoVG.nvgLineTo(Vp, (float)f, (float)g);
         NanoVG.nvgStrokeColor(Vp, computeNVGColor(auj, arg));
         NanoVG.nvgStrokeWidth(Vp, (float)h);
         NanoVG.nvgLineCap(Vp, 1);
         NanoVG.nvgStroke(Vp);
      }
   }

   public static void applyAlt(double d, double e, double f, double g, double h, double i, double j, double k, double l, DrawData arg) {
      if (!(arg.getDoubleAlt() <= 0.0)) {
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgMoveTo(Vp, (float)d, (float)e);
         NanoVG.nvgBezierTo(Vp, (float)f, (float)g, (float)h, (float)i, (float)j, (float)k);
         NanoVG.nvgStrokeColor(Vp, computeNVGColor(auj, arg));
         NanoVG.nvgStrokeWidth(Vp, (float)l);
         NanoVG.nvgLineCap(Vp, 1);
         NanoVG.nvgStroke(Vp);
      }
   }

   public static void apply(List<double[]> list, double d, double e, double f, double g, double h, DrawData arg) {
      if (!(d <= 1.0E-4) && !(arg.getDoubleAlt() <= 0.0)) {
         NanoVG.nvgSave(Vp);
         NanoVG.nvgTranslate(Vp, (float)e, (float)f);
         NanoVG.nvgScale(Vp, (float)g, (float)g);
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgMoveTo(Vp, (float)((double[])list.get(0))[0], (float)((double[])list.get(0))[1]);
         double dVal = d;

         for (int num = 1; num < list.size() && dVal > 0.0; num++) {
            double[] dValArr = (double[])list.get(num - 1);
            double[] dValArr2 = (double[])list.get(num);
            double dVal2 = Math.hypot(dValArr2[0] - dValArr[0], dValArr2[1] - dValArr[1]);
            double dVal3 = Math.min(1.0, dVal / dVal2);
            NanoVG.nvgLineTo(Vp, (float)(dValArr[0] + (dValArr2[0] - dValArr[0]) * dVal3), (float)(dValArr[1] + (dValArr2[1] - dValArr[1]) * dVal3));
            dVal -= dVal2;
         }

         NanoVG.nvgStrokeColor(Vp, computeNVGColor(auj, arg));
         NanoVG.nvgStrokeWidth(Vp, (float)h);
         NanoVG.nvgLineCap(Vp, 1);
         NanoVG.nvgLineJoin(Vp, 1);
         NanoVG.nvgStroke(Vp);
         NanoVG.nvgRestore(Vp);
      }
   }

   public static double computeDouble(DrawData2 arg, String string, double d, double e, DrawData arg2) {
      if (string.isEmpty()) {
         return 0.0;
      }

      DrawComponent4.Entry mapEntry = arg.auPAlt().compute(string);
      double dVal = mapEntry.atfAlt() * arg.getDouble() + arg.getDoubleNext() * mapEntry.atgAlt();
      if (arg2.getDoubleAlt() <= 0.0) {
         return dVal;
      }

      double dVal2 = getDouble();
      double dVal3 = arg.getDouble() * dVal2;
      double dVal4 = aum[0] * d + aum[2] * e + aum[4];
      double dVal5 = aum[1] * d + aum[3] * e + aum[5];
      double dVal6 = Math.round(dVal5);
      NanoVG.nvgSave(Vp);
      NanoVG.nvgResetTransform(Vp);
      NanoVG.nvgShapeAntiAlias(Vp, false);
      computeNVGColor(auj, arg2);
      int num = DrawComponent2.computeInt(arg2);
      int num2 = 0;

      for (int num3 = 0; num3 < mapEntry.ateAlt().length; num3++) {
         double dVal7 = dVal4 + (mapEntry.atdAlt()[num3] * arg.getDouble() + arg.getDoubleNext() * num2) * dVal2;
         double dVal8 = dVal6 + mapEntry.getAlt()[num3] * arg.getDouble() * dVal2;
         if (mapEntry.get()[num3] > 0) {
            num2 = mapEntry.get()[num3];
         }

         double dVal9 = Math.floor(dVal7);
         int num4 = (int)Math.round((dVal7 - dVal9) * 4.0);
         if (num4 == 4) {
            num4 = 0;
            dVal9++;
         }

         DrawComponent2.Entry mapEntry2 = auh.compute(arg.auPAlt(), mapEntry.ateAlt()[num3], dVal3, num4, num);
         if (mapEntry2 != null) {
            float fVal = (float)(dVal9 + mapEntry2.getIntAlt());
            float fVal2 = (float)(Math.round(dVal8) + mapEntry2.getIntMain());
            NanoVG.nvgImagePattern(Vp, fVal - mapEntry2.atIAlt(), fVal2 - mapEntry2.getInt(), 2048.0F, 2048.0F, 0.0F, auh.atx, 1.0F, aul);
            aul.innerColor(auj);
            aul.outerColor(auj);
            NanoVG.nvgBeginPath(Vp);
            NanoVG.nvgRect(Vp, fVal, fVal2, mapEntry2.getIntSub(), mapEntry2.getIntNext());
            NanoVG.nvgFillPaint(Vp, aul);
            NanoVG.nvgFill(Vp);
         }
      }

      NanoVG.nvgRestore(Vp);
      return dVal;
   }

   public static double computeDoubleAlt(DrawData2 arg, String string, double d, double e, DrawData arg2) {
      return computeDouble(arg, string, d, e + arg.getDoubleMain(), arg2);
   }

   public static void apply(double d, double e, double f, double g, double h, double i, double j, double k, double l, DrawData arg) {
      if (!(arg.getDoubleAlt() <= 0.0)) {
         double dVal = d - l + i;
         double dVal2 = e - l + j;
         double dVal3 = f + l * 2.0;
         double dVal4 = g + l * 2.0;
         double dVal5 = h > 0.0 ? h + l : 0.0;
         if (k <= 0.0) {
            apply(dVal, dVal2, dVal3, dVal4, dVal5, arg);
         } else {
            double dVal6 = getDouble();
            if (dVal3 > 0.0 && dVal4 > 0.0 && Double.isFinite(dVal3 * dVal6) && Double.isFinite(dVal4 * dVal6)) {
               DrawComponent3.Entry mapEntry = aui.compute(Vp, dVal3 * dVal6, dVal4 * dVal6, dVal5 * dVal6, DrawComponent3.computeDouble(k) * dVal6);
               if (mapEntry != null) {
                  double dVal7 = aum[0] * dVal + aum[2] * dVal2 + aum[4] - mapEntry.getInt();
                  double dVal8 = aum[1] * dVal + aum[3] * dVal2 + aum[5] - mapEntry.getInt();
                  NanoVG.nvgSave(Vp);
                  NanoVG.nvgResetTransform(Vp);
                  NanoVG.nvgShapeAntiAlias(Vp, false);
                  NanoVG.nvgImagePattern(Vp, (float)dVal7, (float)dVal8, mapEntry.getIntMain(), mapEntry.getIntNext(), 0.0F, mapEntry.auCAlt(), 1.0F, aul);
                  computeNVGColor(auj, arg);
                  aul.innerColor(auj);
                  aul.outerColor(auj);
                  NanoVG.nvgBeginPath(Vp);
                  NanoVG.nvgRect(Vp, (float)dVal7, (float)dVal8, mapEntry.getIntMain(), mapEntry.getIntNext());
                  NanoVG.nvgFillPaint(Vp, aul);
                  NanoVG.nvgFill(Vp);
                  NanoVG.nvgRestore(Vp);
               }
            }
         }
      }
   }

   public static void apply(int i, double d, double e, double f, double g, double h) {
      NanoVG.nvgSave(Vp);
      NanoVG.nvgShapeAntiAlias(Vp, false);
      NanoVG.nvgImagePattern(Vp, (float)d, (float)e, (float)f, (float)g, 0.0F, i, (float)h, aul);
      NanoVG.nvgBeginPath(Vp);
      NanoVG.nvgRect(Vp, (float)d, (float)e, (float)f, (float)g);
      NanoVG.nvgFillPaint(Vp, aul);
      NanoVG.nvgFill(Vp);
      NanoVG.nvgRestore(Vp);
   }

   public static void apply(int i, int j, int k, double d, double e, double f, double g, int l) {
      if (i > 0 && !(f <= 0.0)) {
         float fVal = (float)f;
         float fVal2 = fVal * k;
         NanoVG.nvgSave(Vp);
         NanoVG.nvgTranslate(Vp, (float)d, (float)e);
         NanoVG.nvgRotate(Vp, (float)g);
         NanoVG.nvgImagePattern(Vp, -fVal / 2.0F - j % k * fVal, -fVal / 2.0F - j / k * fVal, fVal2, fVal2, 0.0F, i, 1.0F, aul);
         auj.r((l >> 16 & 0xFF) / 255.0F).g((l >> 8 & 0xFF) / 255.0F).b((l & 0xFF) / 255.0F).a((l >>> 24) / 255.0F);
         aul.innerColor(auj);
         aul.outerColor(auj);
         NanoVG.nvgBeginPath(Vp);
         NanoVG.nvgRect(Vp, -fVal / 2.0F, -fVal / 2.0F, fVal, fVal);
         NanoVG.nvgFillPaint(Vp, aul);
         NanoVG.nvgFill(Vp);
         NanoVG.nvgRestore(Vp);
      }
   }

   public static int computeInt(byte[] bs) {
      ByteBuffer byteBuffer = MemoryUtil.memAlloc(bs.length);

      try {
         byteBuffer.put(bs).flip();
         return NanoVG.nvgCreateImageMem(Vp, 0, byteBuffer);
      } finally {
         MemoryUtil.memFree(byteBuffer);
      }
   }

   public static int computeInt(int i, int j, int k, boolean bl) {
      int num = 65552 | (bl ? 8 : 0);
      return NanoVGGL3.nvglCreateImageFromHandle(Vp, i, j, k, num);
   }

   public static void apply(int i) {
      if (i != 0) {
         NanoVG.nvgDeleteImage(Vp, i);
      }
   }

   public record Entry(double[] auu, double auv, boolean auw) {

      public double[] auuAlt() {
         return this.auu;
      }

      public double auvAlt() {
         return this.auv;
      }

      public boolean auwAlt() {
         return this.auw;
      }
   }
}
