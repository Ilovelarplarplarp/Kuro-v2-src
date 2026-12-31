package kuro.module.misc;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.ui.notify.NotifyComponent;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class GambleRiggerModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Click Delay", "Delay between container slot clicks (ticks)", 0.0, 0.0, 10.0, 1.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Keep Picked Slot", "Keep the winning slot untouched in container", true);
   public final WorldComponent8 refNext = new WorldComponent8("Feedback", "Show notification when rigged", true);
   public int count = 4;
   public int countAlt = 0;

   public GambleRiggerModule() {
      super("GambleRigger", "Rigs 3x3 dispenser/dropper gamble games on servers", RegistryMode.REFExtra);
      this.applyAlt(this.ref, this.refAlt, this.refNext);
   }

   public void apply(int i) {
      this.count = i;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.check_36() && this.mc.player != null) {
         ScreenHandler screenHandler = this.mc.player.currentScreenHandler;
         if (screenHandler != null && screenHandler.slots.size() >= 9) {
            this.countAlt++;
            if (this.countAlt >= this.ref.getInt()) {
               this.countAlt = 0;
               if (screenHandler.slots.size() >= 9) {
                  for (int num = 0; num < 9; num++) {
                     if ((!this.refAlt.getBoolean() || num != this.count) && !screenHandler.getSlot(num).getStack().isEmpty()) {
                        try {
                           GuiComponent12.apply(screenHandler, num, 0, SlotActionType.QUICK_MOVE);
                           if (this.refNext.getBoolean()) {
                              NotifyComponent.apply("GambleRigger", "Cleared slot " + num, NotifyComponent.Mode.BT);
                           }
                           break;
                        } catch (Throwable err) {
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
