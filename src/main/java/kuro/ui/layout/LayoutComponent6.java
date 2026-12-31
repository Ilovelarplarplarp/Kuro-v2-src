package kuro.ui.layout;

public class LayoutComponent6 {
   public final int Qd;
   public final double Qe;
   public final double Qf;
   public final LayoutApi Qg;
   public final double[] Qh;
   public final double[] Qi;
   public final double[] Qj;
   public final double[] Qk;
   public double Py = Double.NEGATIVE_INFINITY;
   public double Ql;
   public double Qm;
   public double Qn = 1.0;
   public boolean flag;
   public boolean Qc;
   public final double[] Qo = new double[1];

   public LayoutComponent6(int i, double d, LayoutApi arg) {
      this(i, d, 0.0, arg);
   }

   public LayoutComponent6(int i, double d, double e, LayoutApi arg) {
      this.Qd = i;
      this.Qe = d;
      this.Qf = e;
      this.Qg = arg;
      this.Qh = new double[this.Qd];
      this.Qi = new double[this.Qd];
      this.Qj = new double[this.Qd];
      this.Qk = new double[this.Qd];
   }

   public static LayoutComponent6 compute(double d, LayoutApi arg) {
      return new LayoutComponent6(1, d, arg);
   }

   public double computeDouble(double d, double e) {
      this.Qo[0] = d;
      this.compute(this.Qo, e);
      return this.Qj[0];
   }

   public double[] compute(double[] ds, double d) {
      if (!this.Qc) {
         this.Qc = true;
         System.arraycopy(ds, 0, this.Qi, 0, this.Qd);
         System.arraycopy(ds, 0, this.Qj, 0, this.Qd);
         return this.Qj;
      }

      int num = -822457136 ^ 486015888;

      while (true) {
         switch (num) {
            case -771600576:
               this.apply(d);
               if (this.matches(ds, this.Qi)) {
                  return this.Qj;
               }

               double dVal = LayoutComponent.computeDouble(this.Qe);
               if (this.flag && this.matches(ds, this.Qk)) {
                  double dVal2 = this.computeDouble(d);
                  double dVal3 = Math.min(1.0, Math.max(0.0, Math.abs(dVal2) * this.Qn + (1.0 - this.Qn)));
                  System.arraycopy(this.Qi, 0, this.Qk, 0, this.Qd);
                  this.Qn = dVal3;
                  this.Ql = dVal * dVal3;
                  this.Qm = this.Qf < 0.0 ? this.Qf * dVal3 : this.Qf;
                  num = -1425628534 ^ 130921741;
                  break;
               } else {
                  System.arraycopy(this.Qj, 0, this.Qk, 0, this.Qd);
                  this.Qn = 1.0;
                  this.Ql = dVal;
                  this.Qm = this.Qf;
               }
            case -1395976313:
            default:
               System.arraycopy(this.Qj, 0, this.Qh, 0, this.Qd);
               System.arraycopy(ds, 0, this.Qi, 0, this.Qd);
               this.Py = d;
               this.flag = this.Ql > 0.0;
               if (!this.flag) {
                  System.arraycopy(this.Qi, 0, this.Qj, 0, this.Qd);
               }

               this.apply(d);
               return this.Qj;
         }
      }
   }

   public void apply(double[] ds) {
      this.Qc = true;
      this.flag = false;
      System.arraycopy(ds, 0, this.Qi, 0, this.Qd);
      System.arraycopy(ds, 0, this.Qj, 0, this.Qd);
   }

   public void applyAlt(double d) {
      this.Qo[0] = d;
      this.apply(this.Qo);
   }

   public double computeDouble(double d) {
      double dVal = (d - this.Py - this.Qm) / this.Ql;
      if (dVal <= 0.0) {
         return 0.0;
      }

      int num = -1306794627 ^ -2130996424;

      while (true) {
         switch (num) {
            case -1347108680:
            default:
               return this.Qg.apply(dVal);
            case 853571141:
         }

         if (dVal >= 1.0) {
            return 1.0;
         }

         num = -90395143 - 1256713537;
      }
   }

   public void apply(double d) {
      if (this.flag) {
         double dVal = (d - this.Py - this.Qm) / this.Ql;
         if (dVal >= 1.0) {
            this.flag = false;
            System.arraycopy(this.Qi, 0, this.Qj, 0, this.Qd);
         } else {
            int num = -1995503292 + 1868414324;

            double dVal2 = 0.0;
            label32:
            while (true) {
               switch (num) {
                  case -127088968:
                  default:
                     if (dVal <= 0.0) {
                        dVal2 = 0.0;
                        break label32;
                     }

                     num = -1479873849 + 2045708387;
                     break;
                  case 565834538:
                     dVal2 = this.Qg.apply(dVal);
                     break label32;
               }
            }

            double dVal3 = dVal2;

            for (int num2 = 0; num2 < this.Qd; num2++) {
               this.Qj[num2] = this.Qh[num2] + (this.Qi[num2] - this.Qh[num2]) * dVal3;
            }
         }
      }
   }

   public double getDouble() {
      return this.Qj[0];
   }

   public double[] get() {
      return this.Qj;
   }

   public boolean check() {
      return this.flag;
   }

   public boolean matches(double[] ds, double[] es) {
      int num = 0;

      label23:
      while (num < this.Qd) {
         if (Math.abs(ds[num] - es[num]) > 1.0E-9) {
            return false;
         }

         int num2 = 540300566 + 1605471178;

         while (true) {
            switch (num2) {
               case 1158924155:
               default:
                  continue label23;
               case 2145771744:
                  num++;
                  num2 = 1492084629 ^ 503095534;
            }
         }
      }

      return true;
   }
}
