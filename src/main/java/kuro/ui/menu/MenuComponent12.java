package kuro.ui.menu;

public final class MenuComponent12 {
   public static final double Qp = 260.0;
   public static final double Qq = 24.0;
   public static final double Qr = 6.0;
   public static final double Qs = 14.0;
   public static final double Qt = 18.0;
   public static final double Qu = 40.0;
   public static final double Qv = 44.0;
   public static final double Qw = 128.0;
   public final int Qx;
   public final double Qy;
   public final double Qz;
   public final double QA;
   public final double QB;
   public final double QC;
   public final double QD;
   public final double QE;
   public final double QF;
   public final double QG;
   public final double QH;

   public MenuComponent12(int i, double d) {
      int num = i;

      while (num > 1 && MenuComponent16.computeDouble(d, 58.0, computeDouble(num)) < 0.8) {
         num--;
      }

      this.Qx = num;
      int num2 = this.Qx;
      double dVal = computeDouble(num2);
      this.Qy = MenuComponent16.computeDouble(d, 58.0, dVal);
      this.Qz = 24.0 * this.Qy;
      this.QA = 6.0 * this.Qy;
      double dVal2 = 14.0 * this.Qy;
      this.QB = Math.round(d / 2.0 - (18.0 + dVal * this.Qy + 40.0) / 2.0) + 40.0;
      this.QC = this.QB + 18.0;
      double dVal3 = this.QC + num2 * (this.Qz + this.QA) + (num2 > 0 ? dVal2 : 0.0);
      this.QD = dVal3;
      this.QE = this.QD + this.Qz + this.QA;
      this.QF = this.QE + this.Qz + this.QA;
      this.QG = this.QF + this.Qz + this.QA + dVal2;
      this.QH = this.QG + this.Qz;
   }

   public static double computeDouble(int i) {
      return (i + 3) * 30.0 + (i > 0 ? 14.0 : 0.0) + 14.0 + 24.0;
   }

   public static MenuComponent12 compute(int i, double d) {
      return new MenuComponent12(i, d);
   }

   public double computeDoubleAlt(int i) {
      return this.QC + i * (this.Qz + this.QA);
   }

   public static double computeDouble(double d) {
      return Math.round(d / 2.0 - 84.0) + 40.0;
   }
}
