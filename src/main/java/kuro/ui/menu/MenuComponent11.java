package kuro.ui.menu;

import kuro.render.draw.DrawComponent9;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NanoVG;

public final class MenuComponent11 {
   public static final double UI = 2.9499999999999997;
   public static final double UJ = 0.8;
   public static final double UK = 0.2;
   public static final NVGColor UL = NVGColor.create();
   public static boolean flag;
   public static boolean UM;
   public static boolean UN;
   public static boolean flagAlt;
   public static long longVal = -1L;
   public static double UO;
   public static double UP;
   public static double UQ;
   public static double UR;

   public static boolean checkAlt() {
      return flag && !flagAlt && (!UN || UP < 0.2);
   }

   public static boolean matches(boolean bl) {
      if (!bl && !flag && MenuComponent6.check()) {
         flagAlt = true;
      }

      return !bl && !flagAlt && !UN;
   }

   public static void apply(float f) {
      flag = true;
      UQ = Math.max(UQ, f);
   }

   public static void updateNext() {
      UM = true;
      UQ = 1.0;
   }

   public static boolean checkMain() {
      return UM && UO >= 2.9499999999999997;
   }

   public static void updateAlt() {
      UN = true;
      longVal = -1L;
   }

   public static boolean checkNext() {
      return flag && !flagAlt;
   }

   public static boolean check() {
      return flagAlt;
   }

   public static void update() {
      flagAlt = true;
   }

   public static double computeDouble(int i, int j) {
      long longVal2 = System.nanoTime();
      double dVal = longVal < 0L ? 0.0 : Math.min(0.08, (longVal2 - longVal) / 1.0E9);
      longVal = longVal2;
      UO = Math.min(2.9499999999999997, UO + dVal);
      if (UN) {
         UP += dVal;
      }

      UR = UR + (UQ - UR) * (1.0 - Math.exp(-dVal * 7.0));
      double dVal2 = ImgModule.computeDoubleNext((UP - 0.2) / 0.8);
      if (dVal2 >= 1.0) {
         flagAlt = true;
         return 0.0;
      } else {
         ImgModule.applyAlt(i, j, 1.0);
         double dVal3 = ImgModule.computeDoubleMain(dVal2);
         DrawComponent9.updateAlt();
         DrawComponent9.apply(1.0 + 0.05 * dVal3, 1.0 + 0.05 * dVal3, i / 2.0, j / 2.0);
         ImgModule.apply(UO, i, j, -30.0 * dVal3, 1.0);
         apply(i, j, UO);
         DrawComponent9.updateMain();
         return 1.0 - dVal3;
      }
   }

   public static void apply(int i, int j, double d) {
      double dVal = ImgModule.computeDouble(i, j);
      double dVal2 = ImgModule.computeDouble(ImgModule.computeDouble(d, 0.4, 1.2));
      double dVal3 = dVal2;
      if (!(dVal3 <= 0.003)) {
         double dVal4 = 220.0 * dVal;
         double dVal5 = Math.max(1.0, 2.0 * dVal);
         double dVal6 = (i - dVal4) / 2.0;
         double dVal7 = j / 2.0 + 300.0 * dVal;
         long longVal2 = DrawComponent9.getLong();
         NanoVG.nvgBeginPath(longVal2);
         NanoVG.nvgRoundedRect(longVal2, (float)dVal6, (float)dVal7, (float)dVal4, (float)dVal5, (float)(dVal5 / 2.0));
         NanoVG.nvgFillColor(longVal2, NanoVG.nvgRGBAf(1.0F, 1.0F, 1.0F, (float)(0.08 * dVal3), UL));
         NanoVG.nvgFill(longVal2);
         NanoVG.nvgBeginPath(longVal2);
         NanoVG.nvgRoundedRect(longVal2, (float)dVal6, (float)dVal7, (float)(dVal4 * ImgModule.computeDoubleNext(UR)), (float)dVal5, (float)(dVal5 / 2.0));
         NanoVG.nvgFillColor(longVal2, NanoVG.nvgRGBAf(1.0F, 1.0F, 1.0F, (float)(0.7 * dVal3), UL));
         NanoVG.nvgFill(longVal2);
      }
   }
}
