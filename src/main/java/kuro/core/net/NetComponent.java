package kuro.core.net;

import java.util.Arrays;
import java.util.Random;

public final class NetComponent {
   public static final int COUNT = 3;
   public static final float AMOUNT = 0.016F;
   public static final float AMOUNTAlt = 0.09F;
   public final Random random;
   public final float[] amountArray = new float[3];
   public final float[] amountArrayAlt = new float[3];
   public final float[] amountArrayNext = new float[3];
   public final float[] amountArrayMain = new float[3];
   public final float[] amountArraySub = new float[3];
   public final boolean[] flagArray = new boolean[3];
   public float amount;
   public float amountAlt;
   public float amountNext;
   public float amountMain;
   public float amountSub;
   public float amountExtra = 0.07F;
   public float amountCore = 0.92F;
   public float amountAux;
   public float amount_8 = 0.12F;
   public float amount_9;
   public float amount_10;
   public float amount_11;
   public float amount_12;
   public float amount_13;
   public float amount_14 = 140.0F;
   public float amount_15 = 210.0F;
   public float amount_16 = 1.0F;
   public float amount_17 = 1080.0F;
   public float amount_18 = 0.3F;
   public float amount_19;
   public float amount_20;
   public float amount_21 = 1.0F;
   public float amount_22;
   public float amount_23;
   public float amount_24;
   public float amount_25;

   public NetComponent(Random random) {
      this.random = random;
   }

   public void applyAlt(float f, float g, float h, float i, float j) {
      this.amount_14 = Math.min(f, g);
      this.amount_15 = Math.max(f, g);
      this.amount_16 = Math.clamp(h, 0.5F, 1.0F);
      this.amount_17 = Math.max(60.0F, i);
      this.amount_18 = Math.max(0.0F, j);
   }

   public void apply(float f) {
      this.amount_21 = Math.clamp(f, 0.1F, 1.0F);
   }

   public float getFloat() {
      return this.computeFloat(this.amount_14, this.amount_15) / 1000.0F;
   }

   public void updateAlt() {
      Arrays.fill(this.flagArray, false);
      this.amountMain = this.amountSub = this.amountAux = this.amount_9 = this.amount_10 = this.amount_13 = 0.0F;
      this.amount_11 = this.amount_12 = this.amount_22 = this.amount_23 = this.amount_24 = this.amount_25 = 0.0F;
   }

   public void update() {
      this.amount_10 = this.getFloat();
      this.amountMain = this.amountSub = 0.0F;
      this.amountAux = 0.0F;
   }

   public void apply(float f, float g) {
      this.matches(f, 0.0F, 0.07F, 0.07F);
   }

   public float[] compute(float f) {
      Arrays.fill(this.flagArray, false);
      float fVal = (float)Math.exp(-f / 0.1F);
      this.amount_22 *= fVal;
      this.amount_23 *= fVal;
      this.amount_24 *= fVal;
      this.amount_25 *= fVal;
      return new float[]{this.amount_24 * f, this.amount_25 * f};
   }

