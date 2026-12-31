package kuro.render.gui;

import java.lang.reflect.Field;
import java.util.Optional;
import kuro.mixin.ClientPlayerInteractionManagerAccessor;
import kuro.mixin.PlayerInventoryAccessor;
import kuro.module.registry.RegistryComponent5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class GuiComponent25 {
   public static final MinecraftClient azt = MinecraftClient.getInstance();
   public static Field azj = null;
   public static boolean azk = false;

   public static void apply(Packet<?> packet) {
      if (packet != null && azt.player != null) {
         try {
            azt.player.networkHandler.sendPacket(packet);
         } catch (Throwable err) {
         }
      }
   }

   public static Field getField() {
      if (azk) {
         return azj;
      }

      azk = true;

      try {
         Field field = PlayerInventory.class.getDeclaredField("selected");
         field.setAccessible(true);
         azj = field;
      } catch (Exception err) {
         try {
            Field field2 = PlayerInventory.class.getDeclaredField("selectedSlot");
            field2.setAccessible(true);
            azj = field2;
         } catch (Exception err2) {
            azj = null;
         }
      }

      return azj;
   }

   public static int getInt() {
      if (azt.player == null) {
         return 0;
      }

      try {
         return ((PlayerInventoryAccessor)azt.player.getInventory()).getSelected();
      } catch (Throwable err) {
         Field field = getField();
         if (field != null) {
            try {
               return field.getInt(azt.player.getInventory());
            } catch (Exception err2) {
            }
         }

         return 0;
      }
   }

   public static void apply(int i) {
      if (azt.player != null) {
         if (i >= 0 && i <= 8) {
            i = RegistryComponent5.computeIntAlt(i);
            if (getInt() != i) {
               try {
                  ((PlayerInventoryAccessor)azt.player.getInventory()).setSelected(i);
               } catch (Throwable err) {
                  Field field = getField();
                  if (field != null) {
                     try {
                        field.setInt(azt.player.getInventory(), i);
                     } catch (Exception err2) {
                     }
                  }
               }
            }

            if (azt.interactionManager != null) {
               try {
                  ((ClientPlayerInteractionManagerAccessor)azt.interactionManager).invokeEnsureHasSentCarriedItem();
                  return;
               } catch (Throwable err3) {
               }
            }

            apply(new UpdateSelectedSlotC2SPacket(i));
         }
      }
   }

   public static void apply(KeyBinding keyBinding) {
      if (keyBinding != null) {
         try {
            Field field = KeyBinding.class.getDeclaredField("clickCount");
            field.setAccessible(true);
            field.setInt(keyBinding, 0);
         } catch (Exception err) {
         }
      }
   }

   public static void update() {
      if (azt.options != null) {
         apply(azt.options.attackKey);
      }
   }

   public static boolean matchesNext(LivingEntity livingEntity) {
      if (livingEntity == null) {
         return false;
      } else if (livingEntity.isBlocking()) {
         return true;
      } else {
         return !livingEntity.isUsingItem() ? false : !livingEntity.getActiveItem().isEmpty() && livingEntity.getActiveItem().getItem() instanceof ShieldItem;
      }
   }

   public static boolean matches(LivingEntity livingEntity) {
      if (azt.player != null && livingEntity != null) {
         Vec3d vec = azt.player.getEyePos();
         Vec3d vec2 = livingEntity.getEyePos();
         Vec3d vec3 = vec.subtract(vec2);
         Vec3d vec4 = new Vec3d(vec3.x, 0.0, vec3.z);
         if (vec4.lengthSquared() < 1.0E-6) {
            return true;
         }

         vec4 = vec4.normalize();

         Vec3d vec5;
         try {
            vec5 = livingEntity.getRotationVector(0.0F, livingEntity.getHeadYaw());
         } catch (Throwable err) {
            vec5 = new Vec3d(-Math.sin(Math.toRadians(livingEntity.getHeadYaw())), 0.0, Math.cos(Math.toRadians(livingEntity.getHeadYaw())));
         }

         Vec3d vec6 = new Vec3d(vec5.x, 0.0, vec5.z);
         if (vec6.lengthSquared() < 1.0E-6) {
            return true;
         }

         vec6 = vec6.normalize();
         return vec6.dotProduct(vec4) >= 0.0;
      } else {
         return false;
      }
   }

   public static double computeDouble(PlayerEntity playerEntity, Entity entity) {
      if (playerEntity != null && entity != null) {
         Vec3d vec = playerEntity.getEyePos();
         Box box = entity.getBoundingBox();
         double dVal = Math.max(box.minX, Math.min(vec.x, box.maxX));
         double dVal2 = Math.max(box.minY, Math.min(vec.y, box.maxY));
         double dVal3 = Math.max(box.minZ, Math.min(vec.z, box.maxZ));
         double dVal4 = vec.x - dVal;
         double dVal5 = vec.y - dVal2;
         double dVal6 = vec.z - dVal3;
         return Math.sqrt(dVal4 * dVal4 + dVal5 * dVal5 + dVal6 * dVal6);
      } else {
         return Double.MAX_VALUE;
      }
   }

   public static double computeDouble(PlayerEntity playerEntity) {
      double dVal = 2.9;
      if (playerEntity == null) {
         return dVal;
      }

      Vec3d vec = playerEntity.getVelocity();
      if (!playerEntity.isOnGround() && vec.y < 0.0) {
         dVal -= Math.min(0.3, Math.abs(vec.y));
      }

      double dVal2 = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
      if (dVal2 > 0.05) {
         dVal -= Math.min(0.2, dVal2 * 0.6);
      }

      return dVal;
   }

   public static boolean matches(PlayerEntity playerEntity, Entity entity, double d) {
      if (playerEntity != null && entity != null && azt.world != null) {
         if (computeDouble(playerEntity, entity) > d) {
            return false;
         }

         Vec3d vec = playerEntity.getEyePos();

         Vec3d vec2;
         try {
            vec2 = playerEntity.getRotationVec(1.0F);
         } catch (Throwable err) {
            return true;
         }

         Vec3d vec3 = vec.add(vec2.multiply(d));
         Optional opt = entity.getBoundingBox().raycast(vec, vec3);
         if (opt.isEmpty()) {
            return false;
         }

         Vec3d vec4 = (Vec3d)opt.get();
         BlockHitResult blockHitResult = azt.world.raycast(new RaycastContext(vec, vec4, ShapeType.COLLIDER, FluidHandling.NONE, playerEntity));
         return blockHitResult.getType() == Type.MISS || !(blockHitResult.getPos().squaredDistanceTo(vec) < vec4.squaredDistanceTo(vec) - 0.01);
      } else {
         return false;
      }
   }

   public static int computeInt(LivingEntity livingEntity) {
      if (livingEntity != null && livingEntity.isUsingItem()) {
         ItemStack stack = livingEntity.getActiveItem();
         return !stack.isEmpty() && stack.getItem() instanceof ShieldItem ? 72000 - livingEntity.getItemUseTimeLeft() : 0;
      } else {
         return 0;
      }
   }

   public static boolean matchesAlt(LivingEntity livingEntity) {
      return computeInt(livingEntity) > 5;
   }

   public static boolean matches(PlayerEntity playerEntity) {
      return playerEntity != null && !playerEntity.isOnGround() && playerEntity.fallDistance >= 1.5;
   }
}
