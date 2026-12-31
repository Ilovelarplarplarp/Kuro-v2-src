package kuro.neo.pathing.coarse;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.core.HorizontalPoint3;
import org.jetbrains.annotations.NotNull;

public final class HeuristicCaps {
   @NotNull
   public static final HeuristicCaps.Companion REF = new HeuristicCaps.Companion();
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final double valueSub;

   public HeuristicCaps(double d, double e, double f, double g, double h) {
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.valueMain = g;
      this.valueSub = h;
   }

   public final double computeDouble(int i, int j, int k) {
      int num = Math.abs(i);
      int num2 = Math.abs(k);
      int num3 = Math.min(num, num2);
      int num4 = Math.max(num, num2) - num3;
      double dVal = num3 * this.valueAlt + num4 * this.value;
      double dVal2 = HorizontalPoint3.computeDouble(num, num2) * this.valueSub;
      double dVal3 = Math.max(dVal, dVal2);
      double dVal4 = j > 0 ? j * this.valueNext : (j < 0 ? -j * this.valueMain : 0.0);
      return Math.max(dVal3, dVal4);
   }

   public HeuristicCaps(double d, double e, double f, double g, double h, DefaultConstructorMarker defaultConstructorMarker) {
      this(d, e, f, g, h);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final HeuristicCaps compute(@NotNull List<MotionTemplate> list) {
         Intrinsics.checkNotNullParameter(list, "");
         double dVal = Double.POSITIVE_INFINITY;
         double dVal2 = Double.POSITIVE_INFINITY;
         double dVal3 = Double.POSITIVE_INFINITY;
         double dVal4 = Double.POSITIVE_INFINITY;
         double dVal5 = Double.POSITIVE_INFINITY;

         for (MotionTemplate motionTemplate : list) {
            double dVal6 = Math.hypot(motionTemplate.getInt(), motionTemplate.getIntAlt());
            if (dVal6 > 0.0) {
               dVal5 = Math.min(dVal5, motionTemplate.getDoubleNext() / dVal6);
            }
         }

         for (MotionTemplate motionTemplate2 : list) {
            int num = Math.abs(motionTemplate2.getInt());
            int num2 = Math.abs(motionTemplate2.getIntAlt());
            if (num > 0 && num2 == 0) {
               dVal = Math.min(dVal, motionTemplate2.getDoubleNext() / num);
            } else if (num2 > 0 && num == 0) {
               dVal = Math.min(dVal, motionTemplate2.getDoubleNext() / num2);
            } else if (num == num2 && num > 0) {
               dVal2 = Math.min(dVal2, motionTemplate2.getDoubleNext() / num);
            }

            if (motionTemplate2.getIntNext() > 0) {
               dVal3 = Math.min(dVal3, motionTemplate2.getDoubleNext() / motionTemplate2.getIntNext());
            }

            if (motionTemplate2.getIntNext() < 0) {
               dVal4 = Math.min(dVal4, motionTemplate2.getDoubleNext() / Math.abs(motionTemplate2.getIntNext()));
            }
         }

         dVal = Math.min(dVal, dVal2);
         dVal2 = Math.min(dVal2, 2.0 * dVal);

         for (MotionTemplate motionTemplate3 : list) {
            int num3 = Math.abs(motionTemplate3.getInt());
            int num4 = Math.abs(motionTemplate3.getIntAlt());
            if (num3 != 0 && num4 != 0 && num3 != num4) {
               int num5 = Math.min(num3, num4);
               int num6 = Math.abs(num3 - num4);
               double dVal7 = num5 * dVal2 + num6 * dVal;
               if (Math.abs(dVal7) <= Double.MAX_VALUE && !(dVal7 <= motionTemplate3.getDoubleNext())) {
                  double dVal8 = (motionTemplate3.getDoubleNext() - num6 * dVal) / num5;
                  if (dVal8 >= dVal) {
                     dVal2 = dVal8;
                  } else {
                     double dVal9 = motionTemplate3.getDoubleNext() / (num5 + num6);
                     dVal = dVal9;
                     dVal2 = dVal9;
                  }
               }
            }
         }

         return new HeuristicCaps(
            this.computeDouble(dVal), this.computeDouble(dVal2), this.computeDouble(dVal3), this.computeDouble(dVal4), this.computeDouble(dVal5), null
         );
      }

      public final double computeDouble(double d) {
         return Math.abs(d) <= Double.MAX_VALUE ? d : 0.0;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