   public float[] compute(float f, float g, float h, float i, float j, float k, float l, float m, float n) {
      this.amountNext = l;
      if (this.amount_10 > 0.0F) {
         this.amount_10 -= n;
         i = 0.0F;
         h = 0.0F;
      }

      if (Math.abs(h) > 40.0F) {
         float fVal = Math.signum(h);
         if (this.amount_20 != 0.0F && fVal != this.amount_20 && this.amount_19 <= 0.0F) {
            float fVal2 = this.getFloat();
            this.amount_19 = fVal2 * 0.5F * (1.0F - this.amount_16) / 0.15F + Math.min(0.15F, Math.max(0.0F, fVal2 - 0.21F));
         }

         this.amount_20 = fVal;
      }

      if (this.amount_19 > 0.0F) {
         this.amount_19 -= n;
         h = 0.0F;
      }

      float fVal3 = 1.0F - (float)Math.exp(-n * this.amount_21 / this.amountExtra);
      this.amountMain = this.amountMain
         + (h * Math.min(1.0F, this.amountCore * this.amount_16 * this.amount_16 + 0.5F * l * this.amount_16) - this.amountMain) * fVal3;
      float fVal4 = (4.0F + 2.0F * l) * this.amount_21;
      float fVal5 = (45.0F + 15.0F * l) * this.amount_21;
      float fVal6 = Math.abs(g) < k * (0.25F - 0.17F * l) ? 0.0F : Math.clamp(g * fVal4, -fVal5, fVal5);
      fVal6 += Math.clamp(i, -320.0F, 320.0F) * (0.92F + 0.08F * l);
      this.amountSub = this.amountSub + (fVal6 - this.amountSub) * (1.0F - (float)Math.exp(-n * this.amount_21 / (0.05F - 0.02F * l)));
      this.amount = h - this.amountMain;
      this.amountAlt = i - this.amountSub;
      float fVal7 = this.amountMain;
      float fVal8 = this.amountSub;
      float fVal9 = 0.0F;
      float fVal10 = 0.0F;

      for (int num = 0; num < 3; num++) {
         if (this.flagArray[num]) {
            float fVal11 = this.amountArrayNext[num];
            this.amountArrayNext[num] = this.amountArrayNext[num] + n;
            float fVal12 = computeFloat(fVal11 / this.amountArrayMain[num]);
            float fVal13 = computeFloat(this.amountArrayNext[num] / this.amountArrayMain[num]);
            float fVal14 = computeFloat(fVal11 / this.amountArraySub[num]);
            float fVal15 = computeFloat(this.amountArrayNext[num] / this.amountArraySub[num]);
            fVal7 += this.amountArray[num] * (fVal13 - fVal12) / n;
            fVal8 += this.amountArrayAlt[num] * (fVal15 - fVal14) / n;
            fVal9 += this.amountArray[num] * (1.0F - fVal13);
            fVal10 += this.amountArrayAlt[num] * (1.0F - fVal15);
            if (fVal13 >= 1.0F && fVal15 >= 1.0F) {
               this.flagArray[num] = false;
            }
         }
      }

      float fVal16 = f - fVal9;
      float fVal17 = g - fVal10;
      float fVal18 = Math.max(0.3F, j * (0.6F + (1.0F - this.amount_16) * 1.6F)) + Math.max(0.0F, this.amount_18 - 0.3F);
      float fVal19 = Math.max(0.3F, k * 1.1F);
      boolean flag = Math.abs(fVal16) > fVal18;
      float fVal20 = -Math.signum(fVal16) * this.amount;
      boolean flag2 = flag && l < 0.5F && Math.abs(fVal17) <= fVal19 && fVal20 > 0.0F && Math.abs(fVal16) - fVal18 <= fVal20 * 0.1F;
      this.amountAux = flag && !flag2 ? this.amountAux + n : 0.0F;
      this.amount_9 -= n;
      boolean flag3 = flag && this.amount_10 <= 0.0F && this.amountAux >= this.amount_8 * (0.7F - 0.3F * l);
      boolean flag4 = Math.abs(fVal16) > Math.max(fVal18 * 3.0F, j * 2.5F);
      if (flag3 && flag4 && this.amount_9 <= 0.0F) {
         this.apply(fVal16, fVal17, j, k, m);
      }

      float fVal21 = flag3 && !flag4 && !this.check() ? fVal16 - Math.signum(fVal16) * fVal18 * (0.6F - 0.3F * l) : 0.0F;
      float fVal22 = (90.0F + 90.0F * l) / m;
      this.amount_13 = this.amount_13 + (Math.clamp(fVal21 * (12.0F + 8.0F * l) / m, -fVal22, fVal22) - this.amount_13) * (1.0F - (float)Math.exp(-n / 0.07F));
      fVal7 += this.amount_13;
      float fVal23 = (float)Math.hypot(fVal7, fVal8);
      float fVal24 = (0.4F + 0.01F * fVal23) * (1.0F - 0.2F * l) * (2.2F - 1.4F * this.amount_16);
      float fVal25 = (float)Math.sqrt(2.0F * n / 0.09F);
      float fVal26 = n / 0.09F;
      this.amount_11 = this.amount_11 + (-this.amount_11 * Math.min(1.0F, fVal26) + fVal24 * fVal25 * (float)this.random.nextGaussian());
      fVal7 += this.amount_11;
      fVal8 += this.amount_12;
      float fVal27 = 1.0F - (float)Math.exp(-n / 0.016F);
      this.amount_22 = this.amount_22 + (fVal7 - this.amount_22) * fVal27;
      this.amount_23 = this.amount_23 + (fVal8 - this.amount_23) * fVal27;
      this.amount_24 = this.amount_24 + (this.amount_22 - this.amount_24) * fVal27;
      this.amount_25 = this.amount_25 + (this.amount_23 - this.amount_25) * fVal27;
      float fVal28 = (float)Math.hypot(this.amount_24, this.amount_25);
      if (fVal28 > this.amount_17) {
         this.amount_24 = this.amount_24 * (this.amount_17 / fVal28);
         this.amount_25 = this.amount_25 * (this.amount_17 / fVal28);
      }

      return new float[]{this.amount_24 * n, this.amount_25 * n};
   }

