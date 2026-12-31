package kuro.neo.pathing.world.snapshot;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SimulationSnapshotBounds {
   @NotNull
   public static final SimulationSnapshotBounds.Companion wf = new SimulationSnapshotBounds.Companion();
   public final int wg;
   public final int wh;
   public final int wi;
   public final int wj;
   public final int wk;
   public final int wl;
   public static final int wm = 4;
   public static final int wn = 2;

   public SimulationSnapshotBounds(int i, int j, int k, int l, int m, int n) {
      this.wg = i;
      this.wh = j;
      this.wi = k;
      this.wj = l;
      this.wk = m;
      this.wl = n;
      if (this.wg > this.wj || this.wh > this.wk || this.wi > this.wl) {
         boolean flag = false;
         String str = "Invalid snapshot bounds: " + this;
         throw new IllegalArgumentException(str.toString());
      }
   }

   public final int getIntAux() {
      return this.wg;
   }

   public final int getIntExt() {
      return this.wh;
   }

   public final int getIntMain() {
      return this.wi;
   }

   public final int getInt_11() {
      return this.wj;
   }

   public final int getIntAlt() {
      return this.wk;
   }

   public final int getIntSub() {
      return this.wl;
   }

   public final boolean matches(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.matches(blockPos.getX(), blockPos.getY(), blockPos.getZ());
   }

   public final boolean matches(int i, int j, int k) {
      int num = this.wg;
      if (i <= this.wj ? num <= i : false) {
         num = this.wh;
         if (j <= this.wk ? num <= j : false) {
            num = this.wi;
            if (k <= this.wl ? num <= k : false) {
               return true;
            }
         }
      }

      return false;
   }

   @NotNull
   public final IntRange getIntRange() {
      return new IntRange(this.wh + 2, this.wk - 4);
   }

   public final int getInt() {
      return this.wg;
   }

   public final int getIntEx() {
      return this.wh;
   }

   public final int getIntExtra() {
      return this.wi;
   }

   public final int getInt_10() {
      return this.wj;
   }

   public final int getIntNext() {
      return this.wk;
   }

   public final int getIntCore() {
      return this.wl;
   }

   @NotNull
   public final SimulationSnapshotBounds compute(int i, int j, int k, int l, int m, int n) {
      return new SimulationSnapshotBounds(i, j, k, l, m, n);
   }

   public static SimulationSnapshotBounds compute(SimulationSnapshotBounds arg, int i, int j, int k, int l, int m, int n, int o, Object object) {
      if ((o & 1) != 0) {
         i = arg.wg;
      }

      if ((o & 2) != 0) {
         j = arg.wh;
      }

      if ((o & 4) != 0) {
         k = arg.wi;
      }

      if ((o & 8) != 0) {
         l = arg.wj;
      }

      if ((o & 16) != 0) {
         m = arg.wk;
      }

      if ((o & 32) != 0) {
         n = arg.wl;
      }

      return arg.compute(i, j, k, l, m, n);
   }

   @NotNull
   @Override
   public String toString() {
      return "SimulationSnapshotBounds(minX="
         + this.wg
         + ", minY="
         + this.wh
         + ", minZ="
         + this.wi
         + ", maxX="
         + this.wj
         + ", maxY="
         + this.wk
         + ", maxZ="
         + this.wl
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.wg);
      num = num * 31 + Integer.hashCode(this.wh);
      num = num * 31 + Integer.hashCode(this.wi);
      num = num * 31 + Integer.hashCode(this.wj);
      num = num * 31 + Integer.hashCode(this.wk);
      return num * 31 + Integer.hashCode(this.wl);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof SimulationSnapshotBounds simulationSnapshotBounds)) {
         return false;
      } else if (this.wg != simulationSnapshotBounds.wg) {
         return false;
      } else if (this.wh != simulationSnapshotBounds.wh) {
         return false;
      } else if (this.wi != simulationSnapshotBounds.wi) {
         return false;
      } else if (this.wj != simulationSnapshotBounds.wj) {
         return false;
      } else {
         return this.wk != simulationSnapshotBounds.wk ? false : this.wl == simulationSnapshotBounds.wl;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
