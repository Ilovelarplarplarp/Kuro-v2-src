package kuro.neo.lambda.config.blocks;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.RotationMode2;
import org.jetbrains.annotations.NotNull;

public class SmoothRotationConfig implements RotationConfig {
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   @NotNull
   public final RotationMode2 ref;
   public final int count;
   public final int countAlt;

   public SmoothRotationConfig(double d, double e, double f, @NotNull RotationMode2 arg, int i, int j) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.ref = arg;
      this.count = i;
      this.countAlt = j;
      if (!(Math.abs(this.getDoubleAlt()) <= Double.MAX_VALUE) || !(this.getDoubleAlt() > 0.0)) {
         boolean flag = false;
         String str = "turnSpeed must be finite and positive: " + this.getDoubleAlt();
         throw new IllegalArgumentException(str.toString());
      }

      if (!(Math.abs(this.getDoubleNext()) <= Double.MAX_VALUE) || !(this.getDoubleNext() > 0.0)) {
         boolean flag2 = false;
         String str2 = "turnAcceleration must be finite and positive: " + this.getDoubleNext();
         throw new IllegalArgumentException(str2.toString());
      }

      if (!(Math.abs(this.getDouble()) <= Double.MAX_VALUE) || !(this.getDouble() >= 0.0)) {
         boolean flag3 = false;
         String str3 = "turnNoise must be finite and non-negative: " + this.getDouble();
         throw new IllegalArgumentException(str3.toString());
      }

      if (this.getIntAlt() < 0) {
         boolean flag4 = false;
         String str4 = "keepTicks must be non-negative: " + this.getIntAlt();
         throw new IllegalArgumentException(str4.toString());
      }

      if (this.getInt() < 0) {
         boolean flag5 = false;
         String str5 = "decayTicks must be non-negative: " + this.getInt();
         throw new IllegalArgumentException(str5.toString());
      }

      if (this.get() == RotationMode2.REF) {
         boolean flag6 = false;
         String str6 = "RotationMode.Silent cannot steer movement; use Sync or Lock";
         throw new IllegalArgumentException(str6.toString());
      }
   }

   public SmoothRotationConfig(double d, double e, double f, RotationMode2 arg, int i, int j, int k, DefaultConstructorMarker defaultConstructorMarker) {
      this(d, e, f, ((k & 8) != 0 ? RotationMode2.REFAlt : arg), ((k & 16) != 0 ? 0 : i), ((k & 32) != 0 ? 0 : j));
   }

   @Override
   public double getDoubleAlt() {
      return this.value;
   }

   @Override
   public double getDoubleNext() {
      return this.valueAlt;
   }

   @Override
   public double getDouble() {
      return this.valueNext;
   }

   @NotNull
   @Override
   public RotationMode2 get() {
      return this.ref;
   }

   @Override
   public int getIntAlt() {
      return this.count;
   }

   @Override
   public int getInt() {
      return this.countAlt;
   }
}
