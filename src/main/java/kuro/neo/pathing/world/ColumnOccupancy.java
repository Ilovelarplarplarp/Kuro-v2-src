package kuro.neo.pathing.world;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongBidirectionalIterator;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongSortedSet;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.compat.NeoCompat;
import kuro.neo.pathing.core.CellBox;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ColumnOccupancy {
   @NotNull
   public static final ColumnOccupancy.Companion si = new ColumnOccupancy.Companion();
   @NotNull
   public final CoarseVoxelView sj;
   @NotNull
   public final Long2ObjectLinkedOpenHashMap<short[]> sk;
   @NotNull
   public final LongOpenHashSet sl;
   @NotNull
   public final Long2ObjectOpenHashMap<int[]> sm;
   @NotNull
   public long[][] sn;
   @NotNull
   public final TerrainWatch so;
   public long longVal;
   @Nullable
   public short[] sp;
   public int sq;
   public int sr;
   @Deprecated
   public static final int ss = 256;
   @Deprecated
   public static final int st = 64;
   @Deprecated
   public static final int su = 65536;
   @Deprecated
   public static final int sv = 2;
   @Deprecated
   public static final int sw = 4;
   @Deprecated
   public static final int sx = -64;
   @Deprecated
   public static final int sy = 319;

   public ColumnOccupancy(@NotNull CoarseVoxelView arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.sj = arg;
      this.sk = new Long2ObjectLinkedOpenHashMap();
      this.sl = new LongOpenHashSet();
      this.sm = new Long2ObjectOpenHashMap();
      int num = 0;
      long[][] longValArr = new long[5][];
      ColumnOccupancy columnOccupancy = this;

      while (num < 5) {
         int num2 = num;
         longValArr[num2] = new long[64];
         num++;
      }

      columnOccupancy.sn = longValArr;
      this.so = new TerrainWatch(this.sj);
      int num3 = this.sj.getIntRange().getFirst();
      columnOccupancy = this;
      boolean flag = false;
      int num4 = num3 == Integer.MIN_VALUE ? -64 : num3 - 2;
      columnOccupancy.sq = num4;
      int num5 = this.sj.getIntRange().getLast();
      columnOccupancy = this;
      flag = false;
      num4 = num5 == Integer.MAX_VALUE ? 319 : num5 + 4;
      columnOccupancy.sr = num4;
   }

   public final boolean check() {
      boolean flag = false;
      TerrainWatch terrainWatch = this.so;
      boolean flag2 = false;
      List list = terrainWatch.getList();
      if (list == null) {
         boolean flag3 = false;
         this.update();
         flag = true;
      } else {
         for (CellBox cellBox : (Iterable<CellBox>)list) {
            CellBox cellBox2 = cellBox;
            boolean flag4 = false;
            if (this.matches(cellBox2)) {
               flag = true;
            }
         }
      }

      return flag;
   }

   public final boolean matches(CellBox arg) {
      boolean flag = false;
      int num = Math.max(arg.getIntRangeAlt().getFirst(), this.sq) >> 4;
      int num2 = Math.min(arg.getIntRangeAlt().getLast(), this.sr) >> 4;
      long longVal2 = (long)((arg.getIntRange().getLast() >> 4) - (arg.getIntRange().getFirst() >> 4) + 1)
         * ((arg.getIntRangeNext().getLast() >> 4) - (arg.getIntRangeNext().getFirst() >> 4) + 1);
      if (num2 >= num && longVal2 * (num2 - num + 1) <= this.sk.size()) {
         int num3 = arg.getIntRange().getFirst() >> 4;
         int num4 = arg.getIntRange().getLast() >> 4;
         if (num3 <= num4) {
            while (true) {
               int num5 = arg.getIntRangeNext().getFirst() >> 4;
               int num6 = arg.getIntRangeNext().getLast() >> 4;
               if (num5 <= num6) {
                  while (true) {
                     int num7 = num;
                     if (num7 <= num2) {
                        while (true) {
                           long longVal3 = ChunkSectionPos.asLong(num3, num7, num5);
                           this.sl.remove(longVal3);
                           if (this.sk.remove(longVal3) != null) {
                              flag = true;
                           }

                           if (num7 == num2) {
                              break;
                           }

                           num7++;
                        }
                     }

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
      } else {
         LongBidirectionalIterator longBidirectionalIterator = ((LongSortedSet)this.sk.keySet()).iterator();
         Intrinsics.checkNotNullExpressionValue(longBidirectionalIterator, "");
         LongBidirectionalIterator longBidirectionalIterator2 = longBidirectionalIterator;

         while (longBidirectionalIterator2.hasNext()) {
            long longVal4 = longBidirectionalIterator2.nextLong();
            int num8 = ChunkSectionPos.unpackX(longVal4) << 4;
            int num9 = ChunkSectionPos.unpackY(longVal4) << 4;
            int num10 = ChunkSectionPos.unpackZ(longVal4) << 4;
            if (arg.matches(num8, num9, num10, num8 + 15, num9 + 15, num10 + 15)) {
               longBidirectionalIterator2.remove();
               this.sl.remove(longVal4);
               flag = true;
            }
         }
      }

      if (longVal2 <= this.sm.size()) {
         int num11 = arg.getIntRange().getFirst() >> 4;
         int num12 = arg.getIntRange().getLast() >> 4;
         if (num11 <= num12) {
            while (true) {
               int num13 = arg.getIntRangeNext().getFirst() >> 4;
               int num14 = arg.getIntRangeNext().getLast() >> 4;
               if (num13 <= num14) {
                  while (true) {
                     if (this.sm.remove(NeoCompat.computeLong(num11, num13)) != null) {
                        flag = true;
                     }

                     if (num13 == num14) {
                        break;
                     }

                     num13++;
                  }
               }

               if (num11 == num12) {
                  break;
               }

               num11++;
            }
         }
      } else {
         LongIterator longIterator = ((LongSet)this.sm.keySet()).iterator();
         Intrinsics.checkNotNullExpressionValue(longIterator, "");
         LongIterator longIterator2 = longIterator;

         while (longIterator2.hasNext()) {
            long longVal5 = longIterator2.nextLong();
            int num15 = ChunkPos.getPackedX(longVal5) << 4;
            int num16 = ChunkPos.getPackedZ(longVal5) << 4;
            if (arg.matches(num15, arg.getIntRangeAlt().getFirst(), num16, num15 + 15, arg.getIntRangeAlt().getLast(), num16 + 15)) {
               longIterator2.remove();
               flag = true;
            }
         }
      }

      this.sp = null;
      return flag;
   }

   public final void update() {
      this.sk.clear();
      this.sl.clear();
      this.sm.clear();
      this.sp = null;
   }

   public final boolean matches(int i, int j, int k) {
      int num = this.sq;
      return (j <= this.sr ? num > j : true) || (this.compute(i, j, k) & 1 << (j & 15)) != 0;
   }

   public final int computeIntAlt(int i, int j, int k, int l) {
      int num = Math.min(j, this.sr);
      int num2 = Math.max(l, this.sq);
      if (j > this.sr) {
         return j;
      }

      while (num >= num2) {
         int num3 = num & -16;
         int num4 = this.compute(i, num, k) & (2 << (num & 15)) - 1;
         if (num4 != 0) {
            int num5 = num3 + 31 - Integer.numberOfLeadingZeros(num4);
            return num5 >= num2 ? num5 : Integer.MIN_VALUE;
         }

         num = num3 - 1;
      }

      return l < this.sq ? this.sq - 1 : Integer.MIN_VALUE;
   }

   public final int computeIntNext(int i, int j, int k, int l) {
      int num = Math.max(j + 1, this.sq);
      int num2 = Math.min(l, this.sr);
      if (j + 1 < this.sq) {
         return j + 1;
      }

      while (num <= num2) {
         int num3 = num & -16;
         int num4 = this.compute(i, num, k) & 65535 << (num & 15) & 65535;
         if (num4 != 0) {
            int num5 = num3 + Integer.numberOfTrailingZeros(num4);
            return num5 <= num2 ? num5 : (l > this.sr ? this.sr + 1 : Integer.MAX_VALUE);
         }

         num = num3 + 16;
      }

      return l > this.sr ? this.sr + 1 : Integer.MAX_VALUE;
   }

   public final int computeInt(int i, int j, int k, int l) {
      int num = Math.min(j, this.sr);
      int num2 = Math.max(l, this.sq);
      if (j > this.sr) {
         return j;
      }

      while (num >= num2) {
         int num3 = num & -16;
         int num4 = ~this.compute(i, num, k) & (2 << (num & 15)) - 1;
         if (num4 != 0) {
            int num5 = num3 + 31 - Integer.numberOfLeadingZeros(num4);
            return num5 >= num2 ? num5 : Integer.MIN_VALUE;
         }

         num = num3 - 1;
      }

      return Integer.MIN_VALUE;
   }

   public final int computeInt(int i, int j) {
      long longVal2 = NeoCompat.computeLong(i >> 4, j >> 4);
      int[] numArr = (int[])this.sm.get(longVal2);
      if (numArr == null) {
         int[] numArr2 = this.compute(i >> 4, j >> 4);
         int[] numArr3 = numArr2;
         boolean flag = false;
         this.sm.put(longVal2, numArr3);
         numArr = numArr2;
      }

      int[] numArr4 = numArr;
      return numArr4[(j & 15) << 4 | i & 15];
   }

   public final int[] compute(int i, int j) {
      int num = 0;
      int[] numArr = new int[256];

      while (num < 256) {
         int num2 = num;
         numArr[num2] = Integer.MIN_VALUE;
         num++;
      }

      int[] numArr2 = numArr;
      num = 256;

      for (int num3 = this.sr >> 4; num3 >= this.sq >> 4 && num > 0; num3--) {
         long longVal2 = ChunkSectionPos.asLong(i, num3, j);
         short[] shortValArr = this.compute(longVal2);
         if (!this.sl.contains(longVal2)) {
            for (int num4 = 0; num4 < 256; num4++) {
               int num5 = shortValArr[num4] & '\uffff';
               if (numArr2[num4] == Integer.MIN_VALUE && num5 != 0) {
                  numArr2[num4] = (num3 << 4) + 31 - Integer.numberOfLeadingZeros(num5);
                  num--;
               }
            }
         }
      }

      return numArr2;
   }

   public final short compute(int i, int j, int k) {
      long longVal2 = ChunkSectionPos.asLong(i >> 4, j >> 4, k >> 4);
      short[] shortValArr;
      if (longVal2 == this.longVal && this.sp != null) {
         shortValArr = this.sp;
         Intrinsics.checkNotNull(this.sp);
      } else {
         short[] shortValArr2 = this.compute(longVal2);
         short[] shortValArr3 = shortValArr2;
         boolean flag = false;
         this.longVal = longVal2;
         this.sp = shortValArr3;
         shortValArr = shortValArr2;
      }

      short[] shortValArr4 = shortValArr;
      return shortValArr4[(k & 15) << 4 | i & 15];
   }

   public final short[] compute(long l) {
      short[] shortValArr = (short[])this.sk.getAndMoveToLast(l);
      if (shortValArr != null) {
         short[] shortValArr2 = shortValArr;
         boolean flag = false;
         return shortValArr2;
      }

      long[][] longValArr = this.sn;
      int num = 0;

      for (int num2 = ((Object[])longValArr).length; num < num2; num++) {
         long[] longValArr2 = longValArr[num];
         java.util.Arrays.fill(longValArr2, 0L);
      }

      this.sj.apply(ChunkSectionPos.unpackX(l), ChunkSectionPos.unpackY(l), ChunkSectionPos.unpackZ(l), this.sn);
      shortValArr = new short[256];

      for (int num3 = 0; num3 < 64; num3++) {
         long longVal2 = 0L;
         long[][] longValArr3 = this.sn;
         int num4 = 0;

         for (int num5 = ((Object[])longValArr3).length; num4 < num5; num4++) {
            long[] longValArr4 = longValArr3[num4];
            longVal2 |= longValArr4[num3];
         }

         if (longVal2 != 0L) {
            int num6 = num3 >>> 2;
            num4 = (num3 & 3) << 2;

            while (longVal2 != 0L) {
               int num7 = Long.numberOfTrailingZeros(longVal2);
               longVal2 &= longVal2 - 1L;
               int num8 = num4 + (num7 >>> 4) << 4 | num7 & 15;
               shortValArr[num8] = (short)(shortValArr[num8] | 1 << num6);
            }
         }
      }

      num = ChunkSectionPos.unpackX(l);
      int num9 = ChunkSectionPos.unpackY(l);
      int num10 = ChunkSectionPos.unpackZ(l);
      if (!this.sj.matchesAlt(num << 4, num9 << 4, num10 << 4)) {
         this.sl.add(l);
      } else {
         this.sl.remove(l);
      }

      if (this.sk.size() >= 65536) {
         this.sk.removeFirst();
      }

      this.sk.putAndMoveToLast(l, shortValArr);
      return shortValArr;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
