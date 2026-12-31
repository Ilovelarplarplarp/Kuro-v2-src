package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.IntRef;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.LaunchTrigger;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.Toggling;
import kuro.neo.pathing.actions.families.MovementCatalog;
import kuro.neo.pathing.coarse.ValueField;
import kuro.neo.pathing.coarse.ValueField2;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.physics.FallLimits2;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulationState2;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.physics.SimulationEnvironment2;
import kuro.neo.pathing.rollout.RolloutEvaluator;
import kuro.neo.pathing.rollout.RolloutVerdict;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import kuro.neo.pathing.rollout.TrajectoryRolloutEngine;
import kuro.neo.pathing.rollout.TrajectoryRolloutTermination;
import kuro.neo.pathing.world.CoarseVoxelView2;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.Medium;
import kuro.neo.pathing.world.edit.DoorRules;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AnchorRollout {
   @NotNull
   public static final AnchorRollout.Companion REF = new AnchorRollout.Companion();
   @NotNull
   public final MovementCatalog ref;
   @NotNull
   public final ValueField refAlt;
   @NotNull
   public final MotionConstraints refNext;
   @NotNull
   public final SnapshotSimulationEnvironment refMain;
   @NotNull
   public final PlayerPhysicsProfile refSub;
   @NotNull
   public final RouteState refExtra;
   @NotNull
   public final AttemptAccumulator refCore;
   @NotNull
   public final SearchProbe refAux;
   @NotNull
   public final RoutePoints ref_8;
   @Nullable
   public final VisitIndex ref_9;
   @NotNull
   public final Function0<Boolean> function0;
   @NotNull
   public final Function1<Vec3d, Boolean> function1;
   @NotNull
   public final Function1<MovementSimulationState, FallRule> function1Alt;
   @NotNull
   public final AnchorRollout.ValueAnchor ref_10;
   @Deprecated
   public static final int COUNT = 64;
   @Deprecated
   public static final int COUNTAlt = 32;
   @Deprecated
   public static final int COUNTNext = 40;
   @Deprecated
   public static final int COUNTMain = 2;
   @Deprecated
   public static final double VALUE = 0.5;
   @Deprecated
   public static final int COUNTSub = 16;

   public AnchorRollout(
      @NotNull MovementCatalog arg,
      @NotNull ValueField arg2,
      @NotNull MotionConstraints arg3,
      @NotNull SnapshotSimulationEnvironment arg4,
      @NotNull PlayerPhysicsProfile arg5,
      @NotNull RouteState arg6,
      @NotNull AttemptAccumulator arg7,
      @NotNull SearchProbe arg8,
      @NotNull RoutePoints arg9,
      @Nullable VisitIndex arg10,
      @NotNull Function0<Boolean> function0
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      Intrinsics.checkNotNullParameter(arg6, "");
      Intrinsics.checkNotNullParameter(arg7, "");
      Intrinsics.checkNotNullParameter(arg8, "");
      Intrinsics.checkNotNullParameter(arg9, "");
      Intrinsics.checkNotNullParameter(function0, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.refMain = arg4;
      this.refSub = arg5;
      this.refExtra = arg6;
      this.refCore = arg7;
      this.refAux = arg8;
      this.ref_8 = arg9;
      this.ref_9 = arg10;
      this.function0 = function0;
      this.function1 = (item) -> matches(this, item);
      this.function1Alt = (item) -> compute(this, item);
      this.ref_10 = new AnchorRollout.ValueAnchor();
   }

   public AnchorRollout(
      MovementCatalog arg,
      ValueField arg2,
      MotionConstraints arg3,
      SnapshotSimulationEnvironment arg4,
      PlayerPhysicsProfile arg5,
      RouteState arg6,
      AttemptAccumulator arg7,
      SearchProbe arg8,
      RoutePoints arg9,
      VisitIndex arg10,
      Function0 function0,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, ((i & 1024) != 0 ? AnchorRollout::check : function0));
   }

   public final boolean matches(Stance arg) {
      int num = 0;
      if (this.refAlt.matches(new Stance(arg.getIntExtra() + 1, arg.getIntSub(), arg.getInt()))) {
         num++;
      }

      if (this.refAlt.matches(new Stance(arg.getIntExtra() - 1, arg.getIntSub(), arg.getInt()))) {
         num++;
      }

      if (this.refAlt.matches(new Stance(arg.getIntExtra(), arg.getIntSub(), arg.getInt() + 1))) {
         num++;
      }

      if (this.refAlt.matches(new Stance(arg.getIntExtra(), arg.getIntSub(), arg.getInt() - 1))) {
         num++;
      }

      return num >= 2;
   }

   @Nullable
   public final AnchorRollout.PreparedRollout compute(@NotNull ValueAnchor3 arg, @NotNull TrajectoryDecision arg2, @Nullable List<Stance> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      List list3 = list;
      if (list == null) {
         list3 = this.refAlt.computeList(arg.getMain(), arg2.getAlt(), 6);
      }

      List list4 = list3;
      List list5 = this.ref_8.computeListAlt(list4);
      Movement movement = this.ref.compute(arg2.getTextAlt());
      if (movement == null) {
         return null;
      }

      Movement movement2 = movement;
      Integer numObj = arg2.getInteger();
      LaunchTrigger launchTrigger;
      if (numObj != null) {
         int num = numObj.intValue();
         boolean flag = false;
         launchTrigger = new LaunchTrigger(num);
      } else {
         launchTrigger = null;
      }

      LaunchTrigger launchTrigger2 = launchTrigger;
      ControlProgram controlProgram = movement2.compute(new ProgramContext(arg2, arg, list5, this.refNext, launchTrigger2, this.matches(arg2.getAlt()), arg.compute(this.refMain)));
      AnchorRollout.PreparedRollout preparedRollout;
      ControlProgram controlProgram2 = this.compute(controlProgram, arg, arg2);
      RolloutEvaluator rolloutEvaluator = new RolloutEvaluator(
         arg.getAlt(),
         list5,
         this.refExtra.getAlt(),
         this.refNext,
         movement2.check()
            || movement2.checkAlt()
            || Footing.sz.matches(this.refAlt.get(), arg2.getAlt().getIntExtra(), arg2.getAlt().getIntSub(), arg2.getAlt().getInt())
            || arg2.getInteger() != null
               && Footing.sz.matches(this.refAlt.get(), arg.getMain().getIntExtra(), arg.getMain().getIntSub(), arg.getMain().getInt()),
         movement2.computeDouble(arg2),
         v -> matches(this, (Vec3d)v),
         st -> matches(this, (MovementSimulationState)st),
         this.function1Alt,
         b -> matches(this, (Box)b)
      );
      int num2 = Math.max(40, movement2.computeInt(arg2));
      ArrayDeque arrayDeque2 = (ArrayDeque)this.ref_10.get(arg);
      List list6 = arrayDeque2 != null ? CollectionsKt.toList((Iterable)arrayDeque2) : null;
      if (list6 == null) {
         list6 = CollectionsKt.emptyList();
      }

      preparedRollout = new AnchorRollout.PreparedRollout(arg, arg2, list4, movement2, controlProgram2, rolloutEvaluator, num2, launchTrigger2, list6);
      return preparedRollout;
   }

   public static AnchorRollout.PreparedRollout computeAlt(AnchorRollout arg, ValueAnchor3 arg2, TrajectoryDecision arg3, List list, int i, Object object) {
      if ((i & 4) != 0) {
         list = null;
      }

      return arg.compute(arg2, arg3, list);
   }

   public final ControlProgram compute(ControlProgram arg, ValueAnchor3 arg2, TrajectoryDecision arg3) {
      if (!this.refNext.checkMain()) {
         return arg;
      }

      List list3 = this.refAlt.computeList(arg2.getMain(), arg3.getAlt(), 16);
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = arg2.compute(this.refMain);
      List list4 = arg2.getListSub();
      HashSet set = new HashSet();
      boolean flag = false;

      for (Object obj : list4) {
         CellEdit cellEdit = (CellEdit)obj;
         HashSet set2 = set;
         boolean flag2 = false;
         set2.add(new VoxelPos(cellEdit.getIntNext(), cellEdit.getInt(), cellEdit.getIntAlt()));
      }

      HashSet set3 = set;
      list4 = ValueField2.computeList(this.refAlt, list3, snapshotSimulationEnvironment, set3, this.refNext.checkCore());
      Map map = this.refNext.checkCore() ? DoorRules.tZ.computeMap(arg2.getListSub()) : null;
      MovementSimulationInput movementSimulationInput = (MovementSimulationInput)CollectionsKt.lastOrNull(arg2.getList());
      Rotation rot = movementSimulationInput != null ? movementSimulationInput.getAlt() : null;
      if (list4.isEmpty()) {
         Map map2 = map;
         if ((map2 == null || map2.isEmpty()) && rot == null) {
            return arg;
         }
      }

      return new Toggling(arg, snapshotSimulationEnvironment, this.refSub, this.refNext.get(), list4, list3, map, rot);
   }

   public final void apply(@NotNull AnchorRollout.PreparedRollout arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ValueAnchor3 valueAnchor3 = arg.getSub();
      TrajectoryDecision trajectoryDecision = arg.getCore();
      Movement movement = arg.get();
      BooleanRef booleanRef2 = new BooleanRef();
      Stance stance = this.refExtra.getNext();
      boolean flag = !Intrinsics.areEqual(valueAnchor3.getMain(), stance) && (Boolean)this.function0.invoke();
      IntRef intRef2 = new IntRef();
      intRef2.element = -1;
      arg.apply(
         TrajectoryRolloutEngine.REF
            .compute(valueAnchor3.getAlt(), this.refSub, valueAnchor3.compute(this.refMain), arg.getNext(), arg.getInt(), arg.getList(), f -> matches(arg, intRef2, booleanRef2, flag, stance, movement, this, trajectoryDecision, valueAnchor3, f))
      );
      if (arg.getIntegerAlt() == null && arg.getEx() == null && intRef2.element >= 0) {
         boolean flag2;
         label25: {
            TrajectoryRollout trajectoryRollout = arg.getExtra();
            if (trajectoryRollout != null) {
               List list3 = trajectoryRollout.getListNext();
               if (list3 != null) {
                  flag2 = intRef2.element == CollectionsKt.getLastIndex(list3);
                  break label25;
               }
            }

            flag2 = false;
         }

         if (flag2) {
            arg.applyAlt(intRef2.element);
         }
      }
   }

   @NotNull
   public final Outcome computeAlt(@NotNull ValueAnchor3 arg, @NotNull TrajectoryDecision arg2, @Nullable List<Stance> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      AnchorRollout.PreparedRollout preparedRollout = this.compute(arg, arg2, list);
      if (preparedRollout == null) {
         return new Outcome.Rejected(new TrajectoryDiagnostic.NoStop(0, 0.0, arg.getDouble()));
      }

      AnchorRollout.PreparedRollout preparedRollout2 = preparedRollout;
      this.apply(preparedRollout2);
      return this.compute(preparedRollout2);
   }

   public static Outcome compute(AnchorRollout arg, ValueAnchor3 arg2, TrajectoryDecision arg3, List list, int i, Object object) {
      if ((i & 4) != 0) {
         list = null;
      }

      return arg.computeAlt(arg2, arg3, list);
   }

   @NotNull
   public final Outcome compute(@NotNull AnchorRollout.PreparedRollout arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ValueAnchor3 valueAnchor3 = arg.getSub();
      TrajectoryDecision trajectoryDecision = arg.getCore();
      TrajectoryRollout trajectoryRollout = arg.getExtra();
      if (trajectoryRollout == null) {
         boolean flag = false;
         String str = "complete() before execute()";
         throw new IllegalStateException(str.toString());
      }

      TrajectoryRollout trajectoryRollout2 = trajectoryRollout;
      if (!trajectoryRollout2.getListNext().isEmpty()) {
         Map map = this.ref_10;
         ValueAnchor3 valueAnchor32 = valueAnchor3;
         boolean flag2 = false;
         Object obj = map.get(valueAnchor32);
         Object obj2;
         if (obj == null) {
            boolean flag3 = false;
            ArrayDeque arrayDeque2 = new ArrayDeque(32);
            map.put(valueAnchor32, arrayDeque2);
            obj2 = arrayDeque2;
         } else {
            obj2 = obj;
         }

         ArrayDeque arrayDeque3 = (ArrayDeque)obj2;
         if (arrayDeque3.size() == 32) {
            arrayDeque3.removeFirst();
         }

         arrayDeque3.addLast(trajectoryRollout2.getListNext());
      }

      TrajectoryDiagnostic trajectoryDiagnostic = arg.getEx();
      Integer numObj = arg.getIntegerAlt();
      Integer numObj2 = arg.getInteger();
      Stance stance = arg.getAlt();
      this.refCore.apply(trajectoryRollout2, numObj != null, this.refExtra.getAlt(), trajectoryDiagnostic);
      if (numObj != null) {
         return new Outcome.Arrived(trajectoryRollout2.getListNext());
      }

      if (trajectoryDiagnostic != null) {
         TrajectoryDiagnostic trajectoryDiagnostic2 = trajectoryDiagnostic;
         boolean flag4 = false;
         return new Outcome.Rejected(trajectoryDiagnostic2);
      }

      TrajectoryRolloutTermination trajectoryRolloutTermination = trajectoryRollout2.getNext();
      TrajectoryRolloutTermination.Blocked blocked = trajectoryRolloutTermination instanceof TrajectoryRolloutTermination.Blocked ? (TrajectoryRolloutTermination.Blocked)trajectoryRolloutTermination : null;
      if (blocked != null) {
         TrajectoryRolloutTermination.Blocked blocked2 = blocked;
         boolean flag5 = false;
         return new Outcome.Blocked(blocked2.getInt(), blocked2.getAlt());
      }

      if (numObj2 == null) {
         return new Outcome.Rejected(arg.getAux().compute(trajectoryRollout2));
      }

      int num = numObj2;
      List list3 = trajectoryRollout2.getListNext();
      byte byteVal = 0;
      if (!this.refAlt.matchesAlt(stance)) {
         Stance stance2 = MovementSimulationState2.computeAlt(((SimulatedTrajectoryFrame)CollectionsKt.last(list3)).getAlt());
         Stance stance3;
         if (stance2 == null) {
            stance3 = null;
         } else {
            Stance stance4 = stance2;
            Stance stance5 = stance4;
            boolean flag6 = false;
            stance3 = this.refAlt.matchesAlt(stance5)
                  && MovementSimulationState2.matches(this.refAlt.get(), stance5, ((SimulatedTrajectoryFrame)CollectionsKt.last(list3)).getAlt())
               ? stance4
               : null;
         }

         Stance stance6 = stance3;
         if (stance6 == null) {
            return new Outcome.Rejected(new TrajectoryDiagnostic.FellBelowRoute(num, 0.0));
         }

         stance = stance6;
         byteVal = 1;
      }

      if (!this.refAlt.matches(stance)) {
         return !this.refAlt.get().matchesAlt(stance.getIntExtra(), stance.getIntSub() - 1, stance.getInt())
            ? new Outcome.Blocked(num, new PathingSection(stance.getIntExtra() >> 4, stance.getIntSub() - 1 >> 4, stance.getInt() >> 4))
            : new Outcome.Rejected(new TrajectoryDiagnostic.FellBelowRoute(num, 0.0));
      }

      if (this.ref_9 != null ? this.ref_9.matches(valueAnchor3, stance) : false) {
         return new Outcome.Rejected(new TrajectoryDiagnostic.RepeatedCoarseStance(num, stance));
      }

      MovementSimulationState movementSimulationState = ((SimulatedTrajectoryFrame)CollectionsKt.last(list3)).getAlt();
      int num2 = valueAnchor3.getInt() + list3.size();
      int num3 = valueAnchor3.getIntEx() + MovementSimulationState2.computeIntAlt(valueAnchor3.getAlt(), list3) + byteVal;
      int num4 = valueAnchor3.getIntAlt() + MovementSimulationState2.computeInt((MovementSimulationInput)CollectionsKt.lastOrNull(valueAnchor3.getList()), list3);
      Iterable items = list3;
      ValueAnchor3 valueAnchor33 = valueAnchor3;
      int num5 = num4;
      int num6 = num3;
      int num7 = num2;
      Stance stance7 = stance;
      MovementSimulationState movementSimulationState2 = movementSimulationState;
      boolean flag7 = false;
      Iterable items2 = items;
      ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag8 = false;

      for (Object obj3 : items2) {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj3;
         ArrayList list5 = list4;
         boolean flag9 = false;
         list5.add(simulatedTrajectoryFrame.get());
      }

      List list6;
      Stance stance8;
      ValueAnchor3 valueAnchor34;
      List list7;
      TrajectoryDecision trajectoryDecision2;
      List list8;
      int num8;
      List list9;
      MovementSimulationState movementSimulationState3 = null;
      label102: {
         List list10 = list4;
         movementSimulationState3 = movementSimulationState2;
         stance8 = stance7;
         num2 = num7;
         num3 = num6;
         num4 = num5;
         valueAnchor34 = valueAnchor33;
         list7 = list10;
         trajectoryDecision2 = trajectoryDecision;
         list8 = ValueAnchor2.computeList(this.refAux, list3);
         num8 = valueAnchor3.getIntAux() + MovementSimulationState2.computeInt(valueAnchor3.getAlt(), list3);
         list9 = arg.getListAlt();
         TrajectoryRollout trajectoryRollout3 = arg.getExtra();
         if (trajectoryRollout3 != null) {
            list6 = trajectoryRollout3.computeList(list3.size());
            if (list6 != null) {
               List list11 = list6;
               List list12 = list9;
               int num9 = num8;
               List list13 = list8;
               TrajectoryDecision trajectoryDecision3 = trajectoryDecision;
               list10 = list10;
               valueAnchor33 = valueAnchor33;
               num5 = num5;
               num6 = num6;
               num7 = num7;
               stance7 = stance7;
               movementSimulationState2 = movementSimulationState2;
               boolean flag10 = false;
               boolean flag11 = !list11.isEmpty();
               movementSimulationState3 = movementSimulationState2;
               stance8 = stance7;
               num2 = num7;
               num3 = num6;
               num4 = num5;
               valueAnchor34 = valueAnchor33;
               list7 = list10;
               trajectoryDecision2 = trajectoryDecision3;
               list8 = list13;
               num8 = num9;
               list9 = list12;
               list6 = flag11 ? list4 : null;
               if ((flag11 ? list4 : null) != null) {
                  List list14 = list6;
                  list12 = list12;
                  num9 = num9;
                  list13 = list13;
                  trajectoryDecision3 = trajectoryDecision3;
                  list10 = list10;
                  valueAnchor33 = valueAnchor33;
                  num5 = num5;
                  num6 = num6;
                  num7 = num7;
                  stance7 = stance7;
                  movementSimulationState2 = movementSimulationState2;
                  boolean flag12 = false;
                  List list15 = CollectionsKt.plus(valueAnchor3.getListSub(), list14);
                  movementSimulationState3 = movementSimulationState2;
                  stance8 = stance7;
                  num2 = num7;
                  num3 = num6;
                  num4 = num5;
                  valueAnchor34 = valueAnchor33;
                  list7 = list10;
                  trajectoryDecision2 = trajectoryDecision3;
                  list8 = list13;
                  num8 = num9;
                  list9 = list12;
                  list6 = list15;
                  if (list15 != null) {
                     break label102;
                  }
               }
            }
         }

         list6 = valueAnchor3.getListSub();
      }

      List list16 = list6;
      List list17 = list9;
      int num10 = num8;
      List list18 = list8;
      TrajectoryDecision trajectoryDecision4 = trajectoryDecision2;
      List list19 = list7;
      ValueAnchor3 valueAnchor35 = valueAnchor34;
      int num11 = num4;
      int num12 = num3;
      int num13 = num2;
      Stance stance9 = stance8;
      MovementSimulationState movementSimulationState4 = movementSimulationState3;
      ValueAnchor3 valueAnchor36 = new ValueAnchor3(movementSimulationState4, stance9, num13, num12, num11, valueAnchor35, list19, trajectoryDecision4, list18, num10, list17, list16);
      return new Outcome.Anchored(valueAnchor36);
   }

   public static final boolean check() {
      return false;
   }

   public static final boolean matches(AnchorRollout arg, Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      return CoarseVoxelView2.matches(arg.refAlt.get(), vec3d);
   }

   public static final FallRule compute(AnchorRollout arg, MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return FallLimits2.compute(arg.refMain, arg2);
   }

   public static final boolean matches(AnchorRollout arg, MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return SimulationEnvironment2.matches(arg.refMain, arg2);
   }

   public static final boolean matches(AnchorRollout arg, Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      return arg.refMain.matchesAlt(box);
   }

   public static final boolean matches(
      AnchorRollout.PreparedRollout arg,
      IntRef intRef,
      BooleanRef booleanRef,
      boolean bl,
      Stance arg2,
      Movement arg3,
      AnchorRollout arg4,
      TrajectoryDecision arg5,
      ValueAnchor3 arg6,
      SimulatedTrajectoryFrame arg7
   ) {
      Intrinsics.checkNotNullParameter(arg7, "");
      RolloutVerdict rolloutVerdict = arg.getAux().compute(arg7.getInt(), arg7.getAlt());
      boolean flag;
      if (rolloutVerdict instanceof RolloutVerdict.Failed) {
         arg.apply(((RolloutVerdict.Failed)rolloutVerdict).getAlt());
         flag = true;
      } else if (rolloutVerdict instanceof RolloutVerdict.Stopped) {
         ControlProgram controlProgram = arg.getNext();
         if ((controlProgram instanceof Toggling ? (Toggling)controlProgram : null) != null
            ? (controlProgram instanceof Toggling ? (Toggling)controlProgram : null).matches(((RolloutVerdict.Stopped)rolloutVerdict).getInt())
            : false) {
            intRef.element = arg7.getInt();
            return false;
         }

         arg.applyAlt(((RolloutVerdict.Stopped)rolloutVerdict).getInt());
         flag = true;
      } else {
         if (!(rolloutVerdict instanceof RolloutVerdict.ContinueType)) {
            throw new NoWhenBranchMatchedException();
         }

         if (!arg7.getAlt().checkNext()) {
            booleanRef.element = true;
         }

         if (bl && arg7.getAlt().checkNext() && arg7.getAlt().getVec3d().y > arg2.getIntSub() - 0.5 && MovementSimulationState2.matches(arg7.getAlt(), arg2)) {
            arg.apply(arg7.getInt());
            arg.apply(arg2);
            return true;
         }

         Stance stance = !arg7.getAlt().checkNext() && !arg3.check() ? null : MovementSimulationState2.computeAlt(arg4.refAlt.get(), arg7.getAlt());
         if (stance == null) {
            flag = false;
         } else {
            boolean flag2 = arg3.matches(new CompletionContext(arg5, arg6, arg7.getInt(), arg7.getAlt(), stance, booleanRef.element, arg.getMain()));
            boolean flag3 = arg7.getAlt().getVec3dNext().horizontalLength() > 0.012 || arg5.checkMain() || arg3.check();
            boolean flag4 = arg7.getAlt().checkNext()
               && !arg3.check()
               && arg4.refAlt.get().compute(stance.getIntExtra(), stance.getIntSub() - 1, stance.getInt()) == Medium.tA
               && !arg4.refAlt.matchesAlt(stance);
            if (flag2 && flag3 && !Intrinsics.areEqual(stance, arg6.getMain()) && !flag4) {
               arg.apply(arg7.getInt());
               arg.apply(stance);
               flag = true;
            } else {
               flag = false;
            }
         }
      }

      return flag;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class PreparedRollout {
      @NotNull
      public final ValueAnchor3 ref;
      @NotNull
      public final TrajectoryDecision refAlt;
      @NotNull
      public final List<Stance> list;
      @NotNull
      public final Movement refNext;
      @NotNull
      public final ControlProgram refMain;
      @NotNull
      public final RolloutEvaluator refSub;
      public final int count;
      @Nullable
      public final LaunchTrigger refExtra;
      @NotNull
      public final List<List<SimulatedTrajectoryFrame>> listAlt;
      @Nullable
      public TrajectoryRollout refCore;
      @Nullable
      public TrajectoryDiagnostic refAux;
      @Nullable
      public Integer integer;
      @Nullable
      public Integer integerAlt;
      @NotNull
      public Stance ref_8;

      public PreparedRollout(
         @NotNull ValueAnchor3 arg,
         @NotNull TrajectoryDecision arg2,
         @NotNull List<Stance> list,
         @NotNull Movement arg3,
         @NotNull ControlProgram arg4,
         @NotNull RolloutEvaluator arg5,
         int i,
         @Nullable LaunchTrigger arg6,
         @NotNull List<? extends List<SimulatedTrajectoryFrame>> list2
      ) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(arg4, "");
         Intrinsics.checkNotNullParameter(arg5, "");
         Intrinsics.checkNotNullParameter(list2, "");
         this.ref = arg;
         this.refAlt = arg2;
         this.list = list;
         this.refNext = arg3;
         this.refMain = arg4;
         this.refSub = arg5;
         this.count = i;
         this.refExtra = arg6;
         this.listAlt = (List)list2;
         this.ref_8 = this.ref.getMain();
      }

      @NotNull
      public final ValueAnchor3 getSub() {
         return this.ref;
      }

      @NotNull
      public final TrajectoryDecision getCore() {
         return this.refAlt;
      }

      @NotNull
      public final List<Stance> getListAlt() {
         return this.list;
      }

      @NotNull
      public final Movement get() {
         return this.refNext;
      }

      @NotNull
      public final ControlProgram getNext() {
         return this.refMain;
      }

      @NotNull
      public final RolloutEvaluator getAux() {
         return this.refSub;
      }

      public final int getInt() {
         return this.count;
      }

      @Nullable
      public final LaunchTrigger getMain() {
         return this.refExtra;
      }

      @NotNull
      public final List<List<SimulatedTrajectoryFrame>> getList() {
         return this.listAlt;
      }

      @Nullable
      public final TrajectoryRollout getExtra() {
         return this.refCore;
      }

      public final void apply(@Nullable TrajectoryRollout arg) {
         this.refCore = arg;
      }

      @Nullable
      public final TrajectoryDiagnostic getEx() {
         return this.refAux;
      }

      public final void apply(@Nullable TrajectoryDiagnostic arg) {
         this.refAux = arg;
      }

      @Nullable
      public final Integer getIntegerAlt() {
         return this.integer;
      }

      public final void applyAlt(@Nullable Integer integer) {
         this.integer = integer;
      }

      @Nullable
      public final Integer getInteger() {
         return this.integerAlt;
      }

      public final void apply(@Nullable Integer integer) {
         this.integerAlt = integer;
      }

      @NotNull
      public final Stance getAlt() {
         return this.ref_8;
      }

      public final void apply(@NotNull Stance arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref_8 = arg;
      }
   }

   public static final class ValueAnchor extends LinkedHashMap<ValueAnchor3, ArrayDeque<List<SimulatedTrajectoryFrame>>> {
      public ValueAnchor() {
         super(64, 0.75F, true);
      }

      @Override
      public boolean removeEldestEntry(Entry<ValueAnchor3, ArrayDeque<List<SimulatedTrajectoryFrame>>> entry) {
         Intrinsics.checkNotNullParameter(entry, "");
         return this.size() > 64;
      }

      public boolean matches(ArrayDeque<List<SimulatedTrajectoryFrame>> arrayDeque) {
         return super.containsValue(arrayDeque);
      }

      @Override
      public final boolean containsValue(Object object) {
         return !(object instanceof ArrayDeque) ? false : this.matches((ArrayDeque<List<SimulatedTrajectoryFrame>>)object);
      }

      public ArrayDeque<List<SimulatedTrajectoryFrame>> computeArrayDequeAlt(ValueAnchor3 arg) {
         return (ArrayDeque<List<SimulatedTrajectoryFrame>>)super.get(arg);
      }

      public final ArrayDeque<List<SimulatedTrajectoryFrame>> computeArrayDequeAlt(Object object) {
         return !(object instanceof ValueAnchor3) ? null : this.computeArrayDequeAlt((ValueAnchor3)object);
      }

      public ArrayDeque<List<SimulatedTrajectoryFrame>> computeArrayDeque(ValueAnchor3 arg, ArrayDeque<List<SimulatedTrajectoryFrame>> arrayDeque) {
         return super.getOrDefault(arg, arrayDeque);
      }

      public Collection<ArrayDeque<List<SimulatedTrajectoryFrame>>> getCollection() {
         return super.values();
      }

      @Override
      public final Collection<ArrayDeque<List<SimulatedTrajectoryFrame>>> values() {
         return this.getCollection();
      }

      public int getSize() {
         return super.size();
      }

      @Override
      public final int size() {
         return this.getSize();
      }

      public boolean matches(ValueAnchor3 arg) {
         return super.containsKey(arg);
      }

      @Override
      public final boolean containsKey(Object object) {
         return !(object instanceof ValueAnchor3) ? false : this.matches((ValueAnchor3)object);
      }

      public ArrayDeque<List<SimulatedTrajectoryFrame>> computeArrayDeque(ValueAnchor3 arg) {
         return (ArrayDeque<List<SimulatedTrajectoryFrame>>)super.remove(arg);
      }

      public final ArrayDeque<List<SimulatedTrajectoryFrame>> computeArrayDeque(Object object) {
         return !(object instanceof ValueAnchor3) ? null : this.computeArrayDeque((ValueAnchor3)object);
      }

      public boolean matches(ValueAnchor3 arg, ArrayDeque<List<SimulatedTrajectoryFrame>> arrayDeque) {
         return super.remove(arg, arrayDeque);
      }

      @Override
      public final boolean remove(Object object, Object object2) {
         if (!(object instanceof ValueAnchor3)) {
            return false;
         } else {
            return !(object2 instanceof ArrayDeque) ? false : this.matches((ValueAnchor3)object, (ArrayDeque<List<SimulatedTrajectoryFrame>>)object2);
         }
      }

      public Set<ValueAnchor3> getSetAlt() {
         return super.keySet();
      }

      @Override
      public final Set<ValueAnchor3> keySet() {
         return this.getSetAlt();
      }

      public Set<Entry<ValueAnchor3, ArrayDeque<List<SimulatedTrajectoryFrame>>>> getSet() {
         return super.entrySet();
      }

      @Override
      public final Set<Entry<ValueAnchor3, ArrayDeque<List<SimulatedTrajectoryFrame>>>> entrySet() {
         return this.getSet();
      }
   }
}
