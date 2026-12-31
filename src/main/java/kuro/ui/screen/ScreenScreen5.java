package kuro.ui.screen;

import kuro.core.world.WorldComponent6;
import kuro.hud.widget.WidgetComponent4;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.ui.model.TargetModule;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;

public final class ScreenScreen5 extends Screen {
   public static final int ahh = 420;
   public static final int ahi = 362;
   public static final int ahj = 40;
   public static final int[] ahk = new int[]{-9790504, -11433217, -11482899, -11479392, -1000615, -754793};
   public static final int[] ahl = new int[]{-15723491, -15987697, -15002320, -15785421, -14018014, -1};
   public static final String[] ahm = new String[]{"Hue", "Saturation", "Brightness"};
   public static final String[] ahn = new String[]{"Accent", "HUD background"};
   public static final String[] aho = new String[]{"Off", "Glass", "Solid"};
   public static final String[] ahp = new String[]{"Dark", "Light", "Custom"};
   public final Screen ahq;
   public final WorldComponent6 ahr;
   public final ScreenComponent7 ahs = new ScreenComponent7(7);
   public final WorldComponent6 aht = new WorldComponent6("preview", 0);
   public float adt;
   public float amount;
   public int adu;
   public int adv;
   public int count;
   public int countAlt;
   public int Wp;
   public int countNext;
   public int ahu;
   public int ahv = -1;
   public boolean ahw;

   public ScreenScreen5(Screen screen) {
      this(screen, null);
   }

   public ScreenScreen5(Screen screen, WorldComponent6 arg) {
      super(Text.literal("Appearance"));
      this.ahq = screen;
      TargetModule targetModule = get();
      boolean flag2 = targetModule != null && arg == targetModule.refNext;
      boolean flag3 = arg == null || arg == this.getMain().refAlt;
      this.ahr = !flag2 && !flag3 ? arg : null;
      this.ahu = flag2 ? 1 : 0;
   }

   public ClickGUIModule getMain() {
      return RegistryComponent.REF.compute(ClickGUIModule.class);
   }

   public static TargetModule get() {
      return RegistryComponent.REF.compute(TargetModule.class);
   }

   public boolean check() {
      return this.ahr == null && this.ahu == 1 && get() != null;
   }

   public WorldComponent6 getNext() {
      return this.ahr != null ? this.ahr : (this.check() ? get().refNext : this.getMain().refAlt);
   }

   public boolean checkAlt() {
      if (this.ahr != null) {
         return false;
      } else {
         return this.check() ? !get().refMain.matches("Custom") : !this.getMain().ref.matches("Custom");
      }
   }

   public int getInt() {
      if (this.ahr != null) {
         return this.ahr.getInteger();
      } else {
         return this.check() ? get().getIntAlt() | 0xFF000000 : this.getMain().getIntAlt();
      }
   }

   public int[] getAlt() {
      return this.check() ? ahl : ahk;
   }

   public boolean shouldPause() {
      return false;
   }

   public void init() {
      this.update();
      this.updateAlt();
   }

   public void update() {
      ScreenComponent20.update();
      Window window = this.client.getWindow();
      this.adt = ScreenComponent25.computeFloatMain(window);
      this.amount = this.adt / window.getScaleFactor();
      this.adu = (int)(window.getFramebufferWidth() / this.adt);
      this.adv = (int)(window.getFramebufferHeight() / this.adt);
      this.countNext = this.ahr == null ? 40 : 0;
      this.Wp = 362 + this.countNext;
      this.count = (this.adu - 420) / 2;
      this.countAlt = (this.adv - this.Wp) / 2;
   }

   public void updateAlt() {
      this.ahs.apply(String.format("#%06X", this.getInt() & 16777215));
      this.ahw = false;
   }

   public void updateMain() {
      WidgetComponent4.get().updateExtra();
   }

