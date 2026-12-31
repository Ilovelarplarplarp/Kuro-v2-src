package kuro.neo.pathing.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PathingSection {
   @NotNull
   public static final PathingSection.Companion REF = new PathingSection.Companion();
   public final int count;
   public final int countAlt;
   public final int countNext;

   public PathingSection(int i, int j, int k) {
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
   }

   public final int getIntMain() {
      return this.count;
   }

   public final int getInt() {
      return this.countAlt;
   }

   public final int getIntNext() {
      return this.countNext;
   }

   public final int getIntExtra() {
      return this.count;
   }

   public final int getIntAlt() {
      return this.countAlt;
   }

   public final int getIntSub() {
      return this.countNext;
   }

   @NotNull
   public final PathingSection compute(int i, int j, int k) {
      return new PathingSection(i, j, k);
   }

   public static PathingSection compute(PathingSection arg, int i, int j, int k, int l, Object object) {
      if ((l & 1) != 0) {
         i = arg.count;
      }

      if ((l & 2) != 0) {
         j = arg.countAlt;
      }

      if ((l & 4) != 0) {
         k = arg.countNext;
      }

      return arg.compute(i, j, k);
   }

   @NotNull
   @Override
   public String toString() {
      return "PathingSection(x=" + this.count + ", y=" + this.countAlt + ", z=" + this.countNext + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.count);
      num = num * 31 + Integer.hashCode(this.countAlt);
      return num * 31 + Integer.hashCode(this.countNext);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof PathingSection pathingSection)) {
         return false;
      } else if (this.count != pathingSection.count) {
         return false;
      } else {
         return this.countAlt != pathingSection.countAlt ? false : this.countNext == pathingSection.countNext;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final PathingSection compute(@NotNull VoxelPos arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new PathingSection(arg.getIntExtra() >> 4, arg.getIntAlt() >> 4, arg.getInt() >> 4);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
