package kuro.core.world;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.DoubleSupplier;
import kuro.event.KuroEvent2;

public class WorldComponent10 extends WorldComponent9<Double> {
   public String text = "";
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public double valueMain;
   public DoubleSupplier doubleSupplier;
   public double valueSub = Double.NaN;
   public long longVal;

   public WorldComponent10 computeAlt(String string) {
      this.text = string == null ? "" : string;
      return this;
   }

   public String getText() {
      return this.text;
   }

   public WorldComponent10(String string, double d, double e, double f, double g) {
      this(string, "", d, e, f, g);
   }

   public WorldComponent10(String string, String string2, double d, double e, double f, double g) {
      super(string, string2);
      double dVal = d;
      double dVal2 = e;
      double dVal3 = f;
      double dVal4;
      double dVal5;
      double dVal6;
      if (dVal < dVal2 && dVal2 < dVal3) {
         dVal4 = dVal;
         dVal5 = dVal3;
         dVal6 = dVal2;
      } else if (dVal2 < dVal && dVal < dVal3) {
         dVal4 = dVal2;
         dVal5 = dVal3;
         dVal6 = dVal;
      } else if (dVal < dVal3 && dVal3 < dVal2) {
         dVal4 = dVal;
         dVal5 = dVal2;
         dVal6 = dVal3;
      } else {
         dVal4 = Math.min(dVal, Math.min(dVal2, dVal3));
         dVal5 = Math.max(dVal, Math.max(dVal2, dVal3));
         dVal6 = dVal >= dVal4 && dVal <= dVal5 ? dVal : (dVal2 >= dVal4 && dVal2 <= dVal5 ? dVal2 : dVal3);
      }

      this.value = dVal4;
      this.valueAlt = dVal5;
      this.valueNext = g;
      this.valueMain = this.computeDouble(dVal6);
   }

   public double computeDouble(double d) {
      if (Double.isNaN(d)) {
         d = this.value;
      }

      d = Math.max(this.value, Math.min(this.valueAlt, d));
      if (this.valueNext > 0.0) {
         d = Math.round(d / this.valueNext) * this.valueNext;
         d = Math.max(this.value, Math.min(this.valueAlt, d));
      }

      return d;
   }

   public void apply(DoubleSupplier doubleSupplier) {
      this.doubleSupplier = doubleSupplier;
   }

   public Double getDoubleMain() {
      if (this.doubleSupplier != null && KuroEvent2.THREADLOCAL.get() != null) {
         double dVal = this.doubleSupplier.getAsDouble();
         if (dVal <= 0.0) {
            return this.valueMain;
         }

         long longVal2 = System.currentTimeMillis();
         if (Double.isNaN(this.valueSub) || longVal2 >= this.longVal) {
            ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
            this.valueSub = this.computeDouble(this.valueMain * (1.0 + threadLocalRandom.nextDouble(-dVal, dVal)));
            this.longVal = longVal2 + 250L + threadLocalRandom.nextInt(500);
         }

         return this.valueSub;
      } else {
         return this.valueMain;
      }
   }

   public void apply(Double double_) {
      if (double_ != null) {
         this.valueMain = this.computeDouble(double_);
         this.valueSub = Double.NaN;
         this.applyAlt(this.valueMain);
      }
   }

   public double getDoubleNext() {
      return this.value;
   }

   public double getDoubleAlt() {
      return this.valueAlt;
   }

   public double getDouble() {
      return this.valueNext;
   }

   public int getInt() {
      return (int)Math.round(this.getDoubleMain());
   }

   public float getFloat() {
      return (float)this.getDoubleMain().doubleValue();
   }

   public long getLong() {
      return Math.round(this.getDoubleMain());
   }

   @Override
   public Double getObject() {
      return this.getDoubleMain();
   }
}
