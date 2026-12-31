package kuro.core.cfg;

import kuro.event.Event;
import net.minecraft.client.gui.DrawContext;

public class CfgComponent23 extends Event {
   public final DrawContext drawContext;

   public CfgComponent23(DrawContext drawContext) {
      this.drawContext = drawContext;
   }

   public DrawContext getDrawContext() {
      return this.drawContext;
   }
}
