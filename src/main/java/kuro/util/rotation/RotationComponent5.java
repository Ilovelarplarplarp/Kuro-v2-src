package kuro.util.rotation;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kuro.mixin.KeyBindingAccessor;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class RotationComponent5 {
   public static final MinecraftClient AK = MinecraftClient.getInstance();
   public static final KeyBinding[] AL = new KeyBinding[]{
      AK.options.attackKey,
      AK.options.useKey,
      AK.options.backKey,
      AK.options.forwardKey,
      AK.options.leftKey,
      AK.options.rightKey,
      AK.options.jumpKey,
      AK.options.sneakKey,
      AK.options.sprintKey
   };
   public static final KeyBinding[] AM = new KeyBinding[]{
      AK.options.backKey, AK.options.forwardKey, AK.options.leftKey, AK.options.rightKey, AK.options.jumpKey
   };
   public static final Map<KeyBinding, Integer> AN = ImmutableMap.of(
      AK.options.forwardKey, 0, AK.options.leftKey, 90, AK.options.backKey, 180, AK.options.rightKey, -90
   );

   public static void updateNext() {
      KeyBinding.onKeyPressed(((KeyBindingAccessor)AK.options.useKey).getBoundKey());
   }

   public static void updateAlt() {
      KeyBinding.onKeyPressed(((KeyBindingAccessor)AK.options.attackKey).getBoundKey());
   }

   public static void updateMain() {
      KeyBinding.onKeyPressed(((KeyBindingAccessor)AK.options.pickItemKey).getBoundKey());
   }

   public static void apply(KeyBinding keyBinding) {
      if (GuiComponent18.computeScreen(AK) == null) {
         KeyBinding.setKeyPressed(((KeyBindingAccessor)keyBinding).getBoundKey(), true);
      }
   }

   public static void apply(KeyBinding keyBinding, boolean bl) {
      if (bl && GuiComponent18.computeScreen(AK) != null && keyBinding != null) {
         applyAlt(keyBinding, false);
      } else {
         applyAlt(keyBinding, bl);
      }
   }

   public static void applyAlt(KeyBinding keyBinding, boolean bl) {
      if (keyBinding != null) {
         Key key = ((KeyBindingAccessor)keyBinding).getBoundKey();
         if (bl) {
            if (!keyBinding.isPressed()) {
               KeyBinding.setKeyPressed(key, true);
            }
         } else if (keyBinding.isPressed()) {
            KeyBinding.setKeyPressed(key, false);
         }
      }
   }

   public static void update() {
      apply(false);
   }

   public static void apply(boolean bl) {
      applyAlt(AK.options.forwardKey, false);
      applyAlt(AK.options.backKey, false);
      applyAlt(AK.options.rightKey, false);
      applyAlt(AK.options.leftKey, false);
      if (!bl) {
         applyAlt(AK.options.attackKey, false);
         applyAlt(AK.options.useKey, false);
      }

      applyAlt(AK.options.sneakKey, false);
      applyAlt(AK.options.jumpKey, false);
      applyAlt(AK.options.sprintKey, false);
   }

   public static void apply(boolean bl, KeyBinding... keyBindings) {
      applyAlt(keyBindings);

      for (KeyBinding keyBinding2 : keyBindings) {
         if (keyBinding2 != null) {
            applyAlt(keyBinding2, true);
         }
      }

      if (bl) {
         applyAlt(AK.options.attackKey, true);
      }
   }

   public static void apply(KeyBinding... keyBindings) {
      applyAlt(keyBindings);

      for (KeyBinding keyBinding2 : keyBindings) {
         if (keyBinding2 != null) {
            applyAlt(keyBinding2, true);
         }
      }
   }

   public static void applyAlt(KeyBinding... keyBindings) {
      for (KeyBinding keyBinding2 : AL) {
         if (keyBinding2 != null && !matches(keyBindings, keyBinding2) && keyBinding2.isPressed()) {
            applyAlt(keyBinding2, false);
         }
      }
   }

   public static boolean matches(KeyBinding[] keyBindings, KeyBinding keyBinding) {
      if (keyBinding == null) {
         return false;
      }

      Key key = ((KeyBindingAccessor)keyBinding).getBoundKey();

      for (KeyBinding keyBinding2 : keyBindings) {
         if (keyBinding2 != null && ((KeyBindingAccessor)keyBinding2).getBoundKey().getCode() == key.getCode()) {
            return true;
         }
      }

      return false;
   }

   public static boolean check() {
      for (KeyBinding keyBinding2 : AM) {
         if (keyBinding2 != null && keyBinding2.isPressed()) {
            return false;
         }
      }

      return true;
   }

   public static KeyBinding[] get() {
      KeyBinding[] keyBindingArr = new KeyBinding[AL.length];
      int num = 0;

      for (KeyBinding keyBinding2 : AL) {
         if (keyBinding2 != null && keyBinding2.isPressed()) {
            keyBindingArr[num] = keyBinding2;
            num++;
         }
      }

      return keyBindingArr;
   }

   public static List<KeyBinding> computeListAlt(Vec3d vec3d, Vec3d vec3d2) {
      ArrayList list2 = new ArrayList();
      double[] dValArr = new double[]{vec3d.x - vec3d2.x, vec3d.z - vec3d2.z};
      float fVal = (float)(MathHelper.atan2(dValArr[0], -dValArr[1]) * (180.0 / Math.PI));
      float fVal2 = RotationComponent6.computeFloat(fVal - AK.player.getYaw()) * -1.0F;
      AN.forEach((keyBinding, integer) -> {
         if (Math.abs(integer.intValue() - fVal2) < 67.5 || Math.abs(integer.intValue() - (fVal2 + 360.0)) < 67.5) {
            list2.add(keyBinding);
         }
      });
      return list2;
   }

   public static List<KeyBinding> computeList(float f) {
      ArrayList list2 = new ArrayList();
      f = RotationComponent6.computeFloat(f - AK.player.getYaw()) * -1.0F;
      float fVal = f;
      AN.forEach((keyBinding, integer) -> {
         if (Math.abs(integer.intValue() - fVal) < 67.5 || Math.abs(integer.intValue() - (fVal + 360.0)) < 67.5) {
            list2.add(keyBinding);
         }
      });
      return list2;
   }

   public static List<KeyBinding> computeList(List<KeyBinding> list) {
      ArrayList list2 = new ArrayList();
      list.forEach(keyBinding -> {
         if (keyBinding == AK.options.forwardKey) {
            list2.add(AK.options.backKey);
         } else if (keyBinding == AK.options.leftKey) {
            list2.add(AK.options.rightKey);
         } else if (keyBinding == AK.options.backKey) {
            list2.add(AK.options.leftKey);
         } else if (keyBinding == AK.options.rightKey) {
            list2.add(AK.options.forwardKey);
         }
      });
      return list2;
   }

   public static List<KeyBinding> computeList(Vec3d vec3d, Vec3d vec3d2) {
      return computeList(computeListAlt(vec3d, vec3d2));
   }
}
