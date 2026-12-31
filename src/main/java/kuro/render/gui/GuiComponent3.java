package kuro.render.gui;

import java.lang.reflect.Field;
import kuro.core.world.WorldComponent;
import kuro.mixin.KeyBindingAccessor2;
import kuro.render.gl.GlComponent3;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;

public final class GuiComponent3 {
   public static final MinecraftClient aze = MinecraftClient.getInstance();

   public static Key computeKey(KeyBinding keyBinding) {
      if (keyBinding == null) {
         return null;
      }

      try {
         return ((KeyBindingAccessor2)keyBinding).getKey();
      } catch (Throwable err) {
         try {
            Field field = KeyBinding.class.getDeclaredField("key");
            field.setAccessible(true);
            return (Key)field.get(keyBinding);
         } catch (Exception err2) {
            return null;
         }
      }
   }

   public static void applySub(KeyBinding keyBinding) {
      if (keyBinding != null) {
         try {
            ((KeyBindingAccessor2)keyBinding).setClickCount(0);
         } catch (Throwable err) {
            try {
               Field field = KeyBinding.class.getDeclaredField("clickCount");
               field.setAccessible(true);
               field.setInt(keyBinding, 0);
            } catch (Exception err2) {
            }
         }
      }
   }

   public static void apply(KeyBinding keyBinding) {
      if (keyBinding != null) {
         try {
            KeyBindingAccessor2 keyBindingAccessor2 = (KeyBindingAccessor2)keyBinding;
            keyBindingAccessor2.setClickCount(keyBindingAccessor2.getClickCount() + 1);
            keyBinding.setPressed(true);
            keyBinding.setPressed(false);
         } catch (Throwable err) {
            try {
               Field field = KeyBinding.class.getDeclaredField("clickCount");
               field.setAccessible(true);
               field.setInt(keyBinding, field.getInt(keyBinding) + 1);
               keyBinding.setPressed(true);
               keyBinding.setPressed(false);
            } catch (Exception err2) {
            }
         }
      }
   }

   public static void applyMain(KeyBinding keyBinding) {
      if (keyBinding != null) {
         try {
            KeyBindingAccessor2 keyBindingAccessor2 = (KeyBindingAccessor2)keyBinding;
            keyBindingAccessor2.setClickCount(keyBindingAccessor2.getClickCount() + 1);
         } catch (Throwable err) {
            try {
               Field field = KeyBinding.class.getDeclaredField("clickCount");
               field.setAccessible(true);
               field.setInt(keyBinding, field.getInt(keyBinding) + 1);
            } catch (Exception err2) {
            }
         }
      }
   }

   public static boolean matchesAlt(int i) {
      if (i == -1 || i == -1) {
         return false;
      } else if (aze.getWindow() == null) {
         return false;
      } else {
         long longVal = aze.getWindow().getHandle();
         if (longVal == 0L) {
            return false;
         } else if (i >= 1000 && i < 1008) {
            return GlComponent3.computeInt(longVal, i - 1000) == 1;
         } else {
            return i < 8 ? GlComponent3.computeInt(longVal, i) == 1 : GlComponent3.computeIntAlt(longVal, i) == 1;
         }
      }
   }

   public static boolean matches(int i) {
      if (i == -1 || i == -1) {
         return false;
      }

      if (aze.getWindow() == null) {
         return false;
      }

      long longVal = aze.getWindow().getHandle();
      return longVal == 0L ? false : GlComponent3.matchesAlt(longVal, i);
   }

   public static String formatText(int i) {
      return WorldComponent.formatText(i);
   }

