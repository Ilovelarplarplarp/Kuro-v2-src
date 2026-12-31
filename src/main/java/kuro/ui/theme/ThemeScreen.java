package kuro.ui.theme;

import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;

public class ThemeScreen extends Screen {
   public boolean L;

   public ThemeScreen() {
      super(Text.literal("Kuro+"));
   }

   public static void update() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (!(GuiComponent18.computeScreen(minecraftClient) instanceof ThemeScreen)) {
         GuiComponent18.apply(minecraftClient, new ThemeScreen());
      }

      ThemeComponent15.aki.updateExt();
   }

   public boolean shouldPause() {
      return false;
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (this.client.world == null) {
         this.renderPanoramaBackground(context, deltaTicks);
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      ThemeComponent15.aki.getCore().apply(context);
   }

   public void removed() {
      if (!this.L) {
         ThemeComponent15.aki.update_17();
      }
   }

   public void close() {
      this.L = true;
      super.close();
   }

   public double[] get() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      Window window = minecraftClient.getWindow();
      return new double[]{
         minecraftClient.mouse.getX() * window.getFramebufferWidth() / Math.max(1, window.getWidth()),
         minecraftClient.mouse.getY() * window.getFramebufferHeight() / Math.max(1, window.getHeight())
      };
   }

   public void mouseMoved(double mouseX, double mouseY) {
      double[] dValArr = this.get();
      ThemeComponent15.aki.applyAlt(dValArr[0], dValArr[1]);
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      double[] dValArr = this.get();
      ThemeComponent15.aki.apply(GlComponent3.computeIntAlt(click.button()), dValArr[0], dValArr[1]);
      return true;
   }

   public boolean mouseReleased(Click click) {
      double[] dValArr = this.get();
      ThemeComponent15.aki.applyAlt(GlComponent3.computeIntAlt(click.button()), dValArr[0], dValArr[1]);
      return true;
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      double[] dValArr = this.get();
      ThemeComponent15.aki.applyAlt(dValArr[0], dValArr[1]);
      return true;
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      double[] dValArr = this.get();
      ThemeComponent15.aki.apply(dValArr[0], dValArr[1], verticalAmount);
      return true;
   }

   public boolean keyPressed(KeyInput input) {
      return ThemeComponent15.aki.matchesAlt(GlComponent3.computeIntNext(input.key()), GlComponent3.computeInt(input), GlComponent3.computeIntAlt(input));
   }

   public boolean keyReleased(KeyInput input) {
      return ThemeComponent15.aki.matches(GlComponent3.computeIntNext(input.key()), GlComponent3.computeInt(input), GlComponent3.computeIntAlt(input));
   }

   public boolean charTyped(CharInput input) {
      return ThemeComponent15.aki.matches(input.codepoint());
   }
}
