package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongBidirectionalIterator;
import it.unimi.dsi.fastutil.longs.LongSortedSet;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.actions.StampProgram;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CellClass;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.TerrainBits;
import kuro.neo.pathing.world.TerrainWatch;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EdgeStamper {
   @NotNull
   public static final EdgeStamper.Companion REF = new EdgeStamper.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final SimpleMoveLibrary refAlt;
   @NotNull
   public final StanceMemo refNext;
   @NotNull
   public final TerrainBits refMain;
   @NotNull
   public final TerrainWatch refSub;
   @NotNull
   public final StampLayout refExtra;
   @NotNull
   public final int[] countArray;
   @NotNull
   public final int[] countArrayAlt;
   @NotNull
   public final int[] countArrayNext;
   @NotNull
   public final int[] countArrayMain;
   @NotNull
   public final int[] countArraySub;
   @NotNull
   public final StampLayout.Program[] refArray;
   public final int count;
   @NotNull
   public final long[] longValArray;
   @NotNull
   public final int[] countArrayExtra;
   @NotNull
   public int[] countArrayCore;
   @NotNull
   public int[] countArrayAux;
   public int countAlt;
   public int countNext;
   @NotNull
   public final Long2LongOpenHashMap long2LongOpenHashMap;
   @NotNull
   public long[][] longValArrayArray;
   @NotNull
   public final Long2ObjectLinkedOpenHashMap<long[]> long2ObjectLinkedOpenHashMap;
   public long longVal;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public int countMain;
   @NotNull
   public final long[] longValArrayAlt;
   @NotNull
   public final long[] longValArrayNext;
   @NotNull
   public final long[] longValArrayMain;
   @NotNull
   public final long[] longValArraySub;
   @NotNull
   public final long[] longValArrayExtra;
   @NotNull
   public final long[] longValArrayCore;
   @NotNull
   public final long[] longValArrayAux;
   @NotNull
   public final long[] longValArray_8;
   @NotNull
   public final long[] longValArray_9;
   @NotNull
   public final long[] longValArray_10;
   @NotNull
   public final int[] countArray_8;
   @NotNull
   public final int[] countArray_9;
   public int countSub;
   @NotNull
   public final int[][] countArrayArray;
   @NotNull
   public final StampLayout.Clause[] refArrayAlt;
   @NotNull
   public final int[] countArray_10;
   @NotNull
   public final int[] countArray_11;
   @NotNull
   public final int[] countArray_12;
   @NotNull
   public final int[] countArray_13;
   @NotNull
   public final int[] countArray_14;
   @NotNull
   public final int[] countArray_15;
   @NotNull
   public final long[] longValArray_11;
   public long longValAlt;
   public boolean flagMain;
   @Deprecated
   public static final int COUNT = 1024;
   @Deprecated
   public static final int COUNTAlt = 2;
   @Deprecated
   public static final int COUNTNext = 2;
   @Deprecated
   public static final int COUNTMain = 1;
   @Deprecated
   public static final int COUNTSub = 2;
   @Deprecated
   public static final int COUNTExtra = 4;
   @Deprecated
   public static final int COUNTCore = 8;
   @Deprecated
   public static final int COUNTAux = 16;
   @Deprecated
   public static final int COUNT_8 = 31;

   public EdgeStamper(@NotNull CoarseVoxelView arg, @NotNull SimpleMoveLibrary arg2, @NotNull StanceMemo arg3) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.refMain = new TerrainBits(this.ref);
      this.refSub = new TerrainWatch(this.ref);
      this.refExtra = this.refAlt.get();
      this.countArray = this.refExtra.get_13();
      this.countArrayAlt = this.refExtra.get();
      this.countArrayNext = this.refExtra.getExt();
      this.countArrayMain = this.refExtra.getAux();
      this.countArraySub = this.refExtra.getNext();
      this.refArray = this.refExtra.get_12();
      this.count = this.refExtra.getIntAlt();
      this.longValArray = new long[this.refExtra.getIntNext()];
      this.countArrayExtra = this.refExtra.getSub();
      int[] numArr = this.refExtra.getMain();
      EdgeStamper edgeStamper = this;
      boolean flag2 = false;
      int[] numArr2 = numArr;
      ArrayList list = new ArrayList();
      int num = 0;
      int num2 = 0;

      for (int num3 = numArr2.length; num2 < num3; num2++) {
         int num4 = numArr2[num2];
         int num5 = num4;
         boolean flag3 = false;
         if (!MovementId.matches(this.refAlt.getListNext().get(num5).getText(), MovementId.REF.getTextExt())) {
            list.add(num4);
         }
      }

      edgeStamper.countArrayCore = CollectionsKt.toIntArray(list);
      numArr = this.refExtra.getMain();
      edgeStamper = this;
      flag2 = false;
      numArr2 = numArr;
      list = new ArrayList();
      num = 0;
      num2 = 0;

      for (int num6 = numArr2.length; num2 < num6; num2++) {
         int num7 = numArr2[num2];
         int num8 = num7;
         boolean flag4 = false;
         if (MovementId.matches(this.refAlt.getListNext().get(num8).getText(), MovementId.REF.getTextExt())) {
            list.add(num7);
         }
      }

      edgeStamper.countArrayAux = CollectionsKt.toIntArray(list);
      int[] numArr3 = this.countArrayAux;
      edgeStamper = this;
      Comparable comparable;
      if (numArr3.length == 0) {
         comparable = null;
      } else {
         int num9 = numArr3[0];
         boolean flag5 = false;
         Comparable comparable2 = Math.max(Math.abs(this.refAlt.getListNext().get(num9).getInt()), Math.abs(this.refAlt.getListNext().get(num9).getIntAlt())) + 1;
         int num10 = 1;
         num = ArraysKt.getLastIndex(numArr3);
         if (num10 <= num) {
            while (true) {
               num2 = numArr3[num10];
               boolean flag6 = false;
               Comparable comparable3 = Math.max(Math.abs(this.refAlt.getListNext().get(num2).getInt()), Math.abs(this.refAlt.getListNext().get(num2).getIntAlt()))
                  + 1;
               if (comparable2.compareTo(comparable3) < 0) {
                  comparable2 = comparable3;
               }

               if (num10 == num) {
                  break;
               }

               num10++;
            }
         }

         comparable = comparable2;
      }

      edgeStamper.countAlt = (Integer)comparable != null ? (Integer)comparable : 0;
      int[] numArr4 = this.countArrayAux;
      edgeStamper = this;
      if (numArr4.length == 0) {
         comparable = null;
      } else {
         int num11 = numArr4[0];
         boolean flag7 = false;
         Comparable comparable4 = this.refAlt.getListNext().get(num11).getIntNext();
         int num12 = 1;
         num = ArraysKt.getLastIndex(numArr4);
         if (num12 <= num) {
            while (true) {
               num2 = numArr4[num12];
               boolean flag8 = false;
               Comparable comparable5 = this.refAlt.getListNext().get(num2).getIntNext();
               if (comparable4.compareTo(comparable5) > 0) {
                  comparable4 = comparable5;
               }

               if (num12 == num) {
                  break;
               }

               num12++;
            }
         }

         comparable = comparable4;
      }

      edgeStamper.countNext = (Integer)comparable != null ? (Integer)comparable : 0;
      this.long2LongOpenHashMap = new Long2LongOpenHashMap();
      int num13 = 0;
      long[][] longValArr = new long[5][];
      edgeStamper = this;

      while (num13 < 5) {
         int num14 = num13;
         longValArr[num14] = new long[this.countArrayAlt.length * 3];
         num13++;
      }

      edgeStamper.longValArrayArray = longValArr;
      this.long2ObjectLinkedOpenHashMap = new Long2ObjectLinkedOpenHashMap();
      this.longValArrayAlt = new long[this.countArrayMain.length];
      this.longValArrayNext = new long[this.countArrayMain.length];
      this.longValArrayMain = new long[this.countArrayMain.length];
      this.longValArraySub = new long[this.countArrayMain.length];
      this.longValArrayExtra = new long[this.countArrayMain.length];
      this.longValArrayCore = new long[this.countArrayMain.length];
      this.longValArrayAux = new long[this.countArrayMain.length];
      this.longValArray_8 = new long[this.refExtra.getInt()];
      this.longValArray_9 = new long[this.refExtra.getIntMain()];
      this.longValArray_10 = new long[this.refExtra.getIntMain()];
      this.countArray_8 = new int[this.refExtra.getIntMain()];
      this.countArray_9 = new int[this.refArray.length];
      this.countArrayArray = this.refExtra.getCore();
      this.refArrayAlt = this.refExtra.get_10();
      this.countArray_10 = this.refExtra.get_15();
      this.countArray_11 = this.refExtra.getAlt();
      this.countArray_12 = this.refExtra.get_11();
      this.countArray_13 = this.refExtra.get_14();
      this.countArray_14 = this.refExtra.getEx();
      this.countArray_15 = this.refExtra.getExtra();
      this.longValArray_11 = new long[this.countArrayMain.length];
   }

   public final void updateNext() {
      TerrainWatch terrainWatch = this.refSub;
      boolean flag2 = false;
      List list = terrainWatch.getList();
      if (list == null) {
         boolean flag3 = false;
         this.updateAlt();
      } else {
         for (CellBox cellBox : (Iterable<CellBox>)list) {
            CellBox cellBox2 = cellBox;
            boolean flag4 = false;
            this.refMain.apply(cellBox2);
            this.applyAlt(cellBox2);
            this.apply(cellBox2);
         }
      }
   }

   public final void updateAlt() {
      this.refMain.update();
      this.long2ObjectLinkedOpenHashMap.clear();
      this.long2LongOpenHashMap.clear();
   }

   public final void apply(CellBox arg) {
      if (!this.long2LongOpenHashMap.isEmpty()) {
         int num = arg.getIntRange().getFirst() - 2 >> 6;
         int num2 = arg.getIntRange().getLast() + 2 >> 6;
         if (num <= num2) {
            while (true) {
               int num3 = arg.getIntRangeAlt().getFirst() - 2 - 1;
               int num4 = arg.getIntRangeAlt().getLast() + 2 + 2;
               if (num3 <= num4) {
                  while (true) {
                     int num5 = arg.getIntRangeNext().getFirst() - 2;
                     int num6 = arg.getIntRangeNext().getLast() + 2;
                     if (num5 <= num6) {
                        while (true) {
                           this.long2LongOpenHashMap.remove(BlockPos.asLong(num, num3, num5));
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
      }
   }

   public final long computeLongNext(int i, int j, int k) {
      long longVal2 = BlockPos.asLong(i, j, k);
      if (this.long2LongOpenHashMap.containsKey(longVal2)) {
         return this.long2LongOpenHashMap.get(longVal2);
      }

      long longVal3 = this.computeLongAlt(i, j, k);
      long longVal4 = longVal3;
      boolean flag2 = false;
      this.long2LongOpenHashMap.put(longVal2, longVal4);
      return longVal3;
   }

   public final long computeLong(int i, int j, int k, MotionTemplate arg) {
      int num = (i << 6) + arg.getInt();
      long longVal2 = this.computeLongNext(num >> 6, j + arg.getIntNext(), k + arg.getIntAlt());
      int num2 = num & 63;
      return num2 == 0 ? longVal2 : longVal2 >>> num2 | this.computeLongNext((num >> 6) + 1, j + arg.getIntNext(), k + arg.getIntAlt()) << 64 - num2;
   }

   public final void applyAlt(CellBox arg) {
      CellBox cellBox = this.refAlt.compute(arg, this.ref).compute(-2, 2, -3, 3, -2, 2);
      LongBidirectionalIterator longBidirectionalIterator = ((LongSortedSet)this.long2ObjectLinkedOpenHashMap.keySet()).iterator();
      Intrinsics.checkNotNullExpressionValue(longBidirectionalIterator, "");
      LongBidirectionalIterator longBidirectionalIterator2 = longBidirectionalIterator;

      while (longBidirectionalIterator2.hasNext()) {
         long longVal2 = longBidirectionalIterator2.nextLong();
         int num = BlockPos.unpackLongX(longVal2) << 6;
         int num2 = BlockPos.unpackLongY(longVal2);
         int num3 = BlockPos.unpackLongZ(longVal2);
         if (cellBox.matches(num, num2, num3, num + 63, num2, num3)) {
            longBidirectionalIterator2.remove();
         }
      }
   }

   @Nullable
   public final CoarseEdge compute(@NotNull MotionTemplate arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.updateNext();
      StampLayout.Program program = this.refArray[arg.getIntMain()];
      if (program == null) {
         return arg.computeAlt(this.ref, arg2);
      }

      StampLayout.Program program2 = program;
      long[] longValArr = this.compute(arg2.getIntExtra() >> 6, arg2.getIntSub(), arg2.getInt());
      long longVal2 = 1L << arg2.getIntExtra();
      if ((longValArr[program2.getIntNext()] & longVal2) != 0L) {
         return arg.computeAlt(this.ref, arg2);
      }

      if (program2.getListAlt() == null) {
         return (longValArr[program2.getIntNext() + 1] & longVal2) != 0L ? arg.compute(this.ref, arg2, null, false) : null;
      }

      StampProgram.Candidate candidate = this.compute(program2, longValArr, longVal2);
      if (candidate == null) {
         return null;
      }

      StampProgram.Candidate candidate2 = candidate;
      return arg.compute(this.ref, arg2, candidate2, (longValArr[program2.getIntNext() + 1] & longVal2) != 0L);
   }

   @NotNull
   public final RowEdges computeAlt(int i, int j, int k) {
      long[] longValArr = this.compute(i, j, k, this.longValArray_8);
      long longVal2 = this.longVal;
      if (longVal2 == 0L) {
         return RowEdges.REF.get();
      }

      RowEdges.Builder builder = new RowEdges.Builder();
      int num = 0;

      for (int num2 = this.countSub; num < num2; num++) {
         int num3 = this.countArray_9[num];
         boolean flag2 = false;
         StampLayout.Program program = this.refArray[num3];
         Intrinsics.checkNotNull(this.refArray[num3]);
         this.apply(builder, num3, program, longValArr, longVal2);
      }

      this.apply(longValArr);
      int[] numArr = this.countArrayCore;
      int num4 = 0;

      for (int num5 = numArr.length; num4 < num5; num4++) {
         int num6 = numArr[num4];
         this.apply(builder, num6, 0L, 0L, 0L, longVal2 & this.computeLong(i, j, k, this.refAlt.getListNext().get(num6)));
      }

      if (this.countArrayAux.length != 0
         && this.ref.matches((i << 6) - this.countAlt, j + this.countNext, k - this.countAlt, (i << 6) + 63 + this.countAlt, j + 2, k + this.countAlt)) {
         int[] numArr2 = this.countArrayAux;
         num4 = 0;

         for (int num7 = numArr2.length; num4 < num7; num4++) {
            int num8 = numArr2[num4];
            this.apply(builder, num8, 0L, 0L, 0L, longVal2);
         }
      }

      return builder.compute(this.refAlt.getNext());
   }

   public final void apply(long[] ls) {
      int num = 0;

      for (int num2 = this.countSub; num < num2; num++) {
         StampLayout.Program program = this.refArray[this.countArray_9[num]];
         Intrinsics.checkNotNull(this.refArray[this.countArray_9[num]]);
         StampLayout.Program program2 = program;
         ArraysKt.fill(ls, 0L, program2.getIntNext(), program2.getIntNext() + program2.getIntAlt());
      }
   }

   public final void apply(RowEdges.Builder arg, int i, StampLayout.Program arg2, long[] ls, long l) {
      long longVal2 = ls[arg2.getIntNext()] & l;
      List list = arg2.getListAlt();
      if (list == null) {
         long longVal3 = ls[arg2.getIntNext() + 1] & l;
         this.apply(arg, i, longVal3, longVal3, 0L, longVal2);
      } else {
         long longVal4 = 0L;
         long longVal5 = 0L;
         long longVal6 = 0L;
         long longVal7 = ls[arg2.getIntNext() + 1];
         int num = 0;

         for (int num2 = list.size(); num < num2; num++) {
            long longVal8 = ls[arg2.getIntNext() + 2 + num] & l;
            longVal4 |= longVal8;
            longVal5 |= longVal8 & this.computeLong((StampProgram.Candidate)list.get(num), longVal7);
         }

         num = arg2.getIntNext() + 2 + list.size();
         long longVal9 = 0L;
         int num3 = 0;

         for (int num4 = arg2.getIntMain(); num3 < num4; num3++) {
            longVal9 |= ls[num + num3];
         }

         longVal9 &= l;

         while (longVal9 != 0L) {
            num3 = Long.numberOfTrailingZeros(longVal9);
            longVal9 &= longVal9 - 1L;
            long longVal10 = 1L << num3;
            int num5 = 0;
            int num6 = 0;

            for (int num7 = arg2.getIntMain(); num6 < num7; num6++) {
               if ((ls[num + num6] & longVal10) != 0L) {
                  num5 |= 1 << num6;
               }
            }

            StampProgram.Candidate candidate = arg2.getList().get(num5 - 1);
            longVal4 |= longVal10;
            longVal6 |= longVal10;
            if (candidate.matches((longVal7 & longVal10) != 0L)) {
               longVal5 |= longVal10;
            }

            arg.apply(i, num3, candidate.getDouble());
         }

         this.apply(arg, i, longVal4, longVal5, longVal6, longVal2);
      }
   }

   public final void apply(RowEdges.Builder arg, int i, long l, long m, long n, long o) {
      if (l != 0L || o != 0L) {
         arg.apply(i, l, m, n, o);
      }
   }

   public final long computeLong(StampProgram.Candidate arg, long l) {
      return (arg.checkAlt() ? ~l : 0L) | (arg.check() ? l : 0L);
   }

   public final StampProgram.Candidate compute(StampLayout.Program arg, long[] ls, long l) {
      List list = arg.getListAlt();
      Intrinsics.checkNotNull(list);
      List list2 = list;
      int num = 0;

      for (int num2 = list2.size(); num < num2; num++) {
         if ((ls[arg.getIntNext() + 2 + num] & l) != 0L) {
            return (StampProgram.Candidate)list2.get(num);
         }
      }

      num = arg.getIntNext() + 2 + list2.size();
      int num3 = 0;
      int num4 = 0;

      for (int num5 = arg.getIntMain(); num4 < num5; num4++) {
         if ((ls[num + num4] & l) != 0L) {
            num3 |= 1 << num4;
         }
      }

      return num3 == 0 ? null : arg.getList().get(num3 - 1);
   }

   public final long[] compute(int i, int j, int k) {
      long longVal2 = BlockPos.asLong(i, j, k);
      long[] longValArr = (long[])this.long2ObjectLinkedOpenHashMap.getAndMoveToLast(longVal2);
      if (longValArr != null) {
         long[] longValArr2 = longValArr;
         boolean flag2 = false;
         return longValArr2;
      }

      longValArr = this.compute(i, j, k, new long[this.refExtra.getInt()]);
      this.long2ObjectLinkedOpenHashMap.putAndMoveToLast(longVal2, longValArr);
      if (this.long2ObjectLinkedOpenHashMap.size() > 1024) {
         this.long2ObjectLinkedOpenHashMap.removeFirst();
      }

      return longValArr;
   }

   public final long computeLongAlt(int i, int j, int k) {
      this.flag = false;
      this.flagAlt = false;
      this.flagNext = false;
      this.flagMain = false;
      this.apply(i, j, k, 0, this.count);
      return this.getLong();
   }

   public final long getLong() {
      int[] numArr = this.countArray;
      int num = numArr[0];
      int num2 = numArr[1];
      int num3 = numArr[2];
      int num4 = numArr[3];
      int[] numArr2 = this.countArray;
      int num5 = 0;

      for (int num6 = numArr2.length; num5 < num6; num5++) {
         int num7 = numArr2[num5];
         this.apply(num7);
      }

      return this.computeLongMain(num2) & ~(this.computeLongExtra(num3) | this.computeLongExtra(num4))
         | this.computeLongCore(num3)
         | this.computeLongAlt(num3)
         | this.computeLong(num)
         | this.computeLong(num2)
         | this.computeLong(num3)
         | this.computeLong(num4);
   }

   public final long computeLong(int i, int j, int k) {
      long longVal2 = this.getLong();
      long longVal3 = 0L;
      long longVal4 = longVal2;

      while (longVal4 != 0L) {
         int num = Long.numberOfTrailingZeros(longVal4);
         longVal4 &= longVal4 - 1L;
         if (this.refNext.matches(new Stance((i << 6) + num, j, k))) {
            longVal3 |= 1L << num;
         }
      }

      return longVal3;
   }

   public final long[] compute(int i, int j, int k, long[] ls) {
      this.flag = false;
      this.flagAlt = false;
      this.flagNext = false;
      this.flagMain = false;
      this.apply(i, j, k, 0, this.count);
      long longVal2 = this.computeLong(i, j, k);
      this.longVal = longVal2;
      this.countSub = 0;
      if (longVal2 == 0L) {
         return ls;
      }

      this.apply(i, j, k, this.count, this.countArrayAlt.length);
      long longVal3 = 0L;
      int num = 0;

      for (int num2 = this.countArrayMain.length; num < num2; num++) {
         this.apply(num);
         longVal3 |= this.longValArray_11[num];
      }

      this.longValAlt = longVal3;
      num = this.countMain++;
      if (this.flag) {
         this.update();
      }

      boolean flag2 = this.flag || this.flagAlt;
      int num3 = this.flag ? 0 : (this.flagAlt ? 0 : 1) | (this.flagNext ? 0 : 2);
      int[] numArr = this.countArrayExtra;
      int num4 = 0;

      for (int num5 = numArr.length; num4 < num5; num4++) {
         int num6 = numArr[num4];
         if ((this.countArray_10[num6] & num3) == 0) {
            long longVal4 = longVal2;
            long longVal5 = 0L;
            int num7 = this.countArray_11[num6];

            for (int num8 = this.countArray_11[num6 + 1]; num7 < num8; num7++) {
               int num9 = this.countArray_12[num7];
               if (this.countArray_8[num9] != this.countMain) {
                  this.longValArray_9[num9] = this.computeLongSub(num9);
                  this.countArray_8[num9] = this.countMain;
               }

               long longVal6 = this.flag ? this.longValArray_10[num9] : 0L;
               longVal5 |= longVal6;
               longVal4 &= this.longValArray_9[num9] | longVal6;
               if (longVal4 == 0L) {
                  break;
               }
            }

            if (longVal4 != 0L) {
               StampLayout.Program program = this.refArray[num6];
               Intrinsics.checkNotNull(this.refArray[num6]);
               StampLayout.Program program2 = program;
               int[] numArr2 = this.countArray_9;
               int num10 = this.countSub++;
               numArr2[num10] = num6;
               long longVal7 = longVal4 & longVal5;
               long longVal8 = longVal4 & ~longVal5;
               if (longVal8 != 0L) {
                  long longVal9 = 0L;
                  int[] numArr3 = program2.getCore();
                  int num11 = 0;

                  for (int num12 = numArr3.length; num11 < num12; num11++) {
                     int num13 = numArr3[num11];
                     longVal9 |= this.computeLong(num13);
                  }

                  longVal7 |= longVal8 & longVal9;
                  longVal8 &= ~longVal9;
               }

               ls[program2.getIntNext()] = longVal7;
               if (longVal8 != 0L) {
                  List list = program2.getListAlt();
                  if (list == null) {
                     ls[program2.getIntNext() + 1] = longVal8;
                  } else if (!list.isEmpty()) {
                     int num14 = program2.getIntNext() + 1;
                     StampLayout.Clause clause = program2.getExtra();
                     Intrinsics.checkNotNull(clause);
                     ls[num14] = this.computeLong(clause);
                     long longVal10 = longVal8;
                     int num15 = 0;

                     for (int num16 = list.size(); num15 < num16 && longVal10 != 0L; num15++) {
                        int[] numArr4 = program2.getSub()[num15];
                        long longVal11 = numArr4.length == 0 ? -1L : 0L;
                        int num17 = 0;

                        for (int num18 = numArr4.length; num17 < num18; num17++) {
                           int num19 = numArr4[num17];
                           longVal11 |= this.computeLongMain(num19);
                        }

                        if (flag2 && (this.longValAlt & longVal10) != 0L) {
                           long longVal12 = longVal10;
                           long longVal13 = 0L;
                           int[] numArr5 = program2.getAlt()[num15];
                           int num20 = 0;

                           for (int num21 = numArr5.length; num20 < num21; num20++) {
                              int num22 = numArr5[num20];
                              int num23 = num22 >>> 1;
                              long longVal14 = this.longValArray_11[num23] & longVal12;
                              longVal7 |= longVal14;
                              longVal12 &= ~longVal14;
                              if ((num22 & 1) != 0) {
                                 long longVal15 = this.computeLongExtra(num23) & longVal12;
                                 longVal13 |= longVal15;
                                 longVal12 &= ~longVal15;
                              }

                              if (longVal12 == 0L) {
                                 break;
                              }
                           }

                           long longVal16 = longVal12 & longVal11;
                           ls[program2.getIntNext() + 2 + num15] = longVal16;
                           longVal10 = longVal13 | longVal12 & ~longVal16;
                        } else {
                           long longVal17 = 0L;
                           int[] numArr6 = program2.get_10()[num15];
                           int num24 = 0;

                           for (int num25 = numArr6.length; num24 < num25; num24++) {
                              int num26 = numArr6[num24];
                              longVal17 |= this.computeLongExtra(num26) & longVal10;
                              if (longVal17 == longVal10) {
                                 break;
                              }
                           }

                           long longVal18 = longVal10 & ~longVal17 & longVal11;
                           ls[program2.getIntNext() + 2 + num15] = longVal18;
                           longVal10 &= ~longVal18;
                        }
                     }

                     ls[program2.getIntNext()] = longVal10 != 0L ? longVal7 | this.computeLong(program2, longVal10, ls, flag2) : longVal7;
                  }
               }
            }
         }
      }

      return ls;
   }

   public final void update() {
      java.util.Arrays.fill(this.longValArray_10, 0L);
      int num = 0;

      for (int num2 = this.countArrayMain.length; num < num2; num++) {
         long longVal2 = this.longValArrayExtra[num];
         if (longVal2 != 0L) {
            int[] numArr = this.countArrayArray[num];
            int num3 = 0;

            for (int num4 = numArr.length; num3 < num4; num3++) {
               int num5 = numArr[num3];
               this.longValArray_10[num5] = this.longValArray_10[num5] | longVal2;
            }
         }
      }
   }

   public final long computeLong(StampLayout.Program arg, long l, long[] ls, boolean bl) {
      int num = ((Object[])arg.getAux()).length;
      ArraysKt.fill(this.longValArray, 0L, 0, num);
      long longVal2 = l;
      int num2 = 0;

      for (int num3 = arg.getNext().length; num2 < num3; num2++) {
         long longVal3 = this.computeLongExtra(arg.getNext()[num2]) & longVal2;
         if (longVal3 != 0L) {
            int num4 = arg.getEx()[num2];
            this.longValArray[num4] = this.longValArray[num4] | longVal3;
            longVal2 &= ~longVal3;
            if (longVal2 == 0L) {
               break;
            }
         }
      }

      long longVal4 = longVal2;
      int num5 = arg.getIntNext() + 2;
      List list = arg.getListAlt();
      Intrinsics.checkNotNull(list);
      int num6 = num5 + list.size();

      for (int num7 = 0; num7 < num; num7++) {
         long longVal5 = this.longValArray[num7];
         int[][] numArr = arg.getAux()[num7];
         int[][] numArr2 = arg.getExt()[num7];
         int num8 = 0;

         for (int num9 = ((Object[])numArr).length; num8 < num9 && longVal5 != 0L; num8++) {
            long longVal6 = 0L;
            int[] numArr3 = numArr[num8];
            int num10 = 0;

            for (int num11 = numArr3.length; num10 < num11; num10++) {
               int num12 = numArr3[num10];
               longVal6 |= this.computeLongExtra(num12) & longVal5;
               if (longVal6 == longVal5) {
                  break;
               }
            }

            long longVal7 = longVal5 & ~longVal6;
            if (longVal7 != 0L && bl && (this.longValAlt & longVal7) != 0L) {
               long longVal8 = 0L;
               int[] numArr4 = numArr2[num8];
               int num13 = 0;

               for (int num14 = numArr4.length; num13 < num14; num13++) {
                  int num15 = numArr4[num13];
                  longVal8 |= this.longValArray_11[num15];
               }

               longVal4 |= longVal7 & longVal8;
               longVal7 &= ~longVal8;
            }

            long longVal9 = longVal7;
            if (longVal9 != 0L) {
               int num16 = arg.getMain()[num7] + num8 + 1;
               int num17 = 0;

               for (int num18 = arg.getIntMain(); num17 < num18; num17++) {
                  if ((num16 & 1 << num17) != 0) {
                     ls[num6 + num17] = ls[num6 + num17] | longVal9;
                  }
               }
            }

            longVal5 = longVal6;
         }
      }

      return longVal4;
   }

   public final long computeLong(StampLayout.Clause arg) {
      int num = arg.getInt();
      if (this.countArray_8[num] == this.countMain) {
         return this.longValArray_9[num];
      }

      this.countArray_8[num] = this.countMain;
      long longVal2 = this.computeLongSub(num);
      long longVal3 = longVal2;
      boolean flag2 = false;
      this.longValArray_9[num] = longVal3;
      return longVal2;
   }

   public final long computeLongSub(int i) {
      int num = this.countArray_13[i];
      int num2 = this.countArray_13[i + 1];
      if (num == num2) {
         StampLayout.Clause clause = this.refArrayAlt[i];
         if (clause.getAlt() != null) {
            return -1L;
         }

         ClauseDiagram clauseDiagram = clause.getNext();
         if (clauseDiagram == null) {
            return 0L;
         }

         ClauseDiagram clauseDiagram2 = clauseDiagram;
         return this.computeLong(clauseDiagram2, clauseDiagram2.getInt(), clause.get());
      } else {
         long longVal2 = -1L;

         for (int num3 = num; num3 < num2; num3++) {
            int num4 = this.countArray_15[num3];
            if (num4 != 31) {
               longVal2 &= this.computeLong(num4, this.countArray_14[num3]);
               if (longVal2 == 0L) {
                  break;
               }
            }
         }

         return longVal2;
      }
   }

   public final long computeLong(ClauseDiagram arg, int i, int[] is) {
      if (i == -1) {
         return -1L;
      }

      if (i == -2) {
         return 0L;
      }

      int num = is[arg.computeIntAlt(i)];
      long longVal2 = 0L;
      int num2 = arg.computeIntMain(i);

      for (int num3 = arg.computeInt(i); num2 < num3; num2++) {
         long longVal3 = this.computeLong(arg, arg.computeIntNext(num2), is);
         if (longVal3 != 0L) {
            longVal2 |= this.computeLong(arg.computeIntSub(num2), num) & longVal3;
         }
      }

      return longVal2;
   }

   public final long computeLong(int i, int j) {
      long longVal2 = 0L;
      if ((i & 1) != 0) {
         longVal2 |= this.longValArrayAux[j];
      }

      if ((i & 2) != 0) {
         longVal2 |= this.computeLongMain(j);
      }

      if ((i & 4) != 0) {
         longVal2 |= this.computeLongNext(j);
      }

      if ((i & 8) != 0) {
         longVal2 |= this.computeLongCore(j);
      }

      if ((i & 16) != 0) {
         longVal2 |= this.computeLongAlt(j);
      }

      return longVal2;
   }

   public final void apply(int i) {
      long longVal2 = this.computeLong(this.longValArrayArray[CellClass.rw.getInt()], i);
      long longVal3 = this.flagMain ? this.computeLong(this.longValArrayArray[CellClass.rx.getInt()], i) : 0L;
      long longVal4 = this.flagAlt ? this.computeLong(this.longValArrayArray[CellClass.ry.getInt()], i) : 0L;
      long longVal5 = this.flagNext ? this.computeLong(this.longValArrayArray[CellClass.rA.getInt()], i) : 0L;
      long longVal6 = this.flag ? this.computeLong(this.longValArrayArray[CellClass.rz.getInt()], i) : 0L;
      long longVal7 = longVal2 | longVal3 | longVal5;
      this.longValArrayAlt[i] = longVal2;
      this.longValArrayNext[i] = longVal3;
      this.longValArrayMain[i] = longVal4;
      this.longValArraySub[i] = longVal5;
      this.longValArrayExtra[i] = longVal6;
      this.longValArrayCore[i] = longVal7;
      this.longValArrayAux[i] = ~(longVal7 | longVal4);
      this.longValArray_11[i] = longVal6 | longVal4;
   }

   public final void apply(int i, int j, int k, int l, int m) {
      for (int num = l; num < m; num++) {
         this.refMain.apply(i, j + this.countArrayAlt[num], k + this.countArrayNext[num], this.longValArrayArray, num * 3);
      }

      long[] longValArr = this.longValArrayArray[CellClass.rz.getInt()];
      long[] longValArr2 = this.longValArrayArray[CellClass.ry.getInt()];
      long[] longValArr3 = this.longValArrayArray[CellClass.rA.getInt()];
      long[] longValArr4 = this.longValArrayArray[CellClass.rx.getInt()];
      int num2 = l * 3;

      for (int num3 = m * 3; num2 < num3; num2++) {
         if (longValArr[num2] != 0L) {
            this.flag = true;
         }

         if (longValArr2[num2] != 0L) {
            this.flagAlt = true;
         }

         if (longValArr3[num2] != 0L) {
            this.flagNext = true;
         }

         if (longValArr4[num2] != 0L) {
            this.flagMain = true;
         }
      }
   }

   public final long computeLongMain(int i) {
      return this.longValArrayAlt[i];
   }

   public final long computeLongNext(int i) {
      return this.longValArrayNext[i];
   }

   public final long computeLongCore(int i) {
      return this.longValArrayMain[i];
   }

   public final long computeLongAlt(int i) {
      return this.longValArraySub[i];
   }

   public final long computeLong(int i) {
      return this.longValArrayExtra[i];
   }

   public final long computeLongExtra(int i) {
      return this.longValArrayCore[i];
   }

   public final long computeLong(long[] ls, int i) {
      int num = this.countArrayMain[i] * 3 + 1;
      int num2 = this.countArraySub[i];
      return num2 == 0 ? ls[num] : (num2 > 0 ? ls[num] >>> num2 | ls[num + 1] << 64 - num2 : ls[num] << -num2 | ls[num - 1] >>> 64 + num2);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
