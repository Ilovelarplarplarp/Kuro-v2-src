package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.launch.BounceArcProbe;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BounceIndex {
   @NotNull
   public final BounceIndex.Lookup ref;
   @NotNull
   public final BounceIndex.Lookup refAlt;

   public BounceIndex(@NotNull List<MotionTemplate> list) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      this.ref = new BounceIndex.Lookup(list, BounceIndex::computeLongAlt);
      this.refAlt = new BounceIndex.Lookup(list, BounceIndex::computeLong);
   }

   @NotNull
   public final BounceIndex.Lookup getAlt() {
      return this.ref;
   }

   @NotNull
   public final BounceIndex.Lookup get() {
      return this.refAlt;
   }

   public static final long computeLongAlt(MotionTemplate arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      return BlockPos.asLong(i - arg.getInt(), j - arg.getIntNext(), k - arg.getIntAlt());
   }

   public static final long computeLong(MotionTemplate arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      return BlockPos.asLong(i, j, k);
   }

   public static final class Lookup {
      @NotNull
      public final Long2ObjectOpenHashMap<int[]> long2ObjectOpenHashMap;
      @NotNull
      public int[] countArray;
      @NotNull
      public int[] countArrayAlt;

      public Lookup(
         @NotNull List<MotionTemplate> list, @NotNull Function4<? super MotionTemplate, ? super Integer, ? super Integer, ? super Integer, Long> function4
      ) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(function4, "");
         this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
         int num = 0;
         int[] numArr = new int[3];
         BounceIndex.Lookup lookup = this;

         while (num < 3) {
            int num2 = num;
            numArr[num2] = Integer.MAX_VALUE;
            num++;
         }

         lookup.countArray = numArr;
         num = 0;
         numArr = new int[3];
         lookup = this;

         while (num < 3) {
            int num3 = num;
            numArr[num3] = Integer.MIN_VALUE;
            num++;
         }

         lookup.countArrayAlt = numArr;
         Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap();

         for (MotionTemplate motionTemplate : list) {
            Integer numObj = motionTemplate.getInteger();
            if (numObj != null) {
               int num4 = numObj;

               for (Pair pair : BounceArcProbe.REF.computeList(motionTemplate.getInt(), motionTemplate.getIntAlt())) {
                  int num5 = ((Number)pair.component1()).intValue();
                  int num6 = ((Number)pair.component2()).intValue();
                  long longVal = ((Number)function4.invoke(motionTemplate, num5, -num4 - 1, num6)).longValue();
                  IntArrayList intArrayList = (IntArrayList)long2ObjectOpenHashMap2.get(longVal);
                  if (intArrayList == null) {
                     IntArrayList intArrayList2 = new IntArrayList();
                     IntArrayList intArrayList3 = intArrayList2;
                     boolean flag = false;
                     long2ObjectOpenHashMap2.put(longVal, intArrayList3);
                     intArrayList = intArrayList2;
                  }

                  IntArrayList intArrayList4 = intArrayList;
                  if (intArrayList4.isEmpty() || intArrayList4.getInt(intArrayList4.size() - 1) != motionTemplate.getIntMain()) {
                     intArrayList4.add(motionTemplate.getIntMain());
                  }

                  int[] numArr2 = new int[]{BlockPos.unpackLongX(longVal), BlockPos.unpackLongY(longVal), BlockPos.unpackLongZ(longVal)};
                  int[] numArr3 = numArr2;

                  for (int num7 = 0; num7 < 3; num7++) {
                     this.countArray[num7] = Math.min(this.countArray[num7], numArr3[num7]);
                     this.countArrayAlt[num7] = Math.max(this.countArrayAlt[num7], numArr3[num7]);
                  }
               }
            }
         }

         ObjectIterator objectIterator = long2ObjectOpenHashMap2.long2ObjectEntrySet().iterator();
         Intrinsics.checkNotNullExpressionValue(objectIterator, "");
         ObjectIterator objectIterator2 = objectIterator;

         while (objectIterator2.hasNext()) {
            Entry mapEntry = (Entry)objectIterator2.next();
            this.long2ObjectOpenHashMap.put(mapEntry.getLongKey(), ((IntArrayList)mapEntry.getValue()).toIntArray());
         }
      }

      @NotNull
      public final int[] get() {
         return this.countArray;
      }

      @NotNull
      public final int[] getAlt() {
         return this.countArrayAlt;
      }

      @Nullable
      public final int[] compute(int i, int j, int k) {
         return (int[])this.long2ObjectOpenHashMap.get(BlockPos.asLong(i, j, k));
      }
   }
}
