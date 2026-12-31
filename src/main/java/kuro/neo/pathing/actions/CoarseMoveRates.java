package kuro.neo.pathing.actions;

import kotlin.ranges.RangesKt;
import kuro.neo.pathing.launch.BallisticProfile;
import org.jetbrains.annotations.NotNull;

public final class CoarseMoveRates {
   @NotNull
   public static final CoarseMoveRates REF = new CoarseMoveRates();
   public static final double VALUE = BallisticProfile.REF.get().computeDoubleNext(true);
   public static final double VALUEAlt = 0.6F;
   public static final double VALUENext = 2.0;
   public static final double VALUEMain = 1.0 / BallisticProfile.REF.get().getDouble_10();
   public static final int COUNT = 12;
   @NotNull
   public static final double[] VALUEARRAY;

   public final double getDouble() {
      return VALUE;
   }

   public final double computeDouble(double d) {
      if (d >= 1.0) {
         return 1.0;
      }

      double dVal = BallisticProfile.REF.get().getDouble_11();
      return (1.0 - dVal * d) / (1.0 - dVal);
   }

   public final double getDoubleNext() {
      return MeasuredMotion.REF.getDoubleAux();
   }

   public final double getDoubleMain() {
      return VALUEMain;
   }

   public final double getDoubleAlt() {
      return MeasuredMotion.REF.getDoubleExt();
   }

   public final double computeDouble(int i) {
      return MeasuredMotion.REF.computeDoubleAlt(i);
   }

   public final double computeDoubleAlt(int i) {
      return VALUEARRAY[RangesKt.coerceIn(i, 1, 12)];
   }

   static {
      double[] dValArr = new double[13];
      double[] dValArr2 = dValArr;
      boolean flag = false;
      double dVal = 0.0;
      double dVal2 = 0.0;
      int num = 0;
      int num2 = 1;

      while (num2 <= 12) {
         num++;
         dVal = BallisticProfile.REF.get().computeDouble(dVal);

         for (dVal2 += dVal; num2 <= 12 && dVal2 >= num2; num2++) {
            dValArr2[num2] = num;
         }
      }

      VALUEARRAY = dValArr;
   }
}
