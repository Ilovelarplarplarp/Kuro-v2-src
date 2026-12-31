package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.InputTape;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.physics.SimulationEnvironmentException;
import kuro.neo.pathing.physics.UnsupportedBlockPhysicsException;
import kuro.neo.pathing.physics.UnsupportedPhysicsKind;
import kuro.neo.pathing.rollout.FrameEdit;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import kuro.neo.pathing.rollout.TrajectoryRolloutEngine;
import kuro.neo.pathing.rollout.TrajectoryRolloutTermination;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Certifier {
   @NotNull
   public final MovementSimulationState b;
   @NotNull
   public final PlayerPhysicsProfile c;
   @NotNull
   public final SnapshotSimulationEnvironment d;
   @NotNull
   public final Function0<Boolean> e;
   @NotNull
   public final RouteState f;
   @NotNull
   public final AttemptAccumulator g;
   @Nullable
   public final Publications h;
   @NotNull
   public List<SimulatedTrajectoryFrame> i;
   @NotNull
   public List<? extends Set<VoxelPos>> j;
   @NotNull
   public List<FrameEdit> k;
   public int l;
   public int count;
   public long m;
   @Nullable
   public String n;
   public boolean o;

   public Certifier(
      @NotNull MovementSimulationState arg,
      @NotNull PlayerPhysicsProfile arg2,
      @NotNull SnapshotSimulationEnvironment arg3,
      @NotNull Function0<Boolean> function0,
      @NotNull RouteState arg4,
      @NotNull AttemptAccumulator arg5,
      @Nullable Publications arg6
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(function0, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      this.b = arg;
      this.c = arg2;
      this.d = arg3;
      this.e = function0;
      this.f = arg4;
      this.g = arg5;
      this.h = arg6;
      this.i = CollectionsKt.emptyList();
      this.j = CollectionsKt.emptyList();
      this.k = CollectionsKt.emptyList();
   }

   public Certifier(
      MovementSimulationState arg,
      PlayerPhysicsProfile arg2,
      SnapshotSimulationEnvironment arg3,
      Function0 function0,
      RouteState arg4,
      AttemptAccumulator arg5,
      Publications arg6,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, function0, arg4, arg5, ((i & 64) != 0 ? null : arg6));
   }

   public final int getInt() {
      return this.l;
   }

   public final int getIntAlt() {
      return this.count;
   }

   public final long getLong() {
      return this.m;
   }

   @Nullable
   public final String getText() {
      return this.n;
   }

   public final boolean check() {
      return this.o;
   }

   public final void apply(boolean bl) {
      this.o = bl;
   }

   public final void apply(@NotNull Set<VoxelPos> set, @NotNull Set<PathingChunk> set2, int i) {
      Intrinsics.checkNotNullParameter(set, "");
      Intrinsics.checkNotNullParameter(set2, "");
      int num = RangesKt.coerceAtLeast(i, 0);

      for (int num2 = this.j.size(); num < num2; num++) {
         Iterable items = this.j.get(num);
         boolean flag = false;
         boolean flag2;
         if (items instanceof Collection && ((Collection)items).isEmpty()) {
            flag2 = true;
         } else {
            Iterator iter = items.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag2 = true;
                  break;
               }

               Object obj = iter.next();
               VoxelPos voxelPos = (VoxelPos)obj;
               boolean flag3 = false;
               if (set.contains(voxelPos) || set2.contains(PathingChunk.REF.compute(voxelPos))) {
                  flag2 = false;
                  break;
               }
            }
         }

         if (!flag2) {
            this.i = this.i.subList(0, num);
            this.j = this.j.subList(0, num);
            items = this.k;
            Certifier certifier = this;
            flag = false;
            Iterable items2 = items;
            ArrayList list3 = new ArrayList();
            boolean flag4 = false;

            for (Object obj2 : items2) {
               FrameEdit frameEdit = (FrameEdit)obj2;
               boolean flag5 = false;
               if (frameEdit.getInt() < num) {
                  list3.add(obj2);
               }
            }

            certifier.k = list3;
            return;
         }
      }
   }

   @NotNull
   public final MotionPlanResult compute(@NotNull Solution arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if ((Boolean)this.e.invoke()) {
         return MotionPlanResult.Cancelled.bE;
      }

      List list3;
      InputTape inputTape;
      List list4;
      List list5;
      List list6;
      Integer numObj;
      int num;
      TrajectoryPlan2 trajectoryPlan2;
      MovementSimulationState movementSimulationState = null;
      Object obj = null;
      Object obj2 = null;
      label135: {
         list3 = arg.getListAlt();
         inputTape = new InputTape(list3);
         list4 = this.i;
         list5 = this.j;
         list6 = this.k;
         boolean flag = false;
         num = this.computeInt(list3, list4, list4.size());
         numObj = this.h != null ? this.h.getInteger() : null;
         if (this.h != null) {
            Publication publication = this.h.getMain();
            if (publication != null) {
               MotionPlanResult.Success success = publication.getAlt();
               if (success != null) {
                  trajectoryPlan2 = success.getNext();
                  break label135;
               }
            }
         }

         trajectoryPlan2 = null;
      }

      TrajectoryPlan2 trajectoryPlan22 = trajectoryPlan2;
      if (numObj != null && trajectoryPlan22 != null && num < numObj) {
         int num2 = this.computeInt(list3, trajectoryPlan22.getListMain(), numObj);
         if (num2 > num) {
            list4 = trajectoryPlan22.getListMain();
            list5 = trajectoryPlan22.getListNext();
            list6 = trajectoryPlan22.getList();
            num = num2;
         }
      }

      ArrayList list7 = new ArrayList(list3.size());
      CollectionsKt.addAll(list7, list4.subList(0, num));
      ArrayList list8 = new ArrayList(list3.size());
      CollectionsKt.addAll(list8, list5.subList(0, num));
      MovementSimulationState movementSimulationState2 = num == 0 ? this.b : ((SimulatedTrajectoryFrame)list4.get(num - 1)).getAlt();
      List list9 = list3.subList(num, list3.size());
      int num3 = this.l++;
      this.m = this.m + list9.size();
      Iterable items = list6;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list10 = new ArrayList();
      int num4 = 0;

      for (Object obj3 : items2) {
         FrameEdit frameEdit = (FrameEdit)obj3;
         boolean flag3 = false;
         if (frameEdit.getInt() < num) {
            list10.add(obj3);
         }
      }

      List list11 = list10;
      Iterable items3 = list11;
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this.d;
      boolean flag4 = false;
      Iterable items4 = items3;
      ArrayList list12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
      boolean flag5 = false;

      for (Object obj4 : items4) {
         FrameEdit frameEdit2 = (FrameEdit)obj4;
         ArrayList list13 = list12;
         boolean flag6 = false;
         list13.add(frameEdit2.getAlt());
      }

      SnapshotSimulationEnvironment.TrackedSnapshotSimulationEnvironment trackedSnapshotSimulationEnvironment = snapshotSimulationEnvironment.computeAlt(list12).getExtra();
      TrajectoryRollout trajectoryRollout = TrajectoryRolloutEngine.compute(
         TrajectoryRolloutEngine.REF, movementSimulationState2, this.c, trackedSnapshotSimulationEnvironment, new InputTape(list9), list9.size(), null, f -> matches(list8, trackedSnapshotSimulationEnvironment, (SimulatedTrajectoryFrame)f), 32, null
      );
      if (trajectoryRollout.check() && trajectoryRollout.getListNext().size() == list9.size()) {
         items2 = trajectoryRollout.getListNext();
         boolean flag7 = false;

         for (Object obj5 : items2) {
            SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj5;
            boolean flag8 = false;
            list7.add(SimulatedTrajectoryFrame.compute(simulatedTrajectoryFrame, num + simulatedTrajectoryFrame.getInt(), null, null, 6, null));
         }

         if (list8.size() != list3.size()) {
            boolean flag9 = false;
            String str = "Every certified input must publish its world-read dependencies";
            throw new IllegalStateException(str.toString());
         }

         label107: {
            SimulatedTrajectoryFrame simulatedTrajectoryFrame2 = (SimulatedTrajectoryFrame)CollectionsKt.lastOrNull(arg.getList());
            if (simulatedTrajectoryFrame2 != null) {
               obj = simulatedTrajectoryFrame2.getAlt();
               if (obj != null) {
                  break label107;
               }
            }

            obj = arg.getAlt().getAlt();
         }

         label102: {
            obj2 = obj;
            SimulatedTrajectoryFrame simulatedTrajectoryFrame3 = (SimulatedTrajectoryFrame)CollectionsKt.lastOrNull(list7);
            if (simulatedTrajectoryFrame3 != null) {
               movementSimulationState = simulatedTrajectoryFrame3.getAlt();
               if (movementSimulationState != null) {
                  break label102;
               }
            }

            movementSimulationState = (MovementSimulationState)obj2;
         }

         MovementSimulationState movementSimulationState3 = (MovementSimulationState)movementSimulationState;
         if (Intrinsics.areEqual(movementSimulationState3.getVec3d(), ((MovementSimulationState)obj2).getVec3d()) && Intrinsics.areEqual(movementSimulationState3.getVec3dNext(), ((MovementSimulationState)obj2).getVec3dNext())) {
            Collection coll = list11;
            Iterable items5 = trajectoryRollout.getList();
            Collection coll2 = coll;
            boolean flag10 = false;
            Iterable items6 = items5;
            ArrayList list14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items5, 10));
            boolean flag11 = false;

            for (Object obj6 : items6) {
               FrameEdit frameEdit3 = (FrameEdit)obj6;
               ArrayList list15 = list14;
               boolean flag12 = false;
               list15.add(FrameEdit.compute(frameEdit3, num + frameEdit3.getInt(), null, 2, null));
            }

            List list16 = CollectionsKt.plus(coll2, list14);
            this.i = list7;
            this.j = list8;
            this.k = list16;
            return this.e.invoke()
               ? MotionPlanResult.Cancelled.bE
               : new MotionPlanResult.Success(
                  this.f.get(),
                  new TrajectoryPlan2(this.f.getLong(), this.c, this.b, list8, inputTape, list7, arg.getListNext(), list16),
                  arg.getAlt().getMain(),
                  arg.getAlt().getInt(),
                  this.g.getInt(),
                  ValueAnchor.computeList(arg.getAlt())
               );
         } else {
            num4 = this.count++;
            this.n = "replay from f" + num + " ended at " + movementSimulationState3.getVec3d() + ", the search at " + ((MovementSimulationState)obj2).getVec3d();
            return new MotionPlanResult.UnstableReplay("value-field tape left the searched trajectory: " + this.n);
         }
      } else {
         int num5 = this.count++;
         this.n = this.formatText(trajectoryRollout.getNext(), num);
         TrajectoryRolloutTermination trajectoryRolloutTermination = trajectoryRollout.getNext();
         SimulationEnvironmentException simulationEnvironmentException = (trajectoryRolloutTermination instanceof TrajectoryRolloutTermination.Rejected ? (TrajectoryRolloutTermination.Rejected)trajectoryRolloutTermination : null)
               != null
            ? (trajectoryRolloutTermination instanceof TrajectoryRolloutTermination.Rejected ? (TrajectoryRolloutTermination.Rejected)trajectoryRolloutTermination : null).getAlt()
            : null;
         if (simulationEnvironmentException instanceof UnsupportedBlockPhysicsException && ((UnsupportedBlockPhysicsException)simulationEnvironmentException).get().getAlt() == UnsupportedPhysicsKind.REFAux) {
            this.o = true;
         }

         return new MotionPlanResult.UnstableReplay("value-field tape did not reproduce: " + trajectoryRollout.getNext());
      }
   }

   public final String formatText(TrajectoryRolloutTermination arg, int i) {
      TrajectoryRolloutTermination trajectoryRolloutTermination = arg;
      String str;
      if (trajectoryRolloutTermination instanceof TrajectoryRolloutTermination.Blocked) {
         str = "unloaded section ("
            + ((TrajectoryRolloutTermination.Blocked)arg).getAlt().getIntMain()
            + ", "
            + ((TrajectoryRolloutTermination.Blocked)arg).getAlt().getInt()
            + ", "
            + ((TrajectoryRolloutTermination.Blocked)arg).getAlt().getIntNext()
            + ") at f"
            + (i + ((TrajectoryRolloutTermination.Blocked)arg).getInt())
            + ", replaying from f"
            + i;
      } else if (trajectoryRolloutTermination instanceof TrajectoryRolloutTermination.Rejected) {
         str = ((TrajectoryRolloutTermination.Rejected)arg).getAlt().getMessage()
            + " at f"
            + (i + ((TrajectoryRolloutTermination.Rejected)arg).getIntAlt())
            + ", replaying from f"
            + i;
      } else {
         if (!Intrinsics.areEqual(trajectoryRolloutTermination, TrajectoryRolloutTermination.Completed.REF)) {
            throw new NoWhenBranchMatchedException();
         }

         str = "a short replay from f" + i;
      }

      return str;
   }

   public final int computeInt(List<MovementSimulationInput> list, List<SimulatedTrajectoryFrame> list2, int i) {
      int num = Math.min(list.size(), Math.min(list2.size(), i));
      int num2 = 0;

      while (num2 < num && Intrinsics.areEqual(list.get(num2), ((SimulatedTrajectoryFrame)list2.get(num2)).get())) {
         num2++;
      }

      return num2;
   }

   public static final boolean matches(
      ArrayList arrayList, SnapshotSimulationEnvironment.TrackedSnapshotSimulationEnvironment arg, SimulatedTrajectoryFrame arg2
   ) {
      Intrinsics.checkNotNullParameter(arg2, "");
      arrayList.add(arg.getSet());
      return false;
   }
}
