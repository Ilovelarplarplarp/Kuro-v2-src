package kuro.neo.pathing.physics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.MouseHand;
import kuro.neo.lambda.interaction.managers.rotating.MouseLook;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Turning {
   @NotNull
   public static final Turning.Companion REF = new Turning.Companion();
   public final double value;
   @Nullable
   public final MouseLook ref;
   @Nullable
   public final MouseHand.Limits refAlt;
   @Deprecated
   public static final double VALUE = 1.0E-6;
   @Deprecated
   public static final long LONGVAL = 2685821657736338717L;
   @Deprecated
   public static final long LONGVALAlt = -7046029254386353131L;

   public Turning(double d, @Nullable MouseLook arg, @Nullable MouseHand.Limits arg2) {
      this.value = d;
      this.ref = arg;
      this.refAlt = arg2;
   }

   public Turning(double d, MouseLook arg, MouseHand.Limits arg2, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(d, ((i & 2) != 0 ? null : arg), ((i & 4) != 0 ? null : arg2));
   }

   public final boolean check() {
      return this.refAlt == null || this.refAlt.getDoubleSub() == 0.0 && this.refAlt.getDoubleNext() >= 2.0 * this.refAlt.getDoubleAlt();
   }

   public final double getDouble() {
      return this.value;
   }

   @NotNull
   public final Rotation compute(@NotNull MovementSimulationState arg, @NotNull Rotation arg2, double d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Rotation rot = arg.getNext();
      MouseLook mouseLook = this.ref;
      MouseHand.Limits limits = this.refAlt;
      if (mouseLook != null && limits != null) {
         if (mouseLook.matches(rot, arg2) && Math.hypot(arg.getMain().getDoubleNext(), arg.getMain().getDouble()) <= limits.getDoubleNext()) {
            return rot;
         }

         double dVal = Math.min(d, this.value);
         double dVal2 = Rotation.REF.computeDouble(arg2.getDoubleNext() - rot.getDoubleNext());
         double dVal3 = arg2.getDouble() - rot.getDouble();
         double dVal4 = Math.min(dVal, limits.getDoubleNext() + Math.abs(arg.getMain().getDoubleNext()));
         double dVal5 = Math.min(dVal, limits.getDoubleNext() + Math.abs(arg.getMain().getDouble()));
         if (Math.abs(dVal2) <= dVal4 && Math.abs(dVal3) <= dVal5) {
            return mouseLook.compute(rot, new Rotation(rot.getDoubleNext() + dVal2, arg2.getDouble()));
         }

         double dVal6 = RangesKt.coerceAtLeast(
            Math.min(dVal, limits.getDoubleAlt() + limits.getDoubleSub() * MouseHand.REF.computeDouble(this.computeLong(arg))),
            Math.min(mouseLook.getDoubleNext(), dVal)
         );
         Rotation rot2 = MouseHand.REF.compute(dVal2, dVal3, arg.getMain().getDoubleNext(), arg.getMain().getDouble(), dVal6, limits.getDoubleNext());
         Rotation rot3 = mouseLook.compute(
            rot, MathKt.roundToInt(rot2.getDoubleNext() / mouseLook.getDoubleNext()), MathKt.roundToInt(rot2.getDouble() / mouseLook.getDoubleNext())
         );
         return this.compute(rot, rot3, dVal);
      } else {
         double dVal7 = Math.min(this.value, d);
         double dVal8 = RangesKt.coerceIn(arg2.getDouble() - rot.getDouble(), -dVal7, dVal7);
         Rotation rot4 = new Rotation(
            rot.getDoubleNext() + RangesKt.coerceIn(Rotation.REF.computeDouble(arg2.getDoubleNext() - rot.getDoubleNext()), -dVal7, dVal7),
            dVal8 == 0.0 ? rot.getDouble() : rot.getDouble() + dVal8
         );
         if (mouseLook != null) {
            Rotation rot5 = mouseLook.compute(rot, rot4);
            if (rot5 != null) {
               return rot5;
            }
         }

         return rot4;
      }
   }

   public static Rotation compute(Turning arg, MovementSimulationState arg2, Rotation arg3, double d, int i, Object object) {
      if ((i & 4) != 0) {
         d = Double.POSITIVE_INFINITY;
      }

      return arg.compute(arg2, arg3, d);
   }

   @NotNull
   public final Rotation compute(@NotNull MovementSimulationState arg, double d, double e) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.compute(arg, new Rotation(d, arg.getNext().getDouble()), e);
   }

   public static Rotation compute(Turning arg, MovementSimulationState arg2, double d, double e, int i, Object object) {
      if ((i & 4) != 0) {
         e = Double.POSITIVE_INFINITY;
      }

      return arg.compute(arg2, d, e);
   }

   public final boolean matches(@NotNull Rotation arg, @NotNull Rotation arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      double dVal;
      if (this.ref != null) {
         MouseLook mouseLook = this.ref;
         boolean flag = false;
         dVal = mouseLook.getDoubleNext() / 2;
      } else {
         dVal = 1.0E-6;
      }

      double dVal2 = dVal;
      return Math.abs(Rotation.REF.computeDouble(arg2.getDoubleNext() - arg.getDoubleNext())) <= dVal2 && Math.abs(arg2.getDouble() - arg.getDouble()) <= dVal2;
   }

   public final Rotation compute(Rotation arg, Rotation arg2, double d) {
      return !(Math.abs(d) <= Double.MAX_VALUE)
         ? arg2
         : new Rotation(
            arg.getDoubleNext() + RangesKt.coerceIn(Rotation.REF.computeDouble(arg2.getDoubleNext() - arg.getDoubleNext()), -d, d),
            arg.getDouble() + RangesKt.coerceIn(arg2.getDouble() - arg.getDouble(), -d, d)
         );
   }

   public final long computeLong(MovementSimulationState arg) {
      long longVal = 2685821657736338717L;
      long[] longValArr = new long[]{
         Double.doubleToRawLongBits(arg.getVec3d().x),
         Double.doubleToRawLongBits(arg.getVec3d().y),
         Double.doubleToRawLongBits(arg.getVec3d().z),
         Double.doubleToRawLongBits(arg.getNext().getDoubleNext()),
         Double.doubleToRawLongBits(arg.getNext().getDouble())
      };
      long[] longValArr2 = longValArr;
      int num = 0;

      for (int num2 = longValArr2.length; num < num2; num++) {
         long longVal2 = longValArr2[num];
         longVal = (longVal ^ longVal2) * -7046029254386353131L;
      }

      return longVal;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
