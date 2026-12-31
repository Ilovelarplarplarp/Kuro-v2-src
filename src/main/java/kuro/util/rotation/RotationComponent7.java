package kuro.util.rotation;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RotationComponent7 {
   public static final Logger AU = LoggerFactory.getLogger("NeoPathfinder");
   public static long longVal = 0L;
   public static long AV = 0L;
   public static long AW = 0L;
   public static long AX = 0L;
   public static int count = 0;
   public static int AY = 0;
   public static int AZ = 0;
   public static long Ba = 0L;
   public static long Bb = 0L;
   public static long Bc = 0L;
   public static long Bd = 0L;
   public static long Be = 0L;
   public static long Bf = 0L;
   public static long Bg = getLong();
   public static long Bh = getLongAlt();

   public static void update() {
      longVal = System.nanoTime();
      if (AV != 0L) {
         long longVal2 = longVal - AV;
         if (longVal2 > AW) {
            AW = longVal2;
         }

         if (longVal2 < 5000000L) {
            if (++AY > AZ) {
               AZ = AY;
            }
         } else {
            AY = 1;
         }
      }
   }

   public static void apply(long l) {
      if (l > Ba) {
         Ba = l;
      }
   }

   public static void updateAlt() {
      long longVal2 = System.nanoTime();
      long longVal3 = longVal2 - longVal;
      if (longVal3 > AX) {
         AX = longVal3;
      }

      AV = longVal2;
      if (++count >= 100) {
         if (Bb == 0L) {
            Bb = longVal2;
            Bc = RotationComponent2.getLong();
            Bd = RotationComponent2.getLongMain();
            Be = RotationComponent2.getLongNext();
            Bf = RotationComponent2.getLongAlt();
            AX = 0L;
            AW = 0L;
            AZ = 0;
            Ba = 0L;
            count = 0;
         } else {
            Bb = longVal2;
            Bg = getLong();
            Bh = getLongAlt();
            AX = 0L;
            AW = 0L;
            AZ = 0;
            Ba = 0L;
            count = 0;
         }
      }
   }

   public static long getLong() {
      long longVal2 = 0L;

      for (GarbageCollectorMXBean garbageCollectorMXBean : ManagementFactory.getGarbageCollectorMXBeans()) {
         long longVal3 = garbageCollectorMXBean.getCollectionTime();
         if (longVal3 > 0L) {
            longVal2 += longVal3;
         }
      }

      return longVal2;
   }

   public static long getLongAlt() {
      long longVal2 = 0L;

      for (GarbageCollectorMXBean garbageCollectorMXBean : ManagementFactory.getGarbageCollectorMXBeans()) {
         long longVal3 = garbageCollectorMXBean.getCollectionCount();
         if (longVal3 > 0L) {
            longVal2 += longVal3;
         }
      }

      return longVal2;
   }

   public static int getInt() {
      int num = 0;

      for (Thread thread : Thread.getAllStackTraces().keySet()) {
         if (thread.getName().startsWith("NeoPathfinder-")) {
            num++;
         }
      }

      return num;
   }
}