   public void apply(int i) {
      if (this.ahr != null) {
         this.ahr.apply(this.ahr.getInteger() & 0xFF000000 | i & 16777215);
      } else if (this.check()) {
         TargetModule targetModule = get();
         targetModule.refNext.apply(i | 0xFF000000);
         targetModule.refMain.apply("Custom");
         targetModule.refAlt.apply(true);
      } else {
         ClickGUIModule clickGUIModule = this.getMain();
         clickGUIModule.refAlt.apply(i | 0xFF000000);
         clickGUIModule.ref.apply("Custom");
         ScreenComponent20.update();
      }

      this.updateMain();
      this.updateAlt();
   }

   public boolean checkNext() {
      String str = this.ahs.getText().replace("#", "");
      if (!str.matches("[0-9a-fA-F]{6}")) {
         this.ahw = true;
         return false;
      } else {
         this.apply((int)Long.parseLong(str, 16));
         return true;
      }
   }

   public void apply(int i, double d) {
      WorldComponent6 worldComponent6 = this.getNext();
      if (this.checkAlt()) {
         worldComponent6.apply(this.getInt());
      }

      ScreenComponent14.apply(worldComponent6, i, (float)Math.max(0.0, Math.min(1.0, (d - (this.count + 110)) / 280.0)));
      this.apply(worldComponent6.getInteger());
   }

