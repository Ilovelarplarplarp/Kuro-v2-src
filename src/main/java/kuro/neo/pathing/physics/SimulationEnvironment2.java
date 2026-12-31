package kuro.neo.pathing.physics;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos.Mutable;
import org.jetbrains.annotations.NotNull;

public final class SimulationEnvironment2 {
   public static final boolean matches(@NotNull SimulationEnvironment arg, @NotNull MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (arg2.checkNext()) {
         return false;
      }

      Box box = arg2.getBox().contract(1.0E-5F);
      Intrinsics.checkNotNullExpressionValue(box, "");
      Box box2 = box;
      int num = MathHelper.floor(box2.minX);
      int num2 = MathHelper.floor(box2.minY);
      int num3 = MathHelper.floor(box2.minZ);
      int num4 = MathHelper.floor(box2.maxX);
      int num5 = MathHelper.floor(box2.maxY);
      int num6 = MathHelper.floor(box2.maxZ);
      if (!arg.matchesMain(num, num2, num3, num4, num5, num6)) {
         return false;
      }

      double dVal = 0.4375 + (box2.getLengthX() + 2.0E-5F) / 2.0;
      Mutable mutPos = new Mutable();
      int num7 = num2;
      if (num7 <= num5) {
         while (true) {
            int num8 = num;
            if (num8 <= num4) {
               while (true) {
                  int num9 = num3;
                  if (num9 <= num6) {
                     while (true) {
                        if (!(arg2.getVec3d().y > num7 + 0.9375 - 1.0E-7)
                           && (!(Math.abs(num8 + 0.5 - arg2.getVec3d().x) + 1.0E-7 <= dVal) || !(Math.abs(num9 + 0.5 - arg2.getVec3d().z) + 1.0E-7 <= dVal))) {
                           Mutable mutPos2 = mutPos.set(num8, num7, num9);
                           Intrinsics.checkNotNullExpressionValue(mutPos2, "");
                           if (arg.matchesCore((BlockPos)mutPos2)) {
                              return true;
                           }
                        }

                        if (num9 == num6) {
                           break;
                        }

                        num9++;
                     }
                  }

                  if (num8 == num4) {
                     break;
                  }

                  num8++;
               }
            }

            if (num7 == num5) {
               break;
            }

            num7++;
         }
      }

      return false;
   }
}
