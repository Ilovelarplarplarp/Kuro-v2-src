package kuro.render.gl;

import java.lang.reflect.Method;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;

public final class GlComponent3 {
   public static final int COUNT = 1;
   public static final int COUNTAlt = 0;
   public static final int COUNTNext = 2;
   public static final int COUNTMain = 1;
   public static final int COUNTSub = 2;
   public static final int COUNTExtra = 4;
   public static final int COUNTCore = 8;
   public static final int COUNTAux = 0;
   public static final int COUNT_8 = 1;
   public static final int COUNT_9 = 2;
   public static final int COUNT_10 = 3;
   public static final int COUNT_11 = 4;
   public static final int COUNT_12 = 5;
   public static final int COUNT_13 = 6;
   public static final int COUNT_14 = 7;
   public static final int COUNT_15 = 0;
   public static final int COUNT_16 = 1;
   public static final int COUNT_17 = 2;
   public static final int COUNT_18 = -1;
   public static final int COUNT_19 = 32;
   public static final int COUNT_20 = 39;
   public static final int COUNT_21 = 44;
   public static final int COUNT_22 = 45;
   public static final int COUNT_23 = 46;
   public static final int COUNT_24 = 47;
   public static final int COUNT_25 = 48;
   public static final int COUNT_26 = 49;
   public static final int COUNT_27 = 50;
   public static final int COUNT_28 = 51;
   public static final int COUNT_29 = 52;
   public static final int COUNT_30 = 53;
   public static final int COUNT_31 = 54;
   public static final int COUNT_32 = 55;
   public static final int COUNT_33 = 56;
   public static final int COUNT_34 = 57;
   public static final int COUNT_35 = 59;
   public static final int COUNT_36 = 61;
   public static final int COUNT_37 = 65;
   public static final int COUNT_38 = 66;
   public static final int COUNT_39 = 67;
   public static final int COUNT_40 = 68;
   public static final int COUNT_41 = 69;
   public static final int COUNT_42 = 70;
   public static final int COUNT_43 = 71;
   public static final int COUNT_44 = 72;
   public static final int COUNT_45 = 73;
   public static final int COUNT_46 = 74;
   public static final int COUNT_47 = 75;
   public static final int COUNT_48 = 76;
   public static final int COUNT_49 = 77;
   public static final int COUNT_50 = 78;
   public static final int COUNT_51 = 79;
   public static final int COUNT_52 = 80;
   public static final int COUNT_53 = 81;
   public static final int COUNT_54 = 82;
   public static final int COUNT_55 = 83;
   public static final int COUNT_56 = 84;
   public static final int COUNT_57 = 85;
   public static final int COUNT_58 = 86;
   public static final int COUNT_59 = 87;
   public static final int COUNT_60 = 88;
   public static final int COUNT_61 = 89;
   public static final int COUNT_62 = 90;
   public static final int COUNT_63 = 91;
   public static final int COUNT_64 = 92;
   public static final int COUNT_65 = 93;
   public static final int COUNT_66 = 96;
   public static final int COUNT_67 = 161;
   public static final int COUNT_68 = 162;
   public static final int COUNT_69 = 256;
   public static final int COUNT_70 = 257;
   public static final int COUNT_71 = 258;
   public static final int COUNT_72 = 259;
   public static final int COUNT_73 = 260;
   public static final int COUNT_74 = 261;
   public static final int COUNT_75 = 262;
   public static final int COUNT_76 = 263;
   public static final int COUNT_77 = 264;
   public static final int COUNT_78 = 265;
   public static final int COUNT_79 = 266;
   public static final int COUNT_80 = 267;
   public static final int COUNT_81 = 268;
   public static final int COUNT_82 = 269;
   public static final int COUNT_83 = 280;
   public static final int COUNT_84 = 281;
   public static final int COUNT_85 = 282;
   public static final int COUNT_86 = 283;
   public static final int COUNT_87 = 284;
   public static final int COUNT_88 = 290;
   public static final int COUNT_89 = 291;
   public static final int COUNT_90 = 292;
   public static final int COUNT_91 = 293;
   public static final int COUNT_92 = 294;
   public static final int COUNT_93 = 295;
   public static final int COUNT_94 = 296;
   public static final int COUNT_95 = 297;
   public static final int COUNT_96 = 298;
   public static final int COUNT_97 = 299;
   public static final int COUNT_98 = 300;
   public static final int COUNT_99 = 301;
   public static final int COUNT_100 = 302;
   public static final int COUNT_101 = 303;
   public static final int COUNT_102 = 304;
   public static final int COUNT_103 = 305;
   public static final int COUNT_104 = 306;
   public static final int COUNT_105 = 307;
   public static final int COUNT_106 = 308;
   public static final int COUNT_107 = 309;
   public static final int COUNT_108 = 310;
   public static final int COUNT_109 = 311;
   public static final int COUNT_110 = 312;
   public static final int COUNT_111 = 313;
   public static final int COUNT_112 = 314;
   public static final int COUNT_113 = 320;
   public static final int COUNT_114 = 321;
   public static final int COUNT_115 = 322;
   public static final int COUNT_116 = 323;
   public static final int COUNT_117 = 324;
   public static final int COUNT_118 = 325;
   public static final int COUNT_119 = 326;
   public static final int COUNT_120 = 327;
   public static final int COUNT_121 = 328;
   public static final int COUNT_122 = 329;
   public static final int COUNT_123 = 330;
   public static final int COUNT_124 = 331;
   public static final int COUNT_125 = 332;
   public static final int COUNT_126 = 333;
   public static final int COUNT_127 = 334;
   public static final int COUNT_128 = 335;
   public static final int COUNT_129 = 336;
   public static final int COUNT_130 = 340;
   public static final int COUNT_131 = 341;
   public static final int COUNT_132 = 342;
   public static final int COUNT_133 = 343;
   public static final int COUNT_134 = 344;
   public static final int COUNT_135 = 345;
   public static final int COUNT_136 = 346;
   public static final int COUNT_137 = 347;
   public static final int COUNT_138 = 348;
   public static volatile boolean flag = false;
   public static volatile Boolean booleanVal = null;
   public static volatile Method method = null;
   public static volatile Method methodAlt = null;
   public static volatile Method methodNext = null;
   public static volatile Method methodMain = null;

