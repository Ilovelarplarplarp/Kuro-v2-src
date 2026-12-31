package kuro.neo.pathing.world.streaming;

import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class EntityObstacles {
   @NotNull
   public final LongOpenHashSet yM = new LongOpenHashSet();
   @NotNull
   public volatile long[] longValArray = new long[0];

   @NotNull
   public final long[] get() {
      return this.longValArray;
   }

   public final boolean matches(long l) {
      return this.yM.contains(l);
   }

   public final void apply(@NotNull LongOpenHashSet longOpenHashSet) {
      Intrinsics.checkNotNullParameter(longOpenHashSet, "");
      if (!Intrinsics.areEqual(longOpenHashSet, this.yM)) {
         this.yM.clear();
         this.yM.addAll((LongCollection)longOpenHashSet);
         long[] longValArr = this.yM.toLongArray();
         Intrinsics.checkNotNullExpressionValue(longValArr, "");
         this.longValArray = longValArr;
      }
   }
}
