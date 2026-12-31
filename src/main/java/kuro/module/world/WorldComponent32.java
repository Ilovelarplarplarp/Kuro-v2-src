package kuro.module.world;

import kuro.render.fx.FxComponent;
import kuro.render.fx.FxComponent2;
import kuro.render.fx.FxComponent4;

public class WorldComponent32 extends FxComponent4 {
   public final kuro.core.world.WorldComponent6 ref = this.compute("Color");
   public final kuro.core.world.WorldComponent10 refAlt = this.compute("Amount", 14.0, 4.0, 40.0);

   public WorldComponent32() {
      super("JumpBurst", "A shockwave and a burst of stars under your feet when you jump");
   }

   @Override
   public void updateNext() {
      double dVal = this.mc.player.getX();
      double dVal2 = this.mc.player.getY() + 0.05;
      double dVal3 = this.mc.player.getZ();
      FxComponent.Entry mapEntry = FxComponent.compute(this.ref.getInteger());
      this.compute(dVal, dVal2, dVal3)
         .computeAlt(0.55)
         .computeAlt(0.2, 1.6)
         .compute(mapEntry.getIntAlt(), FxComponent.computeIntNext(mapEntry.getIntNext(), 0.6F))
         .compute(FxComponent2.Mode.aBD);

      for (int num = 0; num < this.refAlt.getInt(); num++) {
         double dVal4 = Math.random() * Math.PI * 2.0;
         double dVal5 = 1.5 + Math.random() * 2.5;
         this.compute(dVal, dVal2, dVal3)
            .compute(Math.cos(dVal4) * dVal5, 2.0 + Math.random() * 3.0, Math.sin(dVal4) * dVal5)
            .computeNext(11.0)
            .compute(1.2)
            .computeAlt(0.5 + Math.random() * 0.5)
            .computeAlt(0.09, 0.02)
            .computeSub(0.6)
            .compute(num % 4 == 0 ? mapEntry.getInt() : mapEntry.aBmAlt(), mapEntry.getIntNext())
            .compute(num % 3 == 0 ? FxComponent2.Mode.aBB : FxComponent2.Mode.aBz);
      }
   }
}