   public boolean check() {
      for (boolean flag : this.flagArray) {
         if (flag) {
            return true;
         }
      }

      return false;
   }

   public void apply(float f, float g, float h, float i, float j) {
      float fVal = (float)Math.hypot(f, g);
      float fVal2 = (0.055F + 0.052F * (float)(Math.log(1.0 + fVal / Math.max(0.5, 2.0 * h)) / Math.log(2.0))) * j * this.computeFloat(0.88F, 1.15F);
      fVal2 = Math.clamp(fVal2, 0.07F, 0.42F);
      float fVal3 = Math.clamp(0.96F + 0.045F * (float)this.random.nextGaussian(), 0.84F, 1.0F);
      float fVal4 = (0.8F + 0.15F * this.amountNext) * fVal2;
      float fVal5 = f + this.amount * fVal4;
      float fVal6 = Math.min(Math.abs(fVal5), h * this.computeFloat(0.15F - 0.05F * this.amountNext, 0.45F - 0.15F * this.amountNext));
      float fVal7 = (fVal5 - Math.signum(fVal5) * fVal6) * fVal3 + Math.signum(fVal5) * fVal6 * this.computeFloat(0.0F, 0.5F);
      float fVal8 = 0.0F;
      if (this.matches(fVal7, fVal8, fVal2, fVal2 * this.computeFloat(1.05F, 1.3F))) {
         this.amount_9 = fVal2 + this.computeFloat(0.05F, 0.12F) * (1.0F - 0.3F * this.amountNext);
         this.amountAux = 0.0F;
         this.amount_8 = this.getFloat() * this.computeFloat(0.45F, 0.7F);
         this.amountExtra = this.computeFloat(0.05F, 0.09F);
         this.amountCore = this.computeFloat(0.85F, 1.0F);
      }
   }

   public boolean matches(float f, float g, float h, float i) {
      for (int num = 0; num < 3; num++) {
         if (!this.flagArray[num]) {
            this.flagArray[num] = true;
            this.amountArray[num] = f;
            this.amountArrayAlt[num] = g;
            this.amountArrayNext[num] = 0.0F;
            this.amountArrayMain[num] = h;
            this.amountArraySub[num] = i;
            return true;
         }
      }

      return false;
   }

   public static float computeFloat(float f) {
      if (f <= 0.0F) {
         return 0.0F;
      } else {
         return f >= 1.0F ? 1.0F : f * f * f * (10.0F + f * (-15.0F + 6.0F * f));
      }
   }

   public float computeFloat(float f, float g) {
      return f + this.random.nextFloat() * (g - f);
   }
}
