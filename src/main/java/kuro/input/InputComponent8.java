package kuro.input;

import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent29;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class InputComponent8 {
   public static final MinecraftClient Ln = MinecraftClient.getInstance();
   public static float[] Lo = new float[]{0.0F, 0.0F};
   public static float[] Lp = new float[]{0.0F, 0.0F};
   public static double Lq = 0.0;
   public static double Lr = 0.0;
   public static double Ls = 0.0;
   public static double Lt = 0.0;
   public static float Lu = 0.0F;
   public static float Lv = 0.0F;
   public static long Lw = 0L;
   public static boolean Lx = false;
   public static LivingEntity livingEntity = null;
   public static RegistryComponent4 Ly = null;
   public static InputComponent8.Mode2 Lz = InputComponent8.Mode2.LQ;
   public static LivingEntity LA = null;
   public static Vec3d LB = null;

   public static float getFloatAlt() {
      long longVal = System.nanoTime();
      float fVal;
      if (Lw == 0L) {
         fVal = 0.016666668F;
      } else {
         fVal = (float)(longVal - Lw) / 1.0E9F;
      }

      Lw = longVal;
      return Math.min(fVal, 0.1F);
   }

   public static void updateMain() {
      if (Ln.player != null) {
         Lo[0] = Ln.player.getYaw();
         Lo[1] = Ln.player.getPitch();
         Lp[0] = Ln.player.getYaw();
         Lp[1] = Ln.player.getPitch();
         InputComponent12.apply(Ln.player.getYaw(), Ln.player.getPitch());
      } else {
         Lo = new float[]{0.0F, 0.0F};
         Lp = new float[]{0.0F, 0.0F};
         InputComponent12.update();
      }

      Lq = 0.0;
      Lr = 0.0;
      Ls = 0.0;
      Lt = 0.0;
      Lu = 0.0F;
      Lv = 0.0F;
      Lw = 0L;
      Lx = false;
      livingEntity = null;
      Ly = null;
      Lz = InputComponent8.Mode2.LQ;
      updateNext();
   }

   public static void update() {
      if (Ln.player != null) {
         Lo[0] = Ln.player.getYaw();
         Lo[1] = Ln.player.getPitch();
         Lp[0] = Ln.player.getYaw();
         Lp[1] = Ln.player.getPitch();
         Lu = 0.0F;
         Lv = 0.0F;
         InputComponent12.applyAlt(Ln.player.getYaw(), Ln.player.getPitch());
      }
   }

   public static void updateAlt() {
      if (Ln.player != null) {
         InputComponent12.apply(Ln.player.getYaw(), Ln.player.getPitch());
         Lp[0] = Ln.player.getYaw();
         Lp[1] = Ln.player.getPitch();
      } else {
         InputComponent12.update();
      }

      Lw = 0L;
      Lx = false;
      livingEntity = null;
      Ly = null;
      Lz = InputComponent8.Mode2.LQ;
      updateNext();
   }

   public static boolean checkAlt() {
      return Lx;
   }

   public static LivingEntity getLivingEntity() {
      return livingEntity;
   }

   public static float[] get() {
      return (float[])Lo.clone();
   }

   public static boolean matches(LivingEntity livingEntity, float f, float g, boolean bl, InputComponent8.Mode3 arg, InputComponent8.Mode arg2, float h) {
      return matches(livingEntity, f, g, bl, arg, arg2, h, false, false, null, InputComponent8.Mode2.LO);
   }

   public static boolean matches(
      LivingEntity livingEntity,
      float f,
      float g,
      boolean bl,
      InputComponent8.Mode3 arg,
      InputComponent8.Mode arg2,
      float h,
      boolean bl2,
      RegistryComponent4 arg3,
      InputComponent8.Mode2 arg4
   ) {
      return matches(livingEntity, f, g, bl, arg, arg2, h, bl2, false, arg3, arg4);
   }

   public static boolean matches(
      LivingEntity livingEntity,
      float f,
      float g,
      boolean bl,
      InputComponent8.Mode3 arg,
      InputComponent8.Mode arg2,
      float h,
      boolean bl2,
      boolean bl3,
      RegistryComponent4 arg3,
      InputComponent8.Mode2 arg4
   ) {
      if (livingEntity == null || Ln.player == null || Ln.world == null) {
         return false;
      }

      if (arg3 != null && !matchesAlt(arg3, arg4)) {
         return false;
      }

      float fVal = Ln.getRenderTickCounter().getTickProgress(false);
      float fVal2 = h * 0.01F;
      Optional opt = computeOptional(livingEntity, fVal2, arg2, bl2, bl3, fVal);
      if (opt.isEmpty()) {
         return false;
      }

      if (InputComponent8.livingEntity != livingEntity) {
         InputComponent8.livingEntity = livingEntity;
         Lq = 0.0;
         Lr = 0.0;
         Ls = 0.0;
         Lt = 0.0;
         if (!Lx) {
            update();
         }
      } else if (!Lx) {
         update();
      }

      Lx = true;
      float[] fValArr = compute(Ln.player.getCameraPosVec(fVal), (Vec3d)opt.get());
      float[] fValArr2 = bl ? Lo : new float[]{Ln.player.getYaw(), Ln.player.getPitch()};
      fValArr = computeAlt(fValArr2, fValArr);
      Lo = compute(Lo, compute(Lo, fValArr, f, g, bl, arg));
      apply(Lo, bl);
      return true;
   }

   public static boolean matches(Vec3d vec3d, float f, float g, boolean bl, InputComponent8.Mode3 arg) {
      return matches(vec3d, f, g, bl, arg, null, InputComponent8.Mode2.LO);
   }

   public static boolean matches(Vec3d vec3d, float f, float g, boolean bl, InputComponent8.Mode3 arg, RegistryComponent4 arg2, InputComponent8.Mode2 arg3) {
      if (vec3d == null || Ln.player == null) {
         return false;
      }

      if (arg2 != null && !matchesAlt(arg2, arg3)) {
         return false;
      }

      livingEntity = null;
      Lq = 0.0;
      Lr = 0.0;
      Ls = 0.0;
      Lt = 0.0;
      if (!Lx) {
         update();
      }

      Lx = true;
      float fVal = Ln.getRenderTickCounter().getTickProgress(false);
      float[] fValArr = compute(Ln.player.getCameraPosVec(fVal), vec3d);
      float[] fValArr2 = bl ? Lo : new float[]{Ln.player.getYaw(), Ln.player.getPitch()};
      fValArr = computeAlt(fValArr2, fValArr);
      Lo = compute(Lo, compute(Lo, fValArr, f, g, bl, arg));
      apply(Lo, bl);
      return true;
   }

   public static boolean matches(boolean bl) {
      return matches(bl, 150.0F, 150.0F, InputComponent8.Mode3.LC);
   }

   public static boolean matches(boolean bl, float f, float g, InputComponent8.Mode3 arg) {
      return matches(bl, f, g, arg, true);
   }

   public static boolean matches(boolean bl, float f, float g, InputComponent8.Mode3 arg, boolean bl2) {
      if (Ln.player == null) {
         Lx = false;
         livingEntity = null;
         Ly = null;
         Lz = InputComponent8.Mode2.LQ;
         return false;
      }

      if (!Lx) {
         InputComponent12.apply(Ln.player.getYaw(), Ln.player.getPitch());
         Lp[0] = Ln.player.getYaw();
         Lp[1] = Ln.player.getPitch();
         livingEntity = null;
         Ly = null;
         Lz = InputComponent8.Mode2.LQ;
         return false;
      }

      float[] fValArr = new float[]{Ln.player.getYaw(), Ln.player.getPitch()};
      if (arg == InputComponent8.Mode3.LD) {
         InputComponent12.apply(Ln.player.getYaw(), Ln.player.getPitch());
         Lp[0] = Ln.player.getYaw();
         Lp[1] = Ln.player.getPitch();
         Lo[0] = Ln.player.getYaw();
         Lo[1] = Ln.player.getPitch();
         Lx = false;
         livingEntity = null;
         Ly = null;
         Lz = InputComponent8.Mode2.LQ;
         return false;
      }

      float fVal = getFloatAlt();
      float fVal2 = bl2 ? (bl ? 2.5F : 0.5F) : 1.0F;
      Lo[0] = computeFloat(Lo[0], fValArr[0], fVal, f * fVal2);
      Lo[1] = computeFloat(Lo[1], fValArr[1], fVal, g * fVal2);
      float fVal3 = Math.abs(MathHelper.wrapDegrees(Lo[0] - fValArr[0]));
      float fVal4 = Math.abs(Lo[1] - fValArr[1]);
      if (fVal3 < 1.0F && fVal4 < 1.0F) {
         InputComponent12.apply(Ln.player.getYaw(), Ln.player.getPitch());
         Lp[0] = Ln.player.getYaw();
         Lp[1] = Ln.player.getPitch();
         Lx = false;
         livingEntity = null;
         Ly = null;
         Lz = InputComponent8.Mode2.LQ;
         return false;
      }

      if (bl) {
         apply(Lo);
      }

      return true;
   }

   public static void apply(RegistryComponent4 arg, InputComponent8.Mode2 arg2, InputComponent8.Mode3 arg3, float f, float g, Runnable runnable) {
      if (Ln.player == null || Ln.world == null) {
         runnable.run();
      } else if (!InputComponent12.check()) {
         runnable.run();
      } else {
         boolean flag2 = arg == null || matchesAlt(arg, arg2);
         if (!flag2) {
            runnable.run();
         } else {
            if (!Lx) {
               update();
            }

            Lx = true;
            livingEntity = null;
            float[] fValArr = new float[]{Ln.player.getYaw(), Ln.player.getPitch()};
            if (arg3 == InputComponent8.Mode3.LD) {
               Lo[0] = fValArr[0];
               Lo[1] = fValArr[1];
               apply(Lo);
               runnable.run();
            } else {
               float fVal = 1.0F / Math.max(1.0F, Ln.getCurrentFps());

               float fVal2;
               float fVal3;
               do {
                  Lo[0] = computeFloat(Lo[0], fValArr[0], fVal, f);
                  Lo[1] = computeFloat(Lo[1], fValArr[1], fVal, g);
                  apply(Lo);
                  fVal2 = Math.abs(MathHelper.wrapDegrees(Lo[0] - fValArr[0]));
                  fVal3 = Math.abs(Lo[1] - fValArr[1]);
               } while (!(fVal2 < 1.0F) || !(fVal3 < 1.0F));

               runnable.run();
            }

            apply(arg);
            if (Ly == null && Ln.player != null) {
               InputComponent12.apply(Ln.player.getYaw(), Ln.player.getPitch());
               Lp[0] = Ln.player.getYaw();
               Lp[1] = Ln.player.getPitch();
            }
         }
      }
   }

   public static void apply(float[] fs) {
      float fVal = Math.abs(MathHelper.wrapDegrees(fs[0] - Lp[0]));
      float fVal2 = Math.clamp(fs[1], -90.0F, 90.0F);
      float fVal3 = Math.abs(fVal2 - Lp[1]);
      if (!(fVal <= 0.01F) || !(fVal3 <= 0.01F)) {
         float fVal4 = Lp[0] + MathHelper.wrapDegrees(fs[0] - Lp[0]);
         float fVal5 = Math.clamp(fVal2, -90.0F, 90.0F);
         InputComponent12.applyNext(fVal4, fVal5);
         InputComponent12.apply(true);
         Lp[0] = fVal4;
         Lp[1] = fVal5;
      }
   }

   public static void apply(float f, float g) {
      if (Ln.player != null) {
         float fVal = InputComponent12.check() ? InputComponent12.getFloat() : Ln.player.getYaw();
         float fVal2 = InputComponent12.check() ? InputComponent12.getFloatAlt() : Ln.player.getPitch();
         Lo[0] = fVal;
         Lo[1] = fVal2;
         Lp[0] = fVal;
         Lp[1] = fVal2;
         float[] fValArr = computeAlt(new float[]{fVal, fVal2}, new float[]{f, g});
         apply(fValArr);
         Lo[0] = fValArr[0];
         Lo[1] = fValArr[1];
      }
   }

   public static void applyAlt(float[] fs) {
      if (Ln.player != null) {
         InputComponent.applyAlt(Ln.player, fs[0], fs[1]);
         InputComponent12.update();
      }
   }

   public static void apply(float[] fs, boolean bl) {
      if (bl) {
         apply(fs);
      } else {
         applyAlt(fs);
      }
   }

   public static float[] compute(Vec3d vec3d, Vec3d vec3d2) {
      Vec3d vec = vec3d2.subtract(vec3d);
      double dVal = Math.hypot(vec.x, vec.z);
      float fVal = MathHelper.wrapDegrees((float)Math.toDegrees(Math.atan2(vec.z, vec.x)) - 90.0F);
      float fVal2 = MathHelper.wrapDegrees((float)(-Math.toDegrees(Math.atan2(vec.y, dVal))));
      return new float[]{fVal, fVal2};
   }

   public static Vec3d computeVec3d(LivingEntity livingEntity, int i, InputComponent8.Mode arg) {
      if (livingEntity != null && i > 0) {
         Vec3d vec = computeVec3d(livingEntity, arg, 1.0F).subtract(livingEntity.getEntityPos());
         return livingEntity.getEntityPos().add(GuiComponent29.computeVec3d(livingEntity).multiply(i)).add(vec);
      } else {
         return computeVec3d(livingEntity, arg, 1.0F);
      }
   }

   public static Box computeBox(Entity entity, float f) {
      Vec3d vec = entity.getLerpedPos(f);
      return entity.getDimensions(entity.getPose()).getBoxAt(vec);
   }

   public static Vec3d computeVec3d(Box box, float f) {
      if (Ln.player == null) {
         return box.getCenter();
      }

      Vec3d vec = Ln.player.getCameraPosVec(f);
      return computeVec3d(vec, box);
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Box box) {
      double dVal = Math.min(Math.max(vec3d.x, box.minX), box.maxX);
      double dVal2 = Math.min(Math.max(vec3d.y, box.minY), box.maxY);
      double dVal3 = Math.min(Math.max(vec3d.z, box.minZ), box.maxZ);
      return new Vec3d(dVal, dVal2, dVal3);
   }

   public static Vec3d computeVec3d(Box box, Vec3d vec3d, Vec3d vec3d2) {
      if (box != null && vec3d != null && vec3d2 != null) {
         Vec3d vec = box.getCenter().subtract(vec3d);
         double dVal = Math.max(0.0, vec.dotProduct(vec3d2));
         Vec3d vec2 = vec3d.add(vec3d2.multiply(dVal));
         double dVal2 = Math.min(Math.max(vec2.x, box.minX), box.maxX);
         double dVal3 = Math.min(Math.max(vec2.y, box.minY), box.maxY);
         double dVal4 = Math.min(Math.max(vec2.z, box.minZ), box.maxZ);
         double dVal5 = box.minY + 0.51;
         if (dVal3 < dVal5) {
            dVal3 = dVal5;
         }

         return new Vec3d(dVal2, dVal3, dVal4);
      } else {
         return box != null ? box.getCenter() : Vec3d.ZERO;
      }
   }

   public static Vec3d computeVec3d(Box box) {
      double dVal = box.minX + ThreadLocalRandom.current().nextDouble() * (box.maxX - box.minX);
      double dVal2 = box.minY + ThreadLocalRandom.current().nextDouble() * (box.maxY - box.minY);
      double dVal3 = box.minZ + ThreadLocalRandom.current().nextDouble() * (box.maxZ - box.minZ);
      return new Vec3d(dVal, dVal2, dVal3);
   }

   public static Vec3d computeVec3d(LivingEntity livingEntity, InputComponent8.Mode arg, float f) {
      if (livingEntity == null) {
         return Vec3d.ZERO;
      }

      Box box2 = computeBox(livingEntity, f);
      Vec3d vec = box2.getCenter();

      return switch (arg) {
         case LG -> new Vec3d(vec.x, box2.maxY - 0.1F, vec.z);
         case LH -> computeVec3d(box2, f);
         case LI -> computeVec3d(box2);
         case LJ -> vec;
         case LK -> new Vec3d(vec.x, box2.minY + 0.1, vec.z);
      };
   }

   public static Optional<Vec3d> computeOptional(LivingEntity livingEntity, float f, InputComponent8.Mode arg, boolean bl, boolean bl2, float g) {
      if (livingEntity != null && Ln.player != null && Ln.world != null) {
         Box box2 = computeBox(livingEntity, g);
         Vec3d vec = box2.getCenter();
         Vec3d vec2 = computeVec3d(livingEntity, arg, g);
         if (bl) {
            vec2 = computeVec3d(vec2, box2, arg);
         }

         Vec3d vec3 = vec.lerp(vec2, f);
         if (matches(vec3, g)) {
            updateNext();
            return Optional.of(vec3);
         }

         if (LA == livingEntity && LB != null) {
            Vec3d vec4 = new Vec3d(box2.minX + LB.x, box2.minY + LB.y, box2.minZ + LB.z);
            if (matches(vec4, box2) && matches(vec4, g)) {
               return Optional.of(vec4);
            }
         }

         Vec3d vec5 = computeVec3d(box2, vec3, g);
         if (vec5 != null) {
            LA = livingEntity;
            LB = new Vec3d(vec5.x - box2.minX, vec5.y - box2.minY, vec5.z - box2.minZ);
            return Optional.of(vec5);
         } else {
            updateNext();
            return bl2 ? Optional.of(vec3) : Optional.empty();
         }
      } else {
         return Optional.empty();
      }
   }

   public static void updateNext() {
      LA = null;
      LB = null;
   }

   public static boolean matches(Vec3d vec3d, Box box) {
      return vec3d.x >= box.minX && vec3d.x <= box.maxX && vec3d.y >= box.minY && vec3d.y <= box.maxY && vec3d.z >= box.minZ && vec3d.z <= box.maxZ;
   }

   public static boolean matches(Vec3d vec3d, float f) {
      HitResult hitResult = computeHitResult(vec3d, f);
      return hitResult == null || hitResult.getType() == Type.MISS || hitResult.getPos().squaredDistanceTo(vec3d) < 1.0E-6;
   }

   public static Vec3d computeVec3d(Box box, Vec3d vec3d, float f) {
      if (Ln.player != null && Ln.world != null) {
         byte byteVal = 3;
         byte byteVal2 = 5;
         byte byteVal3 = 3;
         double dVal = box.maxX - box.minX;
         double dVal2 = box.maxY - box.minY;
         double dVal3 = box.maxZ - box.minZ;
         Vec3d vec = null;
         double dVal4 = Double.MAX_VALUE;

         for (int num = 0; num < 3; num++) {
            double dVal5 = box.minX + num / 2.0 * dVal;

            for (int num2 = 0; num2 < 5; num2++) {
               double dVal6 = box.minY + num2 / 4.0 * dVal2;

               for (int num3 = 0; num3 < 3; num3++) {
                  double dVal7 = box.minZ + num3 / 2.0 * dVal3;
                  Vec3d vec2 = new Vec3d(dVal5, dVal6, dVal7);
                  if (matches(vec2, f)) {
                     double dVal8 = vec2.squaredDistanceTo(vec3d);
                     if (dVal8 < dVal4) {
                        dVal4 = dVal8;
                        vec = vec2;
                     }
                  }
               }
            }
         }

         return vec;
      } else {
         return null;
      }
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Box box, InputComponent8.Mode arg) {
      Vec3d vec;
      if (arg == InputComponent8.Mode.LH) {
         double dVal = (box.maxX - box.minX) * 0.9;
         double dVal2 = (box.maxY - box.minY) * 0.9;
         double dVal3 = (box.maxZ - box.minZ) * 0.9;
         double dVal4 = vec3d.x + (ThreadLocalRandom.current().nextDouble() - 0.5) * dVal;
         double dVal5 = vec3d.y + (ThreadLocalRandom.current().nextDouble() - 0.5) * dVal2;
         double dVal6 = vec3d.z + (ThreadLocalRandom.current().nextDouble() - 0.5) * dVal3;
         dVal4 = Math.min(Math.max(dVal4, box.minX), box.maxX);
         dVal5 = Math.min(Math.max(dVal5, box.minY), box.maxY);
         dVal6 = Math.min(Math.max(dVal6, box.minZ), box.maxZ);
         vec = new Vec3d(dVal4, dVal5, dVal6);
      } else {
         vec = computeVec3d(box);
      }

      return vec3d.lerp(vec, 0.5);
   }

   public static HitResult computeHitResult(Vec3d vec3d, float f) {
      if (Ln.player != null && Ln.world != null) {
         Vec3d vec = Ln.player.getCameraPosVec(f);
         return Ln.world.raycast(new RaycastContext(vec, vec3d, ShapeType.OUTLINE, FluidHandling.NONE, Ln.player));
      } else {
         return null;
      }
   }

   public static float computeFloat(float f, float g, float h, float i) {
      float fVal = MathHelper.wrapDegrees(g - f);
      float fVal2 = i * h;
      return Math.abs(fVal) <= fVal2 ? f + fVal : f + Math.signum(fVal) * fVal2;
   }

   public static float computeFloatAlt(float f, float g, float h, float i) {
      float fVal = MathHelper.wrapDegrees(g - f);
      float fVal2 = 1.0F - (float)Math.exp(-Math.max(0.0F, i) * h * 0.01F);
      return f + fVal * fVal2;
   }

   public static float[] compute(float[] fs, float[] gs, float f, float g, boolean bl, InputComponent8.Mode3 arg) {
      if (Ln.player != null && Ln.world != null) {
         float fVal = bl ? fs[0] : Ln.player.getYaw();
         float fVal2 = bl ? fs[1] : Ln.player.getPitch();
         float fVal3 = getFloatAlt();
         float fVal4 = bl ? 2.5F : 0.5F;

         return switch (arg) {
            case LC -> new float[]{computeFloat(fVal, gs[0], fVal3, f * fVal4), computeFloat(fVal2, gs[1], fVal3, g * fVal4)};
            case LD -> new float[]{gs[0], gs[1]};
            case LE -> compute(new float[]{fVal, fVal2}, gs, f, g, fVal3, bl);
         };
      } else {
         return fs;
      }
   }

   public static float[] compute(float[] fs, float[] gs, float f, float g, float h, boolean bl) {
      double dVal = fs[0];
      double dVal2 = fs[1];
      double dVal3 = gs[0];
      double dVal4 = gs[1];
      boolean flag2 = f > 0.0F;
      boolean flag3 = g > 0.0F;
      double dVal5 = f * (bl ? 2.5 : 0.5);
      double dVal6 = g * (bl ? 2.5 : 0.5);
      double dVal7 = dVal5 * h;
      double dVal8 = dVal6 * h;
      double dVal9 = Math.max(dVal7, dVal8);
      double dVal10 = dVal9 * 0.6;
      double dVal11 = dVal9 * 0.2;
      double dVal12 = 8.0;
      double dVal13 = MathHelper.wrapDegrees(dVal3 - dVal);
      double dVal14 = dVal4 - dVal2;
      double dVal15 = Math.hypot(dVal13, dVal14);
      double dVal16 = Math.min(dVal11, dVal15);
      if (dVal15 >= dVal12) {
         Ls = flag2 ? Ls / Math.sqrt(3.0) + (ThreadLocalRandom.current().nextDouble() * 2.0 - 1.0) * dVal16 / Math.sqrt(5.0) : 0.0;
         Lt = flag3 ? Lt / Math.sqrt(3.0) + (ThreadLocalRandom.current().nextDouble() * 2.0 - 1.0) * dVal16 / Math.sqrt(5.0) : 0.0;
      } else {
         Ls = flag2 ? Ls / Math.sqrt(3.0) : 0.0;
         Lt = flag3 ? Lt / Math.sqrt(3.0) : 0.0;
      }

      double dVal17 = dVal7;
      double dVal18 = dVal8;
      if (dVal15 < dVal12) {
         dVal17 /= Math.sqrt(5.0);
         dVal18 /= Math.sqrt(5.0);
      }

      double dVal19 = Math.min(dVal10, dVal15);
      if (flag2) {
         Lq = Lq + (Ls + (dVal15 == 0.0 ? 0.0 : dVal19 * dVal13 / dVal15));
      } else {
         Lq = 0.0;
      }

      if (flag3) {
         Lr = Lr + (Lt + (dVal15 == 0.0 ? 0.0 : dVal19 * dVal14 / dVal15));
      } else {
         Lr = 0.0;
      }

      if (dVal15 < 0.5) {
         Lq *= 0.7;
         Lr *= 0.7;
      }

      if (dVal15 < 0.1) {
         Lq = 0.0;
         Lr = 0.0;
      }

      if (flag2 && dVal17 > 0.0) {
         double dVal20 = dVal17 * (0.5 + ThreadLocalRandom.current().nextDouble() * 0.5);
         Lq = Math.clamp(Lq, -dVal20, dVal20);
      }

      if (flag3 && dVal18 > 0.0) {
         double dVal21 = dVal18 * (0.5 + ThreadLocalRandom.current().nextDouble() * 0.5);
         Lr = Math.clamp(Lr, -dVal21, dVal21);
      }

      return new float[]{(float)(dVal + Lq), (float)(dVal2 + Lr)};
   }

   public static float[] compute(float[] fs, float[] gs) {
      float fVal = MathHelper.wrapDegrees(gs[0] - fs[0]);
      float fVal2 = MathHelper.wrapDegrees(gs[1] - fs[1]);
      float[] fValArr = new float[]{fs[0] + fVal, fs[1] + fVal2};
      return computeNext(fValArr, fs);
   }

   public static float[] computeNext(float[] fs, float[] gs) {
      if (Ln.options != null && Ln.options.getMouseSensitivity() != null) {
         float fVal = (float)((Double)Ln.options.getMouseSensitivity().getValue() * 0.6F + 0.2F);
         float fVal2 = fVal * fVal * fVal * 1.2F;
         float fVal3 = Lu + MathHelper.wrapDegrees(fs[0] - gs[0]);
         float fVal4 = Lv + MathHelper.wrapDegrees(fs[1] - gs[1]);
         float fVal5 = fVal2 <= 0.0F ? fVal3 : (int)(fVal3 / fVal2) * fVal2;
         float fVal6 = fVal2 <= 0.0F ? fVal4 : (int)(fVal4 / fVal2) * fVal2;
         Lu = MathHelper.wrapDegrees(fVal3 - fVal5);
         Lv = fVal4 - fVal6;
         return new float[]{gs[0] + fVal5, gs[1] + fVal6};
      } else {
         return fs;
      }
   }

   public static float[] computeAlt(float[] fs, float[] gs) {
      float fVal = MathHelper.wrapDegrees(fs[0]);
      float fVal2 = MathHelper.wrapDegrees(gs[0] - fVal);
      return new float[]{fVal + fVal2, Math.clamp(gs[1], -90.0F, 90.0F)};
   }

   public static float getFloat() {
      return Lp[0];
   }

   public static float getFloatNext() {
      return Lp[1];
   }

   public static boolean check() {
      return InputComponent12.check();
   }

   public static boolean matchesAlt(RegistryComponent4 arg, InputComponent8.Mode2 arg2) {
      if (Ly != null && Ly != arg) {
         if (arg2.getInt() > Lz.getInt()) {
            Ly = arg;
            Lz = arg2;
            return true;
         } else {
            return false;
         }
      } else {
         Ly = arg;
         Lz = arg2;
         return true;
      }
   }

   public static boolean matches(RegistryComponent4 arg) {
      return Ly == arg;
   }

   public static boolean matches(RegistryComponent4 arg, InputComponent8.Mode2 arg2) {
      return Ly != null && Ly != arg ? arg2.getInt() > Lz.getInt() : true;
   }

   public static void apply(RegistryComponent4 arg) {
      if (Ly == arg) {
         Ly = null;
         Lz = InputComponent8.Mode2.LQ;
      }
   }

   public static void applyAlt(RegistryComponent4 arg) {
      if (arg != null && matches(arg)) {
         updateAlt();
      }
   }

   public static boolean matches(RegistryComponent4 arg, boolean bl) {
      return matches(arg, bl, 150.0F, 150.0F, InputComponent8.Mode3.LC, true);
   }

   public static boolean matches(RegistryComponent4 arg, boolean bl, float f, float g, InputComponent8.Mode3 arg2, boolean bl2) {
      if (!matches(arg)) {
         return false;
      }

      matchesAlt(arg, InputComponent8.Mode2.LQ);
      if (matches(bl, f, g, arg2, bl2)) {
         return true;
      }

      apply(arg);
      return false;
   }

   public static InputComponent8.Part compute(RegistryComponent4 arg) {
      return new InputComponent8.Part(arg);
   }

   public static BlockHitResult computeBlockHitResult(float f, float g, float h) {
      if (Ln.player != null && Ln.world != null) {
         Vec3d vec = Ln.player.getCameraPosVec(h);
         Vec3d vec2 = InputComponent12.computeVec3d(g, f);
         Vec3d vec3 = vec.add(vec2.multiply(Ln.player.getBlockInteractionRange()));
         return Ln.world.raycast(new RaycastContext(vec, vec3, ShapeType.OUTLINE, FluidHandling.NONE, Ln.player));
      } else {
         return null;
      }
   }

   public static boolean matches(float f, float g, BlockPos blockPos, float h) {
      if (Ln.player != null && blockPos != null) {
         Vec3d vec = Ln.player.getCameraPosVec(h);
         Vec3d vec2 = InputComponent12.computeVec3d(g, f);
         Vec3d vec3 = vec.add(vec2.multiply(Ln.player.getBlockInteractionRange()));
         return new Box(blockPos).expand(1.0E-4).raycast(vec, vec3).isPresent();
      } else {
         return false;
      }
   }

   public enum Mode {
      LG,
      LH,
      LI,
      LJ,
      LK;
   }

   public enum Mode2 {
      LM(5),
      LN(4),
      LO(3),
      LP(2),
      LQ(1);

      public final int LR;

      Mode2(int j) {
         this.LR = j;
      }

      public int getInt() {
         return this.LR;
      }
   }

   public enum Mode3 {
      LC,
      LD,
      LE;
   }

   public static class Part {
      public final RegistryComponent4 LT;
      public InputComponent8.Mode2 LU = InputComponent8.Mode2.LO;
      public boolean flag = false;
      public InputComponent8.Mode3 LV = InputComponent8.Mode3.LC;
      public float LW = 100.0F;
      public float LX = 100.0F;
      public InputComponent8.Mode LY = InputComponent8.Mode.LG;
      public float LZ = 50.0F;
      public boolean Ma = false;
      public boolean Mb = false;
      public int Mc = 0;

      public Part(RegistryComponent4 arg) {
         this.LT = arg;
      }

      public InputComponent8.Part compute(InputComponent8.Mode2 arg) {
         this.LU = arg;
         return this;
      }

      public InputComponent8.Part get() {
         this.flag = true;
         return this;
      }

      public InputComponent8.Part compute(boolean bl) {
         this.flag = bl;
         return this;
      }

      public InputComponent8.Part getAlt() {
         this.LV = InputComponent8.Mode3.LE;
         return this;
      }

      public InputComponent8.Part compute(InputComponent8.Mode3 arg) {
         this.LV = arg;
         return this;
      }

      public InputComponent8.Part computeAlt(float f) {
         this.LW = f;
         this.LX = f;
         return this;
      }

      public InputComponent8.Part compute(float f, float g) {
         this.LW = f;
         this.LX = g;
         return this;
      }

      public InputComponent8.Part compute(InputComponent8.Mode arg) {
         this.LY = arg;
         return this;
      }

      public InputComponent8.Part compute(float f) {
         this.LZ = f;
         return this;
      }

      public InputComponent8.Part computeNext(boolean bl) {
         this.Ma = bl;
         return this;
      }

      public InputComponent8.Part computeAlt(boolean bl) {
         this.Mb = bl;
         return this;
      }

      public InputComponent8.Part compute(int i) {
         this.Mc = i;
         return this;
      }

      public boolean matches(Vec3d vec3d) {
         return InputComponent8.matches(vec3d, this.LW, this.LX, this.flag, this.LV, this.LT, this.LU);
      }

      public boolean matches(LivingEntity livingEntity) {
         if (this.Mc > 0) {
            Vec3d vec = InputComponent8.computeVec3d(livingEntity, this.Mc, this.LY);
            return InputComponent8.matches(vec, this.LW, this.LX, this.flag, this.LV, this.LT, this.LU);
         } else {
            return InputComponent8.matches(livingEntity, this.LW, this.LX, this.flag, this.LV, this.LY, this.LZ, this.Ma, this.Mb, this.LT, this.LU);
         }
      }
   }
}
