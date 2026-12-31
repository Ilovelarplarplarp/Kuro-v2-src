package kuro.core.stats;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class StatsComponent {
   public static final Set<Block> SET = new HashSet<>();

   public static boolean matches(BlockState blockState) {
      return blockState != null && SET.contains(blockState.getBlock());
   }

   public static boolean matches(Block block) {
      return block != null && SET.contains(block);
   }

   public static Set<Block> getSet() {
      return Collections.unmodifiableSet(SET);
   }

   static {
      SET.add(Blocks.TUFF_BRICKS);

      for (Block block2 : Registries.BLOCK) {
         Identifier id = Registries.BLOCK.getId(block2);
         if (id != null) {
            String str = id.getPath();
            if (str.equals("waxed_copper_block")
               || str.equals("waxed_copper")
               || str.equals("waxed_oxidized_copper")
               || str.equals("waxed_exposed_copper")
               || str.equals("waxed_weathered_copper")
               || str.startsWith("waxed_cut_copper")
               || str.startsWith("waxed_chiseled_copper")) {
               SET.add(block2);
            }
         }
      }
   }
}
