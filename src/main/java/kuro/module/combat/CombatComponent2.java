package kuro.module.combat;

import java.util.Objects;
import java.util.Random;

public final class CombatComponent2 {
   public static final int COUNT = 0;
   public static final int COUNTAlt = 1;
   public static final int COUNTNext = 2;
   public static final long LONGVAL = 1200L;
   public static final long LONGVALAlt = 3200L;
   public static final long LONGVALNext = 30000L;
   public static final long LONGVALMain = 90000L;
   public static final long LONGVALSub = 1200L;
   public static final double VALUE = 0.4;
   public final Random random;
   public boolean flag;
   public int count;
   public int countAlt;
   public boolean flagAlt = true;
   public int countNext;
   public int countMain = 7;
   public int countSub;
   public int countExtra = 75;
   public boolean flagNext;
   public double value;
   public double valueAlt;
   public double valueNext;
   public long longVal;
   public long longValAlt;
   public long longValNext;
   public long longValMain;
   public int countCore;
   public int countAux;
   public double valueMain = 0.06;
   public double valueSub;

   public CombatComponent2(Random random) {
      this.random = Objects.requireNonNull(random, "random");
   }

   public void update() {
      this.flag = false;
      this.count = 0;
      this.countAlt = 0;
      this.flagAlt = true;
      this.countNext = 0;
      this.countMain = 7;
      this.countSub = 0;
      this.countExtra = 75;
      this.flagNext = false;
      this.value = 0.0;
      this.valueAlt = 0.0;
      this.valueNext = 0.0;
      this.longVal = 0L;
      this.longValAlt = 0L;
      this.longValNext = 0L;
      this.longValMain = 0L;
      this.countCore = 0;
      this.countAux = 0;
      this.valueMain = 0.06;
      this.valueSub = 0.0;
   }

   public long computeLong(int i, double d, double e) {
      double dVal = Math.max(1.0, Math.min(d, e));
      double dVal2 = Math.max(dVal, Math.max(d, e));

      return switch (i) {
         case 0 -> 1000L / this.computeInt(dVal, dVal2);
         case 1 -> this.computeLong(this.computeInt(dVal, dVal2));
         default -> this.computeLong(dVal, dVal2);
      };
   }

   public int computeInt(double d, double e) {
      int num = Math.max(1, (int)Math.round(d));
      int num2 = Math.max(num, (int)Math.round(e));
      return num2 == num ? num : num + this.random.nextInt(num2 - num + 1);
   }

   public long computeLong(int i) {
      long longVal2 = 1000L / Math.max(1, i);
      if (!this.flag) {
         if (this.random.nextInt(4) == 0) {
            this.flag = true;
            this.countAlt = 1 + this.random.nextInt(5);
         } else if (this.random.nextInt(10) == 0) {
            this.flag = true;
            this.countAlt = 5 + this.random.nextInt(10);
         }
      }

      if (this.flag && ++this.count >= this.countAlt) {
         this.count = 0;
         this.flag = false;
      }

      if (!this.flag && this.random.nextInt(48) % (this.flagAlt ? 6 : 10) == 0) {
         longVal2 += 40 + this.random.nextInt(45);
      }

      if (this.flagAlt) {
         if (++this.countNext >= this.countMain) {
            this.countExtra = 75 + this.random.nextInt(125);
            this.flagAlt = false;
            this.countNext = 0;
         }

         return longVal2 + (this.random.nextInt(5) == 3 ? 50L : 25L);
      } else {
         if (++this.countSub >= this.countExtra) {
            this.flagAlt = true;
            this.countMain = 7 + this.random.nextInt(8);
            this.countSub = 0;
         }

         return longVal2;
      }
   }

   public long computeLong(double d, double e) {
      long longVal2 = System.currentTimeMillis();
      if (!this.flagNext) {
         this.flagNext = true;
         this.valueAlt = computeDouble(d, e) + (this.random.nextDouble() * 2.0 - 1.0) * 0.75;
         this.valueAlt = computeDouble(this.valueAlt, d, e);
         this.value = computeDouble(this.valueAlt + this.getDouble() * 0.25, d, e);
         this.longVal = longVal2;
         this.longValNext = longVal2 + this.computeLong(1200L, 3200L);
         this.longValMain = longVal2 + this.computeLong(30000L, 90000L);
      }

      long longVal3 = longVal2 - this.longVal;
      if (longVal3 >= 1200L) {
         this.valueNext = Math.max(0.0, this.valueNext - 0.004 * (Math.min(5000L, longVal3) / 10.0));
         this.countCore = this.random.nextDouble() < 0.7 ? 2 + this.random.nextInt(4) : 0;
         this.valueMain = 0.03 + this.random.nextDouble() * 0.06;
         this.valueSub = this.random.nextDouble() * 0.04;
      }

      if (++this.countAux > 80 + this.random.nextInt(120)) {
         this.valueMain = 0.03 + this.random.nextDouble() * 0.06;
         this.valueSub = this.random.nextDouble() * 0.04;
         this.countAux = 0;
      }

      if (longVal2 >= this.longValNext) {
         this.value = this.value + (0.25 * (this.valueAlt - this.value) + 0.45 * this.getDouble());
         if (this.random.nextDouble() < 0.03) {
            this.value = this.value + (this.random.nextDouble() - 0.5) * 1.2;
         }

         this.value = computeDouble(this.value, d, e);
         this.longValNext = longVal2 + this.computeLong(1200L, 3200L);
      }

      if (longVal2 >= this.longValMain) {
         this.valueAlt = computeDouble(computeDouble(d, e) + (this.random.nextDouble() * 2.0 - 1.0) * 0.75, d, e);
         this.longValMain = longVal2 + this.computeLong(30000L, 90000L);
      }

      boolean flag2 = this.countCore > 0;
      double dVal = this.value;
      if (flag2) {
         dVal *= 1.0 + 0.05 * (0.4 + 0.8 * this.random.nextDouble());
         this.countCore--;
      }

      dVal *= 1.0 - Math.min(0.4, this.valueNext);
      dVal = computeDouble(dVal, d, e);
      double dVal2 = 1000.0 / dVal * Math.exp(0.24 * this.getDouble());
      dVal2 += this.random.nextInt(36);
      if (flag2) {
         dVal2 += this.random.nextInt(15);
      }

      if (this.longValAlt > 0L && this.random.nextDouble() < this.valueMain) {
         dVal2 = this.longValAlt + this.random.nextInt(7) - 3L;
      }

      if (this.random.nextDouble() < 0.07) {
         dVal2 *= 0.7 + this.random.nextDouble() * 0.2;
      }

      double dVal3 = Math.min(0.04 + 0.12 * this.valueNext + this.valueSub, 0.18);
      if (this.random.nextDouble() < dVal3) {
         dVal2 += 50 + this.random.nextInt(101);
      }

      this.valueNext = Math.min(0.4, this.valueNext + 0.015);
      this.longVal = longVal2;
      this.longValAlt = (long)Math.max(1.0, Math.min(dVal2, 2.147483647E9));
      return this.longValAlt;
   }

   public static double computeDouble(double d, double e) {
      return (d + e) * 0.5;
   }

   public static double computeDouble(double d, double e, double f) {
      return Math.max(e, Math.min(f, d));
   }

   public double getDouble() {
      double dVal = 0.0;

      for (int num = 0; num < 6; num++) {
         dVal += this.random.nextDouble();
      }

      return (dVal - 3.0) * 1.22474487139;
   }

   public long computeLong(long l, long m) {
      return l + this.random.nextInt((int)(m - l + 1L));
   }
}
