package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.launch.BounceSolution;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public final class ChainEdge {
   public final int count;
   public final int countAlt;
   public final int countNext;
   public final double value;
   @NotNull
   public final BounceSolution ref;
   @NotNull
   public final Function0<LongOpenHashSet> function0;
   @NotNull
   public final Lazy lazy;

   public ChainEdge(int i, int j, int k, double d, @NotNull BounceSolution arg, @NotNull Function0<? extends LongOpenHashSet> function0) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(function0, "");
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
      this.value = d;
      this.ref = arg;
      this.function0 = (Function0<LongOpenHashSet>)function0;
      this.lazy = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> computeHashSet(this));
   }

   public final int getIntNext() {
      return this.count;
   }

   public final int getIntAlt() {
      return this.countAlt;
   }

   public final int getInt() {
      return this.countNext;
   }

   public final double getDouble() {
      return this.value;
   }

   @NotNull
   public final BounceSolution get() {
      return this.ref;
   }

   @NotNull
   public final Set<VoxelPos> getSet() {
      Lazy lazy2 = this.lazy;
      return (Set<VoxelPos>)lazy2.getValue();
   }

   public static final HashSet computeHashSet(ChainEdge arg) {
      Iterable items = (Iterable)arg.function0.invoke();
      HashSet set = new HashSet();
      boolean flag = false;

      for (Object obj : items) {
         Long longObj = (Long)obj;
         HashSet set2 = set;
         boolean flag2 = false;
         Intrinsics.checkNotNull(longObj);
         set2.add(new VoxelPos(BlockPos.unpackLongX(longObj), BlockPos.unpackLongY(longObj), BlockPos.unpackLongZ(longObj)));
      }

      return set;
   }
}
