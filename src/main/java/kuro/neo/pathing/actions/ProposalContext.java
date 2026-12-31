package kuro.neo.pathing.actions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;

public final class ProposalContext {
   @NotNull
   public final BodyState ref;
   @NotNull
   public final List<CoarseEdge> list;
   @NotNull
   public final MotionConstraints refAlt;
   @NotNull
   public final CoarseVoxelView refNext;
   @NotNull
   public final SteeringField refMain;

   public ProposalContext(
      @NotNull BodyState arg, @NotNull List<CoarseEdge> list, @NotNull MotionConstraints arg2, @NotNull CoarseVoxelView arg3, @NotNull SteeringField arg4
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      this.ref = arg;
      this.list = list;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.refMain = arg4;
   }

   @NotNull
   public final BodyState getNext() {
      return this.ref;
   }

   @NotNull
   public final List<CoarseEdge> getList() {
      return this.list;
   }

   @NotNull
   public final MotionConstraints getMain() {
      return this.refAlt;
   }

   @NotNull
   public final CoarseVoxelView get() {
      return this.refNext;
   }

   @NotNull
   public final SteeringField getAlt() {
      return this.refMain;
   }
}
