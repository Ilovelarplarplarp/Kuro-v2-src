package kuro.render.gui;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public final class GuiComponent28 {
   public static final Mutable aAi = new Mutable();

   public static boolean matches(Entity entity) {
      if (entity == null) {
         return false;
      }

      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.world == null) {
         return false;
      }

      Box box = entity.getBoundingBox().expand(0.05);
      int num = (int)Math.floor(box.minX);
      int num2 = (int)Math.floor(box.maxX);
      int num3 = (int)Math.floor(box.minY);
      int num4 = (int)Math.floor(box.maxY);
      int num5 = (int)Math.floor(box.minZ);
      int num6 = (int)Math.floor(box.maxZ);

      for (int num7 = num; num7 <= num2; num7++) {
         for (int num8 = num3; num8 <= num4; num8++) {
            for (int num9 = num5; num9 <= num6; num9++) {
               if (minecraftClient.world.getBlockState(aAi.set(num7, num8, num9)).isOf(Blocks.COBWEB)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static boolean matches(Entity entity, Entity entity2, GuiComponent28.Mode arg, double d) {
      return matches(entity, entity2, arg, d, entityx -> true);
   }

   public static boolean matches(Entity entity, Entity entity2, GuiComponent28.Mode arg, double d, Predicate<Entity> predicate) {
      if (arg != GuiComponent28.Mode.aAj && entity != null && entity2 != null) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient.world == null) {
            return false;
         }

         Box box = entity2.getBoundingBox();
         Box box2 = box.expand(arg == GuiComponent28.Mode.aAl ? Math.max(1.0, d) : 2.0);
         List list = minecraftClient.world
            .getOtherEntities(entity, box2, entity3 -> entity3 != entity2 && entity3 != entity && entity3.canHit() && predicate.test(entity3));
         Vec3d vec = entity.getEyePos();
         Vec3d vec2 = box.getCenter();
         double dVal = vec.squaredDistanceTo(vec2);

         for (int num = 0; num < list.size(); num++) {
            Entity entity4 = (Entity)list.get(num);
            if (arg != GuiComponent28.Mode.aAk || entity4 instanceof EndCrystalEntity) {
               if (box.intersects(entity4.getBoundingBox())) {
                  return true;
               }

               Optional opt = entity4.getBoundingBox().expand(entity4.getTargetingMargin()).raycast(vec, vec2);
               if (opt.isPresent() && vec.squaredDistanceTo((Vec3d)opt.get()) < dVal - 1.0E-7) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public enum Mode {
      aAj,
      aAk,
      aAl;
   }
}
