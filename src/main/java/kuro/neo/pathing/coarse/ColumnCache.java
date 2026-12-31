package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.PathingChunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ColumnCache<T> {
   public final int count;
   @NotNull
   public final Long2ObjectLinkedOpenHashMap<T> long2ObjectLinkedOpenHashMap;
   @NotNull
   public final Long2LongOpenHashMap long2LongOpenHashMap;
   @NotNull
   public final Long2ObjectOpenHashMap<LongOpenHashSet> long2ObjectOpenHashMap;

   public ColumnCache(int i) {
      this.count = i;
      this.long2ObjectLinkedOpenHashMap = new Long2ObjectLinkedOpenHashMap();
      this.long2LongOpenHashMap = new Long2LongOpenHashMap();
      this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
   }

   @Nullable
   public final T computeObject(long l) {
      return (T)this.long2ObjectLinkedOpenHashMap.getAndMoveToLast(l);
   }

   public final void apply(long l, @NotNull T object, int i, int j) {
      Intrinsics.checkNotNullParameter(object, "");
      if (this.long2ObjectLinkedOpenHashMap.size() >= this.count) {
         this.apply(this.long2ObjectLinkedOpenHashMap.firstLongKey());
      }

      this.long2ObjectLinkedOpenHashMap.putAndMoveToLast(l, object);
      this.long2LongOpenHashMap.put(l, (long)i << 32 | j & 4294967295L);
      ((LongOpenHashSet)this.long2ObjectOpenHashMap.computeIfAbsent(this.computeLong(l), ColumnCache::computeLongOpenHashSet)).add(l);
   }

   public final void apply(@NotNull CellBox arg, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      int num = arg.getIntRange().getFirst() - i;
      int num2 = arg.getIntRange().getLast() + i;
      int num3 = arg.getIntRangeNext().getFirst() - i;
      int num4 = arg.getIntRangeNext().getLast() + i;
      int num5 = num >> 4;
      int num6 = num2 >> 4;
      if (num5 <= num6) {
         while (true) {
            int num7 = num3 >> 4;
            int num8 = num4 >> 4;
            if (num7 <= num8) {
               while (true) {
                  long longVal = PathingChunk.REF.computeLong(num5, num7);
                  LongOpenHashSet longOpenHashSet = (LongOpenHashSet)this.long2ObjectOpenHashMap.get(longVal);
                  if (longOpenHashSet != null) {
                     LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
                     LongIterator longIterator = longOpenHashSet2.iterator();
                     Intrinsics.checkNotNullExpressionValue(longIterator, "");
                     LongIterator longIterator2 = longIterator;

                     while (longIterator2.hasNext()) {
                        long longVal2 = longIterator2.nextLong();
                        int num9 = PackedStance.REF.computeIntNext(longVal2);
                        int num10 = PackedStance.REF.computeIntAlt(longVal2);
                        if (num9 >= num && num9 <= num2 && num10 >= num3 && num10 <= num4) {
                           long longVal3 = this.long2LongOpenHashMap.get(longVal2);
                           if ((int)(longVal3 >> 32) <= arg.getIntRangeAlt().getLast() && (int)longVal3 >= arg.getIntRangeAlt().getFirst()) {
                              longIterator2.remove();
                              this.long2ObjectLinkedOpenHashMap.remove(longVal2);
                              this.long2LongOpenHashMap.remove(longVal2);
                           }
                        }
                     }

                     if (longOpenHashSet2.isEmpty()) {
                        this.long2ObjectOpenHashMap.remove(longVal);
                     }
                  }

                  if (num7 == num8) {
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
   }

   public final void update() {
      this.long2ObjectLinkedOpenHashMap.clear();
      this.long2LongOpenHashMap.clear();
      this.long2ObjectOpenHashMap.clear();
   }

   public final void apply(long l) {
      this.long2ObjectLinkedOpenHashMap.remove(l);
      this.long2LongOpenHashMap.remove(l);
      long longVal = this.computeLong(l);
      LongOpenHashSet longOpenHashSet = (LongOpenHashSet)this.long2ObjectOpenHashMap.get(longVal);
      if (longOpenHashSet != null) {
         LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
         longOpenHashSet2.remove(l);
         if (longOpenHashSet2.isEmpty()) {
            this.long2ObjectOpenHashMap.remove(longVal);
         }
      }
   }

   public final long computeLong(long l) {
      return PathingChunk.REF.computeLong(PackedStance.REF.computeIntNext(l) >> 4, PackedStance.REF.computeIntAlt(l) >> 4);
   }

   public static final LongOpenHashSet computeLongOpenHashSet(long l) {
      return new LongOpenHashSet();
   }
}
