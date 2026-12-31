package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.coarse.SpeedClass;
import kuro.neo.pathing.coarse.ValueField;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class ValueAnchor2 {
   public static final int kn = 3;

   public static final double computeDouble(@NotNull ValueAnchor3 arg, double d, double e) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getInt() + d + e;
   }

   public static double computeDouble(ValueAnchor3 arg, double d, double e, int i, Object object) {
      if ((i & 2) != 0) {
         e = 0.0;
      }

      return computeDouble(arg, d, e);
   }

   public static final double computeDouble(@NotNull ValueField arg, @NotNull ValueAnchor3 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.computeDouble(arg2.getMain(), SpeedClass.REF.compute(arg2.getDouble()));
   }

   @NotNull
   public static final List<Vec3d> computeList(@NotNull SearchProbe arg, @NotNull List<SimulatedTrajectoryFrame> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      if ((arg.checkSub() || arg.checkExtra()) && list.size() > 4) {
         ArrayList list2 = new ArrayList(list.size() / 3 + 1);
         IntProgression intProgression = RangesKt.step((IntProgression)RangesKt.until(3, list.size() - 1), 3);
         int num = intProgression.getFirst();
         int num2 = intProgression.getLast();
         int num3 = intProgression.getStep();
         if (num3 > 0 && num <= num2 || num3 < 0 && num2 <= num) {
            while (true) {
               list2.add(((SimulatedTrajectoryFrame)list.get(num)).getAlt().getVec3d());
               if (num == num2) {
                  break;
               }

               num += num3;
            }
         }

         return list2;
      } else {
         return CollectionsKt.emptyList();
      }
   }
}
