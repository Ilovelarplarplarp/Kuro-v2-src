package kuro.neo.pathing.search;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class Publication {
   public final long dv;
   @NotNull
   public final ValueAnchor3 dw;
   @NotNull
   public final ValueAnchor3 dx;
   @NotNull
   public final MotionPlanResult.Success dy;

   public Publication(long l, @NotNull ValueAnchor3 arg, @NotNull ValueAnchor3 arg2, @NotNull MotionPlanResult.Success arg3) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      this.dv = l;
      this.dw = arg;
      this.dx = arg2;
      this.dy = arg3;
   }

   public final long getLong() {
      return this.dv;
   }

   @NotNull
   public final ValueAnchor3 get() {
      return this.dw;
   }

   @NotNull
   public final ValueAnchor3 getNext() {
      return this.dx;
   }

   @NotNull
   public final MotionPlanResult.Success getAlt() {
      return this.dy;
   }

   @NotNull
   public final ValueAnchor3 compute(int i) {
      ValueAnchor3 valueAnchor3 = this.dx;

      while (true) {
         ValueAnchor3 valueAnchor32 = valueAnchor3.getSub();
         if (valueAnchor32 == null || valueAnchor32 == this.dw || valueAnchor32.getInt() < i) {
            return valueAnchor3;
         }

         valueAnchor3 = valueAnchor32;
      }
   }
}
