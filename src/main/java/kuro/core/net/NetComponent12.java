package kuro.core.net;

public final class NetComponent12 {
   public static final int COUNT = 100;

   public static NetComponent12.Entry compute(NetComponent12.Mode arg, double d, double e, double f) {
      float fVal = Float.NaN;
      double dVal = Double.MAX_VALUE;
      int num = 0;

      for (float fVal2 = 45.0F; fVal2 >= -45.0F; fVal2--) {
         double[] dValArr = compute(arg, d, fVal2, e);
         if (dValArr != null && Math.abs(dValArr[0] - f) < dVal) {
            dVal = Math.abs(dValArr[0] - f);
            fVal = fVal2;
            num = (int)dValArr[1];
         }
      }

      if (Float.isNaN(fVal)) {
         return new NetComponent12.Entry(Float.NaN, 0);
      }

      float fVal3 = fVal;

      for (float fVal4 = fVal3 + 1.0F; fVal4 >= fVal3 - 1.0F; fVal4 -= 0.05F) {
         double[] dValArr2 = compute(arg, d, fVal4, e);
         if (dValArr2 != null && Math.abs(dValArr2[0] - f) < dVal) {
            dVal = Math.abs(dValArr2[0] - f);
            fVal = fVal4;
            num = (int)dValArr2[1];
         }
      }

      return dVal <= 0.5 ? new NetComponent12.Entry(fVal, num) : new NetComponent12.Entry(Float.NaN, 0);
   }

   public static double[] compute(NetComponent12.Mode arg, double d, float f, double e) {
      double[] dValArr = compute(arg, d, f);
      double dVal = dValArr[0];
      double dVal2 = dValArr[1];
      double dVal3 = 0.0;
      double dVal4 = 0.0;

      for (int num = 1; num <= 100; num++) {
         if (arg.flag) {
            dVal2 -= arg.valueAlt;
         }

         double dVal5 = dVal3 + dVal;
         double dVal6 = dVal4 + dVal2;
         if (dVal5 >= e) {
            double dVal7 = (e - dVal3) / (dVal5 - dVal3);
            return new double[]{dVal4 + (dVal6 - dVal4) * dVal7, num};
         }

         dVal3 = dVal5;
         dVal4 = dVal6;
         dVal *= arg.valueNext;
         dVal2 *= arg.valueNext;
         if (!arg.flag) {
            dVal2 -= arg.valueAlt;
         }

         if (dVal < 0.001) {
            return null;
         }
      }

      return null;
   }

   public static double[] compute(NetComponent12.Mode arg, double d, float f) {
      double dVal = Math.toRadians(f);
      if (arg == NetComponent12.Mode.REFNext) {
         double dVal2 = 1.0 / Math.cos(dVal);
         double dVal3 = 0.6 / dVal2 + 0.5;
         return new double[]{dVal3, -Math.tan(dVal) * dVal3};
      } else {
         double dVal4 = arg.value * d;
         return new double[]{Math.cos(dVal) * dVal4, -Math.sin(dVal) * dVal4};
      }
   }

   public static double computeDouble(int i) {
      double dVal = i / 20.0;
      dVal = (dVal * dVal + dVal * 2.0) / 3.0;
      return Math.min(dVal, 1.0);
   }

   public record Entry(float amount, int count) {

      public float amountAlt() {
         return this.amount;
      }

      public int countAlt() {
         return this.count;
      }
   }

   public enum Mode {
      REF(3.0, 0.05, 0.99, false),
      REFAlt(1.5, 0.03, 0.99, true),
      REFNext(0.0, 0.03, 0.92, true),
      REFMain(1.5, 0.0368, 0.92, false);

      public final double value;
      public final double valueAlt;
      public final double valueNext;
      public final boolean flag;

      Mode(double d, double e, double f, boolean bl) {
         this.value = d;
         this.valueAlt = e;
         this.valueNext = f;
         this.flag = bl;
      }

      public double getDouble() {
         return this.valueNext;
      }
   }
}
