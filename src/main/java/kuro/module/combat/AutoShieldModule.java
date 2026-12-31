package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent7;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;

public final class AutoShieldModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Range", "Distance at which a swing is respected", 4.0, 1.0, 8.0, 0.5);
   public final WorldComponent8 refAlt = new WorldComponent8("Only Players", "", true);
   public int count = 0;
   public boolean flag = false;

   public AutoShieldModule() {
      super("Auto Shield", "Raises your shield when someone nearby swings", RegistryMode.REF);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void updateAlt() {
      this.updateNext();
   }

   public void updateNext() {
      if (this.flag) {
         this.mc.options.useKey.setPressed(false);
         this.flag = false;
      }

      this.count = 0;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (!GuiComponent18.matches(this.mc)
            && this.mc.player.getOffHandStack().isOf(Items.SHIELD)
            && !(RegistryComponent.REF.compute(SwordBotModule.class) instanceof SwordBotModule swordBotModule && swordBotModule.check_36())) {
            double dVal = this.ref.getDoubleMain() * this.ref.getDoubleMain();
            boolean flag2 = false;

            for (PlayerEntity player2 : this.mc.world.getPlayers()) {
               if (player2 != this.mc.player
                  && player2.isAlive()
                  && !(player2.squaredDistanceTo(this.mc.player) > dVal)
                  && (GlComponent5.matches(player2) || player2.isBlocking())) {
                  flag2 = true;
                  break;
               }
            }

            if (this.refAlt.getBoolean() && !flag2 && this.count == 0) {
               this.updateNext();
            } else {
               if (flag2) {
                  this.count = 6;
               }

               if (this.count > 0) {
                  this.count--;
                  if (!this.mc.player.isUsingItem()) {
                     GuiComponent7.update();
                     this.mc.options.useKey.setPressed(true);
                     this.flag = true;
                  }
               } else {
                  this.updateNext();
               }
            }
         } else {
            this.updateNext();
         }
      } else {
         this.updateNext();
      }
   }
}
