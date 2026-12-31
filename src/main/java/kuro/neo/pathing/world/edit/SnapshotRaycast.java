package kuro.neo.pathing.world.edit;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.snapshot.EditableEnvironment;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SnapshotRaycast {
   @NotNull
   public static final SnapshotRaycast uq = new SnapshotRaycast();

   @Nullable
   public final BlockHitResult computeBlockHitResult(@NotNull EditableEnvironment arg, @NotNull Vec3d vec3d, @NotNull Vec3d vec3d2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(vec3d2, "");
      if (Intrinsics.areEqual(vec3d, vec3d2)) {
         return null;
      }

      double dVal = MathHelper.lerp(-1.0E-7, vec3d2.x, vec3d.x);
      double dVal2 = MathHelper.lerp(-1.0E-7, vec3d2.y, vec3d.y);
      double dVal3 = MathHelper.lerp(-1.0E-7, vec3d2.z, vec3d.z);
      double dVal4 = MathHelper.lerp(-1.0E-7, vec3d.x, vec3d2.x);
      double dVal5 = MathHelper.lerp(-1.0E-7, vec3d.y, vec3d2.y);
      double dVal6 = MathHelper.lerp(-1.0E-7, vec3d.z, vec3d2.z);
      int num = MathHelper.floor(dVal4);
      int num2 = MathHelper.floor(dVal5);
      int num3 = MathHelper.floor(dVal6);
      BlockHitResult blockHitResult = this.computeBlockHitResult(arg, num, num2, num3, vec3d, vec3d2);
      if (blockHitResult != null) {
         BlockHitResult blockHitResult2 = blockHitResult;
         boolean flag = false;
         return blockHitResult2;
      }

      double dVal7 = dVal - dVal4;
      double dVal8 = dVal2 - dVal5;
      double dVal9 = dVal3 - dVal6;
      int num4 = MathHelper.sign(dVal7);
      int num5 = MathHelper.sign(dVal8);
      int num6 = MathHelper.sign(dVal9);
      double dVal10 = num4 == 0 ? Double.MAX_VALUE : num4 / dVal7;
      double dVal11 = num5 == 0 ? Double.MAX_VALUE : num5 / dVal8;
      double dVal12 = num6 == 0 ? Double.MAX_VALUE : num6 / dVal9;
      double dVal13 = dVal10 * (num4 > 0 ? 1.0 - MathHelper.fractionalPart(dVal4) : MathHelper.fractionalPart(dVal4));
      double dVal14 = dVal11 * (num5 > 0 ? 1.0 - MathHelper.fractionalPart(dVal5) : MathHelper.fractionalPart(dVal5));
      double dVal15 = dVal12 * (num6 > 0 ? 1.0 - MathHelper.fractionalPart(dVal6) : MathHelper.fractionalPart(dVal6));

      while (dVal13 <= 1.0 || dVal14 <= 1.0 || dVal15 <= 1.0) {
         if (dVal13 < dVal14) {
            if (dVal13 < dVal15) {
               num += num4;
               dVal13 += dVal10;
            } else {
               num3 += num6;
               dVal15 += dVal12;
            }
         } else if (dVal14 < dVal15) {
            num2 += num5;
            dVal14 += dVal11;
         } else {
            num3 += num6;
            dVal15 += dVal12;
         }

         BlockHitResult blockHitResult3 = this.computeBlockHitResult(arg, num, num2, num3, vec3d, vec3d2);
         if (blockHitResult3 != null) {
            BlockHitResult blockHitResult4 = blockHitResult3;
            boolean flag2 = false;
            return blockHitResult4;
         }
      }

      return null;
   }

   public final BlockHitResult computeBlockHitResult(EditableEnvironment arg, int i, int j, int k, Vec3d vec3d, Vec3d vec3d2) {
      VoxelShape voxelShape;
      label15: {
         SnapshotBlockPhysics snapshotBlockPhysics = arg.computeAlt(i, j, k);
         if (snapshotBlockPhysics != null) {
            voxelShape = snapshotBlockPhysics.getVoxelShapeAlt();
            if (voxelShape != null) {
               break label15;
            }
         }

         voxelShape = VoxelShapes.fullCube();
         Intrinsics.checkNotNullExpressionValue(voxelShape, "");
      }

      VoxelShape voxelShape2 = voxelShape;
      return voxelShape2.isEmpty() ? null : voxelShape2.raycast(vec3d, vec3d2, new BlockPos(i, j, k));
   }
}
