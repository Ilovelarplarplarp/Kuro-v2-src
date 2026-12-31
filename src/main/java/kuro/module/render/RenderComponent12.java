package kuro.module.render;

import java.lang.reflect.Field;
import kuro.core.cfg.CfgComponent13;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent5;
import kuro.render.gui.GuiComponent18;
import kuro.render.phase.PhaseComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

public final class RenderComponent12 {
   public static final Field DV;

   public static Screen computeScreen(MinecraftClient minecraftClient) {
      if (minecraftClient != null && DV != null) {
         try {
            return (Screen)DV.get(minecraftClient);
         } catch (Throwable err2) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void apply(MinecraftClient minecraftClient, int i, int j) {
      PhaseComponent.longVal++;
      PhaseComponent.count = j;
      if (!PhaseComponent.flag) {
         PhaseComponent.flag = true;
         System.out.println("[Kuro+] overlay hook live (src=" + PhaseComponent.formatText(j) + " frame=" + i + ")");
      }

      PhaseComponent.countAlt = i;

      try {
         long longVal2 = System.nanoTime();
         if (longVal2 - PhaseComponent.longValNext > 5000000000L) {
            PhaseComponent.longValNext = longVal2;
            Screen screen2 = GuiComponent18.computeScreen(minecraftClient);
            if (screen2 == null) {
               screen2 = computeScreen(minecraftClient);
            }

            String str = screen2 == null ? "<none>" : screen2.getClass().getSimpleName();
            System.out
               .println(
                  "[Kuro+] overlay alive: calls="
                     + PhaseComponent.longVal
                     + " src="
                     + PhaseComponent.formatText(j)
                     + " guiCalls="
                     + PhaseComponent.longValAlt
                     + " screen="
                     + str
                     + (PhaseComponent.text == null ? "" : " guiError=" + PhaseComponent.text)
               );
         }
      } catch (Throwable err2) {
      }

      try {
         if (minecraftClient.getWindow() == null) {
            return;
         }

         PhaseComponent.longValAlt++;
         float fVal = minecraftClient.getWindow().getScaledWidth();
         float fVal2 = minecraftClient.getWindow().getScaledHeight();
         Screen screen3 = GuiComponent18.computeScreen(minecraftClient);
         if (screen3 == null) {
            screen3 = computeScreen(minecraftClient);
         }

         if (KuroEvent2.REF.matches(CfgComponent13.class) && RenderComponent2.check()) {
            RenderComponent2.get().apply(fVal, fVal2, 1.0F, 1.0F);

            try {
               KuroEvent5.apply(null, minecraftClient.getRenderTickCounter());
            } finally {
               RenderComponent2.get().updateNext();
            }
         }
      } catch (Throwable err3) {
         if (!PhaseComponent.flagAlt) {
            PhaseComponent.flagAlt = true;
            String str2 = String.valueOf(err3);
            PhaseComponent.text = str2.length() > 300 ? str2.substring(0, 300) : str2;
            System.err.println("[Kuro+] overlay draw FAILED (recorded, overlay off for this frame): " + err3);
            err3.printStackTrace();
         }
      }
   }

   static {
      Field field = null;

      try {
         field = MinecraftClient.class.getField("screen");
      } catch (Throwable err2) {
         try {
            field = MinecraftClient.class.getDeclaredField("screen");
            field.setAccessible(true);
         } catch (Throwable err3) {
         }
      }

      DV = field;
   }
}
