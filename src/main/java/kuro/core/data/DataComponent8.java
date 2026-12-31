package kuro.core.data;

import java.lang.reflect.Method;
import kuro.core.pool.Scaffold;
import kuro.core.util.UtilComponent4;
import kuro.mixin.ClientWorldAccessor;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import net.minecraft.client.world.ClientWorld;

public final class DataComponent8 {
   public static Scaffold get() {
      return RegistryComponent.REF == null ? null : RegistryComponent.REF.compute(Scaffold.class);
   }

   public static boolean checkAlt() {
      Scaffold scaffold = get();
      return scaffold != null && scaffold.check_36();
   }

   public static int computeInt(ClientWorld clientWorld) {
      if (clientWorld == null) {
         return 0;
      }

      if (clientWorld instanceof ClientWorldAccessor clientWorldAccessor) {
         try {
            return clientWorldAccessor.kuro$getBlockStatePredictionHandler().getSequence();
         } catch (Throwable err) {
         }
      }

      try {
         Method method = ClientWorld.class.getDeclaredMethod("getBlockStatePredictionHandler");
         method.setAccessible(true);
         Object obj = method.invoke(clientWorld);
         Method method2 = obj.getClass().getMethod("currentSequence");
         return (Integer)method2.invoke(obj);
      } catch (Throwable err2) {
         return 0;
      }
   }

   public static boolean check() {
      if (RegistryComponent.REF == null) {
         return false;
      }

      RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(UtilComponent4.class);
      return registryComponent4 != null && registryComponent4.check_36();
   }
}
