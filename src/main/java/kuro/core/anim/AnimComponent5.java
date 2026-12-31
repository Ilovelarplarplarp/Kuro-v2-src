package kuro.core.anim;

import kuro.core.tween.TweenComponent;
import net.minecraft.client.MinecraftClient;

public class AnimComponent5 extends AnimComponent2 {
   public static final float AMOUNT = -999.0F;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public float amount;
   public float amountAlt;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public boolean flagMain;
   public boolean flagSub;

   public AnimComponent5(float f, float g) {
      this.amount = f;
      this.amountAlt = g;
   }

   public AnimComponent5(AnimComponent3 arg) {
      this(arg.getFloat(), arg.getFloatAlt());
   }

   public float getFloatMain() {
      return this.amount;
   }

   public float getFloatAlt() {
      return this.amountAlt;
   }

   public float getFloatExt() {
      return AnimComponent.REF.getFloatMain();
   }

   public float getFloatSub() {
      return AnimComponent.REF.getFloatExtra();
   }

   public boolean checkAux() {
      return this.flag;
   }

   public void applyExt(boolean bl) {
      this.flag = bl;
   }

   public boolean checkNext() {
      return this.flagAlt;
   }

   public void applySub(boolean bl) {
      this.flagAlt = bl;
   }

   public boolean checkCore() {
      return this.flagNext;
   }

   public void applyNext(boolean bl) {
      this.flagNext = bl;
   }

   public boolean checkEx() {
      return this.flagMain;
   }

   public void applyCore(boolean bl) {
      this.flagMain = bl;
   }

   public boolean checkMain() {
      return this.flagSub;
   }

   public void applyEx(boolean bl) {
      this.flagSub = bl;
   }

   public void apply(float f, float g) {
      this.amount = f;
      this.amountAlt = g;
      this.applyMain(false);
   }

   public void apply(AnimComponent3 arg) {
      this.apply(arg.getFloat(), arg.getFloatAlt());
   }

   public float getFloatExtra() {
      float fVal = AnimComponent.REF.getFloat() * 0.6F + 0.2F;
      return fVal * fVal * fVal * 8.0F;
   }

   public boolean matches(double d) {
      float fVal = this.getFloatExtra() * 0.15F;
      return Math.round(d / fVal) > Math.max(Math.round(this.amount / fVal), 0L);
   }

   @Override
   public boolean check() {
      if (this.amount == -999.0F) {
         return true;
      }

      float fVal = this.getFloatExtra();
      float fVal2 = this.getFloatExt() + (int)this.amountNext * fVal * 0.15F;
      float fVal3 = this.getFloatSub() - (int)(-this.amountMain) * fVal * 0.15F;
      double dVal = TweenComponent.computeFloat((this.amount - fVal2) % 360.0F);
      double dVal2 = TweenComponent.computeFloat((this.amountAlt - fVal3) % 360.0F);
      double dVal3 = Math.abs(dVal);
      if (!this.matches(dVal3)) {
         return true;
      }

      double dVal4 = this.getFloatEx() * 0.25;
      double dVal5 = dVal3 / Math.abs(dVal2);
      if (this.flagAlt && dVal5 < 1.0) {
         dVal4 *= dVal5;
      }

      dVal4 = this.computeDouble(dVal4, dVal3);
      this.amountNext = this.computeFloat(this.amountNext, dVal, dVal4);
      return false;
   }

   @Override
   public boolean checkExtra() {
      if (this.amountAlt == -999.0F) {
         return true;
      }

      float fVal = this.getFloatSub() == -90.0F ? -89.99F : this.getFloatSub();
      float fVal2 = this.getFloatExtra();
      float fVal3 = this.getFloatExt() + (int)this.amountNext * fVal2 * 0.15F;
      float fVal4 = fVal - (int)(-this.amountMain) * fVal2 * 0.15F;
      double dVal = TweenComponent.computeFloat((this.amount - fVal3) % 360.0F);
      double dVal2 = TweenComponent.computeFloat((this.amountAlt - fVal4) % 360.0F);
      double dVal3 = Math.abs(dVal2);
      if (!this.matches(dVal3)) {
         return true;
      }

      double dVal4 = this.getFloatEx() * 0.25;
      double dVal5 = dVal3 / Math.abs(dVal);
      if (this.flagAlt && dVal5 < 1.0) {
         dVal4 *= dVal5;
      }

      dVal4 = this.computeDoubleAlt(dVal4, dVal3);
      this.amountMain = this.computeFloat(this.amountMain, dVal2, dVal4);
      return false;
   }

   public double computeDouble(double d, double e) {
      if (this.flagSub) {
         return d * (225.0 + e) / 180.0;
      }

      if (this.flagMain) {
         return d + e * 0.05;
      }

      if (!this.flagNext) {
         return d;
      }

      double dVal = e / 100.0 + 0.7;
      double dVal2 = 0.4 + 2.0 * Math.pow(dVal, 3.0) + Math.pow(dVal, 2.0);
      return d * Math.min(Math.max(1.0, dVal2), 4.0);
   }

   public double computeDoubleAlt(double d, double e) {
      if (this.flagSub) {
         return d * (135.0 + e) / 90.0;
      }

      if (this.flagMain) {
         return d + e * 0.05;
      }

      if (!this.flagNext) {
         return d;
      }

      double dVal = e / 75.0 + 0.7;
      double dVal2 = 0.4 + 2.0 * Math.pow(dVal, 3.0) + Math.pow(dVal, 2.0);
      return d * Math.max(1.0, dVal2);
   }

   public float computeFloat(float f, double d, double e) {
      if (!this.flag) {
         return (float)(d > 0.0 ? f + e : f - e);
      }

      double dVal = Math.abs(d / (this.getFloatExtra() * 0.15F));
      double dVal2 = Math.min(e, dVal);
      return (float)(d > 0.0 ? f + dVal2 : f - dVal2);
   }
}
