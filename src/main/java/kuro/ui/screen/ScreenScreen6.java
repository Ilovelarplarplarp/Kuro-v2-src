package kuro.ui.screen;

import java.util.function.Consumer;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

public final class ScreenScreen6 extends Screen {
   public static final int agS = 320;
   public static final int agT = 188;
   public static final int agU = 132;
   public static final int agV = 26;
   public static final String[] agW = new String[]{
      "SwordBot gets better by learning from fights.",
      "Share what it learns from yours to help train",
      "the version everyone gets?",
      "",
      "Only numbers about the fight — no names, no",
      "servers, no chat. Change it anytime in SwordBot."
   };
   public final Consumer<Boolean> agX;
   public final long agY = Util.getMeasuringTimeMs();
   public boolean agZ;
   public float amount = 1.0F;
   public float adt = 1.0F;
   public int adu;
   public int adv;
   public float aha;
   public float ahb;
   public float ahc;
   public float ahd;
   public float agP;
   public float agR;

   public ScreenScreen6(Consumer<Boolean> consumer) {
      super(Text.literal("Help train SwordBot?"));
      this.agX = consumer;
   }

   public void init() {
      Window window = this.client.getWindow();
      this.adt = ScreenComponent25.computeFloatMain(window);
      this.amount = this.adt / window.getScaleFactor();
      this.adu = (int)(window.getFramebufferWidth() / this.adt);
      this.adv = (int)(window.getFramebufferHeight() / this.adt);
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      Window window = this.client.getWindow();
      float fVal = (float)ScreenComponent25.computeDoubleAlt(window, this.client.mouse.getScaledX(window), this.adt);
      float fVal2 = (float)ScreenComponent25.computeDouble(window, this.client.mouse.getScaledY(window), this.adt);
      this.apply(context, fVal, fVal2);
   }

   public void apply(DrawContext drawContext, float f, float g) {
      ScreenComponent20.update();
      ScreenComponent.apply(drawContext, "swordbotshare");
      drawContext.getMatrices().pushMatrix();

      try {
         ScreenComponent6.apply("swordbot share", () -> {
            drawContext.getMatrices().scale(this.amount, this.amount);
            this.apply(drawContext, (float)(Util.getMeasuringTimeMs() - this.agY) / 1000.0F, f, g);
         });
      } finally {
         drawContext.getMatrices().popMatrix();
         ScreenComponent.update();
      }
   }

