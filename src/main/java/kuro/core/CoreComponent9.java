package kuro.core;

import kuro.neo.pathing.actions.CoarseMoveRates;
import kuro.neo.pathing.actions.MeasuredMotion;

public final class CoreComponent9 {
   public static final double ap = MeasuredMotion.REF.getDoubleAlt() + 2 / CoarseMoveRates.REF.getDouble();
   public static final int aq = 2;

   public static final double getDouble() {
      return ap;
   }
}
