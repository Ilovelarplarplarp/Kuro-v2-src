package kuro.module.combat.aim;

import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import kuro.render.gui.GuiComponent11;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class AimComponent {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final float AMOUNT = 1.5F;
   public static final double VALUE = 0.03;
   public static final double VALUEAlt = 0.99;
   public static final double VALUENext = 0.8;
   public static final double VALUEMain = 0.98;
   public static final double VALUESub = 0.91;
   public static final double VALUEExtra = 0.546;
   public static final double VALUECore = 0.02;
   public static final double VALUEAux = 0.8;
   public static final double VALUE_8 = 0.02;
   public static final double VALUE_9 = 0.5;
   public static final double VALUE_10 = 0.2;
   public static final double VALUE_11 = -0.15;
   public static final double VALUE_12 = 0.8;
   public static final double VALUE_13 = 0.99;
   public static final double VALUE_14 = 0.05;
   public static final int COUNT = 3;
   public static final double VALUE_15 = 48.0;
   public static final double VALUE_16 = 2.0;
   public static final int COUNTAlt = 1;
   public static final int COUNTNext = 120;

   public static AimComponent.Entry3 compute(LivingEntity livingEntity, AimComponent.Mode arg, double d) {
      if (MC.player != null && MC.world != null && livingEntity != null) {
         Vec3d vec = GuiComponent11.computeVec3d(MC.player, 1.0F);
         Vec3d vec2 = GuiComponent11.computeVec3d(MC.player);
         AimComponent.Part part = new AimComponent.Part(livingEntity, d);
         AimComponent.Entry2 entry2 = null;
         entry2 = computeAlt(vec, vec2, part, arg, entry2);
         if (entry2 != null && entry2.flagAlt()) {
            return new AimComponent.Entry3(entry2.amountAltAlt(), entry2.getFloat(), entry2.countAlt(), entry2.valueAlt());
         }

         for (AimComponent.Mode mode : AimComponent.Mode.values()) {
            if (mode != arg) {
               entry2 = computeAlt(vec, vec2, part, mode, entry2);
               if (entry2 != null && entry2.flagAlt()) {
                  return new AimComponent.Entry3(entry2.amountAltAlt(), entry2.getFloat(), entry2.countAlt(), entry2.valueAlt());
               }
            }
         }

         entry2 = computeNext(vec, vec2, part, arg, entry2);
         if (entry2 != null && !entry2.flagAlt() && entry2.valueAlt() <= 2.0) {
            AimComponent.Entry2 entry22 = compute(vec, vec2, part, arg, entry2);
            if (matches(entry22, entry2)) {
               entry2 = entry22;
            }
         }

         return !matches(entry2) ? null : new AimComponent.Entry3(entry2.amountAltAlt(), entry2.getFloat(), entry2.countAlt(), entry2.valueAlt());
      } else {
         return null;
      }
   }

   public static AimComponent.Entry2 computeAlt(Vec3d vec3d, Vec3d vec3d2, AimComponent.Part arg, AimComponent.Mode arg2, AimComponent.Entry2 arg3) {
      AimComponent.Entry2 entry2 = arg3;
      double dVal = computeDouble(vec3d, vec3d2, arg, arg2, 1.0);

      for (int num = 1; num < 120; num++) {
         double dVal2 = computeDouble(vec3d, vec3d2, arg, arg2, num + 1);
         if (dVal * dVal2 <= 0.0) {
            double dVal3 = num;
            double dVal4 = num + 1;
            double dVal5 = (dVal3 + dVal4) * 0.5;

            for (int num2 = 0; num2 < 16; num2++) {
               dVal5 = (dVal3 + dVal4) * 0.5;
               double dVal6 = computeDouble(vec3d, vec3d2, arg, arg2, dVal5);
               if (dVal * dVal6 <= 0.0) {
                  dVal4 = dVal5;
               } else {
                  dVal3 = dVal5;
               }
            }

            Vec3d vec = computeVec3d(vec3d, vec3d2, arg, arg2, dVal5);
            double dVal7 = vec.length();
            if (dVal7 > 1.0E-6) {
               float fVal = -((float)Math.toDegrees(Math.asin(Math.clamp(vec.y / dVal7, -1.0, 1.0))));
               float fVal2 = (float)Math.toDegrees(Math.atan2(vec.z, vec.x)) - 90.0F;
               fVal2 = MathHelper.wrapDegrees(fVal2);
               AimComponent.Entry2 entry22 = compute(vec3d, vec3d2, fVal2, fVal, arg, arg2);
               if (matches(entry22, entry2)) {
                  entry2 = entry22;
               }

               AimComponent.Entry2 entry23 = compute(vec3d, vec3d2, fVal2, fVal, arg, arg2, entry2);
               if (matches(entry23, entry2)) {
                  entry2 = entry23;
               }
            }
         }

         dVal = dVal2;
      }

      return entry2;
   }

   public static AimComponent.Entry2 computeNext(Vec3d vec3d, Vec3d vec3d2, AimComponent.Part arg, AimComponent.Mode arg2, AimComponent.Entry2 arg3) {
      AimComponent.Entry2 entry2 = arg3;
      int[] numArr = new int[]{4, 8, 12, 16, 20, 26, 34, 44, 56, 70, 85, 100};

      for (int num : numArr) {
         Vec3d vec = arg.computeVec3d(arg2, num);
         double dVal = computeDouble(num);
         double dVal2 = (vec.x - vec3d.x) / dVal - vec3d2.x;
         double dVal3 = (vec.z - vec3d.z) / dVal - vec3d2.z;
         float fVal = (float)Math.toDegrees(Math.atan2(dVal3, dVal2)) - 90.0F;
         fVal = MathHelper.wrapDegrees(fVal);

         for (float fVal2 = -85.0F; fVal2 <= 85.0F; fVal2 += 2.0F) {
            AimComponent.Entry2 entry22 = compute(vec3d, vec3d2, fVal, fVal2, arg, arg2);
            if (matches(entry22, entry2)) {
               entry2 = entry22;
               AimComponent.Entry2 entry23 = compute(vec3d, vec3d2, fVal, fVal2, arg, arg2, entry2);
               if (matches(entry23, entry2)) {
                  entry2 = entry23;
               }
            }
         }
      }

      return entry2;
   }

   public static AimComponent.Entry2 compute(
      Vec3d vec3d, Vec3d vec3d2, float f, float g, AimComponent.Part arg, AimComponent.Mode arg2, AimComponent.Entry2 arg3
   ) {
      AimComponent.Entry2 entry2 = arg3;

      for (float fVal = -1.2F; fVal <= 1.2F; fVal += 0.1F) {
         float fVal2 = Math.clamp(g + fVal, -89.0F, 89.0F);
         AimComponent.Entry2 entry22 = compute(vec3d, vec3d2, f, fVal2, arg, arg2);
         if (matches(entry22, entry2)) {
            entry2 = entry22;
         }
      }

      return entry2;
   }

   public static AimComponent.Entry2 compute(Vec3d vec3d, Vec3d vec3d2, AimComponent.Part arg, AimComponent.Mode arg2, AimComponent.Entry2 arg3) {
      AimComponent.Entry2 entry2 = arg3;

      for (float fVal = -1.5F; fVal <= 1.5F; fVal += 0.3F) {
         float fVal2 = MathHelper.wrapDegrees(arg3.amountAltAlt() + fVal);

         for (float fVal3 = -1.5F; fVal3 <= 1.5F; fVal3 += 0.15F) {
            float fVal4 = Math.clamp(arg3.getFloat() + fVal3, -89.0F, 89.0F);
            AimComponent.Entry2 entry22 = compute(vec3d, vec3d2, fVal2, fVal4, arg, arg2);
            if (matches(entry22, entry2)) {
               entry2 = entry22;
            }
         }
      }

      return entry2;
   }

   public static double computeDouble(double d) {
      return 99.0 * (1.0 - Math.pow(0.99, d));
   }

   public static double computeDoubleAlt(double d) {
      return 99.0 * (d - computeDouble(d));
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Vec3d vec3d2, AimComponent.Part arg, AimComponent.Mode arg2, double d) {
      Vec3d vec = arg.computeVec3d(arg2, d);
      double dVal = computeDouble(d);
      double dVal2 = computeDoubleAlt(d);
      double dVal3 = (vec.x - vec3d.x) / dVal - vec3d2.x;
      double dVal4 = (vec.z - vec3d.z) / dVal - vec3d2.z;
      double dVal5 = (vec.y - vec3d.y + 0.03 * dVal2) / dVal - vec3d2.y;
      return new Vec3d(dVal3, dVal5, dVal4);
   }

   public static double computeDouble(Vec3d vec3d, Vec3d vec3d2, AimComponent.Part arg, AimComponent.Mode arg2, double d) {
      Vec3d vec = computeVec3d(vec3d, vec3d2, arg, arg2, d);
      return vec.length() - 1.5;
   }

   public static boolean matches(AimComponent.Entry2 arg) {
      return arg != null && (arg.flag || arg.value <= 2.0);
   }

   public static boolean matches(AimComponent.Entry2 arg, AimComponent.Entry2 arg2) {
      if (arg == null) {
         return false;
      }

      if (arg2 == null) {
         return true;
      }

      if (arg.flag != arg2.flag) {
         return arg.flag;
      }

      if (arg.flag) {
         return arg.count != arg2.count ? arg.count < arg2.count : arg.value < arg2.value;
      }

      boolean flag2 = arg.value <= 2.0;
      boolean flag3 = arg2.value <= 2.0;
      if (flag2 != flag3) {
         return flag2;
      }

      double dVal = arg.value * 10.0 + arg.count;
      double dVal2 = arg2.value * 10.0 + arg2.count;
      return dVal < dVal2;
   }

   public static Vec3d computeVec3d(LivingEntity livingEntity, AimComponent.Mode arg, int i, double d) {
      return i <= 0 ? computeVec3d(livingEntity, arg) : new AimComponent.Part(livingEntity, d).computeVec3d(arg, i);
   }

   public static AimComponent.Entry2 compute(Vec3d vec3d, Vec3d vec3d2, float f, float g, AimComponent.Part arg, AimComponent.Mode arg2) {
      if (MC.world == null) {
         return null;
      }

      Vec3d vec = Vec3d.fromPolar(g, f);
      Vec3d vec2 = vec.multiply(1.5).add(vec3d2);
      Vec3d vec3 = vec3d;
      double dVal = Double.MAX_VALUE;
      int num = 0;

      for (int num2 = 1; num2 <= 120; num2++) {
         boolean flag2 = !MC.world.getFluidState(BlockPos.ofFloored(vec3)).isEmpty();
         vec2 = vec2.subtract(0.0, 0.03, 0.0).multiply(flag2 ? 0.8 : 0.99);
         Vec3d vec4 = vec3.add(vec2);
         BlockHitResult blockHitResult = MC.world.raycast(new RaycastContext(vec3, vec4, ShapeType.COLLIDER, FluidHandling.NONE, MC.player));
         Box box = arg.computeBox(num2);
         float fVal = Math.max(0.0F, Math.min(0.3F, (num2 - 2) / 20.0F));
         Box box2 = box.expand(fVal);
         boolean flag3 = box2.contains(vec3);
         Optional opt = flag3 ? Optional.of(vec3) : box2.raycast(vec3, vec4);
         if (opt.isPresent()) {
            Vec3d vec5 = (Vec3d)opt.get();
            if (blockHitResult.getType() == Type.MISS || vec3.squaredDistanceTo(vec5) <= vec3.squaredDistanceTo(blockHitResult.getPos())) {
               Vec3d vec6 = arg.computeVec3d(arg2, num2);
               double dVal2 = vec5.distanceTo(vec6);
               return new AimComponent.Entry2(f, g, num2, dVal2, true);
            }
         }

         if (blockHitResult.getType() != Type.MISS) {
            Vec3d vec7 = arg.computeVec3d(arg2, num2);
            double dVal3 = blockHitResult.getPos().distanceTo(vec7);
            return new AimComponent.Entry2(f, g, num2, dVal3, false);
         }

         Vec3d vec8 = arg.computeVec3d(arg2, num2);
         double dVal4 = vec4.distanceTo(vec8);
         if (dVal4 < dVal) {
            dVal = dVal4;
            num = num2;
         }

         vec3 = vec4;
      }

      return dVal <= 2.0 ? new AimComponent.Entry2(f, g, num, dVal, false) : null;
   }

   public static Vec3d computeVec3d(LivingEntity livingEntity, AimComponent.Mode arg) {
      double dVal = computeDouble(livingEntity, arg);
      return new Vec3d(livingEntity.getX(), livingEntity.getY() + dVal, livingEntity.getZ());
   }

   public static double computeDouble(LivingEntity livingEntity, AimComponent.Mode arg) {
      return switch (arg) {
         case REF -> livingEntity.getStandingEyeHeight();
         case REFAlt -> livingEntity.getHeight() * 0.5;
         case REFNext -> Math.max(0.1, livingEntity.getHeight() * 0.1);
      };
   }

   public record Entry(Vec3d vec3d, boolean flag) {

      public Vec3d vec3dAlt() {
         return this.vec3d;
      }

      public boolean flagAlt() {
         return this.flag;
      }
   }

   public record Entry2(float amount, float amountAlt, int count, double value, boolean flag) {

      public float amountAltAlt() {
         return this.amount;
      }

      public float getFloat() {
         return this.amountAlt;
      }

      public int countAlt() {
         return this.count;
      }

      public double valueAlt() {
         return this.value;
      }

      public boolean flagAlt() {
         return this.flag;
      }
   }

   public record Entry3(float amount, float amountAlt, int count, double value) {

      public float amountAltAlt() {
         return this.amount;
      }

      public float getFloat() {
         return this.amountAlt;
      }

      public int countAlt() {
         return this.count;
      }

      public double valueAlt() {
         return this.value;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra;

      public static AimComponent.Mode2 compute(LivingEntity livingEntity) {
         if (livingEntity.hasStatusEffect(StatusEffects.LEVITATION) || livingEntity.hasNoGravity()) {
            return REFExtra;
         } else if (livingEntity.isGliding()) {
            return REFSub;
         } else if (livingEntity.isClimbing()) {
            return REFMain;
         } else if (livingEntity.isInLava()) {
            return REFNext;
         } else {
            return livingEntity.isTouchingWater() ? REFAlt : REF;
         }
      }
   }

   public static final class Part {
      public final Vec3d[] vec3dArray;
      public final Box[] boxArray;
      public final double value;
      public final double valueAlt;

      public Part(LivingEntity livingEntity, double d) {
         this.value = livingEntity.getHeight();
         this.valueAlt = livingEntity.getStandingEyeHeight();
         this.vec3dArray = new Vec3d[121];
         this.boxArray = new Box[121];
         Vec3d vec = livingEntity.getEntityPos();
         Box box = livingEntity.getBoundingBox();
         this.vec3dArray[0] = vec;
         this.boxArray[0] = box;
         AimComponent.Mode2 mode2 = AimComponent.Mode2.compute(livingEntity);
         AimComponent.Entry mapEntry = AimComponent.Part2.compute(livingEntity);
         Vec3d vec2 = mapEntry.vec3dAlt().multiply(d);
         double dVal = livingEntity.getFinalGravity();
         if (livingEntity.hasStatusEffect(StatusEffects.SLOW_FALLING)) {
            dVal = Math.min(dVal, 0.01);
         }

         double dVal2 = vec.x;
         double dVal3 = vec.y;
         double dVal4 = vec.z;
         double dVal5 = vec2.x;
         double dVal6 = vec2.y;
         double dVal7 = vec2.z;
         boolean flag2 = mode2 == AimComponent.Mode2.REF && livingEntity.isOnGround() && dVal6 <= 0.0;
         double dVal8 = flag2 ? dVal3 : computeDouble(livingEntity, vec.x, vec.y, vec.z);
         int num = -1;

         for (int num2 = 1; num2 <= 120; num2++) {
            switch (mode2) {
               case REF:
                  if (flag2) {
                     dVal6 = 0.0;
                  } else {
                     dVal6 = (dVal6 - dVal) * 0.98;
                     dVal5 *= 0.91;
                     dVal7 *= 0.91;
                  }
                  break;
               case REFAlt:
                  dVal6 = (dVal6 - 0.02) * 0.8;
                  dVal5 *= 0.8;
                  dVal7 *= 0.8;
                  break;
               case REFNext:
                  dVal6 = (dVal6 - 0.02) * 0.5;
                  dVal5 *= 0.5;
                  dVal7 *= 0.5;
                  break;
               case REFMain:
                  dVal6 = dVal6 >= 0.0 ? 0.2 : -0.15;
                  dVal5 *= 0.8;
                  dVal7 *= 0.8;
                  break;
               case REFSub:
                  dVal5 *= 0.99;
                  dVal6 *= 0.99;
                  dVal7 *= 0.99;
                  break;
               case REFExtra:
                  dVal6 = 0.05;
                  dVal5 *= 0.91;
                  dVal7 *= 0.91;
            }

            dVal2 += dVal5;
            dVal4 += dVal7;
            if (mode2 != AimComponent.Mode2.REF) {
               dVal3 += dVal6;
            } else if (flag2) {
               if (Math.abs(dVal5) > 1.0E-4 || Math.abs(dVal7) > 1.0E-4) {
                  double dVal9 = computeDouble(livingEntity, dVal2, dVal3 + 0.6, dVal4);
                  if (dVal9 != Double.NEGATIVE_INFINITY) {
                     double dVal10 = dVal9 - dVal3;
                     if (dVal10 <= 1.25 && dVal10 >= -1.25) {
                        dVal3 = dVal9;
                        dVal8 = dVal9;
                     } else if (dVal10 < -1.25) {
                        flag2 = false;
                        dVal8 = dVal9;
                        dVal6 = 0.0;
                     }
                  }
               }
            } else {
               dVal3 += dVal6;
               double dVal11 = computeDouble(livingEntity, dVal2, dVal3, dVal4);
               if (dVal11 != Double.NEGATIVE_INFINITY) {
                  dVal8 = dVal11;
               }

               if (dVal3 <= dVal8) {
                  dVal3 = dVal8;
                  dVal6 = 0.0;
                  flag2 = true;
                  num = 0;
               }
            }

            if (mode2 == AimComponent.Mode2.REF && flag2) {
               boolean flag3 = num < 0 ? mapEntry.flagAlt() : num < 3;
               if (flag3) {
                  dVal5 *= 0.546;
                  dVal7 *= 0.546;
               }

               if (num >= 0) {
                  num++;
               }
            }

            this.vec3dArray[num2] = new Vec3d(dVal2, dVal3, dVal4);
            this.boxArray[num2] = box.offset(dVal2 - vec.x, dVal3 - vec.y, dVal4 - vec.z);
         }
      }

      public Vec3d computeVec3d(AimComponent.Mode arg, int i) {
         int num3 = Math.clamp(i, 0, 120);
         Vec3d vec = this.vec3dArray[num3];

         double box = switch (arg) {
            case REF -> this.valueAlt;
            case REFAlt -> this.value * 0.5;
            case REFNext -> Math.max(0.1, this.value * 0.1);
         };
         return new Vec3d(vec.x, vec.y + box, vec.z);
      }

      public Vec3d computeVec3d(AimComponent.Mode arg, double d) {
         double vec = Math.clamp(d, 0.0, 120.0);
         int mode2 = (int)Math.floor(vec);
         int mapEntry = Math.min(mode2 + 1, 120);
         double vec2 = vec - mode2;
         Vec3d vec3 = this.vec3dArray[mode2];
         Vec3d dVal2 = this.vec3dArray[mapEntry];
         double dVal12 = MathHelper.lerp(vec2, vec3.x, dVal2.x);
         double dVal13 = MathHelper.lerp(vec2, vec3.y, dVal2.y);
         double dVal14 = MathHelper.lerp(vec2, vec3.z, dVal2.z);

         double dVal15 = switch (arg) {
            case REF -> this.valueAlt;
            case REFAlt -> this.value * 0.5;
            case REFNext -> Math.max(0.1, this.value * 0.1);
         };
         return new Vec3d(dVal12, dVal13 + dVal15, dVal14);
      }

      public Box computeBox(int i) {
         int num4 = Math.clamp(i, 0, 120);
         return this.boxArray[num4];
      }

      public static double computeDouble(LivingEntity livingEntity, double d, double e, double f) {
         if (AimComponent.MC.world == null) {
            return Double.NEGATIVE_INFINITY;
         }

         Vec3d mapEntry = new Vec3d(d, e + 0.5, f);
         double vec2 = Math.max(AimComponent.MC.world.getBottomY(), e - 48.0);
         Vec3d vec3 = new Vec3d(d, vec2, f);
         BlockHitResult dVal2 = AimComponent.MC.world.raycast(new RaycastContext(mapEntry, vec3, ShapeType.COLLIDER, FluidHandling.NONE, livingEntity));
         return dVal2.getType() == Type.MISS ? Double.NEGATIVE_INFINITY : dVal2.getPos().y;
      }
   }

   public static final class Part2 {
      public static final int COUNT = 4;
      public static final double VALUE = 0.004;
      public static final Map<Entity, AimComponent.Part2> MAP = new WeakHashMap<>();
      public final Vec3d[] vec3dArray = new Vec3d[4];
      public int count = 3;
      public int countAlt = Integer.MIN_VALUE;
      public boolean flag;

      public static AimComponent.Entry compute(LivingEntity livingEntity) {
         AimComponent.Part2 part2 = MAP.computeIfAbsent(livingEntity, entity -> new AimComponent.Part2());
         int num = AimComponent.MC.player == null ? 0 : AimComponent.MC.player.age;
         if (num != part2.countAlt) {
            part2.countAlt = num;
            part2.apply(livingEntity);
         }

         return part2.get();
      }

      public void apply(LivingEntity livingEntity) {
         Vec3d num = livingEntity.getEntityPos();
         if (this.flag) {
            this.count = (this.count + 1) % 4;
            this.vec3dArray[this.count] = num;
         } else {
            Vec3d vec = livingEntity.getVelocity();
            if (vec.lengthSquared() > 1.44) {
               vec = Vec3d.ZERO;
            }

            for (int num2 = 0; num2 < 4; num2++) {
               this.vec3dArray[3 - num2] = num.subtract(vec.multiply(num2));
            }

            this.count = 3;
            this.flag = true;
         }
      }

      public Vec3d computeVec3d(int i) {
         return this.vec3dArray[Math.floorMod(this.count - i, 4)];
      }

      public AimComponent.Entry get() {
         Vec3d part2 = this.computeVec3d(0).subtract(this.computeVec3d(3)).multiply(0.3333333333333333);
         Vec3d num = this.computeVec3d(0).subtract(this.computeVec3d(2)).multiply(0.5);
         return new AimComponent.Entry(part2, part2.length() < num.length() - 0.004);
      }
   }
}
