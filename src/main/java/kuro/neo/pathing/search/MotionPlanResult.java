package kuro.neo.pathing.search;

import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface MotionPlanResult
   permits MotionPlanResult.Cancelled,
   MotionPlanResult.NoSafeStop,
   MotionPlanResult.Success,
   MotionPlanResult.UnstableReplay,
   MotionPlanResult.UnsupportedRoute {
   final class Cancelled implements MotionPlanResult {
      @NotNull
      public static final MotionPlanResult.Cancelled bE = new MotionPlanResult.Cancelled();

      @NotNull
      @Override
      public String toString() {
         return "Cancelled";
      }

      @Override
      public int hashCode() {
         return -530992777;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof MotionPlanResult.Cancelled;
      }
   }

   final class NoSafeStop implements MotionPlanResult {
      public final int bF;
      @Nullable
      public final PlanAttempt bG;
      @Nullable
      public final Stance bH;
      @NotNull
      public final SearchStats bI;

      public NoSafeStop(int i, @Nullable PlanAttempt arg, @Nullable Stance arg2, @NotNull SearchStats arg3) {
         super();
         Intrinsics.checkNotNullParameter(arg3, "");
         this.bF = i;
         this.bG = arg;
         this.bH = arg2;
         this.bI = arg3;
      }

      public final int getInt() {
         return this.bF;
      }

      @Nullable
      public final PlanAttempt getSub() {
         return this.bG;
      }

      @Nullable
      public final Stance getExtra() {
         return this.bH;
      }

      @NotNull
      public final SearchStats get() {
         return this.bI;
      }

      public final int getIntAlt() {
         return this.bF;
      }

      @Nullable
      public final PlanAttempt getNext() {
         return this.bG;
      }

      @Nullable
      public final Stance getMain() {
         return this.bH;
      }

      @NotNull
      public final SearchStats getAlt() {
         return this.bI;
      }

      @NotNull
      public final MotionPlanResult.NoSafeStop compute(int i, @Nullable PlanAttempt arg, @Nullable Stance arg2, @NotNull SearchStats arg3) {
         Intrinsics.checkNotNullParameter(arg3, "");
         return new MotionPlanResult.NoSafeStop(i, arg, arg2, arg3);
      }

      public static MotionPlanResult.NoSafeStop compute(
         MotionPlanResult.NoSafeStop arg, int i, PlanAttempt arg2, Stance arg3, SearchStats arg4, int j, Object object
      ) {
         if ((j & 1) != 0) {
            i = arg.bF;
         }

         if ((j & 2) != 0) {
            arg2 = arg.bG;
         }

         if ((j & 4) != 0) {
            arg3 = arg.bH;
         }

         if ((j & 8) != 0) {
            arg4 = arg.bI;
         }

         return arg.compute(i, arg2, arg3, arg4);
      }

      @NotNull
      @Override
      public String toString() {
         return "NoSafeStop(attemptCount=" + this.bF + ", nearest=" + this.bG + ", remainingStart=" + this.bH + ", exhaustion=" + this.bI + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.bF);
         num = num * 31 + (this.bG == null ? 0 : this.bG.hashCode());
         num = num * 31 + (this.bH == null ? 0 : this.bH.hashCode());
         return num * 31 + this.bI.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof MotionPlanResult.NoSafeStop noSafeStop)) {
            return false;
         } else if (this.bF != noSafeStop.bF) {
            return false;
         } else if (!Intrinsics.areEqual(this.bG, noSafeStop.bG)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.bH, noSafeStop.bH) ? false : Intrinsics.areEqual(this.bI, noSafeStop.bI);
         }
      }
   }

   final class Success implements MotionPlanResult {
      @NotNull
      public final CoarseRoutePlan bJ;
      @NotNull
      public final TrajectoryPlan2 bK;
      @NotNull
      public final Stance bL;
      public final int bM;
      public final int bN;
      @NotNull
      public final List<LegTouch> bO;

      public Success(@NotNull CoarseRoutePlan arg, @NotNull TrajectoryPlan2 arg2, @NotNull Stance arg3, int i, int j, @NotNull List<LegTouch> list) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(list, "");
         this.bJ = arg;
         this.bK = arg2;
         this.bL = arg3;
         this.bM = i;
         this.bN = j;
         this.bO = list;
      }

      public Success(CoarseRoutePlan arg, TrajectoryPlan2 arg2, Stance arg3, int i, int j, List list, int k, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, arg2, arg3, i, j, ((k & 32) != 0 ? CollectionsKt.emptyList() : list));
      }

      @NotNull
      public final CoarseRoutePlan getAlt() {
         return this.bJ;
      }

      @NotNull
      public final TrajectoryPlan2 getNext() {
         return this.bK;
      }

      @NotNull
      public final Stance getExtra() {
         return this.bL;
      }

      public final int getIntNext() {
         return this.bM;
      }

      public final int getIntMain() {
         return this.bN;
      }

      @NotNull
      public final List<LegTouch> getList() {
         return this.bO;
      }

      @NotNull
      public final CoarseRoutePlan getMain() {
         return this.bJ;
      }

      @NotNull
      public final TrajectoryPlan2 get() {
         return this.bK;
      }

      @NotNull
      public final Stance getSub() {
         return this.bL;
      }

      public final int getIntAlt() {
         return this.bM;
      }

      public final int getInt() {
         return this.bN;
      }

      @NotNull
      public final List<LegTouch> getListAlt() {
         return this.bO;
      }

      @NotNull
      public final MotionPlanResult.Success compute(
         @NotNull CoarseRoutePlan arg, @NotNull TrajectoryPlan2 arg2, @NotNull Stance arg3, int i, int j, @NotNull List<LegTouch> list
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(list, "");
         return new MotionPlanResult.Success(arg, arg2, arg3, i, j, list);
      }

      public static MotionPlanResult.Success compute(
         MotionPlanResult.Success arg, CoarseRoutePlan arg2, TrajectoryPlan2 arg3, Stance arg4, int i, int j, List list, int k, Object object
      ) {
         if ((k & 1) != 0) {
            arg2 = arg.bJ;
         }

         if ((k & 2) != 0) {
            arg3 = arg.bK;
         }

         if ((k & 4) != 0) {
            arg4 = arg.bL;
         }

         if ((k & 8) != 0) {
            i = arg.bM;
         }

         if ((k & 16) != 0) {
            j = arg.bN;
         }

         if ((k & 32) != 0) {
            list = arg.bO;
         }

         return arg.compute(arg2, arg3, arg4, i, j, list);
      }

      @NotNull
      @Override
      public String toString() {
         return "Success(sourceRoute="
            + this.bJ
            + ", plan="
            + this.bK
            + ", safeAnchorStance="
            + this.bL
            + ", safeAnchorFrame="
            + this.bM
            + ", attemptCount="
            + this.bN
            + ", legTouches="
            + this.bO
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.bJ.hashCode();
         num = num * 31 + this.bK.hashCode();
         num = num * 31 + this.bL.hashCode();
         num = num * 31 + Integer.hashCode(this.bM);
         num = num * 31 + Integer.hashCode(this.bN);
         return num * 31 + this.bO.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof MotionPlanResult.Success success)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bJ, success.bJ)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bK, success.bK)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bL, success.bL)) {
            return false;
         } else if (this.bM != success.bM) {
            return false;
         } else {
            return this.bN != success.bN ? false : Intrinsics.areEqual(this.bO, success.bO);
         }
      }
   }

   final class UnstableReplay implements MotionPlanResult {
      @NotNull
      public final String bP;

      public UnstableReplay(@NotNull String string) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.bP = string;
      }

      @NotNull
      public final String getText() {
         return this.bP;
      }

      @NotNull
      public final String getTextAlt() {
         return this.bP;
      }

      @NotNull
      public final MotionPlanResult.UnstableReplay compute(@NotNull String string) {
         Intrinsics.checkNotNullParameter(string, "");
         return new MotionPlanResult.UnstableReplay(string);
      }

      public static MotionPlanResult.UnstableReplay compute(MotionPlanResult.UnstableReplay arg, String string, int i, Object object) {
         if ((i & 1) != 0) {
            string = arg.bP;
         }

         return arg.compute(string);
      }

      @NotNull
      @Override
      public String toString() {
         return "UnstableReplay(reason=" + this.bP + ")";
      }

      @Override
      public int hashCode() {
         return this.bP.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof MotionPlanResult.UnstableReplay unstableReplay) ? false : Intrinsics.areEqual(this.bP, unstableReplay.bP);
         }
      }
   }

   final class UnsupportedRoute implements MotionPlanResult {
      @NotNull
      public final Set<MovementId> bQ;

      public UnsupportedRoute(@NotNull Set<MovementId> set) {
         super();
         Intrinsics.checkNotNullParameter(set, "");
         this.bQ = set;
      }

      @NotNull
      public final Set<MovementId> getSet() {
         return this.bQ;
      }

      @NotNull
      public final Set<MovementId> getSetAlt() {
         return this.bQ;
      }

      @NotNull
      public final MotionPlanResult.UnsupportedRoute compute(@NotNull Set<MovementId> set) {
         Intrinsics.checkNotNullParameter(set, "");
         return new MotionPlanResult.UnsupportedRoute(set);
      }

      public static MotionPlanResult.UnsupportedRoute compute(MotionPlanResult.UnsupportedRoute arg, Set set, int i, Object object) {
         if ((i & 1) != 0) {
            set = arg.bQ;
         }

         return arg.compute(set);
      }

      @NotNull
      @Override
      public String toString() {
         return "UnsupportedRoute(movements=" + this.bQ + ")";
      }

      @Override
      public int hashCode() {
         return this.bQ.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof MotionPlanResult.UnsupportedRoute unsupportedRoute) ? false : Intrinsics.areEqual(this.bQ, unsupportedRoute.bQ);
         }
      }
   }
}