   public void apply(DrawContext drawContext, float f, float g, float h) {
      float fVal = 0.5F + 0.5F * (float)Math.sin(f * 2.2F);
      float fVal2 = Math.min(1.0F, f * 6.0F);
      ScreenComponent.applyNext(drawContext, 0.0F, 0.0F, this.adu, this.adv, -1140192238);
      ScreenComponent.apply(
         drawContext,
         this.adu / 2.0F,
         this.adv / 2.0F,
         Math.min(this.adu, this.adv) * 0.2F,
         Math.max(this.adu, this.adv) * 0.75F,
         0,
         ScreenComponent20.computeInt(ScreenComponent20.count, 0.1F + 0.05F * fVal)
      );
      float fVal3 = 320.0F;
      float fVal4 = 188.0F;
      float fVal5 = this.adu / 2.0F;
      float fVal6 = this.adv / 2.0F;
      float fVal7 = fVal5 - fVal3 / 2.0F;
      float fVal8 = fVal6 - fVal4 / 2.0F * fVal2;
      float fVal9 = fVal5 + fVal3 / 2.0F;
      float fVal10 = fVal6 + fVal4 / 2.0F * fVal2;
      ScreenComponent.apply(
         drawContext, fVal7, fVal8, fVal9, fVal10, 12.0F, 16.0F + 6.0F * fVal, ScreenComponent20.computeInt(ScreenComponent20.count, 0.28F + 0.12F * fVal)
      );
      ScreenComponent.apply(drawContext, fVal7, fVal8, fVal9, fVal10, 12.0F, -200141022);
      ScreenComponent.apply(
         drawContext, fVal7, fVal8, fVal9, fVal8 + 44.0F, 12.0F, 12.0F, 0.0F, 0.0F, ScreenComponent20.computeInt(ScreenComponent20.count, 0.16F)
      );
      ScreenComponent.applyAlt(drawContext, fVal7, fVal8, fVal9, fVal10, 12.0F, 1.2F, ScreenComponent20.computeInt(ScreenComponent20.count, 0.6F));
      if (!(fVal2 < 0.999F)) {
         String str = "Help train SwordBot?";
         float fVal11 = ScreenComponent20.computeInt(this.textRenderer, str, 15.0F, true);
         ScreenComponent20.apply(drawContext, this.textRenderer, str, fVal5 - fVal11 / 2.0F, fVal8 + 16.0F, 15.0F, ScreenComponent20.count, true, false);

         for (int num = 0; num < agW.length; num++) {
            float fVal12 = ScreenComponent20.computeInt(this.textRenderer, agW[num], 10.0F, false);
            ScreenComponent20.apply(
               drawContext,
               this.textRenderer,
               agW[num],
               fVal5 - fVal12 / 2.0F,
               fVal8 + 50.0F + num * 15,
               10.0F,
               num >= 4 ? -7434596 : -1184270,
               false,
               false
            );
         }

         this.agP = fVal10 - 26.0F - 14.0F;
         this.agR = fVal10 - 14.0F;
         float fVal13 = 10.0F;
         this.aha = fVal5 - 132.0F - fVal13 / 2.0F;
         this.ahb = fVal5 - fVal13 / 2.0F;
         this.ahc = fVal5 + fVal13 / 2.0F;
         this.ahd = fVal5 + 132.0F + fVal13 / 2.0F;
         boolean flag = g >= this.aha && g < this.ahb && h >= this.agP && h < this.agR;
         boolean flag2 = g >= this.ahc && g < this.ahd && h >= this.agP && h < this.agR;
         ScreenComponent.apply(
            drawContext, this.aha, this.agP, this.ahb, this.agR, 6.0F, ScreenComponent20.computeInt(ScreenComponent20.count, flag ? 1.0F : 0.85F)
         );
         String str2 = "Share data";
         float fVal14 = ScreenComponent20.computeInt(this.textRenderer, str2, 11.0F, true);
         ScreenComponent20.apply(
            drawContext, this.textRenderer, str2, (this.aha + this.ahb) / 2.0F - fVal14 / 2.0F, this.agP + 7.5F, 11.0F, -16052200, true, false
         );
         ScreenComponent.apply(drawContext, this.ahc, this.agP, this.ahd, this.agR, 6.0F, flag2 ? -14011838 : -14801872);
         ScreenComponent.applyAlt(drawContext, this.ahc, this.agP, this.ahd, this.agR, 6.0F, 1.0F, 872415231);
         String str3 = "No thanks";
         float fVal15 = ScreenComponent20.computeInt(this.textRenderer, str3, 11.0F, true);
         ScreenComponent20.apply(
            drawContext, this.textRenderer, str3, (this.ahc + this.ahd) / 2.0F - fVal15 / 2.0F, this.agP + 7.5F, 11.0F, -1184270, true, false
         );
      }
   }

   public void apply(boolean bl) {
      if (!this.agZ) {
         this.agZ = true;
         this.agX.accept(bl);
         GuiComponent18.apply(this.client, null);
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (GlComponent3.computeIntAlt(click.button()) == 0) {
         Window window = this.client.getWindow();
         double dVal = ScreenComponent25.computeDoubleAlt(window, click.x(), this.adt);
         double dVal2 = ScreenComponent25.computeDouble(window, click.y(), this.adt);
         if (dVal2 >= this.agP && dVal2 < this.agR) {
            if (dVal >= this.aha && dVal < this.ahb) {
               this.apply(true);
               return true;
            }

            if (dVal >= this.ahc && dVal < this.ahd) {
               this.apply(false);
               return true;
            }
         }
      }

      return true;
   }

   public boolean keyPressed(KeyInput input) {
      if (input.isEnter()) {
         this.apply(true);
         return true;
      } else {
         return super.keyPressed(input);
      }
   }

   public void close() {
      this.apply(false);
   }

   public boolean shouldPause() {
      return false;
   }
}
