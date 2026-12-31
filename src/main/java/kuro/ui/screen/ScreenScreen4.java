package kuro.ui.screen;

import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.ui.menu.MenuScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

public final class ScreenScreen4 extends Screen {
   public static final String agC = "iwantaislop";
   public static final int agD = 236;
   public static final int agE = 128;
   public static final int agF = 112;
   public static final int agG = 20;
   public static final long agH = 400L;
   public static final String[][] agI = new String[][]{
      {"You are about to enter AI SLOP mode.", "Gradients, glow and pointless animations", "will be turned on. Your eyes may not recover."},
      {"Are you absolutely sure?", "This cannot be unseen.", "Tung Tung Tung Sahur is watching."}
   };
   public final ScreenComponent16 agJ = new ScreenComponent16();
   public final ScreenComponent16 agK = new ScreenComponent16();
   public final long agL = Util.getMeasuringTimeMs();
   public int agM;
   public long agN;
   public float amount = 1.0F;
   public float adt = 1.0F;
   public int adu;
   public int adv;
   public float agO;
   public float agP;
   public float agQ;
   public float agR;

   public ScreenScreen4() {
      super(Text.literal("AI SLOP WARNING"));
   }

   public static boolean matches(String string) {
      return string != null && string.replace(" ", "").equalsIgnoreCase("iwantaislop");
   }

   public static void update() {
      GuiComponent18.apply(MinecraftClient.getInstance(), new ScreenScreen4());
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
      float fVal = (float)(Util.getMeasuringTimeMs() - this.agL) / 1000.0F;
      Window window = this.client.getWindow();
      float fVal2 = (float)ScreenComponent25.computeDoubleAlt(window, this.client.mouse.getScaledX(window), this.adt);
      float fVal3 = (float)ScreenComponent25.computeDouble(window, this.client.mouse.getScaledY(window), this.adt);
      ScreenComponent20.update();
      ScreenComponent.apply(context, "slop");
      context.getMatrices().pushMatrix();

      try {
         ScreenComponent6.apply("slop warning", () -> {
            context.getMatrices().scale(this.amount, this.amount);
            this.applyNext(context, fVal, fVal2, fVal3);
         });
      } finally {
         context.getMatrices().popMatrix();
         ScreenComponent.update();
      }
   }

   public void applyNext(DrawContext drawContext, float f, float g, float h) {
      float fVal = 0.5F + 0.5F * (float)Math.sin(f * 5.0F);
      ScreenComponent.applyNext(drawContext, 0.0F, 0.0F, this.adu, this.adv, -1005322240);
      ScreenComponent.apply(
         drawContext,
         this.adu / 2.0F,
         this.adv / 2.0F,
         Math.min(this.adu, this.adv) * 0.25F,
         Math.max(this.adu, this.adv) * 0.8F,
         0,
         ScreenComponent20.computeInt(-4194304, 0.3F + 0.3F * fVal)
      );
      String str = "WARNING    AI SLOP AHEAD    ";
      float fVal2 = 11.0F;
      float fVal3 = Math.max(60, ScreenComponent20.computeInt(this.textRenderer, str, fVal2, true));
      String str2 = str.repeat((int)(this.adu / fVal3) + 3);
      int num = 0;

      for (float fVal4 = 20.0F; fVal4 < this.adv - 18; num++) {
         float fVal5 = f * 28.0F * (num % 2 == 0 ? 1 : -1) % fVal3;
         if (fVal5 > 0.0F) {
            fVal5 -= fVal3;
         }

         ScreenComponent20.apply(
            drawContext, this.textRenderer, str2, fVal5, fVal4, fVal2, ScreenComponent20.computeInt(-54742, 0.13F + 0.05F * (num % 3)), true, false
         );
         fVal4 += 24.0F;
      }

      this.applyAlt(drawContext, 0.0F, 12.0F, f);
      this.applyAlt(drawContext, this.adv - 12, this.adv, -f);
      float fVal6 = this.adu / 2.0F;
      float fVal7 = this.adv / 2.0F + 6.0F;
      float fVal8 = fVal6 - 118.0F;
      float fVal9 = fVal7 - 64.0F;
      float fVal10 = fVal6 + 118.0F;
      float fVal11 = fVal7 + 64.0F;
      float fVal12 = (this.adu - 236) / 2.0F;
      float fVal13 = Math.max(1.4F, Math.min(4.4F, Math.min((fVal12 - 12.0F) / 16.0F, (this.adv * 0.5F - 20.0F) / 19.0F)));
      float fVal14 = 6.0F * (float)Math.sin(f * 1.4);
      float fVal15 = fVal7 + 4.0F;
      this.agJ.apply(drawContext, this.textRenderer, fVal8 - 9.5F * fVal13 - 4.0F, fVal15, fVal13, 28.0F + fVal14, 12.0F, f, -1);
      this.agK.apply(drawContext, this.textRenderer, fVal10 + 9.5F * fVal13 + 4.0F, fVal15, fVal13, -28.0F - fVal14, 12.0F, f, 1);
      boolean flag = (int)(f * 2.5F) % 2 == 0;
      String str3 = "WARNING";
      float fVal16 = ScreenComponent20.computeInt(this.textRenderer, str3, 22.0F, true);
      ScreenComponent20.apply(drawContext, this.textRenderer, str3, fVal6 - fVal16 / 2.0F, fVal9 - 32.0F, 22.0F, flag ? -54485 : -1, true, true);
      ScreenComponent.apply(drawContext, fVal8, fVal9, fVal10, fVal11, 6.0F, 12.0F + 8.0F * fVal, ScreenComponent20.computeInt(-58854, 0.5F + 0.3F * fVal));
      ScreenComponent.apply(drawContext, fVal8, fVal9, fVal10, fVal11, 6.0F, -192610286);
      ScreenComponent.apply(drawContext, fVal8, fVal9, fVal10, fVal9 + 24.0F, 6.0F, 6.0F, 0.0F, 0.0F, -10878965);
      ScreenComponent.applyAlt(drawContext, fVal8, fVal9, fVal10, fVal11, 6.0F, 1.2F, -46518);
      apply(drawContext, fVal8 + 15.0F, fVal9 + 12.0F, flag ? -10166 : -1);
      ScreenComponent20.apply(drawContext, this.textRenderer, "AI SLOP WARNING", fVal8 + 28.0F, fVal9 + 7.5F, 11.0F, -1, true, false);
      String[] strArr = agI[this.agM];

      for (int num2 = 0; num2 < strArr.length; num2++) {
         float fVal17 = ScreenComponent20.computeInt(this.textRenderer, strArr[num2], 9.0F, num2 == 0);
         ScreenComponent20.apply(
            drawContext,
            this.textRenderer,
            strArr[num2],
            fVal6 - fVal17 / 2.0F,
            fVal9 + 35.0F + num2 * 13,
            9.0F,
            num2 == 0 ? -1 : -419430401,
            num2 == 0,
            false
         );
      }

      this.agO = fVal6 - 56.0F;
      this.agQ = fVal6 + 56.0F;
      this.agP = fVal11 - 20.0F - 12.0F;
      this.agR = fVal11 - 12.0F;
      boolean flag2 = this.agM == 0 || Util.getMeasuringTimeMs() - this.agN >= 400L;
      boolean flag3 = flag2 && g >= this.agO && g < this.agQ && h >= this.agP && h < this.agR;
      int num3 = !flag2 ? -6653314 : (this.agM == 1 && flag ? -7859 : (flag3 ? -6940 : -1));
      ScreenComponent.apply(drawContext, this.agO, this.agP, this.agQ, this.agR, 4.0F, num3);
      String str4 = this.agM == 0 ? "Acknowledge" : "Confirm";
      float fVal18 = ScreenComponent20.computeInt(this.textRenderer, str4, 10.0F, true);
      ScreenComponent20.apply(drawContext, this.textRenderer, str4, fVal6 - fVal18 / 2.0F, this.agP + 5.5F, 10.0F, -7733232, true, false);
      String str5 = "Esc to back out";
      float fVal19 = ScreenComponent20.computeInt(this.textRenderer, str5, 8.0F, false);
      ScreenComponent20.apply(drawContext, this.textRenderer, str5, fVal6 - fVal19 / 2.0F, fVal11 + 8.0F, 8.0F, -1711276033, false, false);
   }