   public void updateNext() {
      if (this.ahr != null) {
         this.ahr.updateNext();
      } else if (this.check()) {
         TargetModule targetModule = get();
         targetModule.refNext.updateNext();
         targetModule.refMain.updateNext();
         targetModule.refSub.updateNext();
         targetModule.refAlt.updateNext();
      } else {
         this.getMain().refAlt.updateNext();
         this.getMain().ref.updateNext();
         ScreenComponent20.update();
      }

      this.updateAlt();
      this.updateMain();
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.update();
      ScreenComponent.apply(context, "theme-editor");
      context.getMatrices().pushMatrix();

      try {
         context.getMatrices().scale(this.amount, this.amount);
         ScreenComponent.applyNext(context, 0.0F, 0.0F, this.adu, this.adv, -1610019820);
         ScreenComponent.apply(context, this.count, this.countAlt, this.count + 420, this.countAlt + this.Wp, 14.0F, 12.0F, Integer.MIN_VALUE);
         ScreenComponent.apply(context, this.count, this.countAlt, this.count + 420, this.countAlt + this.Wp, 14.0F, -267381731);
         ScreenComponent.applyAlt(
            context,
            this.count,
            this.countAlt,
            this.count + 420,
            this.countAlt + this.Wp,
            14.0F,
            1.0F,
            ScreenComponent20.computeInt(ScreenComponent20.count, 0.35F)
         );
         ScreenComponent20.apply(
            context,
            this.textRenderer,
            this.ahr == null ? "Appearance" : this.ahr.getTextAlt(),
            this.count + 22,
            this.countAlt + 20,
            15.0F,
            -1184270,
            true,
            false
         );
         String str = this.ahr != null
            ? "Changes preview instantly"
            : (this.check() ? "Plates behind every HUD element" : "Colour of the HUD and the modules menu");
         ScreenComponent20.applyAlt(context, this.textRenderer, str, this.count + 22, this.countAlt + 45, -7434596);
         if (this.ahr == null) {
            this.apply(context, this.count + 22, this.countAlt + 64, this.count + 398, ahn, this.ahu);
         }

         int num = this.countAlt + this.countNext;
         int[] numArr = this.getAlt();

         for (int num2 = 0; num2 < numArr.length; num2++) {
            int num3 = this.count + 34 + num2 * 34;
            ScreenComponent.apply(context, num3, num + 86, 11.0F, numArr[num2]);
            ScreenComponent.apply(context, num3, num + 86, 11.0F, 0.7F, 872415231);
            if ((this.getInt() & 16777215) == (numArr[num2] & 16777215)) {
               ScreenComponent.apply(context, num3, num + 86, 14.0F, 1.3F, -1184270);
            }
         }

         ScreenComponent.apply(context, this.count + 256, num + 72, this.count + 398, num + 100, 6.0F, -14998992);
         ScreenComponent.applyAlt(
            context,
            this.count + 256,
            num + 72,
            this.count + 398,
            num + 100,
            6.0F,
            1.0F,
            this.ahw ? -754793 : (this.ahs.flag ? ScreenComponent20.count : 587202559)
         );
         ScreenComponent20.applyAlt(
            context,
            this.textRenderer,
            this.ahs.getText() + (this.ahs.flag ? "|" : ""),
            this.count + 268,
            num + 81,
            this.ahs.checkAlt() ? ScreenComponent20.count : -1184270
         );
         float[] fValArr;
         if (this.checkAlt()) {
            if (this.aht.getInteger() != this.getInt()) {
               this.aht.apply(this.getInt());
            }

            fValArr = ScreenComponent14.compute(this.aht);
         } else {
            fValArr = ScreenComponent14.compute(this.getNext());
         }

         for (int num4 = 0; num4 < 3; num4++) {
            float fVal = num + 125 + num4 * 30;
            float fVal2 = this.count + 110;
            float fVal3 = this.count + 390;
            ScreenComponent20.applyAlt(context, this.textRenderer, ahm[num4], this.count + 22, (int)fVal - 4, -3881778);
            if (num4 == 0) {
               for (int num5 = 0; num5 < 6; num5++) {
                  float fVal4 = fVal2 + (fVal3 - fVal2) * num5 / 6.0F;
                  float fVal5 = fVal2 + (fVal3 - fVal2) * (num5 + 1) / 6.0F;
                  ScreenComponent.apply(
                     context,
                     fVal4,
                     fVal - 4.0F,
                     fVal5 + 0.3F,
                     fVal + 4.0F,
                     0.0F,
                     ScreenComponent14.computeInt(num5 / 6.0F, 1.0F, 1.0F, 1.0F),
                     ScreenComponent14.computeInt((num5 + 1) / 6.0F, 1.0F, 1.0F, 1.0F)
                  );
               }
            } else {
               ScreenComponent.apply(
                  context,
                  fVal2,
                  fVal - 4.0F,
                  fVal3,
                  fVal + 4.0F,
                  4.0F,
                  num4 == 1 ? ScreenComponent14.computeInt(fValArr[0], 0.0F, fValArr[2], 1.0F) : -16777216,
                  num4 == 1 ? ScreenComponent14.computeInt(fValArr[0], 1.0F, fValArr[2], 1.0F) : ScreenComponent14.computeInt(fValArr[0], fValArr[1], 1.0F, 1.0F)
               );
            }

            ScreenComponent.apply(context, fVal2 + (fVal3 - fVal2) * fValArr[num4], fVal, 6.0F, -1184270);
            ScreenComponent.apply(context, fVal2 + (fVal3 - fVal2) * fValArr[num4], fVal, 3.0F, ScreenComponent20.count);
         }

         if (this.ahr != null) {
            ScreenComponent.apply(context, this.count + 22, num + 211, this.count + 398, num + 291, 7.0F, this.ahr.getInteger());
            ScreenComponent.applyAlt(context, this.count + 22, num + 211, this.count + 398, num + 291, 7.0F, 1.0F, 587202559);
         } else if (this.check()) {
            TargetModule targetModule = get();
            ScreenComponent20.applyAlt(context, this.textRenderer, "Background", this.count + 22, num + 219, -1184270);
            this.apply(context, this.count + 150, num + 211, this.count + 398, aho, !targetModule.refAlt.getBoolean() ? 0 : (targetModule.refSub.matches("Solid") ? 2 : 1));
            ScreenComponent20.applyAlt(context, this.textRenderer, "Colour", this.count + 22, num + 247, -1184270);
            this.apply(context, this.count + 150, num + 239, this.count + 398, ahp, Math.max(0, targetModule.refMain.getList().indexOf(targetModule.refMain.getTextMain())));
            ScreenComponent.apply(context, this.count + 22, num + 267, this.count + 398, num + 291, 7.0F, -12948683, -10712124);
            if (targetModule.refAlt.getBoolean()) {
               ScreenComponent.apply(context, this.count + 150, num + 269, this.count + 300, num + 289, 6.0F, targetModule.getIntAlt());
               ScreenComponent.applyAlt(context, this.count + 150, num + 269, this.count + 300, num + 289, 6.0F, 0.7F, targetModule.getIntNext());
            }

            int num6 = targetModule.refMain.matches("Light") ? -15263453 : -723721;
            ScreenComponent20.applyAlt(context, this.textRenderer, "FPS 120", this.count + 160, num + 275, num6);
            ScreenComponent20.applyAlt(context, this.textRenderer, "Preview", this.count + 32, num + 275, -723721);
         } else {
            ScreenComponent.apply(
               context,
               this.count + 22,
               num + 211,
               this.count + 398,
               num + 291,
               7.0F,
               ScreenComponent20.computeInt(-15000539, ScreenComponent20.count, 0.14F)
            );
            ScreenComponent.apply(context, this.count + 36, num + 235, 2.0F, ScreenComponent20.count);
            ScreenComponent20.applyAlt(context, this.textRenderer, "Enabled module", this.count + 48, num + 228, ScreenComponent20.count);
            ScreenComponent20.applyAlt(context, this.textRenderer, "Toggles, sliders, icons and HUD highlights", this.count + 48, num + 246, -7434596);
            ScreenComponent20.apply(context, this.count + 382, num + 235, 1.0F);
            ScreenComponent.apply(context, this.count + 48, num + 268, this.count + 398 - 16, num + 272, 2.0F, 822083583);
            ScreenComponent.apply(context, this.count + 48, num + 268, this.count + 250, num + 272, 2.0F, ScreenComponent20.count);
         }

         if (this.ahw) {
            ScreenComponent20.applyAlt(context, this.textRenderer, "Enter a six-digit hex color, e.g. #518AFF", this.count + 22, num + 299, -754793);
         }

         this.apply(context, this.count + 22, num + 321, this.count + 140, num + 347, "Reset", false);
         this.apply(context, this.count + 278, num + 321, this.count + 398, num + 347, "Done", true);
      } finally {
         context.getMatrices().popMatrix();
         ScreenComponent.update();
      }
   }

