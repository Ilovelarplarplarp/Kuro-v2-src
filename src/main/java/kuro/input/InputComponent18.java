package kuro.input;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

public class InputComponent18 extends InputComponent19 {
   public static final float Jm = -999.0F;
   public float amount;
   public float amountAlt;
   public boolean flag;
   public boolean flagAlt;
   public boolean Jn;
   public boolean flagNext;
   public boolean flagMain;
   public boolean flagSub;

   public InputComponent18(float f, float g) {
      this.amount = f;
      this.amountAlt = g;
   }

   public InputComponent18(InputComponent5 arg) {
      this(arg.getFloatMain(), arg.getFloatNext());
   }

   public float getFloatSub() {
      return this.amount;
   }

   public float getFloatExt() {
      return this.amountAlt;
   }

   public void apply(float f, float g) {
      this.amount = f;
      this.amountAlt = g;
      this.applyEx(false);
   }

   public void apply(InputComponent5 arg) {
      this.apply(arg.getFloatMain(), arg.getFloatNext());
   }

   public float getFloatMain() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      return minecraftClient.player != null ? minecraftClient.player.getYaw() : 0.0F;
   }

   public float getFloatCore() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      return minecraftClient.player != null ? minecraftClient.player.getPitch() : 0.0F;
   }

   public void applyAux(boolean bl) {
      this.flag = bl;
   }

   public boolean check_10() {
      return this.flag;
   }

   public void applyMain(boolean bl) {
      this.flagAlt = bl;
   }

   public boolean checkEx() {
      return this.flagAlt;
   }

   public void applySub(boolean bl) {
      this.Jn = bl;
   }

   public boolean checkAux() {
      return this.Jn;
   }

   public void apply(boolean bl) {
      this.flagNext = bl;
   }

   public boolean checkExt() {
      return this.flagNext;
   }

   public void applyNext(boolean bl) {
      this.flagMain = bl;
   }

   public boolean checkMain() {
      return this.flagMain;
   }

   public void apply_10(boolean bl) {
      this.flagSub = bl;
   }

   public boolean checkExtra() {
      return this.flagSub;
   }

   @Override
   public boolean checkAlt() {
      if (this.amount == -999.0F) {
         return true;
      }

      float fVal = this.getFloatNext();
      float fVal2 = this.getFloatMain() + (int)this.amountSub * fVal * 0.15F;
      float fVal3 = this.getFloatCore() - (int)(-this.amountExtra) * fVal * 0.15F;
      double dVal = MathHelper.wrapDegrees((this.amount - fVal2) % 360.0F);
      double dVal2 = MathHelper.wrapDegrees((this.amountAlt - fVal3) % 360.0F);
      double dVal3 = Math.abs(dVal);
      if (!this.matches(dVal3)) {
         return true;
      }

      double dVal4 = this.getFloat() * 0.25;
      double dVal5 = dVal3 / Math.abs(dVal2);
      if (this.flagAlt && dVal5 < 1.0) {
         dVal4 *= dVal5;
      }

      dVal4 = this.computeDouble(dVal4, dVal3);
      this.amountSub = this.computeFloat(this.amountSub, dVal, dVal4);
      return false;
   }

   @Override
   public boolean checkSub() {
      if (this.amountAlt == -999.0F) {
         return true;
      }

      float fVal = this.getFloatCore() == -90.0F ? -89.99F : this.getFloatCore();
      float fVal2 = this.getFloatNext();
      float fVal3 = this.getFloatMain() + (int)this.amountSub * fVal2 * 0.15F;
      float fVal4 = fVal - (int)(-this.amountExtra) * fVal2 * 0.15F;
      double dVal = MathHelper.wrapDegrees((this.amount - fVal3) % 360.0F);
      double dVal2 = MathHelper.wrapDegrees((this.amountAlt - fVal4) % 360.0F);
      double dVal3 = Math.abs(dVal2);
      if (!this.matches(dVal3)) {
         return true;
      }

      double dVal4 = this.getFloat() * 0.25;
      double dVal5 = dVal3 / Math.abs(dVal);
      if (this.flagAlt && dVal5 < 1.0) {
         dVal4 *= dVal5;
      }

      dVal4 = this.computeDoubleAlt(dVal4, dVal3);
      this.amountExtra = this.computeFloat(this.amountExtra, dVal2, dVal4);
      return false;
   }

   @Override
   public void updateMain() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (this.checkAux() && minecraftClient.player != null) {
         if (minecraftClient.player.getYaw() != this.amountNext) {
            minecraftClient.player.setYaw(this.amountNext);
         }

         if (minecraftClient.player.lastYaw != this.JL) {
            minecraftClient.player.lastYaw = this.JL;
         }

         if (minecraftClient.player.getPitch() != this.amountMain) {
            minecraftClient.player.setPitch(this.amountMain);
         }

         if (minecraftClient.player.lastPitch != this.JM) {
            minecraftClient.player.lastPitch = this.JM;
         }
      }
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

      double dVal = e / 100.0;
      double dVal2 = dVal + 0.7;
      double dVal3 = 0.4 + 2.0 * Math.pow(dVal2, 3.0) + Math.pow(dVal2, 2.0);
      return d * Math.min(Math.max(1.0, dVal3), 4.0);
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

      double dVal = e / 75.0;
      double dVal2 = dVal + 0.7;
      double dVal3 = 0.4 + 2.0 * Math.pow(dVal2, 3.0) + Math.pow(dVal2, 2.0);
      return d * Math.max(1.0, dVal3);
   }

   @Override
   public float computeFloat(float f, double d, double e) {
      if (!this.flag) {
         return (float)(d > 0.0 ? f + e : f - e);
      }

      double dVal = Math.abs(d / (this.getFloatNext() * 0.15F));
      double dVal2 = Math.min(e, dVal);
      return (float)(d > 0.0 ? f + dVal2 : f - dVal2);
   }
}
