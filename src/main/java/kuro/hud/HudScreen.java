package kuro.hud;

import kuro.core.cfg.CfgComponent13;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

public class HudScreen extends Screen {
   public static final int aiS = 168;
   public static final int aiT = 22;
   public static final int aiU = 20;
   public static final int aiV = 9;
   public static final float aiW = 6.0F;
   public static final float aiX = 26.0F;
   public static final float aiY = 13.0F;
   public static final float aiZ = 12.0F;
   public static final int aja = -267514350;
   public static final int ajb = 822083583;
   public static final int ajc = -1513234;
   public static final int ajd = -7697770;
   public static final int aje = -16094209;
   public final HudComponent ajf = HudComponent.get();
   public String ajg = "arraylist";
   public boolean ajh;
   public boolean aji;
   public double ajj;
   public double ajk;
   public float ajl;
   public float ajm;
   public float ajn;
   public float ajo;
   public float ajp;
   public float ajq;
   public float ajr;
   public float ajs;
   public float ajt;
   public float aju;
   public double ajv;
   public double ajw;
   public float ajx = 16.0F;
   public float ajy = 16.0F;
   public float aer = -1.0F;
   public float aes = -1.0F;
   public boolean flag;

   public HudScreen() {
      super(Text.literal("HUD Editor"));
   }

   public static boolean check() {
      return GuiComponent18.getScreen() instanceof HudScreen;
   }

   public void init() {
      super.init();
      if (!this.flag) {
         KuroEvent2.REF.applyAlt(this);
         this.flag = true;
      }

      this.ajf.updateAlt();
   }

   public void renderInGameBackground(DrawContext context) {
   }

   public void apply(DrawContext drawContext) {
   }