   public void apply(DrawContext drawContext, int i, int j, int k, String[] strings, int l) {
      ScreenComponent.apply(drawContext, i, j, k, j + 24, 7.0F, -14998992);
      float fVal = (float)(k - i - 4) / strings.length;

      for (int num = 0; num < strings.length; num++) {
         float fVal2 = i + 2 + num * fVal;
         if (num == l) {
            ScreenComponent.apply(drawContext, fVal2, j + 2, fVal2 + fVal, j + 22, 5.0F, ScreenComponent20.count);
         }

         ScreenComponent20.applyNext(
            drawContext, this.textRenderer, strings[num], (int)(fVal2 + fVal / 2.0F), j + 8, num == l ? ScreenComponent20.abn : -7434596
         );
      }
   }

   public int computeInt(double d, double e, int i, int j, int k, int l) {
      return !this.matches(d, e, i, j, k, j + 24) ? -1 : Math.min(l - 1, (int)((d - i - 2.0) / ((float)(k - i - 4) / l)));
   }

   public void apply(DrawContext drawContext, int i, int j, int k, int l, String string, boolean bl) {
      ScreenComponent.apply(drawContext, i, j, k, l, 6.0F, bl ? ScreenComponent20.count : -14406856);
      ScreenComponent20.applyNext(drawContext, this.textRenderer, string, (i + k) / 2, j + 8, bl ? ScreenComponent20.abn : -1184270);
   }

