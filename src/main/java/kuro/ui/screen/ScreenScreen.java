package kuro.ui.screen;

import java.util.Locale;
import kuro.core.world.WorldComponent10;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;

public final class ScreenScreen extends Screen {
   public static final String[] aim = new String[]{"X", "Y", "Z", "Tilt", "Turn", "Roll", "Scale"};
   public static final String[] ain = new String[]{"Vanilla", "Compact", "Lower", "Centered"};
   public static final double[][] aio = new double[][]{
      {0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0}, {0.05, 0.05, -0.1, 0.0, 0.0, 0.0, 0.7}, {0.0, -0.18, 0.0, 0.0, 0.0, 0.0, 1.0}, {-0.45, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0}
   };
   public static final float aip = 24.0F;
   public static final float aiq = 230.0F;
   public static final float air = 24.0F;
   public static final float ais = 14.0F;
   public final WorldComponent10[] ait;
   public float amount = 1.0F;
   public float adt = 1.0F;
   public int adv;
   public float aaL;
   public float aiu;
   public float aiv;
   public int aiw = -1;
   public int aix = -1;
   public double adA;
   public double adB;
   public final double[] aiy = new double[7];

   public ScreenScreen(WorldComponent10[] args) {
      super(Text.literal("View model"));
      this.ait = args;
   }

   public void init() {
      Window window = this.client.getWindow();
      this.adt = ScreenComponent25.computeFloatMain(window);
      this.amount = this.adt / window.getScaleFactor();
      this.adv = (int)(window.getFramebufferHeight() / this.adt);
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.apply(context);
   }

   public void apply(DrawContext drawContext) {
      Window window = this.client.getWindow();
      float fVal = (float)ScreenComponent25.computeDoubleAlt(window, this.client.mouse.getScaledX(window), this.adt);
      float fVal2 = (float)ScreenComponent25.computeDouble(window, this.client.mouse.getScaledY(window), this.adt);
      ScreenComponent20.update();
      ScreenComponent.apply(drawContext, "viewmodel");
      drawContext.getMatrices().pushMatrix();

      try {
         ScreenComponent6.apply("view model editor", () -> {
            drawContext.getMatrices().scale(this.amount, this.amount);
            this.applyAlt(drawContext, fVal, fVal2);
         });
      } finally {
         drawContext.getMatrices().popMatrix();
         ScreenComponent.update();
      }
   }

