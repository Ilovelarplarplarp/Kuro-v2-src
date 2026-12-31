package kuro.render.gui;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class GuiComponent29 {
   public static final Map<Integer, GuiComponent29.Part> aAn = new ConcurrentHashMap<>();
   public static final double aAo = 0.08;
   public static final double aAp = 0.001;
   public static final double aAq = 0.25;
   public static final double aAr = 8.0;
   public static ClientWorld aAs = null;

   public static void updateAlt() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient != null && minecraftClient.world != null) {
         if (aAs != minecraftClient.world) {
            aAn.clear();
            aAs = minecraftClient.world;
         }

         for (PlayerEntity player2 : minecraftClient.world.getPlayers()) {
            applyAlt(player2);
         }
      }
   }

   public static void applyAlt(Entity entity) {
      Objects.requireNonNull(entity, "entity");
      long longVal2 = System.nanoTime();
      Vec3d vec = new Vec3d(entity.getX(), entity.getY(), entity.getZ());
      GuiComponent29.Part part = aAn.get(entity.getId());
      if (part == null) {
         part = new GuiComponent29.Part(vec, longVal2);
         aAn.put(entity.getId(), part);
      } else {
         double dVal = (longVal2 - part.longVal) / 1.0E9;
         if (!(dVal <= 0.001)) {
            if (dVal > 0.25) {
               part.ayE = vec;
               part.longVal = longVal2;
            } else {
               Vec3d vec2 = vec.subtract(part.ayE);
               if (vec2.length() > 8.0) {
                  part.ayE = vec;
                  part.longVal = longVal2;
                  part.aAt = Vec3d.ZERO;
                  part.ach = 0;
               } else {
                  Vec3d vec3 = vec2.multiply(1.0 / dVal);
                  double dVal2 = computeDouble(dVal, 0.08);
                  if (part.ach == 0) {
                     part.aAt = vec3;
                  } else {
                     part.aAt = computeVec3d(part.aAt, vec3, dVal2);
                  }

                  part.ach++;
                  part.ayE = vec;
                  part.longVal = longVal2;
               }
            }
         }
      }
   }

   public static Vec3d computeVec3d(Entity entity) {
      return computeVec3dAlt(entity).multiply(0.05);
   }

   public static Vec3d computeVec3dAlt(Entity entity) {
      GuiComponent29.Part part = aAn.get(entity.getId());
      return part != null && part.ach > 0 ? part.aAt : entity.getVelocity().multiply(20.0);
   }

   public static double computeDoubleAlt(Entity entity) {
      Vec3d vec = computeVec3d(entity);
      return Math.hypot(vec.x, vec.z);
   }

   public static double computeDouble(Entity entity) {
      Vec3d vec = computeVec3dAlt(entity);
      return Math.hypot(vec.x, vec.z);
   }

   public static void apply(Entity entity) {
      aAn.remove(entity.getId());
   }

   public static void update() {
      aAn.clear();
      aAs = null;
   }

   public static boolean matches(Entity entity) {
      GuiComponent29.Part part = aAn.get(entity.getId());
      return part != null && part.ach > 0;
   }

   public static double computeDouble(double d, double e) {
      if (e <= 0.0) {
         return 1.0;
      }

      double dVal = 1.0 - Math.exp(-d / e);
      return Math.max(0.0, Math.min(1.0, dVal));
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Vec3d vec3d2, double d) {
      return new Vec3d(vec3d.x + (vec3d2.x - vec3d.x) * d, vec3d.y + (vec3d2.y - vec3d.y) * d, vec3d.z + (vec3d2.z - vec3d.z) * d);
   }

   public static final class Part {
      public Vec3d ayE;
      public long longVal;
      public Vec3d aAt;
      public int ach;

      public Part(Vec3d vec3d, long l) {
         this.ayE = vec3d;
         this.longVal = l;
         this.aAt = Vec3d.ZERO;
         this.ach = 0;
      }
   }
}
