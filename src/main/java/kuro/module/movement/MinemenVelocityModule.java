package kuro.module.movement;

import kuro.core.cfg.CfgComponent2;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.render.gl.GlComponent10;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.util.math.Vec3d;

public final class MinemenVelocityModule extends MovementComponent {
   public final WorldComponent10 ref = new WorldComponent10("Horizontal", "Share of the horizontal knockback you keep", 0.0, 0.0, 100.0, 5.0).computeAlt("%");
   public final WorldComponent10 refAlt = new WorldComponent10("Vertical", "Share of the vertical knockback you keep", 100.0, 0.0, 100.0, 5.0).computeAlt("%");

   public MinemenVelocityModule() {
      super("Minemen Velocity", "Take less knockback, works with Minemen Disabler");
      this.apply(this.ref, this.refAlt);
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (!arg.checkNext() && !arg.checkSub() && this.mc.player != null) {
         if (arg.getPacket() instanceof EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket) {
            if (GlComponent10.computeInt(entityVelocityUpdateS2CPacket) == this.mc.player.getId()) {
               double dVal = this.ref.getDoubleMain() / 100.0;
               double dVal2 = this.refAlt.getDoubleMain() / 100.0;
               if (!(dVal >= 1.0) || !(dVal2 >= 1.0)) {
                  Vec3d vec = GlComponent10.computeVec3d(entityVelocityUpdateS2CPacket);
                  arg.check();
                  if (!(dVal <= 0.0) || !(dVal2 <= 0.0)) {
                     this.apply(new EntityVelocityUpdateS2CPacket(GlComponent10.computeInt(entityVelocityUpdateS2CPacket), new Vec3d(vec.x * dVal, vec.y * dVal2, vec.z * dVal)));
                  }
               }
            }
         }
      }
   }

   public void apply(Packet packet) {
      ClientPlayNetworkHandler clientPlayNetworkHandler = this.mc.getNetworkHandler();
      if (clientPlayNetworkHandler != null) {
         try {
            packet.apply(clientPlayNetworkHandler);
         } catch (Throwable err) {
         }
      }
   }
}
