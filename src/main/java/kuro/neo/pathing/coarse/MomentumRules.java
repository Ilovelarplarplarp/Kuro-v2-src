package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.MeasuredMotion;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.graph.EdgeList;
import kuro.neo.pathing.graph.EdgeRelevance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MomentumRules {
   @NotNull
   public static final MomentumRules.Companion REF = new MomentumRules.Companion();
   @NotNull
   public boolean[] flagArray;
   @NotNull
   public boolean[] flagArrayAlt;
   @NotNull
   public final PendingFilter ref;
   @NotNull
   public SpeedClass[] refArray;
   @NotNull
   public boolean[] flagArrayNext;
   @NotNull
   public final HeuristicCaps refAlt;
   @NotNull
   public HeuristicCaps refNext;
   @NotNull
   public final IntArrayList intArrayList;
   @NotNull
   public final DoubleArrayList doubleArrayList;
   @NotNull
   public static final Set<MovementId> SET;
   @NotNull
   public static final Set<MovementId> SETAlt;

   public MomentumRules(@NotNull List<MotionTemplate> list) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      int num = 0;
      int num2 = list.size();
      boolean[] flagArr = new boolean[num2];
      MomentumRules momentumRules = this;

      while (num < num2) {
         int num3 = num;
         flagArr[num3] = SET.contains(MovementId.compute(((MotionTemplate)list.get(num3)).getText()));
         num++;
      }

      momentumRules.flagArray = flagArr;
      num = 0;
      num2 = list.size();
      flagArr = new boolean[num2];
      momentumRules = this;

      while (num < num2) {
         int num4 = num;
         flagArr[num4] = ((MotionTemplate)list.get(num4)).check();
         num++;
      }

      momentumRules.flagArrayAlt = flagArr;
      this.ref = (item) -> matches(this, item);
      num = 0;
      num2 = list.size();
      SpeedClass[] speedClassArr = new SpeedClass[num2];
      momentumRules = this;

      while (num < num2) {
         int num5 = num;
         speedClassArr[num5] = SETAlt.contains(MovementId.compute(((MotionTemplate)list.get(num5)).getText())) ? SpeedClass.REFAlt : SpeedClass.REFNext;
         num++;
      }

      momentumRules.refArray = speedClassArr;
      Iterable items = list;
      momentumRules = this;
      boolean flag = false;
      Iterable items2 = items;
      Map map = new LinkedHashMap();
      boolean flag2 = false;

      for (Object obj : items2) {
         MotionTemplate motionTemplate = (MotionTemplate)obj;
         boolean flag3 = false;
         Integer[] numObjArr = new Integer[]{motionTemplate.getInt(), motionTemplate.getIntNext(), motionTemplate.getIntAlt(), this.refArray[motionTemplate.getIntMain()].ordinal()};
         List list2 = CollectionsKt.listOf(numObjArr);
         Map map2 = map;
         List list3 = list2;
         boolean flag4 = false;
         Object obj2 = map2.get(list3);
         Object obj3;
         if (obj2 == null) {
            boolean flag5 = false;
            List list4 = new ArrayList();
            map2.put(list3, list4);
            obj3 = list4;
         } else {
            obj3 = obj2;
         }

         List list5 = (List)obj3;
         list5.add(obj);
      }

      Iterable items3 = map.values();
      momentumRules = momentumRules;
      flag = false;
      Iterable items4 = items3;
      ArrayList list6 = new ArrayList();
      flag2 = false;

      for (Object obj4 : items4) {
         List list7 = (List)obj4;
         boolean flag6 = false;
         if (list7.size() > 1) {
            list6.add(obj4);
         }
      }

      List list8 = CollectionsKt.flatten(list6);
      momentumRules = momentumRules;
      boolean flag7 = false;
      boolean[] flagArr2 = new boolean[list.size()];
      boolean[] flagArr3 = flagArr2;
      boolean flag8 = false;
      Iterable items5 = list8;
      boolean flag9 = false;

      for (Object obj5 : items5) {
         MotionTemplate motionTemplate2 = (MotionTemplate)obj5;
         boolean flag10 = false;
         flagArr3[motionTemplate2.getIntMain()] = true;
      }

      momentumRules.flagArrayNext = flagArr2;
      this.refAlt = HeuristicCaps.REF.compute(list);
      Iterable items6 = list;
      HeuristicCaps.Companion companion = HeuristicCaps.REF;
      momentumRules = this;
      flag = false;
      Iterable items7 = items6;
      ArrayList list9 = new ArrayList();
      flag2 = false;

      for (Object obj6 : items7) {
         MotionTemplate motionTemplate3 = (MotionTemplate)obj6;
         boolean flag11 = false;
         if (motionTemplate3.getInteger() == null) {
            list9.add(obj6);
         }
      }

      List list10 = list9;
      momentumRules.refNext = companion.compute(list10);
      this.intArrayList = new IntArrayList();
      this.doubleArrayList = new DoubleArrayList();
   }

   public final double computeDouble(long l, long m, boolean bl) {
      return (bl ? this.refNext : this.refAlt)
         .computeDouble(
            PackedStance.REF.computeIntNext(m) - PackedStance.REF.computeIntNext(l),
            PackedStance.REF.computeInt(m) - PackedStance.REF.computeInt(l),
            PackedStance.REF.computeIntAlt(m) - PackedStance.REF.computeIntAlt(l)
         );
   }

   public final double computeDouble(int i, double d) {
      return this.flagArray[i] ? d : d + MeasuredMotion.REF.getDoubleSub();
   }

   public final void apply(@NotNull CoarseEdgeCache arg, long l, @NotNull EdgeList arg2, boolean bl, @Nullable LongToDoubleFunction longToDoubleFunction) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      SpeedClass speedClass = PackedStance.REF.computeAlt(l);
      if (speedClass == SpeedClass.REFNext) {
         arg2.applyAlt(PackedStance.REF.computeLong(l, SpeedClass.REFAlt), MeasuredMotion.REF.getDoubleAlt());
      }

      int num = PackedStance.REF.computeIntNext(l);
      int num2 = PackedStance.REF.computeInt(l);
      int num3 = PackedStance.REF.computeIntAlt(l);
      double dVal = arg.computeDouble(num, num2, num3);
      EdgeVisitor edgeVisitor = (tpl, mult, ok) -> apply(speedClass, this, dVal, num, num2, num3, arg2, tpl, mult, ok);
      if (bl) {
         arg.apply(l, edgeVisitor);
      } else {
         this.intArrayList.clear();
         this.doubleArrayList.clear();
         PendingFilter pendingFilter;
         if (longToDoubleFunction != null) {
            LongToDoubleFunction longToDoubleFunction2 = longToDoubleFunction;
            boolean flag = false;
            pendingFilter = (item) -> matches(speedClass, this, longToDoubleFunction2, num, num2, num3, dVal, item);
         } else {
            pendingFilter = null;
         }

         PendingFilter pendingFilter2 = pendingFilter;
         PendingFilter pendingFilter3 = pendingFilter2;
         if (pendingFilter2 == null) {
            pendingFilter3 = speedClass == SpeedClass.REFAlt ? this.ref : null;
         }

         arg.apply(l, pendingFilter3, edgeVisitor);
         arg.apply(l, (FallVisitor)(st, fe) -> apply(speedClass, arg2, num, num2, num3, this, st, fe));
         arg.applyAlt(l, (ChainVisitor)(st, ce) -> apply(speedClass, arg2, num, num2, num3, this, st, ce));
         if (speedClass == SpeedClass.REFAlt) {
            arg.apply(l, (ShaftVisitor)(dy, cost) -> applyAlt(arg2, num, num2, num3, this, dy, cost));
         }

         if (longToDoubleFunction != null && !this.intArrayList.isEmpty()) {
            double dVal2 = Double.POSITIVE_INFINITY;
            int num4 = 0;

            for (int num5 = arg2.getInt(); num4 < num5; num4++) {
               dVal2 = Math.min(dVal2, arg2.computeDouble(num4) + longToDoubleFunction.applyAsDouble(arg2.computeLong(num4)));
            }

            num4 = 0;

            for (int num6 = this.intArrayList.size(); num4 < num6; num4++) {
               if (this.doubleArrayList.getDouble(num4) < dVal2) {
                  arg.apply(l, this.intArrayList.getInt(num4), edgeVisitor);
               }
            }
         }
      }
   }

   public static void apply(
      MomentumRules arg, CoarseEdgeCache arg2, long l, EdgeList arg3, boolean bl, LongToDoubleFunction longToDoubleFunction, int i, Object object
   ) {
      if ((i & 8) != 0) {
         bl = false;
      }

      if ((i & 16) != 0) {
         longToDoubleFunction = null;
      }

      arg.apply(arg2, l, arg3, bl, longToDoubleFunction);
   }

   public final void apply(
      @NotNull CoarseEdgeCache arg, long l, @NotNull EdgeList arg2, @Nullable LongPredicate longPredicate, @Nullable EdgeRelevance arg3, boolean bl
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      SpeedClass speedClass = PackedStance.REF.computeAlt(l);
      if (speedClass == SpeedClass.REFAlt) {
         arg2.applyAlt(PackedStance.REF.computeLong(l, SpeedClass.REFNext), MeasuredMotion.REF.getDoubleAlt());
      }

      int num = PackedStance.REF.computeIntNext(l);
      int num2 = PackedStance.REF.computeInt(l);
      int num3 = PackedStance.REF.computeIntAlt(l);
      PendingFilter pendingFilter = (item) -> matches(this, speedClass, longPredicate, arg3, num, num2, num3, item);
      if (bl) {
         arg.applyAlt(l, pendingFilter, (tpl, mult, ok) -> apply(this, speedClass, num, num2, num3, arg, arg2, tpl, mult, ok));
      }

      arg.applyAlt(l, (FallVisitor)(st, fe) -> apply(this, speedClass, arg2, st, fe));
      if (speedClass == SpeedClass.REFNext) {
         arg.apply(l, (ChainVisitor)(st, ce) -> apply(arg2, this, st, ce));
      }

      if (speedClass == SpeedClass.REFAlt) {
         arg.apply(l, (ShaftVisitor)(dy, cost) -> apply(arg2, num, num2, num3, this, dy, cost));
      }
   }

   public static void apply(
      MomentumRules arg, CoarseEdgeCache arg2, long l, EdgeList arg3, LongPredicate longPredicate, EdgeRelevance arg4, boolean bl, int i, Object object
   ) {
      if ((i & 8) != 0) {
         longPredicate = null;
      }

      if ((i & 16) != 0) {
         arg4 = null;
      }

      if ((i & 32) != 0) {
         bl = true;
      }

      arg.apply(arg2, l, arg3, longPredicate, arg4, bl);
   }

   public final SpeedClass compute(FallEdge arg) {
      return arg.checkAlt() ? SpeedClass.REFAlt : SpeedClass.REFNext;
   }

   public final double computeDouble(FallEdge arg, double d) {
      return Math.max(d, this.refNext.computeDouble(arg.getIntNext(), arg.getIntAlt(), arg.getInt()));
   }

   public final double computeDouble(ChainEdge arg, double d) {
      return Math.max(d, this.refNext.computeDouble(arg.getIntNext(), arg.getIntAlt(), arg.getInt()));
   }

   public static final boolean matches(MomentumRules arg, MotionTemplate arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return !arg.flagArrayAlt[arg2.getIntMain()];
   }

   public static final void apply(SpeedClass arg, MomentumRules arg2, double d, int i, int j, int k, EdgeList arg3, MotionTemplate arg4, double e, boolean bl) {
      Intrinsics.checkNotNullParameter(arg4, "");
      int num = arg4.getIntMain();
      if (arg != SpeedClass.REFNext || !arg2.flagArray[num]) {
         if (arg != SpeedClass.REFAlt || bl) {
            double dVal = switch (arg) {
               case REFNext -> e * d;
               case REFAlt -> arg2.computeDouble(num, e * d);
               default -> throw new NoWhenBranchMatchedException();
            };
            long longVal = PackedStance.REF.computeLong(i + arg4.getInt(), j + arg4.getIntNext(), k + arg4.getIntAlt(), arg2.refArray[num]);
            if (arg2.flagArrayNext[num]) {
               arg3.applyNext(longVal, dVal);
            } else {
               arg3.apply(longVal, dVal);
            }
         }
      }
   }

   public static final boolean matches(
      SpeedClass arg, MomentumRules arg2, LongToDoubleFunction longToDoubleFunction, int i, int j, int k, double d, MotionTemplate arg3
   ) {
      Intrinsics.checkNotNullParameter(arg3, "");
      int num = arg3.getIntMain();
      if (arg == SpeedClass.REFNext && arg2.flagArray[num]) {
         return false;
      }

      if (arg == SpeedClass.REFAlt && arg2.flagArrayAlt[num]) {
         return false;
      }

      double dVal = longToDoubleFunction.applyAsDouble(
         PackedStance.REF.computeLong(i + arg3.getInt(), j + arg3.getIntNext(), k + arg3.getIntAlt(), arg2.refArray[num])
      );
      if (dVal < Double.POSITIVE_INFINITY) {
         double dVal2 = arg3.getDoubleNext() * d;
         arg2.intArrayList.add(num);
         arg2.doubleArrayList.add(dVal + (arg == SpeedClass.REFAlt ? arg2.computeDouble(num, dVal2) : dVal2));
      }

      return false;
   }

   public static final void apply(SpeedClass arg, EdgeList arg2, int i, int j, int k, MomentumRules arg3, Stance arg4, FallEdge arg5) {
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      if (arg != SpeedClass.REFAlt || arg5.check()) {
         double dVal = arg == SpeedClass.REFNext ? arg5.getDouble() : arg5.getDouble() + MeasuredMotion.REF.getDoubleSub();
         arg2.applyNext(
            PackedStance.REF.computeLong(i + arg5.getIntNext(), j + arg5.getIntAlt(), k + arg5.getInt(), arg3.compute(arg5)), arg3.computeDouble(arg5, dVal)
         );
      }
   }

   public static final void apply(SpeedClass arg, EdgeList arg2, int i, int j, int k, MomentumRules arg3, Stance arg4, ChainEdge arg5) {
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      double dVal = arg == SpeedClass.REFNext ? arg5.getDouble() : arg5.getDouble() + MeasuredMotion.REF.getDoubleSub();
      arg2.applyNext(
         PackedStance.REF.computeLong(i + arg5.getIntNext(), j + arg5.getIntAlt(), k + arg5.getInt(), SpeedClass.REFNext), arg3.computeDouble(arg5, dVal)
      );
   }

   public static final void applyAlt(EdgeList arg, int i, int j, int k, MomentumRules arg2, int l, double d) {
      arg.applyNext(PackedStance.REF.computeLong(i, j + l, k, SpeedClass.REFAlt), Math.max(d, arg2.refNext.computeDouble(0, l, 0)));
   }

   public static final boolean matches(
      MomentumRules arg, SpeedClass arg2, LongPredicate longPredicate, EdgeRelevance arg3, int i, int j, int k, MotionTemplate arg4
   ) {
      Intrinsics.checkNotNullParameter(arg4, "");
      int num = arg4.getIntMain();
      if (arg.refArray[num] != arg2) {
         return false;
      }

      if (longPredicate == null && arg3 == null) {
         return true;
      }

      int num2 = i - arg4.getInt();
      int num3 = j - arg4.getIntNext();
      int num4 = k - arg4.getIntAlt();
      boolean flag;
      if (arg3 != null) {
         double dVal = arg4.getDoubleNext();
         flag = !arg.flagArray[num] && arg3.relevant(PackedStance.REF.computeLong(num2, num3, num4, SpeedClass.REFNext), dVal)
            || arg3.relevant(PackedStance.REF.computeLong(num2, num3, num4, SpeedClass.REFAlt), arg.computeDouble(num, dVal));
      } else {
         label28: {
            if (!arg.flagArray[num]) {
               Intrinsics.checkNotNull(longPredicate);
               if (longPredicate.test(PackedStance.REF.computeLong(num2, num3, num4, SpeedClass.REFNext))) {
                  break label28;
               }
            }

            Intrinsics.checkNotNull(longPredicate);
            if (!longPredicate.test(PackedStance.REF.computeLong(num2, num3, num4, SpeedClass.REFAlt))) {
               return false;
            }
         }

         flag = true;
      }

      return flag;
   }

   public static final void apply(
      MomentumRules arg, SpeedClass arg2, int i, int j, int k, CoarseEdgeCache arg3, EdgeList arg4, MotionTemplate arg5, double d, boolean bl
   ) {
      Intrinsics.checkNotNullParameter(arg5, "");
      int num = arg5.getIntMain();
      if (arg.refArray[num] == arg2) {
         int num2 = i - arg5.getInt();
         int num3 = j - arg5.getIntNext();
         int num4 = k - arg5.getIntAlt();
         boolean flag = arg.flagArrayNext[num];
         double dVal = d * arg3.computeDouble(num2, num3, num4);
         if (!arg.flagArray[num]) {
            long longVal = PackedStance.REF.computeLong(num2, num3, num4, SpeedClass.REFNext);
            if (flag) {
               arg4.applyNext(longVal, dVal);
            } else {
               arg4.apply(longVal, dVal);
            }
         }

         if (bl) {
            long longVal2 = PackedStance.REF.computeLong(num2, num3, num4, SpeedClass.REFAlt);
            if (flag) {
               arg4.applyNext(longVal2, arg.computeDouble(num, dVal));
            } else {
               arg4.apply(longVal2, arg.computeDouble(num, dVal));
            }
         }
      }
   }

   public static final void apply(MomentumRules arg, SpeedClass arg2, EdgeList arg3, Stance arg4, FallEdge arg5) {
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      if (arg.compute(arg5) == arg2) {
         arg3.applyNext(PackedStance.REF.computeLong(arg4, SpeedClass.REFNext), arg.computeDouble(arg5, arg5.getDouble()));
         if (arg5.check()) {
            arg3.applyNext(PackedStance.REF.computeLong(arg4, SpeedClass.REFAlt), arg.computeDouble(arg5, arg5.getDouble() + MeasuredMotion.REF.getDoubleSub()));
         }
      }
   }

   public static final void apply(EdgeList arg, MomentumRules arg2, Stance arg3, ChainEdge arg4) {
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      arg.applyNext(PackedStance.REF.computeLong(arg3, SpeedClass.REFNext), arg2.computeDouble(arg4, arg4.getDouble()));
      arg.applyNext(PackedStance.REF.computeLong(arg3, SpeedClass.REFAlt), arg2.computeDouble(arg4, arg4.getDouble() + MeasuredMotion.REF.getDoubleSub()));
   }

   public static final void apply(EdgeList arg, int i, int j, int k, MomentumRules arg2, int l, double d) {
      arg.applyNext(PackedStance.REF.computeLong(i, j + l, k, SpeedClass.REFAlt), Math.max(d, arg2.refNext.computeDouble(0, -l, 0)));
   }

   static {
      MovementId[] movementIdArr = new MovementId[]{
         MovementId.compute(MovementId.REF.getTextNext()),
         MovementId.compute(MovementId.REF.getTextExtra()),
         MovementId.compute(MovementId.REF.getText_12()),
         MovementId.compute(MovementId.REF.getTextAlt())
      };
      SET = SetsKt.setOf(movementIdArr);
      Set set = SET;
      movementIdArr = new MovementId[]{
         MovementId.compute(MovementId.REF.getText_11()), MovementId.compute(MovementId.REF.getText()), MovementId.compute(MovementId.REF.getTextAux())
      };
      SETAlt = SetsKt.plus(set, SetsKt.setOf(movementIdArr));
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final SpeedClass compute(@NotNull CoarseEdge arg, @NotNull CoarseVoxelView arg2) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         return MomentumRules.SETAlt.contains(MovementId.compute(arg.getText()))
            ? SpeedClass.REFAlt
            : (
               MovementId.matches(arg.getText(), MovementId.REF.getTextSub())
                     && arg2.compute(arg.getCore().getIntExtra(), arg.getCore().getIntSub(), arg.getCore().getInt()) == Medium.tB
                  ? SpeedClass.REFAlt
                  : SpeedClass.REFNext
            );
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
