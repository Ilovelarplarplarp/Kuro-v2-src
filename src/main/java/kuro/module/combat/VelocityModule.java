package kuro.module.combat;

import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent10;
import kuro.render.gui.GuiComponent15;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.util.math.Vec3d;

public final class VelocityModule extends RegistryComponent4 {
   public final WorldComponent3<VelocityModule.Mode> ref = new WorldComponent3<>("Mode", VelocityModule.Mode.REF);
   public final WorldComponent10 refAlt = new WorldComponent10("Horizontal", "Knockback multiplier, 0 = cancel", 0.0, -1.0, 1.0, 0.05);
   public final WorldComponent10 refNext = new WorldComponent10("Vertical", "Knockback multiplier, 0 = cancel", 0.0, -1.0, 1.0, 0.05);
   public final WorldComponent10 refMain = new WorldComponent10("Motion Horizontal", "Kept player motion fraction when Horizontal is 0", 0.0, 0.0, 1.0, 0.05);
   public final WorldComponent10 refSub = new WorldComponent10("Motion Vertical", "Kept player motion fraction when Vertical is 0", 0.0, 0.0, 1.0, 0.05);
   public final WorldComponent10 refExtra = new WorldComponent10("Chance", "Chance to modify the knockback", 100.0, 0.0, 100.0, 1.0);
   public final WorldComponent3<VelocityModule.Mode3> refCore = new WorldComponent3<>("Filter", VelocityModule.Mode3.REF);
   public final WorldComponent8 refAux = new WorldComponent8("Only Move", "Only modify knockback while moving", false);
   public final WorldComponent10 ref_8 = new WorldComponent10(
      "Transaction Buffer", "Pongs to drop so the server applies the delayed velocity first", 0.0, 0.0, 3.0, 1.0
   );
   public final WorldComponent8 ref_9 = new WorldComponent8("Consider Explosion", "Rewrite explosion knockback too", true);
   public final WorldComponent10 ref_10 = new WorldComponent10("Jump Chance", "Chance to jump on a hit", 100.0, 0.0, 100.0, 1.0);
   public final WorldComponent3<VelocityModule.Mode2> ref_11 = new WorldComponent3<>("Trigger", VelocityModule.Mode2.REFAlt);
   public final WorldComponent10 ref_12 = new WorldComponent10("Hits Until Jump", "Hits to take before the jump fires", 2.0, 0.0, 10.0, 1.0);
   public final WorldComponent10 ref_13 = new WorldComponent10("Ticks Until Jump", "Ticks to wait before the jump fires", 2.0, 0.0, 20.0, 1.0);
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public int count = 0;
   public int countAlt = 0;
   public boolean flag = false;

