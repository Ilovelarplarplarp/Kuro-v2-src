package kuro.neo.pathing.physics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.coarse.ValueField;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.Medium;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MovementSimulationState2 {
   @NotNull
   public static final List<Pair<Integer, Integer>> fi;
   public static final double fj = 0.05;

   public static final int computeIntAlt(@NotNull MovementSimulationState arg, @NotNull List<SimulatedTrajectoryFrame> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      boolean flag = arg.check_13();
      int num = 0;
      Iterator iter = list.iterator();

      while (iter.hasNext()) {
         MovementSimulationState movementSimulationState = ((SimulatedTrajectoryFrame)iter.next()).getNext();
         if (movementSimulationState.check_13() && !flag) {
            num++;
         }

         flag = movementSimulationState.check_13();
      }

      return num;
   }

   public static final int computeInt(@NotNull MovementSimulationState arg, @NotNull List<SimulatedTrajectoryFrame> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      MovementSimulationState movementSimulationState = arg;
      int num = 0;

      for (SimulatedTrajectoryFrame simulatedTrajectoryFrame : list) {
         MovementSimulationInput movementSimulationInput = simulatedTrajectoryFrame.getMain();
         MovementSimulationState movementSimulationState2 = simulatedTrajectoryFrame.getNext();
         if (movementSimulationInput.checkCore() && movementSimulationState.checkNext() && !movementSimulationState.checkExtra() && !movementSimulationState2.checkNext() && movementSimulationState2.getVec3dNext().y > 0.0) {
            num++;
         }

         movementSimulationState = movementSimulationState2;
      }

      return num;
   }

   public static final int computeInt(@Nullable MovementSimulationInput arg, @NotNull List<SimulatedTrajectoryFrame> list) {
      Intrinsics.checkNotNullParameter(list, "");
      MovementSimulationInput movementSimulationInput = arg;
      int num = 0;
      Iterator iter = list.iterator();

      while (iter.hasNext()) {
         MovementSimulationInput movementSimulationInput2 = ((SimulatedTrajectoryFrame)iter.next()).getMain();
         if (movementSimulationInput != null && !Intrinsics.areEqual(movementSimulationInput, movementSimulationInput2)) {
            num++;
         }

         movementSimulationInput = movementSimulationInput2;
      }

      return num;
   }

   @Nullable
   public static final Integer computeInteger(@NotNull TrajectoryDiagnostic arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDiagnostic trajectoryDiagnostic = arg;
      return !(trajectoryDiagnostic instanceof TrajectoryDiagnostic.FellBelowRoute)
            && !(trajectoryDiagnostic instanceof TrajectoryDiagnostic.HorizontalCollision)
            && !(trajectoryDiagnostic instanceof TrajectoryDiagnostic.UnsupportedPhysics)
         ? null
         : arg.getIntNext();
   }

   @NotNull
   public static final Stance compute(@NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return Stance.REF.compute(arg.getVec3d(), arg.checkNext());
   }

   @NotNull
   public static final Stance compute(@NotNull CoarseVoxelView arg, @NotNull MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Stance stance = computeAlt(arg, arg2);
      if (stance == null) {
         stance = compute(arg2);
      }

      return stance;
   }

   @Nullable
   public static final Stance computeAlt(@NotNull CoarseVoxelView arg, @NotNull MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Stance stance = compute(arg2);
      if (!arg2.checkNext()
         && arg.compute(stance.getIntExtra(), stance.getIntSub(), stance.getInt()) != Medium.tB
         && arg.compute(stance.getIntExtra(), stance.getIntSub() + 1, stance.getInt()) == Medium.tB) {
         return stance.computeAlt(0, 1, 0);
      }

      if (arg2.checkNext() && Footing.sz.matches(arg, stance.getIntExtra(), stance.getIntSub(), stance.getInt())) {
         double dVal = arg2.getVec3d().x;
         double dVal2 = arg2.getVec3d().z;
         if (Footing.sz.compute(arg, stance).computeDoubleAlt(dVal, dVal2) != null) {
            return stance;
         }

         for (Pair pair : fi) {
            int num = ((Number)pair.component1()).intValue();
            int num2 = ((Number)pair.component2()).intValue();
            Stance stance2 = stance.computeAlt(num, 0, num2);
            if (Footing.sz.compute(arg, stance2).computeDoubleAlt(dVal, dVal2) != null) {
               return stance2;
            }
         }

         return null;
      } else {
         return stance;
      }
   }

   public static final boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2, @NotNull MovementSimulationState arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      return !Footing.sz.matches(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())
         || Footing.sz.compute(arg, arg2).computeDoubleAlt(arg3.getVec3d().x, arg3.getVec3d().z) != null;
   }

   public static final boolean matches(@NotNull ValueField arg, @NotNull MovementSimulationState arg2, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Stance stance = compute(arg2);
      return arg2.checkExtra() && stance.getIntSub() == i && arg.matchesAlt(stance) && arg.matches(stance);
   }

   public static final boolean matches(@NotNull MovementSimulationState arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (!arg.checkNext()) {
         return true;
      }

      double dVal = 0.6875000119209289;
      return Math.abs(arg.getVec3d().x - arg2.getIntExtra() - 0.5) < dVal
         && Math.abs(arg.getVec3d().z - arg2.getInt() - 0.5) < dVal
         && arg.getVec3d().y < arg2.getIntSub() + 0.25;
   }

   @NotNull
   public static final List<Stance> computeList(@NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Stance stance = compute(arg);
      double dVal = arg.getVec3d().x;
      double dVal2 = arg.getVec3d().z;
      double dVal3 = 0.3F;
      ArrayList list2 = new ArrayList(3);
      int num = (int)Math.floor(dVal - dVal3);
      int num2 = (int)Math.floor(dVal + dVal3);
      if (num <= num2) {
         while (true) {
            int num3 = (int)Math.floor(dVal2 - dVal3);
            int num4 = (int)Math.floor(dVal2 + dVal3);
            if (num3 <= num4) {
               while (true) {
                  if (num != stance.getIntExtra() || num3 != stance.getInt()) {
                     list2.add(new Stance(num, stance.getIntSub(), num3));
                  }

                  if (num3 == num4) {
                     break;
                  }

                  num3++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      Iterable items = list2;
      boolean flag = false;
      return CollectionsKt.sortedWith(items, new MovementSimulationState2$Part(dVal, dVal2));
   }

   @Nullable
   public static final Stance computeAlt(@NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!arg.checkNext()) {
         return null;
      }

      BlockPos blockPos = arg.getBlockPosAlt();
      if (blockPos == null) {
         return null;
      }

      BlockPos blockPos2 = blockPos;
      Stance stance = Stance.REF.compute(arg.getVec3d(), true);
      return blockPos2.getX() == stance.getIntExtra() && blockPos2.getZ() == stance.getInt() ? null : new Stance(blockPos2.getX(), blockPos2.getY() + 1, blockPos2.getZ());
   }

   static {
      Pair[] pairArr = new Pair[]{TuplesKt.to(1, 0), TuplesKt.to(-1, 0), TuplesKt.to(0, 1), TuplesKt.to(0, -1)};
      fi = CollectionsKt.listOf(pairArr);
   }
}