   public void applyAlt(DrawContext drawContext, float f, float g) {
      float fVal = 82.0F + aim.length * 24.0F + 34.0F + 40.0F + 14.0F;
      this.aaL = Math.max(12.0F, (this.adv - fVal) / 2.0F);
      float fVal2 = 24.0F;
      float fVal3 = 254.0F;
      float fVal4 = this.aaL;
      ScreenComponent.apply(drawContext, fVal2, fVal4, fVal3, fVal4 + fVal, 12.0F, 18.0F, ScreenComponent20.computeInt(ScreenComponent20.count, 0.18F));
      ScreenComponent.apply(drawContext, fVal2, fVal4, fVal3, fVal4 + fVal, 12.0F, -233695454);
      ScreenComponent.applyAlt(drawContext, fVal2, fVal4, fVal3, fVal4 + fVal, 12.0F, 1.0F, 587202559);
      ScreenComponent20.apply(drawContext, this.textRenderer, "View model", fVal2 + 14.0F, fVal4 + 15.0F, 13.0F, -1184270, true, false);
      fVal4 += 44.0F;
      float fVal5 = (202.0F - 6 * (ain.length - 1)) / ain.length;

      for (int num = 0; num < ain.length; num++) {
         float fVal6 = fVal2 + 14.0F + num * (fVal5 + 6.0F);
         float fVal7 = fVal6 + fVal5;
         boolean flag = f >= fVal6 && f < fVal7 && g >= fVal4 && g < fVal4 + 22.0F;
         ScreenComponent.apply(drawContext, fVal6, fVal4, fVal7, fVal4 + 22.0F, 6.0F, flag ? -14011838 : -14933458);
         float fVal8 = ScreenComponent20.computeInt(this.textRenderer, ain[num], 9.0F, false);
         ScreenComponent20.apply(
            drawContext, this.textRenderer, ain[num], (fVal6 + fVal7) / 2.0F - fVal8 / 2.0F, fVal4 + 6.5F, 9.0F, flag ? -1184270 : -7434596, false, false
         );
      }

      fVal4 += 38.0F;
      this.aiu = fVal4;
      float fVal9 = fVal2 + 14.0F + 44.0F;
      float fVal10 = fVal3 - 14.0F - 44.0F;

      for (int num2 = 0; num2 < aim.length; num2++) {
         WorldComponent10 worldComponent10 = this.ait[num2];
         float fVal11 = fVal4 + 12.0F;
         ScreenComponent20.apply(drawContext, this.textRenderer, aim[num2], fVal2 + 14.0F, fVal11 - 5.0F, 10.0F, -1184270, false, false);
         float fVal12 = (float)((worldComponent10.getDoubleMain() - worldComponent10.getDoubleNext()) / (worldComponent10.getDoubleAlt() - worldComponent10.getDoubleNext()));
         float fVal13 = fVal9 + (fVal10 - fVal9) * fVal12;
         float fVal14 = (fVal9 + fVal10) / 2.0F;
         ScreenComponent.apply(drawContext, fVal9, fVal11 - 1.0F, fVal10, fVal11 + 1.0F, 1.0F, 872415231);
         if (num2 < 6) {
            ScreenComponent.apply(drawContext, Math.min(fVal14, fVal13), fVal11 - 1.0F, Math.max(fVal14, fVal13), fVal11 + 1.0F, 1.0F, ScreenComponent20.count);
         } else {
            ScreenComponent.apply(drawContext, fVal9, fVal11 - 1.0F, fVal13, fVal11 + 1.0F, 1.0F, ScreenComponent20.count);
         }

         ScreenComponent.apply(drawContext, fVal13, fVal11, this.aiw == num2 ? 5.5F : 4.5F, -1);
         String str = num2 >= 3 && num2 < 6
            ? Math.round(worldComponent10.getDoubleMain()) + "°"
            : String.format(Locale.ROOT, num2 == 6 ? "%.2fx" : "%+.2f", worldComponent10.getDoubleMain());
         float fVal15 = ScreenComponent20.computeInt(this.textRenderer, str, 9.0F, false);
         ScreenComponent20.apply(
            drawContext,
            this.textRenderer,
            str,
            fVal3 - 14.0F - fVal15,
            fVal11 - 4.5F,
            9.0F,
            worldComponent10.checkAlt() ? ScreenComponent20.count : -7434596,
            false,
            false
         );
         fVal4 += 24.0F;
      }

      String str2 = "Drag on screen: move. Right-drag: turn. Scroll: resize.";
      ScreenComponent20.apply(drawContext, this.textRenderer, str2, fVal2 + 14.0F, fVal4 + 8.0F, 8.0F, -7434596, false, false);
      fVal4 += 34.0F;
      this.aiv = fVal4;
      float fVal16 = 97.0F;
      boolean flag2 = f >= fVal2 + 14.0F && f < fVal2 + 14.0F + fVal16 && g >= fVal4 && g < fVal4 + 28.0F;
      boolean flag3 = f >= fVal3 - 14.0F - fVal16 && f < fVal3 - 14.0F && g >= fVal4 && g < fVal4 + 28.0F;
      ScreenComponent.apply(drawContext, fVal2 + 14.0F, fVal4, fVal2 + 14.0F + fVal16, fVal4 + 28.0F, 7.0F, flag2 ? -14011838 : -14933458);
      float fVal17 = ScreenComponent20.computeInt(this.textRenderer, "Reset all", 10.0F, false);
      ScreenComponent20.apply(
         drawContext, this.textRenderer, "Reset all", fVal2 + 14.0F + fVal16 / 2.0F - fVal17 / 2.0F, fVal4 + 9.0F, 10.0F, -1184270, false, false
      );
      ScreenComponent.apply(
         drawContext, fVal3 - 14.0F - fVal16, fVal4, fVal3 - 14.0F, fVal4 + 28.0F, 7.0F, ScreenComponent20.computeInt(ScreenComponent20.count, flag3 ? 1.0F : 0.88F)
      );
      float fVal18 = ScreenComponent20.computeInt(this.textRenderer, "Done", 10.0F, true);
      ScreenComponent20.apply(drawContext, this.textRenderer, "Done", fVal3 - 14.0F - fVal16 / 2.0F - fVal18 / 2.0F, fVal4 + 9.0F, 10.0F, -16052200, true, false);
   }

