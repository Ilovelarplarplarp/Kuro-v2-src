package kuro.module.combat;

import java.util.concurrent.ThreadLocalRandom;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.input.InputComponent20;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.HEALING;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent16;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent24;
import kuro.render.gui.GuiComponent7;
import net.minecraft.entity.effect.StatusEffects;

public final class AutoPotModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Angle Check", "Only pot when looking down enough", true);
   public final WorldComponent7 refAlt = new WorldComponent7("FOV", 0.0, 90.0, 0.0, 20.0, 1.0);
   public final WorldComponent7 refNext = new WorldComponent7("Min Health", 0.0, 20.0, 16.0, 16.0, 1.0);
   public final WorldComponent8 refMain = new WorldComponent8("Throw Potion", "Auto-throw the potion after swapping to it", true).get();
   public final WorldComponent8 refSub = new WorldComponent8("Auto Aim", "Look down before throwing", true).get();
   public final WorldComponent8 refExtra = new WorldComponent8("Silent Aim", "Aim with packets only", true);
   public final WorldComponent7 refCore = new WorldComponent7("Throw Delay", 0.0, 450.0, 150.0, 250.0, 5.0);
   public final WorldComponent8 refAux = new WorldComponent8("Auto Buff", "Throw speed/strength splashes when the buff is missing", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Swap Back", "Return to the previous slot after using a potion", true).get();
   public final WorldComponent7 ref_9 = new WorldComponent7("Swap Back Delay", 0.0, 500.0, 50.0, 100.0, 5.0);
   public final GuiComponent24 ref_10 = new GuiComponent24();
   public final GuiComponent24 ref_11 = new GuiComponent24();
   public final InputComponent20 ref_12 = new InputComponent20();
   public int count = -1;
   public int countAlt = -1;
   public boolean flag;
   public boolean flagAlt;
   public float amount;
   public float amountAlt;
   public int countNext = Integer.MIN_VALUE;
   public boolean flagNext;
   public int countMain = -1;

   public AutoPotModule() {
      super("AutoPot", "Throws healing and buff potions automatically", RegistryMode.REF);
      this.refAlt.compute(() -> this.ref.getBoolean());
      this.refSub.compute(() -> this.refMain.getBoolean());
      this.refExtra.compute(() -> this.refMain.getBoolean() && this.refSub.getBoolean());
      this.refCore.compute(() -> this.refMain.getBoolean());
      this.ref_9.compute(() -> this.ref_8.getBoolean());
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8, this.ref_9);
   }

   @Override
   public void update() {
      super.update();
      this.ref_12.updateMain();
      this.ref_10.update();
      this.ref_11.update();
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      this.updateSub();
      this.count = -1;
      this.countAlt = -1;
      this.flag = false;
      this.flagAlt = false;
      this.flagNext = false;
      this.countMain = -1;
      this.ref_10.update();
      this.ref_11.update();
      this.ref_12.updateMain();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (!this.checkExtra()) {
            this.updateSub();
         } else {
            this.updateExt();
            this.updateExtra();
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.flag && this.flagAlt && !this.refExtra.getBoolean()) {
         this.ref_12.updateAlt();
         this.ref_12.updateSub();
      }
   }

   public boolean checkExtra() {
      return this.mc.player != null && this.mc.world != null && !GuiComponent18.matches(this.mc);
   }

   public void updateExt() {
      if (this.refSub.getBoolean() && this.refMain.getBoolean()) {
         if (this.checkSub() && this.checkAux()) {
            this.updateEx();
            this.updateMain();
         } else {
            this.updateSub();
         }
      } else {
         this.updateSub();
      }
   }

   public void updateEx() {
      if (!this.flag) {
         this.flag = true;
         ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
         this.amount = 90.0F - (float)threadLocalRandom.nextDouble(0.4, 6.0);
         this.amountAlt = (float)threadLocalRandom.nextDouble(6.2, 7.6);
         if (!this.refExtra.getBoolean()) {
            this.ref_12.updateMain();
         }
      }
   }

   public void updateMain() {
      float fVal = this.amount;
      if (this.refExtra.getBoolean()) {
         InputComponent11.apply(this.mc.player.getYaw(), fVal, this.amountAlt, 20, this);
      } else {
         this.ref_12.compute(this.amountAlt * 25.0F).computeNext(0.5F).apply(this.mc.player.getYaw(), fVal);
      }

      this.flagAlt = true;
   }

   public void updateSub() {
      if (this.flag || this.flagAlt) {
         if (this.flagAlt) {
            if (this.refExtra.getBoolean()) {
               InputComponent11.apply(this);
            } else {
               this.ref_12.updateMain();
            }
         }

         this.flag = false;
         this.flagAlt = false;
      }
   }

   public void updateExtra() {
      this.update_13();
      this.updateNext();
      if (this.ref_8.getBoolean() && this.flagNext && this.ref_11.matches(computeFloatAlt(this.ref_9))) {
         this.update_11();
      }
   }

   public void update_13() {
      if (this.checkAlt()) {
         if (this.check()) {
            this.update_14();
         } else {
            int num = GuiComponent16.computeIntAlt(
               registryEntry -> registryEntry == HEALING.getRegistryEntry() || registryEntry == HEALING.getRegistryEntryNext()
            );
            if (num != -1) {
               this.matches(num);
            }
         }
      }
   }

   public void updateNext() {
      if (this.refAux.getBoolean()) {
         if (!this.ref.getBoolean() || !(this.mc.player.getPitch() < 90.0F - computeFloat(this.refAlt))) {
            if (!this.mc.player.hasStatusEffect(StatusEffects.SPEED) || !this.mc.player.hasStatusEffect(StatusEffects.STRENGTH)) {
               if (this.count != -1 && this.mc.player.age <= this.count) {
                  this.count = -1;
               }

               if (this.countAlt != -1 && this.mc.player.age <= this.countAlt) {
                  this.countAlt = -1;
               }

               if (!this.mc.player.hasStatusEffect(StatusEffects.SPEED) && this.mc.player.age > this.count) {
                  if (this.matches(this.checkNext())) {
                     this.count = this.mc.player.age;
                  } else {
                     int num = GuiComponent16.computeIntAlt(
                        registryEntry -> registryEntry == HEALING.getRegistryEntryExtra() || registryEntry == HEALING.getRegistryEntrySub()
                     );
                     if (num != -1 && this.matches(num)) {
                        this.count = this.mc.player.age;
                     }
                  }
               }

               if (!this.mc.player.hasStatusEffect(StatusEffects.STRENGTH) && this.mc.player.age > this.countAlt) {
                  if (this.matches(this.checkMain())) {
                     this.countAlt = this.mc.player.age;
                  } else {
                     int num2 = GuiComponent16.computeIntAlt(
                        registryEntry -> registryEntry == HEALING.getRegistryEntryMain() || registryEntry == HEALING.getRegistryEntryAlt()
                     );
                     if (num2 != -1 && this.matches(num2)) {
                        this.countAlt = this.mc.player.age;
                     }
                  }
               }
            }
         }
      }
   }

   public boolean checkAlt() {
      float fVal = 90.0F - computeFloat(this.refAlt);
      float fVal2 = this.refSub.getBoolean() && this.refExtra.getBoolean() ? InputComponent11.getFloatSub() : this.mc.player.getPitch();
      boolean flag2 = !this.ref.getBoolean() || fVal2 >= fVal;
      return this.mc.player.isOnGround() && this.checkAux() && flag2;
   }

   public boolean matches(int i) {
      if (GuiComponent12.getInt() != i) {
         this.countNext = this.mc.player.age;
      }

      if (this.ref_8.getBoolean()) {
         if (!this.matchesAlt(i)) {
            return false;
         }
      } else {
         GuiComponent12.applyAlt(i);
      }

      this.ref_11.update();
      if (this.refMain.getBoolean()) {
         this.updateCore();
         return true;
      } else {
         return false;
      }
   }

   public boolean matchesAlt(int i) {
      if (this.mc.player != null && i >= 0 && i <= 8) {
         int num = GuiComponent12.getInt();
         if (num == i && !this.flagNext) {
            return true;
         }

         if (this.flagNext) {
            return false;
         }

         this.countMain = num;
         this.flagNext = true;
         GuiComponent12.applyAlt(i);
         return true;
      } else {
         return false;
      }
   }

   public void update_11() {
      if (this.countMain != -1) {
         GuiComponent12.applyAlt(this.countMain);
      }

      this.countMain = -1;
      this.flagNext = false;
      this.ref_11.update();
   }

   public void updateCore() {
      if (this.mc.player.age > this.countNext) {
         if (this.ref_10.matches(computeFloatAlt(this.refCore))) {
            this.ref_10.update();
            GuiComponent7.update();
         }
      }
   }

   public void update_14() {
      if (this.refMain.getBoolean()) {
         this.updateCore();
      }
   }

   public boolean matches(boolean bl) {
      if (!bl) {
         return false;
      }

      this.update_14();
      return true;
   }

   public boolean check() {
      return GuiComponent16.matchesNext(registryEntry -> registryEntry == HEALING.getRegistryEntry() || registryEntry == HEALING.getRegistryEntryNext());
   }

   public boolean checkNext() {
      return GuiComponent16.matchesNext(registryEntry -> registryEntry == HEALING.getRegistryEntryExtra() || registryEntry == HEALING.getRegistryEntrySub());
   }

   public boolean checkMain() {
      return GuiComponent16.matchesNext(registryEntry -> registryEntry == HEALING.getRegistryEntryMain() || registryEntry == HEALING.getRegistryEntryAlt());
   }

   public boolean checkSub() {
      return this.check()
         || GuiComponent16.computeIntAlt(registryEntry -> registryEntry == HEALING.getRegistryEntry() || registryEntry == HEALING.getRegistryEntryNext()) != -1;
   }

   public boolean checkAux() {
      return this.mc.player.getHealth() <= computeFloat(this.refNext);
   }

   public static float computeFloat(WorldComponent7 arg) {
      double dVal = arg.getDouble();
      double dVal2 = arg.getDoubleMain();
      return dVal >= dVal2 ? (float)dVal : (float)(dVal + Math.random() * (dVal2 - dVal));
   }

   public static float computeFloatAlt(WorldComponent7 arg) {
      double dVal = arg.getDouble();
      double dVal2 = arg.getDoubleMain();
      if (dVal >= dVal2) {
         return (float)dVal;
      }

      double dVal3 = (dVal + dVal2) / 2.0;
      double dVal4 = (dVal2 - dVal) / 6.0;
      double dVal5 = dVal3 + ThreadLocalRandom.current().nextGaussian() * dVal4;
      return (float)Math.max(dVal, Math.min(dVal2, dVal5));
   }
}
