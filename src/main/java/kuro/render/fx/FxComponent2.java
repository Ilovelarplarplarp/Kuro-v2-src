package kuro.render.fx;

public final class FxComponent2 {
   public double value;
   public double valueAlt;
   public double valueNext;
   public final float aBn = (float)Math.random();
   public float aBo;
   public float aBp;
   public float aBq;
   public float amount;
   public float aBr;
   public float aBs;
   public float amountAlt;
   public float aBt = 1.0F;
   public float aBu = 0.08F;
   public float aBv = 0.08F;
   public int aBw = -1;
   public int aBx = -1;
   public FxComponent2.Mode aBy = FxComponent2.Mode.aBz;

   public FxComponent2 compute(double d, double e, double f) {
      this.aBo = (float)d;
      this.aBp = (float)e;
      this.aBq = (float)f;
      return this;
   }

   public FxComponent2 compute(double d, double e) {
      double dVal = Math.random() * Math.PI * 2.0;
      double dVal2 = Math.asin(Math.random() * 2.0 - 1.0);
      return this.compute(Math.cos(dVal) * Math.cos(dVal2) * d, Math.sin(dVal2) * d + e, Math.sin(dVal) * Math.cos(dVal2) * d);
   }

   public FxComponent2 computeAlt(double d) {
      this.aBt = (float)Math.max(0.01, d) * (0.8F + 0.4F * this.aBn);
      return this;
   }

   public FxComponent2 computeAlt(double d, double e) {
      float fVal = 0.78F + 0.44F * (this.aBn * 7.0F % 1.0F);
      this.aBu = (float)d * fVal;
      this.aBv = (float)e * fVal;
      return this;
   }

   public FxComponent2 computeMain(double d) {
      return this.computeAlt(d, d);
   }

   public FxComponent2 compute(int i, int j) {
      this.aBw = i;
      this.aBx = j;
      return this;
   }

   public FxComponent2 compute(int i) {
      return this.compute(i, i);
   }

   public FxComponent2 computeNext(double d) {
      this.amount = (float)d;
      return this;
   }

   public FxComponent2 compute(double d) {
      this.aBr = (float)d;
      return this;
   }

   public FxComponent2 computeSub(double d) {
      this.aBs = (float)d;
      return this;
   }

   public FxComponent2 compute(FxComponent2.Mode arg) {
      this.aBy = arg;
      return this;
   }

   public boolean matches(float f) {
      this.amountAlt += f;
      if (this.amountAlt >= this.aBt) {
         return false;
      }

      this.aBp = this.aBp - this.amount * f;
      float fVal = (float)Math.exp(-this.aBr * f);
      this.aBo *= fVal;
      this.aBp *= fVal;
      this.aBq *= fVal;
      this.value = this.value + this.aBo * f;
      this.valueAlt = this.valueAlt + this.aBp * f;
      this.valueNext = this.valueNext + this.aBq * f;
      if (this.aBs != 0.0F) {
         float fVal2 = this.amountAlt * (2.1F + this.aBn * 2.3F) + this.aBn * 40.0F;
         this.value = this.value + Math.sin(fVal2) * this.aBs * f;
         this.valueAlt = this.valueAlt + Math.sin(fVal2 * 0.7F + 2.0F) * this.aBs * 0.5 * f;
         this.valueNext = this.valueNext + Math.cos(fVal2 * 1.3F) * this.aBs * f;
      }

      return true;
   }

   public void apply(FxComponent3 arg) {
      float fVal = this.amountAlt / this.aBt;
      int num = FxComponent.computeInt(this.aBw, this.aBx, FxComponent.computeFloat(0.1F, 1.0F, fVal));
      int num2 = FxComponent.computeIntNext(
         FxComponent.computeInt(num | 16777215, num, FxComponent.computeFloat(0.0F, 0.22F, fVal)),
         FxComponent.computeFloat(0.0F, 0.06F, fVal)
            * (1.0F - FxComponent.computeFloat(0.62F, 1.0F, fVal))
            * arg.computeFloat(this.value, this.valueAlt, this.valueNext)
      );
      if (num2 >>> 24 != 0) {
         float fVal2 = (this.aBu + (this.aBv - this.aBu) * FxComponent.computeFloatAlt(fVal)) * FxComponent.computeFloat(fVal * 6.0F);
         switch (this.aBy) {
            case aBz:
               arg.apply(this.value, this.valueAlt, this.valueNext, fVal2, num2);
               break;
            case aBA:
               arg.applyNext(this.value, this.valueAlt, this.valueNext, fVal2, num2);
               break;
            case aBB:
               arg.applyAlt(this.value, this.valueAlt, this.valueNext, fVal2, num2);
               break;
            case aBC:
               arg.apply(this.value, this.valueAlt, this.valueNext, this.aBo * 0.06F, this.aBp * 0.06F, this.aBq * 0.06F, fVal2, num2);
               arg.apply(this.value, this.valueAlt, this.valueNext, fVal2 * 1.6F, FxComponent.computeIntNext(num2, 0.7F));
               break;
            case aBD:
               arg.applyAlt(this.value, this.valueAlt, this.valueNext, fVal2, Math.max(0.02F, fVal2 * 0.12F), num2);
         }
      }
   }

   public enum Mode {
      aBz,
      aBA,
      aBB,
      aBC,
      aBD;
   }
}
