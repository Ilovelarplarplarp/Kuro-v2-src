package kuro.neo.pathing.coarse;

import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.search.ExecutionFeedback;
import kuro.neo.pathing.search.LegSource;
import kuro.neo.pathing.search.MotionPlanResult;
import kuro.neo.pathing.search.PlanAttempt;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.search.SearchClock;
import kuro.neo.pathing.search.SearchConfig;
import kuro.neo.pathing.search.SearchLoop;
import kuro.neo.pathing.search.SearchProbe;
import kuro.neo.pathing.search.SearchStats;
import kuro.neo.pathing.search.SystemSearchClock;
import kuro.neo.pathing.search.WorldLink;
import kuro.neo.pathing.session.PathPlanResult;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarseRoutePlan2 {
   @NotNull
   public static final PathPlanResult compute(
      @NotNull CoarseRoutePlan arg,
      @NotNull CoarsePlanner arg2,
      @NotNull MovementSimulationState arg3,
      @NotNull PlayerPhysicsProfile arg4,
      @NotNull SnapshotSimulationEnvironment arg5,
      @NotNull MotionConstraints arg6,
      @NotNull ExecutionFeedback arg7,
      @NotNull Function2<? super PublishedPath2, ? super Boolean, Unit> function2,
      long l,
      @NotNull SearchConfig arg8,
      @Nullable WorldLink arg9,
      @NotNull SearchClock arg10,
      @NotNull Function0<Boolean> function0,
      @NotNull Stance arg11,
      @NotNull ValueField arg12,
      @NotNull SearchProbe arg13,
      @Nullable Function1<? super SearchStats, Unit> function1,
      int i,
      @Nullable LegSource arg14,
      @NotNull List<CellEdit> list
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      Intrinsics.checkNotNullParameter(arg6, "");
      Intrinsics.checkNotNullParameter(arg7, "");
      Intrinsics.checkNotNullParameter(function2, "");
      Intrinsics.checkNotNullParameter(arg8, "");
      Intrinsics.checkNotNullParameter(arg10, "");
      Intrinsics.checkNotNullParameter(function0, "");
      Intrinsics.checkNotNullParameter(arg11, "");
      Intrinsics.checkNotNullParameter(arg12, "");
      Intrinsics.checkNotNullParameter(arg13, "");
      Intrinsics.checkNotNullParameter(list, "");
      IntRef intRef2 = new IntRef();
      ObjectRef objectRef2 = new ObjectRef();
      MotionPlanResult motionPlanResult = new SearchLoop(
            arg,
            arg2.getSub().getAlt(),
            arg12,
            arg3,
            arg4,
            arg5,
            arg6,
            arg8,
            (succ, flag) -> computeUnit(function0, function2, intRef2, objectRef2, l, arg14, arg11, (MotionPlanResult.Success)succ, (Boolean)flag),
            arg7,
            arg10,
            function0,
            arg9,
            arg11,
            arg13,
            function1,
            i,
            arg14,
            null,
            list,
            262144,
            null
         )
         .getNext();
      MotionPlanResult motionPlanResult2 = motionPlanResult;
      return Intrinsics.areEqual(motionPlanResult2, MotionPlanResult.Cancelled.bE)
         ? PathPlanResult.Cancelled.mQ
         : (
            motionPlanResult2 instanceof MotionPlanResult.Success
               ? new PathPlanResult.Planned(
                  compute(
                     l,
                     arg14,
                     arg11,
                     (MotionPlanResult.Success)motionPlanResult,
                     false,
                     Intrinsics.areEqual(((MotionPlanResult.Success)motionPlanResult).getNext().get().getList(), objectRef2.element) ? intRef2.element : intRef2.element + 1
                  )
               )
               : new PathPlanResult.Failed("the search dead-ended (" + formatText(motionPlanResult) + ")", false, 2, null)
         );
   }

   public static PathPlanResult compute(
      CoarseRoutePlan arg,
      CoarsePlanner arg2,
      MovementSimulationState arg3,
      PlayerPhysicsProfile arg4,
      SnapshotSimulationEnvironment arg5,
      MotionConstraints arg6,
      ExecutionFeedback arg7,
      Function2 function2,
      long l,
      SearchConfig arg8,
      WorldLink arg9,
      SearchClock arg10,
      Function0 function0,
      Stance arg11,
      ValueField arg12,
      SearchProbe arg13,
      Function1 function1,
      int i,
      LegSource arg14,
      List list,
      int j,
      Object object
   ) {
      if ((j & 64) != 0) {
         arg7 = ExecutionFeedback.p.get();
      }

      if ((j & 512) != 0) {
         arg8 = SearchConfig.Companion.compute(SearchConfig.fz, 0, 0, 0, 0L, 15, null);
      }

      if ((j & 1024) != 0) {
         arg9 = null;
      }

      if ((j & 2048) != 0) {
         arg10 = new SystemSearchClock();
      }

      if ((j & 4096) != 0) {
         function0 = CoarseRoutePlan2::check;
      }

      if ((j & 8192) != 0) {
         arg11 = arg.get();
      }

      if ((j & 16384) != 0) {
         arg12 = arg2.getAlt();
      }

      if ((j & 32768) != 0) {
         arg13 = SearchProbe.hG.get();
      }

      if ((j & 65536) != 0) {
         function1 = null;
      }

      if ((j & 131072) != 0) {
         i = 1;
      }

      if ((j & 262144) != 0) {
         arg14 = null;
      }

      if ((j & 524288) != 0) {
         list = CollectionsKt.emptyList();
      }

      return compute(arg, arg2, arg3, arg4, arg5, arg6, arg7, function2, l, arg8, arg9, arg10, function0, arg11, arg12, arg13, function1, i, arg14, list);
   }

   public static final String formatText(MotionPlanResult arg) {
      MotionPlanResult motionPlanResult = arg;
      String str;
      if (motionPlanResult instanceof MotionPlanResult.NoSafeStop) {
         StringBuilder sb = new StringBuilder();
         StringBuilder sb2 = sb;
         boolean flag2 = false;
         sb2.append(((MotionPlanResult.NoSafeStop)arg).getInt()).append(" attempts");
         sb2.append(", deepest route index ").append(((MotionPlanResult.NoSafeStop)arg).get().getInt_34());
         Stance stance = ((MotionPlanResult.NoSafeStop)arg).getExtra();
         if (stance != null) {
            Stance stance2 = stance;
            boolean flag3 = false;
            sb2.append(", stalled at ").append(stance2);
         }

         PlanAttempt planAttempt = ((MotionPlanResult.NoSafeStop)arg).getSub();
         if (planAttempt != null) {
            PlanAttempt planAttempt2 = planAttempt;
            boolean flag4 = false;
            String str2 = ", nearest miss %.2f blocks after %d frames";
            Object[] objArr = new Object[]{planAttempt2.getDoubleAlt(), planAttempt2.getInt()};
            objArr = objArr;
            String str3 = String.format(str2, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(str3, "");
            sb2.append(str3);
            TrajectoryDiagnostic trajectoryDiagnostic = planAttempt2.get();
            if (trajectoryDiagnostic != null) {
               TrajectoryDiagnostic trajectoryDiagnostic2 = trajectoryDiagnostic;
               boolean flag5 = false;
               sb2.append(" (").append(trajectoryDiagnostic2).append(")");
            }
         }

         sb2.append("; ").append(((MotionPlanResult.NoSafeStop)arg).get());
         str = sb.toString();
      } else if (motionPlanResult instanceof MotionPlanResult.UnstableReplay) {
         str = "unstable replay: " + ((MotionPlanResult.UnstableReplay)arg).getText();
      } else if (motionPlanResult instanceof MotionPlanResult.UnsupportedRoute) {
         str = "unsupported movements " + ((MotionPlanResult.UnsupportedRoute)arg).getSet();
      } else {
         str = Reflection.getOrCreateKotlinClass(arg.getClass()).getSimpleName();
         if (str == null) {
            str = "unknown";
         }
      }

      return str;
   }

   public static final PublishedPath2 compute(long l, LegSource arg, Stance arg2, MotionPlanResult.Success arg3, boolean bl, int i) {
      long longVal;
      Stance stance;
      label20: {
         longVal = System.currentTimeMillis() - l;
         if (arg != null) {
            stance = arg.getAlt();
            if (stance != null) {
               break label20;
            }
         }

         stance = arg2;
      }

      Stance stance2 = stance;
      return new PublishedPath2(
         arg3.getAlt(),
         arg3.getNext(),
         arg3.getExtra(),
         arg3.getIntNext(),
         arg3.getIntMain(),
         longVal,
         stance2,
         bl || !Intrinsics.areEqual(arg3.getAlt().get(), stance2),
         i,
         arg3.getList()
      );
   }

   public static final Unit computeUnit(
      Function0 function0,
      Function2 function2,
      IntRef intRef,
      ObjectRef objectRef,
      long l,
      LegSource arg,
      Stance arg2,
      MotionPlanResult.Success arg3,
      boolean bl
   ) {
      Intrinsics.checkNotNullParameter(arg3, "");
      if (!(Boolean)function0.invoke()) {
         function2.invoke(compute(l, arg, arg2, arg3, !bl, intRef.element + 1), intRef.element > 0);
         int num = intRef.element++;
         objectRef.element = arg3.getNext().get().getList();
      }

      return Unit.INSTANCE;
   }

   public static final boolean check() {
      return false;
   }
}
