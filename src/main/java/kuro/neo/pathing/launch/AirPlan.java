package kuro.neo.pathing.launch;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.MovementKeys;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AirPlan {
   @NotNull
   public static final AirPlan.Companion REF = new AirPlan.Companion();
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final int count;
   public final int countAlt;
   public final double valueSub;
   public static final double VALUE = 0.1;
   @NotNull
   public static final double[] VALUEARRAY;

   public AirPlan(double d, double e, double f, double g, int i, int j, double h) {
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.valueMain = g;
      this.count = i;
      this.countAlt = j;
      this.valueSub = h;
   }

   @Nullable
   public final MovementKeys compute(@NotNull MovementSimulationState arg, double d, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      int num = this.count - i + 2;
      if (num <= 0) {
         return null;
      }

      double dVal = REF.computeDouble(num);
      int num2 = RangesKt.coerceIn(this.countAlt - i + 1, 0, num);
      double dVal2 = 0.0;
      int num3 = 1;
      if (num3 <= num2) {
         while (true) {
            dVal2 += REF.computeDouble(num - num3 + 1);
            if (num3 == num2) {
               break;
            }

            num3++;
         }
      }

      double dVal3 = arg.getVec3d().x + arg.getVec3dNext().x * dVal + this.valueSub * this.valueNext * dVal2;
      double dVal4 = arg.getVec3d().z + arg.getVec3dNext().z * dVal + this.valueSub * this.valueMain * dVal2;
      double dVal5 = this.value - dVal3;
      double dVal6 = this.valueAlt - dVal4;
      double dVal7 = HorizontalPoint3.computeDouble(dVal5, dVal6);
      if (dVal7 <= 0.1) {
         return null;
      }

      double dVal8 = num2 >= 1 ? this.valueSub * this.valueNext : 0.0;
      double dVal9 = num2 >= 1 ? this.valueSub * this.valueMain : 0.0;
      double dVal10 = Math.toRadians(d);
      double dVal11 = Math.sin(dVal10);
      double dVal12 = Math.cos(dVal10);
      double dVal13 = 0.0;
      double dVal14 = 0.0;
      boolean flag = false;
      double[] dValArr = VALUEARRAY;
      int num4 = 0;

      for (int num5 = dValArr.length; num4 < num5; num4++) {
         double dVal15 = dValArr[num4];
         double[] dValArr2 = VALUEARRAY;
         int num6 = 0;

         for (int num7 = dValArr2.length; num6 < num7; num6++) {
            double dVal16 = dValArr2[num6];
            double dVal17 = dVal16 * dVal12 - dVal15 * dVal11;
            double dVal18 = dVal15 * dVal12 + dVal16 * dVal11;
            double dVal19 = HorizontalPoint3.computeDouble(dVal17, dVal18);
            if (dVal19 > 1.0E-9) {
               dVal17 /= dVal19;
               dVal18 /= dVal19;
            }

            double dVal20 = dVal19 <= 1.0E-9 ? 0.0 : (dVal15 > 0.0 ? this.valueSub : 0.01959999994337558);
            double dVal21 = dVal5 - dVal * (dVal20 * dVal17 - dVal8);
            double dVal22 = dVal6 - dVal * (dVal20 * dVal18 - dVal9);
            double dVal23 = HorizontalPoint3.computeDouble(dVal21, dVal22);
            if (dVal23 < dVal7 - 1.0E-9) {
               dVal7 = dVal23;
               dVal13 = dVal15;
               dVal14 = dVal16;
               flag = true;
            }
         }
      }

      return flag ? new MovementKeys(dVal13, dVal14) : null;
   }

   static {
      double[] dValArr = new double[]{-1.0, 0.0, 1.0};
      VALUEARRAY = dValArr;
   }

   public static final class Companion {
      public Companion() {
      }

      @Nullable
      public final AirPlan compute(@NotNull Stance arg, @NotNull Stance arg2, @NotNull LaunchSolution arg3, double d) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         double dVal = arg2.getIntExtra() - arg.getIntExtra();
         double dVal2 = arg2.getInt() - arg.getInt();
         double dVal3 = HorizontalPoint3.computeDouble(dVal, dVal2);
         if (dVal3 <= 1.0E-9) {
            return null;
         }

         double dVal4 = dVal / dVal3;
         double dVal5 = dVal2 / dVal3;
         return new AirPlan(
            arg2.getIntExtra() + 0.5 - dVal5 * d,
            arg2.getInt() + 0.5 + dVal4 * d,
            dVal4,
            dVal5,
            arg3.getIntNext(),
            arg3.getInt(),
            arg3.checkAlt() ? 0.02547999919623134 : 0.01959999994337558
         );
      }

      public final double computeDouble(int i) {
         double dVal6 = 0.0;
         double dVal7 = 0.0;
         dVal7 = 1.0;

         for (int num = 0; num < i; num++) {
            boolean flag = false;
            dVal6 += dVal7;
            dVal7 *= 0.91F;
         }

         return dVal6;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
