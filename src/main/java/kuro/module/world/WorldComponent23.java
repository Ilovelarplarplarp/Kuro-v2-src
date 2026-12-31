package kuro.module.world;

import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent21;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent8;
import kuro.render.gui.GuiComponent30;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;

public class WorldComponent23 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent10 ref = new kuro.core.world.WorldComponent10(
      "Opacity", "How solid the spirit looks, in percent", 50.0, 10.0, 100.0, 1.0
   );
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10(
      "Duration", "How long the spirit stays, in seconds", 3.0, 0.5, 10.0, 0.1
   );
   public final kuro.core.world.WorldComponent6 refNext = new kuro.core.world.WorldComponent6("Color", "Colour of the spirit's glow and tint", -6297345);
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10(
      "Tint", "How much the skin takes on the colour, in percent", 30.0, 0.0, 100.0, 1.0
   );
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("Self", "Leave a spirit when you pop", false);
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("Players Only", "Only players leave spirits, not mobs", true);

   public WorldComponent23() {
      super("Totem Spirits", "Leaves a see-through copy of whoever pops a totem, in their own skin, where they popped", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra);
   }

   @Override
   public void update() {
      RenderComponent8.check();
   }

   @Override
   public void updateAlt() {
      RenderComponent8.update();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      RenderComponent8.update();
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && arg.checkAlt()) {
         if (arg.getPacket() instanceof EntityStatusS2CPacket entityStatusS2CPacket && entityStatusS2CPacket.getStatus() == 35) {
            this.mc
               .execute(
                  () -> {
                     if (this.check_36() && this.mc.world != null && this.mc.player != null) {
                        if (entityStatusS2CPacket.getEntity(this.mc.world) instanceof LivingEntity elem) {
                           if (elem == this.mc.player ? this.refSub.getBoolean() : !this.refExtra.getBoolean() || elem instanceof PlayerEntity) {
                              int num = this.refNext.getInteger() & 16777215;
                              int num2 = (int)Math.round(this.refMain.getDoubleMain() * 2.55);
                              RenderComponent8.apply(
                                 elem, GuiComponent30.getFloat(), this.refAlt.getFloat() * 1000.0F, this.ref.getFloat() / 100.0F, num2 << 24 | num
                              );
                           }
                        }
                     }
                  }
               );
         }
      }
   }
}
