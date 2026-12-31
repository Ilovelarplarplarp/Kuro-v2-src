package kuro.neo.pathing.graph;

import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LongGraph {
   @NotNull
   public final LongEdgeProvider ref;
   @NotNull
   public final LongEdgeProvider refAlt;
   @Nullable
   public final ValuedEdgeProvider refNext;
   @Nullable
   public final FilteredEdgeProvider refMain;
   @Nullable
   public final RelevantEdgeProvider refSub;

   public LongGraph(
      @NotNull LongEdgeProvider arg,
      @NotNull LongEdgeProvider arg2,
      @Nullable ValuedEdgeProvider arg3,
      @Nullable FilteredEdgeProvider arg4,
      @Nullable RelevantEdgeProvider arg5
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.refMain = arg4;
      this.refSub = arg5;
   }

   public LongGraph(
      LongEdgeProvider arg,
      LongEdgeProvider arg2,
      ValuedEdgeProvider arg3,
      FilteredEdgeProvider arg4,
      RelevantEdgeProvider arg5,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, ((i & 2) != 0 ? arg : arg2), ((i & 4) != 0 ? null : arg3), ((i & 8) != 0 ? null : arg4), ((i & 16) != 0 ? null : arg5));
   }

   @NotNull
   public final EdgeList compute(long l) {
      EdgeList edgeList = new EdgeList(0, 1, null);
      EdgeList edgeList2 = edgeList;
      boolean flag = false;
      this.ref.edges(l, edgeList2);
      return edgeList.get();
   }

   @NotNull
   public final EdgeList computeAlt(long l, @NotNull EdgeList arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      arg.update();
      this.ref.edges(l, arg);
      return arg.get();
   }

   @NotNull
   public final EdgeList compute(long l, @NotNull EdgeList arg, @NotNull LongToDoubleFunction longToDoubleFunction) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(longToDoubleFunction, "");
      if (this.refNext == null) {
         return this.computeAlt(l, arg);
      }

      ValuedEdgeProvider valuedEdgeProvider = this.refNext;
      arg.update();
      valuedEdgeProvider.edges(l, arg, longToDoubleFunction);
      return arg.get();
   }

   @NotNull
   public final EdgeList compute(long l, @NotNull EdgeList arg, @NotNull EdgeRelevance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (this.refSub == null) {
         return this.compute(l, arg);
      }

      RelevantEdgeProvider relevantEdgeProvider = this.refSub;
      arg.update();
      relevantEdgeProvider.edges(l, arg, arg2);
      return arg.get();
   }

   @NotNull
   public final EdgeList compute(long l, @NotNull EdgeList arg, @NotNull LongPredicate longPredicate) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(longPredicate, "");
      if (this.refMain == null) {
         return this.compute(l, arg);
      }

      FilteredEdgeProvider filteredEdgeProvider = this.refMain;
      arg.update();
      filteredEdgeProvider.edges(l, arg, longPredicate);
      return arg.get();
   }

   @NotNull
   public final EdgeList compute(long l, @NotNull EdgeList arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      arg.update();
      this.refAlt.edges(l, arg);
      return arg.get();
   }
}
