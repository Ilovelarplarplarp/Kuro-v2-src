package kuro.neo.pathing.search;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LegTouch {
   public final int by;
   @NotNull
   public final Stance bz;

   public LegTouch(int i, @NotNull Stance arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.by = i;
      this.bz = arg;
   }

   public final int getIntAlt() {
      return this.by;
   }

   @NotNull
   public final Stance get() {
      return this.bz;
   }

   public final int getInt() {
      return this.by;
   }

   @NotNull
   public final Stance getAlt() {
      return this.bz;
   }

   @NotNull
   public final LegTouch compute(int i, @NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new LegTouch(i, arg);
   }

   public static LegTouch compute(LegTouch arg, int i, Stance arg2, int j, Object object) {
      if ((j & 1) != 0) {
         i = arg.by;
      }

      if ((j & 2) != 0) {
         arg2 = arg.bz;
      }

      return arg.compute(i, arg2);
   }

   @NotNull
   @Override
   public String toString() {
      return "LegTouch(frame=" + this.by + ", waypoint=" + this.bz + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.by);
      return num * 31 + this.bz.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof LegTouch legTouch)) {
         return false;
      } else {
         return this.by != legTouch.by ? false : Intrinsics.areEqual(this.bz, legTouch.bz);
      }
   }
}
