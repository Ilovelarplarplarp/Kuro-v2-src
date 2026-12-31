package kuro.render.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;

public final class GuiComponent23 {
   public static final long aAe = 1500L;
   public static final double aAf = 10.0;
   public static int aAg = -1;
   public static long aAh = 0L;

   public static void apply(Entity entity) {
      if (entity == null) {
         update();
      } else {
         aAg = entity.getId();
         aAh = System.currentTimeMillis();
      }
   }

   public static Entity getEntity() {
      if (aAg == -1) {
         return null;
      }

      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.world != null && minecraftClient.player != null) {
         if (System.currentTimeMillis() - aAh > 1500L) {
            update();
            return null;
         }

         Entity entity2 = minecraftClient.world.getEntityById(aAg);
         if (entity2 != null && !entity2.isRemoved() && entity2.isAlive() && entity2 != minecraftClient.player && !(minecraftClient.player.distanceTo(entity2) > 10.0)) {
            return entity2;
         }

         update();
         return null;
      } else {
         update();
         return null;
      }
   }

   public static boolean matches(Entity entity) {
      return entity != null && entity.getId() == aAg;
   }

   public static void update() {
      aAg = -1;
      aAh = 0L;
   }
}
