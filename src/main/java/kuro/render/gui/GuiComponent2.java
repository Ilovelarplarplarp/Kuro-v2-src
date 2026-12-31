package kuro.render.gui;

import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public final class GuiComponent2 {
   public static final MinecraftClient axM = MinecraftClient.getInstance();

   public static boolean matchesAlt(BlockPos blockPos) {
      if (axM.world == null) {
         return false;
      }

      BlockState state = axM.world.getBlockState(blockPos);
      return !state.isOf(Blocks.OBSIDIAN) && !state.isOf(Blocks.BEDROCK) ? false : matches(blockPos);
   }

   public static boolean matches(BlockPos blockPos) {
      if (axM.world == null) {
         return false;
      }

      BlockPos blockPos2 = blockPos.up();
      if (!axM.world.getBlockState(blockPos2).isAir()) {
         return false;
      }

      double dVal = blockPos2.getX();
      double dVal2 = blockPos2.getY();
      double dVal3 = blockPos2.getZ();
      List list = axM.world.getOtherEntities((Entity)null, new Box(dVal, dVal2, dVal3, dVal + 1.0, dVal2 + 2.0, dVal3 + 1.0));
      return list.isEmpty();
   }
}