   public void apply(int i, double d) {
      WorldComponent10 worldComponent10 = this.ait[i];
      double dVal = worldComponent10.getDouble() > 0.0 ? Math.min(worldComponent10.getDouble(), i >= 3 && i < 6 ? 1.0 : 0.01) : 0.01;
      worldComponent10.apply(Math.clamp(Math.round(d / dVal) * dVal, worldComponent10.getDoubleNext(), worldComponent10.getDoubleAlt()));
   }

   public void apply(double d) {
      float fVal = 82.0F;
      float fVal2 = 196.0F;
      WorldComponent10 worldComponent10 = this.ait[this.aiw];
      this.apply(this.aiw, worldComponent10.getDoubleNext() + (worldComponent10.getDoubleAlt() - worldComponent10.getDoubleNext()) * Math.clamp((d - fVal) / (fVal2 - fVal), 0.0, 1.0));
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      Window window = this.client.getWindow();
      double dVal = ScreenComponent25.computeDoubleAlt(window, click.x(), this.adt);
      double dVal2 = ScreenComponent25.computeDouble(window, click.y(), this.adt);
      int num = GlComponent3.computeIntAlt(click.button());
      if (dVal < 24.0 || dVal >= 254.0 || dVal2 < this.aaL || dVal2 >= this.aiv + 28.0F + 14.0F) {
         this.aix = num;
         this.adA = click.x();
         this.adB = click.y();

         for (int num2 = 0; num2 < this.ait.length; num2++) {
            this.aiy[num2] = this.ait[num2].getDoubleMain();
         }

         return true;
      } else {
         if (num != 0) {
            return true;
         }

         if (dVal2 >= this.aaL + 44.0F && dVal2 < this.aaL + 66.0F) {
            float fVal = (202.0F - 6 * (ain.length - 1)) / ain.length;
            int num3 = (int)((dVal - 24.0 - 14.0) / (fVal + 6.0F));
            if (num3 >= 0 && num3 < ain.length) {
               for (int num4 = 0; num4 < this.ait.length; num4++) {
                  this.ait[num4].apply(aio[num3][num4]);
               }
            }
         } else if (dVal2 >= this.aiu && dVal2 < this.aiu + aim.length * 24.0F) {
            this.aiw = (int)((dVal2 - this.aiu) / 24.0);
            this.apply(dVal);
         } else if (dVal2 >= this.aiv && dVal2 < this.aiv + 28.0F) {
            if (dVal < 139.0) {
               for (WorldComponent10 worldComponent10 : this.ait) {
                  worldComponent10.updateNext();
               }
            } else {
               GuiComponent18.apply(this.client, null);
            }
         }

         return true;
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      if (this.aiw >= 0) {
         this.apply(ScreenComponent25.computeDoubleAlt(this.client.getWindow(), click.x(), this.adt));
      } else if (this.aix >= 0) {
         double dVal = click.x() - this.adA;
         double dVal2 = click.y() - this.adB;
         if (this.aix == 0) {
            double dVal3 = 1.5 / Math.max(1, this.client.getWindow().getScaledHeight());
            this.apply(0, this.aiy[0] + dVal * dVal3);
            this.apply(1, this.aiy[1] - dVal2 * dVal3);
         } else {
            this.apply(4, this.aiy[4] + dVal * 0.8);
            this.apply(3, this.aiy[3] + dVal2 * 0.8);
         }
      }

      return true;
   }

   public boolean mouseReleased(Click click) {
      this.aiw = -1;
      this.aix = -1;
      return true;
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      this.apply(6, this.ait[6].getDoubleMain() + Math.signum(verticalAmount) * 0.05);
      return true;
   }

   public boolean shouldPause() {
      return false;
   }
}
