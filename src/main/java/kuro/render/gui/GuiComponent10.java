package kuro.render.gui;

import java.lang.reflect.Field;
import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class GuiComponent10 {
   public static final Field aza = getField();

   public static float computeFloatAlt(Input input) {
      return input == null ? 0.0F : input.getMovementInput().y;
   }

   public static float computeFloat(Input input) {
      return input == null ? 0.0F : input.getMovementInput().x;
   }

   public static void apply(Input input) {
      if (input != null) {
         apply(input, PlayerInput.DEFAULT);
      }
   }

   public static void apply(Input input, PlayerInput playerInput) {
      if (input != null) {
         input.playerInput = playerInput == null ? PlayerInput.DEFAULT : playerInput;
         apply(input, computeVec2f(input.playerInput));
      }
   }

   public static Vec2f computeVec2f(PlayerInput playerInput) {
      if (playerInput == null) {
         return Vec2f.ZERO;
      }

      float fVal = computeFloat(playerInput.forward(), playerInput.backward());
      float fVal2 = computeFloat(playerInput.left(), playerInput.right());
      return new Vec2f(fVal2, fVal).normalize();
   }

   public static float computeFloat(boolean bl, boolean bl2) {
      return bl == bl2 ? 0.0F : (bl ? 1.0F : -1.0F);
   }

   public static void apply(Input input, Vec2f vec2f) {
      if (input != null && vec2f != null) {
         try {
            if (aza != null) {
               aza.set(input, vec2f);
            }
         } catch (IllegalAccessException illegalAccessException) {
         }
      }
   }

   public static Field getField() {
      try {
         Field field = Input.class.getDeclaredField("moveVector");
         field.setAccessible(true);
         return field;
      } catch (ReflectiveOperationException reflectiveOperationException) {
         try {
            for (Field field2 : Input.class.getDeclaredFields()) {
               if (field2.getType() == Vec2f.class) {
                  field2.setAccessible(true);
                  return field2;
               }
            }
         } catch (Exception err) {
         }

         return null;
      }
   }
}
