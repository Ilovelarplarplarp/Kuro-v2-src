package kuro.neo.pathing.search;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class CandidatePath {
   @NotNull
   public final List<Vec3d> list;
   public final boolean a;

   public CandidatePath(@NotNull List<? extends Vec3d> list, boolean bl) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      this.list = (List<Vec3d>)list;
      this.a = bl;
   }

   @NotNull
   public final List<Vec3d> getList() {
      return this.list;
   }

   public final boolean check() {
      return this.a;
   }
}