   public boolean matches(double d, double e, int i, int j, int k, int l) {
      return d >= i && d < k && e >= j && e < l;
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (GlComponent3.computeIntAlt(click.button()) != 0) {
         return super.mouseClicked(click, doubled);
      }

      double dVal = ScreenComponent25.computeDoubleAlt(this.client.getWindow(), click.x(), this.adt);
      double dVal2 = ScreenComponent25.computeDouble(this.client.getWindow(), click.y(), this.adt);
      int num = this.countAlt + this.countNext;
      if (this.matches(dVal, dVal2, this.count + 256, num + 72, this.count + 398, num + 100)) {
         this.ahs.flag = true;
         return true;
      }

      if (this.ahs.flag && !this.checkNext()) {
         return true;
      }

      this.ahs.flag = false;
      if (this.ahr == null) {
         int num2 = this.computeInt(dVal, dVal2, this.count + 22, this.countAlt + 64, this.count + 398, ahn.length);
         if (num2 >= 0) {
            this.ahu = num2;
            this.ahv = -1;
            this.updateAlt();
            return true;
         }
      }

      int[] numArr = this.getAlt();

      for (int num3 = 0; num3 < numArr.length; num3++) {
         if (this.matches(dVal, dVal2, this.count + 20 + num3 * 34, num + 72, this.count + 48 + num3 * 34, num + 100)) {
            this.apply(numArr[num3]);
            return true;
         }
      }

      for (int num4 = 0; num4 < 3; num4++) {
         if (this.matches(dVal, dVal2, this.count + 104, num + 115 + num4 * 30, this.count + 396, num + 135 + num4 * 30)) {
            this.ahv = num4;
            this.apply(num4, dVal);
            return true;
         }
      }

      if (this.check()) {
         TargetModule targetModule = get();
         int num5 = this.computeInt(dVal, dVal2, this.count + 150, num + 211, this.count + 398, aho.length);
         if (num5 >= 0) {
            targetModule.refAlt.apply(num5 > 0);
            if (num5 > 0) {
               targetModule.refSub.apply(aho[num5]);
            }

            this.updateMain();
            return true;
         }

         int num6 = this.computeInt(dVal, dVal2, this.count + 150, num + 239, this.count + 398, ahp.length);
         if (num6 >= 0) {
            targetModule.refMain.apply(ahp[num6]);
            targetModule.refAlt.apply(true);
            this.updateMain();
            this.updateAlt();
            return true;
         }
      }

      if (this.matches(dVal, dVal2, this.count + 22, num + 321, this.count + 140, num + 347)) {
         this.updateNext();
         return true;
      } else if (this.matches(dVal, dVal2, this.count + 278, num + 321, this.count + 398, num + 347)) {
         this.close();
         return true;
      } else {
         return true;
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      if (this.ahv < 0) {
         return super.mouseDragged(click, offsetX, offsetY);
      }

      this.apply(this.ahv, ScreenComponent25.computeDoubleAlt(this.client.getWindow(), click.x(), this.adt));
      return true;
   }

   public boolean mouseReleased(Click click) {
      this.ahv = -1;
      return true;
   }

   public boolean charTyped(CharInput input) {
      if (!this.ahs.flag) {
         return super.charTyped(input);
      }

      String str = input.asString();
      if (str.matches("[#0-9a-fA-F]")) {
         this.ahs.applyAlt(str);
         this.ahw = false;
      }

      return true;
   }

   public boolean keyPressed(KeyInput input) {
      if (input.isEscape()) {
         this.ahs.flag = false;
         this.close();
         return true;
      }

      if (this.ahs.flag) {
         if (input.isEnter()) {
            if (this.checkNext()) {
               this.ahs.flag = false;
            }

            return true;
         } else {
            if (this.ahs.matches(input)) {
               this.ahw = false;
            }

            return true;
         }
      } else {
         return super.keyPressed(input);
      }
   }

   public void close() {
      WidgetComponent4.get().updateEx();
      GuiComponent18.apply(this.client, this.ahq);
   }

   public void removed() {
      WidgetComponent4.get().updateExtra();
   }
}
