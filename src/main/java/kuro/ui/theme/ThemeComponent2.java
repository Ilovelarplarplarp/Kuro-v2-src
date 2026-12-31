package kuro.ui.theme;

import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent4;

public class ThemeComponent2 extends ThemeComponent12 {
   public static final double apt = 4.0;
   public static final double apu = 100.0;
   public static final LayoutApi apv = new LayoutComponent4(0.0, 0.0, 0.58, 1.0);
   public double apw;
   public double apx;
   public double apy;
   public double apz;
   public double apA;
   public double apB;
   public LayoutApi apC = LayoutApi.PY;
   public boolean apD;
   public boolean apE;
   public boolean ajh;
   public double apF;
   public Runnable apG;

   public boolean checkSub() {
      return this.apw > this.valueNext + 0.5;
   }

   public double getDoubleNext() {
      return Math.max(0.0, this.apw - this.valueNext);
   }

   @Override
   public double getDoubleExtra() {
      return this.apx;
   }

   public void applyNext(double d) {
      if (this.apD) {
         double dVal = this.apB <= 0.0 ? 1.0 : (d - this.apA) / this.apB;
         if (dVal >= 1.0) {
            this.apD = false;
            this.applyMain(this.apz);
         } else {
            this.applyMain(this.apy + (this.apz - this.apy) * this.apC.apply(Math.max(0.0, dVal)));
         }
      }

      if (this.apx > this.getDoubleNext()) {
         this.applyMain(this.getDoubleNext());
      }
   }

   public void applyMain(double d) {
      double dVal = Math.max(0.0, Math.min(this.getDoubleNext(), d));
      if (dVal != this.apx) {
         this.apx = dVal;
         if (this.apG != null) {
            this.apG.run();
         }
      }
   }

   public void apply(double d, boolean bl, double e, boolean bl2) {
      double dVal = Math.max(0.0, Math.min(this.getDoubleNext(), d));
      if (!bl) {
         this.apD = false;
         this.applyMain(dVal);
      } else {
         double dVal2 = Math.abs(dVal - this.apx);
         if (!(dVal2 < 0.5)) {
            double dVal3;
            if (bl2) {
               dVal3 = Math.min(Math.sqrt(dVal2), 12.0);
            } else {
               dVal3 = Math.min(Math.max(14.0 - dVal2 / 60.0, 6.0), 12.0);
            }

            this.apC = this.apD ? apv : LayoutApi.PY;
            this.apy = this.apx;
            this.apz = dVal;
            this.apA = e;
            this.apB = dVal3 / 60.0 * 1000.0;
            this.apD = true;
         }
      }
   }

   public void applyAlt(double d, double e) {
      if (this.checkSub()) {
         int num = -442023607 ^ 327867508;

         double dVal = 0;
         label19:
         while (true) {
            switch (num) {
               case -164782787:
               default:
                  if (this.apD) {
                     dVal = this.apz;
                     break label19;
                  }

                  num = -1808741204 - 1919605750;
                  break;
               case 566620342:
                  dVal = this.apx;
                  break label19;
            }
         }

         double dVal2 = dVal;
         this.apply(dVal2 - d * 100.0, true, e, false);
      }
   }

   public void apply(double d, double e, double f) {
      double dVal = this.apx;
      double dVal2 = this.apx + this.valueNext;
      double dVal3 = d - this.valueAlt;
      double dVal4 = dVal3 + e;
      if (dVal3 < dVal) {
         this.apply(dVal3, true, f, true);
      } else if (dVal4 > dVal2) {
         this.apply(dVal4 - this.valueNext, true, f, true);
      }
   }

   public void updateAlt() {
      this.apD = false;
      this.apx = 0.0;
   }

   public double getDouble() {
      return Math.max(8.0, this.valueNext * this.valueNext / this.apw);
   }

   public double getDoubleAlt() {
      return this.valueAlt + (this.valueNext - this.getDouble()) * (this.getDoubleNext() == 0.0 ? 0.0 : this.apx / this.getDoubleNext());
   }

   public boolean matchesAlt(double d, double e) {
      return this.checkSub() && d >= this.value + this.RG - 4.0 && d < this.value + this.RG && e >= this.valueAlt && e < this.valueAlt + this.valueNext;
   }

   public void apply(double d, double e) {
      int num;
      label24: {
         label23: {
            if (!this.ajh) {
               if (this.matchesAlt(d, e) && e >= this.getDoubleAlt() && e < this.getDoubleAlt() + this.getDouble()) {
                  break label23;
               }

               num = 2087629492 + -1888745332;
            } else {
               num = 281060372 + -406884473;
            }

            switch (num) {
               case -125824101:
               default:
                  break;
               case 198884160:
                  num = 0;
                  break label24;
            }
         }

         num = 1;
      }

      this.apE = (num != 0);
   }

   public boolean matches(double d, double e, double f) {
      if (!this.matchesAlt(d, e)) {
         return false;
      }

      double dVal = this.getDoubleAlt();
      if (e >= dVal && e < dVal + this.getDouble()) {
         this.ajh = true;
         this.apF = e - dVal;
      } else {
         this.apply(this.apx + (e < dVal ? -1 : 1) * this.valueNext * 0.875, true, f, true);
      }

      return true;
   }

   public void applyAlt(double d) {
      if (this.ajh) {
         double dVal = this.valueNext - this.getDouble();
         if (!(dVal <= 0.0)) {
            this.apD = false;
            this.applyMain((d - this.apF - this.valueAlt) / dVal * this.getDoubleNext());
         }
      }
   }

   public void update() {
      this.ajh = false;
   }

   public boolean checkMain() {
      return this.ajh;
   }

   @Override
   public ThemeComponent12 compute(double d, double e) {
      if (this.amZ && this.matches(d, e)) {
         int num = -978865919 - 1106730573;

         while (true) {
            switch (num) {
               case -2085596492:
               default:
                  if (this.matchesAlt(d, e)) {
                     return this;
                  }

                  num = 1605074938 - -832604641;
                  break;
               case -1857287717:
                  double dVal = e + this.apx;
                  int num2 = this.amX.size() - 1;

                  label33:
                  while (num2 >= 0) {
                     ThemeComponent12 themeComponent12 = this.amX.get(num2).compute(d, dVal);
                     if (themeComponent12 != null) {
                        return themeComponent12;
                     }

                     num = 1748703984 ^ -498799612;

                     while (true) {
                        switch (num) {
                           case -1971325196:
                           default:
                              num2--;
                              num = -800156738 - -584063993;
                              break;
                           case -216092745:
                              continue label33;
                        }
                     }
                  }

                  return this;
            }
         }
      } else {
         return null;
      }
   }

   @Override
   public void apply(double d) {
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(this.value, this.valueAlt, this.RG, this.valueNext);
      DrawComponent9.apply(0.0, -this.apx);
      this.applySub(d);
      DrawComponent9.updateMain();
      if (this.checkSub()) {
         DrawData drawData = this.apE ? ThemeComponent23.compute("#3d3d45") : ThemeComponent23.compute("#2a2a30");
         DrawComponent9.apply(this.value + this.RG - 4.0, this.getDoubleAlt(), 4.0, this.getDouble(), 4.0, drawData);
      }
   }
}