   public static int computeInt(int i) {
      if (i >= 65 && i <= 90) {
         return 65 + (i - 65);
      }

      if (i >= 49 && i <= 57) {
         return 49 + (i - 49);
      }

      if (i >= 290 && i <= 301) {
         return 290 + (i - 290);
      }

      if (i >= 302 && i <= 313) {
         return 302 + (i - 302);
      }

      if (i >= 321 && i <= 329) {
         return 321 + (i - 321);
      }

      return switch (i) {
         case 32 -> 32;
         case 39 -> 39;
         case 44 -> 44;
         case 45 -> 45;
         case 46 -> 46;
         case 47 -> 47;
         case 48 -> 48;
         case 59 -> 59;
         case 61 -> 61;
         case 91 -> 91;
         case 92 -> 92;
         case 93 -> 93;
         case 96 -> 96;
         case 256 -> 256;
         case 257 -> 257;
         case 258 -> 258;
         case 259 -> 259;
         case 260 -> 260;
         case 261 -> 261;
         case 262 -> 262;
         case 263 -> 263;
         case 264 -> 264;
         case 265 -> 265;
         case 266 -> 266;
         case 267 -> 267;
         case 268 -> 268;
         case 269 -> 269;
         case 280 -> 280;
         case 281 -> 281;
         case 282 -> 282;
         case 283 -> 283;
         case 284 -> 284;
         case 320 -> 320;
         case 330 -> 330;
         case 332 -> 332;
         case 334 -> 334;
         case 335 -> 335;
         case 336 -> 336;
         case 340 -> 340;
         case 341 -> 341;
         case 342 -> 342;
         case 343 -> 343;
         case 344 -> 344;
         case 345 -> 345;
         case 346 -> 346;
         case 347 -> 347;
         default -> i;
      };
   }

   public static Type getType() {
      return Type.KEYSYM;
   }

   public static int computeInt(KeyInput keyInput) {
      return keyInput.scancode();
   }

   public static int computeIntAlt(KeyInput keyInput) {
      return keyInput.modifiers();
   }

   public static int computeIntSub(int i) {
      return i;
   }

   public static int computeIntNext(int i) {
      return i;
   }

   public static String formatText(int i, int j) {
      if (i < 0) {
         return null;
      }

      Key key = getType().createFromCode(computeIntSub(i));
      String str = key.getLocalizedText().getString();
      return !str.isEmpty() && !str.equals(key.getTranslationKey()) ? str : null;
   }

   public static int computeIntAlt(long l, int i) {
      if (i < 0) {
         return 0;
      }

      update();
      if (Boolean.TRUE.equals(booleanVal) && method != null) {
         try {
            if (method.invoke(null, l, i) instanceof Integer numObj) {
               return numObj == 1 ? 1 : 0;
            }
         } catch (Throwable err) {
         }
      }

      int num = computeInt(i);
      if (matches(l, num)) {
         return 1;
      } else {
         return num != i && computeIntSub(i) == i && matches(l, i) ? 1 : 0;
      }
   }

