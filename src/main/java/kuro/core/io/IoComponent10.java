package kuro.core.io;

import net.minecraft.entity.player.PlayerEntity;

public final class IoComponent10 {
   public static volatile IoComponent10.Contract ref;

   public static void applyAlt(IoComponent10.Contract arg) {
      ref = arg;
   }

   public static void apply(IoComponent10.Contract arg) {
      if (ref == arg) {
         ref = null;
      }
   }

   public static IoComponent10.Contract get() {
      return ref;
   }

   public interface Contract {
      boolean check();

      boolean matches(PlayerEntity playerEntity, boolean bl);
   }
}
