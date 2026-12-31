package kuro.neo.pathing.launch;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class Probed2<S> {
   public final S obj;
   @NotNull
   public final Function0<LongOpenHashSet> function0;

   public Probed2(S object, @NotNull Function0<? extends LongOpenHashSet> function0) {
      super();
      Intrinsics.checkNotNullParameter(function0, "");
      this.obj = (S)object;
      this.function0 = (Function0<LongOpenHashSet>)function0;
   }

   public final S getObject() {
      return this.obj;
   }

   @NotNull
   public final Function0<LongOpenHashSet> getFunction0() {
      return this.function0;
   }
}
