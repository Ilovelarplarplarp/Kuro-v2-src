package kuro.input;

import java.util.Random;
import net.minecraft.client.network.ClientPlayerEntity;

public abstract class InputComponent19 {
   public float amount = 3.0F;
   public float amountAlt = 1.0F;
   public float amountNext;
   public float amountMain;
   public float JL;
   public float JM;
   public float JN;
   public float JO;
   public float amountSub;
   public float amountExtra;
   public float amountCore;
   public float amountAux;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public int count;
   public int countAlt;
   public int countNext;
   public int countMain;
   public int countSub;
   public long JP = -1L;
   public final Random JQ = new Random();

   public boolean check_11() {
      return this.flag;
   }

   public void applyEx(boolean bl) {
      this.flag = bl;
   }

   public boolean check() {
      return this.flagAlt;
   }

   public void apply_11(boolean bl) {
      this.flagAlt = bl;
   }

   public float getFloat() {
      return this.amountAlt;
   }

   public InputComponent19 compute(float f) {
      this.amountAlt = f;
      return this;
   }

   public InputComponent19 computeAlt(float f) {
      this.amount = f;
      return this;
   }

   public float getFloatEx() {
      return this.amountCore;
   }

   public float getFloat_14() {
      return this.amountAux;
   }

   public float getFloatAux() {
      return this.amountSub;
   }

   public float getFloat_15() {
      return this.amountExtra;
   }

   public boolean checkCore() {
      return this.flagNext;
   }

   public void applyCore(boolean bl) {
      this.flagNext = bl;
   }

   public abstract boolean checkAlt();

   public abstract boolean checkSub();

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      this.amountNext = clientPlayerEntity.getYaw();
      this.amountMain = clientPlayerEntity.getPitch();
      this.JL = clientPlayerEntity.lastYaw;
      this.JM = clientPlayerEntity.lastPitch;
   }

   public void updateAlt() {
   }

   public void updateMain() {
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, boolean bl) {
      if (clientPlayerEntity != null && !bl) {
         boolean flag2 = this.checkAlt();
         boolean flag3 = this.checkSub();
         if (flag2 && flag3 && Math.abs(this.amountSub) < 1.0F && Math.abs(this.amountExtra) < 1.0F) {
            this.flag = true;
         }
      }
   }

   public boolean matches(long l) {
      int num = 0;

      while (!this.check_11()) {
         try {
            Thread.sleep(10L);
         } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            return true;
         }

         if (++num > l / 10L) {
            return true;
         }
      }

      return false;
   }

   public float getFloatNext() {
      float fVal = InputComponent6.KK.getFloatAlt() * 0.6F + 0.2F;
      return fVal * fVal * fVal * 8.0F;
   }

   public boolean matches(double d) {
      float fVal = this.getFloatNext() * 0.15F;
      return Math.round(d / fVal) > Math.max(Math.round(this.amount / fVal), 0L);
   }

   public float computeFloat(float f, double d, double e) {
      return (float)(d > 0.0 ? f + e : f - e);
   }

   public void updateNext() {
      this.count++;
      if (this.count >= 250 + this.JQ.nextInt(50)) {
         this.count = this.JQ.nextInt(50) - 100;
         this.countAlt = this.JQ.nextInt(3) - 1;
         this.countNext = -(this.JQ.nextInt(3) - 1);
      }

      int num = this.countAlt;
      int num2 = this.countNext;
      if (this.JQ.nextInt(10) < 2) {
         num = 0;
      }

      if (this.JQ.nextInt(10) < 2) {
         num2 = 0;
      }

      if (this.count < 0) {
         num = 0;
         num2 = 0;
      }

      if (this.JQ.nextInt(20) == 1) {
         this.countMain += num;
         this.countSub += num2;
      }

      if (this.amountSub > 0.0F && this.countMain < 0 || this.amountSub < 0.0F && this.countMain > 0) {
         this.countMain = 0;
      }
   }

   public void applyExt(boolean bl) {
      if (this.flagNext) {
         if (this.JP == -1L) {
            this.JP = System.currentTimeMillis();
         }

         long longVal = Math.min(System.currentTimeMillis() - this.JP, 50L);
         this.JP = System.currentTimeMillis();

         while (longVal-- > 0L) {
            this.updateNext();
         }

         this.amountSub = this.amountSub + this.countMain;
         this.amountExtra = this.amountExtra + this.countSub;
      }

      int num = (int)this.amountSub;
      int num2 = (int)this.amountExtra;
      float fVal = this.amountSub - num;
      float fVal2 = this.amountExtra - num2;
      if (Math.abs(num) == 0) {
         num = 0;
      }

      if (Math.abs(num2) == 0) {
         num2 = 0;
      }

      float fVal3 = this.getFloatNext();
      float fVal4 = num * fVal3;
      float fVal5 = num2 * fVal3;
      if (!bl) {
         this.applyAlt(fVal4, -fVal5);
      }

      this.amountCore = this.amountCore + Math.abs(fVal4) * 0.15F;
      this.amountAux = this.amountAux + Math.abs(fVal5) * 0.15F;
      this.amountSub = fVal;
      this.amountExtra = fVal2;
      this.countMain = 0;
      this.countSub = 0;
   }

   public void applyAlt(float f, float g) {
      this.JN += f * 0.15F;
      this.JO = Math.max(-90.0F, Math.min(90.0F, this.JO - g * 0.15F));
   }
}
