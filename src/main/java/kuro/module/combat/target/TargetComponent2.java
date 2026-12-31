package kuro.module.combat.target;

import kuro.core.ref.RefComponent;
import kuro.input.InputComponent11;
import kuro.module.combat.AntiBotModule;
import kuro.module.combat.KillAuraModule;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.render.gui.GuiComponent23;
import kuro.render.gui.GuiComponent28;
import kuro.render.gui.GuiComponent9;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class TargetComponent2 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final KillAuraModule ref;

   public TargetComponent2(KillAuraModule arg) {
      this.ref = arg;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      return this.matches(clientPlayerEntity, livingEntity, this.ref.get_11().getDoubleMain());
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (livingEntity == null
         || !livingEntity.isAlive()
         || livingEntity.getHealth() <= 0.0F
         || livingEntity == clientPlayerEntity
         || livingEntity == MC.getCameraEntity()) {
         return false;
      }

      if (AntiBotModule.matches(livingEntity)) {
         return false;
      }

      if (livingEntity instanceof PlayerEntity player2) {
         if (player2.isCreative() || player2.isSpectator()) {
            return false;
         }

         if (RefComponent.REF.matches(player2.getGameProfile().name())) {
            return false;
         }

         TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);
         if (teamsModule != null && teamsModule.matches(player2)) {
            return false;
         }
      }

      if (livingEntity instanceof VillagerEntity && !this.ref.get_13().getBoolean()) {
         return false;
      }

      if (!this.ref.get_13().getBoolean() && !(livingEntity instanceof PlayerEntity)) {
         return false;
      }

      if (this.ref.getExtra().getBoolean() && GuiComponent28.matches(livingEntity)) {
         return false;
      }

      double dVal = clientPlayerEntity.distanceTo(livingEntity);
      boolean flag = clientPlayerEntity.canSee(livingEntity);
      double dVal2 = flag ? d : this.ref.getAlt().getDoubleMain();
      return dVal <= dVal2;
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      return !this.matches(clientPlayerEntity, livingEntity, d)
         ? false
         : !GuiComponent28.matches(clientPlayerEntity, livingEntity, this.ref.get_15().getEnum(), d);
   }

   public LivingEntity computeLivingEntity(ClientPlayerEntity clientPlayerEntity, World world) {
      if (this.ref.get_10().getBoolean()
         && GuiComponent23.getEntity() instanceof LivingEntity living
         && this.matchesAlt(clientPlayerEntity, living, this.ref.get_11().getDoubleMain())) {
         GuiComponent23.apply(living);
         return living;
      }

      double dVal = this.ref.getCore().getDoubleMain();
      LivingEntity living2 = null;
      double dVal2 = Double.MAX_VALUE;

      for (LivingEntity living3 : GuiComponent9.getList()) {
         if (this.matches(clientPlayerEntity, living3, dVal)) {
            double dVal3 = 0.0;

            dVal3 = switch ((KillAuraModule.Mode5)this.ref.get().getEnum()) {
               case REFAlt -> living3.getHealth();
               case REFNext -> -living3.getHealth();
               default -> clientPlayerEntity.distanceTo(living3);
            };
            if (dVal3 < dVal2 && !GuiComponent28.matches(clientPlayerEntity, living3, this.ref.get_15().getEnum(), dVal)) {
               dVal2 = dVal3;
               living2 = living3;
            }
         }
      }

      if (living2 != null) {
         GuiComponent23.apply(living2);
      }

      return living2;
   }

   public float[] compute(float f, float g, float h, float i) {
      float fVal = ((Double)MC.options.getMouseSensitivity().getValue()).floatValue() * 0.6F + 0.2F;
      float fVal2 = fVal * fVal * fVal * 1.2F;
      float fVal3 = f + Math.round((h - f) / fVal2) * fVal2;
      float fVal4 = g + Math.round((i - g) / fVal2) * fVal2;
      fVal4 = Math.max(-90.0F, Math.min(90.0F, fVal4));
      return new float[]{fVal3, fVal4};
   }

   public float[] compute(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      Box box3 = livingEntity.getBoundingBox();
      Vec3d vec = clientPlayerEntity.getEyePos();
      float fVal = InputComponent11.checkAlt() ? InputComponent11.getFloatAux() : clientPlayerEntity.getYaw();
      float fVal2 = InputComponent11.checkAlt() ? InputComponent11.getFloatSub() : clientPlayerEntity.getPitch();
      KillAuraModule.Mode2 mode2 = this.ref.getNext().getEnum();

      Vec3d vec2 = switch (mode2) {
         case REFNext -> new Vec3d(livingEntity.getX(), livingEntity.getY() + livingEntity.getHeight() / 2.0, livingEntity.getZ());
         case REFAlt -> this.computeVec3d(vec, box3, fVal, fVal2);
         default -> this.computeVec3d(clientPlayerEntity, box3, vec);
      };
      if (vec2 == null || mode2 != KillAuraModule.Mode2.REF && !clientPlayerEntity.canSee(livingEntity)) {
         vec2 = new Vec3d(livingEntity.getX(), livingEntity.getY() + livingEntity.getHeight() * 0.75, livingEntity.getZ());
      }

      double dVal = vec2.x - vec.x;
      double dVal2 = vec2.y - vec.y;
      double dVal3 = vec2.z - vec.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      if (dVal4 < 1.0E-6 && Math.abs(dVal2) < 1.0E-6) {
         return new float[]{fVal, fVal2};
      }

      float fVal3 = dVal4 < 1.0E-6 ? fVal : (float)(Math.atan2(dVal3, dVal) * 180.0 / Math.PI) - 90.0F;
      float fVal4 = (float)(-(Math.atan2(dVal2, dVal4) * 180.0 / Math.PI));
      return new float[]{fVal3, fVal4};
   }

   public Vec3d computeVec3d(Vec3d vec3d, Box box, float f, float g) {
      float fVal = MathHelper.cos(-f * (float) (Math.PI / 180.0) - (float) Math.PI);
      float fVal2 = MathHelper.sin(-f * (float) (Math.PI / 180.0) - (float) Math.PI);
      float fVal3 = -MathHelper.cos(-g * (float) (Math.PI / 180.0));
      float fVal4 = MathHelper.sin(-g * (float) (Math.PI / 180.0));
      Vec3d vec = new Vec3d(fVal2 * fVal3, fVal4, fVal * fVal3);
      double dVal = this.ref.getCore().getDoubleMain();
      double dVal2 = dVal / 15.0;
      double dVal3 = Double.MAX_VALUE;
      Vec3d vec2 = null;

      for (int num = 0; num <= 15; num++) {
         double dVal4 = num * dVal2;
         Vec3d vec3 = vec3d.add(vec.multiply(dVal4));
         Vec3d vec4 = computeVec3d(vec3, box);
         double dVal5 = vec3.squaredDistanceTo(vec4);
         if (dVal5 < dVal3) {
            dVal3 = dVal5;
            vec2 = vec4;
         }
      }

      return vec2;
   }

   public Vec3d computeVec3d(ClientPlayerEntity clientPlayerEntity, Box box, Vec3d vec3d) {
      double dVal = Math.min(0.02, box.getLengthX() * 0.1);
      double dVal2 = Math.min(0.02, box.getLengthY() * 0.1);
      double dVal3 = Math.min(0.02, box.getLengthZ() * 0.1);
      Box box3 = new Box(box.minX + dVal, box.minY + dVal2, box.minZ + dVal3, box.maxX - dVal, box.maxY - dVal2, box.maxZ - dVal3);
      Vec3d vec = computeVec3d(vec3d, box);
      Vec3d vec2 = computeVec3d(vec3d, box3);
      Vec3d vec3;
      if (box3.contains(vec3d)) {
         vec3 = box.getCenter();
      } else {
         double dVal4 = this.ref.get_11().getDoubleMain();
         double dVal5 = dVal4 * dVal4;
         Vec3d vec4 = computeVec3d(vec3d, box, vec2);
         if (vec3d.squaredDistanceTo(vec) <= dVal5 && vec3d.squaredDistanceTo(vec4) > dVal5) {
            vec3 = vec;
         } else {
            vec3 = vec2;
         }
      }

      Vec3d vec5 = computeVec3d(vec3d, box, vec3);
      if (matches(clientPlayerEntity, vec3d, vec5, ShapeType.OUTLINE)) {
         return vec3;
      }

      Vec3d vec6 = computeVec3d(clientPlayerEntity, box, box3, vec3d, vec2, ShapeType.OUTLINE);
      if (vec6 != null) {
         return vec6;
      }

      if (matches(clientPlayerEntity, vec3d, vec5, ShapeType.COLLIDER)) {
         return vec3;
      }

      Vec3d vec7 = computeVec3d(clientPlayerEntity, box, box3, vec3d, vec2, ShapeType.COLLIDER);
      return vec7 != null ? vec7 : vec3;
   }

   public static Vec3d computeVec3d(ClientPlayerEntity clientPlayerEntity, Box box, Box box2, Vec3d vec3d, Vec3d vec3d2, ShapeType shapeType) {
      double[] dValArr = compute(box2.minX, box2.maxX, vec3d2.x, 5);
      double[] dValArr2 = compute(box2.minY, box2.maxY, vec3d2.y, 9);
      double[] dValArr3 = compute(box2.minZ, box2.maxZ, vec3d2.z, 5);
      Vec3d vec = null;
      double dVal = Double.MAX_VALUE;

      for (double dVal2 : dValArr) {
         for (double dVal3 : dValArr2) {
            for (double dVal4 : dValArr3) {
               Vec3d vec2 = new Vec3d(dVal2, dVal3, dVal4);
               Vec3d vec3 = computeVec3d(vec3d, box, vec2);
               double dVal5 = vec3d.squaredDistanceTo(vec3);
               if (!(dVal5 >= dVal) && matches(clientPlayerEntity, vec3d, vec3, shapeType)) {
                  dVal = dVal5;
                  vec = vec2;
               }
            }
         }
      }

      return vec;
   }

   public static double[] compute(double d, double e, double f, int i) {
      if (i > 1 && !(e - d < 1.0E-6)) {
         double[] dValArr = new double[i];
         boolean flag = false;
         double dVal = Math.clamp(f, d, e);

         for (int num = 0; num < i; num++) {
            double dVal2 = d + (e - d) * ((double)num / (i - 1));
            dValArr[num] = dVal2;
            if (Math.abs(dVal2 - dVal) < 1.0E-4) {
               flag = true;
            }
         }

         if (flag) {
            return dValArr;
         }

         double[] dValArr2 = new double[i + 1];
         System.arraycopy(dValArr, 0, dValArr2, 0, i);
         dValArr2[i] = dVal;
         return dValArr2;
      } else {
         return new double[]{d};
      }
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Box box) {
      return new Vec3d(Math.clamp(vec3d.x, box.minX, box.maxX), Math.clamp(vec3d.y, box.minY, box.maxY), Math.clamp(vec3d.z, box.minZ, box.maxZ));
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Box box, Vec3d vec3d2) {
      return box.contains(vec3d) ? vec3d : box.raycast(vec3d, vec3d2).orElse(vec3d2);
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d, Vec3d vec3d2, ShapeType shapeType) {
      ClientWorld world2 = MC.world;
      if (world2 == null) {
         return true;
      }

      double dVal = vec3d.squaredDistanceTo(vec3d2);
      if (dVal < 1.0E-8) {
         return true;
      }

      BlockHitResult blockHitResult = world2.raycast(new RaycastContext(vec3d, vec3d2, shapeType, FluidHandling.NONE, clientPlayerEntity));
      return blockHitResult.getType() == Type.MISS || blockHitResult.getPos().squaredDistanceTo(vec3d) >= dVal - 1.0E-4;
   }
}