   public static int computeIntMain(int i) {
      return i;
   }

   public static int computeIntAlt(int i) {
      return i;
   }

   public static int computeInt(long l, int i) {
      if (i < 0) {
         return 0;
      }

      try {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient != null && minecraftClient.mouse != null) {
            if (i == 0 && minecraftClient.mouse.wasLeftButtonClicked()) {
               return 1;
            }

            if (i == 1 && minecraftClient.mouse.wasRightButtonClicked()) {
               return 1;
            }

            if (i == 2 && minecraftClient.mouse.wasMiddleButtonClicked()) {
               return 1;
            }

            if (i <= 2) {
               boolean flag2 = true;

               try {
                  flag2 = !GuiComponent18.matches(minecraftClient);
               } catch (Throwable err) {
               }

               if (flag2) {
                  return 0;
               }
            }
         }

         if (minecraftClient != null && minecraftClient.options != null) {
            try {
               if (i == 0 && minecraftClient.options.attackKey != null && minecraftClient.options.attackKey.isPressed()) {
                  return 1;
               }

               if (i == 1 && minecraftClient.options.useKey != null && minecraftClient.options.useKey.isPressed()) {
                  return 1;
               }
            } catch (Throwable err2) {
            }
         }
      } catch (Throwable err3) {
      }

      update();
      if (Boolean.TRUE.equals(booleanVal) && methodAlt != null) {
         try {
            if (methodAlt.invoke(null, l, i) instanceof Integer numObj) {
               return numObj == 1 ? 1 : 0;
            }
         } catch (Throwable err4) {
         }
      }

      try {
         if (Class.forName("org.lwjgl.glfw.GLFW").getMethod("glfwGetMouseButton", long.class, int.class).invoke(null, l, i) instanceof Integer numObj2) {
            return numObj2 == 1 ? 1 : 0;
         }
      } catch (Throwable err5) {
      }

      return 0;
   }

   public static boolean matchesAlt(long l, int i) {
      if (i >= 0 && l != 0L) {
         update();

         try {
            if (i < 8) {
               if (methodAlt != null && methodAlt.invoke(null, l, i) instanceof Integer numObj) {
                  return numObj == 1;
               }
            } else if (method != null && method.invoke(null, l, i) instanceof Integer numObj2) {
               return numObj2 == 1;
            }
         } catch (Throwable err) {
         }

         if (i >= 8) {
            int num = computeInt(i);
            if (matches(l, num)) {
               return true;
            }

            if (num != i && computeIntSub(i) == i && matches(l, i)) {
               return true;
            }
         } else {
            try {
               if (Class.forName("org.lwjgl.glfw.GLFW").getMethod("glfwGetMouseButton", long.class, int.class).invoke(null, l, i) instanceof Integer numObj3) {
                  return numObj3 == 1;
               }
            } catch (Throwable err2) {
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static void update() {
      if (!flag) {
         synchronized (GlComponent3.class) {
            if (!flag) {
               try {
                  Class cls = Class.forName("org.lwjgl.glfw.GLFW");

                  try {
                     method = cls.getMethod("glfwGetKey", long.class, int.class);
                  } catch (Throwable err) {
                  }

                  try {
                     methodAlt = cls.getMethod("glfwGetMouseButton", long.class, int.class);
                  } catch (Throwable err2) {
                  }

                  booleanVal = method != null;
               } catch (Throwable err3) {
                  booleanVal = false;
               }

               try {
                  methodNext = InputUtil.class.getMethod("isKeyDown", int.class);
               } catch (Throwable err4) {
               }

               if (methodNext == null) {
                  try {
                     Object obj = getObject();
                     if (obj != null) {
                        methodMain = InputUtil.class.getMethod("isKeyDown", obj.getClass(), int.class);
                     }
                  } catch (Throwable err5) {
                  }
               }

               flag = true;
            }
         }
      }
   }

   public static Object getObject() {
      try {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         return minecraftClient == null ? null : minecraftClient.getWindow();
      } catch (Throwable err) {
         return null;
      }
   }

   public static boolean matches(long l, int i) {
      try {
         if (methodNext != null && methodNext.invoke(null, i) instanceof Boolean flagObj) {
            return flagObj;
         }

         if (methodMain != null) {
            Object obj = getObject();
            if (obj != null && methodMain.invoke(null, obj, i) instanceof Boolean flagObj2) {
               return flagObj2;
            }
         }
      } catch (Throwable err) {
      }

      return false;
   }
}
