package kuro.neo.pathing.rollout;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.physics.BlockUse;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulator;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.physics.RefusedUseException;
import kuro.neo.pathing.physics.SimulationEnvironment;
import kuro.neo.pathing.physics.SimulationEnvironmentException;
import kuro.neo.pathing.physics.SnapshotSectionUnavailableException;
import kuro.neo.pathing.world.edit.DoorRules;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.EditableEnvironment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TrajectoryRolloutEngine {
   @NotNull
   public static final TrajectoryRolloutEngine REF = new TrajectoryRolloutEngine();

   @NotNull
   public final TrajectoryRollout compute(
      @NotNull MovementSimulationState arg,
      @NotNull PlayerPhysicsProfile arg2,
      @NotNull SimulationEnvironment arg3,
      @NotNull ControlProgram arg4,
      int i,
      @NotNull List<? extends List<SimulatedTrajectoryFrame>> list,
      @Nullable Function1<? super SimulatedTrajectoryFrame, Boolean> function1
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(list, "");
      if (i < 0) {
         boolean flag = false;
         String str = "frameCount must be non-negative";
         throw new IllegalArgumentException(str.toString());
      }

      MovementSimulator movementSimulator = null;
      List list2 = list;
      ArrayList list3 = new ArrayList(i);
      MovementSimulationState movementSimulationState = null;
      movementSimulationState = arg;
      SimulationEnvironment simulationEnvironment = null;
      simulationEnvironment = arg3;
      ArrayList list4 = new ArrayList();
      int num = 0;

      BlockUse blockUse;
      while (true) {
         label173: {
            if (num < i) {
               MovementSimulationInput movementSimulationInput = null;
               movementSimulationInput = arg4.input(num, movementSimulationState);
               BlockUse blockUse2 = movementSimulationInput.getExtra();
               if (blockUse2 != null) {
                  blockUse = blockUse2;
                  boolean flag2 = false;
                  SimulationEnvironment simulationEnvironment2 = simulationEnvironment;
                  EditableEnvironment editableEnvironment = simulationEnvironment2 instanceof EditableEnvironment ? (EditableEnvironment)simulationEnvironment2 : null;
                  if (editableEnvironment == null) {
                     break;
                  }

                  EditableEnvironment editableEnvironment2 = editableEnvironment;
                  boolean flag3 = false;
                  List list5 = DoorRules.tZ.computeList(editableEnvironment2, movementSimulationState, arg2, blockUse);
                  if (list5 == null) {
                     break;
                  }

                  List list6 = list5;
                  if (!list6.isEmpty()) {
                     simulationEnvironment = editableEnvironment.compute(list6);
                     Iterable items = list6;
                     Collection coll = list4;
                     boolean flag4 = false;

                     for (Object obj : items) {
                        CellEdit cellEdit = (CellEdit)obj;
                        Collection coll2 = coll;
                        boolean flag5 = false;
                        coll2.add(new FrameEdit(num, cellEdit));
                     }

                     if (movementSimulator != null) {
                        movementSimulator = new MovementSimulator(arg2, simulationEnvironment, movementSimulationState);
                     }
                  }
               }

               if (!list2.isEmpty()) {
                  Iterable items2 = list2;
                  boolean flag6 = false;
                  Iterable items3 = items2;
                  ArrayList list7 = new ArrayList();
                  boolean flag7 = false;

                  for (Object obj2 : items3) {
                     List list8 = (List)obj2;
                     boolean flag8 = false;
                     if (num < list8.size() && REF.matches(((SimulatedTrajectoryFrame)list8.get(num)).get(), movementSimulationInput)) {
                        list7.add(obj2);
                     }
                  }

                  list2 = list7;
                  List list9 = (List)CollectionsKt.firstOrNull(list2);
                  SimulatedTrajectoryFrame simulatedTrajectoryFrame = list9 != null ? (SimulatedTrajectoryFrame)list9.get(num) : null;
                  if (simulatedTrajectoryFrame != null) {
                     SimulatedTrajectoryFrame simulatedTrajectoryFrame2;
                     if (Intrinsics.areEqual(simulatedTrajectoryFrame.get(), movementSimulationInput)) {
                        simulatedTrajectoryFrame2 = simulatedTrajectoryFrame;
                     } else {
                        Rotation rot = arg2.computeAlt(movementSimulationState.getNext(), movementSimulationInput.get());
                        simulatedTrajectoryFrame2 = new SimulatedTrajectoryFrame(
                           num,
                           movementSimulationInput,
                           MovementSimulationState.compute(
                              simulatedTrajectoryFrame.getAlt(),
                              null,
                              rot,
                              null,
                              null,
                              false,
                              false,
                              false,
                              false,
                              0,
                              null,
                              false,
                              false,
                              false,
                              null,
                              0,
                              false,
                              false,
                              0.0,
                              false,
                              false,
                              false,
                              0,
                              arg2.compute(movementSimulationState.getNext(), rot),
                              4194301,
                              null
                           )
                        );
                     }

                     SimulatedTrajectoryFrame simulatedTrajectoryFrame3 = simulatedTrajectoryFrame2;
                     movementSimulationState = simulatedTrajectoryFrame3.getAlt();
                     list3.add(simulatedTrajectoryFrame3);
                     if (function1 != null ? !(Boolean)function1.invoke(simulatedTrajectoryFrame3) : true) {
                        break label173;
                     }

                     return new TrajectoryRollout(arg, list3, TrajectoryRolloutTermination.Completed.REF, list4);
                  }
               }

               MovementSimulationState movementSimulationState2;
               try {
                  MovementSimulator movementSimulator2 = movementSimulator;
                  if (movementSimulator == null) {
                     MovementSimulator movementSimulator3 = new MovementSimulator(arg2, simulationEnvironment, movementSimulationState);
                     MovementSimulator movementSimulator4 = movementSimulator3;
                     boolean flag9 = false;
                     movementSimulator = movementSimulator4;
                     movementSimulator2 = movementSimulator3;
                  }

                  MovementSimulator movementSimulator5 = movementSimulator2;
                  MovementSimulationState movementSimulationState3 = movementSimulator5.compute(movementSimulationInput);
                  boolean flag10 = false;
                  MovementSimulationState movementSimulationState4;
                  if (!movementSimulator5.checkNext() && !movementSimulator5.matches(movementSimulationInput)) {
                     movementSimulationState4 = movementSimulationState3;
                  } else {
                     MovementSimulator movementSimulator6 = new MovementSimulator(arg2, simulationEnvironment, movementSimulationState);
                     MovementSimulator movementSimulator7 = movementSimulator6;
                     boolean flag11 = false;
                     movementSimulator = movementSimulator7;
                     MovementSimulator movementSimulator8 = movementSimulator6;
                     movementSimulationInput = MovementSimulationInput.compute(movementSimulationInput, 0.0, 0.0, false, true, false, false, null, null, null, 503, null);
                     movementSimulationState4 = movementSimulator8.compute(movementSimulationInput);
                  }

                  movementSimulationState2 = movementSimulationState4;
               } catch (SimulationEnvironmentException simulationEnvironmentException) {
                  return new TrajectoryRollout(
                     arg,
                     list3,
                     simulationEnvironmentException instanceof SnapshotSectionUnavailableException
                        ? new TrajectoryRolloutTermination.Blocked(
                           num,
                           new PathingSection(
                              ((SnapshotSectionUnavailableException)simulationEnvironmentException).getIntNext(),
                              ((SnapshotSectionUnavailableException)simulationEnvironmentException).getIntAlt(),
                              ((SnapshotSectionUnavailableException)simulationEnvironmentException).getInt()
                           )
                        )
                        : new TrajectoryRolloutTermination.Rejected(num, simulationEnvironmentException),
                     list4
                  );
               }

               MovementSimulationState movementSimulationState5 = movementSimulationState2;
               movementSimulationState = movementSimulationState5;
               SimulatedTrajectoryFrame simulatedTrajectoryFrame4 = new SimulatedTrajectoryFrame(num, movementSimulationInput, movementSimulationState5);
               list3.add(simulatedTrajectoryFrame4);
               if (function1 != null ? !(Boolean)function1.invoke(simulatedTrajectoryFrame4) : true) {
                  break label173;
               }
            }

            return new TrajectoryRollout(arg, list3, TrajectoryRolloutTermination.Completed.REF, list4);
         }

         num++;
      }

      return new TrajectoryRollout(arg, list3, new TrajectoryRolloutTermination.Rejected(num, new RefusedUseException(blockUse)), list4);
   }

   public static TrajectoryRollout compute(
      TrajectoryRolloutEngine arg,
      MovementSimulationState arg2,
      PlayerPhysicsProfile arg3,
      SimulationEnvironment arg4,
      ControlProgram arg5,
      int i,
      List list,
      Function1 function1,
      int j,
      Object object
   ) {
      if ((j & 32) != 0) {
         list = CollectionsKt.emptyList();
      }

      if ((j & 64) != 0) {
         function1 = null;
      }

      return arg.compute(arg2, arg3, arg4, arg5, i, list, function1);
   }

   public final boolean matches(MovementSimulationInput arg, MovementSimulationInput arg2) {
      if (Double.doubleToRawLongBits(arg.getDoubleAlt()) != Double.doubleToRawLongBits(arg2.getDoubleAlt())
         || Double.doubleToRawLongBits(arg.getDoubleNext()) != Double.doubleToRawLongBits(arg2.getDoubleNext())) {
         return false;
      }

      if (arg.checkCore() != arg2.checkCore() || arg.checkMain() != arg2.checkMain() || arg.checkSub() != arg2.checkSub() || arg.checkAlt() != arg2.checkAlt()) {
         return false;
      }

      if (!Intrinsics.areEqual(arg.getExtra(), arg2.getExtra())) {
         return false;
      }

      Rotation rot = arg.get();
      Rotation rot2 = arg2.get();
      return rot != null && rot2 != null
         ? Float.floatToRawIntBits(rot.getFloatAlt()) == Float.floatToRawIntBits(rot2.getFloatAlt())
            && Float.floatToRawIntBits(rot.getFloat()) == Float.floatToRawIntBits(rot2.getFloat())
         : rot == null && rot2 == null;
   }
}
