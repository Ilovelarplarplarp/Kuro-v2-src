package kuro.neo.pathing.search;

import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlanSegment2 {
   @Nullable
   public static final Integer computeInteger(@NotNull List<? extends PlanSegment> list, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(list, "");
      List list2 = list;
      boolean flag = false;
      ListIterator listIterator2 = list2.listIterator(list2.size());

      Object obj;
      while (true) {
         if (!listIterator2.hasPrevious()) {
            obj = null;
            break;
         }

         Object obj2 = listIterator2.previous();
         PlanSegment planSegment = (PlanSegment)obj2;
         boolean flag2 = false;
         if (planSegment.getAlt().checkNext() && planSegment.getIntNext() < i && planSegment.getIntNext() >= j + k) {
            obj = obj2;
            break;
         }
      }

      return (PlanSegment)obj != null ? ((PlanSegment)obj).getIntNext() : null;
   }
}
