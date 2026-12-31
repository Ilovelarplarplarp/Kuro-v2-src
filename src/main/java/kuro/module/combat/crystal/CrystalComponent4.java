package kuro.module.combat.crystal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.Entity;

public final class CrystalComponent4 {
   public static final long LONGVAL = 750L;
   public static final Map<Integer, Long> MAP = new ConcurrentHashMap<>();
   public static volatile int count;
   public static volatile long longVal;

   public static void apply(int i) {
      longVal++;
      if (i > count) {
         count = i;
      }
   }

   public static int getIntAlt() {
      return count;
   }

   public static long getLong() {
      return longVal;
   }

   public static int getInt() {
      return count + 1;
   }

   public static void apply(Entity entity) {
      if (entity != null) {
         applyAlt(entity.getId());
      }
   }

   public static void applyAlt(int i) {
      if (i >= 0) {
         MAP.put(i, System.currentTimeMillis() + 750L);
      }
   }

   public static boolean matches(Entity entity) {
      if (entity == null) {
         return false;
      } else {
         Long longObj = MAP.get(entity.getId());
         if (longObj == null) {
            return false;
         } else if (System.currentTimeMillis() > longObj) {
            MAP.remove(entity.getId());
            return false;
         } else {
            return true;
         }
      }
   }

   public static void update() {
      MAP.clear();
      count = 0;
      longVal = 0L;
   }
}
