package kuro.neo.lambda.interaction.managers.rotating;

import java.util.SplittableRandom;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MouseHand {
   @NotNull
   public static final MouseHand.Companion REF = new MouseHand.Companion();
   public final long longVal;
   @NotNull
   public MouseHand.Motion ref;
   public static final long LONGVAL = -7046029254386353131L;

   public MouseHand(long l) {
      this.longVal = l;
      this.ref = new MouseHand.Motion(0.0, 0.0, 0.0, 0.0, 15, null);
   }

   @NotNull
   public final MouseHand.Motion get() {
      return this.ref;
   }

   @NotNull
   public final MouseHand.Step compute(@NotNull Rotation arg, @NotNull Rotation arg2, @NotNull MouseLook arg3, @NotNull MouseHand.Limits arg4, long l) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      if (arg3.matches(arg, arg2) && Math.hypot(this.ref.getDoubleCore(), this.ref.getDoubleAlt()) <= arg4.getDoubleNext()) {
         return new MouseHand.Step(0, 0, new MouseHand.Motion(0.0, 0.0, 0.0, 0.0, 15, null));
      }

      double dVal = RangesKt.coerceAtLeast(
         arg4.getDoubleAlt() + arg4.getDoubleSub() * REF.computeDouble(this.longVal * -7046029254386353131L + l), arg3.getDoubleNext()
      );
      Rotation rot = REF.compute(
         Rotation.REF.computeDouble(arg2.getDoubleNext() - arg.getDoubleNext()),
         arg2.getDouble() - arg.getDouble(),
         this.ref.getDoubleCore(),
         this.ref.getDoubleAlt(),
         dVal,
         arg4.getDoubleNext()
      );
      double dVal2 = rot.getDoubleNext() / arg3.getDoubleNext() + this.ref.getDoubleAux();
      double dVal3 = rot.getDouble() / arg3.getDoubleNext() + this.ref.getDouble();
      int num = MathKt.roundToInt(dVal2);
      int num2 = MathKt.roundToInt(dVal3);
      return new MouseHand.Step(
         arg3.checkMain() ? -num : num,
         arg3.checkAlt() ? -num2 : num2,
         new MouseHand.Motion(rot.getDoubleNext(), rot.getDouble(), dVal2 - num, dVal3 - num2)
      );
   }

   public final void apply(@NotNull MouseHand.Step arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.ref = arg.getAlt();
   }

   public final void update() {
      this.ref = new MouseHand.Motion(0.0, 0.0, 0.0, 0.0, 15, null);
   }

   @JvmStatic
   @NotNull
   public static final Rotation compute(double d, double e, double f, double g, double h, double i) {
      return REF.compute(d, e, f, g, h, i);
   }

   @JvmStatic
   public static final double computeDouble(long l) {
      return REF.computeDouble(l);
   }

   public static final class Companion {
      public Companion() {
      }

      @JvmStatic
      @NotNull
      public final Rotation compute(double d, double e, double f, double g, double h, double i) {
         double dVal = Math.hypot(d, e);
         double dVal2 = i * (Math.sqrt(2.0 * dVal / i + 0.25) - 0.5);
         double dVal3 = Math.min(h, Math.min(dVal2, dVal));
         double dVal4 = dVal == 0.0 ? 0.0 : dVal3 * d / dVal;
         double dVal5 = dVal == 0.0 ? 0.0 : dVal3 * e / dVal;
         double dVal6 = dVal4 - f;
         double dVal7 = dVal5 - g;
         double dVal8 = Math.hypot(dVal6, dVal7);
         if (dVal8 > i) {
            dVal4 = f + dVal6 * i / dVal8;
            dVal5 = g + dVal7 * i / dVal8;
         }

         return new Rotation(dVal4, dVal5);
      }

      @JvmStatic
      public final double computeDouble(long l) {
         SplittableRandom splittableRandom = new SplittableRandom(l);
         double dVal9 = 1.0 - splittableRandom.nextDouble();
         double dVal10 = splittableRandom.nextDouble();
         return Math.sqrt(-2.0 * Math.log(dVal9)) * Math.cos((Math.PI * 2) * dVal10);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Limits {
      public final double value;
      public final double valueAlt;
      public final double valueNext;

      public Limits(double d, double e, double f) {
         this.value = d;
         this.valueAlt = e;
         this.valueNext = f;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final double getDoubleNext() {
         return this.valueAlt;
      }

      public final double getDoubleSub() {
         return this.valueNext;
      }

      public final double getDouble() {
         return this.value;
      }

      public final double getDoubleExtra() {
         return this.valueAlt;
      }

      public final double getDoubleMain() {
         return this.valueNext;
      }

      @NotNull
      public final MouseHand.Limits compute(double d, double e, double f) {
         return new MouseHand.Limits(d, e, f);
      }

      public static MouseHand.Limits compute(MouseHand.Limits arg, double d, double e, double f, int i, Object object) {
         if ((i & 1) != 0) {
            d = arg.value;
         }

         if ((i & 2) != 0) {
            e = arg.valueAlt;
         }

         if ((i & 4) != 0) {
            f = arg.valueNext;
         }

         return arg.compute(d, e, f);
      }

      @NotNull
      @Override
      public String toString() {
         return "Limits(speed=" + this.value + ", acceleration=" + this.valueAlt + ", noise=" + this.valueNext + ")";
      }

      @Override
      public int hashCode() {
         int num = Double.hashCode(this.value);
         num = num * 31 + Double.hashCode(this.valueAlt);
         return num * 31 + Double.hashCode(this.valueNext);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof MouseHand.Limits limits)) {
            return false;
         } else if (Double.compare(this.value, limits.value) != 0) {
            return false;
         } else {
            return Double.compare(this.valueAlt, limits.valueAlt) != 0 ? false : Double.compare(this.valueNext, limits.valueNext) == 0;
         }
      }
   }

   public static final class Motion {
      public final double value;
      public final double valueAlt;
      public final double valueNext;
      public final double valueMain;

      public Motion(double d, double e, double f, double g) {
         this.value = d;
         this.valueAlt = e;
         this.valueNext = f;
         this.valueMain = g;
      }

      public Motion(double d, double e, double f, double g, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(((i & 1) != 0 ? 0.0 : d), ((i & 2) != 0 ? 0.0 : e), ((i & 4) != 0 ? 0.0 : f), ((i & 8) != 0 ? 0.0 : g));
      }

      public final double getDoubleCore() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }

      public final double getDoubleAux() {
         return this.valueNext;
      }

      public final double getDouble() {
         return this.valueMain;
      }

      public final double getDoubleExtra() {
         return this.value;
      }

      public final double getDoubleMain() {
         return this.valueAlt;
      }

      public final double getDoubleNext() {
         return this.valueNext;
      }

      public final double getDoubleSub() {
         return this.valueMain;
      }

      @NotNull
      public final MouseHand.Motion compute(double d, double e, double f, double g) {
         return new MouseHand.Motion(d, e, f, g);
      }

      public static MouseHand.Motion compute(MouseHand.Motion arg, double d, double e, double f, double g, int i, Object object) {
         if ((i & 1) != 0) {
            d = arg.value;
         }

         if ((i & 2) != 0) {
            e = arg.valueAlt;
         }

         if ((i & 4) != 0) {
            f = arg.valueNext;
         }

         if ((i & 8) != 0) {
            g = arg.valueMain;
         }

         return arg.compute(d, e, f, g);
      }

      @NotNull
      @Override
      public String toString() {
         return "Motion(velocityX=" + this.value + ", velocityY=" + this.valueAlt + ", carryX=" + this.valueNext + ", carryY=" + this.valueMain + ")";
      }

      @Override
      public int hashCode() {
         int num = Double.hashCode(this.value);
         num = num * 31 + Double.hashCode(this.valueAlt);
         num = num * 31 + Double.hashCode(this.valueNext);
         return num * 31 + Double.hashCode(this.valueMain);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof MouseHand.Motion motion)) {
            return false;
         } else if (Double.compare(this.value, motion.value) != 0) {
            return false;
         } else if (Double.compare(this.valueAlt, motion.valueAlt) != 0) {
            return false;
         } else {
            return Double.compare(this.valueNext, motion.valueNext) != 0 ? false : Double.compare(this.valueMain, motion.valueMain) == 0;
         }
      }

      public Motion() {
         this(0.0, 0.0, 0.0, 0.0, 15, null);
      }
   }

   public static final class Step {
      public final int count;
      public final int countAlt;
      @NotNull
      public final MouseHand.Motion ref;

      public Step(int i, int j, @NotNull MouseHand.Motion arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.count = i;
         this.countAlt = j;
         this.ref = arg;
      }

      public final int getIntAlt() {
         return this.count;
      }

      public final int getInt() {
         return this.countAlt;
      }

      @NotNull
      public final MouseHand.Motion getAlt() {
         return this.ref;
      }

      public final int getIntNext() {
         return this.count;
      }

      public final int getIntMain() {
         return this.countAlt;
      }

      @NotNull
      public final MouseHand.Motion get() {
         return this.ref;
      }

      @NotNull
      public final MouseHand.Step compute(int i, int j, @NotNull MouseHand.Motion arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new MouseHand.Step(i, j, arg);
      }

      public static MouseHand.Step compute(MouseHand.Step arg, int i, int j, MouseHand.Motion arg2, int k, Object object) {
         if ((k & 1) != 0) {
            i = arg.count;
         }

         if ((k & 2) != 0) {
            j = arg.countAlt;
         }

         if ((k & 4) != 0) {
            arg2 = arg.ref;
         }

         return arg.compute(i, j, arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Step(dx=" + this.count + ", dy=" + this.countAlt + ", motion=" + this.ref + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         num = num * 31 + Integer.hashCode(this.countAlt);
         return num * 31 + this.ref.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof MouseHand.Step step)) {
            return false;
         } else if (this.count != step.count) {
            return false;
         } else {
            return this.countAlt != step.countAlt ? false : Intrinsics.areEqual(this.ref, step.ref);
         }
      }
   }
}
