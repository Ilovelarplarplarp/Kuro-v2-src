package kuro.neo.lambda.interaction.managers.rotating;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MouseLook {
   @NotNull
   public static final MouseLook.Companion REF = new MouseLook.Companion();
   public final double value;
   public final boolean flag;
   public final boolean flagAlt;
   public static final float AMOUNT = 0.15F;

   public MouseLook(double d, boolean bl, boolean bl2) {
      this.value = d;
      this.flag = bl;
      this.flagAlt = bl2;
   }

   public MouseLook(double d, boolean bl, boolean bl2, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(d, ((i & 2) != 0 ? false : bl), ((i & 4) != 0 ? false : bl2));
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final boolean checkMain() {
      return this.flag;
   }

   public final boolean checkAlt() {
      return this.flagAlt;
   }

   public final double getDoubleNext() {
      return (float)this.value * 0.15F;
   }

   @NotNull
   public final Rotation compute(@NotNull Rotation arg, int i, int j) {
      Intrinsics.checkNotNullParameter(arg, "");
      double dVal = i * this.value;
      double dVal2 = j * this.value;
      float fVal = arg.getFloatAlt() + (float)(this.flag ? -dVal : dVal) * 0.15F;
      float fVal2 = RangesKt.coerceIn((arg.getFloat() + (float)(this.flagAlt ? -dVal2 : dVal2) * 0.15F) % 360.0F, -90.0F, 90.0F);
      return new Rotation(fVal, fVal2);
   }

   public final int computeIntAlt(double d) {
      int num = MathKt.roundToInt(d / this.getDoubleNext());
      boolean flag2 = false;
      return this.flag ? -num : num;
   }

   public final int computeInt(double d) {
      int num = MathKt.roundToInt(d / this.getDoubleNext());
      boolean flag2 = false;
      return this.flagAlt ? -num : num;
   }

   @NotNull
   public final Rotation compute(@NotNull Rotation arg, @NotNull Rotation arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.compute(
         arg, this.computeIntAlt(Rotation.REF.computeDouble(arg2.getDoubleNext() - arg.getDoubleNext())), this.computeInt(arg2.getDouble() - arg.getDouble())
      );
   }

   public final boolean matches(@NotNull Rotation arg, @NotNull Rotation arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return Math.abs(Rotation.REF.computeDouble(arg2.getDoubleNext() - arg.getDoubleNext())) <= this.getDoubleNext() / 2
         && Math.abs(arg2.getDouble() - arg.getDouble()) <= this.getDoubleNext() / 2;
   }

   public final double getDouble() {
      return this.value;
   }

   public final boolean check() {
      return this.flag;
   }

   public final boolean checkNext() {
      return this.flagAlt;
   }

   @NotNull
   public final MouseLook compute(double d, boolean bl, boolean bl2) {
      return new MouseLook(d, bl, bl2);
   }

   public static MouseLook compute(MouseLook arg, double d, boolean bl, boolean bl2, int i, Object object) {
      if ((i & 1) != 0) {
         d = arg.value;
      }

      if ((i & 2) != 0) {
         bl = arg.flag;
      }

      if ((i & 4) != 0) {
         bl2 = arg.flagAlt;
      }

      return arg.compute(d, bl, bl2);
   }

   @NotNull
   @Override
   public String toString() {
      return "MouseLook(factor=" + this.value + ", invertX=" + this.flag + ", invertY=" + this.flagAlt + ")";
   }

   @Override
   public int hashCode() {
      int num = Double.hashCode(this.value);
      num = num * 31 + Boolean.hashCode(this.flag);
      return num * 31 + Boolean.hashCode(this.flagAlt);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof MouseLook mouseLook)) {
         return false;
      } else if (Double.compare(this.value, mouseLook.value) != 0) {
         return false;
      } else {
         return this.flag != mouseLook.flag ? false : this.flagAlt == mouseLook.flagAlt;
      }
   }

   @JvmStatic
   public static final double computeDouble(double d, boolean bl) {
      return REF.computeDouble(d, bl);
   }

   public static final class Companion {
      public Companion() {
      }

      @JvmStatic
      public final double computeDouble(double d, boolean bl) {
         double dVal = d * 0.6F + 0.2F;
         double dVal2 = dVal * dVal * dVal;
         return bl ? dVal2 : dVal2 * 8.0;
      }

      public static double computeDouble(MouseLook.Companion arg, double d, boolean bl, int i, Object object) {
         if ((i & 2) != 0) {
            bl = false;
         }

         return arg.computeDouble(d, bl);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
