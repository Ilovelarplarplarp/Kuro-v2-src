package kuro.module.world;

import kuro.core.io.IoComponent12;
import kuro.core.io.IoComponent2;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.util.math.MathHelper;

public class WorldComponent2 extends RegistryComponent4 implements IoComponent2.Contract {
   public final kuro.core.world.WorldComponent10 ref = new kuro.core.world.WorldComponent10("FOV", "Target zoom field of view", 25.0, 5.0, 65.0, 1.0);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Smooth", "Ease zoom transitions and scroll adjustments", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Scroll", "Adjust zoom with mouse wheel", true);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Third Person", "Zoom camera distance in F5", false);
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10("Distance", "Third person camera distance", 6.0, 2.0, 20.0, 0.5);
   public double value;
   public double valueAlt;
   public double valueNext;
   public double valueMain;
   public double valueSub = 0.0;
   public double valueExtra = 70.0;
   public long longVal;

   public WorldComponent2() {
      super("Zoom", "Smooth camera zoom with scroll control", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub);
      this.refSub.compute(this.refMain::getBoolean);
   }

   @Override
   public void update() {
      this.value = 0.0;
      this.valueAlt = 0.0;
      if (this.valueSub == 0.0) {
         this.valueNext = 0.0;
         this.valueMain = 0.0;
      }

      this.longVal = System.nanoTime();
      if (!this.refAlt.getBoolean()) {
         this.valueSub = 1.0;
      }

      IoComponent2.applyAlt(this);
   }

   @Override
   public void updateAlt() {
      this.longVal = System.nanoTime();
      if (!this.refAlt.getBoolean()) {
         this.valueSub = 0.0;
         IoComponent2.apply(this);
      }
   }

   @Override
   public boolean checkMain() {
      this.updateNext();
      if (!this.check_36() && this.valueSub <= 0.004) {
         this.valueSub = 0.0;
         IoComponent2.apply(this);
         return false;
      } else {
         return true;
      }
   }

   public void updateNext() {
      long longVal2 = System.nanoTime();
      double dVal = Math.max((longVal2 - this.longVal) / 1.0E9, 0.0);
      this.longVal = longVal2;
      double dVal2 = this.refAlt.getBoolean() ? 1.0 - Math.exp(-dVal * 18.0) : 1.0;
      this.valueSub = MathHelper.lerp(dVal2, this.valueSub, this.check_36() ? 1.0 : 0.0);
      this.valueNext = MathHelper.lerp(dVal2, this.valueNext, this.value);
      this.valueMain = MathHelper.lerp(dVal2, this.valueMain, this.valueAlt);
   }

   @Override
   public double computeDoubleMain(double d) {
      if (this.checkAlt()) {
         return d;
      }

      this.valueExtra = d;
      return MathHelper.lerp(this.valueSub, d, Math.min(d, this.computeDoubleAlt(this.valueNext)));
   }

   @Override
   public boolean check() {
      return !this.checkAlt() && this.checkMain() && this.valueSub > 0.004;
   }

   @Override
   public double getDouble() {
      double dVal = MathHelper.lerp(this.valueSub, this.valueExtra, Math.min(this.valueExtra, this.computeDoubleAlt(this.valueNext)));
      return Math.clamp(dVal / Math.max(1.0, this.valueExtra), 0.15, 1.0);
   }

   @Override
   public boolean matches(double d) {
      if (this.check_36() && this.refNext.getBoolean() && Double.isFinite(d) && d != 0.0) {
         this.updateNext();
         if (this.checkAlt()) {
            this.valueAlt = this.computeDouble(this.valueAlt - d * 0.75) - this.refSub.getDoubleMain();
         } else {
            this.value = this.computeDoubleAlt(this.value - d * 3.0) - this.ref.getDoubleMain();
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean checkNext() {
      return this.checkAlt() && this.checkMain();
   }

   @Override
   public double computeDoubleNext(double d) {
      return MathHelper.lerp(this.valueSub, d, this.computeDouble(this.valueMain));
   }

   public boolean checkAlt() {
      return this.refMain.getBoolean() && this.mc.options != null && !this.mc.options.getPerspective().isFirstPerson() && !IoComponent12.check();
   }

   public double computeDoubleAlt(double d) {
      return Math.clamp(this.ref.getDoubleMain() + d, 4.0, 75.0);
   }

   public double computeDouble(double d) {
      return Math.clamp(this.refSub.getDoubleMain() + d, 1.5, 28.0);
   }
}
