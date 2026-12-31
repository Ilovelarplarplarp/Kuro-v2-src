package kuro.module.movement;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent27;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class MinemenTeleportModule extends MovementComponent {
   public static final int COUNT = 40;
   public static final double VALUE = 2.5;
   public final WorldComponent10 ref = new WorldComponent10("Range", "Furthest distance in blocks", 30.0, 3.0, 100.0, 1.0);
   public final WorldComponent10 refAlt = new WorldComponent10("Packet Step", "Longest jump in blocks a single position packet makes", 12.0, 1.0, 50.0, 1.0);
   public final WorldComponent8 refNext = new WorldComponent8("Allow Air", "Teleport to the end of the range when you look at nothing", true);
   public boolean flag;

   public MinemenTeleportModule() {
      super("Minemen Teleport", "Teleport to where you look, works with Minemen Disabler");
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   public void updateNext() {
      this.flag = true;
   }

   public void updateSub() {
      this.flag = false;
   }

   @KuroEvent6
   public void applyAlt(CfgComponent9 arg) {
      if (arg.checkNext() && this.flag) {
         this.flag = false;

         try {
            this.updateMain();
         } finally {
            this.applyExt(false);
         }
      }
   }

   public void updateMain() {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 != null && this.mc.world != null && GuiComponent12.check()) {
         Vec3d vec = player2.getEyePos();
         Vec3d vec2 = vec.add(player2.getRotationVector().multiply(this.ref.getDoubleMain()));
         BlockHitResult blockHitResult = this.mc.world.raycast(new RaycastContext(vec, vec2, ShapeType.COLLIDER, FluidHandling.NONE, player2));
         Vec3d vec3;
         if (blockHitResult.getType() == Type.MISS) {
            if (!this.refNext.getBoolean()) {
               GuiComponent27.apply("Minemen Teleport: nothing in range");
               return;
            }

            vec3 = vec2;
         } else {
            Vec3d vec4 = blockHitResult.getPos();
            Direction dir = blockHitResult.getSide();

            vec3 = switch (dir) {
               case UP -> vec4;
               case DOWN -> new Vec3d(vec4.x, vec4.y - player2.getHeight() - 0.01, vec4.z);
               default -> new Vec3d(vec4.x + dir.getOffsetX() * 0.4, vec4.y, vec4.z + dir.getOffsetZ() * 0.4);
            };
         }

         Vec3d vec5 = this.computeVec3d(player2, vec3);
         if (vec5 == null) {
            GuiComponent27.apply("Minemen Teleport: no room to stand there");
         } else {
            Vec3d vec6 = player2.getEntityPos();
            int num = Math.min(40, (int)Math.ceil(vec6.distanceTo(vec5) / this.refAlt.getDoubleMain()));

            for (int num2 = 1; num2 < num; num2++) {
               Vec3d vec7 = vec6.lerp(vec5, (double)num2 / num);
               GuiComponent12.applyMain(vec7.x, vec7.y, vec7.z, false);
            }

            GuiComponent12.applyMain(vec5.x, vec5.y, vec5.z, false);
            player2.setPosition(vec5.x, vec5.y, vec5.z);
            player2.setVelocity(Vec3d.ZERO);
         }
      }
   }

   public Vec3d computeVec3d(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      for (double dVal = 0.0; dVal <= 2.5; dVal += 0.25) {
         Vec3d vec = vec3d.add(0.0, dVal, 0.0);
         Box box = clientPlayerEntity.getBoundingBox().offset(vec.subtract(clientPlayerEntity.getEntityPos()));
         if (this.mc.world.isSpaceEmpty(clientPlayerEntity, box)) {
            return vec;
         }
      }

      return null;
   }
}
