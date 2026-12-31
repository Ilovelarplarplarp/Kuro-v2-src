package kuro.ui.menu;

import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;

public final class MenuComponent17 {
   public final String RE;
   public final Runnable RF;
   public double value;
   public double valueAlt;
   public double RG;
   public double valueNext;
   public boolean flag = true;
   public String RH;
   public double RI;
   public double RJ = 1.0;
   public double RK;
   public double RL;
   public boolean flagAlt;
   public boolean RM;
   public static final DrawData RN = new DrawData(0.9254901960784314, 0.9254901960784314, 0.9411764705882353, 1.0);
   public static final DrawData RO = new DrawData(1.0, 1.0, 1.0, 0.3);

   public MenuComponent17(String string, Runnable runnable) {
      this.RE = string;
      this.RF = runnable;
   }

   public MenuComponent17 compute(double d, double e, double f, double g) {
      this.value = d;
      this.valueAlt = e;
      this.RG = f;
      this.valueNext = g;
      return this;
   }

   public boolean matches(double d, double e) {
      return this.RJ > 0.5 && d >= this.value + this.RI && d < this.value + this.RI + this.RG && e >= this.valueAlt && e < this.valueAlt + this.valueNext;
   }

   public void apply(double d, double e, double f, boolean bl) {
      this.RM = bl && this.matches(d, e);
      this.RK = this.RK + ((this.RM && this.flag ? 1 : 0) - this.RK) * (1.0 - Math.exp(-f * 16.0));
      this.RL = this.RL + ((this.flagAlt ? 1 : 0) - this.RL) * (1.0 - Math.exp(-f * 28.0));
   }

   public void updateAlt() {
      this.flagAlt = true;
   }

   public void update() {
      this.flagAlt = false;
   }

   public static void apply(MenuComponent17 arg, double d, double e) {
      apply(arg, d, e, 1.0);
   }

   public static void apply(MenuComponent17 arg, double d, double e, double f) {
      double dVal = arg.RJ * e;
      if (!(dVal <= 0.003)) {
         double dVal2 = (arg.value + arg.RI) * d;
         double dVal3 = arg.valueAlt * d;
         double dVal4 = arg.RG * d;
         double dVal5 = arg.valueNext * d;
         double dVal6 = d * f;
         double dVal7 = 7.0 * dVal6;
         double dVal8 = 1.0 - 0.03 * arg.RL;
         DrawComponent9.updateAlt();
         DrawComponent9.apply(dVal);
         DrawComponent9.apply(dVal8, dVal8, dVal2 + dVal4 / 2.0, dVal3 + dVal5 / 2.0);
         DrawComponent9.apply(dVal2, dVal3, dVal4, dVal5, dVal7, new DrawData(1.0, 1.0, 1.0, 0.045 + 0.05 * arg.RK));
         DrawComponent9.apply(dVal2, dVal3, dVal4, dVal5, dVal7, Math.max(1.0, dVal6 * 0.6), new DrawData(1.0, 1.0, 1.0, 0.08 + 0.1 * arg.RK));
         double dVal9 = 3.0 * dVal6 * arg.RK;
         if (dVal9 > 0.2) {
            DrawComponent9.apply(dVal2 + 6.0 * dVal6, dVal3 + dVal5 * 0.3, dVal9, dVal5 * 0.4, dVal9 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.9 * arg.RK));
         }

         DrawData2 drawData2 = DrawData2.compute(12.5 * dVal6, 600);
         double dVal10 = drawData2.computeDouble(arg.RE);
         double dVal11 = dVal2 + dVal4 / 2.0 - dVal10 / 2.0 + 3.0 * dVal6 * arg.RK;
         DrawComponent9.computeDouble(drawData2, arg.RE, dVal11, dVal3 + drawData2.computeDoubleAlt(dVal5), arg.flag ? RN : RO);
         DrawComponent9.updateMain();
      }
   }

   public static void apply(String string, double d, double e, double f, double g) {
      DrawData2 drawData2 = DrawData2.compute(11.5 * f, 500);
      double dVal = 7.0 * f;
      double dVal2 = drawData2.computeDouble(string);
      double dVal3 = dVal2 + dVal * 2.0;
      double dVal4 = drawData2.getDoubleCore() + dVal;
      double dVal5 = d + 10.0 * f;
      double dVal6 = e - dVal4 - 6.0 * f;
      DrawComponent9.updateAlt();
      DrawComponent9.apply(g);
      DrawComponent9.apply(dVal5, dVal6, dVal3, dVal4, 6.0 * f, new DrawData(0.06274509803921569, 0.06274509803921569, 0.0784313725490196, 0.96));
      DrawComponent9.apply(dVal5, dVal6, dVal3, dVal4, 6.0 * f, Math.max(1.0, f * 0.6), new DrawData(1.0, 1.0, 1.0, 0.1));
      DrawComponent9.computeDoubleAlt(drawData2, string, dVal5 + dVal, dVal6 + dVal / 2.0, new DrawData(1.0, 1.0, 1.0, 0.85));
      DrawComponent9.updateMain();
   }
}
