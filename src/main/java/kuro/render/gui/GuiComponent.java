package kuro.render.gui;

import java.lang.reflect.Method;
import net.fabricmc.loader.api.FabricLoader;

public final class GuiComponent {
   public static Boolean aAu = null;

   public static boolean checkAlt() {
      if (aAu != null) {
         return aAu;
      }

      if (FabricLoader.getInstance().isModLoaded("vulkanmod")) {
         aAu = true;
         return true;
      }

      try {
         Class cls = Class.forName("com.mojang.blaze3d.systems.RenderSystem");
         Method method = cls.getMethod("getDevice");
         Object obj = method.invoke(null);
         if (obj != null) {
            String str = obj.getClass().getName().toLowerCase();
            if (str.contains("vulkan")) {
               aAu = true;
               return true;
            }

            try {
               Method method2 = obj.getClass().getMethod("getBackend");
               Object obj2 = method2.invoke(obj);
               if (obj2 != null && obj2.getClass().getName().toLowerCase().contains("vulkan")) {
                  aAu = true;
                  return true;
               }
            } catch (NoSuchMethodException noSuchMethodException) {
            }
         }
      } catch (Throwable err) {
      }

      aAu = false;
      return false;
   }

   public static boolean check() {
      return !checkAlt();
   }
}
