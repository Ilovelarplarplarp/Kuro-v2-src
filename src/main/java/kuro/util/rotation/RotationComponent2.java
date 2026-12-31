package kuro.util.rotation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

public final class RotationComponent2 {
   public static final AtomicLong AF = new AtomicLong();
   public static final AtomicLong AG = new AtomicLong();
   public static final AtomicLong AH = new AtomicLong();
   public static final AtomicLong AI = new AtomicLong();
   public static final Map<String, AtomicLong> AJ = new ConcurrentHashMap<>();

   public static void apply(Packet<?> packet) {
      AF.incrementAndGet();
      AJ.computeIfAbsent(packet.getClass().getSimpleName(), string -> new AtomicLong()).incrementAndGet();
      if (packet instanceof ClientTickEndC2SPacket) {
         AI.incrementAndGet();
      }

      if (packet instanceof PlayerMoveC2SPacket playerMoveC2SPacket) {
         AG.incrementAndGet();
         if (playerMoveC2SPacket.changesLook()) {
            AH.incrementAndGet();
         }
      }
   }

   public static long getLong() {
      return AF.get();
   }

   public static long getLongMain() {
      return AG.get();
   }

   public static long getLongNext() {
      return AH.get();
   }

   public static long getLongAlt() {
      return AI.get();
   }

   public static List<String> getList() {
      ArrayList list = new ArrayList<>(AJ.entrySet());
      AJ.clear();
      list.sort(Comparator.comparingLong(entry -> -((AtomicLong)((java.util.Map.Entry)entry).getValue()).get()));
      ArrayList list2 = new ArrayList();

      for (int num = 0; num < Math.min(6, list.size()); num++) {
         Entry mapEntry = (Entry)list.get(num);
         list2.add((String)mapEntry.getKey() + "=" + ((AtomicLong)mapEntry.getValue()).get());
      }

      return list2;
   }
}
