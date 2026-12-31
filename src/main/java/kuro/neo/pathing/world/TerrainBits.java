package kuro.neo.pathing.world;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.CellBox;
import net.minecraft.util.math.ChunkSectionPos;
import org.jetbrains.annotations.NotNull;

public final class TerrainBits {
   @NotNull
   public static final TerrainBits.Companion tG = new TerrainBits.Companion();
   @NotNull
   public final CoarseVoxelView tH;
   @NotNull
   public final Long2ObjectOpenHashMap<long[]> tI;
   @NotNull
   public final long[] tJ;
   @NotNull
   public final long[][] tK;
   @NotNull
   public long[][] tL;
   @Deprecated
   public static final int tM = 4;
   @Deprecated
   public static final int tN = 256;
   @Deprecated
   public static final int tO = 64;
   @Deprecated
   public static final int tP = 64;
   @Deprecated
   public static final long tQ = 65535L;

   public TerrainBits(@NotNull CoarseVoxelView arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.tH = arg;
      this.tI = new Long2ObjectOpenHashMap();
      this.tJ = new long[64];
      this.tK = new long[64][];
      int num = 0;
      long[][] longValArr = new long[5][];
      TerrainBits terrainBits = this;

      while (num < 5) {
         int num2 = num;
         longValArr[num2] = new long[64];
         num++;
      }

      terrainBits.tL = longValArr;
   }

   public final void update() {
      this.tI.clear();
      java.util.Arrays.fill((Object[])this.tK, null);
   }

   public final void apply(@NotNull CellBox arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      long longVal = (arg.getIntRange().getLast() >> 6) - (arg.getIntRange().getFirst() >> 6) + 1;
      long longVal2 = longVal
         * ((arg.getIntRangeAlt().getLast() >> 4) - (arg.getIntRangeAlt().getFirst() >> 4) + 1)
         * ((arg.getIntRangeNext().getLast() >> 4) - (arg.getIntRangeNext().getFirst() >> 4) + 1);
      if (longVal2 <= this.tI.size()) {
         int num = arg.getIntRange().getFirst() >> 6;
         int num2 = arg.getIntRange().getLast() >> 6;
         if (num <= num2) {
            while (true) {
               int num3 = arg.getIntRangeAlt().getFirst() >> 4;
               int num4 = arg.getIntRangeAlt().getLast() >> 4;
               if (num3 <= num4) {
                  while (true) {
                     int num5 = arg.getIntRangeNext().getFirst() >> 4;
                     int num6 = arg.getIntRangeNext().getLast() >> 4;
                     if (num5 <= num6) {
                        while (true) {
                           this.tI.remove(ChunkSectionPos.asLong(num, num3, num5));
                           if (num5 == num6) {
                              break;
                           }

                           num5++;
                        }
                     }

                     if (num3 == num4) {
                        break;
                     }

                     num3++;
                  }
               }

               if (num == num2) {
                  break;
               }

               num++;
            }
         }
      } else {
         LongIterator longIterator = ((LongSet)this.tI.keySet()).iterator();
         Intrinsics.checkNotNullExpressionValue(longIterator, "");
         LongIterator longIterator2 = longIterator;

         while (longIterator2.hasNext()) {
            long longVal3 = longIterator2.nextLong();
            int num7 = ChunkSectionPos.unpackX(longVal3) << 6;
            int num8 = ChunkSectionPos.unpackY(longVal3) << 4;
            int num9 = ChunkSectionPos.unpackZ(longVal3) << 4;
            if (arg.matches(num7, num8, num9, num7 + 63, num8 + 15, num9 + 15)) {
               longIterator2.remove();
            }
         }
      }

      java.util.Arrays.fill((Object[])this.tK, null);
   }

   public final void apply(int i, int j, int k, @NotNull long[][] ls, int l) {
      Intrinsics.checkNotNullParameter(ls, "");
      int num = ((j & 15) << 4) + (k & 15);

      for (int num2 = 0; num2 < 3; num2++) {
         long[] longValArr = this.computeAlt(i - 1 + num2, j >> 4, k >> 4);
         int num3 = 0;

         for (int num4 = ((Object[])ls).length; num3 < num4; num3++) {
            ls[num3][l + num2] = longValArr[num3 * 256 + num];
         }
      }
   }

   public final long[] computeAlt(int i, int j, int k) {
      long longVal = ChunkSectionPos.asLong(i, j, k);
      int num = (i & 3) << 4 | (j & 3) << 2 | k & 3;
      long[] longValArr = this.tK[num];
      if (longValArr != null && this.tJ[num] == longVal) {
         return longValArr;
      }

      long[] longValArr2 = (long[])this.tI.get(longVal);
      if (longValArr2 == null) {
         long[] longValArr3 = this.compute(i, j, k);
         long[] longValArr4 = longValArr3;
         boolean flag = false;
         this.tI.put(longVal, longValArr4);
         longValArr2 = longValArr3;
      }

      long[] longValArr5 = longValArr2;
      this.tJ[num] = longVal;
      this.tK[num] = longValArr5;
      return longValArr5;
   }

   public final long[] compute(int i, int j, int k) {
      long[] longValArr = new long[1280];

      for (int num = 0; num < 4; num++) {
         long[][] longValArr2 = this.tL;
         int num2 = 0;

         for (int num3 = ((Object[])longValArr2).length; num2 < num3; num2++) {
            long[] longValArr3 = longValArr2[num2];
            java.util.Arrays.fill(longValArr3, 0L);
         }

         this.tH.apply(i * 4 + num, j, k, this.tL);
         int num4 = num << 4;

         for (int num5 = 0; num5 < 256; num5++) {
            int num6 = num5 >>> 4 << 2 | (num5 & 15) >>> 2;
            int num7 = (num5 & 3) << 4;
            int num8 = 0;

            for (int num9 = ((Object[])this.tL).length; num8 < num9; num8++) {
               long longVal = this.tL[num8][num6] >>> num7 & 65535L;
               longValArr[num8 * 256 + num5] = longValArr[num8 * 256 + num5] | longVal << num4;
            }
         }
      }

      return longValArr;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
