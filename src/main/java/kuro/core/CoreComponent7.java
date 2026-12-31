package kuro.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoreComponent7 {
   public static final <T> T computeObject(
      @NotNull Box box,
      @NotNull Function6<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> function6
   ) {
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(function6, "");
      boolean flag = false;
      return (T)function6.invoke(
         MathHelper.floor(box.minX - 1.0E-7) - 1,
         MathHelper.floor(box.minY - 1.0E-7) - 1,
         MathHelper.floor(box.minZ - 1.0E-7) - 1,
         MathHelper.floor(box.maxX + 1.0E-7) + 1,
         MathHelper.floor(box.maxY + 1.0E-7) + 1,
         MathHelper.floor(box.maxZ + 1.0E-7) + 1
      );
   }

   public static final void apply(@NotNull Box box, @NotNull Function1<? super BlockPos, Unit> function1) {
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag = false;
      Box box2 = box;
      boolean flag2 = false;
      int num = MathHelper.floor(box2.minX - 1.0E-7) - 1;
      int num2 = MathHelper.floor(box2.minY - 1.0E-7) - 1;
      int num3 = MathHelper.floor(box2.minZ - 1.0E-7) - 1;
      int num4 = MathHelper.floor(box2.maxX + 1.0E-7) + 1;
      int num5 = MathHelper.floor(box2.maxY + 1.0E-7) + 1;
      int num6 = MathHelper.floor(box2.maxZ + 1.0E-7) + 1;
      int num7 = num5;
      int num8 = num4;
      int num9 = num3;
      int num10 = num2;
      int num11 = num;
      boolean flag3 = false;
      Mutable mutPos = new Mutable();
      int num12 = num10;
      if (num12 <= num7) {
         while (true) {
            int num13 = num9;
            if (num13 <= num6) {
               while (true) {
                  int num14 = num11;
                  if (num14 <= num8) {
                     while (true) {
                        Mutable mutPos2 = mutPos.set(num14, num12, num13);
                        Intrinsics.checkNotNullExpressionValue(mutPos2, "");
                        function1.invoke(mutPos2);
                        if (num14 == num8) {
                           break;
                        }

                        num14++;
                     }
                  }

                  if (num13 == num6) {
                     break;
                  }

                  num13++;
               }
            }

            if (num12 == num7) {
               break;
            }

            num12++;
         }
      }
   }

   @Nullable
   public static final BlockPos computeBlockPos(@NotNull Box box, @NotNull Vec3d vec3d, @NotNull Function1<? super BlockPos, Boolean> function1) {
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag = false;
      BlockPos blockPos = null;
      double dVal = 0.0;
      dVal = Double.MAX_VALUE;
      Box box2 = box;
      boolean flag2 = false;
      Box box3 = box2;
      boolean flag3 = false;
      int num = MathHelper.floor(box3.minX - 1.0E-7) - 1;
      int num2 = MathHelper.floor(box3.minY - 1.0E-7) - 1;
      int num3 = MathHelper.floor(box3.minZ - 1.0E-7) - 1;
      int num4 = MathHelper.floor(box3.maxX + 1.0E-7) + 1;
      int num5 = MathHelper.floor(box3.maxY + 1.0E-7) + 1;
      int num6 = MathHelper.floor(box3.maxZ + 1.0E-7) + 1;
      int num7 = num5;
      int num8 = num4;
      int num9 = num3;
      int num10 = num2;
      int num11 = num;
      boolean flag4 = false;
      Mutable mutPos = new Mutable();
      int num12 = num10;
      if (num12 <= num7) {
         while (true) {
            int num13 = num9;
            if (num13 <= num6) {
               while (true) {
                  int num14 = num11;
                  if (num14 <= num8) {
                     while (true) {
                        Mutable mutPos2 = mutPos.set(num14, num12, num13);
                        Intrinsics.checkNotNullExpressionValue(mutPos2, "");
                        BlockPos blockPos2 = (BlockPos)mutPos2;
                        boolean flag5 = false;
                        if ((Boolean)function1.invoke(blockPos2)) {
                           BlockPos blockPos3 = blockPos2.toImmutable();
                           Intrinsics.checkNotNullExpressionValue(blockPos3, "");
                           BlockPos blockPos4 = blockPos3;
                           double dVal2 = blockPos4.getSquaredDistance((Position)vec3d);
                           if (dVal2 < dVal || dVal2 == dVal && (blockPos == null || blockPos.compareTo((Vec3i)blockPos4) < 0)) {
                              blockPos = blockPos4;
                              dVal = dVal2;
                           }
                        }

                        if (num14 == num8) {
                           break;
                        }

                        num14++;
                     }
                  }

                  if (num13 == num6) {
                     break;
                  }

                  num13++;
               }
            }

            if (num12 == num7) {
               break;
            }

            num12++;
         }
      }

      return blockPos;
   }
}
