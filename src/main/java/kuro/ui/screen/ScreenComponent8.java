package kuro.ui.screen;

import java.util.Locale;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Util;

public final class ScreenComponent8 {
   public static final int agq = 170;
   public static final int agr = 34;
   public static final int ags = 12;
   public final ScreenComponent7 agt = new ScreenComponent7(24);
   public int count;
   public int countAlt;
   public int agu;

   public String getText() {
      return this.agt.getText().toLowerCase(Locale.ROOT).trim();
   }

   public boolean matchesAlt(double d, double e) {
      return d >= this.count && d < this.count + 170 && e >= this.countAlt && e < this.countAlt + 34;
   }

   public boolean matches(double d, double e) {
      return !this.agt.check() && this.matchesAlt(d, e) && d >= this.agu - 2;
   }

   public void apply(DrawContext drawContext, TextRenderer textRenderer, int i, int j, int k) {
      this.count = (i - 170) / 2;
      this.countAlt = j - 34;
      float fVal = this.agt.flag ? 1.0F : 0.0F;
      ScreenComponent.apply(
         drawContext,
         this.count,
         this.countAlt,
         this.count + 170,
         this.countAlt + 34,
         4.0F,
         6.0F,
         ScreenComponent20.computeInt(ScreenComponent20.count, this.agt.flag ? 0.32F : 0.16F)
      );
      ScreenComponent.apply(drawContext, this.count, this.countAlt, this.count + 170, this.countAlt + 34, 4.0F, -904915939);
      ScreenComponent.applyAlt(
         drawContext,
         this.count,
         this.countAlt,
         this.count + 170,
         this.countAlt + 34,
         4.0F,
         0.75F,
         ScreenComponent20.computeInt(ScreenComponent20.count, this.agt.flag ? 0.9F : 0.45F)
      );
      ScreenComponent20.applyAlt(drawContext, this.count + 5, this.countAlt + 12, ScreenComponent20.computeInt(-7434596, ScreenComponent20.count, fVal));
      int num = this.count + 5 + 7 + 5;
      String str = String.valueOf(k);
      int num2 = ScreenComponent20.computeInt(textRenderer, str) + 6;
      int num3 = this.count + 170 - 5 - (this.agt.check() ? 0 : num2 + 14);
      String str2 = this.agt.getText();
      ScreenComponent.apply(drawContext, num, this.countAlt + 1, num3, this.countAlt + 34 - 1);
      if (str2.isEmpty() && !this.agt.flag) {
         ScreenComponent20.applyAlt(
            drawContext,
            textRenderer,
            ScreenComponent20.abu ? "Search the slop..." : "Search modules...",
            num,
            this.countAlt + 12,
            ScreenComponent20.computeInt(-7434596, 0.8F)
         );
      } else {
         int num4 = this.agt.flag ? Math.min(num, num3 - ScreenComponent20.computeInt(textRenderer, str2) - 2) : num;
         if (this.agt.checkAlt()) {
            ScreenComponent.applyNext(
               drawContext,
               num4,
               this.countAlt + 12 - 1,
               num4 + ScreenComponent20.computeInt(textRenderer, str2),
               this.countAlt + 12 + 9,
               ScreenComponent20.computeInt(ScreenComponent20.count, 0.45F)
            );
         }

         ScreenComponent20.applyAlt(drawContext, textRenderer, str2, num4, this.countAlt + 12, -1184270);
         if (this.agt.flag && !this.agt.checkAlt() && Util.getMeasuringTimeMs() / 530L % 2L == 0L) {
            float fVal2 = num4 + ScreenComponent20.computeInt(textRenderer, str2) + 0.5F;
            ScreenComponent.apply(drawContext, 0.5F, -1184270, fVal2, this.countAlt + 12 - 0.5F, fVal2, this.countAlt + 12 + 8);
         }
      }

      ScreenComponent.apply(drawContext);
      this.agu = this.count + 170;
      if (!str2.isEmpty()) {
         float fVal3 = this.count + 170 - 5 - 2.5F;
         float fVal4 = this.countAlt + 17.0F;
         this.agu = (int)(fVal3 - 2.5F);
         ScreenComponent.apply(drawContext, 1.0F, -7434596, fVal3 - 2.0F, fVal4 - 2.0F, fVal3 + 2.0F, fVal4 + 2.0F);
         ScreenComponent.apply(drawContext, 1.0F, -7434596, fVal3 - 2.0F, fVal4 + 2.0F, fVal3 + 2.0F, fVal4 - 2.0F);
         int num5 = this.agu - 4;
         int num6 = num5 - num2;
         ScreenComponent.apply(drawContext, num6, this.countAlt + 3, num5, this.countAlt + 34 - 3, 14.0F, k == 0 ? -3127224 : ScreenComponent20.count);
         ScreenComponent20.applyAlt(drawContext, textRenderer, str, num6 + 3, this.countAlt + 12, ScreenComponent20.abn);
      }
   }
}
