package kuro.module.combat.crystal;

import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record CrystalData(
   CrystalMode ref,
   BlockPos blockPos,
   BlockHitResult blockHitResult,
   Vec3d vec3d,
   Vec3d vec3dAlt,
   EndCrystalEntity endCrystalEntity,
   float amount,
   float amountAlt,
   double value,
   double valueAlt
) {

   public float amountAltAlt() {
      return this.amount / 85.0F;
   }

   public boolean check() {
      return this.ref == CrystalMode.REF;
   }

   public boolean checkAlt() {
      return this.ref == CrystalMode.REFNext || this.ref == CrystalMode.REFMain;
   }

   public Direction getDirection() {
      return this.blockHitResult == null ? null : this.blockHitResult.getSide();
   }

   public CrystalMode refAlt() {
      return this.ref;
   }

   public BlockPos blockPosAlt() {
      return this.blockPos;
   }

   public BlockHitResult blockHitResultAlt() {
      return this.blockHitResult;
   }

   public Vec3d vec3dAltAlt() {
      return this.vec3d;
   }

   public Vec3d getVec3d() {
      return this.vec3dAlt;
   }

   public EndCrystalEntity endCrystalEntityAlt() {
      return this.endCrystalEntity;
   }

   public float getFloatAlt() {
      return this.amount;
   }

   public float getFloat() {
      return this.amountAlt;
   }

   public double valueAltAlt() {
      return this.value;
   }

   public double getDouble() {
      return this.valueAlt;
   }
}
