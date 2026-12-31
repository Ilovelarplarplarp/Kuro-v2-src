package kuro.core.color;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kuro.core.event.EventComponent2;
import kuro.render.gl.GlComponent3;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;

public final class ColorComponent2 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final Field FIELD = computeField(Key.class);
   public static final Field FIELDAlt = computeField("clickCount");

   public static Field computeField(Class<?> class_) {
      for (Field field : KeyBinding.class.getDeclaredFields()) {
         if (!Modifier.isStatic(field.getModifiers()) && field.getType() == class_) {
            field.setAccessible(true);
            return field;
         }
      }

      return null;
   }

   public static Field computeField(String string) {
      try {
         Field field = KeyBinding.class.getDeclaredField(string);
         field.setAccessible(true);
         return field;
      } catch (ReflectiveOperationException reflectiveOperationException) {
         return null;
      }
   }

   public static Key computeKey(KeyBinding keyBinding) {
      if (keyBinding != null && FIELD != null) {
         try {
            return (Key)FIELD.get(keyBinding);
         } catch (IllegalAccessException illegalAccessException) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean matches(KeyBinding keyBinding) {
      Key key2 = computeKey(keyBinding);
      return key2 != null && key2 != InputUtil.UNKNOWN_KEY ? matches(key2) : false;
   }

   public static boolean matches(Key key) {
      if (key != null && key != InputUtil.UNKNOWN_KEY && MC.getWindow() != null) {
         long longVal = MC.getWindow().getHandle();
         if (longVal == 0L) {
            return false;
         } else {
            int num = key.getCode();
            if (num < 0) {
               return false;
            } else {
               return key.getCategory() == Type.MOUSE
                  ? GlComponent3.computeInt(longVal, GlComponent3.computeIntAlt(num)) == 1
                  : GlComponent3.computeIntAlt(longVal, GlComponent3.computeIntNext(num)) == 1;
            }
         }
      } else {
         return false;
      }
   }

   public static void apply(KeyBinding keyBinding, boolean bl, boolean bl2) {
      if (keyBinding != null) {
         keyBinding.setPressed(bl);
         if (bl2) {
            apply(keyBinding);
         }
      }
   }

   public static void apply(KeyBinding keyBinding, boolean bl) {
      apply(keyBinding, bl, true);
   }

   public static void apply(KeyBinding keyBinding) {
      Key key2 = computeKey(keyBinding);
      if (key2 != null) {
         KeyBinding.onKeyPressed(key2);
      }
   }

   public static void applyAlt(KeyBinding keyBinding) {
      EventComponent2.REFAlt.updateNext();
      apply(keyBinding);
   }

   public static int computeInt(KeyBinding keyBinding) {
      if (keyBinding != null && FIELDAlt != null) {
         try {
            return FIELDAlt.getInt(keyBinding);
         } catch (IllegalAccessException illegalAccessException) {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public static void applyNext(KeyBinding keyBinding) {
      if (keyBinding != null && FIELDAlt != null) {
         try {
            FIELDAlt.setInt(keyBinding, 0);
         } catch (IllegalAccessException illegalAccessException) {
         }
      }
   }
}