   public static int computeInt(String string) {
      if (string != null && !string.trim().isEmpty()) {
         String str = string.trim().toUpperCase();
         if (!str.equals("NONE") && !str.equals("UNKNOWN")) {
            if (str.length() == 1) {
               char ch = str.charAt(0);
               if (ch >= 'A' && ch <= 'Z') {
                  return 65 + (ch - 65);
               }

               if (ch >= '0' && ch <= '9') {
                  return 48 + (ch - 48);
               }
            }
            return switch (str) {
               case "SPACE" -> {
                  byte byteVal = 32;
                  yield byteVal;
               }
               case "LSHIFT", "L-SHIFT", "SHIFT" -> {
                  short shortVal = 340;
                  yield shortVal;
               }
               case "RSHIFT", "R-SHIFT" -> {
                  short shortVal2 = 344;
                  yield shortVal2;
               }
               case "LCTRL", "L-CTRL", "CTRL", "CONTROL" -> {
                  short shortVal3 = 341;
                  yield shortVal3;
               }
               case "RCTRL", "R-CTRL" -> {
                  short shortVal4 = 345;
                  yield shortVal4;
               }
               case "LALT", "L-ALT", "ALT" -> {
                  short shortVal5 = 342;
                  yield shortVal5;
               }
               case "RALT", "R-ALT" -> {
                  short shortVal6 = 346;
                  yield shortVal6;
               }
               case "TAB" -> {
                  short shortVal7 = 258;
                  yield shortVal7;
               }
               case "ENTER", "RETURN" -> {
                  short shortVal8 = 257;
                  yield shortVal8;
               }
               case "ESC", "ESCAPE" -> {
                  short shortVal9 = 256;
                  yield shortVal9;
               }
               case "BACKSPACE" -> {
                  short shortVal10 = 259;
                  yield shortVal10;
               }
               case "DEL", "DELETE" -> {
                  short shortVal11 = 261;
                  yield shortVal11;
               }
               case "INS", "INSERT" -> {
                  short shortVal12 = 260;
                  yield shortVal12;
               }
               case "HOME" -> {
                  short shortVal13 = 268;
                  yield shortVal13;
               }
               case "END" -> {
                  short shortVal14 = 269;
                  yield shortVal14;
               }
               case "PGUP", "PAGE_UP" -> {
                  short shortVal15 = 266;
                  yield shortVal15;
               }
               case "PGDN", "PAGE_DOWN" -> {
                  short shortVal16 = 267;
                  yield shortVal16;
               }
               case "UP" -> {
                  short shortVal17 = 265;
                  yield shortVal17;
               }
               case "DOWN" -> {
                  short shortVal18 = 264;
                  yield shortVal18;
               }
               case "LEFT" -> {
                  short shortVal19 = 263;
                  yield shortVal19;
               }
               case "RIGHT" -> {
                  short shortVal20 = 262;
                  yield shortVal20;
               }
               case "CAPS", "CAPSLOCK" -> {
                  short shortVal21 = 280;
                  yield shortVal21;
               }
               case "F1" -> {
                  short shortVal22 = 290;
                  yield shortVal22;
               }
               case "F2" -> {
                  short shortVal23 = 291;
                  yield shortVal23;
               }
               case "F3" -> {
                  short shortVal24 = 292;
                  yield shortVal24;
               }
               case "F4" -> {
                  short shortVal25 = 293;
                  yield shortVal25;
               }
               case "F5" -> {
                  short shortVal26 = 294;
                  yield shortVal26;
               }
               case "F6" -> {
                  short shortVal27 = 295;
                  yield shortVal27;
               }
               case "F7" -> {
                  short shortVal28 = 296;
                  yield shortVal28;
               }
               case "F8" -> {
                  short shortVal29 = 297;
                  yield shortVal29;
               }
               case "F9" -> {
                  short shortVal30 = 298;
                  yield shortVal30;
               }
               case "F10" -> {
                  short shortVal31 = 299;
                  yield shortVal31;
               }
               case "F11" -> {
                  short shortVal32 = 300;
                  yield shortVal32;
               }
               case "F12" -> {
                  short shortVal33 = 301;
                  yield shortVal33;
               }
               case "LCLICK", "MOUSE1" -> {
                  byte byteVal2 = 0;
                  yield byteVal2;
               }
               case "RCLICK", "MOUSE2" -> {
                  byte byteVal3 = 1;
                  yield byteVal3;
               }
               case "MCLICK", "MOUSE3" -> {
                  byte byteVal4 = 2;
                  yield byteVal4;
               }
               case "M4", "MOUSE4" -> {
                  byte byteVal5 = 3;
                  yield byteVal5;
               }
               case "M5", "MOUSE5" -> {
                  byte byteVal6 = 4;
                  yield byteVal6;
               }
               default -> {
                  if (str.startsWith("KEY-")) {
                     try {
                        yield Integer.parseInt(str.substring(4));
                     } catch (NumberFormatException numberFormatException) {
                     }
                  }
                  yield -1;
               }
            };
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static boolean matchesNext(int i) {
      return matchesAlt(i);
   }

   public static void applyAlt(KeyBinding keyBinding) {
      apply(keyBinding);
   }

   public static void applyNext(KeyBinding keyBinding) {
      applySub(keyBinding);
   }

   public static int computeIntAlt(String string) {
      return computeInt(string);
   }

   public static String formatTextAlt(int i) {
      return formatText(i);
   }
}
