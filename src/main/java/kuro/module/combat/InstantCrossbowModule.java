package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class InstantCrossbowModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Auto Fire", "Fire as soon as the crossbow is charged", true);
   public final WorldComponent10 refAlt = new WorldComponent10("Delay", "Milliseconds between shots", 120.0, 40.0, 500.0, 10.0);
   public long longVal = 0L;

   public InstantCrossbowModule() {
      super("Instant Crossbow", "Fires a charged crossbow instantly", RegistryMode.REF);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void update() {
      this.longVal = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         if (!GuiComponent18.matches(this.mc)) {
            ItemStack stack = this.mc.player.getMainHandStack();
            if (stack.isOf(Items.CROSSBOW)) {
               if (matches(stack)) {
                  if (this.ref.getBoolean() || this.mc.options.useKey.isPressed()) {
                     long longVal2 = System.currentTimeMillis();
                     if (longVal2 >= this.longVal) {
                        GuiComponent12.applyAlt(Hand.MAIN_HAND);
                        this.longVal = longVal2 + this.refAlt.getLong();
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean matches(ItemStack itemStack) {
      return itemStack.get(DataComponentTypes.CHARGED_PROJECTILES) != null;
   }
}
