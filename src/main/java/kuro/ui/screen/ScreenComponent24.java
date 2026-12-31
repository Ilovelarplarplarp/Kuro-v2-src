package kuro.ui.screen;

public final class ScreenComponent24 {
   public float aau;
   public float aav;

   public ScreenComponent24(float f) {
      this.aau = this.aav = f;
   }

   public void apply(boolean bl) {
      this.aav = bl ? 1.0F : 0.0F;
   }

   public float computeFloat(float f, float g) {
      if (!ScreenComponent20.abr) {
         this.aau = this.aav;
      } else if (this.aau < this.aav) {
         this.aau = Math.min(this.aav, this.aau + f * 1000.0F / g);
      } else if (this.aau > this.aav) {
         this.aau = Math.max(this.aav, this.aau - f * 1000.0F / g);
      }

      return this.getFloat();
   }

   public float getFloat() {
      float fVal = 1.0F - this.aau;
      return 1.0F - fVal * fVal * fVal;
   }

   public boolean check() {
      return this.aau == this.aav;
   }

   public void apply(float f) {
      this.aau = this.aav = f;
   }

   public static float computeFloat(float f, float g, float h) {
      if (!ScreenComponent20.abr) {
         return g;
      }

      float fVal = f + (g - f) * (1.0F - (float)Math.exp(-h * 28.0F));
      return Math.abs(g - fVal) < 0.001F ? g : fVal;
   }
}
