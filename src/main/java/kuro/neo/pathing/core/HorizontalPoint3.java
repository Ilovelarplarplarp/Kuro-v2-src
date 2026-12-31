package kuro.neo.pathing.core;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HorizontalPoint3 {
   public static final double VALUE = 1.0E-9;

   @NotNull
   public static final HorizontalPoint2 compute(@NotNull HorizontalPoint2 arg, @NotNull Via arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return HorizontalPoint2.compute(arg, arg.getDoubleExtra() + arg2.getDoubleNext(), 0.0, arg.getDouble() + arg2.getDoubleAlt(), 2, null);
   }

   public static final double computeDouble(double d, double e) {
      return Math.sqrt(d * d + e * e);
   }

   @NotNull
   public static final HorizontalPoint2 compute(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new HorizontalPoint2(arg.getIntExtra() + 0.5, arg.getIntSub(), arg.getInt() + 0.5);
   }

   public static final double computeDouble(@NotNull HorizontalPoint2 arg, @NotNull HorizontalPoint2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return Math.hypot(arg2.getDoubleExtra() - arg.getDoubleExtra(), arg2.getDouble() - arg.getDouble());
   }

   public static final double computeDoubleAlt(@NotNull HorizontalPoint2 arg, @NotNull HorizontalPoint2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return Math.toDegrees(Math.atan2(arg2.getDouble() - arg.getDouble(), arg2.getDoubleExtra() - arg.getDoubleExtra())) - 90.0;
   }

   @NotNull
   public static final Pair<Double, Double> computePair(double d) {
      double dVal = Math.toRadians(d + 90.0);
      return TuplesKt.to(Math.cos(dVal), Math.sin(dVal));
   }

   public static final double computeDouble(@NotNull HorizontalPoint2 arg, @NotNull HorizontalPoint2 arg2, double d, double e) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      double dVal = arg2.getDoubleExtra() - arg.getDoubleExtra();
      double dVal2 = arg2.getDouble() - arg.getDouble();
      double dVal3 = Math.hypot(dVal, dVal2);
      return dVal3 <= 1.0E-9 ? 0.0 : ((d - arg.getDoubleExtra()) * dVal + (e - arg.getDouble()) * dVal2) / dVal3;
   }

   @Nullable
   public static final Pair<Double, Double> computePair(@NotNull HorizontalPoint2 arg, @NotNull HorizontalPoint2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      double dVal = Math.hypot(arg2.getDoubleExtra() - arg.getDoubleExtra(), arg2.getDouble() - arg.getDouble());
      return dVal <= 1.0E-9 ? null : TuplesKt.to((arg2.getDoubleExtra() - arg.getDoubleExtra()) / dVal, (arg2.getDouble() - arg.getDouble()) / dVal);
   }

   @NotNull
   public static final HorizontalPoint2 compute(@NotNull HorizontalPoint2 arg, @NotNull HorizontalPoint2 arg2, double d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      double dVal = computeDouble(arg, arg2);
      if (dVal <= 1.0E-9) {
         return arg;
      }

      double dVal2 = d / dVal;
      return new HorizontalPoint2(
         arg.getDoubleExtra() + (arg2.getDoubleExtra() - arg.getDoubleExtra()) * dVal2,
         arg.getDoubleSub(),
         arg.getDouble() + (arg2.getDouble() - arg.getDouble()) * dVal2
      );
   }

   public static final double computeDouble(double d, double e, double f, double g) {
      double dVal = computeDouble(d, e);
      double dVal2 = computeDouble(f, g);
      return !(dVal <= 1.0E-9) && !(dVal2 <= 1.0E-9) ? (d * f + e * g) / (dVal * dVal2) : 0.0;
   }
}
