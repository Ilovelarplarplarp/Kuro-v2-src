package kuro.core.anim;

import java.util.Random;
import kuro.core.tween.TweenComponent;
import kuro.core.tween.TweenComponent4;
import net.minecraft.client.network.ClientPlayerEntity;

public abstract class AnimComponent2 {
   public float amount = 3.0F;
   public float amountAlt = 1.0F;
   public float amountNext;
   public float amountMain;
   public float amountSub;
   public float amountExtra;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public final Random random = new Random();
   public TweenComponent4 ref;
   public int count;
   public int countAlt;
   public int countNext;
   public int countMain;
   public int countSub;

   public abstract boolean check();

   public abstract boolean checkExtra();

   public boolean check_10() {
      return this.flag;
   }

   public void applyMain(boolean bl) {
      this.flag = bl;
   }

   public boolean checkAlt() {
      return this.flagAlt;
   }

   public void apply(boolean bl) {
      this.flagAlt = bl;
   }

   public boolean checkSub() {
      return this.flagNext;
   }

   public void applyAux(boolean bl) {
      this.flagNext = bl;
   }

   public float getFloatEx() {
      return this.amountAlt;
   }

   public float getFloatNext() {
      return this.amountSub;
   }

   public float getFloatAux() {
      return this.amountExtra;
   }

   public float getFloat() {
      return this.amountNext;
   }

   public float getFloatCore() {
      return this.amountMain;
   }

   public AnimComponent2 computeAlt(float f) {
      this.amountAlt = f;
      return this;
   }

   public AnimComponent2 compute(float f) {
      this.amount = f;
      return this;
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity, boolean bl) {
      if (clientPlayerEntity != null && !bl) {
         boolean flag2 = this.check();
         boolean flag3 = this.checkExtra();
         if (flag2 && flag3 && Math.abs(this.amountNext) < 1.0F && Math.abs(this.amountMain) < 1.0F) {
            this.flag = true;
         }
      }
   }

   public void applyAlt(float f, float g) {
      AnimComponent4.apply(f, g);
   }

   public void update() {
      this.count++;
      if (this.count >= 250 + this.random.nextInt(50)) {
         this.count = TweenComponent.computeInt(this.random, -100, -50);
         this.countMain = TweenComponent.computeInt(this.random, -1, 2);
         this.countSub = -TweenComponent.computeInt(this.random, -1, 2);
      }

      int num = this.countMain;
      int num2 = this.countSub;
      if (this.random.nextInt(10) < 2) {
         num = 0;
      }

      if (this.random.nextInt(10) < 2) {
         num2 = 0;
      }

      if (this.count < 0) {
         num = 0;
         num2 = 0;
      }

      if (this.random.nextInt(20) == 1) {
         this.countAlt += num;
         this.countNext += num2;
      }

      if (this.amountNext > 0.0F && this.countAlt < 0 || this.amountNext < 0.0F && this.countAlt > 0) {
         this.countAlt = 0;
      }
   }

   public void applyExtra(boolean bl) {
      if (this.flagNext) {
         if (this.ref == null) {
            this.ref = new TweenComponent4();
            this.ref.apply(-1L);
         }

         long longVal = this.ref.getLongAlt();
         this.ref.update();

         while (longVal-- > 0L) {
            this.update();
         }

         this.amountNext = this.amountNext + this.countAlt;
         this.amountMain = this.amountMain + this.countNext;
      }

      int num = (int)this.amountNext;
      int num2 = (int)this.amountMain;
      float fVal = this.amountNext - num;
      float fVal2 = this.amountMain - num2;
      float fVal3 = AnimComponent.REF.getFloat() * 0.6F + 0.2F;
      float fVal4 = fVal3 * fVal3 * fVal3 * 8.0F;
      float fVal5 = num * fVal4;
      float fVal6 = num2 * fVal4;
      if (!bl) {
         this.applyAlt(fVal5, fVal6 * -1.0F);
      }

      this.amountSub = this.amountSub + (float)Math.abs(fVal5 * 0.15);
      this.amountExtra = this.amountExtra + (float)Math.abs(fVal6 * 0.15);
      this.amountNext = fVal;
      this.amountMain = fVal2;
      this.countAlt = 0;
      this.countNext = 0;
   }
}
