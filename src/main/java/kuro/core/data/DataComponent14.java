package kuro.core.data;

import java.lang.reflect.Field;
import kuro.module.combat.AutoPotModule;
import kuro.module.registry.RegistryComponent;

public final class DataComponent14 {
   public static int getInt() {
      if (RegistryComponent.REF == null) {
         return -1;
      }

      AutoPotModule autoPotModule = RegistryComponent.REF.compute(AutoPotModule.class);
      if (autoPotModule == null) {
         return -1;
      }

      try {
         Field field = AutoPotModule.class.getDeclaredField("k4b04acc7bd1349a6");
         field.setAccessible(true);
         int num = field.getInt(autoPotModule);
         field.setInt(autoPotModule, -1);
         return num;
      } catch (Throwable err) {
         return -1;
      }
   }
}
