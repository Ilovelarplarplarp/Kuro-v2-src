package kuro.hud;

import java.util.List;
import kuro.core.cfg.CfgComponent13;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.render.gui.GuiComponent18;

public abstract class Position extends RegistryComponent4 {
   public static final DrawData ajS = DrawData.compute(0, 0, 0, 0.45);
   public static final DrawData ajT = DrawData.compute(255, 255, 255, 0.06);
   public static final DrawData ajU = DrawData.compute("#e8e8ee");
   public static final DrawData ajV = DrawData.compute("#9a9aa4");
   public static final DrawData ajW = DrawData.compute(0, 0, 0, 0.6);
   public static final int ajX = -53634;
   public final String ajY;
   public final WorldComponent12 ajZ;
   public final WorldComponent10 aka;
   public final WorldComponent10 akb;
   public final WorldComponent10 akc;
   public final WorldComponent8 akd;
   public final WorldComponent8 ake;
   public final WorldComponent8 akf;
   public final WorldComponent6 akg;
   public final WorldComponent8 akh;

   public Position(String string, String string2, String string3, String string4, double d) {
      super(string, string2, RegistryMode.REFCore);
      this.ajY = string3;
      this.ajZ = new WorldComponent12("Position", "Screen anchor", string4, List.of("Top Left", "Top Right", "Bottom Left", "Bottom Right"));
      this.aka = new WorldComponent10("Margin X", "Distance from the screen edge", 2.0, 0.0, 100.0, 1.0);
      this.akb = new WorldComponent10("Margin Y", "Distance from the top/bottom edge", d, 0.0, 200.0, 1.0);
      this.akc = new WorldComponent10("Scale", "HUD scale multiplier", 1.0, 0.5, 2.0, 0.05);
      this.akd = new WorldComponent8("Background", "Translucent background plate", true);
      this.ake = new WorldComponent8("Outline", "Subtle outline around the element", false);
      this.akf = new WorldComponent8("Accent Bar", "Coloured bar on the outer edge", true);
      this.akg = new WorldComponent6("Accent", "Accent colour", -53634);
      this.akh = new WorldComponent8("Text Shadow", "Draw a shadow behind the text", false);
      this.apply(this.ajZ, this.aka, this.akb, this.akc, this.akd, this.ake, this.akf, this.akg, this.akh);
   }

   public String getTextMain() {
      return this.ajY;
   }

   public boolean checkAlt() {
      return this.ajZ.getTextMain().endsWith("Right");
   }

   public boolean check() {
      return this.ajZ.getTextMain().startsWith("Bottom");
   }

   public void apply(boolean bl, float f, float g, float h) {
      String str = (this.check() ? "Bottom " : "Top ") + (bl ? "Right" : "Left");
      if (!str.equals(this.ajZ.getTextMain())) {
         this.ajZ.apply(str);
      }

      double dVal = bl ? h - this.aka.getDoubleMain() - g : this.aka.getDoubleMain();
      HudComponent.computeAlt(this.ajY).ajQ = (float)(f - dVal);
   }

   public abstract String getTextCore();

   public abstract String getTextSub();

   public boolean checkNext() {
      return false;
   }

   public String getTextAlt() {
      return this.getTextCore();
   }

   public String getTextExtra() {
      return this.getTextSub();
   }

   public void apply(CfgComponent13 arg) {
      if (this.mc.getWindow() != null) {
         if (!GuiComponent18.matches(this.mc) || HudScreen.check()) {
            this.apply(this.mc.getWindow().getScaledWidth(), this.mc.getWindow().getScaledHeight());
         }
      }
   }

   @Override
   public void updateAlt() {
      HudComponent.applyAlt(this.ajY);
   }

   public void apply(float f, float g) {
      HudComponent.Part part = HudComponent.computeAlt(this.ajY);
      part.flag = true;
      String str = this.getTextCore();
      String str2 = this.getTextSub();
      if (str != null && str2 != null) {
         double dVal = this.mc.getWindow().getFramebufferWidth() / Math.max(1.0, f);
         double dVal2 = this.akc.getDoubleMain() * part.amount * HudComponent2.getDoubleAlt();
         DrawData2 drawData2 = DrawData2.compute(12.5 * dVal2, 500);
         DrawData2 drawData22 = DrawData2.compute(12.5 * dVal2, 400);
         double dVal3 = 10.0 * dVal2;
         double dVal4 = str2.isEmpty() ? 0.0 : 6.0 * dVal2;
         double dVal5 = this.akf.getBoolean() ? 2.0 * dVal2 : 0.0;
         double dVal6 = drawData2.getDoubleCore() + 6.0 * dVal2;
         double dVal7 = drawData2.computeDouble(str);
         double dVal8 = str2.isEmpty() ? 0.0 : drawData22.computeDouble(str2);
         double dVal9 = dVal3 + dVal7 + dVal4 + dVal8 + dVal3 + dVal5;
         boolean flag2 = this.ajZ.getTextMain().endsWith("Right");
         boolean flag3 = this.ajZ.getTextMain().startsWith("Bottom");
         double dVal10 = f * dVal;
         double dVal11 = g * dVal;
         double dVal12 = (flag2 ? dVal10 - this.aka.getDoubleMain() * dVal : this.aka.getDoubleMain() * dVal) + part.ajQ * dVal;
         double dVal13 = (flag3 ? dVal11 - this.akb.getDoubleMain() * dVal - dVal6 : this.akb.getDoubleMain() * dVal) + part.ajR * dVal;
         double dVal14 = flag2 ? dVal12 - dVal9 : dVal12;
         int num = this.akg.getInteger();
         DrawData drawData = new DrawData((num >> 16 & 0xFF) / 255.0, (num >> 8 & 0xFF) / 255.0, (num & 0xFF) / 255.0, 1.0);
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(1.0 / dVal, 1.0 / dVal);
         if (this.akd.getBoolean()) {
            DrawComponent9.apply(dVal14, dVal13, dVal9, dVal6, 0.0, ajS);
         }

         if (this.ake.getBoolean()) {
            DrawComponent9.apply(dVal14, dVal13, dVal9, dVal6, 0.0, 1.0, ajT);
         }

         if (dVal5 > 0.0) {
            DrawComponent9.apply(flag2 ? dVal14 + dVal9 - dVal5 : dVal14, dVal13, dVal5, dVal6, 0.0, drawData);
         }

         double dVal15 = dVal14 + (flag2 ? 0.0 : dVal5) + dVal3;
         double dVal16 = dVal13 + 3.0 * dVal2;
         DrawData drawData3 = this.checkNext() ? drawData : ajU;
         if (this.akh.getBoolean()) {
            DrawComponent9.computeDoubleAlt(drawData2, str, dVal15 + 1.0, dVal16 + 1.0, ajW);
            if (!str2.isEmpty()) {
               DrawComponent9.computeDoubleAlt(drawData22, str2, dVal15 + dVal7 + dVal4 + 1.0, dVal16 + 1.0, ajW);
            }
         }

         DrawComponent9.computeDoubleAlt(drawData2, str, dVal15, dVal16, drawData3);
         if (!str2.isEmpty()) {
            DrawComponent9.computeDoubleAlt(drawData22, str2, dVal15 + dVal7 + dVal4, dVal16, ajV);
         }

         DrawComponent9.updateMain();
         HudComponent.apply(this.ajY, (float)(dVal14 / dVal), (float)(dVal13 / dVal), (float)(dVal9 / dVal), (float)(dVal6 / dVal));
      } else {
         HudComponent.applyAlt(this.ajY);
      }
   }
}
