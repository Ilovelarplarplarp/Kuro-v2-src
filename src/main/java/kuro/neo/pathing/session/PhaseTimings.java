package kuro.neo.pathing.session;

import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PhaseTimings {
   public final long of = System.nanoTime();
   @NotNull
   public final LinkedHashMap<String, Long> og = new LinkedHashMap<>();
   @Nullable
   public volatile String oh;

   @Nullable
   public final String getText() {
      return this.oh;
   }

   public final <T> T computeObject(@NotNull String string, @NotNull Function0<? extends T> function0) {
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(function0, "");
      long longVal = System.nanoTime();
      this.oh = string;

      try {
         return (T)function0.invoke();
      } finally {
         this.oh = null;
         this.og.merge(string, System.nanoTime() - longVal, (a, b) -> (Long)a + (Long)b);
      }
   }

   public final long getLong() {
      return (System.nanoTime() - this.of) / 1000000L;
   }

   @NotNull
   @Override
   public String toString() {
      Set set = this.og.entrySet();
      Intrinsics.checkNotNullExpressionValue(set, "");
      return CollectionsKt.joinToString(set, ", ", "", "; total " + this.getLong() + " ms", -1, "...", PhaseTimings::computeCharSequence);
   }

   public static final Long computeLong(Function2 function2, Object object, Object object2) {
      return (Long)function2.invoke(object, object2);
   }

   public static final CharSequence computeCharSequence(Entry entry) {
      Intrinsics.checkNotNullParameter(entry, "");
      Object obj = entry.getKey();
      Intrinsics.checkNotNullExpressionValue(obj, "");
      String str = (String)obj;
      obj = entry.getValue();
      Intrinsics.checkNotNullExpressionValue(obj, "");
      Long longObj = (Long)obj;
      return str + " " + longObj / 1000000L + " ms";
   }
}