   @KuroEvent6(get = KuroEvent3.REFSub)
   public void apply(CfgComponent13 arg) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.getWindow() != null) {
         float fVal = minecraftClient.getWindow().getScaledWidth();
         float fVal2 = minecraftClient.getWindow().getScaledHeight();
         this.ajv = minecraftClient.mouse.getX() * fVal / minecraftClient.getWindow().getWidth();
         this.ajw = minecraftClient.mouse.getY() * fVal2 / minecraftClient.getWindow().getHeight();
         WidgetComponent6.applyAlt(0.0F, 0.0F, fVal, fVal2, 1073741824);
         WidgetComponent6.applyAlt(fVal * 0.5F, 0.0F, 1.0F, fVal2, 587202559);
         WidgetComponent6.applyAlt(0.0F, fVal2 * 0.5F, fVal, 1.0F, 587202559);

         for (String str : HudComponent.ajI) {
            HudComponent.Part part = HudComponent.computeAlt(str);
            float[] fValArr = HudComponent.computeNext(str);
            if (fValArr != null) {
               boolean flag2 = str.equals(this.ajg);
               boolean flag3 = !this.aji && this.ajv >= fValArr[0] && this.ajv <= fValArr[0] + fValArr[2] && this.ajw >= fValArr[1] && this.ajw <= fValArr[1] + fValArr[3];
               int num = flag2 ? -16094209 : (flag3 ? -855638017 : (part.flag ? 1728053247 : 872415231));
               apply(fValArr[0] - 1.0F, fValArr[1] - 1.0F, fValArr[2] + 2.0F, fValArr[3] + 2.0F, num);
               if ((flag2 || flag3) && HudComponent.matches(str)) {
                  float fVal3 = fValArr[0] + fValArr[2] - 4.5F;
                  float fVal4 = fValArr[1] + fValArr[3] - 4.5F;
                  WidgetComponent6.applyAlt(fVal3, fVal4, 9.0F, 9.0F, 2.0F, num);
               }
            }
         }

         if (this.aer >= 0.0F) {
            WidgetComponent6.applyAlt(this.aer, 0.0F, 1.0F, fVal2, -1442157569);
         }

         if (this.aes >= 0.0F) {
            WidgetComponent6.applyAlt(0.0F, this.aes, fVal, 1.0F, -1442157569);
         }

         this.apply(fVal, fVal2);
         if (this.ajh) {
            HudComponent.Part part2 = HudComponent.computeAlt(this.ajg);
            String str2 = Math.round(part2.ajQ) + ", " + Math.round(part2.ajR) + "   " + Math.round(part2.amount * 100.0F) + "%";
            float fVal5 = WidgetComponent6.computeFloat(str2, 9.0F);
            float fVal6 = Math.min(fVal - fVal5 - 8.0F, (float)this.ajv + 12.0F);
            float fVal7 = Math.min(fVal2 - 16.0F, (float)this.ajw + 12.0F);
            WidgetComponent6.applyAlt(fVal6 - 5.0F, fVal7 - 4.0F, fVal5 + 10.0F, 16.0F, 4.0F, -267514350);
            WidgetComponent6.apply(str2, fVal6, fVal7, 9.0F, -1513234, 9);
         }

         String str3 = "Drag to move (across the middle to switch sides)   •   Scroll to scale   •   R reset   •   Esc save and close";
         WidgetComponent6.apply(str3, fVal * 0.5F - WidgetComponent6.computeFloat(str3, 9.0F) * 0.5F, fVal2 - 16.0F, 9.0F, -7697770, 9);
      }
   }

   public void applyAlt(String string) {
      HudComponent.Part part = HudComponent.computeAlt(string);
      this.ajl = part.ajQ;
      this.ajm = part.ajR;
      this.ajt = 0.0F;
      this.aju = 0.0F;
      float[] fValArr = HudComponent.computeNext(string);
      this.ajn = fValArr != null ? fValArr[0] : 0.0F;
      this.ajo = fValArr != null ? fValArr[1] : 0.0F;
      this.ajp = fValArr != null ? fValArr[2] : 0.0F;
      this.ajq = fValArr != null ? fValArr[3] : 0.0F;
      this.ajr = this.ajn + this.ajp * 0.5F;
      this.ajs = this.ajo + this.ajq * 0.5F;
      this.ajh = true;
   }

   public static RegistryComponent4 compute(String string) {
      String str = HudComponent.formatText(string);
      return str == null ? null : RegistryComponent.REF.compute(str);
   }

   public static boolean matches(String string) {
      RegistryComponent4 registryComponent4 = compute(string);
      return registryComponent4 != null ? registryComponent4.check_36() : HudComponent.computeAlt(string).flag;
   }

   public static void apply(String string) {
      RegistryComponent4 registryComponent4 = compute(string);
      if (registryComponent4 != null) {
         registryComponent4.updateAux();
         HudComponent.computeAlt(string).flag = registryComponent4.check_36();
      } else {
         HudComponent.Part part = HudComponent.computeAlt(string);
         part.flag = !part.flag;
      }
   }

   public void applyNext(String string) {
      if (compute(string) instanceof Position position) {
         float[] fValArr = HudComponent.computeNext(string);
         if (fValArr != null && !(fValArr[2] <= 0.0F)) {
            float fVal = MinecraftClient.getInstance().getWindow().getScaledWidth();
            boolean flag2 = fValArr[0] + fValArr[2] * 0.5F > fVal * 0.5F;
            if (flag2 != position.checkAlt()) {
               position.apply(flag2, fValArr[0], fValArr[2], fVal);
            }
         }
      }
   }

   public float getFloatAlt() {
      return 22 + HudComponent.ajI.length * 20 + 20 + 10.0F;
   }

   public float computeFloat(int i) {
      return this.ajy + 22.0F + i * 20;
   }

   public float getFloat() {
      return this.ajx + 168.0F - 12.0F - 26.0F;
   }

   public void apply(float f, float g) {
      float fVal = this.getFloatAlt();
      WidgetComponent6.applyAlt(this.ajx, this.ajy, 168.0F, fVal, 8.0F, -267514350);
      WidgetComponent6.apply(this.ajx - 0.5F, this.ajy - 0.5F, 169.0F, fVal + 1.0F, 8.0F, 1.0F, 822083583);
      WidgetComponent6.apply("HUD ELEMENTS", this.ajx + 14.0F, this.ajy + 8.0F, 8.5F, -7697770, 9);
      float fVal2 = this.getFloat();

      for (int num = 0; num < HudComponent.ajI.length; num++) {
         String str = HudComponent.ajI[num];
         float fVal3 = this.computeFloat(num);
         if (str.equals(this.ajg)) {
            WidgetComponent6.applyAlt(this.ajx + 6.0F, fVal3, 156.0F, 20.0F, 5.0F, 520093695);
         }

         boolean flag2 = matches(str);
         boolean flag3 = HudComponent.computeNext(str) != null;
         String str2 = flag2 && !flag3 ? "fixed" : "";
         float fVal4 = str2.isEmpty() ? 0.0F : WidgetComponent6.computeFloat(str2, 8.0F) + 8.0F;
         float fVal5 = fVal2 - 8.0F - fVal4 - (this.ajx + 14.0F);
         int num2 = !flag2 ? -7697770 : (flag3 ? -1513234 : -6250324);
         float fVal6 = fVal3 + 5.5F;
         WidgetComponent6.apply(formatText(HudComponent.formatTextAlt(str), 9.0F, fVal5), this.ajx + 14.0F, fVal6, 9.0F, num2, 9);
         if (!str2.isEmpty()) {
            WidgetComponent6.apply(str2, fVal2 - 8.0F - WidgetComponent6.computeFloat(str2, 8.0F), fVal6 + 0.5F, 8.0F, -9539974, 9);
         }

         float fVal7 = fVal3 + 3.5F;
         WidgetComponent6.applyAlt(fVal2, fVal7, 26.0F, 13.0F, 6.5F, flag2 ? -16094209 : -14013902);
         float fVal8 = 10.0F;
         float fVal9 = flag2 ? fVal2 + 26.0F - fVal8 - 1.5F : fVal2 + 1.5F;
         WidgetComponent6.apply(fVal9 + fVal8 * 0.5F, fVal7 + 6.5F, fVal8 * 0.5F, flag2 ? -1 : -10855834);
      }

      float fVal10 = this.computeFloat(HudComponent.ajI.length);
      WidgetComponent6.applyAlt(this.ajx + 10.0F, fVal10 + 1.0F, 148.0F, 1.0F, 419430399);
      WidgetComponent6.apply("Reset all", this.ajx + 14.0F, fVal10 + 5.75F, 8.5F, -7697770, 9);
   }

   public static String formatText(String string, float f, float g) {
      if (g <= 8.0F) {
         return string;
      }

      if (WidgetComponent6.computeFloat(string, f) <= g) {
         return string;
      }

      String str = string;
      int num = 0;

      while (str.length() > 1 && WidgetComponent6.computeFloat(str + "...", f) > g && num++ < 12) {
         str = str.substring(0, str.length() - 1);
      }

      return str + "...";
   }

   public static void apply(float f, float g, float h, float i, int j) {
      WidgetComponent6.applyAlt(f, g, h, 1.0F, j);
      WidgetComponent6.applyAlt(f, g + i - 1.0F, h, 1.0F, j);
      WidgetComponent6.applyAlt(f, g + 1.0F, 1.0F, i - 2.0F, j);
      WidgetComponent6.applyAlt(f + h - 1.0F, g + 1.0F, 1.0F, i - 2.0F, j);
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      double dVal = click.x();
      double dVal2 = click.y();
      this.ajv = dVal;
      this.ajw = dVal2;
      if (dVal >= this.ajx && dVal <= this.ajx + 168.0F && dVal2 >= this.ajy && dVal2 <= this.ajy + this.getFloatAlt()) {
         if (dVal2 <= this.ajy + 22.0F) {
            this.aji = true;
            this.ajj = dVal - this.ajx;
            this.ajk = dVal2 - this.ajy;
            return true;
         }

         float fVal = this.getFloat();

         for (int num = 0; num < HudComponent.ajI.length; num++) {
            float fVal2 = this.computeFloat(num);
            if (dVal2 >= fVal2 && dVal2 < fVal2 + 20.0F) {
               if (dVal >= fVal - 5.0F && dVal <= fVal + 26.0F + 5.0F) {
                  apply(HudComponent.ajI[num]);
                  this.ajf.updateNext();
               } else {
                  this.ajg = HudComponent.ajI[num];
               }

               return true;
            }
         }

         if (dVal2 >= this.computeFloat(HudComponent.ajI.length)) {
            this.ajf.updateMain();
            this.ajf.updateNext();
            return true;
         } else {
            return true;
         }
      } else {
         for (String str : HudComponent.ajI) {
            float[] fValArr = HudComponent.computeNext(str);
            if (fValArr != null) {
               if (HudComponent.matches(str)) {
                  float fVal3 = fValArr[0] + fValArr[2] - 4.5F;
                  float fVal4 = fValArr[1] + fValArr[3] - 4.5F;
                  if (dVal >= fVal3 - 9.0F && dVal <= fVal3 + 9.0F && dVal2 >= fVal4 - 9.0F && dVal2 <= fVal4 + 9.0F) {
                     this.ajg = str;
                     this.applyAlt(str);
                     return true;
                  }
               }

               if (dVal >= fValArr[0] && dVal <= fValArr[0] + fValArr[2] && dVal2 >= fValArr[1] && dVal2 <= fValArr[1] + fValArr[3]) {
                  this.ajg = str;
                  this.applyAlt(str);
                  return true;
               }
            }
         }

         return super.mouseClicked(click, doubled);
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      double dVal = click.x();
      double dVal2 = click.y();
      if (this.aji) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         this.ajx = (float)Math.max(0.0, Math.min(dVal - this.ajj, minecraftClient.getWindow().getScaledWidth() - 168));
         this.ajy = (float)Math.max(0.0, Math.min(dVal2 - this.ajk, minecraftClient.getWindow().getScaledHeight() - 40));
         return true;
      }

      if (this.ajh) {
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         float fVal = minecraftClient2.getWindow().getScaledWidth();
         float fVal2 = minecraftClient2.getWindow().getScaledHeight();
         HudComponent.Part part = HudComponent.computeAlt(this.ajg);
         this.ajt += (float)offsetX;
         this.aju += (float)offsetY;
         if (this.ajp > 0.0F && this.ajq > 0.0F) {
            float fVal3 = this.ajn + this.ajt;
            float fVal4 = this.ajo + this.aju;
            if (fVal3 < 0.0F) {
               this.ajt -= fVal3;
            } else if (fVal3 + this.ajp > fVal) {
               this.ajt = this.ajt - (fVal3 + this.ajp - fVal);
            }

            if (fVal4 < 0.0F) {
               this.aju -= fVal4;
            } else if (fVal4 + this.ajq > fVal2) {
               this.aju = this.aju - (fVal4 + this.ajq - fVal2);
            }
         }

         this.aer = -1.0F;
         this.aes = -1.0F;
         float fVal5 = this.ajr + this.ajt;
         float fVal6 = this.ajs + this.aju;
         if (Math.abs(fVal5 - fVal * 0.5F) < 6.0F) {
            this.ajt += fVal * 0.5F - fVal5;
            this.aer = fVal * 0.5F;
         }

         if (Math.abs(fVal6 - fVal2 * 0.5F) < 6.0F) {
            this.aju += fVal2 * 0.5F - fVal6;
            this.aes = fVal2 * 0.5F;
         }

         part.ajQ = this.ajl + this.ajt;
         part.ajR = this.ajm + this.aju;
         this.ajv = dVal;
         this.ajw = dVal2;
         return true;
      } else {
         return super.mouseDragged(click, offsetX, offsetY);
      }
   }

   public boolean mouseReleased(Click click) {
      if (!this.ajh && !this.aji) {
         return super.mouseReleased(click);
      }

      if (this.ajh) {
         this.applyNext(this.ajg);
      }

      this.ajh = false;
      this.aji = false;
      this.aer = -1.0F;
      this.aes = -1.0F;
      this.ajf.updateNext();
      return true;
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (verticalAmount == 0.0) {
         return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
      }

      String str = null;

      for (String str2 : HudComponent.ajI) {
         float[] fValArr = HudComponent.computeNext(str2);
         if (fValArr != null
            && HudComponent.matches(str2)
            && mouseX >= fValArr[0]
            && mouseX <= fValArr[0] + fValArr[2]
            && mouseY >= fValArr[1]
            && mouseY <= fValArr[1] + fValArr[3]) {
            str = str2;
            break;
         }
      }

      if (str == null) {
         return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
      }

      this.ajg = str;
      HudComponent.Part part = HudComponent.computeAlt(str);
      part.amount = HudComponent.computeFloat(part.amount + (float)verticalAmount * 0.05F);
      this.ajf.updateNext();
      return true;
   }

   public boolean keyPressed(KeyInput input) {
      if (GlComponent3.computeIntNext(input.key()) == 256) {
         this.close();
         return true;
      } else if (GlComponent3.computeIntNext(input.key()) == 82) {
         this.ajf.apply(this.ajg);
         this.ajf.updateNext();
         return true;
      } else {
         return super.keyPressed(input);
      }
   }

   public boolean charTyped(CharInput input) {
      return super.charTyped(input);
   }

   public void removed() {
      if (this.flag) {
         KuroEvent2.REF.apply(this);
         this.flag = false;
      }

      this.ajf.updateNext();
      super.removed();
   }

   public void close() {
      this.ajf.updateNext();
      GuiComponent18.apply(null);
   }
}
