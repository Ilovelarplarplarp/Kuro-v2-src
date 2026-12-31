package kuro.neo.pathing.search;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class SearchTreeEdge {
   @NotNull
   public final Vec3d is;
   @NotNull
   public final Vec3d it;
   @NotNull
   public final SearchNodeRole iu;
   @NotNull
   public final List<Vec3d> iv;

   public SearchTreeEdge(@NotNull Vec3d vec3d, @NotNull Vec3d vec3d2, @NotNull SearchNodeRole arg, @NotNull List<? extends Vec3d> list) {
      super();
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(vec3d2, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.is = vec3d;
      this.it = vec3d2;
      this.iu = arg;
      this.iv = (List<Vec3d>)list;
   }

   @NotNull
   public final Vec3d getVec3d() {
      return this.is;
   }

   @NotNull
   public final Vec3d getVec3dAlt() {
      return this.it;
   }

   @NotNull
   public final SearchNodeRole get() {
      return this.iu;
   }

   @NotNull
   public final List<Vec3d> getList() {
      return this.iv;
   }
}
