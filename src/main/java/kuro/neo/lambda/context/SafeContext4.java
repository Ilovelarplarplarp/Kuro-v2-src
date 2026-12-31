package kuro.neo.lambda.context;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.InputTape;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import kuro.neo.pathing.rollout.TrajectoryRolloutEngine;
import kuro.neo.pathing.search.LegTouch;
import kuro.neo.pathing.search.PlanSegment;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.search.TrajectoryPlan2;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SafeContext4 {
   public static final double pT = 0.1;
   public static final double pU = 0.5;
   public static final double pV = 0.25;

   public static final boolean matches(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list = arg.getClientWorld()
         .getOtherEntities((Entity)arg.getClientPlayerEntity(), arg.getClientPlayerEntity().getBoundingBox().expand(0.1), ent -> matches(arg, (Entity)ent));
      Intrinsics.checkNotNullExpressionValue(list, "");
      return !list.isEmpty();
   }

   @Nullable
   public static final PublishedPath2 compute(
      @NotNull PublishedPath2 arg, int i, @NotNull MovementSimulationState arg2, @NotNull SnapshotSimulationEnvironment arg3, long l
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      TrajectoryPlan2 trajectoryPlan2 = arg.getAlt();
      if (i >= trajectoryPlan2.get().getInt()) {
         return null;
      }

      MovementSimulationState movementSimulationState = MovementSimulationState.compute(
         arg2,
         null,
         null,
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
         null,
         8388575,
         null
      );
      List list = trajectoryPlan2.get().getList().subList(i, trajectoryPlan2.get().getInt());
      SnapshotSimulationEnvironment.TrackedSnapshotSimulationEnvironment trackedSnapshotSimulationEnvironment = arg3.getExtra();
      ArrayList list2 = new ArrayList(list.size());
      TrajectoryRollout trajectoryRollout = TrajectoryRolloutEngine.compute(
         TrajectoryRolloutEngine.REF, movementSimulationState, trajectoryPlan2.getAlt(), trackedSnapshotSimulationEnvironment, new InputTape(list), list.size(), null, f -> matches(list2, trackedSnapshotSimulationEnvironment, (SimulatedTrajectoryFrame)f), 32, null
      );
      if (trajectoryRollout.check() && trajectoryRollout.getListNext().size() == list.size()) {
         int num = 0;

         for (int num2 = trajectoryRollout.getListNext().size(); num < num2; num++) {
            Vec3d vec = trajectoryRollout.getListNext().get(num).getAlt().getVec3d();
            Vec3d vec2 = trajectoryPlan2.getListMain().get(i + num).getAlt().getVec3d();
            if (Math.hypot(vec.x - vec2.x, vec.z - vec2.z) > 0.5 || Math.abs(vec.y - vec2.y) > 0.25) {
               return null;
            }
         }

         TrajectoryPlan2 var54_tp = null;
         Object obj;
         try {
            obj = false;
            PlayerPhysicsProfile playerPhysicsProfile = trajectoryPlan2.getAlt();
            List list3 = list2;
            Iterable items = trajectoryRollout.getListNext();
            List list4 = list3;
            MovementSimulationState movementSimulationState2 = movementSimulationState;
            PlayerPhysicsProfile playerPhysicsProfile2 = playerPhysicsProfile;
            long longVal = l;
            boolean flag = false;
            Iterable items2 = items;
            ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            boolean flag2 = false;

            for (Object obj2 : items2) {
               SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj2;
               ArrayList list6 = list5;
               boolean flag3 = false;
               list6.add(simulatedTrajectoryFrame.get());
            }

            List list7 = list5;
            Iterable items3 = list7;
            InputTape inputTape = new InputTape(items3);
            List list8 = trajectoryRollout.getListNext();
            MovementSimulationState movementSimulationState3 = ((SimulatedTrajectoryFrame)CollectionsKt.last(trajectoryRollout.getListNext())).getAlt();
            items = trajectoryRollout.getListNext();
            MovementSimulationState movementSimulationState4 = movementSimulationState3;
            MovementSimulationState movementSimulationState5 = movementSimulationState;
            List list9 = list8;
            InputTape inputTape2 = inputTape;
            list4 = list4;
            movementSimulationState2 = movementSimulationState2;
            playerPhysicsProfile2 = playerPhysicsProfile2;
            longVal = longVal;
            flag = false;
            items2 = items;
            list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            flag2 = false;

            for (Object obj3 : items2) {
               SimulatedTrajectoryFrame simulatedTrajectoryFrame2 = (SimulatedTrajectoryFrame)obj3;
               ArrayList list10 = list5;
               boolean flag4 = false;
               list10.add(simulatedTrajectoryFrame2.get());
            }

            List list11 = list5;
            byte byteVal = 0;
            List list12 = list11;
            MovementSimulationState movementSimulationState6 = movementSimulationState4;
            MovementSimulationState movementSimulationState7 = movementSimulationState5;
            List list13 = CollectionsKt.listOf(new PlanSegment.Terminal(movementSimulationState7, movementSimulationState6, list12, byteVal));
            List list14 = trajectoryRollout.getList();
            List list15 = list13;
            List list16 = list9;
            InputTape inputTape3 = inputTape2;
            List list17 = list4;
            MovementSimulationState movementSimulationState8 = movementSimulationState2;
            PlayerPhysicsProfile playerPhysicsProfile3 = playerPhysicsProfile2;
            long longVal2 = longVal;
            TrajectoryPlan2 var10000_tp = new TrajectoryPlan2(longVal2, playerPhysicsProfile3, movementSimulationState8, list17, inputTape3, list16, list15, list14);
            if (var10000_tp == null) return null;
            var54_tp = var10000_tp;
         } catch (Throwable err) {
            return null;
         }
         TrajectoryPlan2 trajectoryPlan22 = var54_tp;
         if (trajectoryPlan22 == null) {
            return null;
         }

         TrajectoryPlan2 trajectoryPlan23 = trajectoryPlan22;
         int num3 = Math.max(0, arg.getIntSub() - i);
         Iterable items4 = arg.getListNext();
         boolean flag5 = false;
         Iterable items5 = items4;
         ArrayList list18 = new ArrayList();
         boolean flag6 = false;
         Iterable items6 = items5;
         boolean flag7 = false;

         for (Object obj4 : items6) {
            Object obj5 = obj4;
            boolean flag8 = false;
            LegTouch legTouch = (LegTouch)obj5;
            boolean flag9 = false;
            LegTouch legTouch2 = LegTouch.compute(legTouch, legTouch.getIntAlt() - i, null, 2, null);
            LegTouch legTouch3 = legTouch2;
            boolean flag10 = false;
            LegTouch legTouch4 = legTouch3.getIntAlt() >= 0 ? legTouch2 : null;
            if (legTouch4 != null) {
               LegTouch legTouch5 = legTouch4;
               boolean flag11 = false;
               list18.add(legTouch5);
            }
         }

         obj = list18;
         return PublishedPath2.compute(arg, null, trajectoryPlan23, null, num3, 0, 0L, null, true, 0, (List)obj, 373, null);
      } else {
         return null;
      }
   }

   public static final boolean matches(SafeContext arg, Entity entity) {
      Intrinsics.checkNotNullParameter(entity, "");
      return entity.isAlive() && entity.isPushable() && !entity.isSpectator() && !entity.isConnectedThroughVehicle((Entity)arg.getClientPlayerEntity());
   }

   public static final boolean matches(Function1 function1, Object object) {
      return (Boolean)function1.invoke(object);
   }

   public static final boolean matches(
      ArrayList arrayList, SnapshotSimulationEnvironment.TrackedSnapshotSimulationEnvironment arg, SimulatedTrajectoryFrame arg2
   ) {
      Intrinsics.checkNotNullParameter(arg2, "");
      arrayList.add(arg.getSet());
      return false;
   }
}
