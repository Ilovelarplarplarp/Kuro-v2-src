package kuro.ui.screen;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public abstract class ScreenComponent21 {
   public static final int afT = 150;
   public static final int afU = 42;
   public static final int afV = 28;
   public static final int afW = 8;
   public static final int afX = 7;
   public final String afY;
   public int count;
   public int countAlt;
   public boolean afZ;
   public final ScreenComponent24 aga = new ScreenComponent24(1.0F);
   public boolean agb = true;
   public int agc;
   public int QR;
   public int agd;
   public int age;

   public ScreenComponent21(String string) {
      this.afY = string;
   }

   public abstract int computeInt(ScreenScreen3 arg);

   public abstract void apply(DrawContext drawContext, TextRenderer textRenderer, ScreenScreen3 arg, int i, int j, int k);

   public abstract void apply(ScreenScreen3 arg, double d, double e, int i, int j);

   public final int getInt() {
      return 42 + this.agc;
   }

   public final boolean matches(double d, double e) {
      return d >= this.count && d < this.count + 150 && e >= this.countAlt && e < this.countAlt + this.getInt();
   }

   public final void apply(DrawContext drawContext, TextRenderer textRenderer, ScreenScreen3 arg, int i, int j) {
      boolean flag = this instanceof ScreenComponent11 screenComponent11 && !arg.getText().isEmpty() && screenComponent11.computeInt(arg.getText()) > 0;
      this.aga.apply(this.agb && (!this.afZ || flag));
      float fVal = this.aga.computeFloat(arg.getFloat(), 90.0F);
      int num = this.computeInt(arg);
      this.agd = num;
      this.age = Math.min(num, Math.max(0, arg.computeInt(this) - this.countAlt - 42));
      this.QR = Math.clamp(this.QR, 0, Math.max(0, num - this.age));
      this.agc = Math.round(this.age * fVal);
      float fVal2 = 7.0F;
      float fVal3 = this.agc > 0 ? 0.0F : fVal2;
      if (ScreenComponent20.abu) {
         float fVal4 = 0.5F + 0.5F * (float)Math.sin(ScreenComponent20.abv * 3.0F);
         ScreenComponent.apply(
            drawContext,
            this.count,
            this.countAlt,
            this.count + 150,
            this.countAlt + 42 + this.agc,
            6.0F,
            9.0F + 6.0F * fVal4,
            ScreenComponent20.computeInt(0.8F, 0.8F, 0.45F + 0.3F * fVal4)
         );
         ScreenComponent.apply(
            drawContext,
            this.count,
            this.countAlt,
            this.count + 150,
            this.countAlt + 42,
            fVal2,
            fVal2,
            fVal3,
            fVal3,
            ScreenComponent20.computeInt(0.0F, 0.85F, 1.0F),
            ScreenComponent20.computeInt(0.33F, 0.85F, 1.0F),
            this.count,
            this.countAlt,
            this.count + 150,
            this.countAlt + 42
         );
         ScreenComponent20.apply(drawContext, textRenderer, this.afY, this.count + 5, this.countAlt + 8 + 1.5F, 9.5F, -1, true, true);
      } else {
         ScreenComponent.apply(drawContext, this.count, this.countAlt, this.count + 150, this.countAlt + 42 + this.agc, 11.0F, 8.0F, 1342177280);
         ScreenComponent.apply(drawContext, this.count, this.countAlt, this.count + 150, this.countAlt + 42 + this.agc, 11.0F, -602597857);
         ScreenComponent.applyAlt(drawContext, this.count, this.countAlt, this.count + 150, this.countAlt + 42 + this.agc, 11.0F, 0.6F, 318767103);
         float fVal5 = ScreenComponent20.computeInt(textRenderer, this.afY, 10.5F, false);
         float fVal6 = this.count + (150.0F - fVal5 - 14.0F) / 2.0F;
         if ("Donut".equals(this.afY)) {
            apply(drawContext, fVal6 + 4.0F, this.countAlt + 21.0F);
         } else {
            ScreenComponent20.apply(drawContext, this.afY, fVal6 + 4.0F, this.countAlt + 21.0F, ScreenComponent20.count);
         }

         ScreenComponent20.apply(drawContext, textRenderer, this.afY, fVal6 + 14.0F, this.countAlt + 16, 10.5F, -1184270, false, false);
         ScreenComponent20.apply(
            drawContext, this.count + 150 - 9, this.countAlt + 21.0F, this.afZ ? 1.0F : -1.0F, ScreenComponent20.computeInt(-7434596, 0.5F)
         );
         if (this.agc > 0) {
            ScreenComponent.applyNext(drawContext, this.count + 6, this.countAlt + 42 - 1, this.count + 150 - 6, this.countAlt + 42, 335544319);
         }
      }

      if (ScreenComponent20.abu && "Donut".equals(this.afY)) {
         apply(drawContext, this.count + 9, this.countAlt + 21.0F);
      }

      if (this.agc > 0) {
         float fVal7 = Math.min(fVal2, this.agc);
         if (ScreenComponent20.abu) {
            ScreenComponent.apply(
               drawContext,
               this.count,
               this.countAlt + 42,
               this.count + 150,
               this.countAlt + 42 + this.agc,
               0.0F,
               0.0F,
               fVal7,
               fVal7,
               -500561334,
               -502653366,
               this.count,
               this.countAlt + 42,
               this.count + 60.0F,
               this.countAlt + 42 + this.agc
            );
         }

         ScreenComponent.apply(drawContext, this.count, this.countAlt + 42, this.count + 150, this.countAlt + 42 + this.agc);
         this.apply(
            drawContext,
            textRenderer,
            arg,
            this.countAlt + 42 - this.QR,
            i,
            j >= this.countAlt + 42 && j < this.countAlt + 42 + this.agc ? j : Integer.MIN_VALUE
         );
         ScreenComponent.apply(drawContext);
         if (num > this.age && this.agc > 0) {
            float fVal8 = Math.max(12.0F, (float)this.agc * this.age / num);
            float fVal9 = this.countAlt + 42 + (this.agc - fVal8) * this.QR / Math.max(1.0F, num - this.age);
            ScreenComponent.apply(
               drawContext,
               this.count + 150 - 2.5F,
               fVal9,
               this.count + 150 - 1,
               fVal9 + fVal8,
               0.75F,
               ScreenComponent20.computeInt(ScreenComponent20.count, 0.6F)
            );
         }
      }
   }

   public final boolean matches(ScreenScreen3 arg, double d, double e, int i) {
      if (!this.matches(d, e)) {
         return false;
      }

      if (e < this.countAlt + 42) {
         if (i == 0 && d >= this.count + 150 - 30) {
            this.afZ = !this.afZ;
         } else if (i == 0) {
            arg.apply(this, d, e);
         } else if (i == 1) {
            this.afZ = !this.afZ;
         }
      } else if (this.aga.check()) {
         this.apply(arg, d, e, i, this.countAlt + 42 - this.QR);
      }

      return true;
   }

   public void apply(double d) {
      this.QR = Math.clamp(this.QR - (int)Math.round(d * 28.0 * 2.0), 0, Math.max(0, this.agd - this.age));
   }

   public static void apply(DrawContext drawContext, float f, float g) {
      ScreenComponent.apply(drawContext, f, g, 5.4F, -15856108);
      ScreenComponent.apply(drawContext, f, g, 4.4F, -2712988);
      ScreenComponent.apply(drawContext, f, g - 0.35F, 3.6F, ScreenComponent20.count);
      ScreenComponent.apply(drawContext, f - 2.0F, g + 2.15F, 1.15F, ScreenComponent20.count);
      ScreenComponent.apply(drawContext, f, g + 2.55F, 1.2F, ScreenComponent20.count);
      ScreenComponent.apply(drawContext, f + 2.0F, g + 2.1F, 1.1F, ScreenComponent20.count);
      ScreenComponent.apply(drawContext, f, g + 0.1F, 1.75F, -2712988);
      ScreenComponent.apply(drawContext, f, g + 0.1F, 1.45F, 0.7F, -15856108);
      ScreenComponent.apply(drawContext, f, g + 0.1F, 1.1F, -723722);
   }
}
