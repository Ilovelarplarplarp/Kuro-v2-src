package kuro.neo.pathing.physics;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BubbleColumnBlock;
import net.minecraft.block.PointedDripstoneBlock;
import net.minecraft.block.enums.Thickness;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BubbleColumn2 {
   public static final double computeDouble(@NotNull BlockState blockState) {
      Intrinsics.checkNotNullParameter(blockState, "");
      return blockState.isOf(Blocks.SLIME_BLOCK) ? 1.0 : (blockState.getBlock() instanceof BedBlock ? 0.66F : 0.0);
   }

   @Nullable
   public static final BubbleColumn compute(@NotNull BlockState blockState) {
      Intrinsics.checkNotNullParameter(blockState, "");
      return !blockState.isOf(Blocks.BUBBLE_COLUMN) ? null : ((Boolean)blockState.get((Property)BubbleColumnBlock.DRAG) ? BubbleColumn.REFAlt : BubbleColumn.REF);
   }

   @NotNull
   public static final FallRule computeAlt(@NotNull BlockState blockState) {
      Intrinsics.checkNotNullParameter(blockState, "");
      return blockState.isOf(Blocks.HAY_BLOCK) || blockState.isOf(Blocks.HONEY_BLOCK)
         ? FallRule.REF.getNext()
         : (
            blockState.getBlock() instanceof BedBlock
               ? FallRule.REF.get()
               : (
                  blockState.isOf(Blocks.SLIME_BLOCK)
                     ? FallRule.REF.getSub()
                     : (
                        blockState.isOf(Blocks.FARMLAND)
                           ? FallRule.REF.getMain()
                           : (
                              blockState.isOf(Blocks.POINTED_DRIPSTONE)
                                    && blockState.get((Property)PointedDripstoneBlock.VERTICAL_DIRECTION) == Direction.UP
                                    && blockState.get((Property)PointedDripstoneBlock.THICKNESS) == Thickness.TIP
                                 ? FallRule.REF.getAlt()
                                 : FallRule.REF.getExtra()
                           )
                     )
               )
         );
   }
}
