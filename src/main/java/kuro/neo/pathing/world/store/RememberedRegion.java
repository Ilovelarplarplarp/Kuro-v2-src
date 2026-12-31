package kuro.neo.pathing.world.store;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RememberedRegion {
   @NotNull
   public static final RememberedRegion.Companion xX = new RememberedRegion.Companion();
   public final int xY;
   public final int xZ;
   public final int ya;
   public final int yb;
   @NotNull
   public final RememberedRegion.Chunk[] yc;
   public static final int yd = 0;
   public static final int ye = 3;
   public static final int yf = 32;
   public static final int yg = 1024;

   public RememberedRegion(int i, int j, int k, int l, @NotNull RememberedRegion.Chunk[] args) {
      super();
      Intrinsics.checkNotNullParameter(args, "");
      this.xY = i;
      this.xZ = j;
      this.ya = k;
      this.yb = l;
      this.yc = args;
   }

   public final int getInt() {
      return this.xY;
   }

   public final int getIntAlt() {
      return this.xZ;
   }

   @Nullable
   public final RememberedRegion.Chunk compute(int i, int j) {
      return i >> 5 == this.xY && j >> 5 == this.xZ ? this.yc[(i & 31) << 5 | j & 31] : null;
   }

   public final void apply(@NotNull Function3<? super Integer, ? super Integer, ? super RememberedRegion.Chunk, Unit> function3) {
      Intrinsics.checkNotNullParameter(function3, "");
      boolean flag = false;

      for (int num = 0; num < 1024; num++) {
         RememberedRegion.Chunk chunk = this.compute(num);
         if (chunk != null) {
            RememberedRegion.Chunk chunk2 = chunk;
            function3.invoke((this.getInt() << 5) + (num >>> 5), (this.getIntAlt() << 5) + (num & 31), chunk2);
         }
      }
   }

   @Nullable
   public final RememberedRegion.Chunk compute(int i) {
      return this.yc[i];
   }

   @Nullable
   public final Integer computeInteger(@NotNull RememberedRegion.Chunk arg, int i, int j) {
      Intrinsics.checkNotNullParameter(arg, "");

      for (int num = this.yb - 1; -1 < num; num--) {
         if (arg.computeInt(i, num, j) != 0) {
            return num + this.ya;
         }
      }

      return null;
   }

   public final int computeInt(int i) {
      return (i >>> 8) + this.ya;
   }

   public static final class Chunk {
      @NotNull
      public final long[] yh;
      @NotNull
      public final String[] yi;
      @NotNull
      public final Map<String, int[]> yj;
      public final long yk;

      public Chunk(@NotNull long[] ls, @NotNull String[] strings, @NotNull Map<String, int[]> map, long l) {
         super();
         Intrinsics.checkNotNullParameter(ls, "");
         Intrinsics.checkNotNullParameter(strings, "");
         Intrinsics.checkNotNullParameter(map, "");
         this.yh = ls;
         this.yi = strings;
         this.yj = map;
         this.yk = l;
      }

      @NotNull
      public final String[] get() {
         return this.yi;
      }

      @NotNull
      public final Map<String, int[]> getMap() {
         return this.yj;
      }

      public final long getLong() {
         return this.yk;
      }

      public final int computeInt(int i, int j, int k) {
         int num = i << 1 | k << 5 | j << 9;
         return (int)(this.yh[num >>> 6] >>> (num & 63) & 3L);
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public final int computeInt(int i, int j, int k) {
         return i | k << 4 | j << 8;
      }

      public final int computeIntAlt(int i) {
         return i & 15;
      }

      public final int computeInt(int i) {
         return i >>> 4 & 15;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
