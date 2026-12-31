package kuro.module.combat.crystal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kuro.input.InputComponent13;
import kuro.input.InputComponent5;
import kuro.module.combat.CrystalAuraModule;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.TallPlantBlock;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.state.property.Property;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class CrystalComponent7 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final int COUNT = -6;
   public static final int COUNTAlt = 1;
   public static final double VALUE = 12.0;
   public static final double VALUEAlt = 4.0;
   public static final double VALUENext = 1.0;
   public static final double VALUEMain = 0.5;
   public static final Direction[] DIRECTIONARRAY = new Direction[]{
      Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.DOWN
   };
   public static final Direction[] DIRECTIONARRAYAlt = new Direction[]{
      Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.UP
   };
   public static final double VALUESub = 6.25;
   public static final int COUNTNext = 12;
   public static final float AMOUNT = 3.0F;
   public static final float AMOUNTAlt = 3.0F;
   public static final float AMOUNTNext = 3.0F;

   public static CrystalData compute(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f, float g) {
      float fVal = computeFloat(arg, livingEntity);
      CrystalData crystalData = compute(arg, clientPlayerEntity, livingEntity, f, g, fVal, true);
      if (crystalData != null) {
         return crystalData;
      }

      if (arg.getSub().getBoolean() && livingEntity.isOnGround() && fVal > 3.0F) {
         crystalData = compute(arg, clientPlayerEntity, livingEntity, f, g, 3.0, false);
      }

      return crystalData;
   }

   public static CrystalData compute(
      CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f, float g, double d, boolean bl
   ) {
      CrystalData crystalData = computeAlt(arg, clientPlayerEntity, livingEntity, f, g, d, bl);
      if (arg.getAux().getBoolean() && bl) {
         if (arg.getNext().getBoolean()) {
            crystalData = compute(crystalData, computeAlt(arg, clientPlayerEntity, livingEntity, f, g, d));
         }

         if (arg.get_34().getBoolean()) {
            crystalData = compute(crystalData, compute(arg, clientPlayerEntity, livingEntity, f, g, d));
         }

         return crystalData;
      } else {
         return crystalData;
      }
   }

   public static CrystalData computeAlt(
      CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f, float g, double d, boolean bl
   ) {
      double dVal = arg.get_19().getDoubleMain();
      int num = MathHelper.ceil(dVal);
      double dVal2 = dVal * dVal;
      int num2 = MathHelper.floor(clientPlayerEntity.getX());
      int num3 = MathHelper.floor(clientPlayerEntity.getY());
      int num4 = MathHelper.floor(clientPlayerEntity.getZ());
      Vec3d vec = clientPlayerEntity.getEyePos();
      boolean flag = arg.getAux().getBoolean() && bl;
      boolean flag2 = clientPlayerEntity.distanceTo(livingEntity) <= 1.75;
      double dVal3 = livingEntity.getX() - clientPlayerEntity.getX();
      double dVal4 = livingEntity.getZ() - clientPlayerEntity.getZ();
      double dVal5 = arg.computeDouble(livingEntity);
      float fVal = Math.max((float)d, Math.max(arg.get_14().getDoubleMain().floatValue(), 3.0F));
      int num5 = MathHelper.floor(livingEntity.getY()) - num3;
      int num6 = Math.clamp(num5 + 2, 1, 6);
      int num7 = Math.clamp(num5 - 3, -6, -2);
      if (num7 > num6 - 2) {
         num7 = num6 - 2;
      }

      ArrayList list2 = new ArrayList();
      ArrayList list3 = new ArrayList();

      for (int num8 = 0; num8 < 2; num8++) {
         boolean flag3 = num8 == 0 && !flag2;
         list2.clear();
         list3.clear();

         for (int num9 = num6; num9 >= num7; num9--) {
            int num10 = num3 + num9;

            for (int num11 = -num; num11 <= num; num11++) {
               for (int num12 = -num; num12 <= num; num12++) {
                  if ((num11 != 0 || num12 != 0 || num9 < -1)
                     && (!flag3 || !(dVal3 * num11 + dVal4 * num12 < 0.0))
                     && !((double)num11 * num11 + (double)num12 * num12 > dVal2)) {
                     BlockPos blockPos2 = new BlockPos(num2 + num11, num10, num4 + num12);
                     if (matchesNext(blockPos2)) {
                        CrystalComponent7.Entry mapEntry = compute(vec, livingEntity, blockPos2, dVal, d, dVal5);
                        if (mapEntry != null) {
                           list2.add(mapEntry);
                        }
                     } else if (flag) {
                        CrystalComponent7.Entry mapEntry2 = computeAlt(vec, livingEntity, blockPos2, dVal, fVal, dVal5);
                        if (mapEntry2 != null) {
                           list3.add(mapEntry2);
                        }
                     }
                  }
               }
            }
         }

         CrystalData crystalData = compute(arg, clientPlayerEntity, livingEntity, list2, CrystalMode.REFNext, f, g, dVal, d);
         CrystalData crystalData2 = flag ? compute(arg, clientPlayerEntity, livingEntity, list3, CrystalMode.REFMain, f, g, dVal, fVal) : null;
         CrystalData crystalData3 = compute(crystalData, crystalData2);
         if (crystalData3 != null) {
            return crystalData3;
         }

         if (num8 == 0 && flag2) {
            break;
         }
      }

      return null;
   }

   public static CrystalComponent7.Entry compute(Vec3d vec3d, LivingEntity livingEntity, BlockPos blockPos, double d, double e, double f) {
      if (!matches(blockPos.up())) {
         return null;
      }

      Vec3d vec = CrystalComponent5.computeVec3dAlt(blockPos);
      if (vec3d.squaredDistanceTo(vec) > d * d) {
         return null;
      }

      if (!matches(vec3d, livingEntity, vec)) {
         return null;
      }

      if (matches(livingEntity, computeBox(blockPos), f)) {
         return null;
      }

      double dVal = computeDouble(livingEntity, vec, f);
      return dVal < e ? null : new CrystalComponent7.Entry(blockPos, dVal);
   }

   public static CrystalComponent7.Entry computeAlt(Vec3d vec3d, LivingEntity livingEntity, BlockPos blockPos, double d, double e, double f) {
      if (!matchesSub(blockPos)) {
         return null;
      }

      Vec3d vec = CrystalComponent5.computeVec3dAlt(blockPos);
      if (vec3d.squaredDistanceTo(vec) > d * d) {
         return null;
      }

      if (!matches(vec3d, livingEntity, vec)) {
         return null;
      }

      if (matches(livingEntity, new Box(blockPos), f)) {
         return null;
      }

      double dVal = computeDouble(livingEntity, vec, f);
      return dVal < e ? null : new CrystalComponent7.Entry(blockPos, dVal);
   }

   public static double computeDouble(LivingEntity livingEntity, Vec3d vec3d, double d) {
      double dVal = CrystalComponent3.getDouble();
      double dVal2 = CrystalComponent3.computeDouble(livingEntity, vec3d);
      if (d <= 0.0) {
         return dVal2 * dVal + 1.0;
      }

      Vec3d vec = livingEntity.getVelocity().multiply(d);
      dVal2 = Math.max(dVal2, CrystalComponent3.computeDouble(livingEntity, vec3d, vec));
      dVal2 = Math.max(dVal2, CrystalComponent3.computeDouble(livingEntity, vec3d, new Vec3d(vec.x, 0.0, vec.z)));
      dVal2 = Math.max(dVal2, CrystalComponent3.computeDouble(livingEntity, vec3d, new Vec3d(vec.x, 0.5, vec.z)));
      return dVal2 * dVal + 1.0;
   }

   public static boolean matches(Vec3d vec3d, LivingEntity livingEntity, Vec3d vec3d2) {
      Vec3d vec = livingEntity.getBoundingBox().getCenter();
      return vec3d2.distanceTo(vec) <= vec3d.distanceTo(vec) + 1.5;
   }

   public static Box computeBox(BlockPos blockPos) {
      BlockPos blockPos2 = blockPos.up();
      return new Box(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ(), blockPos2.getX() + 1.0, blockPos2.getY() + 2.0, blockPos2.getZ() + 1.0);
   }

   public static boolean matches(LivingEntity livingEntity, Box box, double d) {
      if (livingEntity.getBoundingBox().intersects(box)) {
         return true;
      } else {
         return d <= 0.0 ? false : livingEntity.getBoundingBox().offset(livingEntity.getVelocity().multiply(d)).intersects(box);
      }
   }

   public static CrystalData computeNext(
      CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, BlockPos blockPos, float f, float g
   ) {
      if (blockPos != null && livingEntity != null) {
         float fVal = computeFloat(arg, livingEntity);
         return computeAlt(arg, clientPlayerEntity, livingEntity, blockPos, f, g, arg.get_19().getDoubleMain(), false, fVal);
      } else {
         return null;
      }
   }

   public static CrystalData computeAlt(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f, float g) {
      return computeNext(arg, clientPlayerEntity, livingEntity, f, g);
   }

   public static CrystalData compute(
      CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, BlockPos blockPos, float f, float g
   ) {
      return blockPos != null && matchesMain(blockPos)
         ? compute(arg, clientPlayerEntity, livingEntity, blockPos, f, g, arg.get_19().getDoubleMain(), false, 0.0)
         : null;
   }

   public static boolean matchesAlt(BlockPos blockPos) {
      return blockPos != null && matchesNext(blockPos);
   }

   public static boolean matches(LivingEntity livingEntity, BlockPos blockPos) {
      return livingEntity != null && blockPos != null && CrystalComponent3.computeDouble(livingEntity, CrystalComponent5.computeVec3dAlt(blockPos)) > 0.0;
   }

   public static float computeFloat(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (clientPlayerEntity != null && livingEntity != null && MC.world != null) {
         Vec3d vec = clientPlayerEntity.getEyePos();
         double dVal = 0.0;

         for (EndCrystalEntity endCrystalEntity2 : computeList(livingEntity, d)) {
            if (!CrystalComponent4.matches(endCrystalEntity2) && !(vec.distanceTo(endCrystalEntity2.getEntityPos()) > d)) {
               dVal = Math.max(dVal, CrystalComponent3.computeDouble(livingEntity, endCrystalEntity2.getEntityPos()));
            }
         }

         BlockPos blockPos2 = livingEntity.getBlockPos();
         int num = MathHelper.ceil(d);

         for (int num2 = -num; num2 <= num; num2++) {
            for (int num3 = -num; num3 <= num; num3++) {
               for (int num4 = -6; num4 <= 1; num4++) {
                  BlockPos blockPos3 = blockPos2.add(num2, num4, num3);
                  if (!(vec.squaredDistanceTo(CrystalComponent5.computeVec3dAlt(blockPos3)) > d * d) && matchesNext(blockPos3) && matches(blockPos3.up())) {
                     dVal = Math.max(dVal, CrystalComponent3.computeDouble(livingEntity, CrystalComponent5.computeVec3dAlt(blockPos3)));
                  }
               }
            }
         }

         return (float)dVal;
      } else {
         return 0.0F;
      }
   }

   public static CrystalData computeNext(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f, float g) {
      double dVal = arg.get_30().getDoubleMain();
      Vec3d vec = clientPlayerEntity.getEyePos();
      CrystalData crystalData = null;

      for (EndCrystalEntity endCrystalEntity2 : computeList(livingEntity, dVal)) {
         if (endCrystalEntity2.isAlive() && !endCrystalEntity2.isRemoved() && !CrystalComponent4.matches(endCrystalEntity2)) {
            Vec3d vec2 = endCrystalEntity2.getEntityPos();
            Vec3d vec3 = computeVec3d(vec, endCrystalEntity2.getBoundingBox());
            if (!(vec.distanceTo(vec3) > dVal) && matches(vec, vec3)) {
               CrystalData crystalData2 = compute(arg, clientPlayerEntity, livingEntity, endCrystalEntity2, f, g);
               if (compute(crystalData, crystalData2) == crystalData2) {
                  crystalData = crystalData2;
               }
            }
         }
      }

      return crystalData;
   }

   public static CrystalData computeAlt(
      CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, BlockPos blockPos, float f, float g
   ) {
      if (blockPos != null && MC.world != null) {
         BlockPos blockPos2 = blockPos.up();
         List list2 = MC.world
            .getNonSpectatingEntities(
               EndCrystalEntity.class, new Box(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ(), blockPos2.getX() + 1.0, blockPos2.getY() + 2.0, blockPos2.getZ() + 1.0)
            );
         if (list2.isEmpty()) {
            return null;
         } else {
            EndCrystalEntity endCrystalEntity2 = (EndCrystalEntity)list2.get(0);
            if (!endCrystalEntity2.isAlive() || endCrystalEntity2.isRemoved()) {
               return null;
            } else if (CrystalComponent4.matches(endCrystalEntity2)) {
               return null;
            } else {
               Vec3d vec = clientPlayerEntity.getEyePos();
               Vec3d vec2 = computeVec3d(vec, endCrystalEntity2.getBoundingBox());
               if (vec.distanceTo(vec2) > arg.get_30().getDoubleMain()) {
                  return null;
               } else {
                  return !matches(vec, vec2) ? null : compute(arg, clientPlayerEntity, livingEntity, endCrystalEntity2, f, g);
               }
            }
         }
      } else {
         return null;
      }
   }

   public static CrystalData compute(
      CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, EndCrystalEntity endCrystalEntity, float f, float g
   ) {
      double dVal = arg.get_30().getDoubleMain();
      Vec3d vec = clientPlayerEntity.getEyePos();
      Vec3d vec2 = computeVec3d(f, g);
      Vec3d vec3 = endCrystalEntity.getEntityPos();
      float fVal = computeFloat(arg, livingEntity, vec3);
      float fVal2 = CrystalComponent3.computeFloat(clientPlayerEntity, vec3);
      if (!CrystalComponent3.matches(arg, clientPlayerEntity, fVal2, fVal)) {
         return null;
      }

      BlockPos blockPos2 = BlockPos.ofFloored(vec3.x, vec3.y - 1.0, vec3.z);
      Vec3d vec4 = CrystalComponent5.computeVec3d(blockPos2);
      Vec3d vec5;
      if (arg.get_18().getBoolean() && matches(endCrystalEntity, vec, vec4)) {
         vec5 = vec4;
      } else {
         Vec3d vec6 = CrystalComponent5.computeVec3d(vec, vec2, endCrystalEntity.getBoundingBox(), dVal);
         Vec3d vec7 = CrystalComponent5.computeVec3d(endCrystalEntity, blockPos2);
         vec5 = CrystalComponent5.computeDouble(vec, vec6, f, g) <= CrystalComponent5.computeDouble(vec, vec7, f, g) ? vec6 : vec7;
      }

      double dVal2 = CrystalComponent5.computeDouble(vec, vec5, f, g);
      double dVal3 = fVal - dVal2 * arg.get_32().getDoubleMain();
      return new CrystalData(CrystalMode.REF, blockPos2, null, vec5, vec3, endCrystalEntity, fVal, fVal2, dVal2, dVal3);
   }

   public static CrystalData computeAlt(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f, float g, double d) {
      if (!matches(arg, livingEntity)) {
         return null;
      }

      double dVal = arg.get_19().getDoubleMain();
      Vec3d vec = clientPlayerEntity.getEyePos();
      BlockPos blockPos2 = livingEntity.getBlockPos();
      CrystalData crystalData = null;

      for (int num = 1; num <= 3; num++) {
         BlockPos blockPos3 = blockPos2.down(num);
         double dVal2 = CrystalComponent3.computeDouble(livingEntity, CrystalComponent5.computeVec3dAlt(blockPos3));
         if (!(dVal2 < d) && !(vec.squaredDistanceTo(CrystalComponent5.computeVec3dAlt(blockPos3)) > dVal * dVal)) {
            CrystalData crystalData2 = compute(arg, clientPlayerEntity, livingEntity, blockPos3, f, g, dVal, false, d);
            if (crystalData2 != null) {
               crystalData = compute(crystalData, crystalData2);
            }
         }
      }

      return crystalData;
   }

   public static CrystalData compute(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f, float g, double d) {
      if (!matches(arg, livingEntity)) {
         return null;
      }

      double dVal = arg.get_19().getDoubleMain();
      int num = arg.get_21().getInt();
      double dVal2 = arg.getExt().getDoubleMain();
      BlockPos blockPos2 = livingEntity.getBlockPos();
      BlockPos blockPos3 = computeBlockPos(blockPos2, 12);
      if (blockPos3 == null) {
         return null;
      }

      if (blockPos2.getY() - blockPos3.getY() < dVal2) {
         return null;
      }

      int num2 = Math.min(blockPos2.getY(), blockPos3.getY() + num + 1);
      CrystalData crystalData = null;

      for (int num3 = blockPos3.getY() + 1; num3 < num2; num3++) {
         BlockPos blockPos4 = new BlockPos(blockPos2.getX(), num3, blockPos2.getZ());
         if (matches(blockPos4)) {
            CrystalData crystalData2 = compute(arg, clientPlayerEntity, livingEntity, blockPos4, f, g, dVal, true, d);
            if (crystalData2 != null && compute(crystalData, crystalData2) == crystalData2) {
               crystalData = crystalData2;
            }
         }
      }

      return crystalData;
   }

   public static CrystalData compute(
      CrystalAuraModule arg,
      ClientPlayerEntity clientPlayerEntity,
      LivingEntity livingEntity,
      List<CrystalComponent7.Entry> list,
      CrystalMode arg2,
      float f,
      float g,
      double d,
      double e
   ) {
      if (list.isEmpty()) {
         return null;
      }

      list.sort(Comparator.<CrystalComponent7.Entry>comparingDouble(argVal -> argVal.value).reversed());
      CrystalData crystalData = null;

      for (CrystalComponent7.Entry mapEntry : list) {
         if (crystalData != null && mapEntry.value + 4.0 <= crystalData.getDouble()) {
            break;
         }

         CrystalData crystalData2 = arg2 == CrystalMode.REFNext
            ? computeAlt(arg, clientPlayerEntity, livingEntity, mapEntry.blockPos, f, g, d, false, e)
            : compute(arg, clientPlayerEntity, livingEntity, mapEntry.blockPos, f, g, d, false, e);
         if (crystalData2 != null && compute(crystalData, crystalData2) == crystalData2) {
            crystalData = crystalData2;
         }
      }

      return crystalData;
   }

   public static CrystalData computeAlt(
      CrystalAuraModule arg,
      ClientPlayerEntity clientPlayerEntity,
      LivingEntity livingEntity,
      BlockPos blockPos,
      float f,
      float g,
      double d,
      boolean bl,
      double e
   ) {
      if (!matchesNext(blockPos)) {
         return null;
      }

      if (!matches(blockPos.up())) {
         return null;
      }

      if (!matchesCore(blockPos)) {
         return null;
      }

      if (matches(livingEntity, computeBox(blockPos), arg.computeDouble(livingEntity))) {
         return null;
      }

      Vec3d vec = CrystalComponent5.computeVec3dAlt(blockPos);
      Vec3d vec2 = clientPlayerEntity.getEyePos();
      if (vec2.squaredDistanceTo(vec) > d * d) {
         return null;
      }

      if (!matches(clientPlayerEntity, vec, arg.get_30().getDoubleMain())) {
         return null;
      }

      BlockHitResult blockHitResult = computeBlockHitResult(clientPlayerEntity, blockPos, f, g, d, arg.get_18().getBoolean());
      if (blockHitResult == null) {
         return null;
      }

      float fVal = computeFloat(arg, livingEntity, vec);
      if (bl) {
         if (fVal <= 0.0F) {
            return null;
         }
      } else if (fVal < e) {
         return null;
      }

      float fVal2 = CrystalComponent3.computeFloat(clientPlayerEntity, vec);
      if (!CrystalComponent3.matches(arg, clientPlayerEntity, fVal2, fVal)) {
         return null;
      }

      double dVal = CrystalComponent5.computeDouble(vec2, blockHitResult.getPos(), f, g);
      return new CrystalData(
         CrystalMode.REFNext, blockPos, blockHitResult, blockHitResult.getPos(), vec, null, fVal, fVal2, dVal, computeDouble(arg, livingEntity, fVal, dVal)
      );
   }

   public static CrystalData compute(
      CrystalAuraModule arg,
      ClientPlayerEntity clientPlayerEntity,
      LivingEntity livingEntity,
      BlockPos blockPos,
      float f,
      float g,
      double d,
      boolean bl,
      double e
   ) {
      if (!matchesSub(blockPos)) {
         return null;
      }

      Vec3d vec = CrystalComponent5.computeVec3dAlt(blockPos);
      Vec3d vec2 = clientPlayerEntity.getEyePos();
      if (vec2.squaredDistanceTo(vec) > d * d) {
         return null;
      }

      if (!matches(clientPlayerEntity, vec, arg.get_30().getDoubleMain())) {
         return null;
      }

      if (!matchesCore(blockPos)) {
         return null;
      }

      if (matchesNext(blockPos.down()) && !bl) {
         return null;
      }

      if (!matchesExtra(blockPos)) {
         return null;
      }

      if (matches(livingEntity, new Box(blockPos), arg.computeDouble(livingEntity))) {
         return null;
      }

      BlockHitResult blockHitResult = computeBlockHitResult(clientPlayerEntity, blockPos, f, g, d);
      if (blockHitResult == null) {
         return null;
      }

      BlockState state2 = MC.world.getBlockState(blockPos);

      float fVal;
      float fVal2;
      float fVal3;
      try {
         MC.world.setBlockState(blockPos, Blocks.OBSIDIAN.getDefaultState(), 0);
         if (computeBlockHitResult(clientPlayerEntity, blockPos, f, g, d, arg.get_18().getBoolean()) == null) {
            return null;
         }

         fVal = computeFloat(arg, livingEntity, vec);
         fVal2 = computeFloatAlt(arg, livingEntity, vec);
         fVal3 = CrystalComponent3.computeFloat(clientPlayerEntity, vec);
      } finally {
         MC.world.setBlockState(blockPos, state2, 0);
      }

      float fVal4 = Math.max((float)e, Math.max(arg.get_14().getDoubleMain().floatValue(), 3.0F));
      if (fVal2 < fVal4 || fVal < fVal4) {
         return null;
      }

      if (!CrystalComponent3.matches(arg, clientPlayerEntity, fVal3, fVal)) {
         return null;
      }

      double dVal = CrystalComponent5.computeDouble(vec2, blockHitResult.getPos(), f, g);
      return new CrystalData(
         CrystalMode.REFMain, blockPos, blockHitResult, blockHitResult.getPos(), vec, null, fVal, fVal3, dVal, computeDouble(arg, livingEntity, fVal, dVal)
      );
   }

   public static BlockHitResult computeBlockHitResult(ClientPlayerEntity clientPlayerEntity, BlockPos blockPos, float f, float g, double d, boolean bl) {
      Vec3d vec = clientPlayerEntity.getEyePos();
      BlockHitResult blockHitResult = null;
      double dVal = Double.MAX_VALUE;

      for (Direction dir : DIRECTIONARRAY) {
         double dVal2 = bl && dir == Direction.UP ? 12.0 : 0.0;

         for (Vec3d vec2 : CrystalComponent5.computeList(blockPos, dir)) {
            if (!(vec.distanceTo(vec2) > d) && matches(vec, vec2)) {
               double dVal3 = CrystalComponent5.computeDouble(vec, vec2, f, g) - dVal2;
               if (dVal3 < dVal) {
                  dVal = dVal3;
                  blockHitResult = new BlockHitResult(vec2, dir, blockPos, false);
                  if (dVal < 0.5) {
                     return blockHitResult;
                  }
               }
            }
         }
      }

      return blockHitResult;
   }

   public static BlockHitResult computeBlockHitResult(ClientPlayerEntity clientPlayerEntity, BlockPos blockPos, float f, float g, double d) {
      Vec3d vec = clientPlayerEntity.getEyePos();
      BlockHitResult blockHitResult = null;
      double dVal = Double.MAX_VALUE;

      for (Direction dir : DIRECTIONARRAYAlt) {
         BlockPos blockPos2 = blockPos.offset(dir);
         BlockState state2 = computeBlockState(blockPos2);
         if (!state2.isAir() && !state2.isReplaceable()) {
            Direction dir2 = dir.getOpposite();
            double dVal2 = dir2 == Direction.UP ? 12.0 : 0.0;

            for (Vec3d vec2 : CrystalComponent5.computeList(blockPos2, dir2)) {
               if (!(vec.distanceTo(vec2) > d) && matches(vec, vec2)) {
                  double dVal3 = CrystalComponent5.computeDouble(vec, vec2, f, g) - dVal2;
                  if (dVal3 < dVal) {
                     dVal = dVal3;
                     blockHitResult = new BlockHitResult(vec2, dir2, blockPos2, false);
                     if (dVal < 0.5) {
                        return blockHitResult;
                     }
                  }
               }
            }
         }
      }

      return blockHitResult;
   }

   public static float computeFloat(CrystalAuraModule arg, LivingEntity livingEntity) {
      if (arg.getEx().getBoolean() && livingEntity.getHealth() + livingEntity.getAbsorptionAmount() <= arg.get_16().getDoubleMain()) {
         return 1.0F;
      }

      float fVal = arg.get_14().getDoubleMain().floatValue();
      return !arg.get_24().getBoolean() && !arg.matches(livingEntity) ? fVal : Math.min(fVal, 3.0F);
   }

   public static float computeFloat(CrystalAuraModule arg, LivingEntity livingEntity, Vec3d vec3d) {
      double dVal = arg.computeDouble(livingEntity);
      return arg.matches(livingEntity)
         ? CrystalComponent3.computeFloat(livingEntity, vec3d, dVal)
         : CrystalComponent3.computeFloatMain(livingEntity, vec3d, dVal);
   }

   public static float computeFloatAlt(CrystalAuraModule arg, LivingEntity livingEntity, Vec3d vec3d) {
      double dVal = arg.computeDouble(livingEntity);
      return arg.matches(livingEntity)
         ? CrystalComponent3.computeFloatAlt(livingEntity, vec3d, dVal)
         : CrystalComponent3.computeFloatNext(livingEntity, vec3d, dVal);
   }

   public static double computeDouble(CrystalAuraModule arg, LivingEntity livingEntity, float f, double d) {
      double dVal = f - d * arg.get_32().getDoubleMain();
      if (arg.getEx().getBoolean()
         && livingEntity.getHealth() + livingEntity.getAbsorptionAmount() <= arg.get_16().getDoubleMain()
         && Vec3d.ofCenter(livingEntity.getBlockPos()).squaredDistanceTo(livingEntity.getEntityPos()) <= 6.25) {
         dVal += 4.0;
      }

      return dVal;
   }

   public static CrystalData compute(CrystalData arg, CrystalData arg2) {
      if (arg2 == null) {
         return arg;
      } else if (arg == null) {
         return arg2;
      } else if (arg2.getDouble() > arg.getDouble()) {
         return arg2;
      } else if (arg2.getDouble() < arg.getDouble()) {
         return arg;
      } else {
         return arg2.refAlt().ordinal() < arg.refAlt().ordinal() ? arg2 : arg;
      }
   }

   public static BlockState computeBlockState(BlockPos blockPos) {
      return MC.world == null ? Blocks.AIR.getDefaultState() : MC.world.getBlockState(blockPos);
   }

   public static boolean matches(BlockPos blockPos) {
      return computeBlockState(blockPos).isAir();
   }

   public static boolean matchesMain(BlockPos blockPos) {
      BlockState state2 = computeBlockState(blockPos);
      return state2.isAir() || state2.isReplaceable();
   }

   public static boolean matchesSub(BlockPos blockPos) {
      BlockState state2 = computeBlockState(blockPos);
      if (!state2.isAir() && !state2.isReplaceable()) {
         return false;
      }

      BlockState state3 = computeBlockState(blockPos.down());
      if (!state3.isAir() && state3.isReplaceable()) {
         return false;
      }

      BlockState state4 = computeBlockState(blockPos.up());
      return state4.isAir()
         ? true
         : state2.getBlock() instanceof TallPlantBlock
            && computeDoubleBlockHalf(state2) == DoubleBlockHalf.LOWER
            && state4.getBlock() == state2.getBlock()
            && computeDoubleBlockHalf(state4) == DoubleBlockHalf.UPPER;
   }

   public static DoubleBlockHalf computeDoubleBlockHalf(BlockState blockState) {
      if (!(blockState.getBlock() instanceof TallPlantBlock)) {
         return null;
      }

      for (Property property2 : blockState.getProperties()) {
         if (property2.getType() == DoubleBlockHalf.class) {
            return (DoubleBlockHalf)blockState.get(computeProperty(property2));
         }
      }

      return null;
   }

   public static Property<DoubleBlockHalf> computeProperty(Property<?> property) {
      return (Property<DoubleBlockHalf>)property;
   }

   public static boolean matchesNext(BlockPos blockPos) {
      BlockState state2 = computeBlockState(blockPos);
      return state2.isOf(Blocks.OBSIDIAN) || state2.isOf(Blocks.BEDROCK);
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (clientPlayerEntity != null && livingEntity != null) {
         Vec3d vec = clientPlayerEntity.getEyePos();

         for (EndCrystalEntity endCrystalEntity2 : computeList(livingEntity, d)) {
            if (endCrystalEntity2.isAlive() && !endCrystalEntity2.isRemoved() && !CrystalComponent4.matches(endCrystalEntity2) && vec.distanceTo(endCrystalEntity2.getEntityPos()) <= d) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean matchesCore(BlockPos blockPos) {
      if (MC.world == null) {
         return false;
      }

      BlockPos blockPos2 = blockPos.up();
      return matches(MC.world.getOtherEntities(null, new Box(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ(), blockPos2.getX() + 1.0, blockPos2.getY() + 2.0, blockPos2.getZ() + 1.0)));
   }

   public static boolean matchesExtra(BlockPos blockPos) {
      return MC.world == null ? false : matches(MC.world.getOtherEntities(null, new Box(blockPos)));
   }

   public static boolean matches(List<Entity> list) {
      for (Entity entity2 : list) {
         if (!CrystalComponent4.matches(entity2)) {
            return false;
         }
      }

      return true;
   }

   public static boolean matches(CrystalAuraModule arg, LivingEntity livingEntity) {
      if (livingEntity.isOnGround()) {
         return false;
      }

      BlockPos blockPos2 = computeBlockPos(livingEntity.getBlockPos(), 12);
      if (blockPos2 == null) {
         return true;
      }

      double dVal = livingEntity.getY() - (blockPos2.getY() + 1.0);
      return dVal >= arg.getAlt().getDoubleMain();
   }

   public static BlockPos computeBlockPos(BlockPos blockPos, int i) {
      for (int num = 1; num <= i; num++) {
         BlockPos blockPos2 = blockPos.down(num);
         BlockState state2 = computeBlockState(blockPos2);
         if (!state2.isAir() && !state2.isReplaceable()) {
            return blockPos2;
         }
      }

      return null;
   }

   public static List<EndCrystalEntity> computeList(LivingEntity livingEntity, double d) {
      return MC.world == null ? List.of() : MC.world.getNonSpectatingEntities(EndCrystalEntity.class, livingEntity.getBoundingBox().expand(d + 2.0));
   }

   public static Vec3d computeVec3d(float f, float g) {
      return InputComponent13.computeVec3d(new InputComponent5(f, g));
   }

   public static boolean matches(EndCrystalEntity endCrystalEntity, Vec3d vec3d, Vec3d vec3d2) {
      Box box2 = endCrystalEntity.getBoundingBox().expand(0.05);
      return box2.contains(vec3d2) || box2.raycast(vec3d, vec3d2).isPresent();
   }

   public static boolean matches(Vec3d vec3d, Vec3d vec3d2) {
      if (MC.world == null) {
         return false;
      }

      BlockHitResult blockHitResult = MC.world.raycast(new RaycastContext(vec3d, vec3d2, ShapeType.COLLIDER, FluidHandling.NONE, MC.player));
      return blockHitResult.getType() == Type.MISS || blockHitResult.getPos().squaredDistanceTo(vec3d) >= vec3d2.squaredDistanceTo(vec3d) - 0.05;
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d, double d) {
      if (clientPlayerEntity != null && vec3d != null) {
         Vec3d vec = clientPlayerEntity.getEyePos();
         return vec.distanceTo(computeVec3d(vec, computeBox(vec3d))) <= d;
      } else {
         return false;
      }
   }

   public static Box computeBox(Vec3d vec3d) {
      return new Box(vec3d.x - 1.0, vec3d.y, vec3d.z - 1.0, vec3d.x + 1.0, vec3d.y + 2.0, vec3d.z + 1.0);
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Box box) {
      return new Vec3d(Math.clamp(vec3d.x, box.minX, box.maxX), Math.clamp(vec3d.y, box.minY, box.maxY), Math.clamp(vec3d.z, box.minZ, box.maxZ));
   }

   public record Entry(BlockPos blockPos, double value) {

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public double valueAlt() {
         return this.value;
      }
   }
}
