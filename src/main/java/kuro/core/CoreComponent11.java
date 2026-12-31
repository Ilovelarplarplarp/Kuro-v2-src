package kuro.core;

import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.CoarseMoveRates;
import kuro.neo.pathing.actions.MeasuredMotion;

public final class CoreComponent11 {
   public static final double bA = MeasuredMotion.REF.getDoubleSub() / MeasuredMotion.REF.getDouble_12();
   public static final double bB = CoarseMoveRates.REF.getDouble();
   public static final double bC = bB * bA;
   public static final double bD = 0.6;

   public static final double computeDouble(double d, double e) {
      double dVal = d * RangesKt.coerceIn(e, -1.0, 1.0);
      return dVal <= 0.0 ? 0.0 : dVal * bA;
   }

   public static final double computeDouble(double d, double e, double f) {
      if (f <= 0.0) {
         return 0.0;
      }

      double dVal = e / f;
      double dVal2 = RangesKt.coerceIn(d / bB, 0.0, 1.0);
      return dVal * dVal2 * 0.6;
   }

   public static final double getDouble() {
      return bC;
   }
}
