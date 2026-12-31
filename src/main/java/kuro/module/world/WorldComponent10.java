package kuro.module.world;

import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.Map;

public final class WorldComponent10 {
   public final Map<Long, ArrayDeque<Long>> map = new LinkedHashMap<>();

   public static boolean matches(String string) {
      return string.equals("minecraft:block.piston.extend")
         || string.equals("minecraft:block.piston.contract")
         || string.equals("minecraft:block.chest.open")
         || string.equals("minecraft:block.barrel.open")
         || string.equals("minecraft:block.shulker_box.open")
         || string.equals("minecraft:block.dispenser.dispense")
         || string.equals("minecraft:block.dispenser.launch");
   }

   public void apply(long l, long m) {
      ArrayDeque arrayDeque2 = this.map.get(l);
      if (arrayDeque2 == null) {
         if (this.map.size() >= 1024) {
            this.map.remove(this.map.keySet().iterator().next());
         }

         arrayDeque2 = new ArrayDeque();
         this.map.put(l, arrayDeque2);
      }

      if (arrayDeque2.isEmpty() || (Long)arrayDeque2.peekLast() < m) {
         if (arrayDeque2.size() >= 301) {
            arrayDeque2.removeFirst();
         }

         arrayDeque2.addLast(m);
      }
   }

   public void apply(long l, int i) {
      this.map.values().removeIf(arrayDeque -> {
         while (!arrayDeque.isEmpty() && l - arrayDeque.peekFirst() >= i) {
            arrayDeque.removeFirst();
         }

         return arrayDeque.isEmpty();
      });
   }

   public int computeInt(long l) {
      ArrayDeque arrayDeque2 = this.map.get(l);
      return arrayDeque2 == null ? 0 : arrayDeque2.size();
   }

   public void update() {
      this.map.clear();
   }
}
