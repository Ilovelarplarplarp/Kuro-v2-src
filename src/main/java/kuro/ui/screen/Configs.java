package kuro.ui.screen;

import java.util.List;
import kuro.hud.widget.WidgetComponent3;
import kuro.hud.widget.WidgetComponent4;
import kuro.ui.notify.NotifyComponent;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Util;

public final class Configs extends ScreenComponent21 {
   public static final int aay = 17;
   public static final String[] aaz = new String[]{"Load", "Save", "Delete"};
   public final ScreenComponent7 aaA = new ScreenComponent7(20);
   public List<String> aaB = List.of();

   public Configs() {
      super("Configs");
   }

   public void update() {
      this.aaB = WidgetComponent4.get().getList();
   }

   @Override
   public int computeInt(ScreenScreen3 arg) {
      return this.aaB.size() * 28 + 17 + aaz.length * 28;
   }

   @Override
   public void apply(DrawContext drawContext, TextRenderer textRenderer, ScreenScreen3 arg, int i, int j, int k) {
      int num = i;
      int num2 = this.count + 7;
      String str = WidgetComponent4.get().getTextMain();

      for (String str2 : this.aaB) {
         boolean flag2 = str2.equals(str);
         boolean flag3 = j >= this.count && j < this.count + 150 && k >= num && k < num + 28;
         if (flag2) {
            ScreenComponent.apply(
               drawContext,
               this.count + 30.0F,
               num + 1,
               this.count + 150,
               num + 28 - 1,
               0.0F,
               ScreenComponent20.computeInt(ScreenComponent20.count, 0.0F),
               ScreenComponent20.computeInt(ScreenComponent20.count, 0.45F)
            );
         }

         if (flag3) {
            ScreenComponent.applyNext(drawContext, this.count, num, this.count + 150, num + 28, ScreenComponent20.abq);
         }

         ScreenComponent20.applyAlt(
            drawContext, textRenderer, ScreenComponent20.formatText(textRenderer, str2, 136), num2, num + 8, flag2 ? -1184270 : -3881778
         );
         num += 28;
      }

      ScreenComponent.apply(drawContext, this.count + 5, num + 2, this.count + 150 - 5, num + 17 - 2, 2.5F, -803726040);
      ScreenComponent.applyAlt(
         drawContext,
         this.count + 5,
         num + 2,
         this.count + 150 - 5,
         num + 17 - 2,
         2.5F,
         0.5F,
         this.aaA.flag ? ScreenComponent20.computeInt(ScreenComponent20.count, 0.85F) : 318767103
      );
      String str3 = this.aaA.getText();
      if (str3.isEmpty() && !this.aaA.flag) {
         ScreenComponent20.applyAlt(drawContext, textRenderer, "Config name", num2 + 2, num + 8, -7434596);
      } else {
         ScreenComponent20.applyAlt(drawContext, textRenderer, ScreenComponent20.formatText(textRenderer, str3, 132), num2 + 2, num + 8, -1184270);
         if (this.aaA.flag && Util.getMeasuringTimeMs() / 530L % 2L == 0L) {
            float fVal = num2 + 2 + ScreenComponent20.computeInt(textRenderer, str3) + 0.5F;
            ScreenComponent.apply(drawContext, 0.5F, ScreenComponent20.count, fVal, num + 4.0F, fVal, num + 12.5F);
         }
      }

      num += 17;

      for (String str4 : aaz) {
         boolean flag4 = j >= this.count && j < this.count + 150 && k >= num && k < num + 28;
         if (flag4) {
            ScreenComponent.applyNext(drawContext, this.count, num, this.count + 150, num + 28, ScreenComponent20.abq);
         }

         ScreenComponent20.applyAlt(drawContext, textRenderer, str4, num2, num + 8, flag4 ? ScreenComponent20.count : -3881778);
         num += 28;
      }
   }

   @Override
   public void apply(ScreenScreen3 arg, double d, double e, int i, int j) {
      if (i == 0) {
         int num = (int)((e - j) / 28.0);
         if (num < this.aaB.size()) {
            this.aaA.apply(this.aaB.get(num));
         } else {
            int num2 = j + this.aaB.size() * 28;
            if (e < num2 + 17) {
               this.aaA.flag = true;
            } else {
               int num3 = (int)((e - num2 - 17.0) / 28.0);
               String str = this.aaA.getText().trim();
               if (!str.isEmpty() && num3 < aaz.length) {
                  WidgetComponent4 widgetComponent4 = WidgetComponent4.get();
                  switch (num3) {
                     case 0:
                        String str2 = widgetComponent4.getTextMain();
                        if (!WidgetComponent3.formatText(str).equals(str2) && !widgetComponent4.matches(str2)) {
                           NotifyComponent.apply("Config", "Could not save " + str2, NotifyComponent.Mode.BW);
                        } else if (widgetComponent4.matchesSub(str)) {
                           widgetComponent4.updateExtra();
                        } else {
                           NotifyComponent.apply("Config", "Could not load " + str, NotifyComponent.Mode.BW);
                        }
                        break;
                     case 1:
                        if (widgetComponent4.matches(str)) {
                           widgetComponent4.updateExtra();
                        } else {
                           NotifyComponent.apply("Config", "Could not save " + str, NotifyComponent.Mode.BW);
                        }
                        break;
                     case 2:
                        if (widgetComponent4.matchesMain(str)) {
                           this.aaA.updateNext();
                        } else {
                           NotifyComponent.apply("Config", "Could not delete " + str, NotifyComponent.Mode.BW);
                        }
                  }

                  this.update();
               }
            }
         }
      }
   }
}
