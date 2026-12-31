package kuro.neo.pathing.coarse;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.streaming.WorldEventBatch;
import org.jetbrains.annotations.NotNull;

public final class FieldEdges {
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final SimpleMoveLibrary refAlt;
   @NotNull
   public final CoarseEdgeCache refNext;

   public FieldEdges(@NotNull CoarseVoxelView arg, @NotNull SimpleMoveLibrary arg2, @NotNull List<Stance> list) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = new CoarseEdgeCache(this.ref.getAlt(), this.refAlt, list);
   }

   public FieldEdges(CoarseVoxelView arg, SimpleMoveLibrary arg2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, arg2, ((i & 4) != 0 ? CollectionsKt.emptyList() : list));
   }

   @NotNull
   public final CoarseValueField compute(@NotNull Stance arg, @NotNull FieldLabels arg2, long l) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return new CoarseValueField(this.ref, this.refAlt, arg, (st, sp) -> arg2.computeDouble(st, sp), st -> this.computeList(st), () -> computeLong(l));
   }

   public final void apply(@NotNull WorldEventBatch arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.refNext.apply(arg.getList(), false);
      this.refNext.apply(arg.getListAlt(), true);
   }

   public final List<CoarseEdge> computeList(Stance arg) {
      return this.refNext.computeListNext(arg);
   }

   public static final long computeLong(long l) {
      return l;
   }
}
