package kuro.core.cache;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.MinecraftClient;

public final class CacheComponent implements EndTick {
   public static boolean flag;

   public static synchronized void update() {
      if (!flag) {
         flag = true;
         ClientTickEvents.END_CLIENT_TICK.register(new CacheComponent());
      }
   }

   public void onEndTick(MinecraftClient minecraftClient) {
      CacheComponent2.update();
   }
}
