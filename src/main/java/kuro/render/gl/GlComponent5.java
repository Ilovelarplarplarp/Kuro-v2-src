package kuro.render.gl;

import java.lang.reflect.Method;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;

public final class GlComponent5 {
   public static volatile Method method = null;
   public static volatile boolean flag = false;
   public static volatile Method methodAlt = null;
   public static volatile boolean flagAlt = false;

   public static void apply(LivingEntity livingEntity, Hand hand) {
      if (livingEntity != null && hand != null) {
         try {
            Method method2 = method;
            if (!flag) {
               flag = true;

               try {
                  Class cls = Class.forName("net.minecraft.world.item.component.SwingAnimation");
                  Object obj = cls.getField("DEFAULT").get(null);
                  method = LivingEntity.class.getMethod("swing", Hand.class, cls, boolean.class);
                  method.invoke(livingEntity, hand, obj, false);
                  return;
               } catch (ClassNotFoundException | NoSuchMethodException | NoSuchFieldException noSuchFieldException) {
                  method = null;
               }
            } else if (method2 != null) {
               method2.invoke(livingEntity, hand, method2.getParameterTypes()[1].getField("DEFAULT").get(null), false);
               return;
            }
         } catch (Throwable err) {
         }

         try {
            livingEntity.swingHand(hand);
         } catch (Throwable err2) {
         }
      }
   }

   public static float computeFloat(LivingEntity livingEntity) {
      return livingEntity == null ? 0.0F : livingEntity.handSwingTicks;
   }

   public static boolean matches(LivingEntity livingEntity) {
      if (livingEntity == null) {
         return false;
      }

      try {
         return livingEntity.handSwinging;
      } catch (Throwable err) {
         try {
            Method method2 = methodAlt;
            if (!flagAlt) {
               flagAlt = true;
               method2 = LivingEntity.class.getMethod("isSwinging");
               methodAlt = method2;
            }

            if (method2 != null && method2.invoke(livingEntity) instanceof Boolean flagObj) {
               return flagObj;
            }
         } catch (Throwable err2) {
         }

         return false;
      }
   }
}
