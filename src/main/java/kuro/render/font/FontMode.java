package kuro.render.font;

public enum FontMode {
   aAA {
      @Override
      public double computeDouble(double d) {
         return d;
      }
   },
   aAB {
      @Override
      public double computeDouble(double d) {
         return 1.0 - Math.cos(d * Math.PI / 2.0);
      }
   },
   aAC {
      @Override
      public double computeDouble(double d) {
         return Math.sin(d * Math.PI / 2.0);
      }
   },
   aAD {
      @Override
      public double computeDouble(double d) {
         return -(Math.cos(Math.PI * d) - 1.0) / 2.0;
      }
   },
   aAE {
      @Override
      public double computeDouble(double d) {
         return Math.pow(d, 3.0);
      }
   },
   aAF {
      @Override
      public double computeDouble(double d) {
         return 1.0 - Math.pow(1.0 - d, 3.0);
      }
   },
   aAG {
      @Override
      public double computeDouble(double d) {
         return d < 0.5 ? 4.0 * Math.pow(d, 3.0) : 1.0 - Math.pow(-2.0 * d + 2.0, 3.0) / 2.0;
      }
   },
   aAH {
      @Override
      public double computeDouble(double d) {
         return Math.pow(d, 2.0);
      }
   },
   aAI {
      @Override
      public double computeDouble(double d) {
         return 1.0 - (1.0 - d) * (1.0 - d);
      }
   },
   aAJ {
      @Override
      public double computeDouble(double d) {
         return d < 0.5 ? 8.0 * Math.pow(d, 4.0) : 1.0 - Math.pow(-2.0 * d + 2.0, 4.0) / 2.0;
      }
   },
   aAK {
      @Override
      public double computeDouble(double d) {
         return d < 0.5
            ? (1.0 - Math.sqrt(1.0 - Math.pow(2.0 * d, 2.0))) / 2.0
            : (Math.sqrt(1.0 - Math.pow(-2.0 * d + 2.0, 2.0)) + 1.0) / 2.0;
      }
   },
   aAL {
      @Override
      public double computeDouble(double d) {
         double overshoot = 1.70158;
         double scale = overshoot + 1.0;
         return 1.0 + scale * Math.pow(d - 1.0, 3.0) + overshoot * Math.pow(d - 1.0, 2.0);
      }
   };

   public abstract double computeDouble(double d);
}
