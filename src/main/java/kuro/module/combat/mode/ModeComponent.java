package kuro.module.combat.mode;

import kuro.core.cfg.CfgComponent2;
import kuro.module.misc.extra.ExtraApi;
import kuro.render.gl.GlComponent10;
import kuro.render.gl.GlComponent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class ModeComponent implements ExtraApi {
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   @Override
   public String getText() {
      return "Packet";
   }

   @Override
   public void apply(CfgComponent2 arg, Object object) {
      if (arg.checkNext() && MC.player != null && MC.world != null) {
         int num = -1;
         if (arg.getPacket() instanceof PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket) {
            num = GlComponent10.computeInt(playerInteractEntityC2SPacket);
         } else if (arg.getPacket() instanceof PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket2) {
            num = GlComponent6.computeInt(playerInteractEntityC2SPacket2);
         }

         if (num != -1) {
            Entity entity2 = null;
            if (MC.crosshairTarget instanceof EntityHitResult entityHitResult && MC.crosshairTarget.getType() == Type.ENTITY) {
               entity2 = entityHitResult.getEntity();
            }

            if (entity2 == null) {
               entity2 = MC.world.getEntityById(num);
            }

            if (entity2 instanceof EndCrystalEntity || matchesAlt(entity2)) {
               if (!this.check()) {
                  return;
               }

               entity2.discard();
               entity2.setRemoved(RemovalReason.KILLED);
            }
         }
      }
   }

   public static boolean matchesAlt(Entity entity) {
      if (entity == null) {
         return false;
      }

      String str = entity.getClass().getSimpleName();
      return "Slime".equals(str) || "MagmaCube".equals(str);
   }

   public boolean check() {
      if (MC.player == null) {
         return false;
      }

      StatusEffectInstance statusEffectInstance = MC.player.getStatusEffect(StatusEffects.WEAKNESS);
      StatusEffectInstance statusEffectInstance2 = MC.player.getStatusEffect(StatusEffects.STRENGTH);
      return statusEffectInstance == null || statusEffectInstance2 != null && statusEffectInstance2.getAmplifier() > statusEffectInstance.getAmplifier() || this.matches(MC.player.getMainHandStack());
   }

   public boolean matches(ItemStack itemStack) {
      return itemStack != null && !itemStack.isEmpty()
         ? itemStack.isIn(ItemTags.SWORDS)
            || itemStack.isIn(ItemTags.AXES)
            || itemStack.isIn(ItemTags.PICKAXES)
            || itemStack.isIn(ItemTags.SHOVELS)
            || itemStack.isIn(ItemTags.HOES)
         : false;
   }

   public boolean matches(Entity entity) {
      if (MC.player != null && MC.world != null && entity != null) {
         Vec3d vec = MC.player.getEyePos();
         Vec3d vec2 = entity.getBoundingBox().getCenter();
         Vec3d vec3 = new Vec3d(vec2.x, entity.getBoundingBox().maxY - 0.1, vec2.z);
         Vec3d vec4 = new Vec3d(vec2.x, entity.getBoundingBox().minY + 0.1, vec2.z);
         return this.matches(vec, vec2) || this.matches(vec, vec3) || this.matches(vec, vec4);
      } else {
         return false;
      }
   }

   public boolean matches(Vec3d vec3d, Vec3d vec3d2) {
      BlockHitResult blockHitResult = MC.world.raycast(new RaycastContext(vec3d, vec3d2, ShapeType.COLLIDER, FluidHandling.NONE, MC.player));
      return blockHitResult.getType() == Type.MISS || blockHitResult.getPos().squaredDistanceTo(vec3d) >= vec3d2.squaredDistanceTo(vec3d) - 0.05;
   }
}
