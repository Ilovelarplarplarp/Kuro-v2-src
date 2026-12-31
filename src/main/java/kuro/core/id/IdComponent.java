package kuro.core.id;

import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.ui.menu.MenuScreen;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;

public final class IdComponent {
   public static boolean flag = false;
   public static boolean flagAlt = false;

   public static synchronized void update() {
      if (!flag) {
         flag = true;
         ClientTickEvents.START_CLIENT_TICK.register(IdComponent::apply);
      }
   }

   public static void apply(MinecraftClient minecraftClient) {
      if (minecraftClient != null) {
         if (!flagAlt) {
            IdComponent3.updateAlt();
            IdComponent3.apply(minecraftClient.options);
            IdComponent3.updateNext();
            KeyBinding keyBinding2 = IdComponent3.keyBindingAlt;
            int num = IdComponent3.getIntAlt();
            if (keyBinding2 != null && num == IdComponent3.getInt() && (num == 344 || num == 341)) {
               int num2 = num == 344 ? 341 : 344;
               keyBinding2.setBoundKey(GlComponent3.getType().createFromCode(GlComponent3.computeIntSub(num2)));
               KeyBinding.updateKeysByCode();
            }

            flagAlt = true;
         }

         boolean flag2 = false;
         boolean flag3 = false;
         if (IdComponent3.keyBinding != null) {
            while (IdComponent3.keyBinding.wasPressed()) {
               flag2 = true;
            }
         }

         if (IdComponent3.keyBindingAlt != null) {
            while (IdComponent3.keyBindingAlt.wasPressed()) {
               flag3 = true;
            }
         }

         if (!IdComponent4.REF.check()) {
            if (flag3 && IdComponent3.check() && minecraftClient.player != null && !GuiComponent18.matches(minecraftClient)) {
               MenuScreen.update();
            } else if (flag2) {
               IdComponent3.update();
               MenuScreen.updateMain();
            } else if (flag3 && minecraftClient.player != null && !GuiComponent18.matches(minecraftClient)) {
               MenuScreen.update();
            }
         }
      }
   }
}
