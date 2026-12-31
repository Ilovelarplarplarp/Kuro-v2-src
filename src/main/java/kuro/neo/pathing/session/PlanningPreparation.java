package kuro.neo.pathing.session;

import java.nio.file.Path;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.search.SearchConfig;
import kuro.neo.pathing.world.snapshot.SimulationSnapshotBounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlanningPreparation {
   @NotNull
   public final Stance pn;
   @NotNull
   public final List<Stance> po;
   @NotNull
   public final SimulationSnapshotBounds pp;
   @NotNull
   public final SimpleMoveOptions pq;
   @NotNull
   public final MotionConstraints pr;
   @NotNull
   public final MovementSimulationState ps;
   @NotNull
   public final PlayerPhysicsProfile pt;
   @NotNull
   public final Stance pu;
   @NotNull
   public final SearchConfig pv;
   public final int pw;
   public final int px;
   public final int py;
   @Nullable
   public final Path pz;
   public final boolean pA;
   public final boolean pB;
   public final boolean pC;
   public final int pD;
   public final long pE;
   @NotNull
   public final List<Stance> pF;
   public final boolean pG;

   public PlanningPreparation(
      @NotNull Stance arg,
      @NotNull List<Stance> list,
      @NotNull SimulationSnapshotBounds arg2,
      @NotNull SimpleMoveOptions arg3,
      @NotNull MotionConstraints arg4,
      @NotNull MovementSimulationState arg5,
      @NotNull PlayerPhysicsProfile arg6,
      @NotNull Stance arg7,
      @NotNull SearchConfig arg8,
      int i,
      int j,
      int k,
      @Nullable Path path,
      boolean bl,
      boolean bl2,
      boolean bl3,
      int l,
      long m,
      @NotNull List<Stance> list2,
      boolean bl4
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      Intrinsics.checkNotNullParameter(arg6, "");
      Intrinsics.checkNotNullParameter(arg7, "");
      Intrinsics.checkNotNullParameter(arg8, "");
      Intrinsics.checkNotNullParameter(list2, "");
      this.pn = arg;
      this.po = list;
      this.pp = arg2;
      this.pq = arg3;
      this.pr = arg4;
      this.ps = arg5;
      this.pt = arg6;
      this.pu = arg7;
      this.pv = arg8;
      this.pw = i;
      this.px = j;
      this.py = k;
      this.pz = path;
      this.pA = bl;
      this.pB = bl2;
      this.pC = bl3;
      this.pD = l;
      this.pE = m;
      this.pF = list2;
      this.pG = bl4;
   }

   public PlanningPreparation(
      Stance arg,
      List list,
      SimulationSnapshotBounds arg2,
      SimpleMoveOptions arg3,
      MotionConstraints arg4,
      MovementSimulationState arg5,
      PlayerPhysicsProfile arg6,
      Stance arg7,
      SearchConfig arg8,
      int i,
      int j,
      int k,
      Path path,
      boolean bl,
      boolean bl2,
      boolean bl3,
      int l,
      long m,
      List list2,
      boolean bl4,
      int n,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, list, arg2, arg3, arg4, arg5, arg6, arg7, arg8, i, j, k, path, bl, bl2, bl3, l, m, ((n & 262144) != 0 ? CollectionsKt.emptyList() : list2), ((n & 524288) != 0 ? false : bl4));
   }

   @NotNull
   public final Stance getNext() {
      return this.pn;
   }

   @NotNull
   public final List<Stance> getListMain() {
      return this.po;
   }

   @NotNull
   public final SimulationSnapshotBounds get_11() {
      return this.pp;
   }

   @NotNull
   public final SimpleMoveOptions get_14() {
      return this.pq;
   }

   @NotNull
   public final MotionConstraints getAux() {
      return this.pr;
   }

   @NotNull
   public final MovementSimulationState getMain() {
      return this.ps;
   }

   @NotNull
   public final PlayerPhysicsProfile get_13() {
      return this.pt;
   }

   @NotNull
   public final Stance get_10() {
      return this.pu;
   }

   @NotNull
   public final SearchConfig getEx() {
      return this.pv;
   }

   public final int getIntAux() {
      return this.pw;
   }

   public final int getIntExtra() {
      return this.px;
   }

   public final int getIntSub() {
      return this.py;
   }

   @Nullable
   public final Path getPath() {
      return this.pz;
   }

   public final boolean check() {
      return this.pA;
   }

   public final boolean checkNext() {
      return this.pB;
   }

   public final boolean checkMain() {
      return this.pC;
   }

   public final int getIntCore() {
      return this.pD;
   }

   public final long getLong() {
      return this.pE;
   }

   @NotNull
   public final List<Stance> getListNext() {
      return this.pF;
   }

   public final boolean checkSub() {
      return this.pG;
   }

   @NotNull
   public final Stance getCore() {
      return this.pn;
   }

   @NotNull
   public final List<Stance> getListAlt() {
      return this.po;
   }

   @NotNull
   public final SimulationSnapshotBounds getSub() {
      return this.pp;
   }

   @NotNull
   public final SimpleMoveOptions get_15() {
      return this.pq;
   }

   @NotNull
   public final MotionConstraints getExtra() {
      return this.pr;
   }

   @NotNull
   public final MovementSimulationState getAlt() {
      return this.ps;
   }

   @NotNull
   public final PlayerPhysicsProfile get() {
      return this.pt;
   }

   @NotNull
   public final Stance getExt() {
      return this.pu;
   }

   @NotNull
   public final SearchConfig get_12() {
      return this.pv;
   }

   public final int getIntMain() {
      return this.pw;
   }

   public final int getInt() {
      return this.px;
   }

   public final int getIntNext() {
      return this.py;
   }

   @Nullable
   public final Path getPathAlt() {
      return this.pz;
   }

   public final boolean checkAlt() {
      return this.pA;
   }

   public final boolean checkCore() {
      return this.pB;
   }

   public final boolean checkAux() {
      return this.pC;
   }

   public final int getIntAlt() {
      return this.pD;
   }

   public final long getLongAlt() {
      return this.pE;
   }

   @NotNull
   public final List<Stance> getList() {
      return this.pF;
   }

   public final boolean checkExtra() {
      return this.pG;
   }

   @NotNull
   public final PlanningPreparation compute(
      @NotNull Stance arg,
      @NotNull List<Stance> list,
      @NotNull SimulationSnapshotBounds arg2,
      @NotNull SimpleMoveOptions arg3,
      @NotNull MotionConstraints arg4,
      @NotNull MovementSimulationState arg5,
      @NotNull PlayerPhysicsProfile arg6,
      @NotNull Stance arg7,
      @NotNull SearchConfig arg8,
      int i,
      int j,
      int k,
      @Nullable Path path,
      boolean bl,
      boolean bl2,
      boolean bl3,
      int l,
      long m,
      @NotNull List<Stance> list2,
      boolean bl4
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      Intrinsics.checkNotNullParameter(arg6, "");
      Intrinsics.checkNotNullParameter(arg7, "");
      Intrinsics.checkNotNullParameter(arg8, "");
      Intrinsics.checkNotNullParameter(list2, "");
      return new PlanningPreparation(arg, list, arg2, arg3, arg4, arg5, arg6, arg7, arg8, i, j, k, path, bl, bl2, bl3, l, m, list2, bl4);
   }

   public static PlanningPreparation compute(
      PlanningPreparation arg,
      Stance arg2,
      List list,
      SimulationSnapshotBounds arg3,
      SimpleMoveOptions arg4,
      MotionConstraints arg5,
      MovementSimulationState arg6,
      PlayerPhysicsProfile arg7,
      Stance arg8,
      SearchConfig arg9,
      int i,
      int j,
      int k,
      Path path,
      boolean bl,
      boolean bl2,
      boolean bl3,
      int l,
      long m,
      List list2,
      boolean bl4,
      int n,
      Object object
   ) {
      if ((n & 1) != 0) {
         arg2 = arg.pn;
      }

      if ((n & 2) != 0) {
         list = arg.po;
      }

      if ((n & 4) != 0) {
         arg3 = arg.pp;
      }

      if ((n & 8) != 0) {
         arg4 = arg.pq;
      }

      if ((n & 16) != 0) {
         arg5 = arg.pr;
      }

      if ((n & 32) != 0) {
         arg6 = arg.ps;
      }

      if ((n & 64) != 0) {
         arg7 = arg.pt;
      }

      if ((n & 128) != 0) {
         arg8 = arg.pu;
      }

      if ((n & 256) != 0) {
         arg9 = arg.pv;
      }

      if ((n & 512) != 0) {
         i = arg.pw;
      }

      if ((n & 1024) != 0) {
         j = arg.px;
      }

      if ((n & 2048) != 0) {
         k = arg.py;
      }

      if ((n & 4096) != 0) {
         path = arg.pz;
      }

      if ((n & 8192) != 0) {
         bl = arg.pA;
      }

      if ((n & 16384) != 0) {
         bl2 = arg.pB;
      }

      if ((n & 32768) != 0) {
         bl3 = arg.pC;
      }

      if ((n & 65536) != 0) {
         l = arg.pD;
      }

      if ((n & 131072) != 0) {
         m = arg.pE;
      }

      if ((n & 262144) != 0) {
         list2 = arg.pF;
      }

      if ((n & 524288) != 0) {
         bl4 = arg.pG;
      }

      return arg.compute(arg2, list, arg3, arg4, arg5, arg6, arg7, arg8, arg9, i, j, k, path, bl, bl2, bl3, l, m, list2, bl4);
   }

   @NotNull
   @Override
   public String toString() {
      return "PlanningPreparation(finalGoal="
         + this.pn
         + ", waypoints="
         + this.po
         + ", bounds="
         + this.pp
         + ", moveOptions="
         + this.pq
         + ", seedConfig="
         + this.pr
         + ", initial="
         + this.ps
         + ", profile="
         + this.pt
         + ", start="
         + this.pu
         + ", searchConfig="
         + this.pv
         + ", coarseExpansionBudget="
         + this.pw
         + ", plannerThreads="
         + this.px
         + ", improverThreads="
         + this.py
         + ", dumpDirectory="
         + this.pz
         + ", dumpAllPlans="
         + this.pA
         + ", liveImprover="
         + this.pB
         + ", useBaritoneCache="
         + this.pC
         + ", searchDistance="
         + this.pD
         + ", startedMillis="
         + this.pE
         + ", alternatives="
         + this.pF
         + ", routeOnly="
         + this.pG
         + ")";
   }

   @Override
   public int hashCode() {
      int num = this.pn.hashCode();
      num = num * 31 + this.po.hashCode();
      num = num * 31 + this.pp.hashCode();
      num = num * 31 + this.pq.hashCode();
      num = num * 31 + this.pr.hashCode();
      num = num * 31 + this.ps.hashCode();
      num = num * 31 + this.pt.hashCode();
      num = num * 31 + this.pu.hashCode();
      num = num * 31 + this.pv.hashCode();
      num = num * 31 + Integer.hashCode(this.pw);
      num = num * 31 + Integer.hashCode(this.px);
      num = num * 31 + Integer.hashCode(this.py);
      num = num * 31 + (this.pz == null ? 0 : this.pz.hashCode());
      num = num * 31 + Boolean.hashCode(this.pA);
      num = num * 31 + Boolean.hashCode(this.pB);
      num = num * 31 + Boolean.hashCode(this.pC);
      num = num * 31 + Integer.hashCode(this.pD);
      num = num * 31 + Long.hashCode(this.pE);
      num = num * 31 + this.pF.hashCode();
      return num * 31 + Boolean.hashCode(this.pG);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof PlanningPreparation planningPreparation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.pn, planningPreparation.pn)) {
         return false;
      } else if (!Intrinsics.areEqual(this.po, planningPreparation.po)) {
         return false;
      } else if (!Intrinsics.areEqual(this.pp, planningPreparation.pp)) {
         return false;
      } else if (!Intrinsics.areEqual(this.pq, planningPreparation.pq)) {
         return false;
      } else if (!Intrinsics.areEqual(this.pr, planningPreparation.pr)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ps, planningPreparation.ps)) {
         return false;
      } else if (!Intrinsics.areEqual(this.pt, planningPreparation.pt)) {
         return false;
      } else if (!Intrinsics.areEqual(this.pu, planningPreparation.pu)) {
         return false;
      } else if (!Intrinsics.areEqual(this.pv, planningPreparation.pv)) {
         return false;
      } else if (this.pw != planningPreparation.pw) {
         return false;
      } else if (this.px != planningPreparation.px) {
         return false;
      } else if (this.py != planningPreparation.py) {
         return false;
      } else if (!Intrinsics.areEqual(this.pz, planningPreparation.pz)) {
         return false;
      } else if (this.pA != planningPreparation.pA) {
         return false;
      } else if (this.pB != planningPreparation.pB) {
         return false;
      } else if (this.pC != planningPreparation.pC) {
         return false;
      } else if (this.pD != planningPreparation.pD) {
         return false;
      } else if (this.pE != planningPreparation.pE) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.pF, planningPreparation.pF) ? false : this.pG == planningPreparation.pG;
      }
   }
}
