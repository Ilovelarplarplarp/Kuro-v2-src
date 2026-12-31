package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.ints.IntAVLTreeSet;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntCollection;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.launch.BounceArcProbe;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.TerrainWatch;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import org.jetbrains.annotations.NotNull;

public final class BouncePads {
   @NotNull
   public static final BouncePads.Companion REF = new BouncePads.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final BounceIndex refAlt;
   @NotNull
   public final Long2ObjectOpenHashMap<long[]> long2ObjectOpenHashMap;
   @NotNull
   public final TerrainWatch refNext;
   @NotNull
   public static final int[] COUNTARRAY = new int[0];
   @NotNull
   public static final long[] LONGVALARRAY = new long[0];

   public BouncePads(@NotNull CoarseVoxelView arg, @NotNull BounceIndex arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
      this.refNext = new TerrainWatch(this.ref);
   }

   @NotNull
   public final int[] computeAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.compute(arg, this.refAlt.getAlt());
   }

   @NotNull
   public final int[] compute(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.compute(arg, this.refAlt.get());
   }

   public final void update() {
      this.long2ObjectOpenHashMap.clear();
   }

   public final void apply(CellBox arg) {
      LongIterator longIterator = ((LongSet)this.long2ObjectOpenHashMap.keySet()).iterator();
      Intrinsics.checkNotNullExpressionValue(longIterator, "");
      LongIterator longIterator2 = longIterator;

      while (longIterator2.hasNext()) {
         long longVal = longIterator2.nextLong();
         int num = ChunkSectionPos.unpackX(longVal) << 4;
         int num2 = ChunkSectionPos.unpackY(longVal) << 4;
         int num3 = ChunkSectionPos.unpackZ(longVal) << 4;
         if (arg.matches(num, num2 - 1, num3, num + 15, num2 + 15, num3 + 15)) {
            longIterator2.remove();
         }
      }
   }

   public final int[] compute(Stance arg, BounceIndex.Lookup arg2) {
      if (arg2.get()[0] > arg2.getAlt()[0]) {
         return COUNTARRAY;
      }

      IntAVLTreeSet intAVLTreeSet = null;
      int num = arg.getIntExtra() + arg2.get()[0];
      int num2 = arg.getIntSub() + arg2.get()[1];
      int num3 = arg.getInt() + arg2.get()[2];
      int num4 = arg.getIntExtra() + arg2.getAlt()[0];
      int num5 = arg.getIntSub() + arg2.getAlt()[1];
      int num6 = arg.getInt() + arg2.getAlt()[2];
      int num7 = num >> 4;
      int num8 = num4 >> 4;
      if (num7 <= num8) {
         while (true) {
            int num9 = num2 >> 4;
            int num10 = num5 >> 4;
            if (num9 <= num10) {
               while (true) {
                  int num11 = num3 >> 4;
                  int num12 = num6 >> 4;
                  if (num11 <= num12) {
                     while (true) {
                        long[] longValArr = this.computeAlt(num7, num9, num11);
                        int num13 = 0;

                        for (int num14 = longValArr.length; num13 < num14; num13++) {
                           long longVal = longValArr[num13];
                           int num15 = BlockPos.unpackLongX(longVal);
                           int num16 = BlockPos.unpackLongY(longVal);
                           int num17 = BlockPos.unpackLongZ(longVal);
                           if ((num <= num15 ? num15 <= num4 : false) && (num2 <= num16 ? num16 <= num5 : false) && (num3 <= num17 ? num17 <= num6 : false)) {
                              int[] numArr = arg2.compute(num15 - arg.getIntExtra(), num16 - arg.getIntSub(), num17 - arg.getInt());
                              if (numArr != null) {
                                 int[] numArr2 = numArr;
                                 IntAVLTreeSet intAVLTreeSet2 = intAVLTreeSet;
                                 if (intAVLTreeSet == null) {
                                    IntAVLTreeSet intAVLTreeSet3 = new IntAVLTreeSet();
                                    IntAVLTreeSet intAVLTreeSet4 = intAVLTreeSet3;
                                    boolean flag = false;
                                    intAVLTreeSet = intAVLTreeSet4;
                                    intAVLTreeSet2 = intAVLTreeSet3;
                                 }

                                 intAVLTreeSet2.addAll((IntCollection)IntArrayList.wrap(numArr2));
                              }
                           }
                        }

                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num9 == num10) {
                     break;
                  }

                  num9++;
               }
            }

            if (num7 == num8) {
               break;
            }

            num7++;
         }
      }

      if (intAVLTreeSet != null) {
         int[] numArr3 = intAVLTreeSet.toIntArray();
         if (numArr3 != null) {
            return numArr3;
         }
      }

      return COUNTARRAY;
   }

   @NotNull
   public final long[] compute(int i, int j, int k) {
      return this.computeAlt(i, j, k);
   }

   public final long[] computeAlt(int i, int j, int k) {
      TerrainWatch terrainWatch = this.refNext;
      boolean flag = false;
      List list = terrainWatch.getList();
      if (list == null) {
         boolean flag2 = false;
         this.update();
      } else {
         for (CellBox cellBox : (Iterable<CellBox>)list) {
            CellBox cellBox2 = cellBox;
            boolean flag3 = false;
            this.apply(cellBox2);
         }
      }

      long longVal = ChunkSectionPos.asLong(i, j, k);
      long[] longValArr = (long[])this.long2ObjectOpenHashMap.get(longVal);
      if (longValArr != null) {
         long[] longValArr2 = longValArr;
         boolean flag4 = false;
         return longValArr2;
      }

      int num = i << 4;
      int num2 = j << 4;
      int num3 = k << 4;
      long[] longValArr3;
      if (!this.ref.matchesAlt(num, num2 - 1, num3, num + 15, num2 + 15, num3 + 15)) {
         longValArr3 = LONGVALARRAY;
      } else {
         LongArrayList longArrayList = new LongArrayList();
         int num4 = num2;
         int num5 = num2 + 15;
         if (num4 <= num5) {
            while (true) {
               int num6 = num3;
               int num7 = num3 + 15;
               if (num6 <= num7) {
                  while (true) {
                     int num8 = num;
                     int num9 = num + 15;
                     if (num8 <= num9) {
                        while (true) {
                           if (BounceArcProbe.REF.matches(this.ref, num8, num4, num6)) {
                              longArrayList.add(BlockPos.asLong(num8, num4, num6));
                           }

                           if (num8 == num9) {
                              break;
                           }

                           num8++;
                        }
                     }

                     if (num6 == num7) {
                        break;
                     }

                     num6++;
                  }
               }

               if (num4 == num5) {
                  break;
               }

               num4++;
            }
         }

         longValArr3 = longArrayList.isEmpty() ? LONGVALARRAY : longArrayList.toLongArray();
      }

      long[] longValArr4 = longValArr3;
      this.long2ObjectOpenHashMap.put(longVal, longValArr4);
      Intrinsics.checkNotNull(longValArr4);
      return longValArr4;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final int[] get() {
         return BouncePads.COUNTARRAY;
      }

      @NotNull
      public final long[] getAlt() {
         return BouncePads.LONGVALARRAY;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
