package kuro.neo.pathing.actions;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.launch.BallisticProfile;
import kuro.neo.pathing.launch.LaunchSolution;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class DecisionContext {
   public static final int COUNT = 8;
   public static final double VALUE = 1.0;

   public static final int computeInt(@NotNull DecisionContext2 arg, @NotNull LaunchSolution arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return BallisticProfile.REF
         .get()
         .computeInt(
            computeDoubleAlt(arg),
            arg2.getDoubleEx() - computeDouble(arg, arg.getAlt().getAlt().getVec3d().x, arg.getAlt().getAlt().getVec3d().z),
            arg2.checkAlt(),
            8
         );
   }

   public static final double computeDoubleAlt(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Vec3d vec = arg.getAlt().getAlt().getVec3dNext();
      return RangesKt.coerceAtLeast(
         computeDouble(arg, arg.getNext().getSub().getIntExtra() + 0.5 + vec.x, arg.getNext().getSub().getInt() + 0.5 + vec.z), 0.0
      );
   }

   public static final double computeDouble(DecisionContext2 arg, double d, double e) {
      return HorizontalPoint3.computeDouble(HorizontalPoint3.compute(arg.getNext().getSub()), HorizontalPoint3.compute(arg.getNext().getCore()), d, e);
   }

   public static final double computeDouble(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return Math.max(arg.getAlt().getDouble(), BallisticProfile.REF.get().computeDouble(true));
   }

   public static final double computeDouble(@NotNull DecisionContext2 arg, @NotNull LaunchSolution arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (arg.getMain()
         .computeNext(arg.getNext().getCore().getIntExtra(), arg.getNext().getCore().getIntSub() - 1, arg.getNext().getCore().getInt())
         .checkAux()) {
         return 0.0;
      }

      double dVal = arg.getSub()
         .computeDouble(
            arg.getMain().computeCore(arg.getNext().getCore().getIntExtra(), arg.getNext().getCore().getIntSub() - 1, arg.getNext().getCore().getInt())
         );
      if (dVal <= 0.0) {
         return 1.0;
      }

      double dVal2 = arg.getNext().getCore().getIntSub() - arg.getNext().getSub().getIntSub();
      double dVal3 = arg2.computeDouble(dVal2);
      double dVal4 = dVal - 1.0;
      return RangesKt.coerceIn((dVal3 - dVal4) / 1.0, 0.0, 1.0);
   }
}
