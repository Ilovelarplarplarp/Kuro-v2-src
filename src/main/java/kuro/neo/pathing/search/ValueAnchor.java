package kuro.neo.pathing.search;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

public final class ValueAnchor {
   public static final List<LegTouch> computeListAlt(ValueAnchor3 arg) {
      return CollectionsKt.asReversed(
         SequencesKt.toList(
            SequencesKt.map(SequencesKt.filter(SequencesKt.generateSequence(arg, ValueAnchor::compute), ValueAnchor::matches), ValueAnchor::computeAlt)
         )
      );
   }

   public static final ValueAnchor3 compute(ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getSub();
   }

   public static final boolean matches(ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.checkAlt();
   }

   public static final LegTouch computeAlt(ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new LegTouch(arg.getInt(), arg.getMain());
   }

   public static final List computeList(ValueAnchor3 arg) {
      return computeListAlt(arg);
   }
}
