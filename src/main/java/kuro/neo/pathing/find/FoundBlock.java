package kuro.neo.pathing.find;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public final class FoundBlock {
   @NotNull
   public final BlockPos blockPos;
   @NotNull
   public final BlockSource ref;
   public final double value;

   public FoundBlock(@NotNull BlockPos blockPos, @NotNull BlockSource arg, double d) {
      super();
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(arg, "");
      this.blockPos = blockPos;
      this.ref = arg;
      this.value = d;
   }

   @NotNull
   public final BlockPos getBlockPos() {
      return this.blockPos;
   }

   @NotNull
   public final BlockSource get() {
      return this.ref;
   }

   public final double getDouble() {
      return this.value;
   }
}
