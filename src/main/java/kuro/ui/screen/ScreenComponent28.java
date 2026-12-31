package kuro.ui.screen;

import kuro.core.id.IdComponent3;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.ui.menu.MenuScreen;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.KeyInput;

public final class ScreenComponent28 extends ScreenScreen2 {
   public static void update() {
      if (!(GuiComponent18.getScreen() instanceof ScreenComponent28)) {
         GuiComponent18.apply(new ScreenComponent28());
      }
   }

   public boolean keyPressed(KeyInput input) {
      return this.matches(GlComponent3.computeIntNext(input.key())) || super.keyPressed(input);
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      return this.matches(ScreenComponent22.computeInt(GlComponent3.computeIntAlt(click.button()))) || super.mouseClicked(click, doubled);
   }

   public boolean matches(int i) {
      if (i == IdComponent3.getInt()) {
         this.close();
         return true;
      } else if (i == IdComponent3.getIntAlt()) {
         MenuScreen.updateMain();
         return true;
      } else {
         return false;
      }
   }
}
