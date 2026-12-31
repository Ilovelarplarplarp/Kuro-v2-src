package kuro.core.net;

public final class NetComponent4 {
   public static final double VALUE = 0.92;
   public static final double VALUEAlt = 0.999;
   public static final double VALUENext = 60.0;
   public double value;
   public double valueAlt;
   public double valueNext;
   public double valueMain;
   public double valueSub;
   public double valueExtra;
   public double valueCore;
   public double valueAux;
   public double value_8;
   public double value_9;
   public double value_10;
   public double value_11;
   public double value_12;
   public double value_13;
   public double value_14;
   public double value_15;
   public boolean flag;
   public int count;
   public int countAlt;
   public int countNext;
   public boolean flagAlt;

   public void updateAlt() {
      this.value = this.valueAlt = 0.0;
      this.valueNext = this.valueMain = 0.0;
      this.valueSub = this.valueExtra = 0.0;
      this.valueCore = this.valueAux = 0.0;
      this.value_8 = this.value_9 = 0.0;
      this.value_10 = this.value_11 = 0.0;
      this.value_12 = this.value_13 = 0.0;
      this.value_14 = this.value_15 = 0.0;
      this.flag = false;
      this.count = this.countAlt = this.countNext = 0;
      this.flagAlt = false;
   }

   public void apply(boolean bl, boolean bl2, boolean bl3, double d, double e, double f) {
      if (bl && bl2 && !this.flag) {
         this.value = this.value * 0.92 + 1.0;
         this.valueAlt = this.valueAlt * 0.92 + 1.0;
      }

      this.flag = bl2;
      if (bl) {
         this.value_11 = Math.min(60.0, this.value_11 * 0.999 + 1.0);
         this.value_10 = this.value_10 + ((bl3 ? 1.0 : 0.0) - this.value_10) / this.value_11;
         if (Math.abs(e) > 0.03) {
            this.value_13 = Math.min(60.0, this.value_13 * 0.999 + 1.0);
            double dVal = Math.clamp(e * 4.0, -1.0, 1.0);
            this.value_12 = this.value_12 + (dVal - this.value_12) / this.value_13;
         }

         this.value_15 = Math.min(60.0, this.value_15 * 0.999 + 1.0);
         this.value_14 = this.value_14 + (Math.clamp(f, -0.4, 0.4) - this.value_14) / this.value_15;
      } else {
         this.value_11 *= 0.999;
         this.value_10 = this.value_10 + (0.25 - this.value_10) * 0.0010000000000000009;
         this.value_13 *= 0.999;
         this.value_12 *= 0.999;
         this.value_15 *= 0.999;
         this.value_14 *= 0.999;
      }

      if (this.count > 0) {
         if (bl3 && d > 0.25) {
            this.applyNext(true);
            this.count = 0;
         } else if (--this.count == 0) {
            this.applyNext(false);
         }
      }

      if (this.countAlt > 0 && --this.countAlt == 0) {
         this.applyMain(false);
      }

      if (this.countNext > 0 && --this.countNext == 0 && this.flagAlt) {
         this.apply(true);
      }
   }

   public void update() {
      if (this.count > 0) {
         this.applyNext(false);
      }

      if (this.countAlt > 0) {
         this.applyMain(false);
      }

      this.count = 3;
      this.countAlt = 14;
   }

   public void applyAlt(boolean bl) {
      this.valueCore = this.valueCore * 0.92 + (bl ? 1.0 : 0.0);
      this.valueAux = this.valueAux * 0.92 + 1.0;
      if (this.countAlt > 0) {
         this.countAlt = 0;
         this.applyMain(true);
      }

      if (this.countNext > 0) {
         this.countNext = 0;
         if (this.flagAlt) {
            this.apply(false);
         }
      }
   }

   public void applySub(boolean bl) {
      if (this.countNext > 0 && this.flagAlt) {
         this.apply(true);
      }

      this.countNext = 5;
      this.flagAlt = bl;
   }

   public void updateNext() {
      this.value *= 0.92;
      this.valueAlt = this.valueAlt * 0.92 + 1.0;
   }

   public void applyNext(boolean bl) {
      this.valueNext = this.valueNext * 0.92 + (bl ? 1.0 : 0.0);
      this.valueMain = this.valueMain * 0.92 + 1.0;
   }

   public void applyMain(boolean bl) {
      this.value_8 = this.value_8 * 0.92 + (bl ? 1.0 : 0.0);
      this.value_9 = this.value_9 * 0.92 + 1.0;
   }

   public void apply(boolean bl) {
      this.valueSub = this.valueSub * 0.92 + (bl ? 1.0 : 0.0);
      this.valueExtra = this.valueExtra * 0.92 + 1.0;
   }

   public static double computeDouble(double d, double e, double f, double g) {
      return (d + f * g) / (e + g);
   }

   public double getDoubleExtra() {
      return computeDouble(this.value, this.valueAlt, 0.5, 3.0);
   }

   public double getDoubleNext() {
      return this.valueAlt;
   }

   public double getDoubleAlt() {
      return computeDouble(this.valueNext, this.valueMain, 0.5, 4.0);
   }

   public double getDoubleSub() {
      return this.valueMain;
   }

   public double getDouble_11() {
      return computeDouble(this.valueSub, this.valueExtra, 0.2, 4.0);
   }

   public double getDouble() {
      return this.valueExtra;
   }

   public double getDoubleMain() {
      return computeDouble(this.valueCore, this.valueAux, 0.3, 4.0);
   }

   public double getDouble_12() {
      return this.valueAux;
   }

   public double getDoubleCore() {
      return computeDouble(this.value_8, this.value_9, 0.5, 4.0);
   }

   public double getDouble_13() {
      return this.value_9;
   }

   public double getDouble_10() {
      return this.value_11 < 20.0 ? 0.25 : Math.clamp(this.value_10, 0.0, 1.0);
   }

   public double getDoubleExt() {
      return this.value_13 < 30.0 ? 0.0 : Math.clamp(this.value_12, -1.0, 1.0);
   }

   public double getDoubleAux() {
      return this.value_13;
   }

   public double getDoubleEx() {
      return this.value_15 < 20.0 ? 0.0 : this.value_14;
   }
}
