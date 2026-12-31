package kuro.input;

import java.util.Random;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class InputComponent3 {
   public static final MinecraftClient IM = MinecraftClient.getInstance();
   public float amount;
   public float amountAlt;
   public float amountNext = 0.0F;
   public float amountMain = 0.0F;
   public static final float IN = -999.0F;
   public double IO = Double.NaN;
   public double IP = Double.NaN;
   public double IQ = Double.NaN;
   public float amountSub = 1.0F;
   public float amountExtra = 3.0F;
   public boolean flag = true;
   public boolean flagAlt = true;
   public InputComponent3.Mode IR = InputComponent3.Mode.IZ;
   public boolean flagNext = true;
   public float IA = 0.0F;
   public float IB = 0.0F;
   public final Random IS = new Random();
   public boolean IT = true;
   public float IE = 0.0F;
   public float amountCore = 0.0F;
   public float IG = 0.0F;
   public float IH = 0.0F;
   public float II = 0.0F;
   public float IJ = 0.0F;
   public long IK = 0L;
   public float amountAux = 0.0F;
   public float amount_8 = 0.0F;
   public float IU = 0.0F;
   public float IV = 0.0F;

   public InputComponent3() {
      if (IM.player != null) {
         this.IA = IM.player.getYaw();
         this.IB = IM.player.getPitch();
      }
   }

   public void updateSub() {
      this.flagNext = true;
      this.amount = 0.0F;
      this.amountAlt = 0.0F;
      this.amountNext = -999.0F;
      this.amountMain = -999.0F;
      this.amountAux = 0.0F;
      this.amount_8 = 0.0F;
      this.IK = 0L;
      if (IM.player != null) {
         this.IA = IM.player.getYaw();
         this.IB = IM.player.getPitch();
      }
   }

   public InputComponent3 computeExtra(float f) {
      this.amountSub = f;
      return this;
   }

   public InputComponent3 computeCore(float f) {
      return this.computeExtra(f);
   }

   public InputComponent3 compute(float f) {
      this.amountExtra = f;
      return this;
   }

   public InputComponent3 computeNext(float f) {
      return this.compute(f);
   }

   public InputComponent3 computeNext(boolean bl) {
      this.flag = bl;
      return this;
   }

   public InputComponent3 computeAlt(boolean bl) {
      this.flagAlt = bl;
      return this;
   }

   public InputComponent3 compute(InputComponent3.Mode arg) {
      this.IR = arg;
      return this;
   }

   public InputComponent3 compute(boolean bl) {
      this.IT = bl;
      return this;
   }

   public InputComponent3 computeAlt(float f) {
      this.IA = f;
      return this;
   }

   public InputComponent3 computeAux(float f) {
      return this.computeAlt(f);
   }

   public InputComponent3 computeSub(float f) {
      this.IB = f;
      return this;
   }

   public InputComponent3 computeMain(float f) {
      return this.computeSub(f);
   }

   public boolean checkMain() {
      return this.flagNext;
   }

   public boolean check() {
      return this.flagNext;
   }

   public float getFloatMain() {
      return this.IA;
   }

   public float getFloatEx() {
      return this.IA;
   }

   public float getFloatExt() {
      return this.IB;
   }

   public float getFloatSub() {
      return this.IB;
   }

   public float getFloat_13() {
      return this.IU;
   }

   public float getFloat_12() {
      return this.IV;
   }

   public float getFloat_11() {
      return this.amountNext;
   }

   public float getFloatAlt() {
      return this.amountMain;
   }

   public float getFloat_15() {
      return this.amountAux;
   }

   public float getFloat() {
      return this.amount_8;
   }

   public float getFloat_10() {
      return this.amount;
   }

   public float getFloatNext() {
      return this.amountAlt;
   }

   public void apply(float f, float g) {
      this.amountNext = f;
      this.amountMain = Math.clamp(g, -90.0F, 90.0F);
      this.IO = Double.NaN;
      this.flagNext = false;
   }

   public void apply(double d, double e, double f) {
      this.IO = d;
      this.IP = e;
      this.IQ = f;
      this.flagNext = false;
      this.updateMain();
   }

   public void updateMain() {
      if (!Double.isNaN(this.IO) && IM.player != null) {
         Vec3d vec = IM.player.getEyePos();
         float[] fValArr = compute(vec.x, vec.y, vec.z, this.IO, this.IP, this.IQ);
         this.amountNext = fValArr[0];
         this.amountMain = Math.clamp(fValArr[1], -90.0F, 90.0F);
      }
   }

   public boolean checkNext() {
      return !Double.isNaN(this.IO);
   }

   public void updateAlt() {
      this.amountNext = -999.0F;
      this.amountMain = -999.0F;
      this.IO = Double.NaN;
      this.flagNext = true;
   }

   public boolean checkSub() {
      return this.matches(1);
   }

   public boolean matches(int i) {
      if (IM.player != null && !GuiComponent18.matches(IM)) {
         this.updateMain();
         this.IU = this.IA;
         this.IV = this.IB;
         if (this.IT) {
            this.update();
         }

         int num = Math.min(i, 200);

         for (int num2 = 0; num2 < num; num2++) {
            boolean flag2 = this.checkExtra();
            boolean flag3 = this.checkAlt();
            if (flag2 && flag3 && Math.abs(this.amount) < 1.0F && Math.abs(this.amountAlt) < 1.0F) {
               this.flagNext = true;
               this.updateNext();
               break;
            }

            this.updateNext();
            if (this.flagNext) {
               break;
            }
         }

         return this.flagNext;
      } else {
         return this.flagNext;
      }
   }

   public boolean checkExtra() {
      if (this.amountNext == -999.0F) {
         return true;
      }

      float fVal = getFloat_14();
      float fVal2 = this.IA + (int)this.amount * fVal * 0.15F;
      float fVal3 = this.IB + (int)this.amountAlt * fVal * 0.15F;
      double dVal = MathHelper.wrapDegrees(this.amountNext - fVal2);
      double dVal2 = this.amountMain - fVal3;
      double dVal3 = Math.abs(dVal);
      if (!this.matches(dVal3)) {
         return true;
      }

      double dVal4 = this.amountSub * 0.25;
      double dVal5 = dVal3 / Math.max(Math.abs(dVal2), 0.001);
      if (this.flagAlt && dVal5 < 1.0) {
         dVal4 *= dVal5;
      }

      dVal4 = this.computeDouble(dVal4, dVal3);
      this.amount = this.computeFloat(this.amount, dVal, dVal4);
      return false;
   }

   public boolean checkAlt() {
      if (this.amountMain == -999.0F) {
         return true;
      }

      float fVal = this.IB == -90.0F ? -89.99F : (this.IB == 90.0F ? 89.99F : this.IB);
      float fVal2 = getFloat_14();
      float fVal3 = this.IA + (int)this.amount * fVal2 * 0.15F;
      float fVal4 = fVal + (int)this.amountAlt * fVal2 * 0.15F;
      double dVal = MathHelper.wrapDegrees(this.amountNext - fVal3);
      double dVal2 = this.amountMain - fVal4;
      double dVal3 = Math.abs(dVal2);
      if (!this.matches(dVal3)) {
         return true;
      }

      double dVal4 = this.amountSub * 0.25;
      double dVal5 = dVal3 / Math.max(Math.abs(dVal), 0.001);
      if (this.flagAlt && dVal5 < 1.0) {
         dVal4 *= dVal5;
      }

      dVal4 = this.computeDoubleAlt(dVal4, dVal3);
      this.amountAlt = this.computeFloat(this.amountAlt, dVal2, dVal4);
      return false;
   }

   public void updateNext() {
      if (this.IT) {
         float fVal = this.getFloatExtra();
         float fVal2 = this.getFloatAux();
         this.amount += fVal;
         this.amountAlt += fVal2;
      }

      int num = (int)this.amount;
      int num2 = (int)this.amountAlt;
      float fVal3 = this.amount - num;
      float fVal4 = this.amountAlt - num2;
      float fVal5 = getFloat_14();
      float fVal6 = num * fVal5;
      float fVal7 = num2 * fVal5;
      this.IA += fVal6 * 0.15F;
      this.IB += fVal7 * 0.15F;
      this.IB = Math.clamp(this.IB, -90.0F, 90.0F);
      this.amountAux = this.amountAux + Math.abs(fVal6 * 0.15F);
      this.amount_8 = this.amount_8 + Math.abs(fVal7 * 0.15F);
      this.amount = fVal3;
      this.amountAlt = fVal4;
   }

   public static float getFloat_14() {
      if (IM.options != null && IM.options.getMouseSensitivity() != null) {
         float fVal = ((Double)IM.options.getMouseSensitivity().getValue()).floatValue() * 0.6F + 0.2F;
         return fVal * fVal * fVal * 8.0F;
      } else {
         return 0.43307877F;
      }
   }

   public static float getFloatCore() {
      float fVal = IM.options != null && IM.options.getMouseSensitivity() != null
         ? ((Double)IM.options.getMouseSensitivity().getValue()).floatValue() * 0.6F + 0.2F
         : 0.5F;
      float fVal2 = fVal * fVal * fVal * 8.0F;
      float fVal3 = 0.5F;
      float fVal4 = fVal3 * fVal3 * fVal3 * 8.0F;
      return fVal4 / fVal2;
   }

   public boolean matches(double d) {
      float fVal = getFloat_14() * 0.15F;
      long longVal = Math.round(d / fVal);
      long longVal2 = Math.max(Math.round(this.amountExtra / fVal), 0L);
      return longVal > longVal2;
   }

   public double computeDouble(double d, double e) {
      return switch (this.IR) {
         case IX -> d * (225.0 + e) / 180.0;
         case IY -> d + e * 0.05;
         case IZ -> {
            double dVal = e / 100.0;
            double dVal2 = dVal + 0.7;
            double dVal3 = 0.4 + 2.0 * Math.pow(dVal2, 3.0) + Math.pow(dVal2, 2.0);
            yield d * Math.clamp(dVal3, 1.0, 4.0);
         }
         default -> d;
      };
   }

   public double computeDoubleAlt(double d, double e) {
      return switch (this.IR) {
         case IX -> d * (135.0 + e) / 90.0;
         case IY -> d + e * 0.05;
         case IZ -> {
            double dVal = e / 75.0;
            double dVal2 = dVal + 0.7;
            double dVal3 = 0.4 + 2.0 * Math.pow(dVal2, 3.0) + Math.pow(dVal2, 2.0);
            yield d * Math.max(1.0, dVal3);
         }
         default -> d;
      };
   }

   public float computeFloat(float f, double d, double e) {
      if (!this.flag) {
         return d > 0.0 ? f + (float)e : f - (float)e;
      }

      double dVal = Math.abs(d / (getFloat_14() * 0.15F));
      double dVal2 = Math.min(e, dVal);
      return d > 0.0 ? f + (float)dVal2 : f - (float)dVal2;
   }

   public void update() {
      long longVal = System.currentTimeMillis();
      if (longVal - this.IK > 200 + this.IS.nextInt(300)) {
         this.IK = longVal;
         this.IG = 0.05F + this.IS.nextFloat() * 0.15F;
         this.IH = 0.04F + this.IS.nextFloat() * 0.12F;
         this.II = 0.15F + this.IS.nextFloat() * 0.25F;
         this.IJ = 0.1F + this.IS.nextFloat() * 0.2F;
      }

      this.IE = this.IE + this.IG;
      this.amountCore = this.amountCore + this.IH;
      if (this.IE > Math.PI * 2) {
         this.IE -= (float) (Math.PI * 2);
      }

      if (this.amountCore > Math.PI * 2) {
         this.amountCore -= (float) (Math.PI * 2);
      }
   }

   public float getFloatExtra() {
      float fVal = (float)(Math.sin(this.IE) * this.II);
      float fVal2 = (float)(Math.sin(this.IE * 2.7F + 1.3F) * this.II * 0.3);
      return fVal + fVal2;
   }

   public float getFloatAux() {
      float fVal = (float)(Math.sin(this.amountCore) * this.IJ);
      float fVal2 = (float)(Math.sin(this.amountCore * 3.1F + 0.7F) * this.IJ * 0.25);
      return fVal + fVal2;
   }

   public static float[] compute(double d, double e, double f, double g, double h, double i) {
      double dVal = g - d;
      double dVal2 = h - e;
      double dVal3 = i - f;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = (float)Math.toDegrees(Math.atan2(dVal3, dVal)) - 90.0F;
      float fVal2 = (float)(-Math.toDegrees(Math.atan2(dVal2, dVal4)));
      return new float[]{fVal, fVal2};
   }

   public static float computeFloat(float f, float g) {
      return ((f - g) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public enum Mode {
      IW,
      IX,
      IY,
      IZ;
   }
}
