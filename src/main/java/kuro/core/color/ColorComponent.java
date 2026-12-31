package kuro.core.color;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import kuro.core.cfg.CfgComponent5;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent6;
import kuro.render.gui.GuiComponent18;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import org.lwjgl.system.Platform;
import org.lwjgl.system.windows.User32;

public final class ColorComponent {
   public static final ColorComponent REF = new ColorComponent();
   public static final Set<KeyBinding> SET = Collections.newSetFromMap(new IdentityHashMap<>());
   public static boolean flag = true;
   public static boolean flagAlt = Platform.get() == Platform.WINDOWS;

   public static void update() {
      ClientTickEvents.START_CLIENT_TICK.register(ColorComponent::applyMain);
      KuroEvent2.REF.applyAlt(REF);
   }

   @KuroEvent6
   public void apply(CfgComponent5 arg) {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      if (minecraftClient2.options != null && arg.checkAlt()) {
         for (KeyBinding keyBinding2 : compute(minecraftClient2)) {
            if (matches(keyBinding2)) {
               SET.add(keyBinding2);
            }
         }
      }
   }

   public static void applyMain(MinecraftClient minecraftClient) {
      boolean flag2 = minecraftClient.player == null || GuiComponent18.matches(minecraftClient) || !minecraftClient.isWindowFocused();
      if (!flag && flag2 && minecraftClient.options != null) {
         apply(minecraftClient);
      }

      if (flag && !flag2) {
         applyAlt(minecraftClient);
      }

      flag = flag2;
      if (!flag2) {
         applyNext(minecraftClient);
      }
   }

   public static void applyNext(MinecraftClient minecraftClient) {
      if (!SET.isEmpty()) {
         Iterator iter = SET.iterator();

         while (iter.hasNext()) {
            KeyBinding keyBinding2 = (KeyBinding)iter.next();
            if (!matches(keyBinding2)) {
               iter.remove();
               if (keyBinding2.isPressed() && !matches(minecraftClient, keyBinding2)) {
                  keyBinding2.setPressed(false);
               }
            }
         }
      }
   }

   public static void apply(MinecraftClient minecraftClient) {
      SET.clear();

      for (KeyBinding keyBinding2 : compute(minecraftClient)) {
         if (!matches(minecraftClient, keyBinding2) && keyBinding2.isPressed()) {
            keyBinding2.setPressed(false);
         }
      }
   }

   public static void applyAlt(MinecraftClient minecraftClient) {
      SET.clear();

      for (KeyBinding keyBinding2 : compute(minecraftClient)) {
         if (!matches(minecraftClient, keyBinding2)) {
            boolean flag2 = matches(keyBinding2);
            if (keyBinding2.isPressed() != flag2) {
               keyBinding2.setPressed(flag2);
            }

            if (flag2) {
               SET.add(keyBinding2);
            }
         }
      }
   }

   public static boolean matches(KeyBinding keyBinding) {
      if (!ColorComponent2.matches(keyBinding)) {
         return false;
      }

      Key key = ColorComponent2.computeKey(keyBinding);
      if (flagAlt && key != null && key.getCategory() != Type.MOUSE) {
         int num = computeInt(key.getCode());
         if (num < 0) {
            return true;
         }

         try {
            return (User32.GetAsyncKeyState(num) & '耀') != 0;
         } catch (Throwable err) {
            flagAlt = false;
            return true;
         }
      } else {
         return true;
      }
   }

   public static int computeInt(int i) {
      if ((i < 65 || i > 90) && (i < 48 || i > 57) && i != 32) {
         return switch (i) {
            case 258 -> 9;
            case 262 -> 39;
            case 263 -> 37;
            case 264 -> 40;
            case 265 -> 38;
            case 280 -> 20;
            case 340 -> 160;
            case 341 -> 162;
            case 342 -> 164;
            case 344 -> 161;
            case 345 -> 163;
            case 346 -> 165;
            default -> -1;
         };
      } else {
         return i;
      }
   }

   public static KeyBinding[] compute(MinecraftClient minecraftClient) {
      GameOptions gameOptions = minecraftClient.options;
      return new KeyBinding[]{gameOptions.forwardKey, gameOptions.backKey, gameOptions.leftKey, gameOptions.rightKey, gameOptions.jumpKey, gameOptions.sneakKey, gameOptions.sprintKey};
   }

   public static boolean matches(MinecraftClient minecraftClient, KeyBinding keyBinding) {
      GameOptions gameOptions = minecraftClient.options;
      return keyBinding == gameOptions.sneakKey && (Boolean)gameOptions.getSneakToggled().getValue()
         || keyBinding == gameOptions.sprintKey && (Boolean)gameOptions.getSprintToggled().getValue();
   }
}
