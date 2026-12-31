package kuro.neo.pathing.physics;

import it.unimi.dsi.fastutil.doubles.DoubleList;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jetbrains.annotations.NotNull;

public final class BlockCollisions {
   @NotNull
   public static final BlockCollisions.Companion REF = new BlockCollisions.Companion();
   public int count;
   @NotNull
   public int[] countArray = new int[48];
   @NotNull
   public VoxelShape[] voxelShapeArray = new VoxelShape[16];
   @Deprecated
   public static final int COUNT = 16;

   public final boolean check() {
      return this.count == 0;
   }

   public final void update() {
      int num = 0;

      for (int num2 = this.count; num < num2; num++) {
         this.voxelShapeArray[num] = null;
      }

      this.count = 0;
   }

   public final void apply(int i, int j, int k, @NotNull VoxelShape voxelShape) {
      Intrinsics.checkNotNullParameter(voxelShape, "");
      if (this.count == this.voxelShapeArray.length) {
         Object[] objArr = Arrays.copyOf(this.voxelShapeArray, this.count * 2);
         Intrinsics.checkNotNullExpressionValue(objArr, "");
         this.voxelShapeArray = (VoxelShape[])objArr;
         int[] numArr = Arrays.copyOf(this.countArray, this.count * 6);
         Intrinsics.checkNotNullExpressionValue(numArr, "");
         this.countArray = numArr;
      }

      this.countArray[this.count * 3] = i;
      this.countArray[this.count * 3 + 1] = j;
      this.countArray[this.count * 3 + 2] = k;
      this.voxelShapeArray[this.count] = voxelShape == VoxelShapes.fullCube() ? null : voxelShape.offset(i, j, k);
      int num = this.count++;
   }

   public final double computeDouble(@NotNull Axis axis, @NotNull Box box, double d) {
      Intrinsics.checkNotNullParameter(axis, "");
      Intrinsics.checkNotNullParameter(box, "");
      double dVal = d;
      int num = 0;

      for (int num2 = this.count; num < num2; num++) {
         if (Math.abs(dVal) < 1.0E-7) {
            return 0.0;
         }

         VoxelShape voxelShape2 = this.voxelShapeArray[num];
         dVal = voxelShape2 != null
            ? voxelShape2.calculateMaxDistance(axis, box, dVal)
            : this.computeDouble(axis, box, dVal, this.countArray[num * 3], this.countArray[num * 3 + 1], this.countArray[num * 3 + 2]);
      }

      return dVal;
   }

   @NotNull
   public final float[] compute(double d, float f, float g) {
      HashSet set = new HashSet(4);
      int num = 0;

      for (int num2 = this.count; num < num2; num++) {
         VoxelShape voxelShape2 = this.voxelShapeArray[num];
         if (voxelShape2 == null) {
            double dVal = this.countArray[num * 3 + 1];
            if (matches(d, g, f, set, dVal)) {
               matches(d, g, f, set, dVal + 1.0);
            }
         } else {
            DoubleList doubleList = voxelShape2.getPointPositions(Axis.Y);
            Intrinsics.checkNotNullExpressionValue(doubleList, "");
            DoubleList doubleList2 = doubleList;
            int num3 = 0;
            int num4 = doubleList2.size();

            while (num3 < num4 && matches(d, g, f, set, doubleList2.getDouble(num3))) {
               num3++;
            }
         }
      }

      return CollectionsKt.toFloatArray(CollectionsKt.sorted(set));
   }

   public final double computeDouble(Axis axis, Box box, double d, int i, int j, int k) {
      boolean flag = switch (axis) {
         case X -> this.matches(box.minY, box.maxY, j) && this.matches(box.minZ, box.maxZ, k);
         case Y -> this.matches(box.minX, box.maxX, i) && this.matches(box.minZ, box.maxZ, k);
         case Z -> this.matches(box.minX, box.maxX, i) && this.matches(box.minY, box.maxY, j);
         default -> throw new NoWhenBranchMatchedException();
      };
      if (!flag) {
         return d;
      }

      double dVal = axis.choose(i, j, k);
      if (d > 0.0) {
         double dVal2 = box.getMax(axis);
         if (!(dVal2 - 1.0E-7 < dVal)) {
            return d;
         }

         double dVal3 = dVal - dVal2;
         return dVal3 >= -1.0E-7 ? Math.min(d, dVal3) : d;
      } else if (d < 0.0) {
         double dVal4 = box.getMin(axis);
         if (dVal4 + 1.0E-7 < dVal + 1.0) {
            return d;
         }

         double dVal5 = dVal + 1.0 - dVal4;
         return dVal5 <= 1.0E-7 ? Math.max(d, dVal5) : d;
      } else {
         return d;
      }
   }

   public final boolean matches(double d, double e, int i) {
      return d + 1.0E-7 < i + 1.0 && !(e - 1.0E-7 < i);
   }

   public static final boolean matches(double d, float f, float g, HashSet<Float> hashSet, double e) {
      float fVal = (float)(e - d);
      if (fVal < 0.0F || fVal == f) {
         return true;
      }

      if (fVal > g) {
         return false;
      }

      hashSet.add(fVal);
      return true;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
