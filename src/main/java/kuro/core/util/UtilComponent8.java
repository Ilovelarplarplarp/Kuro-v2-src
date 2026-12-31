package kuro.core.util;

import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent9;
import kuro.core.state.StateComponent;
import kuro.core.state.StateComponent2;
import kuro.core.state.StateComponent3;
import kuro.core.state.StateComponent4;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.misc.MiscComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;

public final class UtilComponent8 extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Auto Aim", true);
   public final WorldComponent3<UtilComponent8.Mode2> refAlt = new WorldComponent3<>("Aim Math", UtilComponent8.Mode2.REFAlt);
   public final WorldComponent3<UtilComponent8.Mode> refNext = new WorldComponent3<>(
      "Pearl Aim",
      "FOLLOW CAM throws the pearl exactly where the camera looks. LAND AIM silently aims higher so the pearl lands at your crosshair point.",
      UtilComponent8.Mode.REF
   );
   public final WorldComponent8 refMain = new WorldComponent8("Silent Aim", true);
   public final WorldComponent7 refSub = new WorldComponent7("High Delay", 0.0, 10.0, 2.0, 2.0, 1.0);
   public final WorldComponent10 refExtra = new WorldComponent10("Prediction Range", 60.0, 20.0, 100.0, 1.0);
   public final WorldComponent8 refCore = new WorldComponent8("Switch Back", true);
   public final WorldComponent refAux = new WorldComponent("High Pearl Catch", -1);
   public final WorldComponent ref_8 = new WorldComponent("Low Pearl Catch", -1);
   public final WorldComponent ref_9 = new WorldComponent("Sky Pearl Catch", "Throw the pearl and the wind charge straight up", -1);
   public final WorldComponent ref_10 = new WorldComponent("Instant Pearl Catch", -1);
   public final WorldComponent ref_11 = new WorldComponent("Async Pearl Catch", -1);
   public boolean flag = false;
   public boolean flagAlt = false;
   public boolean flagNext = false;
   public boolean flagMain = false;
   public boolean flagSub = false;
   public final StateComponent4 ref_12 = new StateComponent4(this);
   public final StateComponent2 ref_13 = new StateComponent2(this, this.ref_12);
   public final StateComponent ref_14 = new StateComponent(this);
   public final StateComponent3 ref_15 = new StateComponent3(this);

   public UtilComponent8() {
      super("PearlCatch", "Catches your own thrown ender pearl in mid-air", RegistryMode.REFNext);
      this.refMain.compute(this.ref::getBoolean);
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11
      );
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      MiscComponent.flag = false;
      this.ref_12.update();
      this.ref_13.apply(false);
      this.ref_14.updateAlt();
      this.ref_15.apply(false);
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (this.mc.player != null && this.mc.world != null && !GuiComponent18.matches(this.mc)) {
            this.updateNext();
            this.ref_14.updateMain();
            this.ref_15.updateNext();
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (this.mc.player != null && this.mc.world != null) {
            if (!this.ref_15.checkAlt()) {
               this.ref_15.updateMain();
            } else if (!this.ref_14.check()) {
               this.ref_13.update();
            }
         }
      }
   }

   public void updateNext() {
      boolean flag2 = GuiComponent3.matchesAlt(this.refAux.getInteger());
      boolean flag3 = GuiComponent3.matchesAlt(this.ref_8.getInteger());
      boolean flag4 = GuiComponent3.matchesAlt(this.ref_9.getInteger());
      boolean flag5 = GuiComponent3.matchesAlt(this.ref_10.getInteger());
      boolean flag6 = GuiComponent3.matchesAlt(this.ref_11.getInteger());
      if (flag2 && !this.flag) {
         if (this.refAlt.getEnum() == UtilComponent8.Mode2.REFMain) {
            this.ref_15.update();
         } else {
            this.ref_13.apply(StateComponent2.Mode2.REF);
         }
      }

      if (flag3 && !this.flagAlt) {
         if (this.refAlt.getEnum() == UtilComponent8.Mode2.REFMain) {
            this.ref_15.update();
         } else {
            this.ref_13.apply(StateComponent2.Mode2.REFAlt);
         }
      }

      if (flag4 && !this.flagNext) {
         this.ref_13.apply(StateComponent2.Mode2.REFNext);
      }

      if (flag5 && !this.flagMain) {
         this.ref_14.updateNext();
      }

      if (flag6 && !this.flagSub) {
         this.ref_15.update();
      }

      this.flag = flag2;
      this.flagAlt = flag3;
      this.flagNext = flag4;
      this.flagMain = flag5;
      this.flagSub = flag6;
   }

   public WorldComponent8 get_15() {
      return this.ref;
   }

   public WorldComponent3<UtilComponent8.Mode2> getSub() {
      return this.refAlt;
   }

   public WorldComponent3<UtilComponent8.Mode> getNext() {
      return this.refNext;
   }

   public WorldComponent8 get_11() {
      return this.refMain;
   }

   public WorldComponent7 get() {
      return this.refSub;
   }

   public WorldComponent10 getExt() {
      return this.refExtra;
   }

   public WorldComponent8 get_16() {
      return this.refCore;
   }

   public WorldComponent get_10() {
      return this.refAux;
   }

   public WorldComponent get_14() {
      return this.ref_8;
   }

   public WorldComponent getEx() {
      return this.ref_9;
   }

   public WorldComponent getCore() {
      return this.ref_10;
   }

   public WorldComponent get_13() {
      return this.ref_11;
   }

   public StateComponent2 getExtra() {
      return this.ref_13;
   }

   public StateComponent getAlt() {
      return this.ref_14;
   }

   public StateComponent3 getAux() {
      return this.ref_15;
   }

   public StateComponent4 get_12() {
      return this.ref_12;
   }

   public enum Mode {
      REF,
      REFAlt;
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext,
      REFMain;
   }
}
