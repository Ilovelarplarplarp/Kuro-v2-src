package kuro.module.world;

import java.util.List;
import kuro.core.cfg.CfgComponent23;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent27;
import kuro.ui.screen.RegionmapModule;
import kuro.ui.screen.ScreenComponent;
import kuro.ui.widget.WidgetComponent4;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public class WorldComponent5 extends RegistryComponent4 {
   public static final double VALUE = -225000.0;
   public static final double VALUEAlt = 225000.0;
   public static final double VALUENext = 50000.0;
   public static final String[] TEXTARRAY = new String[]{
      "OWWWEEEEE", "OWWWEEEEE", "OWWWEEEEE", "OOOWEEEEE", "AAAAEEEEE", "AUUCCCCCE", "AUUCCCCCE", "CUCCCCCCC", "CUUUUUUCC"
   };
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12(
      "Position", "Screen corner for the minimap", "Top-Right", List.of("Top-Right", "Top-Left", "Bottom-Right", "Bottom-Left")
   );
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10("Scale", "Overall minimap scale multiplier", 1.0, 0.5, 2.5, 0.05)
      .computeAlt("x");
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10(
         "Map Size", "Base grid size before scale", 144.0, 90.0, 252.0, 9.0
      )
      .computeAlt(" px");
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10(
         "Margin X", "Horizontal distance from screen edge", 8.0, 0.0, 200.0, 2.0
      )
      .computeAlt(" px");
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10(
         "Margin Y", "Vertical distance from screen edge", 8.0, 0.0, 200.0, 2.0
      )
      .computeAlt(" px");
   public final kuro.core.world.WorldComponent10 refExtra = new kuro.core.world.WorldComponent10("Opacity", "Minimap opacity", 1.0, 0.5, 1.0, 0.05);
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Server Numbers", "Show server # (1-81) inside each cell", true);
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8("Show Coords", "Show current X / Z below the map", true);
   public final kuro.core.world.WorldComponent8 ref_8 = new kuro.core.world.WorldComponent8("Show Legend", "Show compact region color legend", true);
   public final kuro.core.world.WorldComponent8 ref_9 = new kuro.core.world.WorldComponent8(
      "Region Alerts", "Notify in chat when crossing into a new server/region", false
   );
   public static final Identifier IDENTIFIER = Identifier.of("kuroplus", "textures/hud/region_map.png");
   public static final int COUNT = 432;
   public static final char[] CHARRAY = new char[]{'O', 'W', 'E', 'A', 'U', 'C'};
   public static final String[] TEXTARRAYAlt = new String[]{"OC", "NW", "NE", "AS", "EW", "EC"};
   public static final String[] TEXTARRAYNext = new String[81];
   public int count = -1;

   public WorldComponent5() {
      super("Region Map", "DonutSMP 9x9 server region minimap (-225k to +225k) showing your live region & server #", RegistryMode.REFAlt);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8, this.ref_9);
   }

   @Override
   public void updateAlt() {
      this.count = -1;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.check_36() && !arg.checkAlt() && this.mc.player != null && this.ref_9.getBoolean()) {
         int num = computeInt(this.mc.player.getX());
         int num2 = computeInt(this.mc.player.getZ());
         int num3 = num2 * 9 + num + 1;
         if (this.count != -1 && num3 != this.count) {
            char ch = compute(num, num2);
            GuiComponent27.applyMain("§d[Region Map]§r Entered §f" + formatText(ch) + "§r (Server §e#" + num3 + "§r)");
         }

         this.count = num3;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent23 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (!GuiComponent18.matches(this.mc) || RegionmapModule.matches(this.mc)) {
            int num = this.mc.getWindow().getScaledWidth();
            int num2 = this.mc.getWindow().getScaledHeight();
            int num3 = this.refNext.getDoubleMain().intValue();
            byte byteVal = 8;
            byte byteVal2 = 20;
            int num4 = this.refAux.getBoolean() ? 14 : 0;
            int num5 = this.ref_8.getBoolean() ? 14 : 0;
            int num6 = num4 + num5;
            int num7 = num3 + 2 * byteVal;
            int num8 = byteVal2 + num3 + (num6 > 0 ? num6 + 6 : 0) + byteVal;
            float fVal = Math.min(num / 800.0F, num2 / 450.0F);
            float fVal2 = Math.min(this.refMain.getDoubleMain().floatValue() * fVal, num / 4.0F);
            float fVal3 = Math.min(this.refSub.getDoubleMain().floatValue() * fVal, num2 / 4.0F);
            float fVal4 = Math.min(num * 0.55F, num - fVal2 - 2.0F);
            float fVal5 = Math.min(num2 * 0.65F, num2 - fVal3 - 2.0F);
            float fVal6 = Math.min(this.refAlt.getDoubleMain().floatValue() * fVal, Math.min(fVal4 / num7, fVal5 / num8));
            if (!(fVal6 <= 0.0F)) {
               String str = this.ref.getTextMain();
               float[] fValArr = RegionmapModule.computeNext(
                  "render.regionmap", num7 * fVal6, num8 * fVal6, fVal2, fVal3, str.endsWith("Right"), str.startsWith("Bottom")
               );
               DrawContext ctx = arg.getDrawContext();
               ctx.createNewRootLayer();
               ctx.getMatrices().pushMatrix();

               try {
                  ctx.getMatrices().translate(fValArr[0], fValArr[1]);
                  ctx.getMatrices().scale(fVal6, fVal6);
                  this.apply(ctx, num3, byteVal, byteVal2, num7, num8, fVal6);
               } finally {
                  ctx.getMatrices().popMatrix();
               }

               ctx.createNewRootLayer();
               boolean flag = ScreenComponent.check();
               if (flag) {
                  ScreenComponent.apply(ctx, "regionmap");
               }

               ctx.getMatrices().pushMatrix();

               try {
                  ctx.getMatrices().translate(fValArr[0], fValArr[1]);
                  ctx.getMatrices().scale(fVal6, fVal6);
                  this.apply(ctx, num3, byteVal, byteVal2, num7, flag);
               } finally {
                  ctx.getMatrices().popMatrix();
                  if (flag) {
                     ScreenComponent.update();
                  }
               }
            }
         }
      }
   }

   public void apply(DrawContext drawContext, int i, int j, int k, int l, int m, float f) {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      int num = clickGUIModule == null ? -7632130 : clickGUIModule.getIntAlt();
      int num2 = (int)Math.round(255.0 * this.refExtra.getDoubleMain()) << 24;
      drawContext.fill(0, 0, l, m, num2 | computeInt(986898, num, 0.07F));
      drawContext.fill(j - 2, k - 2, j + i + 2, k + i + 2, num2 | 592139);
      drawContext.fill(j, 5, j + 2, 14, num);
      double dVal = this.mc.player.getX();
      double dVal2 = this.mc.player.getZ();
      int num3 = computeInt(dVal);
      int num4 = computeInt(dVal2);
      int num5 = i / 9;
      boolean flag = this.refCore.getBoolean() && num5 >= 14 && num5 * f >= 7.0F;
      float fVal = flag ? 432.0F : 0.0F;
      drawContext.drawTexture(RenderPipelines.GUI_TEXTURED, IDENTIFIER, j, k, fVal, 0.0F, i, i, 432, 432, 864, 432, num2 | 16777215);
      int num6 = j + num3 * num5;
      int num7 = k + num4 * num5;
      drawContext.fill(num6, num7, num6 + num5, num7 + 1, num);
      drawContext.fill(num6, num7 + num5 - 1, num6 + num5, num7 + num5, num);
      drawContext.fill(num6, num7 + 1, num6 + 1, num7 + num5 - 1, num);
      drawContext.fill(num6 + num5 - 1, num7 + 1, num6 + num5, num7 + num5 - 1, num);
      int num8 = computeInt(dVal, j, i);
      int num9 = computeInt(dVal2, k, i);
      drawContext.getMatrices().pushMatrix();

      try {
         drawContext.getMatrices().translate(num8, num9);
         drawContext.getMatrices().rotate((float)Math.toRadians(this.mc.player.getYaw() + 90.0F));
         drawContext.fill(0, -1, 7, 1, num);
      } finally {
         drawContext.getMatrices().popMatrix();
      }

      drawContext.fill(num8 - 2, num9 - 2, num8 + 3, num9 + 3, num);
      drawContext.fill(num8 - 1, num9 - 1, num8 + 2, num9 + 2, -1);
      int num10 = k + i + 6;
      if (this.refAux.getBoolean()) {
         num10 += 14;
      }

      if (this.ref_8.getBoolean()) {
         for (int num11 = 0; num11 < CHARRAY.length; num11++) {
            int num12 = j + num11 * i / CHARRAY.length;
            drawContext.fill(num12, num10 + 2, num12 + 4, num10 + 6, 0xFF000000 | computeInt(CHARRAY[num11]));
         }
      }
   }

   public void apply(DrawContext drawContext, int i, int j, int k, int l, boolean bl) {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      int num = clickGUIModule == null ? -7632130 : clickGUIModule.getIntAlt();
      double dVal = this.mc.player.getX();
      double dVal2 = this.mc.player.getZ();
      int num2 = computeInt(dVal);
      int num3 = computeInt(dVal2);
      int num4 = num3 * 9 + num2;
      String str = formatText(compute(num2, num3)) + " #" + TEXTARRAYNext[num4];
      float fVal = 9.5F;
      this.apply(drawContext, "Region", j + 5, 5.5F, fVal, WidgetComponent4.getInt(), true, bl);
      float fVal2 = this.computeFloat("Region", fVal, true, bl);
      float fVal3 = j + 5 + fVal2 + 6.0F;
      this.apply(drawContext, str, fVal3, 5.5F, l - j - fVal3, 1.0F, fVal, num, true, bl);
      int num5 = k + i + 6;
      if (this.refAux.getBoolean()) {
         boolean flag = dVal < -225000.0 || dVal > 225000.0 || dVal2 < -225000.0 || dVal2 > 225000.0;
         String str2 = "X: " + formatText(dVal) + "  Z: " + formatText(dVal2) + (flag ? " (OOB)" : "");
         this.apply(drawContext, str2, j, num5, i, 0.5F, 8.5F, -3881780, false, bl);
         num5 += 14;
      }

      if (this.ref_8.getBoolean()) {
         for (int num6 = 0; num6 < CHARRAY.length; num6++) {
            float fVal4 = j + (float)(num6 * i) / CHARRAY.length;
            this.apply(drawContext, TEXTARRAYAlt[num6], fVal4 + 6.0F, num5, (float)i / CHARRAY.length - 7.0F, 0.0F, 8.0F, -5066053, false, bl);
         }
      }
   }

   public float computeFloat(String string, float f, boolean bl, boolean bl2) {
      return bl2 ? ScreenComponent.computeFloat(string, f, bl) : this.mc.textRenderer.getWidth(string);
   }

   public void apply(DrawContext drawContext, String string, float f, float g, float h, int i, boolean bl, boolean bl2) {
      if (bl2) {
         ScreenComponent.apply(drawContext, string, f, g, h, i, bl, false);
      } else {
         drawContext.drawText(this.mc.textRenderer, string, Math.round(f), Math.round(g), i, false);
      }
   }

   public void apply(DrawContext drawContext, String string, float f, float g, float h, float i, float j, int k, boolean bl, boolean bl2) {
      float fVal = this.computeFloat(string, j, bl, bl2);
      if (!(fVal <= 0.0F)) {
         float fVal2 = Math.min(1.0F, h / fVal);
         if (bl2) {
            float fVal3 = j * fVal2;
            float fVal4 = this.computeFloat(string, fVal3, bl, true);
            float fVal5 = f + (h - fVal4) * i;
            float fVal6 = g + (j - fVal3) * 0.5F;
            ScreenComponent.apply(drawContext, string, fVal5, fVal6, fVal3, k, bl, false);
         } else {
            drawContext.getMatrices().pushMatrix();

            try {
               drawContext.getMatrices().translate(f + (h - fVal * fVal2) * i, g);
               drawContext.getMatrices().scale(fVal2, fVal2);
               drawContext.drawText(this.mc.textRenderer, string, 0, 0, k, false);
            } finally {
               drawContext.getMatrices().popMatrix();
            }
         }
      }
   }

   public static int computeInt(double d, int i, int j) {
      double dVal = Math.clamp((d - -225000.0) / 450000.0, 0.0, 1.0);
      return i + 2 + (int)Math.round(dVal * (j - 5));
   }

   public static int computeInt(double d) {
      int num = (int)Math.floor((d - -225000.0) / 50000.0);
      return Math.max(0, Math.min(8, num));
   }

   public static char compute(int i, int j) {
      return TEXTARRAY[j].charAt(i);
   }

   public static String formatText(char c) {
      return switch (c) {
         case 'A' -> "Asia";
         case 'C' -> "EU Central";
         case 'E' -> "NA East";
         case 'O' -> "Oceania";
         case 'U' -> "EU West";
         case 'W' -> "NA West";
         default -> "Unknown";
      };
   }

   public static int computeInt(char c) {
      return switch (c) {
         case 'A' -> 7686104;
         case 'C' -> 3438804;
         case 'E' -> 14179108;
         case 'O' -> 13394523;
         case 'U' -> 4171341;
         case 'W' -> 14526770;
         default -> 6710886;
      };
   }

   public static int computeInt(int i, int j, float f) {
      int num = i >> 16 & 0xFF;
      int num2 = i >> 8 & 0xFF;
      int num3 = i & 0xFF;
      int num4 = j >> 16 & 0xFF;
      int num5 = j >> 8 & 0xFF;
      int num6 = j & 0xFF;
      int num7 = Math.round(num + (num4 - num) * f);
      int num8 = Math.round(num2 + (num5 - num2) * f);
      int num9 = Math.round(num3 + (num6 - num3) * f);
      return num7 << 16 | num8 << 8 | num9;
   }

   public static String formatText(double d) {
      if (Math.abs(d) >= 1000.0) {
         long longVal = Math.round(Math.abs(d) / 100.0);
         return (d < 0.0 ? "-" : "") + longVal / 10L + "." + longVal % 10L + "k";
      } else {
         return String.valueOf(Math.round(d));
      }
   }

   static {
      for (int num = 0; num < TEXTARRAYNext.length; num++) {
         TEXTARRAYNext[num] = Integer.toString(num + 1);
      }
   }
}
