package kuro.neo.pathing.coarse;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SharedEdges {
   @NotNull
   public final List<Stance> list;
   @NotNull
   public final ArrayList<CoarsePlanner> listAlt;
   @Nullable
   public CoarseEdgeCache ref;

   public SharedEdges(@NotNull List<Stance> list) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      this.list = list;
      this.listAlt = new ArrayList<>();
   }

   @NotNull
   public final CoarseEdgeCache compute(@NotNull CoarseVoxelView arg, @NotNull SimpleMoveLibrary arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      CoarseEdgeCache coarseEdgeCache = this.ref;
      if (this.ref == null) {
         CoarseEdgeCache coarseEdgeCache2 = new CoarseEdgeCache(arg.getAlt(), arg2, this.list);
         CoarseEdgeCache coarseEdgeCache3 = coarseEdgeCache2;
         boolean flag = false;
         this.ref = coarseEdgeCache3;
         coarseEdgeCache = coarseEdgeCache2;
      }

      return coarseEdgeCache;
   }

   public final void applyAlt(@NotNull CoarsePlanner arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.listAlt.add(arg);
   }

   public final void apply(@NotNull CoarsePlanner arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.listAlt.remove(arg);
   }

   public final void update() {
      this.listAlt.clear();
      this.ref = null;
   }

   public final void apply(@NotNull List<CellBox> list, int i, boolean bl) {
      Intrinsics.checkNotNullParameter(list, "");
      Iterator<CoarsePlanner> iter = this.listAlt.iterator();
      Intrinsics.checkNotNullExpressionValue(iter, "");
      Iterator iter2 = iter;

      while (iter2.hasNext()) {
         CoarsePlanner coarsePlanner = (CoarsePlanner)iter2.next();
         Intrinsics.checkNotNullExpressionValue(coarsePlanner, "");
         coarsePlanner.apply(list, bl);
      }

      if (this.ref != null) {
         this.ref.apply(list, bl);
      }

      Iterator iter3 = this.listAlt.iterator();
      Intrinsics.checkNotNullExpressionValue(iter3, "");
      iter2 = iter3;

      while (iter2.hasNext()) {
         CoarsePlanner coarsePlanner2 = (CoarsePlanner)iter2.next();
         Intrinsics.checkNotNullExpressionValue(coarsePlanner2, "");
         coarsePlanner2.apply(i);
      }
   }

   public final void apply(@NotNull Iterable<Stance> iterable, @NotNull CoarsePlanner arg) {
      Intrinsics.checkNotNullParameter(iterable, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Iterator<CoarsePlanner> iter = this.listAlt.iterator();
      Intrinsics.checkNotNullExpressionValue(iter, "");
      Iterator iter2 = iter;

      while (iter2.hasNext()) {
         CoarsePlanner coarsePlanner = (CoarsePlanner)iter2.next();
         Intrinsics.checkNotNullExpressionValue(coarsePlanner, "");
         if (coarsePlanner != arg) {
            coarsePlanner.apply(iterable);
         }
      }
   }
}
