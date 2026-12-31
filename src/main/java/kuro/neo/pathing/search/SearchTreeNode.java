package kuro.neo.pathing.search;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class SearchTreeNode {
   @NotNull
   public final Vec3d iw;
   @NotNull
   public final SearchNodeRole ix;

   public SearchTreeNode(@NotNull Vec3d vec3d, @NotNull SearchNodeRole arg) {
      super();
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(arg, "");
      this.iw = vec3d;
      this.ix = arg;
   }

   @NotNull
   public final Vec3d getVec3d() {
      return this.iw;
   }

   @NotNull
   public final SearchNodeRole get() {
      return this.ix;
   }
}
