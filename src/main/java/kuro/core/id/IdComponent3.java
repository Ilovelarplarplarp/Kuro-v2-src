package kuro.core.id;

import kuro.config.QolConfig;
import kuro.core.world.WorldComponent;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gl.GlComponent3;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;

public final class IdComponent3 {
   public static final int COUNT = 344;
   public static final int COUNTAlt = 341;
   public static KeyBinding keyBinding;
   public static KeyBinding keyBindingAlt;
   public static boolean flag = false;

   public static synchronized void updateMain() {
      if (!flag) {
         flag = true;

         try {
            Category category = IdComponent2.getCategory();
            KeyBinding keyBinding2 = new KeyBinding("key.kuroplus.clickgui", GlComponent3.getType(), GlComponent3.computeIntSub(344), category);

            try {
               keyBinding = KeyBindingHelper.registerKeyBinding(keyBinding2);
            } catch (Throwable err2) {
               keyBinding = keyBinding2;
               System.out.println("[Kuro+] keybind registered directly (late attach): " + err2.getMessage());
            }
         } catch (Throwable err3) {
            System.err.println("[Kuro+] failed to register ClickGUI key mapping: " + err3.getMessage());
         }

         KeyBinding keyBinding3 = new KeyBinding("key.kuroplus.overview", GlComponent3.getType(), GlComponent3.computeIntSub(341), IdComponent2.getCategory());

         try {
            keyBindingAlt = KeyBindingHelper.registerKeyBinding(keyBinding3);
         } catch (Throwable err4) {
            keyBindingAlt = keyBinding3;
         }
      }
   }

   public static int getInt() {
      if (keyBindingAlt == null) {
         return 341;
      }

      Key key2 = KeyBindingHelper.getBoundKeyOf(keyBindingAlt);
      return key2 == null ? 341 : computeInt(key2);
   }

   public static void apply(GameOptions gameOptions) {
      if (keyBindingAlt != null) {
         QolConfig qolConfig = QolConfig.get();
         if (!qolConfig.checkExtra()) {
            if (getInt() == 342) {
               keyBindingAlt.setBoundKey(GlComponent3.getType().createFromCode(GlComponent3.computeIntSub(341)));
               KeyBinding.updateKeysByCode();
               gameOptions.write();
            }

            qolConfig.updateSub();
         }
      }
   }

   public static int getIntAlt() {
      if (keyBinding == null) {
         return 344;
      }

      try {
         Key key2 = KeyBindingHelper.getBoundKeyOf(keyBinding);
         return key2 == null ? 344 : computeInt(key2);
      } catch (Throwable err2) {
         return 344;
      }
   }

   public static int computeInt(Key key) {
      return key.getCategory() == Type.MOUSE ? 1000 + GlComponent3.computeIntAlt(key.getCode()) : GlComponent3.computeIntNext(key.getCode());
   }

   public static void applyAlt(int i) {
      if (keyBinding != null) {
         if (i < 0) {
            keyBinding.setBoundKey(InputUtil.UNKNOWN_KEY);
         } else if (i >= 1000) {
            keyBinding.setBoundKey(Type.MOUSE.createFromCode(GlComponent3.computeIntMain(i - 1000)));
         } else {
            keyBinding.setBoundKey(GlComponent3.getType().createFromCode(GlComponent3.computeIntSub(i)));
         }

         KeyBinding.updateKeysByCode();
      }
   }

   public static void apply(int i) {
      if (keyBindingAlt != null) {
         if (i < 0) {
            keyBindingAlt.setBoundKey(InputUtil.UNKNOWN_KEY);
         } else if (i >= 1000) {
            keyBindingAlt.setBoundKey(Type.MOUSE.createFromCode(GlComponent3.computeIntMain(i - 1000)));
         } else {
            keyBindingAlt.setBoundKey(GlComponent3.getType().createFromCode(GlComponent3.computeIntSub(i)));
         }

         KeyBinding.updateKeysByCode();
      }
   }

   public static RegistryComponent4 getAlt() {
      try {
         return RegistryComponent.REF.compute("HUD Editor");
      } catch (Throwable err2) {
         return null;
      }
   }

   public static void updateNext() {
      RegistryComponent4 registryComponent4 = getAlt();
      if (registryComponent4 != null && keyBindingAlt != null) {
         int num = registryComponent4.getInt();
         if (num >= 0 && WorldComponent.computeIntAlt(num) == 0) {
            int num2 = WorldComponent.computeInt(num);
            if (num2 != getInt()) {
               apply(num2);
            }
         }
      }
   }

   public static boolean check() {
      RegistryComponent4 registryComponent4 = getAlt();
      if (registryComponent4 == null) {
         return false;
      }

      int num = registryComponent4.getInt();
      return num >= 0 && WorldComponent.computeIntAlt(num) == 0 && WorldComponent.computeInt(num) == getInt();
   }

   public static RegistryComponent4 get() {
      try {
         return RegistryComponent.REF.compute("ClickGUI");
      } catch (Throwable err2) {
         return null;
      }
   }

   public static void updateAlt() {
      RegistryComponent4 registryComponent4 = get();
      if (registryComponent4 != null && keyBinding != null) {
         applyAlt(registryComponent4.getInt());
      }
   }

   public static void update() {
      RegistryComponent4 registryComponent4 = get();
      if (registryComponent4 != null) {
         int num = getIntAlt();
         if (registryComponent4.getInt() != num) {
            registryComponent4.applyMain(num);
         }
      }
   }
}
