package kuro.core.util;

import java.lang.reflect.Field;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.entity.LivingEntity;

public final class UtilComponent10 extends RegistryComponent4 {
   public static Field field;
   public static boolean flag;

   public UtilComponent10() {
      super("No Jump Delay", "Removes the delay between jumps", RegistryMode.REFNext);
   }

   public static Field getField() {
      if (flag) {
         return field;
      }

      flag = true;

      for (Field field2 : LivingEntity.class.getDeclaredFields()) {
         if (field2.getType() == int.class && field2.getName().equals("noJumpDelay")) {
            field2.setAccessible(true);
            field = field2;
            break;
         }
      }

      return field;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         Field field2 = getField();
         if (field2 != null) {
            try {
               field2.setInt(this.mc.player, 0);
            } catch (Throwable err) {
            }
         }
      }
   }
}
