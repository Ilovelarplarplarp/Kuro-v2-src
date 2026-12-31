package kuro.render.gl;

import java.lang.reflect.Method;
import net.minecraft.entity.effect.StatusEffect;

public final class GlComponent {
   public static volatile Method method = null;

   public static boolean matches(StatusEffect statusEffect) {
      if (statusEffect == null) {
         return false;
      }

      if (method == null) {
         try {
            method = StatusEffect.class.getMethod("isInstantaneous");
         } catch (NoSuchMethodException noSuchMethodException) {
            try {
               method = StatusEffect.class.getMethod("isInstantenous");
            } catch (Throwable err) {
            }
         } catch (Throwable err2) {
         }
      }

      if (method != null) {
         try {
            return (Boolean)method.invoke(statusEffect);
         } catch (Throwable err3) {
         }
      }

      return false;
   }
}
