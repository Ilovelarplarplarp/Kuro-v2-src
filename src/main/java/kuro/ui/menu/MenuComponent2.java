package kuro.ui.menu;

import kuro.render.draw.DrawComponent5;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.opengl.GL33C;

public final class MenuComponent2 {
   public static final DrawComponent5 VR = new DrawComponent5(true, false);
   public static int VS;
   public static boolean be;

   public static void update() {
      if (!be && MenuComponent6.checkNext()) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient.getWindow() != null) {
            int num = minecraftClient.getWindow().getFramebufferWidth();
            int num2 = minecraftClient.getWindow().getFramebufferHeight();
            if (num > 0 && num2 > 0) {
               MenuComponent20.apply_12(minecraftClient);
               boolean flag = MenuComponent11.checkNext();
               Connecting.updateAlt();
               boolean flag2 = Connecting.check();
               if (!flag && !flag2) {
                  if (Connecting.checkAlt() && MenuComponent9.getDouble() > 100.0) {
                     MenuComponent9.apply(num, num2);
                  }

                  MenuComponent.apply(num, num2);
               } else {
                  DrawComponent8 drawComponent8 = new DrawComponent8().get();

                  try {
                     DrawComponent9.updateNext();
                     if (flag) {
                        apply(num, num2);
                     } else {
                        applyAlt(num, num2);
                        DrawComponent9.apply(num, num2);
                        DrawComponent9.updateSub();
                        Connecting.apply(num, num2);
                        DrawComponent9.update();
                     }
                  } catch (Throwable err2) {
                     be = true;
                     MenuComponent11.update();
                     System.err.println("[Kuro+] brand overlay disabled after an error: " + err2);
                  } finally {
                     drawComponent8.updateAlt();
                  }

                  if (Connecting.checkAlt()) {
                     MenuComponent9.apply(num, num2);
                  }

                  MenuComponent.apply(num, num2);
               }
            }
         }
      }
   }

   public static void apply(int i, int j) {
      if (VR.matches(i, j)) {
         DrawComponent9.apply(VS);
         VS = DrawComponent9.computeInt(VR.Wn, i, j, true);
      }

      VR.updateNext();
      DrawComponent9.apply(i, j);
      DrawComponent9.updateSub();
      double dVal = MenuComponent11.computeDouble(i, j);
      DrawComponent9.update();
      if (dVal > 0.0) {
         applyAlt(i, j);
         DrawComponent9.apply(i, j);
         DrawComponent9.apply(VS, 0.0, 0.0, i, j, dVal);
         DrawComponent9.update();
      } else {
         DrawComponent9.apply(VS);
         VS = 0;
         VR.update();
      }
   }

   public static void applyAlt(int i, int j) {
      GL33C.glBindFramebuffer(36160, 0);
      GL33C.glViewport(0, 0, i, j);
   }
}
