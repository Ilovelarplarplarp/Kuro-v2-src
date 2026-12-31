package kuro.neo.pathing.execution;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.search.PublishedPath2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ImprovementArbiter {
   @NotNull
   public static final ImprovementArbiter REF = new ImprovementArbiter();

   @NotNull
   public final ImprovementArbiter.Verdict compute(
      @Nullable PublishedPath2 arg, @Nullable Integer integer, boolean bl, @NotNull PublishedPath2 arg2, boolean bl2
   ) {
      Intrinsics.checkNotNullParameter(arg2, "");
      if (arg != null && integer != null) {
         if (arg2.getInt() <= arg.getInt()) {
            return new ImprovementArbiter.Verdict.Keep("publication is older than the running tape");
         } else if (bl) {
            return ImprovementArbiter.Verdict.DeferForObservation.REF;
         } else if (integer > arg2.getAlt().get().getInt()) {
            return new ImprovementArbiter.Verdict.Keep("improvement is shorter than the walk so far");
         } else if (!bl2 && arg2.check() && arg2.getIntSub() <= integer) {
            return new ImprovementArbiter.Verdict.Keep("partial publication has no unexecuted progress anchor");
         } else {
            return this.matches(arg, arg2, integer)
               ? new ImprovementArbiter.Verdict.Keep(bl2 ? "repair diverges behind the cursor" : "improvement diverges behind the cursor")
               : new ImprovementArbiter.Verdict.Adopt(integer);
         }
      } else {
         return ImprovementArbiter.Verdict.BeginFresh.REF;
      }
   }

   public static ImprovementArbiter.Verdict compute(
      ImprovementArbiter arg, PublishedPath2 arg2, Integer integer, boolean bl, PublishedPath2 arg3, boolean bl2, int i, Object object
   ) {
      if ((i & 16) != 0) {
         bl2 = false;
      }

      return arg.compute(arg2, integer, bl, arg3, bl2);
   }

   public final boolean matches(PublishedPath2 arg, PublishedPath2 arg2, int i) {
      Iterable items = (Iterable)RangesKt.until(0, i);
      boolean flag = false;
      boolean flag2;
      if (items instanceof Collection && ((Collection)items).isEmpty()) {
         flag2 = false;
      } else {
         Iterator iter = items.iterator();

         while (iter.hasNext()) {
            int num = ((IntIterator)iter).nextInt();
            int num2 = num;
            boolean flag3 = false;
            if (!Intrinsics.areEqual(arg.getAlt().get().compute(num2), arg2.getAlt().get().compute(num2))) {
               return true;
            }
         }

         flag2 = false;
      }

      return flag2;
   }

   public sealed interface Verdict
      permits ImprovementArbiter.Verdict.Adopt,
      ImprovementArbiter.Verdict.BeginFresh,
      ImprovementArbiter.Verdict.DeferForObservation,
      ImprovementArbiter.Verdict.Keep {
      final class Adopt implements ImprovementArbiter.Verdict {
         public final int count;

         public Adopt(int i) {
            this.count = i;
         }

         public final int getIntAlt() {
            return this.count;
         }

         public final int getInt() {
            return this.count;
         }

         @NotNull
         public final ImprovementArbiter.Verdict.Adopt compute(int i) {
            return new ImprovementArbiter.Verdict.Adopt(i);
         }

         public static ImprovementArbiter.Verdict.Adopt compute(ImprovementArbiter.Verdict.Adopt arg, int i, int j, Object object) {
            if ((j & 1) != 0) {
               i = arg.count;
            }

            return arg.compute(i);
         }

         @NotNull
         @Override
         public String toString() {
            return "Adopt(frame=" + this.count + ")";
         }

         @Override
         public int hashCode() {
            return Integer.hashCode(this.count);
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else {
               return !(object instanceof ImprovementArbiter.Verdict.Adopt adopt) ? false : this.count == adopt.count;
            }
         }
      }

      final class BeginFresh implements ImprovementArbiter.Verdict {
         @NotNull
         public static final ImprovementArbiter.Verdict.BeginFresh REF = new ImprovementArbiter.Verdict.BeginFresh();

         @NotNull
         @Override
         public String toString() {
            return "BeginFresh";
         }

         @Override
         public int hashCode() {
            return 1132669105;
         }

         @Override
         public boolean equals(@Nullable Object object) {
            return this == object ? true : object instanceof ImprovementArbiter.Verdict.BeginFresh;
         }
      }

      final class DeferForObservation implements ImprovementArbiter.Verdict {
         @NotNull
         public static final ImprovementArbiter.Verdict.DeferForObservation REF = new ImprovementArbiter.Verdict.DeferForObservation();

         @NotNull
         @Override
         public String toString() {
            return "DeferForObservation";
         }

         @Override
         public int hashCode() {
            return 1858123401;
         }

         @Override
         public boolean equals(@Nullable Object object) {
            return this == object ? true : object instanceof ImprovementArbiter.Verdict.DeferForObservation;
         }
      }

      final class Keep implements ImprovementArbiter.Verdict {
         @NotNull
         public final String text;

         public Keep(@NotNull String string) {
            super();
            Intrinsics.checkNotNullParameter(string, "");
            this.text = string;
         }

         @NotNull
         public final String getTextAlt() {
            return this.text;
         }

         @NotNull
         public final String getText() {
            return this.text;
         }

         @NotNull
         public final ImprovementArbiter.Verdict.Keep compute(@NotNull String string) {
            Intrinsics.checkNotNullParameter(string, "");
            return new ImprovementArbiter.Verdict.Keep(string);
         }

         public static ImprovementArbiter.Verdict.Keep compute(ImprovementArbiter.Verdict.Keep arg, String string, int i, Object object) {
            if ((i & 1) != 0) {
               string = arg.text;
            }

            return arg.compute(string);
         }

         @NotNull
         @Override
         public String toString() {
            return "Keep(reason=" + this.text + ")";
         }

         @Override
         public int hashCode() {
            return this.text.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else {
               return !(object instanceof ImprovementArbiter.Verdict.Keep adopt) ? false : Intrinsics.areEqual(this.text, adopt.text);
            }
         }
      }
   }
}
