package kuro.neo.lambda.interaction.managers.rotating;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Rotation {
   @NotNull
   public static final Rotation.Companion REF = new Rotation.Companion();
   public final double value;
   public final double valueAlt;
   @NotNull
   public static final Rotation REFAlt = new Rotation(0.0, 0.0);

   public Rotation(double d, double e) {
      this.value = d;
      this.valueAlt = e;
   }

   public final double getDoubleNext() {
      return this.value;
   }

   public final double getDouble() {
      return this.valueAlt;
   }

   public Rotation(float f, float g) {
      this((double)f, (double)g);
   }

   public final float getFloatAlt() {
      return (float)this.value;
   }

   public final float getFloat() {
      return (float)this.valueAlt;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final double getDoubleMain() {
      return this.valueAlt;
   }

   @NotNull
   public final Rotation compute(double d, double e) {
      return new Rotation(d, e);
   }

   public static Rotation compute(Rotation arg, double d, double e, int i, Object object) {
      if ((i & 1) != 0) {
         d = arg.value;
      }

      if ((i & 2) != 0) {
         e = arg.valueAlt;
      }

      return arg.compute(d, e);
   }

   @NotNull
   @Override
   public String toString() {
      return "Rotation(yaw=" + this.value + ", pitch=" + this.valueAlt + ")";
   }

   @Override
   public int hashCode() {
      int num = Double.hashCode(this.value);
      return num * 31 + Double.hashCode(this.valueAlt);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof Rotation rot)) {
         return false;
      } else {
         return Double.compare(this.value, rot.value) != 0 ? false : Double.compare(this.valueAlt, rot.valueAlt) == 0;
      }
   }

   @JvmStatic
   public static final double computeDouble(float f) {
      return REF.computeDouble(f);
   }

   @JvmStatic
   public static final double computeDouble(double d) {
      return REF.computeDouble(d);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final Rotation get() {
         return Rotation.REFAlt;
      }

      @JvmStatic
      public final double computeDouble(float f) {
         return this.computeDouble((double)f);
      }

      @JvmStatic
      public final double computeDouble(double d) {
         double dVal = d % 360.0;
         if (dVal >= 180.0) {
            dVal -= 360.0;
         }

         if (dVal < -180.0) {
            dVal += 360.0;
         }

         return dVal;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
