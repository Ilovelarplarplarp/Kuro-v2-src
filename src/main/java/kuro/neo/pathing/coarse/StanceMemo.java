package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.TerrainWatch;
import net.minecraft.util.math.ChunkSectionPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StanceMemo {
   @NotNull
   public static final StanceMemo.Companion REF = new StanceMemo.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final SimpleMoveLibrary refAlt;
   @NotNull
   public final List<Stance> list;
   @NotNull
   public final Long2ObjectOpenHashMap<long[]> long2ObjectOpenHashMap;
   public long longVal;
   @Nullable
   public long[] longValArray;
   @NotNull
   public final TerrainWatch refNext;
   @Deprecated
   public static final int COUNT = 64;
   @Deprecated
   public static final int COUNTAlt = 2;

   public StanceMemo(@NotNull CoarseVoxelView arg, @NotNull SimpleMoveLibrary arg2, @NotNull List<Stance> list) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.list = list;
      this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
      this.refNext = new TerrainWatch(this.ref);
   }

   public StanceMemo(CoarseVoxelView arg, SimpleMoveLibrary arg2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, arg2, ((i & 4) != 0 ? CollectionsKt.emptyList() : list));
   }

   public final boolean matches(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TerrainWatch terrainWatch = this.refNext;
      int num = 0;
      List list2 = terrainWatch.getList();
      if (list2 == null) {
         boolean flag = false;
         this.update();
      } else {
         for (CellBox cellBox : (Iterable<CellBox>)list2) {
            CellBox cellBox2 = cellBox;
            boolean flag2 = false;
            this.apply(cellBox2.compute(-2, 2, -3, 3, -2, 2));
         }
      }

      long[] longValArr = this.compute(arg);
      num = this.computeInt(arg);
      int num2 = num >>> 6;
      long longVal2 = 1L << num;
      if ((longValArr[num2] & longVal2) != 0L) {
         return (longValArr[64 + num2] & longVal2) != 0L;
      }

      boolean flag3 = this.refAlt.matches(this.ref, arg) || this.matchesAlt(arg);
      longValArr[num2] |= longVal2;
      longValArr[64 + num2] = flag3 ? longValArr[64 + num2] | longVal2 : longValArr[64 + num2] & ~longVal2;
      return flag3;
   }

   public final boolean matchesAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List<Stance> list2 = this.list;
      boolean flag = false;
      boolean flag2;
      if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
         flag2 = false;
      } else {
         Iterator iter = list2.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag2 = false;
               break;
            }

            Object obj = iter.next();
            Stance stance = (Stance)obj;
            boolean flag3 = false;
            if (DiveMovement.REF.matches(this.ref, stance, arg)) {
               flag2 = true;
               break;
            }
         }
      }

      return flag2;
   }

   public final void apply(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      long[] longValArr = (long[])this.long2ObjectOpenHashMap.get(this.computeLong(arg));
      if (longValArr != null) {
         long[] longValArr2 = longValArr;
         int num = this.computeInt(arg);
         longValArr2[num >>> 6] = longValArr2[num >>> 6] & ~(1L << num);
      }
   }

   public final void apply(@NotNull List<CellBox> list) {
      Intrinsics.checkNotNullParameter(list, "");

      for (CellBox cellBox : list) {
         this.apply(cellBox);
      }
   }

   public final void apply(CellBox arg) {
      long longVal2 = (long)((arg.getIntRange().getLast() >> 4) - (arg.getIntRange().getFirst() >> 4) + 1)
         * ((arg.getIntRangeAlt().getLast() >> 4) - (arg.getIntRangeAlt().getFirst() >> 4) + 1)
         * ((arg.getIntRangeNext().getLast() >> 4) - (arg.getIntRangeNext().getFirst() >> 4) + 1);
      if (longVal2 <= this.long2ObjectOpenHashMap.size()) {
         int num = arg.getIntRange().getFirst() >> 4;
         int num2 = arg.getIntRange().getLast() >> 4;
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
                           this.long2ObjectOpenHashMap.remove(ChunkSectionPos.asLong(num, num3, num5));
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
         LongIterator longIterator = ((LongSet)this.long2ObjectOpenHashMap.keySet()).iterator();
         Intrinsics.checkNotNullExpressionValue(longIterator, "");
         LongIterator longIterator2 = longIterator;

         while (longIterator2.hasNext()) {
            long longVal3 = longIterator2.nextLong();
            int num7 = ChunkSectionPos.unpackX(longVal3) << 4;
            int num8 = ChunkSectionPos.unpackY(longVal3) << 4;
            int num9 = ChunkSectionPos.unpackZ(longVal3) << 4;
            if (arg.matches(num7, num8, num9, num7 + 15, num8 + 15, num9 + 15)) {
               longIterator2.remove();
            }
         }
      }

      this.longValArray = null;
   }

   public final void update() {
      this.long2ObjectOpenHashMap.clear();
      this.longValArray = null;
   }

   public final long[] compute(Stance arg) {
      long longVal2 = this.computeLong(arg);
      if (this.longValArray != null) {
         long[] longValArr = this.longValArray;
         boolean flag = false;
         if (longVal2 == this.longVal) {
            return longValArr;
         }
      }

      long[] longValArr2 = (long[])this.long2ObjectOpenHashMap.get(longVal2);
      if (longValArr2 == null) {
         long[] longValArr3 = new long[128];
         long[] longValArr4 = longValArr3;
         boolean flag2 = false;
         this.long2ObjectOpenHashMap.put(longVal2, longValArr4);
         longValArr2 = longValArr3;
      }

      long[] longValArr5 = longValArr2;
      this.longVal = longVal2;
      this.longValArray = longValArr5;
      return longValArr5;
   }

   public final long computeLong(Stance arg) {
      return ChunkSectionPos.asLong(arg.getIntExtra() >> 4, arg.getIntSub() >> 4, arg.getInt() >> 4);
   }

   public final int computeInt(Stance arg) {
      return (arg.getIntSub() & 15) << 8 | (arg.getInt() & 15) << 4 | arg.getIntExtra() & 15;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
