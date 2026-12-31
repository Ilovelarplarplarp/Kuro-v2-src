package kuro.core.stats;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.passive.PolarBearEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.ChunkPos;

public final class StatsComponent3 {
   public static Map<ChunkPos, StatsComponent4> computeMap(Iterable<Entity> iterable) {
      HashMap map = new HashMap();
      if (iterable == null) {
         return map;
      }

      for (Entity entity2 : iterable) {
         if (entity2 != null) {
            ChunkPos chunkPos2 = new ChunkPos(entity2.getBlockPos());
            StatsComponent4 statsComponent4 = (StatsComponent4)map.computeIfAbsent(chunkPos2, chunkPos -> new StatsComponent4());
            if (entity2 instanceof ItemEntity && entity2.getY() < 0.0) {
               statsComponent4.count++;
            }

            if (entity2 instanceof PolarBearEntity) {
               statsComponent4.countAlt += 3;
            }

            if (!(entity2 instanceof PlayerEntity)) {
               statsComponent4.countNext++;
            }
         }
      }

      return map;
   }
}
