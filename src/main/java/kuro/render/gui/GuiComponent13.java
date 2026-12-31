package kuro.render.gui;

import kuro.input.InputComponent15;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class GuiComponent13 {
   public static final GuiComponent13 azr = new GuiComponent13();
   public static final MinecraftClient azs = MinecraftClient.getInstance();

   public static Vec3d computeVec3d(InputComponent15 arg) {
      float fVal = arg.getFloat() * (float) (Math.PI / 180.0);
      float fVal2 = -arg.getFloatAlt() * (float) (Math.PI / 180.0);
      float fVal3 = (float)Math.cos(fVal2);
      float fVal4 = (float)Math.sin(fVal2);
      float fVal5 = (float)Math.cos(fVal);
      float fVal6 = (float)Math.sin(fVal);
      return new Vec3d(fVal4 * fVal5, -fVal6, fVal3 * fVal5);
   }

   public static BlockHitResult computeBlockHitResult(InputComponent15 arg, double d) {
      if (azs.player != null && azs.world != null) {
         Vec3d vec = azs.player.getEyePos();
         Vec3d vec2 = computeVec3d(arg);
         Vec3d vec3 = vec.add(vec2.multiply(d));
         return azs.world.raycast(new RaycastContext(vec, vec3, ShapeType.OUTLINE, FluidHandling.NONE, azs.player));
      } else {
         return null;
      }
   }

   public static EntityHitResult computeEntityHitResult(InputComponent15 arg, double d) {
      if (azs.player != null && azs.world != null) {
         Vec3d vec = azs.player.getEyePos();
         Vec3d vec2 = computeVec3d(arg);
         Vec3d vec3 = vec.add(vec2.multiply(d));
         Box box = azs.player.getBoundingBox().stretch(vec2.multiply(d)).expand(1.0);
         return ProjectileUtil.raycast(azs.player, vec, vec3, box, entity -> !entity.isSpectator() && entity.canHit(), d * d);
      } else {
         return null;
      }
   }
}