   public VelocityModule() {
      super("Velocity", "Reduces or stops knockback when you take damage", RegistryMode.REF);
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
         this.ref_11,
         this.ref_12,
         this.ref_13
      );
      this.updateNext();
   }

   public void updateNext() {
      boolean flag2 = this.ref.getEnum() == VelocityModule.Mode.REFAlt;
      this.refAlt.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REF);
      this.refNext.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REF);
      this.refMain.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REF);
      this.refSub.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REF);
      this.refExtra.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REF);
      this.refCore.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REF);
      this.refAux.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REF);
      this.ref_8.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REF);
      this.ref_9.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REF);
      this.ref_10.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REFAlt);
      this.ref_11.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REFAlt);
      this.ref_12.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REFAlt && this.ref_11.getEnum() == VelocityModule.Mode2.REF);
      this.ref_13.compute(() -> this.ref.getEnum() == VelocityModule.Mode.REFAlt && this.ref_11.getEnum() == VelocityModule.Mode2.REFAlt);
   }

   @Override
   public void update() {
      super.update();
      this.count = 0;
      this.countAlt = 0;
      this.flag = false;
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (MC.player != null && MC.world != null) {
         if (arg.checkNext()) {
            if (this.ref.getEnum() == VelocityModule.Mode.REF && this.count > 0 && arg.getPacket() instanceof CommonPongC2SPacket) {
               arg.check();
               this.count--;
            }
         } else {
            Packet packet2 = arg.getPacket();
            if (packet2 != null) {
               if (packet2 instanceof EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket2) {
                  if (GlComponent10.computeInt(entityVelocityUpdateS2CPacket2) != MC.player.getId()) {
                     return;
                  }

                  if (this.ref.getEnum() == VelocityModule.Mode.REFAlt) {
                     Vec3d vec = GlComponent10.computeVec3d(entityVelocityUpdateS2CPacket2);
                     this.flag = vec.x == 0.0 && vec.z == 0.0 && vec.y < 0.0;
                  } else {
                     this.apply(arg, entityVelocityUpdateS2CPacket2);
                  }
               } else if (this.ref.getEnum() == VelocityModule.Mode.REF
                  && this.ref_9.getBoolean()
                  && packet2 instanceof ExplosionS2CPacket explosionS2CPacket2
                  && explosionS2CPacket2.playerKnockback().isPresent()) {
                  this.apply(arg, explosionS2CPacket2);
               }
            }
         }
      }
   }

   public void apply(CfgComponent2 arg, EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket) {
      if (this.checkAlt()) {
         double dVal = this.refAlt.getDoubleMain();
         double dVal2 = this.refNext.getDoubleMain();
         if (dVal == 0.0 && dVal2 == 0.0) {
            arg.check();
            this.count = this.count + this.ref_8.getInt();
         } else {
            Vec3d vec = GlComponent10.computeVec3d(entityVelocityUpdateS2CPacket);
            Vec3d vec2 = MC.player.getVelocity();
            double dVal3 = dVal != 0.0 ? vec.x * dVal : vec2.x * this.refMain.getDoubleMain();
            double dVal4 = dVal != 0.0 ? vec.z * dVal : vec2.z * this.refMain.getDoubleMain();
            double dVal5 = dVal2 != 0.0 ? vec.y * dVal2 : vec2.y * this.refSub.getDoubleMain();
            arg.check();
            this.apply(new EntityVelocityUpdateS2CPacket(GlComponent10.computeInt(entityVelocityUpdateS2CPacket), new Vec3d(dVal3, dVal5, dVal4)));
            this.count = this.count + this.ref_8.getInt();
         }
      }
   }

   public void apply(CfgComponent2 arg, ExplosionS2CPacket explosionS2CPacket) {
      if (this.checkAlt()) {
         double dVal = this.refAlt.getDoubleMain();
         double dVal2 = this.refNext.getDoubleMain();
         Vec3d vec = (Vec3d)explosionS2CPacket.playerKnockback().get();
         arg.check();
         ExplosionS2CPacket explosionS2CPacket2 = GlComponent10.computeExplosionS2CPacket(explosionS2CPacket, new Vec3d(vec.x * dVal, vec.y * dVal2, vec.z * dVal));
         if (explosionS2CPacket2 != null) {
            this.apply(explosionS2CPacket2);
         }

         this.count = this.count + this.ref_8.getInt();
      }
   }

   public boolean checkAlt() {
      if (Math.random() * 100.0 > this.refExtra.getDoubleMain()) {
         return false;
      }

      switch ((VelocityModule.Mode3)this.refCore.getEnum()) {
         case REF:
            break;
         case REFAlt:
            if (!MC.player.isOnGround()) {
               return false;
            }
            break;
         case REFNext:
            if (MC.player.isOnGround()) {
               return false;
            }
            break;
         default:
            throw new MatchException(null, null);
      }

      return !this.refAux.getBoolean() || GuiComponent15.matches(MC.player);
   }

   public void apply(Packet packet) {
      ClientPlayNetworkHandler clientPlayNetworkHandler = MC.getNetworkHandler();
      if (clientPlayNetworkHandler != null) {
         try {
            packet.apply(clientPlayNetworkHandler);
         } catch (Throwable err) {
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (this.ref.getEnum() == VelocityModule.Mode.REFAlt) {
            if (MC.player != null) {
               if (MC.player.hurtTime == 9 && MC.player.isOnGround() && MC.player.isSprinting() && !this.flag && this.check() && this.checkNext()) {
                  MC.player.jump();
                  this.countAlt = 0;
               } else {
                  this.updateMain();
               }
            }
         }
      }
   }

   public boolean check() {
      return switch ((VelocityModule.Mode2)this.ref_11.getEnum()) {
         case REF -> this.countAlt >= this.ref_12.getInt();
         case REFAlt -> this.countAlt >= this.ref_13.getInt();
      };
   }

   public void updateMain() {
      if (this.ref_11.getEnum() == VelocityModule.Mode2.REF) {
         if (MC.player.hurtTime == 9) {
            this.countAlt++;
         }
      } else {
         this.countAlt++;
      }
   }

   public boolean checkNext() {
      return Math.random() * 100.0 <= this.ref_10.getDoubleMain();
   }

   public enum Mode {
      REF,
      REFAlt;
   }

   public enum Mode2 {
      REF,
      REFAlt;
   }

   public enum Mode3 {
      REF,
      REFAlt,
      REFNext;
   }
}
