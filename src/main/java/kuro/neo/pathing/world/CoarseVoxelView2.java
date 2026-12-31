package kuro.neo.pathing.world;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.Stance;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;

public final class CoarseVoxelView2 {
   public static final int sa = 4096;

   @NotNull
   public static final double[] compute(@NotNull VoxelShape voxelShape) {
      Intrinsics.checkNotNullParameter(voxelShape, "");
      List list = voxelShape.getBoundingBoxes();
      Intrinsics.checkNotNullExpressionValue(list, "");
      List list2 = (List)list;
      double[] dValArr = new double[list2.size() * 6];
      Iterator iter = list2.iterator();
      int num = 0;

      while (iter.hasNext()) {
         int num2 = num++;
         Box box = (Box)iter.next();
         Intrinsics.checkNotNullExpressionValue(box, "");
         dValArr[6 * num2] = box.minX;
         dValArr[6 * num2 + 1] = box.minY;
         dValArr[6 * num2 + 2] = box.minZ;
         dValArr[6 * num2 + 3] = box.maxX;
         dValArr[6 * num2 + 4] = box.maxY;
         dValArr[6 * num2 + 5] = box.maxZ;
      }

      return dValArr;
   }

   public static final boolean matches(@NotNull CoarseVoxelView arg, @NotNull Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      return arg.compute((int)Math.floor(vec3d.x), (int)Math.floor(vec3d.y), (int)Math.floor(vec3d.z)) == Medium.tA;
   }

   public static final boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.computeDoubleAlt(i, j - 1, k) != null && arg.computeNext(i, j, k).checkEx() && arg.computeNext(i, j + 1, k).checkEx();
   }

   @NotNull
   public static final HorizontalPoint2 compute(@NotNull Stance arg, @NotNull CoarseVoxelView arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (Footing.sz.matches(arg2, arg.getIntExtra(), arg.getIntSub(), arg.getInt())) {
         HorizontalPoint2 horizontalPoint2 = Footing.compute(Footing.sz, arg2, arg, null, 4, null);
         if (horizontalPoint2 != null) {
            HorizontalPoint2 horizontalPoint22 = horizontalPoint2;
            boolean flag = false;
            return horizontalPoint22;
         }
      }

      return new HorizontalPoint2(
         arg.getIntExtra() + 0.5, arg.getIntSub() + arg2.computeDouble(arg.getIntExtra(), arg.getIntSub() - 1, arg.getInt()), arg.getInt() + 0.5
      );
   }
}
