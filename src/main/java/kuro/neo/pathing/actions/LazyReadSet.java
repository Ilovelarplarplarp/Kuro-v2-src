package kuro.neo.pathing.actions;

import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.AbstractSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.VoxelPos;
import org.jetbrains.annotations.NotNull;

public final class LazyReadSet extends AbstractSet<VoxelPos> {
   @NotNull
   public final Lazy lazy;

   public LazyReadSet(@NotNull Function0<? extends Set<VoxelPos>> function0) {
      super();
      Intrinsics.checkNotNullParameter(function0, "");
      this.lazy = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, function0);
   }

   public final Set<VoxelPos> getSet() {
      Lazy lazy2 = this.lazy;
      return (Set<VoxelPos>)lazy2.getValue();
   }

   public int getSize() {
      return this.getSet().size();
   }

   @NotNull
   public Iterator<VoxelPos> iterator() {
      return this.getSet().iterator();
   }

   public boolean matches(@NotNull VoxelPos arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.getSet().contains(arg);
   }

   public final boolean contains(Object object) {
      return !(object instanceof VoxelPos) ? false : this.matches((VoxelPos)object);
   }
}
