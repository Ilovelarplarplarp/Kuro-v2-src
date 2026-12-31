package kuro.ui.layout;

public final class LayoutComponent4 implements LayoutApi {
   public static final double PH = 1.0E-7;
   public static final int PI = 4;
   public final double PJ;
   public final double PK;
   public final double PL;
   public final double PM;
   public final double PN;
   public final double PO;
   public final double PP;
   public final double PQ;
   public final double PR;
   public final double PS;

   public LayoutComponent4(double d, double e, double f, double g) {
      this.PP = d;
      this.PQ = e;
      this.PR = f;
      this.PS = g;
      this.PL = 3.0 * d;
      this.PK = 3.0 * (f - d) - this.PL;
      this.PJ = 1.0 - this.PL - this.PK;
      this.PO = 3.0 * e;
      this.PN = 3.0 * (g - e) - this.PO;
      this.PM = 1.0 - this.PO - this.PN;
   }

   public double computeDoubleMain(double d) {
      return ((this.PJ * d + this.PK) * d + this.PL) * d;
   }

   public double computeDoubleExtra(double d) {
      return ((this.PM * d + this.PN) * d + this.PO) * d;
   }

   public double computeDoubleNext(double d) {
      return (3.0 * this.PJ * d + 2.0 * this.PK) * d + this.PL;
   }

   public double computeDouble(double d) {
      double dVal = d;

      for (int num = 0; num < 4; num++) {
         double dVal2 = this.computeDoubleMain(dVal) - d;
         if (Math.abs(dVal2) < 1.0E-7) {
            return dVal;
         }

         double dVal3 = this.computeDoubleNext(dVal);
         if (Math.abs(dVal3) < 1.0E-6) {
            break;
         }

         dVal -= dVal2 / dVal3;
      }

      double dVal4 = 0.0;
      double dVal5 = 1.0;
      dVal = d;

      label39:
      while (dVal4 < dVal5) {
         double dVal6 = this.computeDoubleMain(dVal);
         if (Math.abs(dVal6 - d) < 1.0E-7) {
            return dVal;
         }

         if (d > dVal6) {
            dVal4 = dVal;
         } else {
            dVal5 = dVal;
         }

         dVal = (dVal5 - dVal4) * 0.5 + dVal4;
         if (!(dVal5 - dVal4 < 1.0E-7)) {
            int num2 = 2115380428 ^ 1139981977;

            while (true) {
               switch (num2) {
                  case -1133737899:
                  default:
                     continue label39;
                  case 1038391893:
                     num2 = 1866738303 - -1294491094;
               }
            }
         }
         break;
      }

      return dVal;
   }

   @Override
   public double apply(double d) {
      int num;
      if (d <= 0.0) {
         if (this.PP > 0.0) {
            return this.PQ / this.PP * d;
         }

         num = -434744814 + 1073126833;
      } else {
         num = 343744707 ^ 352765882;
      }

      while (true) {
         switch (num) {
            case -178720407:
            default:
               if (this.PS == 1.0 && this.PP < 1.0) {
                  return 1.0 + (this.PQ - 1.0) / (this.PP - 1.0) * (d - 1.0);
               }

               num = 987947800 ^ -1831973623;
               break;
            case 24897401:
               if (d >= 1.0) {
                  if (this.PR < 1.0) {
                     return 1.0 + (this.PS - 1.0) / (this.PR - 1.0) * (d - 1.0);
                  }

                  num = -888640082 - -709919675;
               } else {
                  num = -2001504056 + -362181907;
               }
               continue;
            case 638382019:
               if (this.PQ == 0.0 && this.PR > 0.0) {
                  return this.PS / this.PR * d;
               }

               num = 1238842334 - 551544744;
               break;
            case 1931281333:
               return this.computeDoubleExtra(this.computeDouble(d));
         }

         switch (num) {
            case -1473466863:
            default:
               return 1.0;
            case 687297590:
               return 0.0;
         }
      }
   }
}
