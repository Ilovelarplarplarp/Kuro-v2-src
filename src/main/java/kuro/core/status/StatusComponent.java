package kuro.core.status;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import kuro.core.geom.GeomComponent;
import kuro.util.rotation.RotationComponent6;
import kuro.util.timer.TimerComponent2;
import kuro.util.timer.TimerComponent3;
import kuro.util.timer.TimerComponent4;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StatusComponent {
   public static final Logger LOGGER = LoggerFactory.getLogger(StatusComponent.class);
   public static final float AMOUNT = 240.0F;
   public static final float AMOUNTAlt = 180.0F;
   public static final float AMOUNTNext = 10.0F;
   public static final float AMOUNTMain = 0.35F;
   public static final float AMOUNTSub = 0.05F;
   public static final float AMOUNTExtra = 0.4F;
   public static final float AMOUNTCore = 0.9F;
   public static final float AMOUNTAux = 0.2F;
   public static final float AMOUNT_8 = 0.8F;
   public static StatusComponent ref;
   public final Queue<TimerComponent2> queue = new LinkedList<>();
   public final MinecraftClient mc = MinecraftClient.getInstance();
   public final TimerComponent3 refAlt = new TimerComponent3(0.0F, 0.0F);
   public final Random random = new Random();
   public boolean flag;
   public long longVal;
   public long longValAlt;
   public TimerComponent4 refNext = new TimerComponent4(new TimerComponent3(0.0F, 0.0F));
   public float amount = 0.0F;
   public float amountAlt = 0.0F;
   public float amountNext = 0.0F;
   public float amountMain = 0.0F;
   public int count = 1;
   public int countAlt = 1;
   public int countNext = 1;
   public boolean flagAlt = true;
   public long longValNext;
   public boolean flagNext;
   public float amountSub;
   public float amountExtra;
   public boolean flagMain = false;
   public boolean flagSub = false;
   public TimerComponent2 refMain;

   public void apply(int i) {
      this.countNext = i;
   }

   public void apply(boolean bl) {
      this.flagAlt = bl;
   }

   public TimerComponent2 getNext() {
      return this.refMain;
   }

   public static StatusComponent get() {
      if (ref == null) {
         ref = new StatusComponent();
      }

      return ref;
   }

   public StatusComponent compute(TimerComponent2... args) {
      this.queue.addAll(Arrays.asList(args));
      return ref;
   }

   public void updateSub() {
      if (!this.queue.isEmpty() && !this.flag) {
         this.apply(this.queue.poll());
      }
   }

   public void apply(TimerComponent2 arg) {
      this.refMain = arg;
      this.longVal = System.currentTimeMillis();
      this.longValNext = this.longVal;
      this.refAlt.apply(arg.getOptionalMain().orElse(RotationComponent6.get()));
      this.refNext = arg.getOptional().get();
      TimerComponent3 timerComponent3 = RotationComponent6.compute(this.refAlt, this.refNext.getAlt());
      this.longValAlt = this.longVal + this.computeLong(this.computeDouble(timerComponent3.getFloatAlt(), timerComponent3.getFloatMain()), arg.getLong());
      int num = this.countNext;
      this.count = this.countAlt = this.random.nextBoolean() ? num : -num;
      this.amount = 0.0F;
      this.amountAlt = 0.0F;
      this.apply(timerComponent3);
      if (arg.getAlt() == TimerComponent2.Mode.BD) {
         if (this.amountNext == 0.0F && this.amountMain == 0.0F) {
            this.amountNext = this.mc.player.getYaw();
            this.amountMain = this.mc.player.getPitch();
         } else {
            this.refAlt.apply(RotationComponent6.computeFloatAlt(this.amountNext));
            this.refAlt.applyAlt(this.amountMain);
         }
      }

      this.flagSub = false;
      this.flag = true;
   }

   public void updateAux() {
      if (this.flagSub) {
         this.refMain = null;
         this.refNext = null;
         this.longVal = this.longValAlt = 0L;
         this.amountNext = this.amountMain = this.amount = this.amountAlt = 0.0F;
      }

      this.flag = false;
      this.flagMain = false;
      this.flagSub = false;
   }

   public void updateCore() {
      this.queue.clear();
      this.flagSub = true;
      this.flag = false;
   }

   public void updateMain() {
   }

   public void update() {
      if (this.flag && this.refMain != null && this.refMain.getAlt() == TimerComponent2.Mode.BE) {
         TimerComponent3 timerComponent3 = this.getAlt();
         TimerComponent3 timerComponent32 = new TimerComponent3(timerComponent3.getFloatAlt() - this.amount, timerComponent3.getFloatMain() - this.amountAlt);
         TimerComponent3 timerComponent33 = this.compute(timerComponent32, this.mc.player.getYaw(), this.mc.player.getPitch());
         this.mc.player.setYaw(this.mc.player.getYaw() + timerComponent33.getFloatAlt());
         this.mc.player.setPitch(this.mc.player.getPitch() + timerComponent33.getFloatMain());
         this.amount = this.amount + timerComponent33.getFloatAlt();
         this.amountAlt = this.amountAlt + timerComponent33.getFloatMain();
         if (System.currentTimeMillis() > this.longValAlt || this.flagSub) {
            this.updateExtra();
         }
      }
   }

   public void apply(GeomComponent arg) {
      if (this.flag && this.refMain != null && this.refMain.getAlt() == TimerComponent2.Mode.BD) {
         TimerComponent3 timerComponent3 = this.getAlt();
         TimerComponent3 timerComponent32 = new TimerComponent3(timerComponent3.getFloatAlt() - this.amount, timerComponent3.getFloatMain() - this.amountAlt);
         TimerComponent3 timerComponent33 = this.compute(timerComponent32, this.amountNext, this.amountMain);
         this.amountNext = this.amountNext + timerComponent33.getFloatAlt();
         this.amountMain = this.amountMain + timerComponent33.getFloatMain();
         arg.amount = this.amountNext;
         arg.amountAlt = this.amountMain;
         this.amount = this.amount + timerComponent33.getFloatAlt();
         this.amountAlt = this.amountAlt + timerComponent33.getFloatMain();
         if (System.currentTimeMillis() > this.longValAlt || this.flagSub) {
            this.updateExtra();
         }
      }
   }

   public TimerComponent3 getAlt() {
      float fVal = (float)(this.longValAlt - this.longVal);
      float fVal2 = Math.min(fVal, (float)(System.currentTimeMillis() - this.longVal)) / fVal;
      float fVal3 = this.refMain.get().computeFloat(fVal2);
      TimerComponent3 timerComponent3 = RotationComponent6.compute(this.refAlt, this.refNext.getAlt());
      TimerComponent3 timerComponent32 = new TimerComponent3(timerComponent3.getFloatAlt() * 0.05F * this.count, timerComponent3.getFloatAlt() * 0.1F * this.countAlt);
      TimerComponent3 timerComponent33 = new TimerComponent3(
         timerComponent3.getFloatAlt() - timerComponent3.getFloatAlt() * 0.05F * this.countAlt, timerComponent3.getFloatMain() - timerComponent3.getFloatAlt() * 0.1F * this.count
      );
      double dVal = this.computeDouble(fVal3, timerComponent32.getFloatAlt(), timerComponent33.getFloatAlt(), timerComponent3.getFloatAlt());
      double dVal2 = this.computeDouble(fVal3, timerComponent32.getFloatMain(), timerComponent33.getFloatMain(), timerComponent3.getFloatMain());
      if (this.flagNext) {
         double dVal3 = Math.sin(Math.PI * fVal3);
         dVal += dVal3 * this.amountSub;
         dVal2 += dVal3 * this.amountExtra;
      }

      return new TimerComponent3((float)dVal, (float)dVal2);
   }

   public double computeDouble(float f, float g, float h, float i) {
      return 3.0 * Math.pow(1.0F - f, 2.0) * f * g + 3.0F * (1.0F - f) * Math.pow(f, 2.0) * h + Math.pow(f, 3.0) * i;
   }

   public void updateExtra() {
      if (!this.flagSub) {
         if (this.refMain.checkAlt()) {
            System.out.println("Following Target");
            this.apply(this.refMain);
            this.flagMain = true;
            return;
         }

         this.refMain.getOptionalAlt().ifPresent(Runnable::run);
         if (!this.queue.isEmpty()) {
            this.apply(this.queue.poll());
            return;
         }

         if (this.refMain.getAlt() == TimerComponent2.Mode.BD && this.refMain.checkNext()) {
            TimerComponent2 timerComponent2 = new TimerComponent2(RotationComponent6.get(), this.refMain.getLong(), TimerComponent2.Mode.BD, () -> {});
            this.apply(timerComponent2);
            return;
         }
      }

      this.updateAux();
   }

   public TimerComponent3 compute(TimerComponent3 arg, float f, float g) {
      long longVal2 = System.currentTimeMillis();
      float fVal = (float)(longVal2 - this.longValNext) / 1000.0F;
      fVal = Math.min(0.05F, Math.max(0.001F, fVal));
      this.longValNext = longVal2;
      TimerComponent3 timerComponent3 = RotationComponent6.compute(new TimerComponent3(f, g), this.refNext.getAlt());
      float fVal2 = (float)this.computeDouble(timerComponent3.getFloatAlt(), timerComponent3.getFloatMain());
      float fVal3 = 1.0F;
      if (fVal2 < 10.0F) {
         fVal3 = Math.max(0.35F, fVal2 / 10.0F);
      }

      float fVal4 = 240.0F * fVal * fVal3;
      float fVal5 = 180.0F * fVal * fVal3;
      float fVal6 = Math.clamp(arg.getFloatAlt(), -fVal4, fVal4);
      float fVal7 = Math.clamp(arg.getFloatMain(), -fVal5, fVal5);
      return new TimerComponent3(fVal6, fVal7);
   }

   public void apply(TimerComponent3 arg) {
      this.flagNext = false;
      this.amountSub = 0.0F;
      this.amountExtra = 0.0F;
      if (this.flagAlt) {
         if (!(this.random.nextFloat() > 0.05F)) {
            if (!(Math.abs(arg.getFloatAlt()) < 8.0F) || !(Math.abs(arg.getFloatMain()) < 6.0F)) {
               this.flagNext = true;
               this.amountSub = this.computeFloat(arg.getFloatAlt(), 0.4F, 0.9F);
               this.amountExtra = this.computeFloat(arg.getFloatMain(), 0.2F, 0.8F);
            }
         }
      }
   }

   public float computeFloat(float f, float g, float h) {
      float fVal = f >= 0.0F ? 1.0F : -1.0F;
      return fVal * (g + (h - g) * this.random.nextFloat());
   }

   public double computeDouble(float f, float g) {
      return Math.sqrt(f * f + g * g);
   }

   public long computeLong(double d, long l) {
      if (l <= 0L) {
         return 1L;
      } else if (d < 25.0) {
         return (long)(l * 0.65);
      } else if (d < 45.0) {
         return (long)(l * 0.77);
      } else if (d < 80.0) {
         return (long)(l * 0.9);
      } else {
         return d > 100.0 ? (long)(l * 1.1) : (long)(l * 1.0);
      }
   }

   public boolean check() {
      return this.flag;
   }

   public boolean checkAlt() {
      return this.flagMain;
   }

   public void updateAlt() {
      if (this.refMain != null) {
         this.refMain.computeAlt(false);
      }
   }
}
