package kuro.neo.pathing.rollout;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.world.snapshot.CellEdit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TrajectoryRollout {
   @NotNull
   public final MovementSimulationState ref;
   @NotNull
   public final List<SimulatedTrajectoryFrame> list;
   @NotNull
   public final TrajectoryRolloutTermination refAlt;
   @NotNull
   public final List<FrameEdit> listAlt;

   public TrajectoryRollout(
      @NotNull MovementSimulationState arg,
      @NotNull List<SimulatedTrajectoryFrame> list,
      @NotNull TrajectoryRolloutTermination arg2,
      @NotNull List<FrameEdit> list2
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list2, "");
      this.ref = arg;
      this.list = list;
      this.refAlt = arg2;
      this.listAlt = list2;
   }

   public TrajectoryRollout(
      MovementSimulationState arg, List list, TrajectoryRolloutTermination arg2, List list2, int i, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, list, arg2, ((i & 8) != 0 ? CollectionsKt.emptyList() : list2));
   }

   @NotNull
   public final MovementSimulationState get() {
      return this.ref;
   }

   @NotNull
   public final List<SimulatedTrajectoryFrame> getListNext() {
      return this.list;
   }

   @NotNull
   public final TrajectoryRolloutTermination getNext() {
      return this.refAlt;
   }

   @NotNull
   public final List<FrameEdit> getList() {
      return this.listAlt;
   }

   @NotNull
   public final List<CellEdit> computeList(int i) {
      Iterable items = this.listAlt;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list3 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         FrameEdit frameEdit = (FrameEdit)obj;
         boolean flag3 = false;
         if (frameEdit.getInt() < i) {
            list3.add(obj);
         }
      }

      items = list3;
      flag = false;
      items2 = items;
      list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      flag2 = false;

      for (Object obj2 : items2) {
         FrameEdit frameEdit2 = (FrameEdit)obj2;
         ArrayList list4 = list3;
         boolean flag4 = false;
         list4.add(frameEdit2.getAlt());
      }

      return list3;
   }

   @NotNull
   public final MovementSimulationState getSub() {
      SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)CollectionsKt.lastOrNull(this.list);
      if (simulatedTrajectoryFrame != null) {
         MovementSimulationState movementSimulationState = simulatedTrajectoryFrame.getAlt();
         if (movementSimulationState != null) {
            return movementSimulationState;
         }
      }

      return this.ref;
   }

   public final boolean check() {
      return this.refAlt == TrajectoryRolloutTermination.Completed.REF;
   }

   @NotNull
   public final MovementSimulationState getMain() {
      return this.ref;
   }

   @NotNull
   public final List<SimulatedTrajectoryFrame> getListMain() {
      return this.list;
   }

   @NotNull
   public final TrajectoryRolloutTermination getAlt() {
      return this.refAlt;
   }

   @NotNull
   public final List<FrameEdit> getListAlt() {
      return this.listAlt;
   }

   @NotNull
   public final TrajectoryRollout compute(
      @NotNull MovementSimulationState arg,
      @NotNull List<SimulatedTrajectoryFrame> list,
      @NotNull TrajectoryRolloutTermination arg2,
      @NotNull List<FrameEdit> list2
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list2, "");
      return new TrajectoryRollout(arg, list, arg2, list2);
   }

   public static TrajectoryRollout compute(
      TrajectoryRollout arg, MovementSimulationState arg2, List list, TrajectoryRolloutTermination arg3, List list2, int i, Object object
   ) {
      if ((i & 1) != 0) {
         arg2 = arg.ref;
      }

      if ((i & 2) != 0) {
         list = arg.list;
      }

      if ((i & 4) != 0) {
         arg3 = arg.refAlt;
      }

      if ((i & 8) != 0) {
         list2 = arg.listAlt;
      }

      return arg.compute(arg2, list, arg3, list2);
   }

   @NotNull
   @Override
   public String toString() {
      return "TrajectoryRollout(initialState=" + this.ref + ", frames=" + this.list + ", termination=" + this.refAlt + ", edits=" + this.listAlt + ")";
   }

   @Override
   public int hashCode() {
      int num = this.ref.hashCode();
      num = num * 31 + this.list.hashCode();
      num = num * 31 + this.refAlt.hashCode();
      return num * 31 + this.listAlt.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof TrajectoryRollout trajectoryRollout)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, trajectoryRollout.ref)) {
         return false;
      } else if (!Intrinsics.areEqual(this.list, trajectoryRollout.list)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.refAlt, trajectoryRollout.refAlt) ? false : Intrinsics.areEqual(this.listAlt, trajectoryRollout.listAlt);
      }
   }
}
