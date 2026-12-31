package kuro.neo.pathing.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MovementKeys {
   @NotNull
   public static final MovementKeys.Companion REF = new MovementKeys.Companion();
   public final double value;
   public final double valueAlt;
   @NotNull
   public static final MovementKeys REFAlt = new MovementKeys(0.0, 0.0);
   @NotNull
   public static final MovementKeys REFNext = new MovementKeys(1.0, 0.0);
   @NotNull
   public static final MovementKeys REFMain = new MovementKeys(1.0, -1.0);
   @NotNull
   public static final MovementKeys REFSub = new MovementKeys(1.0, 1.0);

   public MovementKeys(double d, double e) {
      this.value = d;
      this.valueAlt = e;
   }

   public final double getDoubleMain() {
      return this.value;
   }

   public final double getDouble() {
      return this.valueAlt;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final double getDoubleNext() {
      return this.valueAlt;
   }

   @NotNull
   public final MovementKeys compute(double d, double e) {
      return new MovementKeys(d, e);
   }

   public static MovementKeys compute(MovementKeys arg, double d, double e, int i, Object object) {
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
      return "MovementKeys(forward=" + this.value + ", strafe=" + this.valueAlt + ")";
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
      } else if (!(object instanceof MovementKeys movementKeys)) {
         return false;
      } else {
         return Double.compare(this.value, movementKeys.value) != 0 ? false : Double.compare(this.valueAlt, movementKeys.valueAlt) == 0;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final MovementKeys getAlt() {
         return MovementKeys.REFAlt;
      }

      @NotNull
      public final MovementKeys getMain() {
         return MovementKeys.REFNext;
      }

      @NotNull
      public final MovementKeys getNext() {
         return MovementKeys.REFMain;
      }

      @NotNull
      public final MovementKeys get() {
         return MovementKeys.REFSub;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
