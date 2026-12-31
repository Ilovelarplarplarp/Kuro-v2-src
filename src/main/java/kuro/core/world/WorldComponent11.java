package kuro.core.world;

public class WorldComponent11 extends WorldComponent9<double[]> {
   public final double[] valueArray;
   public double[] valueArrayAlt;

   public WorldComponent11(String string, String string2, double d, double e, double f, double g) {
      super(string, string2);
      this.valueArray = compute(new double[]{d, e, f, g});
      this.valueArrayAlt = (double[])this.valueArray.clone();
   }

   public WorldComponent11(String string, String string2) {
      this(string, string2, 0.25, 0.1, 0.25, 1.0);
   }

   public double[] get() {
      return this.valueArrayAlt;
   }

   @Override
   public double[] getObject() {
      return this.get();
   }

   public void apply(double[] ds) {
      this.valueArrayAlt = compute(ds);
      this.applyAlt(this.valueArrayAlt);
   }

   public void apply(double d, double e, double f, double g) {
      this.apply(new double[]{d, e, f, g});
   }

   public double[] getAlt() {
      return (double[])this.valueArray.clone();
   }

   public void update() {
      this.apply((double[])this.valueArray.clone());
   }

   public double getDoubleAlt() {
      return this.valueArrayAlt[0];
   }

   public double getDouble() {
      return this.valueArrayAlt[1];
   }

   public double getDoubleNext() {
      return this.valueArrayAlt[2];
   }

   public double getDoubleMain() {
      return this.valueArrayAlt[3];
   }

   public double computeDouble(double d) {
      return computeDouble(this.valueArrayAlt, d);
   }

   public static double computeDouble(double[] ds, double d) {
      if (ds != null && ds.length >= 4) {
         if (d <= 0.0) {
            return 0.0;
         }

         if (d >= 1.0) {
            return 1.0;
         }

         double dVal = 0.0;
         double dVal2 = 1.0;
         double dVal3 = d;

         for (int num = 0; num < 24; num++) {
            dVal3 = (dVal + dVal2) * 0.5;
            double dVal4 = 1.0 - dVal3;
            double dVal5 = 3.0 * dVal4 * dVal4 * dVal3 * ds[0] + 3.0 * dVal4 * dVal3 * dVal3 * ds[2] + dVal3 * dVal3 * dVal3;
            if (dVal5 < d) {
               dVal = dVal3;
            } else {
               dVal2 = dVal3;
            }
         }

         double dVal6 = 1.0 - dVal3;
         double dVal7 = 3.0 * dVal6 * dVal6 * dVal3 * ds[1] + 3.0 * dVal6 * dVal3 * dVal3 * ds[3] + dVal3 * dVal3 * dVal3;
         return Math.max(0.0, dVal7);
      } else {
         return Math.max(0.0, Math.min(1.0, d));
      }
   }

   public static double[] compute(double[] ds) {
      return ds != null && ds.length >= 4
         ? new double[]{computeDouble(ds[0], 0.0, 1.0), computeDouble(ds[1], -0.25, 1.5), computeDouble(ds[2], 0.0, 1.0), computeDouble(ds[3], -0.25, 1.5)}
         : new double[]{0.25, 0.1, 0.25, 1.0};
   }

   public static double computeDouble(double d, double e, double f) {
      return Math.max(e, Math.min(f, d));
   }
}
