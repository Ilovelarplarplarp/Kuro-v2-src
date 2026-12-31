package kuro.neo.pathing.search;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class SearchTreeView {
   @NotNull
   public final List<SearchTreeNode> iy;
   @NotNull
   public final List<SearchTreeEdge> iz;

   public SearchTreeView(@NotNull List<SearchTreeNode> list, @NotNull List<SearchTreeEdge> list2) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      this.iy = list;
      this.iz = list2;
   }

   @NotNull
   public final List<SearchTreeNode> getList() {
      return this.iy;
   }

   @NotNull
   public final List<SearchTreeEdge> getListAlt() {
      return this.iz;
   }
}
