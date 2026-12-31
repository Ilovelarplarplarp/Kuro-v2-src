package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.InputTape;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.physics.SimulationEnvironment;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import kuro.neo.pathing.rollout.TrajectoryRolloutEngine;
import kuro.neo.pathing.rollout.TrajectoryRolloutTermination;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TrajectoryPlan {
   @Nullable
   public static final Integer computeInteger(@NotNull TrajectoryPlan2 arg, @NotNull SimulationEnvironment arg2, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (i >= arg.getListMain().size()) {
         return null;
      }

      MovementSimulationState movementSimulationState = i == 0 ? arg.getNext() : arg.getListMain().get(i - 1).getAlt();
      List list = arg.getListMain().subList(i, arg.getListMain().size());
      TrajectoryRolloutEngine trajectoryRolloutEngine = TrajectoryRolloutEngine.REF;
      PlayerPhysicsProfile playerPhysicsProfile = arg.getAlt();
      Iterable items = list;
      SimulationEnvironment simulationEnvironment = arg2;
      PlayerPhysicsProfile playerPhysicsProfile2 = playerPhysicsProfile;
      MovementSimulationState movementSimulationState2 = movementSimulationState;
      TrajectoryRolloutEngine trajectoryRolloutEngine2 = trajectoryRolloutEngine;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj;
         ArrayList list3 = list2;
         boolean flag3 = false;
         list3.add(simulatedTrajectoryFrame.get());
      }

      List list4 = list2;
      Iterable items3 = list4;
      TrajectoryRollout trajectoryRollout = TrajectoryRolloutEngine.compute(trajectoryRolloutEngine2, movementSimulationState2, playerPhysicsProfile2, simulationEnvironment, new InputTape(items3), list.size(), null, null, 96, null);
      TrajectoryRolloutTermination trajectoryRolloutTermination = trajectoryRollout.getNext();
      TrajectoryRolloutTermination.Rejected rejected = trajectoryRolloutTermination instanceof TrajectoryRolloutTermination.Rejected
         ? (TrajectoryRolloutTermination.Rejected)trajectoryRolloutTermination
         : null;
      Integer numObj;
      if ((trajectoryRolloutTermination instanceof TrajectoryRolloutTermination.Rejected ? (TrajectoryRolloutTermination.Rejected)trajectoryRolloutTermination : null) != null) {
         TrajectoryRolloutTermination.Rejected rejected2 = rejected;
         boolean flag4 = false;
         numObj = i + rejected2.getIntAlt();
      } else {
         numObj = null;
      }

      return numObj;
   }

   public static final boolean matches(@NotNull TrajectoryPlan2 arg, @NotNull SimulationEnvironment arg2, int i, int j) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      int num = Math.min(j, arg.getListMain().size());
      if (i >= num) {
         return true;
      }

      MovementSimulationState movementSimulationState = i == 0 ? arg.getNext() : arg.getListMain().get(i - 1).getAlt();
      List list = arg.getListMain().subList(i, num);
      TrajectoryRolloutEngine trajectoryRolloutEngine = TrajectoryRolloutEngine.REF;
      PlayerPhysicsProfile playerPhysicsProfile = arg.getAlt();
      Iterable items = list;
      SimulationEnvironment simulationEnvironment = arg2;
      PlayerPhysicsProfile playerPhysicsProfile2 = playerPhysicsProfile;
      MovementSimulationState movementSimulationState2 = movementSimulationState;
      TrajectoryRolloutEngine trajectoryRolloutEngine2 = trajectoryRolloutEngine;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      int num2 = 0;

      for (Object obj : items2) {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj;
         ArrayList list3 = list2;
         boolean flag2 = false;
         list3.add(simulatedTrajectoryFrame.get());
      }

      List list4 = list2;
      Iterable items3 = list4;
      TrajectoryRollout trajectoryRollout = TrajectoryRolloutEngine.compute(trajectoryRolloutEngine2, movementSimulationState2, playerPhysicsProfile2, simulationEnvironment, new InputTape(items3), list.size(), null, null, 96, null);
      if (trajectoryRollout.check() && trajectoryRollout.getListNext().size() == list.size()) {
         items = (Iterable)CollectionsKt.getIndices(trajectoryRollout.getListNext());
         flag = false;
         boolean flag3;
         if (items instanceof Collection && ((Collection)items).isEmpty()) {
            flag3 = true;
         } else {
            Iterator iter = items.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag3 = true;
                  break;
               }

               int num3 = ((IntIterator)iter).nextInt();
               num2 = num3;
               boolean flag4 = false;
               MovementSimulationState movementSimulationState3 = trajectoryRollout.getListNext().get(num2).getAlt();
               MovementSimulationState movementSimulationState4 = ((SimulatedTrajectoryFrame)list.get(num2)).getAlt();
               if (!Intrinsics.areEqual(movementSimulationState3.getVec3d(), movementSimulationState4.getVec3d())
                  || !Intrinsics.areEqual(movementSimulationState3.getVec3dNext(), movementSimulationState4.getVec3dNext())
                  || movementSimulationState3.checkNext() != movementSimulationState4.checkNext()) {
                  flag3 = false;
                  break;
               }
            }
         }

         if (flag3) {
            return true;
         }
      }

      return false;
   }
}
