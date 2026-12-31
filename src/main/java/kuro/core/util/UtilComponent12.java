package kuro.core.util;

import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent10;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;

public class UtilComponent12 extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Chance", "Chance to jump when you take a hit", 100.0, 0.0, 100.0, 1.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Liquid Check", "Don't jump while in water or lava", true);
   public final WorldComponent8 refNext = new WorldComponent8("Web Check", "Don't jump while in webs", true);
   public final WorldComponent8 refMain = new WorldComponent8("On Ground Only", "Only jump when standing on the ground", true);
   public final WorldComponent10 refSub = new WorldComponent10(
      "Max Up Velocity", "Don't jump if the knockback lifts you faster than this (blocks/tick) — higher values flag", 0.15, 0.0, 0.4, 0.05
   );
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public boolean flag = false;

   public UtilComponent12() {
      super("JumpReset", "Jumps right as you take damage to reduce knockback", RegistryMode.REFNext);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub);
   }

   @Override
   public void update() {
      super.update();
      this.flag = false;
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      this.flag = false;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (MC.player != null) {
            if (MC.player.hurtTime <= 0 && this.flag) {
               this.flag = false;
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (arg.checkAlt()) {
         if (MC.player != null && MC.world != null) {
            if (arg.getPacket() instanceof EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket) {
               if (GlComponent10.computeInt(entityVelocityUpdateS2CPacket) == MC.player.getId()) {
                  if (!this.flag) {
                     if (MC.player.hurtTime > 0) {
                        if (!this.refMain.getBoolean() || MC.player.isOnGround()) {
                           if (!MC.player.getAbilities().flying && !MC.player.isGliding()) {
                              double dVal = GlComponent10.computeVec3d(entityVelocityUpdateS2CPacket).y;
                              if (!(dVal > this.refSub.getDoubleMain())) {
                                 if (!(dVal < -0.4)) {
                                    if (this.check()) {
                                       MC.player.jump();
                                       this.flag = true;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean check() {
      if (MC.player != null && MC.world != null) {
         if (Math.random() * 100.0 > this.ref.getDoubleMain()) {
            return false;
         } else {
            return !this.refAlt.getBoolean() || !MC.player.isTouchingWater() && !MC.player.isInLava()
               ? !this.refNext.getBoolean() || !MC.world.getBlockState(MC.player.getBlockPos()).getBlock().getTranslationKey().contains("web")
               : false;
         }
      } else {
         return false;
      }
   }
}
