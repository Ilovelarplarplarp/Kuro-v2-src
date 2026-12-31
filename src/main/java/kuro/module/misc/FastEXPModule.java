package kuro.module.misc;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class FastEXPModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Delay", "Milliseconds between throws", 90.0, 20.0, 500.0, 5.0);
   public long longVal = 0L;

   public FastEXPModule() {
      super("Fast EXP", "Throws experience bottles quicker", RegistryMode.REFExtra);
      this.apply(this.ref);
   }

   @Override
   public void update() {
      this.longVal = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         if (!GuiComponent18.matches(this.mc)) {
            if (this.mc.player.getMainHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
               if (this.mc.options.useKey.isPressed()) {
                  long longVal2 = System.currentTimeMillis();
                  if (longVal2 >= this.longVal) {
                     GuiComponent12.applyAlt(Hand.MAIN_HAND);
                     this.longVal = longVal2 + this.ref.getLong();
                  }
               }
            }
         }
      }
   }
}
