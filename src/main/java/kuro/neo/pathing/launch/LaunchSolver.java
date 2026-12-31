package kuro.neo.pathing.launch;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LaunchSolver {
   @NotNull
   public static final LaunchSolver REF = new LaunchSolver();
   @NotNull
   public static final BallisticProfile REFAlt = BallisticProfile.REF.get();
   @NotNull
   public static final List<Double> LIST;
   @NotNull
   public static final List<Double> LISTAlt = CollectionsKt.listOf(0.8);
   public static final double VALUE = 0.2;
   public static final double VALUEAlt = 0.15;
   public static final double VALUENext = 0.5000000119209289;
   public static final double VALUEMain = 1.0E-9;
   public static final double VALUESub = 1.0E-9;

   @NotNull
   public final List<LaunchSolution> computeList(
      @NotNull Stance arg,
      @NotNull Stance arg2,
      @NotNull List<? extends LaunchMode> list,
      @NotNull Function1<? super LaunchMode, Double> function1,
      @NotNull Function1<? super LaunchMode, Double> function12,
      double d,
      @Nullable ClosedFloatingPointRange<Double> closedFloatingPointRange,
      boolean bl,
      @Nullable Via arg3,
      double e,
      double f,
      @Nullable ClosedFloatingPointRange<Double> closedFloatingPointRange2,
      @NotNull Function1<? super Double, Boolean> function13,
      int i,
      boolean bl2
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(function1, "");
      Intrinsics.checkNotNullParameter(function12, "");
      Intrinsics.checkNotNullParameter(function13, "");
      double dVal = arg2.getIntExtra() - arg.getIntExtra();
      double dVal2 = arg2.getInt() - arg.getInt();
      double dVal3 = Math.hypot(dVal, dVal2);
      if (dVal3 <= 1.0E-9) {
         return CollectionsKt.emptyList();
      }

      double dVal4 = dVal / dVal3;
      double dVal5 = dVal2 / dVal3;
      double dVal6 = this.computeDouble(dVal4, dVal5);
      ClosedFloatingPointRange closedFloatingPointRange3 = closedFloatingPointRange2;
      if (closedFloatingPointRange2 == null) {
         closedFloatingPointRange3 = arg3 == null
            ? this.computeClosedFloatingPointRange(arg.getIntExtra() + 0.5, arg.getInt() + 0.5, dVal4, dVal5, arg2)
            : this.computeClosedFloatingPointRange(arg, arg2, dVal4, dVal5, arg3, e);
         if (closedFloatingPointRange3 == null) {
            return CollectionsKt.emptyList();
         }
      }

      ClosedFloatingPointRange closedFloatingPointRange4 = closedFloatingPointRange3;
      ClosedFloatingPointRange closedFloatingPointRange5 = bl ? RangesKt.rangeTo(((Number)closedFloatingPointRange4.getStart()).doubleValue(), Double.POSITIVE_INFINITY) : closedFloatingPointRange4;
      double dVal7 = ((Number)closedFloatingPointRange5.getStart()).doubleValue() + (d > 0.0 ? 0.15 : 0.0);
      Iterable items = list;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         LaunchMode launchMode = (LaunchMode)obj;
         boolean flag3 = false;
         if (launchMode.matches(d)) {
            list2.add(obj);
         }
      }

      items = list2;
      flag = false;
      items2 = items;
      list2 = new ArrayList();
      flag2 = false;

      for (Object obj2 : items2) {
         LaunchMode launchMode2 = (LaunchMode)obj2;
         boolean flag4 = false;
         LaunchSolver.ModeSolve modeSolve = new LaunchSolver.ModeSolve(
            launchMode2,
            d,
            dVal6,
            closedFloatingPointRange5,
            dVal7,
            ((Number)function1.invoke(launchMode2)).doubleValue(),
            ((Number)function12.invoke(launchMode2)).doubleValue(),
            closedFloatingPointRange,
            f,
            function13,
            i
         );
         List list3 = bl2 ? modeSolve.computeList(bl) : CollectionsKt.listOfNotNull(modeSolve.compute(bl));
         Iterable items3 = list3;
         boolean flag5 = false;
         Iterable items4 = items3;
         ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
         boolean flag6 = false;

         for (Object obj3 : items4) {
            LaunchSolution launchSolution = (LaunchSolution)obj3;
            ArrayList list5 = list4;
            boolean flag7 = false;
            LaunchSolution launchSolution2;
            if (arg3 == null) {
               launchSolution2 = launchSolution;
            } else {
               Via via = arg3;
               launchSolution2 = LaunchSolution.compute(launchSolution, null, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, false, null, e, 0, via, 0.0, 5631, null);
            }

            list5.add(launchSolution2);
         }

         ArrayList list6 = list4;
         CollectionsKt.addAll(list2, list6);
      }

      return CollectionsKt.sortedWith(list2, LaunchSolution.REF.getComparator());
   }

   public static List computeList(
      LaunchSolver arg,
      Stance arg2,
      Stance arg3,
      List list,
      Function1 function1,
      Function1 function12,
      double d,
      ClosedFloatingPointRange closedFloatingPointRange,
      boolean bl,
      Via arg4,
      double e,
      double f,
      ClosedFloatingPointRange closedFloatingPointRange2,
      Function1 function13,
      int i,
      boolean bl2,
      int j,
      Object object
   ) {
      if ((j & 4) != 0) {
         list = (List)LaunchMode.getEnumEntries();
      }

      if ((j & 8) != 0) {
         function1 = lm -> computeDouble((LaunchMode)lm);
      }

      if ((j & 16) != 0) {
         function12 = lm -> computeDoubleAlt((LaunchMode)lm);
      }

      if ((j & 32) != 0) {
         d = arg3.getIntSub() - arg2.getIntSub();
      }

      if ((j & 64) != 0) {
         closedFloatingPointRange = null;
      }

      if ((j & 128) != 0) {
         bl = false;
      }

      if ((j & 256) != 0) {
         arg4 = null;
      }

      if ((j & 512) != 0) {
         e = 0.0;
      }

      if ((j & 1024) != 0) {
         f = Double.POSITIVE_INFINITY;
      }

      if ((j & 2048) != 0) {
         closedFloatingPointRange2 = null;
      }

      if ((j & 4096) != 0) {
         function13 = v -> matches((Double)v);
      }

      if ((j & 8192) != 0) {
         i = 24;
      }

      if ((j & 16384) != 0) {
         bl2 = false;
      }

      return arg.computeList(
         arg2, arg3, list, function1, function12, d, closedFloatingPointRange, bl, arg4, e, f, closedFloatingPointRange2, function13, i, bl2
      );
   }

   public final LaunchSolver.SpeedLine compute(LaunchMode arg, double d, boolean bl, int i, double e, int j) {
      ArcSample arcSample = REFAlt.compute(arg, 0.0, d, bl, j, i, e);
      if (arcSample == null) {
         return null;
      }

      ArcSample arcSample2 = arcSample;
      arcSample = REFAlt.compute(arg, 1.0, d, bl, j, i, e);
      if (arcSample == null) {
         return null;
      }

      ArcSample arcSample3 = arcSample;
      double dVal = arcSample3.getDoubleAlt() - arcSample2.getDoubleAlt();
      return dVal <= 1.0E-9 ? null : new LaunchSolver.SpeedLine(arcSample2.getDoubleAlt(), dVal);
   }

   public final double computeDouble(double d, double e, double f, double g) {
      double dVal = (f - e) * 0.5;
      double dVal2 = 0.5000000119209289 / g;
      return dVal2 >= dVal ? e + dVal : RangesKt.coerceIn(d, e + dVal2, f - dVal2);
   }

   public final ClosedFloatingPointRange<Double> computeClosedFloatingPointRange(Stance arg, Stance arg2, double d, double e, Via arg3, double f) {
      double dVal = arg2.getIntExtra() - arg.getIntExtra() - e * f - arg3.getDoubleNext();
      double dVal2 = arg2.getInt() - arg.getInt() + d * f - arg3.getDoubleAlt();
      double dVal3 = Math.hypot(dVal, dVal2);
      if (dVal3 <= 1.0E-9) {
         return null;
      }

      double dVal4 = Math.hypot(arg3.getDoubleNext(), arg3.getDoubleAlt());
      ClosedFloatingPointRange closedFloatingPointRange3 = this.computeClosedFloatingPointRange(
         arg.getIntExtra() + 0.5 + arg3.getDoubleNext(), arg.getInt() + 0.5 + arg3.getDoubleAlt(), dVal / dVal3, dVal2 / dVal3, arg2
      );
      if (closedFloatingPointRange3 == null) {
         return null;
      }

      ClosedFloatingPointRange closedFloatingPointRange4 = closedFloatingPointRange3;
      double dVal5 = Math.max(((Number)closedFloatingPointRange4.getStart()).doubleValue(), 0.0);
      return ((Number)closedFloatingPointRange4.getEndInclusive()).doubleValue() > dVal5
         ? RangesKt.rangeTo(dVal5 + dVal4, ((Number)closedFloatingPointRange4.getEndInclusive()).doubleValue() + dVal4)
         : null;
   }

   public final ClosedFloatingPointRange<Double> computeClosedFloatingPointRange(double d, double e, double f, double g, Stance arg) {
      double dVal = Double.NEGATIVE_INFINITY;
      double dVal2 = Double.POSITIVE_INFINITY;
      Triple[] tripleArr = new Triple[]{new Triple(d, f, (double)arg.getIntExtra()), new Triple(e, g, (double)arg.getInt())};

      for (Triple triple : CollectionsKt.listOf(tripleArr)) {
         double dVal3 = ((Number)triple.component1()).doubleValue();
         double dVal4 = ((Number)triple.component2()).doubleValue();
         double dVal5 = ((Number)triple.component3()).doubleValue();
         if (Math.abs(dVal4) < 1.0E-9) {
            if (dVal3 < dVal5 - 0.3F || dVal3 > dVal5 + 1.0 + 0.3F) {
               return null;
            }
         } else {
            double dVal6 = (dVal5 - 0.3F - dVal3) / dVal4;
            double dVal7 = (dVal5 + 1.0 + 0.3F - dVal3) / dVal4;
            dVal = Math.max(dVal, Math.min(dVal6, dVal7));
            dVal2 = Math.min(dVal2, Math.max(dVal6, dVal7));
         }
      }

      return dVal2 - dVal > 0.0 ? RangesKt.rangeTo(dVal, dVal2) : null;
   }

   public final double computeDouble(double d, double e) {
      double dVal = (Math.abs(e) + Math.abs(d)) * 0.5;
      return dVal - 0.3F;
   }

   public final List<Double> computeList(LaunchMode arg) {
      return arg.check() ? LISTAlt : LIST;
   }

   @NotNull
   public final List<Double> getList() {
      return LIST;
   }

   public static final double computeDouble(LaunchMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return REFAlt.computeDoubleMain(arg.checkAlt());
   }

   public static final double computeDoubleAlt(LaunchMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return REFAlt.computeDouble(arg.checkAlt());
   }

   public static final boolean matches(double d) {
      return true;
   }

   static {
      Double[] dObjArr = new Double[]{0.0, 0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8};
      LIST = CollectionsKt.listOf(dObjArr);
   }

   public static final class ModeSolve {
      @NotNull
      public final LaunchMode ref;
      public final double value;
      public final double valueAlt;
      @NotNull
      public final ClosedFloatingPointRange<Double> closedFloatingPointRange;
      public final double valueNext;
      public final double valueMain;
      public final double valueSub;
      @Nullable
      public final ClosedFloatingPointRange<Double> closedFloatingPointRangeAlt;
      public final double valueExtra;
      @NotNull
      public final Function1<Double, Boolean> function1;
      public final int count;

      public ModeSolve(
         @NotNull LaunchMode arg,
         double d,
         double e,
         @NotNull ClosedFloatingPointRange<Double> closedFloatingPointRange,
         double f,
         double g,
         double h,
         @Nullable ClosedFloatingPointRange<Double> closedFloatingPointRange2,
         double i,
         @NotNull Function1<? super Double, Boolean> function1,
         int j
      ) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(closedFloatingPointRange, "");
         Intrinsics.checkNotNullParameter(function1, "");
         this.ref = arg;
         this.value = d;
         this.valueAlt = e;
         this.closedFloatingPointRange = closedFloatingPointRange;
         this.valueNext = f;
         this.valueMain = g;
         this.valueSub = h;
         this.closedFloatingPointRangeAlt = closedFloatingPointRange2;
         this.valueExtra = i;
         this.function1 = (Function1<Double,Boolean>)function1;
         this.count = j;
      }

      @Nullable
      public final LaunchSolution compute(boolean bl) {
         LaunchSolution launchSolution = null;
         LaunchSolver.ModeSolve modeSolve = this;
         boolean flag = bl;
         boolean flag2 = false;
         List list2;
         if (!modeSolve.ref.check() && modeSolve.closedFloatingPointRangeAlt == null) {
            list2 = CollectionsKt.listOf(true);
         } else {
            Boolean[] flagObjArr = new Boolean[]{true, false};
            list2 = CollectionsKt.listOf(flagObjArr);
         }

         for (boolean flag3 : (Iterable<Boolean>)list2) {
            LaunchSolver.SpeedLine speedLine = LaunchSolver.REF.compute(modeSolve.ref, modeSolve.value, flag3, Integer.MAX_VALUE, modeSolve.valueExtra, modeSolve.count);
            if (speedLine != null) {
               LaunchSolver.SpeedLine speedLine2 = speedLine;
               Iterator iter = LaunchSolver.REF.computeList(modeSolve.ref).iterator();

               while (iter.hasNext()) {
                  double dVal = ((Number)iter.next()).doubleValue();
                  if ((Boolean)modeSolve.function1.invoke(dVal)) {
                     LaunchSolution launchSolution2 = modeSolve.compute(speedLine2, flag3, Integer.MAX_VALUE, dVal, flag);
                     if (launchSolution2 != null) {
                        LaunchSolution launchSolution3 = launchSolution2;
                        boolean flag4 = false;
                        LaunchSolution launchSolution4 = launchSolution;
                        if (launchSolution4 == null || launchSolution3.matches(launchSolution4, this.closedFloatingPointRangeAlt)) {
                           launchSolution = launchSolution3;
                        }
                     }
                  }
               }
            }
         }

         LaunchSolution launchSolution5;
         if (launchSolution != null) {
            LaunchSolution launchSolution6 = launchSolution;
            boolean flag5 = false;
            launchSolution5 = this.compute(launchSolution6);
         } else {
            launchSolution5 = null;
         }

         return launchSolution5;
      }

      @NotNull
      public final List<LaunchSolution> computeList(boolean bl) {
         List launchSolution = CollectionsKt.createListBuilder();
         List modeSolve = launchSolution;
         boolean flag = false;
         LaunchSolver.ModeSolve flag2 = this;
         boolean flagObjArr = bl;
         boolean flag6 = false;
         List list2;
         if (!flag2.ref.check() && flag2.closedFloatingPointRangeAlt == null) {
            list2 = CollectionsKt.listOf(true);
         } else {
            Boolean[] flag3 = new Boolean[]{true, false};
            list2 = CollectionsKt.listOf(flag3);
         }

         for (boolean iter : (Iterable<Boolean>)list2) {
            LaunchSolver.SpeedLine flag5 = LaunchSolver.REF.compute(flag2.ref, flag2.value, iter, Integer.MAX_VALUE, flag2.valueExtra, flag2.count);
            if (flag5 != null) {
               LaunchSolver.SpeedLine dVal = flag5;
               Iterator iter2 = LaunchSolver.REF.computeList(flag2.ref).iterator();

               while (iter2.hasNext()) {
                  double launchSolution3 = ((Number)iter2.next()).doubleValue();
                  if ((Boolean)flag2.function1.invoke(launchSolution3)) {
                     LaunchSolution speedLine = flag2.compute(dVal, iter, Integer.MAX_VALUE, launchSolution3, flagObjArr);
                     if (speedLine != null) {
                        LaunchSolution launchSolution4 = speedLine;
                        boolean launchSolution6 = false;
                        modeSolve.add(this.compute(launchSolution4));
                     }
                  }
               }
            }
         }

         return CollectionsKt.build(launchSolution);
      }

      public final void apply(boolean bl, Function1<? super LaunchSolution, Unit> function1) {
         boolean modeSolve = false;
         List list2;
         if (!this.ref.check() && this.closedFloatingPointRangeAlt == null) {
            list2 = CollectionsKt.listOf(true);
         } else {
            Boolean[] flag2 = new Boolean[]{true, false};
            list2 = CollectionsKt.listOf(flag2);
         }

         for (boolean flagObjArr : (Iterable<Boolean>)list2) {
            LaunchSolver.SpeedLine iter2 = LaunchSolver.REF.compute(this.ref, this.value, flagObjArr, Integer.MAX_VALUE, this.valueExtra, this.count);
            if (iter2 != null) {
               LaunchSolver.SpeedLine flag6 = iter2;
               Iterator flag3 = LaunchSolver.REF.computeList(this.ref).iterator();

               while (flag3.hasNext()) {
                  double speedLine2 = ((Number)flag3.next()).doubleValue();
                  if ((Boolean)this.function1.invoke(speedLine2)) {
                     LaunchSolution launchSolution3 = this.compute(flag6, flagObjArr, Integer.MAX_VALUE, speedLine2, bl);
                     if (launchSolution3 != null) {
                        function1.invoke(launchSolution3);
                     }
                  }
               }
            }
         }
      }

      public final LaunchSolution compute(LaunchSolver.SpeedLine arg, boolean bl, int i, double d, boolean bl2) {
         double flag6 = Math.max(arg.computeDouble(this.valueNext, d), 0.0);
         double speedLine2 = Math.min(arg.computeDouble(((Number)this.closedFloatingPointRange.getEndInclusive()).doubleValue(), d), this.valueMain);
         if (speedLine2 < flag6) {
            return null;
         }

         double dVal = bl2 ? speedLine2 : LaunchSolver.REF.computeDouble(this.valueSub, flag6, speedLine2, arg.getDouble());
         BallisticProfile launchSolution4 = LaunchSolver.REFAlt;
         LaunchMode launchSolution6 = this.ref;
         double dVal2 = this.value;
         double speedLine = this.valueExtra;
         int launchSolution5 = this.count;
         ArcSample list2 = launchSolution4.compute(launchSolution6, dVal, dVal2, bl, launchSolution5, i, speedLine);
         if (list2 == null) {
            return null;
         }

         ArcSample launchSolution3 = list2;
         double flag4 = Math.min(dVal - flag6, speedLine2 - dVal);
         return new LaunchSolution(
            this.ref,
            d,
            dVal,
            flag4,
            flag4 * arg.getDouble(),
            this.valueMain > 0.0 ? (this.valueMain - dVal) / this.valueMain : 0.0,
            this.valueAlt,
            bl,
            launchSolution3,
            0.0,
            i,
            null,
            this.valueExtra,
            2560,
            null
         );
      }

      public final LaunchSolution compute(LaunchSolution arg) {
         if (this.closedFloatingPointRangeAlt == null) {
            return arg;
         }

         if (arg.get().getDoubleNext() <= ((Number)this.closedFloatingPointRangeAlt.getEndInclusive()).doubleValue()) {
            return arg;
         }

         int launchSolution = 0;
         int modeSolve = arg.getIntNext() + 1;
         LaunchSolution flag = null;

         while (launchSolution <= modeSolve) {
            int flag2 = (launchSolution + modeSolve) / 2;
            LaunchSolution flagObjArr = compute(this, arg, flag2);
            if (flagObjArr != null && !(flagObjArr.get().getDoubleNext() > ((Number)this.closedFloatingPointRangeAlt.getEndInclusive()).doubleValue())) {
               flag = flagObjArr;
               launchSolution = flag2 + 1;
            } else {
               modeSolve = flag2 - 1;
            }
         }

         LaunchSolution list2 = flag;
         if (flag == null) {
            list2 = arg;
         }

         return list2;
      }

      public static final LaunchSolution compute(LaunchSolver.ModeSolve arg, LaunchSolution arg2, int i) {
         LaunchSolver.SpeedLine list2 = LaunchSolver.REF.compute(arg.ref, arg.value, arg2.checkNext(), i, arg.valueExtra, arg.count);
         if (list2 == null) {
            return null;
         }

         LaunchSolver.SpeedLine modeSolve = list2;
         LaunchSolution flag = arg.compute(modeSolve, arg2.checkNext(), i, arg2.getDoubleEx(), false);
         return flag != null
            ? LaunchSolution.compute(flag, null, 0.0, 0.0, 0.0, 0.0, arg2.getDoubleMain(), 0.0, false, null, 0.0, 0, null, 0.0, 8159, null)
            : null;
      }
   }

   public static final class SpeedLine {
      public final double value;
      public final double valueAlt;

      public SpeedLine(double d, double e) {
         this.value = d;
         this.valueAlt = e;
      }

      public final double getDouble() {
         return this.valueAlt;
      }

      public final double computeDouble(double d, double e) {
         return (d - e - this.value) / this.valueAlt;
      }
   }
}
