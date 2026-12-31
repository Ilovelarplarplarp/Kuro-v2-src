package kuro.neo.pathing.graph;

import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongConsumer;
import it.unimi.dsi.fastutil.longs.LongIterable;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Arrays;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LongDStarLite {
   @NotNull
   public static final LongDStarLite.Companion REF = new LongDStarLite.Companion();
   @NotNull
   public final LongGraph ref;
   public final long longVal;
   @NotNull
   public final LongHeuristic refAlt;
   @NotNull
   public final Function1<Long, String> function1;
   public long longValAlt;
   @NotNull
   public final NodeTable refNext;
   @NotNull
   public final SlotHeap refMain;
   @NotNull
   public final EdgeList refSub;
   @NotNull
   public final EdgeList refExtra;
   public final int count;
   @NotNull
   public final LongDStarLite.Queue refCore;
   public double value;
   public int countAlt;
   public double valueAlt;
   public double valueNext;
   public int countNext;
   public int countMain;
   @NotNull
   public final LongToDoubleFunction longToDoubleFunction;
   public double valueMain;
   public int countSub;
   @NotNull
   public final EdgeRelevance refAux;
   @NotNull
   public final EdgeRelevance ref_8;
   @NotNull
   public final LongPredicate longPredicate;
   public long longValNext;
   public boolean flag;
   public static final double VALUE = Double.POSITIVE_INFINITY;
   public static final double VALUEAlt = 1.0E-9;
   public static final int COUNT = 15;
   public static final int COUNTAlt = 4096;
   public static final int COUNTNext = 256;
   public static final int COUNTMain = 10000;

   public LongDStarLite(@NotNull LongGraph arg, long l, long m, @NotNull LongHeuristic arg2, @NotNull Function1<? super Long, String> function1) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(function1, "");
      this.ref = arg;
      this.longVal = m;
      this.refAlt = arg2;
      this.function1 = (Function1<Long,String>)function1;
      this.longValAlt = l;
      this.refNext = new NodeTable();
      this.refMain = new SlotHeap(0, 1, null);
      this.refSub = new EdgeList(0, 1, null);
      this.refExtra = new EdgeList(0, 1, null);
      this.count = this.refNext.computeIntAlt(this.longVal);
      this.refCore = new LongDStarLite.Queue();
      this.refNext.computeIntAlt(l);
      this.apply(this.count, 0.0);
      this.refMain.applyAlt(this.count, this.computeDouble(l, this.longVal), 0.0);
      this.countAlt = -1;
      this.countMain = -1;
      this.longToDoubleFunction = (item) -> computeDouble(this, item);
      this.countSub = -1;
      this.refAux = (k, d) -> matches(this, k, d);
      this.ref_8 = (item0, item1) -> matchesAlt(this, item0, item1);
      this.longPredicate = (k) -> matches(this, k);
   }

   public LongDStarLite(LongGraph arg, long l, long m, LongHeuristic arg2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, l, m, arg2, ((i & 16) != 0 ? LongDStarLite::formatText : function1));
   }

   public final long getLong() {
      return this.longValAlt;
   }

   @NotNull
   public final LongDStarLite.Queue getAlt() {
      return this.refCore;
   }

   public final double getDouble() {
      return this.value;
   }

   public final int getInt() {
      return this.refNext.getInt();
   }

   public final boolean matchesAlt(long l) {
      return this.refNext.computeInt(l) >= 0;
   }

   public final long computeLong(int i) {
      return this.refNext.computeLong(i);
   }

   public final void apply(@NotNull LongConsumer longConsumer) {
      Intrinsics.checkNotNullParameter(longConsumer, "");
      int num = 0;

      for (int num2 = this.refNext.getInt(); num < num2; num++) {
         longConsumer.accept(this.refNext.computeLong(num));
      }
   }

   @NotNull
   public final LongOpenHashSet getLongOpenHashSet() {
      LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
      LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
      boolean flag2 = false;
      this.apply(l -> apply(longOpenHashSet3, l));
      return longOpenHashSet2;
   }

   @NotNull
   public final EdgeList compute(long l) {
      return this.ref.compute(l);
   }

   @NotNull
   public final LongDStarLite.ComputeResult compute(long l, int i, @NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      if ((l < 0L)) {
         boolean flag2 = false;
         String str = "timeBudget must be non-negative";
         throw new IllegalArgumentException(str.toString());
      }

      if (i < 0) {
         boolean flag3 = false;
         String str2 = "maxExpansions must be non-negative";
         throw new IllegalArgumentException(str2.toString());
      }

      LongDStarLite longDStarLite = this;
      long longVal2 = l;
      int num = i;
      boolean flag4 = false;
      long longVal3 = System.nanoTime();
      long longVal4 = (((longVal2) & 1L) == 0L ? ((longVal2) >> 1) : ((longVal2) == Long.MAX_VALUE ? Long.MAX_VALUE : ((longVal2) == Long.MIN_VALUE + 1L ? Long.MIN_VALUE : ((longVal2) >> 1) * 1_000_000L)));
      int num2 = 0;
      boolean flag5 = false;
      boolean flag6 = false;
      boolean flag7 = false;
      String str3 = null;

      while (true) {
         boolean flag8 = false;
         if (!this.checkNext()) {
            break;
         }

         if ((num2 & 15) == 0 && (Boolean)function0.invoke()) {
            flag7 = true;
            break;
         }

         if (num2 >= num) {
            flag6 = true;
            break;
         }

         if ((num2 & 15) == 0 && System.nanoTime() - longVal3 >= longVal4) {
            flag5 = true;
            break;
         }

         flag8 = false;
         String str4;
         if (this.refMain.check()) {
            str4 = "queue empty while start is inconsistent: start="
               + this.function1.invoke(this.longValAlt)
               + " g="
               + this.computeDoubleNext(this.longValAlt)
               + " rhs="
               + this.computeDoubleMain(this.longValAlt);
         } else {
            label94: {
               int num3 = this.refMain.getIntAlt();
               double dVal = this.refNext.computeDoubleAlt(num3);
               double dVal2 = this.refNext.computeDouble(num3);
               if (num3 == this.countAlt && dVal == this.valueAlt && dVal2 == this.valueNext) {
                  this.countNext++;
                  if (this.countNext >= 4096) {
                     str4 = "node "
                        + this.function1.invoke(this.refNext.computeLong(num3))
                        + " re-processed "
                        + this.countNext
                        + " times with g="
                        + dVal
                        + " rhs="
                        + dVal2
                        + " key=("
                        + this.refMain.getDoubleAlt()
                        + ", "
                        + this.refMain.getDouble()
                        + ") km="
                        + this.value;
                     break label94;
                  }
               } else {
                  this.countAlt = num3;
                  this.valueAlt = dVal;
                  this.valueNext = dVal2;
                  this.countNext = 0;
               }

               str4 = null;
            }
         }

         str3 = str4;
         if (str3 != null) {
            break;
         }

         longDStarLite.updateAlt();
         num2++;
      }

      return new LongDStarLite.ComputeResult(num2, flag5, flag6, flag7, !longDStarLite.checkNext(), str3, false, 64, null);
   }

   public static LongDStarLite.ComputeResult compute(LongDStarLite arg, long l, int i, Function0 function0, int j, Object object) {
      if ((j & 1) != 0) {
         l = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
      }

      if ((j & 2) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((j & 4) != 0) {
         function0 = LongDStarLite::checkMain;
      }

      return arg.compute(l, i, function0);
   }

   @NotNull
   public final LongDStarLite.ComputeResult compute(double d, long l, int i, @NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      if (!(d >= 0.0)) {
         boolean flag2 = false;
         String str = "extraTicks must be non-negative";
         throw new IllegalArgumentException(str.toString());
      }

      if (i < 0) {
         boolean flag3 = false;
         String str2 = "maxExpansions must be non-negative";
         throw new IllegalArgumentException(str2.toString());
      }

      double dVal = this.computeDoubleNext(this.longValAlt);
      if (!(Math.abs(dVal) <= Double.MAX_VALUE)) {
         return new LongDStarLite.ComputeResult(0, false, false, (Boolean)function0.invoke(), true, null, false, 96, null);
      }

      double dVal2 = dVal + this.value + d;
      LongDStarLite longDStarLite = this;
      long longVal2 = l;
      int num = i;
      boolean flag4 = false;
      long longVal3 = System.nanoTime();
      long longVal4 = (((longVal2) & 1L) == 0L ? ((longVal2) >> 1) : ((longVal2) == Long.MAX_VALUE ? Long.MAX_VALUE : ((longVal2) == Long.MIN_VALUE + 1L ? Long.MIN_VALUE : ((longVal2) >> 1) * 1_000_000L)));
      int num2 = 0;
      boolean flag5 = false;
      boolean flag6 = false;
      boolean flag7 = false;
      Object obj = null;

      while (true) {
         boolean flag8 = false;
         if (this.refMain.check() || !(this.refMain.getDoubleAlt() <= dVal2)) {
            break;
         }

         if ((num2 & 15) == 0 && (Boolean)function0.invoke()) {
            flag7 = true;
            break;
         }

         if (num2 >= num) {
            flag6 = true;
            break;
         }

         if ((num2 & 15) == 0 && System.nanoTime() - longVal3 >= longVal4) {
            flag5 = true;
            break;
         }

         flag8 = false;
         obj = null;
         longDStarLite.updateAlt();
         num2++;
      }

      return new LongDStarLite.ComputeResult(num2, flag5, flag6, flag7, !longDStarLite.checkNext(), (String)obj, false, 64, null);
   }

   public static LongDStarLite.ComputeResult compute(LongDStarLite arg, double d, long l, int i, Function0 function0, int j, Object object) {
      if ((j & 2) != 0) {
         l = DurationKt.toDuration(50, DurationUnit.MILLISECONDS);
      }

      if ((j & 4) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((j & 8) != 0) {
         function0 = LongDStarLite::checkAlt;
      }

      return arg.compute(d, l, i, function0);
   }

   public final LongDStarLite.ComputeResult compute(long l, int i, Function0<Boolean> function0, Function0<Boolean> function02, Function0<String> function03) {
      boolean flag2 = false;
      long longVal2 = System.nanoTime();
      long longVal3 = (((l) & 1L) == 0L ? ((l) >> 1) : ((l) == Long.MAX_VALUE ? Long.MAX_VALUE : ((l) == Long.MIN_VALUE + 1L ? Long.MIN_VALUE : ((l) >> 1) * 1_000_000L)));
      int num = 0;
      boolean flag3 = false;
      boolean flag4 = false;
      boolean flag5 = false;
      String str = null;

      while (function02.invoke()) {
         if ((num & 15) == 0 && (Boolean)function0.invoke()) {
            flag5 = true;
            break;
         }

         if (num >= i) {
            flag4 = true;
            break;
         }

         if ((num & 15) == 0 && System.nanoTime() - longVal2 >= longVal3) {
            flag3 = true;
            break;
         }

         str = (String)function03.invoke();
         if (str != null) {
            break;
         }

         this.updateAlt();
         num++;
      }

      return new LongDStarLite.ComputeResult(num, flag3, flag4, flag5, !this.checkNext(), str, false, 64, null);
   }

   public final void updateAlt() {
      int num = this.refMain.getIntAlt();
      double dVal = this.refNext.computeDoubleAlt(num);
      double dVal2 = this.refNext.computeDouble(num);
      double dVal3 = Math.min(dVal, dVal2);
      double dVal4 = this.computeDouble(num, dVal3);
      if (this.refMain.matchesAlt(dVal4, dVal3)) {
         this.refMain.applyAlt(num, dVal4, dVal3);
      } else if (dVal > dVal2) {
         this.applyAlt(num, dVal2);
         this.refMain.matchesAlt(num);
         this.valueMain = dVal2;
         EdgeList edgeList = this.ref.compute(this.refNext.computeLong(num), this.refExtra, this.refAux);
         int num2 = 0;

         for (int num3 = edgeList.getInt(); num2 < num3; num2++) {
            int num4 = this.refNext.computeIntAlt(edgeList.computeLong(num2));
            if (num4 != this.count) {
               double dVal5 = edgeList.computeDouble(num2) + dVal2;
               if (dVal5 < this.refNext.computeDouble(num4)) {
                  this.refNext.apply(num4, num);
               }

               this.apply(num4, Math.min(this.refNext.computeDouble(num4), dVal5));
            }

            this.applyAlt(num4);
         }
      } else {
         this.applyAlt(num, Double.POSITIVE_INFINITY);
         this.countSub = num;
         EdgeList edgeList2 = this.ref.compute(this.refNext.computeLong(num), this.refExtra, this.ref_8);
         int num5 = 0;

         for (int num6 = edgeList2.getInt(); num5 < num6; num5++) {
            int num7 = this.refNext.computeIntAlt(edgeList2.computeLong(num5));
            int num8 = this.refNext.computeInt(num7);
            if (num8 == num || num8 == -1) {
               this.apply(num7);
            }
         }

         if (edgeList2.computeInt(this.refNext.computeLong(num)) < 0) {
            this.apply(num);
         }
      }
   }

   public final void apply(long l) {
      if (l != this.longValAlt) {
         long longVal2 = this.longValAlt;
         this.longValAlt = l;
         this.value = this.value + this.computeDouble(longVal2, l);
         this.apply(this.refNext.computeIntAlt(l));
      }
   }

   public final void update() {
      int[] numArr = this.refMain.get();
      int num = 0;

      for (int num2 = numArr.length; num < num2; num++) {
         int num3 = numArr[num];
         double dVal = Math.min(this.refNext.computeDoubleAlt(num3), this.refNext.computeDouble(num3));
         this.refMain.applyAlt(num3, this.computeDouble(num3, dVal), dVal);
      }
   }

   public final boolean matches(@NotNull LongIterable longIterable, boolean bl) {
      Intrinsics.checkNotNullParameter(longIterable, "");
      LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
      LongIterator longIterator = longIterable.iterator();
      Intrinsics.checkNotNullExpressionValue(longIterator, "");
      LongIterator longIterator2 = longIterator;

      while (longIterator2.hasNext()) {
         longOpenHashSet2.add(longIterator2.nextLong());
      }

      long[] longValArr = longOpenHashSet2.toLongArray();
      Intrinsics.checkNotNull(longValArr);
      ArraysKt.sort(longValArr);
      boolean flag2 = false;
      long[] longValArr2 = longValArr;
      int num = 0;

      for (int num2 = longValArr2.length; num < num2; num++) {
         long longVal2 = longValArr2[num];
         int num3 = this.refNext.computeInt(longVal2);
         if (num3 >= 0) {
            if (this.matchesAlt(num3)) {
               flag2 = true;
            }

            if (bl && LongDStarLite.Companion.matches(REF, this.refNext.computeDoubleAlt(num3), this.refNext.computeDouble(num3), 0.0, 4, null)) {
               EdgeList edgeList = this.ref.compute(longVal2, this.refExtra, this.longPredicate).getNext();
               int num4 = 0;

               for (int num5 = edgeList.getInt(); num4 < num5; num4++) {
                  if (this.matches(edgeList.computeLong(num4))) {
                     flag2 = true;
                  }
               }
            }
         }
      }

      return flag2;
   }

   public static boolean matches(LongDStarLite arg, LongIterable longIterable, boolean bl, int i, Object object) {
      if ((i & 2) != 0) {
         bl = true;
      }

      return arg.matches(longIterable, bl);
   }

   public final boolean matches(@NotNull LongIterable longIterable) {
      Intrinsics.checkNotNullParameter(longIterable, "");
      boolean flag2 = false;
      LongIterator longIterator = longIterable.iterator();
      Intrinsics.checkNotNullExpressionValue(longIterator, "");
      LongIterator longIterator2 = longIterator;

      while (longIterator2.hasNext()) {
         if (this.matches(longIterator2.nextLong())) {
            flag2 = true;
         }
      }

      return flag2;
   }

   public final boolean matches(long l) {
      if (this.refNext.computeInt(l) >= 0) {
         return false;
      }

      double dVal = this.computeDoubleAlt(l);
      if (!(Math.abs(dVal) <= Double.MAX_VALUE)) {
         return false;
      }

      int num = this.countMain;
      int num2 = this.refNext.computeIntAlt(l);
      this.apply(num2, dVal);
      this.refNext.apply(num2, num);
      this.applyAlt(num2);
      return true;
   }

   public final boolean matchesNext(long l) {
      int num = this.refNext.computeInt(l);
      return num >= 0 && LongDStarLite.Companion.matches(REF, this.refNext.computeDoubleAlt(num), this.refNext.computeDouble(num), 0.0, 4, null);
   }

   public final boolean matchesAlt(int i) {
      double dVal = this.refNext.computeDouble(i);
      this.apply(i);
      return !LongDStarLite.Companion.matches(REF, dVal, this.refNext.computeDouble(i), 0.0, 4, null);
   }

   public final void applyNext(long l) {
      this.apply(this.refNext.computeIntAlt(l));
   }

   public final void applyAlt(long l) {
      int num = this.refNext.computeInt(l);
      if (num >= 0) {
         this.apply(num);
      } else if (l != this.longVal && this.flag && Math.abs(this.computeDoubleAlt(l)) <= Double.MAX_VALUE) {
         this.apply(this.refNext.computeIntAlt(l));
      }
   }

   public final void apply(long l, long m, double d) {
      int num = this.refNext.computeInt(l);
      int num2 = this.refNext.computeInt(m);
      if (num >= 0 && num2 >= 0 && num != this.count) {
         double dVal = d + this.refNext.computeDoubleAlt(num2);
         if (dVal < this.refNext.computeDouble(num)) {
            this.apply(num, dVal);
            this.refNext.apply(num, num2);
            this.applyAlt(num);
         }
      }
   }

   public final void applyAlt(long l, long m, double d) {
      int num = this.refNext.computeInt(l);
      int num2 = this.refNext.computeInt(m);
      if (num >= 0 && num2 >= 0 && num != this.count) {
         if (LongDStarLite.Companion.matches(REF, this.refNext.computeDouble(num), d + this.refNext.computeDoubleAlt(num2), 0.0, 4, null)) {
            this.apply(num);
         }
      }
   }

   public final void apply(int i) {
      if (i != this.count) {
         this.apply(i, this.computeDouble(i));
         this.refNext.apply(i, this.countMain);
      }

      this.applyAlt(i);
   }

   @Nullable
   public final LongRouteCandidate compute(int i, @NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      int num = 0;
      num = i;
      short shortVal = 256;

      for (int num2 = 0; num2 < shortVal; num2++) {
         boolean flag2 = false;
         if ((Boolean)function0.invoke()) {
            return null;
         }

         LongDStarLite.Descent descent = this.compute(true, null);
         if (descent instanceof LongDStarLite.Descent.Reached) {
            return ((LongDStarLite.Descent.Reached)descent).get();
         }

         if (Intrinsics.areEqual(descent, LongDStarLite.Descent.Unreachable.REF)) {
            return null;
         }

         if (!(descent instanceof LongDStarLite.Descent.Blocked)) {
            throw new NoWhenBranchMatchedException();
         }

         if (num <= 0) {
            return null;
         }

         int num3 = this.computeInt(((LongDStarLite.Descent.Blocked)descent).getInt(), num, function0);
         if (num3 == 0) {
            return null;
         }

         num -= num3;
      }

      return null;
   }

   public static LongRouteCandidate compute(LongDStarLite arg, int i, Function0 function0, int j, Object object) {
      if ((j & 1) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((j & 2) != 0) {
         function0 = LongDStarLite::check;
      }

      return arg.compute(i, function0);
   }

   public final int computeInt(int i, int j, Function0<Boolean> function0) {
      LongDStarLite longDStarLite = this;
      long longVal2 = Long.MAX_VALUE;
      int num = j;
      boolean flag2 = false;
      long longVal3 = System.nanoTime();
      long longVal4 = (((longVal2) & 1L) == 0L ? ((longVal2) >> 1) : ((longVal2) == Long.MAX_VALUE ? Long.MAX_VALUE : ((longVal2) == Long.MIN_VALUE + 1L ? Long.MIN_VALUE : ((longVal2) >> 1) * 1_000_000L)));
      int num2 = 0;
      boolean flag3 = false;
      boolean flag4 = false;
      boolean flag5 = false;
      Object obj = null;

      while (true) {
         boolean flag6 = false;
         if (this.refMain.check() || !this.checkNext() && this.matches(i)) {
            break;
         }

         if ((num2 & 15) == 0 && (Boolean)function0.invoke()) {
            flag5 = true;
            break;
         }

         if (num2 >= num) {
            flag4 = true;
            break;
         }

         if ((num2 & 15) == 0 && System.nanoTime() - longVal3 >= longVal4) {
            flag3 = true;
            break;
         }

         flag6 = false;
         obj = null;
         longDStarLite.updateAlt();
         num2++;
      }

      return new LongDStarLite.ComputeResult(num2, flag3, flag4, flag5, !longDStarLite.checkNext(), (String)obj, false, 64, null).getIntAlt();
   }

   public final boolean matches(int i) {
      if (!LongDStarLite.Companion.matches(REF, this.refNext.computeDoubleAlt(i), this.refNext.computeDouble(i), 0.0, 4, null)) {
         return false;
      }

      double dVal = Math.min(this.refNext.computeDoubleAlt(i), this.refNext.computeDouble(i));
      return this.refMain.matches(this.computeDouble(i, dVal), dVal);
   }

   public final LongDStarLite.Descent compute(boolean bl, StringBuilder stringBuilder) {
      if (this.longValAlt == this.longVal) {
         if (stringBuilder != null) {
            stringBuilder.append("at-goal");
         }

         long[] longValArr = new long[]{this.longValAlt};
         LongArrayList longArrayList = LongArrayList.of(longValArr);
         Intrinsics.checkNotNullExpressionValue(longArrayList, "");
         return new LongDStarLite.Descent.Reached(new LongRouteCandidate(longArrayList, 0.0, true));
      } else if (this.computeDoubleMain(this.longValAlt) == Double.POSITIVE_INFINITY && this.computeDoubleNext(this.longValAlt) == Double.POSITIVE_INFINITY) {
         if (stringBuilder != null) {
            stringBuilder.append("unreachable-start");
         }

         return LongDStarLite.Descent.Unreachable.REF;
      } else {
         LongArrayList longArrayList2 = new LongArrayList();
         LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
         int num = this.refNext.computeIntAlt(this.longValAlt);
         double dVal = 0.0;
         longArrayList2.add(this.longValAlt);
         longOpenHashSet2.add(this.longValAlt);

         for (int num2 = 0; num2 < 10000; num2++) {
            if (num == this.count) {
               if (stringBuilder != null) {
                  stringBuilder.append("reaches-goal-in-" + num2);
               }

               return new LongDStarLite.Descent.Reached(new LongRouteCandidate(longArrayList2, dVal, this.checkExtra()));
            }

            if (bl && !LongDStarLite.Companion.matches(REF, this.refNext.computeDoubleAlt(num), this.refNext.computeDouble(num), 0.0, 4, null)) {
               if (stringBuilder != null) {
                  stringBuilder.append("inconsistent-at-" + this.function1.invoke(this.refNext.computeLong(num)) + "-after-" + num2);
               }

               return new LongDStarLite.Descent.Blocked(num);
            }

            EdgeList edgeList = this.ref.computeAlt(this.refNext.computeLong(num), this.refSub);
            if (edgeList.check()) {
               if (stringBuilder != null) {
                  stringBuilder.append("no-successors-at-" + this.function1.invoke(this.refNext.computeLong(num)) + "-after-" + num2);
               }

               return LongDStarLite.Descent.Unreachable.REF;
            }

            int num3 = -1;
            double dVal2 = Double.POSITIVE_INFINITY;
            double dVal3 = Double.POSITIVE_INFINITY;
            int num4 = 0;

            for (int num5 = edgeList.getInt(); num4 < num5; num4++) {
               int num6 = this.refNext.computeIntAlt(edgeList.computeLong(num4));
               double dVal4 = edgeList.computeDouble(num4);
               double dVal5 = dVal4 + this.refNext.computeDoubleAlt(num6);
               if (num3 < 0 || dVal5 < dVal3 || Double.compare(dVal5, dVal3) == 0 && this.refNext.computeLong(num6) < this.refNext.computeLong(num3)) {
                  num3 = num6;
                  dVal3 = dVal5;
                  dVal2 = dVal4;
               }
            }

            if (bl && !(Math.abs(dVal3) <= Double.MAX_VALUE)) {
               if (stringBuilder != null) {
                  stringBuilder.append("infinite-cost-at-" + this.function1.invoke(this.refNext.computeLong(num)) + "-after-" + num2);
               }

               return new LongDStarLite.Descent.Blocked(num);
            }

            if (!longOpenHashSet2.add(this.refNext.computeLong(num3))) {
               if (stringBuilder != null) {
                  Object obj = this.function1.invoke(this.refNext.computeLong(num));
                  Object obj2 = this.function1.invoke(this.refNext.computeLong(num3));
                  String str = " (g=%.1f -> %.1f)";
                  Object[] objArr = new Object[]{this.refNext.computeDoubleAlt(num), this.refNext.computeDoubleAlt(num3)};
                  objArr = objArr;
                  String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
                  Intrinsics.checkNotNullExpressionValue(str2, "");
                  stringBuilder.append("cycles-at-" + obj + "-to-" + obj2 + "-after-" + num2 + str2);
               }

               return new LongDStarLite.Descent.Blocked(num3);
            }

            dVal += dVal2;
            longArrayList2.add(this.refNext.computeLong(num3));
            num = num3;
         }

         if (stringBuilder != null) {
            stringBuilder.append("exceeds-10000-nodes");
         }

         return new LongDStarLite.Descent.Blocked(num);
      }
   }

   @Nullable
   public final LongRouteCandidate get() {
      LongDStarLite.Descent descent = this.compute(false, null);
      return (descent instanceof LongDStarLite.Descent.Reached ? (LongDStarLite.Descent.Reached)descent : null) != null
         ? (descent instanceof LongDStarLite.Descent.Reached ? (LongDStarLite.Descent.Reached)descent : null).get()
         : null;
   }

   @NotNull
   public final String getText() {
      StringBuilder sb = new StringBuilder();
      this.compute(false, sb);
      String str = sb.toString();
      Intrinsics.checkNotNullExpressionValue(str, "");
      return str;
   }

   @NotNull
   public final TailCost computeAlt(long l) {
      if (l == this.longVal) {
         return new TailCost.Exact(0.0);
      }

      double dVal = this.computeDouble(l, this.longVal);
      if (l == this.longValAlt && this.checkExtra()) {
         double dVal2 = this.computeDoubleNext(this.longValAlt);
         return Math.abs(dVal2) <= Double.MAX_VALUE ? new TailCost.Exact(dVal2) : TailCost.Unreachable.REF;
      }

      Double dObj;
      if (l == this.longValAlt) {
         LongRouteCandidate longRouteCandidate = this.get();
         dObj = longRouteCandidate != null ? longRouteCandidate.getDouble() : null;
      } else {
         dObj = null;
      }

      Double dObj2 = dObj;
      return new TailCost.Bounds(dVal, dObj2);
   }

   public static TailCost compute(LongDStarLite arg, long l, int i, Object object) {
      if ((i & 1) != 0) {
         l = arg.longValAlt;
      }

      return arg.computeAlt(l);
   }

   public final boolean checkExtra() {
      return this.longValAlt == this.longVal
         || !this.checkNext()
            && LongDStarLite.Companion.matches(REF, this.computeDoubleNext(this.longValAlt), this.computeDoubleMain(this.longValAlt), 0.0, 4, null);
   }

   public final double computeDoubleSub(long l) {
      return this.computeDouble(l, this.longVal);
   }

   public final double computeDoubleNext(long l) {
      int num = this.refNext.computeInt(l);
      return num < 0 ? Double.POSITIVE_INFINITY : this.refNext.computeDoubleAlt(num);
   }

   public final double computeDoubleMain(long l) {
      int num = this.refNext.computeInt(l);
      return num < 0 ? Double.POSITIVE_INFINITY : this.refNext.computeDouble(num);
   }

   public final double computeDouble(long l) {
      int num = this.refNext.computeInt(l);
      return num < 0 ? Double.POSITIVE_INFINITY : Math.min(this.refNext.computeDoubleAlt(num), this.refNext.computeDouble(num));
   }

   @NotNull
   public final Long2DoubleOpenHashMap computeLong2DoubleOpenHashMap(@NotNull LongPredicate longPredicate) {
      Intrinsics.checkNotNullParameter(longPredicate, "");
      Long2DoubleOpenHashMap long2DoubleOpenHashMap = new Long2DoubleOpenHashMap();
      Long2DoubleOpenHashMap long2DoubleOpenHashMap2 = long2DoubleOpenHashMap;
      boolean flag2 = false;
      long2DoubleOpenHashMap2.defaultReturnValue(Double.POSITIVE_INFINITY);
      Long2DoubleOpenHashMap long2DoubleOpenHashMap3 = long2DoubleOpenHashMap;
      int num = 0;

      for (int num2 = this.refNext.getInt(); num < num2; num++) {
         double dVal = Math.min(this.refNext.computeDoubleAlt(num), this.refNext.computeDouble(num));
         if (Math.abs(dVal) <= Double.MAX_VALUE && longPredicate.test(this.refNext.computeLong(num))) {
            long2DoubleOpenHashMap3.put(this.refNext.computeLong(num), dVal);
         }
      }

      return long2DoubleOpenHashMap3;
   }

   public final void applyAlt(int i) {
      double dVal = this.refNext.computeDoubleAlt(i);
      double dVal2 = this.refNext.computeDouble(i);
      if (LongDStarLite.Companion.matches(REF, dVal, dVal2, 0.0, 4, null)) {
         this.refMain.matchesAlt(i);
      } else {
         double dVal3 = Math.min(dVal, dVal2);
         this.refMain.applyAlt(i, this.computeDouble(i, dVal3), dVal3);
      }
   }

   public final double computeDouble(int i, double d) {
      return d + this.computeDouble(this.longValAlt, this.refNext.computeLong(i)) + this.value;
   }

   public final boolean checkNext() {
      double dVal = this.computeDoubleNext(this.longValAlt);
      double dVal2 = this.computeDoubleMain(this.longValAlt);
      double dVal3 = Math.min(dVal, dVal2);
      double dVal4 = dVal3 + this.computeDouble(this.longValAlt, this.longValAlt) + this.value;
      return this.refMain.matchesAlt(dVal4, dVal3) || !LongDStarLite.Companion.matches(REF, dVal2, dVal, 0.0, 4, null);
   }

   public final double computeDouble(int i) {
      return this.computeDoubleAlt(this.refNext.computeLong(i));
   }

   public final double computeDoubleAlt(long l) {
      double dVal = Double.POSITIVE_INFINITY;
      this.countMain = -1;
      EdgeList edgeList = this.ref.compute(l, this.refSub, this.longToDoubleFunction);
      int num = 0;

      for (int num2 = edgeList.getInt(); num < num2; num++) {
         int num3 = this.refNext.computeInt(edgeList.computeLong(num));
         if (num3 >= 0) {
            double dVal2 = edgeList.computeDouble(num) + this.refNext.computeDoubleAlt(num3);
            if (dVal2 < dVal) {
               dVal = dVal2;
               this.countMain = num3;
            }
         }
      }

      return dVal;
   }

   public final long getLongAlt() {
      return this.longValNext;
   }

   public final boolean checkSub() {
      return this.flag;
   }

   public final void applyAlt(int i, double d) {
      if (Double.isNaN(d)) {
         boolean flag2 = false;
         String str = "D* Lite g must not be NaN: " + this.function1.invoke(this.refNext.computeLong(i));
         throw new IllegalArgumentException(str.toString());
      }

      long longVal2 = this.longValNext++;
      if (d < Double.POSITIVE_INFINITY) {
         this.flag = true;
      }

      this.refNext.applyAlt(i, d);
   }

   public final void apply(int i, double d) {
      if (Double.isNaN(d)) {
         boolean flag2 = false;
         String str = "D* Lite rhs must not be NaN: " + this.function1.invoke(this.refNext.computeLong(i));
         throw new IllegalArgumentException(str.toString());
      }

      long longVal2 = this.longValNext++;
      this.refNext.apply(i, d);
   }

   public final double computeDouble(long l, long m) {
      double dVal = this.refAlt.estimate(l, m);
      if (!(Math.abs(dVal) <= Double.MAX_VALUE) || !(dVal >= 0.0)) {
         boolean flag2 = false;
         String str = "D* Lite heuristic must be finite and non-negative: h(" + this.function1.invoke(l) + ", " + this.function1.invoke(m) + ")=" + dVal;
         throw new IllegalArgumentException(str.toString());
      } else {
         return dVal;
      }
   }

   public static final String formatText(long l) {
      return String.valueOf(l);
   }

   public static final void apply(LongOpenHashSet longOpenHashSet, long l) {
      longOpenHashSet.add(l);
   }

   public static final boolean checkMain() {
      return false;
   }

   public static final boolean checkAlt() {
      return false;
   }

   public static final boolean check() {
      return false;
   }

   public static final double computeDouble(LongDStarLite arg, long l) {
      int num = arg.refNext.computeInt(l);
      boolean flag2 = false;
      return num < 0 ? Double.POSITIVE_INFINITY : arg.refNext.computeDoubleAlt(num);
   }

   public static final boolean matches(LongDStarLite arg, long l, double d) {
      int num = arg.refNext.computeInt(l);
      return num < 0 || d + arg.valueMain < arg.refNext.computeDouble(num);
   }

   public static final boolean matchesAlt(LongDStarLite arg, long l, double d) {
      int num = arg.refNext.computeInt(l);
      return num < 0 || arg.refNext.computeInt(num) == arg.countSub || arg.refNext.computeInt(num) == -1;
   }

   public static final boolean matches(LongDStarLite arg, long l) {
      return arg.refNext.computeInt(l) < 0;
   }

   public static final class Companion {
      public Companion() {
      }

      public final boolean matches(double d, double e, double f) {
         return !Double.isInfinite(d) && !Double.isInfinite(e) ? Math.abs(d - e) <= f : d == e;
      }

      public static boolean matches(LongDStarLite.Companion arg, double d, double e, double f, int i, Object object) {
         if ((i & 4) != 0) {
            f = 1.0E-9;
         }

         return arg.matches(d, e, f);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class ComputeResult {
      public final int count;
      public final boolean flag;
      public final boolean flagAlt;
      public final boolean flagNext;
      public final boolean flagMain;
      @Nullable
      public final String text;
      public final boolean flagSub;

      public ComputeResult(int i, boolean bl, boolean bl2, boolean bl3, boolean bl4, @Nullable String string, boolean bl5) {
         this.count = i;
         this.flag = bl;
         this.flagAlt = bl2;
         this.flagNext = bl3;
         this.flagMain = bl4;
         this.text = string;
         this.flagSub = bl5;
      }

      public ComputeResult(
         int i, boolean bl, boolean bl2, boolean bl3, boolean bl4, String string, boolean bl5, int j, DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(i, bl, bl2, bl3, bl4, ((j & 32) != 0 ? null : string), ((j & 64) != 0 ? false : bl5));
      }

      public final int getIntAlt() {
         return this.count;
      }

      public final boolean checkAux() {
         return this.flag;
      }

      public final boolean checkExt() {
         return this.flagAlt;
      }

      public final boolean checkAlt() {
         return this.flagNext;
      }

      public final boolean checkExtra() {
         return this.flagMain;
      }

      @Nullable
      public final String getText() {
         return this.text;
      }

      public final boolean checkSub() {
         return this.flagSub;
      }

      public final int getInt() {
         return this.count;
      }

      public final boolean checkCore() {
         return this.flag;
      }

      public final boolean checkNext() {
         return this.flagAlt;
      }

      public final boolean checkEx() {
         return this.flagNext;
      }

      public final boolean check() {
         return this.flagMain;
      }

      @Nullable
      public final String getTextAlt() {
         return this.text;
      }

      public final boolean checkMain() {
         return this.flagSub;
      }

      @NotNull
      public final LongDStarLite.ComputeResult compute(int i, boolean bl, boolean bl2, boolean bl3, boolean bl4, @Nullable String string, boolean bl5) {
         return new LongDStarLite.ComputeResult(i, bl, bl2, bl3, bl4, string, bl5);
      }

      public static LongDStarLite.ComputeResult compute(
         LongDStarLite.ComputeResult arg, int i, boolean bl, boolean bl2, boolean bl3, boolean bl4, String string, boolean bl5, int j, Object object
      ) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            bl = arg.flag;
         }

         if ((j & 4) != 0) {
            bl2 = arg.flagAlt;
         }

         if ((j & 8) != 0) {
            bl3 = arg.flagNext;
         }

         if ((j & 16) != 0) {
            bl4 = arg.flagMain;
         }

         if ((j & 32) != 0) {
            string = arg.text;
         }

         if ((j & 64) != 0) {
            bl5 = arg.flagSub;
         }

         return arg.compute(i, bl, bl2, bl3, bl4, string, bl5);
      }

      @NotNull
      @Override
      public String toString() {
         return "ComputeResult(processedNodes="
            + this.count
            + ", timedOut="
            + this.flag
            + ", expansionLimitReached="
            + this.flagAlt
            + ", cancelled="
            + this.flagNext
            + ", converged="
            + this.flagMain
            + ", stall="
            + this.text
            + ", provenUnreachable="
            + this.flagSub
            + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         num = num * 31 + Boolean.hashCode(this.flag);
         num = num * 31 + Boolean.hashCode(this.flagAlt);
         num = num * 31 + Boolean.hashCode(this.flagNext);
         num = num * 31 + Boolean.hashCode(this.flagMain);
         num = num * 31 + (this.text == null ? 0 : this.text.hashCode());
         return num * 31 + Boolean.hashCode(this.flagSub);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof LongDStarLite.ComputeResult computeResult)) {
            return false;
         } else if (this.count != computeResult.count) {
            return false;
         } else if (this.flag != computeResult.flag) {
            return false;
         } else if (this.flagAlt != computeResult.flagAlt) {
            return false;
         } else if (this.flagNext != computeResult.flagNext) {
            return false;
         } else if (this.flagMain != computeResult.flagMain) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.text, computeResult.text) ? false : this.flagSub == computeResult.flagSub;
         }
      }
   }

   public sealed interface Descent permits LongDStarLite.Descent.Blocked, LongDStarLite.Descent.Reached, LongDStarLite.Descent.Unreachable {
      final class Blocked implements LongDStarLite.Descent {
         public final int count;

         public Blocked(int i) {
            this.count = i;
         }

         public final int getInt() {
            return this.count;
         }
      }

      final class Reached implements LongDStarLite.Descent {
         @NotNull
         public final LongRouteCandidate ref;

         public Reached(@NotNull LongRouteCandidate arg) {
            super();
            Intrinsics.checkNotNullParameter(arg, "");
            this.ref = arg;
         }

         @NotNull
         public final LongRouteCandidate get() {
            return this.ref;
         }
      }

      final class Unreachable implements LongDStarLite.Descent {
         @NotNull
         public static final LongDStarLite.Descent.Unreachable REF = new LongDStarLite.Descent.Unreachable();

         @NotNull
         @Override
         public String toString() {
            return "Unreachable";
         }

         @Override
         public int hashCode() {
            return 2114707532;
         }

         @Override
         public boolean equals(@Nullable Object object) {
            return this == object ? true : object instanceof LongDStarLite.Descent.Unreachable;
         }
      }
   }

   public final class Queue {
      public kuro.neo.pathing.graph.LongDStarLite ref;

      public final int getInt() {
         return LongDStarLite.this.refMain.getInt();
      }

      public final boolean check() {
         return LongDStarLite.this.refMain.check();
      }

      public final long getLong() {
         return LongDStarLite.this.refNext.computeLong(LongDStarLite.this.refMain.getIntAlt());
      }

      public final double getDoubleAlt() {
         return LongDStarLite.this.refMain.getDoubleAlt();
      }

      public final double getDouble() {
         return LongDStarLite.this.refMain.getDouble();
      }

      public final boolean matches(long l) {
         int num = LongDStarLite.this.refNext.computeInt(l);
         return num >= 0 && LongDStarLite.this.refMain.matches(num);
      }
   }
}
