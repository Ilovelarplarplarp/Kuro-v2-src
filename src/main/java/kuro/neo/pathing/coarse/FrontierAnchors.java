package kuro.neo.pathing.coarse;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;

public final class FrontierAnchors {
   @NotNull
   public static final FrontierAnchors REF = new FrontierAnchors();

   public final boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.matchesAlt(arg2.getIntExtra(), arg2.getIntSub() - 1, arg2.getInt())
         && arg.matchesAlt(arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())
         && arg.matchesAlt(arg2.getIntExtra(), arg2.getIntSub() + 1, arg2.getInt());
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, @NotNull SimpleMoveLibrary arg2, @NotNull Stance arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      return this.matches(arg, arg3) && !arg2.matches(arg, arg3) && !DiveMovement.REF.matches(arg, arg3, arg3);
   }
}
