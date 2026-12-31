package kuro.core.world;

public class WorldComponent7 extends WorldComponent9<WorldComponent7.Entry> {
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public double valueMain;
   public double valueSub;

   public WorldComponent7(String string, double d, double e, double f, double g, double h) {
      super(string);
      this.value = d;
      this.valueAlt = e;
      this.valueNext = h;
      this.valueMain = this.computeDouble(f);
      this.valueSub = this.computeDouble(g);
      if (this.valueMain > this.valueSub) {
         this.valueSub = this.valueMain;
      }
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

   public WorldComponent7.Entry get() {
      return new WorldComponent7.Entry(this.valueMain, this.valueSub);
   }

   @Override
   public WorldComponent7.Entry getObject() {
      return this.get();
   }

   public void apply(WorldComponent7.Entry arg) {
      if (arg != null) {
         this.valueMain = this.computeDouble(arg.valueAltAlt());
         this.valueSub = this.computeDouble(arg.getDouble());
         if (this.valueMain > this.valueSub) {
            this.valueSub = this.valueMain;
         }

         this.applyAlt(this.get());
      }
   }

   public double getDouble() {
      return this.valueMain;
   }

   public double getDoubleMain() {
      return this.valueSub;
   }

   public void apply(double d) {
      this.valueMain = this.computeDouble(d);
      if (this.valueMain > this.valueSub) {
         this.valueSub = this.valueMain;
      }

      this.applyAlt(this.get());
   }

   public void applyAlt(double d) {
      this.valueSub = this.computeDouble(d);
      if (this.valueSub < this.valueMain) {
         this.valueMain = this.valueSub;
      }

      this.applyAlt(this.get());
   }

   public double getDoubleNext() {
      return this.value;
   }

   public double getDoubleAlt() {
      return this.valueAlt;
   }

   public double getDoubleExtra() {
      return this.valueNext;
   }

   public double getDoubleSub() {
      return this.valueMain >= this.valueSub ? this.valueMain : this.valueMain + Math.random() * (this.valueSub - this.valueMain);
   }

   public int getInt() {
      return (int)Math.round(this.getDoubleSub());
   }

   public record Entry(double value, double valueAlt) {

      public double valueAltAlt() {
         return this.value;
      }

      public double getDouble() {
         return this.valueAlt;
      }
   }
}
