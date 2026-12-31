package kuro.neo.pathing.world.snapshot;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;

public final class BlockPhysicsSampler {
   @NotNull
   public final BlockView uC;
   @NotNull
   public final BlockPhysicsTable uD;
   @NotNull
   public final Mutable uE;

   public BlockPhysicsSampler(@NotNull BlockView blockView, @NotNull HazardRules arg) {
      super();
      Intrinsics.checkNotNullParameter(blockView, "");
      Intrinsics.checkNotNullParameter(arg, "");
      this.uC = blockView;
      this.uD = BlockPhysicsTable.uF.compute(arg);
      this.uE = new Mutable();
   }

   public BlockPhysicsSampler(BlockView blockView, HazardRules arg, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(blockView, ((i & 2) != 0 ? HazardRules.vl.get() : arg));
   }

   @NotNull
   public final SnapshotBlockPhysics compute(int i, int j, int k) {
      Mutable mutPos = this.uE.set(i, j, k);
      Intrinsics.checkNotNullExpressionValue(mutPos, "");
      Mutable mutPos2 = mutPos;
      BlockPhysicsTable blockPhysicsTable = this.uD;
      BlockState state = this.uC.getBlockState((BlockPos)mutPos2);
      Intrinsics.checkNotNullExpressionValue(state, "");
      return blockPhysicsTable.compute(state, this.uC, (BlockPos)mutPos2);
   }
}
