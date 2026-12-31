package kuro.neo.pathing.coarse;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;

public final class PackedStance {
   @NotNull
   public static final PackedStance REF = new PackedStance();
   public static final int COUNT = 10;
   public static final int COUNTAlt = 26;
   public static final int COUNTNext = 1;
   public static final int COUNTMain = 27;
   public static final int COUNTSub = 53;
   public static final int COUNTExtra = 512;
   public static final int COUNTCore = 33554432;
   @NotNull
   public static final IntRange intRange = RangesKt.until(-512, 512);
   @NotNull
   public static final IntRange intRangeAlt = RangesKt.until(-33554432, 33554432);
   public static final long LONGVAL = 1023L;
   public static final long LONGVALAlt = 67108863L;
   public static final long LONGVALNext = 1L;

   @NotNull
   public final IntRange getIntRangeAlt() {
      return intRange;
   }

   @NotNull
   public final IntRange getIntRange() {
      return intRangeAlt;
   }

   public final long computeLong(@NotNull Stance arg, @NotNull SpeedClass arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.computeLong(arg.getIntExtra(), arg.getIntSub(), arg.getInt(), arg2);
   }

   public final long computeLong(int i, int j, int k, @NotNull SpeedClass arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      IntRange intRange2 = intRange;
      int num = intRange2.getFirst();
      if (j <= intRange2.getLast() ? num > j : true) {
         boolean flag = false;
         String str = "y out of packed range: " + j;
         throw new IllegalArgumentException(str.toString());
      } else {
         intRange2 = intRangeAlt;
         num = intRange2.getFirst();
         if (i <= intRange2.getLast() ? num > i : true) {
            boolean flag2 = false;
            String str2 = "x out of packed range: " + i;
            throw new IllegalArgumentException(str2.toString());
         } else {
            intRange2 = intRangeAlt;
            num = intRange2.getFirst();
            if (k <= intRange2.getLast() ? num > k : true) {
               boolean flag3 = false;
               String str3 = "z out of packed range: " + k;
               throw new IllegalArgumentException(str3.toString());
            } else {
               return (long)(j + 512) << 53 | (long)(i + 33554432) << 27 | (long)(k + 33554432) << 1 | arg.ordinal();
            }
         }
      }
   }

   public final int computeIntNext(long l) {
      return (int)(l >>> 27 & 67108863L) - 33554432;
   }

   public final int computeInt(long l) {
      return (int)(l >>> 53 & 1023L) - 512;
   }

   public final int computeIntAlt(long l) {
      return (int)(l >>> 1 & 67108863L) - 33554432;
   }

   @NotNull
   public final SpeedClass computeAlt(long l) {
      return (l & 1L) == 0L ? SpeedClass.REFAlt : SpeedClass.REFNext;
   }

   @NotNull
   public final Stance compute(long l) {
      return new Stance(this.computeIntNext(l), this.computeInt(l), this.computeIntAlt(l));
   }

   public final long computeLong(long l, @NotNull SpeedClass arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return l & -2L | arg.ordinal();
   }

   public final long computeLong(long l) {
      return l & -2L;
   }

   public final boolean matches(long l, long m) {
      return this.computeLong(l) == this.computeLong(m);
   }

   @NotNull
   public final String formatText(long l) {
      return "(" + this.computeIntNext(l) + ", " + this.computeInt(l) + ", " + this.computeIntAlt(l) + ", " + this.computeAlt(l) + ")";
   }
}
