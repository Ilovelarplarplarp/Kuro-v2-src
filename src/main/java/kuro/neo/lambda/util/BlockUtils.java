package kuro.neo.lambda.util;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.BlockState;
import net.minecraft.registry.tag.BlockTags;
import org.jetbrains.annotations.NotNull;

public final class BlockUtils {
   @NotNull
   public static final BlockUtils REF = new BlockUtils();

   public final boolean matches(@NotNull BlockState blockState) {
      Intrinsics.checkNotNullParameter(blockState, "");
      return blockState.isIn(BlockTags.FENCES) || blockState.isIn(BlockTags.FENCE_GATES);
   }
}
