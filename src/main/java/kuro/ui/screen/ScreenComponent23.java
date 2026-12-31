package kuro.ui.screen;

import java.lang.ref.WeakReference;

public final class ScreenComponent23 {
   public static WeakReference<Object> agv = new WeakReference<>(null);
   public static long agw;
   public static long agx;
   public static Double agy;

   public static synchronized void apply(Object object, long l, long m) {
      if (agv.get() != object || l <= agw || m <= agx) {
         agv = new WeakReference<>(object);
         agy = null;
      } else if (agx != 0L) {
         agy = Math.clamp((l - agw) * 1.0E9 / (m - agx), 0.0, 20.0);
      }

      agw = l;
      agx = m;
   }

   public static synchronized Double computeDouble(Object object, long l) {
      return agv.get() == object && l - agx < 10000000000L ? agy : null;
   }
}
