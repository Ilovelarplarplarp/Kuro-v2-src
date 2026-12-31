package kuro.ui.screen;

import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ScreenScreen2 extends Screen {
   public final Screen adg = GuiComponent18.getScreen();

   public ScreenScreen2() {
      super(Text.literal("HUD Editor"));
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      context.fill(0, 0, this.width, this.height, 805306368);
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      RegionmapModule.applyMain(context);
      ScreenComponent20.update();
      float fVal = ScreenComponent25.computeFloatNext(this.client.getWindow());
      int num = ScreenComponent25.computeInt(this.client.getWindow());
      context.createNewRootLayer();
      ScreenComponent.apply(context, "hudedit");
      context.getMatrices().pushMatrix();

      try {
         ScreenComponent6.apply("hud editor", () -> {
            context.getMatrices().scale(fVal, fVal);
            String str = "Drag to move  ·  Drag the corner grip to resize  ·  Right-click a new element to change its colour  ·  Esc to save";
            float elem = ScreenComponent20.computeInt(this.textRenderer, str) + 16;
            float elem2 = (num - elem) / 2.0F;
            float fVal2 = ScreenComponent25.computeIntAlt(this.client.getWindow()) - 32;
            ScreenComponent.apply(context, elem2, fVal2, elem2 + elem, fVal2 + 22.0F, 11.0F, 5.0F, 1073741824);
            ScreenComponent.apply(context, elem2, fVal2, elem2 + elem, fVal2 + 22.0F, 11.0F, ScreenComponent20.abp);
            ScreenComponent20.apply(context, this.textRenderer, str, elem2 + 8.0F, fVal2 + 6.0F, 9.5F, -1184270, false, false);
         });
      } finally {
         context.getMatrices().popMatrix();
         ScreenComponent.update();
      }
   }

   public boolean shouldPause() {
      return false;
   }

   public void close() {
      GuiComponent18.apply(this.client, this.adg);
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (GlComponent3.computeIntAlt(click.button()) == 1) {
         String str = RegionmapModule.formatText(click);
         if (str != null && ScreenComponent9.matches(str)) {
            return true;
         }
      }

      return RegionmapModule.matchesMain(click) || super.mouseClicked(click, doubled);
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      return RegionmapModule.matchesNext(click) || super.mouseDragged(click, offsetX, offsetY);
   }

   public boolean mouseReleased(Click click) {
      return RegionmapModule.matchesAlt(click) || super.mouseReleased(click);
   }

   public void removed() {
      RegionmapModule.apply(this);
      super.removed();
   }
}
