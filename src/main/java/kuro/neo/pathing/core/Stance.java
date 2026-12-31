package kuro.neo.pathing.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Stance {
   @NotNull
   public static final Stance.Companion REF = new Stance.Companion();
   public final int count;
   public final int countAlt;
   public final int countNext;
   public static final double VALUE = 1.0E-6;

   public Stance(int i, int j, int k) {
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
   }

   public final int getIntExtra() {
      return this.count;
   }

   public final int getIntSub() {
      return this.countAlt;
   }

   public final int getInt() {
      return this.countNext;
   }

   @NotNull
   public final Stance computeAlt(int i, int j, int k) {
      return new Stance(this.count + i, this.countAlt + j, this.countNext + k);
   }

   @NotNull
   @Override
   public String toString() {
      return "(" + this.count + ", " + this.countAlt + ", " + this.countNext + ")";
   }

   public final int getIntMain() {
      return this.count;
   }

   public final int getIntNext() {
      return this.countAlt;
   }

   public final int getIntAlt() {
      return this.countNext;
   }

   @NotNull
   public final Stance compute(int i, int j, int k) {
      return new Stance(i, j, k);
   }

   public static Stance compute(Stance arg, int i, int j, int k, int l, Object object) {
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
      } else if (!(object instanceof Stance stance)) {
         return false;
      } else if (this.count != stance.count) {
         return false;
      } else {
         return this.countAlt != stance.countAlt ? false : this.countNext == stance.countNext;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final Stance compute(@NotNull Vec3d vec3d, boolean bl) {
         Intrinsics.checkNotNullParameter(vec3d, "");
         return new Stance((int)Math.floor(vec3d.x), bl ? (int)Math.floor(vec3d.y - 1.0E-6) + 1 : (int)Math.floor(vec3d.y + 1.0E-6), (int)Math.floor(vec3d.z));
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
