package kuro.core.cfg;

import kuro.event.Event;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class CfgComponent13 extends Event {
   public final DrawContext drawContext;
   public final RenderTickCounter renderTickCounter;

   public CfgComponent13(DrawContext drawContext, RenderTickCounter renderTickCounter) {
      this.drawContext = drawContext;
      this.renderTickCounter = renderTickCounter;
   }

   public DrawContext getDrawContext() {
      return this.drawContext;
   }

   public RenderTickCounter getRenderTickCounter() {
      return this.renderTickCounter;
   }

   public float getFloat() {
      return this.renderTickCounter.getTickProgress(false);
   }
}
