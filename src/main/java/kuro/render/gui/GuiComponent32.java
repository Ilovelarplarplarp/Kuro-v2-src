package kuro.render.gui;

import java.util.Collection;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.network.packet.Packet;

public final class GuiComponent32 {
   public static final Set<Packet<?>> azh = ConcurrentHashMap.newKeySet();

   public static boolean matches(Packet<?> packet) {
      return packet != null && azh.contains(packet);
   }

   public static boolean matchesAlt(Packet<?> packet) {
      return packet != null && azh.add(packet);
   }

   public static void applyAlt(Packet<?> packet) {
      if (packet != null) {
         azh.remove(packet);
      }
   }

   public static void apply(Packet<?> packet) {
      if (packet != null) {
         matchesAlt(packet);

         try {
            GuiComponent12.apply(packet);
         } finally {
            applyAlt(packet);
         }
      }
   }

   public static void apply(Collection<? extends Packet<?>> collection) {
      if (collection != null && !collection.isEmpty()) {
         for (Packet packet2 : collection) {
            apply(packet2);
         }
      }
   }
}
