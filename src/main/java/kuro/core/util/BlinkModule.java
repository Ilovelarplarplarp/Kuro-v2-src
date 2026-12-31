package kuro.core.util;

import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;

public final class BlinkModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Cancel On Flag", "Disable Blink when the server teleports you", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Allow Rotations", "Let rotation-only packets through while blinking", false);
   public final WorldComponent10 refNext = new WorldComponent10(
      "Max Duration", "Automatically flush after this many seconds (0 = unlimited)", 10.0, 0.0, 60.0, 1.0
   );
   public boolean flag;
   public int count;

   public BlinkModule() {
      super("Blink", "Holds your movement packets, then teleports you when you stop", RegistryMode.REFNext);
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void update() {
      this.flag = false;
      this.count = 0;
   }

   @Override
   public void updateAlt() {
      this.flush();
   }

   public void flush() {
      if (this.mc.player != null && this.mc.world != null) {
         this.flag = true;

         try {
            GuiComponent12.apply(
               this.mc.player.getX(),
               this.mc.player.getY(),
               this.mc.player.getZ(),
               this.mc.player.getYaw(),
               this.mc.player.getPitch(),
               this.mc.player.isOnGround()
            );
         } finally {
            this.flag = false;
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.get() == CfgComponent9.Mode.REF) {
         if (!(this.refNext.getDoubleMain() <= 0.0)) {
            this.count++;
            if (this.count >= this.refNext.getDoubleMain() * 20.0) {
               this.applyExt(false);
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.mc.player != null) {
         if (arg.checkAlt()) {
            if (arg.getPacket() instanceof PlayerPositionLookS2CPacket && this.ref.getBoolean()) {
               this.applyExt(false);
            }
         } else if (!this.flag) {
            if (arg.getPacket() instanceof PlayerMoveC2SPacket playerMoveC2SPacket) {
               if (this.refAlt.getBoolean() && !playerMoveC2SPacket.changesPosition() && playerMoveC2SPacket.changesLook()) {
                  return;
               }

               arg.check();
            }
         }
      }
   }
}
