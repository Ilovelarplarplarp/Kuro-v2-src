package kuro.core.net;

import java.util.Arrays;
import java.util.Random;

public final class NetComponent16 {
   public static final int COUNT = 0;
   public static final int COUNTAlt = 1;
   public static final int COUNTNext = 2;
   public static final int COUNTMain = 3;
   public static final int COUNTSub = 4;
   public static final int COUNTExtra = 5;
   public static final double VALUE = 100.0;
   public final Random random;
   public final int[] countArray = new int[5];
   public final int[] countArrayAlt = new int[5];
   public double value = 1.0;

   public NetComponent16(Random random) {
      this.random = random;
   }

   public void apply(double d) {
      this.value = 1.0 + (this.random.nextDouble() * 2.0 - 1.0) * Math.clamp(d, 0.0, 50.0) / 100.0;
      Arrays.fill(this.countArray, 0);
      Arrays.fill(this.countArrayAlt, 0);
   }

   public double getDouble() {
      return this.value;
   }

   public boolean matches(int i, double d) {
      if (d <= 0.0) {
         this.countArray[i] = 0;
         return false;
      } else if (d >= 100.0) {
         return true;
      } else if (this.countArray[i] >= 2) {
         this.countArray[i] = 0;
         this.countArrayAlt[i] = 1;
         return false;
      } else {
         double dVal = Math.min(0.95, d / 100.0 * this.value * (this.countArray[i] == 1 ? 2.0 : 1.0));
         boolean flag = this.countArrayAlt[i] >= (int)Math.ceil(200.0 / (d * this.value)) - 1;
         boolean flag2 = flag || this.random.nextDouble() < dVal;
         this.countArray[i] = flag2 ? this.countArray[i] + 1 : 0;
         this.countArrayAlt[i] = flag2 ? 0 : this.countArrayAlt[i] + 1;
         return flag2;
      }
   }

   public static double computeDouble(double d, double e, double f, int i) {
      double dVal = d * Math.clamp((f - 0.85) / 0.15, 0.0, 1.0);
      double dVal2 = i >= 0 && i < 10 ? e * (1.0 - i / 10.0) : 0.0;
      return Math.min(90.0, Math.max(0.0, dVal + dVal2));
   }

   public boolean matches(double d) {
      return d > 0.0 && this.random.nextDouble() * 100.0 < d;
   }

   public double computeDouble(double d, double e) {
      return d + this.random.nextDouble() * (e - d);
   }

   public int computeInt(int i, int j) {
      int num = Math.min(i, j);
      int num2 = Math.max(i, j);
      return num + this.random.nextInt(num2 - num + 1);
   }

   public int computeInt(double d, double e, int i) {
      double dVal = Math.min(d, e);
      double dVal2 = Math.max(d, e);
      double dVal3 = Math.max(100.0, (dVal + this.random.nextDouble() * (dVal2 - dVal)) * this.value);
      int num = (int)Math.ceil(dVal3 / 50.0);
      if (i > 0) {
         num += this.random.nextInt(2 * i + 1) - i;
      }

      return Math.max(2, num);
   }

   public double computeDouble(double d, double e, double f) {
      double dVal = Math.min(e, f);
      return dVal <= 0.0 ? 0.0 : Math.clamp(d * 0.9 + this.random.nextGaussian() * e * 0.25, -dVal, dVal);
   }

   public double computeDoubleNext(double d, double e, double f) {
      double dVal = Math.min(e, f);
      double dVal2 = Math.max(e, f);
      double dVal3 = (dVal + dVal2) / 2.0;
      double dVal4 = dVal2 - dVal;
      if (dVal4 <= 0.0) {
         return dVal;
      }

      double dVal5 = Double.isNaN(d) ? dVal3 : Math.clamp(d, dVal, dVal2);
      return Math.clamp(dVal3 + (dVal5 - dVal3) * 0.72 + this.random.nextGaussian() * dVal4 * 0.16, dVal, dVal2);
   }

   public double getDoubleAlt() {
      return 0.03 + this.random.nextDouble() * 0.12;
   }

   public double computeDoubleAlt(double d, double e) {
      double dVal = this.random.nextBoolean() ? 0.05 + this.random.nextDouble() * 0.15 : -(0.1 + this.random.nextDouble() * 0.2);
      return 1.0 + dVal * e / Math.max(1.0, d);
   }

   public double computeDoubleAlt(double d, double e, double f) {
      double dVal = f / Math.max(0.5, f - e);
      return (this.random.nextBoolean() ? 1.0 : -1.0) * (d * dVal + 0.05 + this.random.nextDouble() * 0.15);
   }
}