   public void applyAlt(DrawContext drawContext, float f, float g, float h) {
      float fVal = g - f;
      float fVal2 = 16.0F;
      ScreenComponent.applyNext(drawContext, 0.0F, f, this.adu, g, -267255808);
      float fVal3 = h * 30.0F % fVal2;
      if (fVal3 > 0.0F) {
         fVal3 -= fVal2;
      }

      for (float fVal4 = fVal3 - fVal; fVal4 < this.adu + fVal; fVal4 += fVal2) {
         ScreenComponent.apply(drawContext, -3139560, fVal4, g, fVal4 + 8.0F, g, fVal4 + 8.0F + fVal, f, fVal4 + fVal, f);
      }
   }

   public static void apply(DrawContext drawContext, float f, float g, int i) {
      ScreenComponent.apply(drawContext, i, f, g - 7.0F, f + 8.0F, g + 6.0F, f - 8.0F, g + 6.0F);
      ScreenComponent.applyNext(drawContext, f - 0.9F, g - 3.0F, f + 0.9F, g + 2.0F, -10878965);
      ScreenComponent.applyNext(drawContext, f - 0.9F, g + 3.0F, f + 0.9F, g + 4.6F, -10878965);
   }

   public void updateAlt() {
      if (this.agM == 0) {
         this.agM = 1;
         this.agN = Util.getMeasuringTimeMs();
      } else if (Util.getMeasuringTimeMs() - this.agN >= 400L) {
         GuiComponent18.apply(this.client, new ScreenComponent2());
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      Window window = this.client.getWindow();
      double dVal = ScreenComponent25.computeDoubleAlt(window, click.x(), this.adt);
      double dVal2 = ScreenComponent25.computeDouble(window, click.y(), this.adt);
      if (GlComponent3.computeIntAlt(click.button()) == 0 && dVal >= this.agO && dVal < this.agQ && dVal2 >= this.agP && dVal2 < this.agR) {
         this.updateAlt();
      }

      return true;
   }

   public boolean keyPressed(KeyInput input) {
      if (input.isEnter()) {
         this.updateAlt();
         return true;
      } else {
         return super.keyPressed(input);
      }
   }

   public void close() {
      GuiComponent18.apply(this.client, new MenuScreen());
   }

   public boolean shouldPause() {
      return false;
   }
}
