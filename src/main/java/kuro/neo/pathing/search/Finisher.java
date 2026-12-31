package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.control.CorridorFollowerProgram;
import kuro.neo.pathing.actions.control.Toggling;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.coarse.ValueField;
import kuro.neo.pathing.coarse.ValueField2;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulationState2;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.CoarseVoxelView2;
import kuro.neo.pathing.world.Medium;
import kuro.neo.pathing.world.edit.DoorRules;
import kuro.neo.pathing.world.edit.ToggleTarget;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Finisher {
   @NotNull
   public static final Finisher.Companion D = new Finisher.Companion();
   @NotNull
   public final ValueField E;
   @NotNull
   public final SnapshotSimulationEnvironment F;
   @NotNull
   public final MotionConstraints G;
   @NotNull
   public final RolloutGate H;
   @NotNull
   public final AttemptAccumulator I;
   @NotNull
   public final RouteState J;
   @NotNull
   public final RoutePoints K;
   public final boolean L;
   @Nullable
   public kuro.neo.pathing.actions.control.TerminalApproach M;
   public int N;
   public int O;
   @Deprecated
   public static final int P = 64;
   @NotNull
   public static final List<Double> Q;
   @Deprecated
   public static final int R = 24;
   @Deprecated
   public static final int S = 48;
   @Deprecated
   public static final double T = 16.0;
   @Deprecated
   public static final int U = 64;
   @Deprecated
   public static final int V = 600;
   @Deprecated
   public static final int W = 20;
   @Deprecated
   public static final double X = 2.0;
   @Deprecated
   public static final int Y = 3;
   @Deprecated
   public static final int Z = 200;
   @Deprecated
   public static final double aa = 0.3;

   public Finisher(
      @NotNull ValueField arg,
      @NotNull SnapshotSimulationEnvironment arg2,
      @NotNull MotionConstraints arg3,
      @NotNull RolloutGate arg4,
      @NotNull AttemptAccumulator arg5,
      @NotNull RouteState arg6,
      @NotNull RoutePoints arg7
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      Intrinsics.checkNotNullParameter(arg6, "");
      Intrinsics.checkNotNullParameter(arg7, "");
      this.E = arg;
      this.F = arg2;
      this.G = arg3;
      this.H = arg4;
      this.I = arg5;
      this.J = arg6;
      this.K = arg7;
      this.L = this.G.checkMain() && this.G.checkCore();
   }

   public final void update() {
      int num = this.N++;
      this.O = 0;
   }

   @Nullable
   public final Solution computeSub(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (arg.getIntCore() != this.N && this.O < 64) {
         arg.applySub(this.N);
         int num = this.O++;
         Solution solution = this.computeMain(arg);
         Solution solution2 = solution;
         boolean flag = false;
         arg.applyAlt(solution2 != null);
         return solution;
      } else {
         return null;
      }
   }

   @Nullable
   public final Solution computeMain(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list3 = this.E.computeList(arg.getMain(), null, 24);
      if (!this.E.matches(list3)) {
         return null;
      }

      List list4 = this.K.computeListAlt(list3);
      Sequence sequence2 = SequencesKt.zipWithNext(CollectionsKt.asSequence(list3));
      boolean flag = false;
      Iterator iter = sequence2.iterator();

      boolean flag2;
      while (true) {
         if (iter.hasNext()) {
            Object obj = iter.next();
            Pair pair = (Pair)obj;
            boolean flag3 = false;
            Stance stance = (Stance)pair.component1();
            Stance stance2 = (Stance)pair.component2();
            if (stance2.getIntSub() <= stance.getIntSub()) {
               continue;
            }

            flag2 = true;
            break;
         }

         flag2 = false;
         break;
      }

      List list5 = flag2 ? Q : CollectionsKt.listOf(null);
      sequence2 = SequencesKt.sequence(new Finisher.TerminalApproach(this, list5, null));
      Finisher.Candidate candidate = null;

      for (Object var17Obj : (Iterable)kotlin.sequences.SequencesKt.asIterable(sequence2)) { kuro.neo.pathing.actions.control.TerminalApproach terminalApproach = (kuro.neo.pathing.actions.control.TerminalApproach)var17Obj;
         List list6 = this.computeList(arg, list3, list4, terminalApproach);
         if (list6 != null) {
            List list7 = list6;
            Finisher.Candidate candidate2 = new Finisher.Candidate(
               terminalApproach,
               list7,
               arg.getIntEx() + MovementSimulationState2.computeIntAlt(arg.getAlt(), list7),
               arg.getIntAlt() + MovementSimulationState2.computeInt((MovementSimulationInput)CollectionsKt.lastOrNull(arg.getList()), list7)
            );
            if (Intrinsics.areEqual(terminalApproach, this.M)) {
               return new Solution(arg, list7, this.L);
            }

            if (candidate == null || candidate2.matches(candidate)) {
               candidate = candidate2;
            }
         }
      }

      if (candidate == null) {
         return null;
      }

      Finisher.Candidate candidate3 = candidate;
      this.M = candidate3.get();
      return new Solution(arg, candidate3.getList(), this.L);
   }

   @Nullable
   public final Solution compute(@NotNull ValueAnchor3 arg, double d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Solution solution = this.computeAlt(arg);
      if (solution == null) {
         return null;
      } else {
         Solution solution2 = solution;
         MovementSimulationState movementSimulationState = ((SimulatedTrajectoryFrame)CollectionsKt.last(solution2.getList())).getAlt();
         HorizontalPoint2 horizontalPoint2 = this.J.getAlt();
         if (Math.hypot(movementSimulationState.getVec3d().x - horizontalPoint2.getDoubleExtra(), movementSimulationState.getVec3d().z - horizontalPoint2.getDouble()) > d) {
            return null;
         } else {
            return !(Math.abs(movementSimulationState.getVec3d().y - horizontalPoint2.getDoubleSub()) > 0.05)
                  || movementSimulationState.checkExtra() && Intrinsics.areEqual(MovementSimulationState2.compute(movementSimulationState), this.J.getNext())
               ? solution2
               : null;
         }
      }
   }

   @Nullable
   public final Solution computeAlt(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Solution solution = this.computeNext(arg);
      if (solution == null) {
         solution = this.computeCore(arg);
         if (solution == null) {
            solution = this.computeExtra(arg);
         }
      }

      if (solution != null) {
         Solution solution2 = solution;
         Solution solution3 = solution2;
         boolean flag = false;
         solution = !this.matches(solution3) ? solution2 : null;
      } else {
         solution = null;
      }

      return solution;
   }

   public final boolean matches(Solution arg) {
      MovementSimulationState movementSimulationState;
      label32: {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)CollectionsKt.lastOrNull(arg.getList());
         if (simulatedTrajectoryFrame != null) {
            movementSimulationState = simulatedTrajectoryFrame.getAlt();
            if (movementSimulationState != null) {
               break label32;
            }
         }

         movementSimulationState = arg.getAlt().getAlt();
      }

      MovementSimulationState movementSimulationState2 = movementSimulationState;
      if (!movementSimulationState2.checkNext() && movementSimulationState2.checkExtra()) {
         CoarseVoxelView coarseVoxelView = this.E.get();
         double dVal = 0.0;

         for (Pair pair : CollectionsKt.zipWithNext(this.E.computeList(MovementSimulationState2.compute(movementSimulationState2), null, 48))) {
            Stance stance = (Stance)pair.component1();
            Stance stance2 = (Stance)pair.component2();
            if (!DiveMovement.REF.matchesSub(coarseVoxelView, stance2.getIntExtra(), stance2.getIntSub(), stance2.getInt())) {
               if (dVal > 0.0) {
                  return false;
               }
            } else {
               dVal += Math.hypot(Math.hypot(stance2.getIntExtra() - stance.getIntExtra(), stance2.getIntSub() - stance.getIntSub()), stance2.getInt() - stance.getInt());
               if (dVal > 16.0) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Nullable
   public final Solution compute(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      GatedRollout gatedRollout = RolloutGate.compute(
         this.H,
         arg.getAlt(),
         CollectionsKt.listOf(CoarseVoxelView2.compute(arg.getMain(), this.F)),
         HorizontalPoint.computeAlt(arg.getAlt().getNext().getDoubleNext(), this.G.get()),
         600,
         0.0,
         arg.compute(this.F),
         16,
         null
      );
      if (gatedRollout.check()) {
         return null;
      }

      List list3 = gatedRollout.get().getListNext();
      Iterable items = (Iterable)CollectionsKt.getIndices(list3);
      boolean flag = false;
      Object obj = null;

      for (Object obj2 : items) {
         int num = ((Number)obj2).intValue();
         boolean flag2 = false;
         if (this.matches(list3, num) && !((SimulatedTrajectoryFrame)list3.get(num)).getAlt().check_14()) {
            obj = obj2;
         }
      }

      Integer numObj = (Integer)obj;
      if ((Integer)obj != null) {
         int num2 = numObj;
         return num2 < 580 ? null : new Solution(arg, CollectionsKt.take(list3, num2 + 1), this.L);
      } else {
         return null;
      }
   }

   public final boolean matches(List<SimulatedTrajectoryFrame> list, int i) {
      if (i >= 2 && ((SimulatedTrajectoryFrame)list.get(i)).getAlt().checkExtra()) {
         Iterable items = (Iterable)(new IntRange(i - 3 + 1, i));
         boolean flag = false;
         boolean flag2;
         if (items instanceof Collection && ((Collection)items).isEmpty()) {
            flag2 = true;
         } else {
            label44: {
               Iterator iter = items.iterator();

               while (iter.hasNext()) {
                  int num = ((IntIterator)iter).nextInt();
                  int num2 = num;
                  boolean flag3 = false;
                  if (!(((SimulatedTrajectoryFrame)list.get(num2)).getAlt().getVec3dNext().horizontalLength() <= 0.012)) {
                     flag2 = false;
                     break label44;
                  }
               }

               flag2 = true;
            }
         }

         if (flag2) {
            return true;
         }
      }

      return false;
   }

   public final Solution computeNext(ValueAnchor3 arg) {
      Stance stance = arg.getMain();
      CoarseVoxelView coarseVoxelView = this.E.get();
      if (DiveMovement.REF.matchesSub(coarseVoxelView, stance.getIntExtra(), stance.getIntSub(), stance.getInt())
         && coarseVoxelView.compute(stance.getIntExtra(), stance.getIntSub() - 1, stance.getInt()) == Medium.tB) {
         HorizontalPoint2 horizontalPoint2 = CoarseVoxelView2.compute(stance, this.F);
         GatedRollout gatedRollout = RolloutGate.compute(
            this.H,
            arg.getAlt(),
            CollectionsKt.listOf(horizontalPoint2),
            HorizontalPoint.compute(horizontalPoint2, stance.getIntSub() + 0.3, this.G.get()),
            200,
            0.0,
            arg.compute(this.F),
            16,
            null
         );
         if (gatedRollout.check()) {
            return null;
         }

         byte byteVal = 0;
         Iterator iter = gatedRollout.get().getListNext().iterator();
         int num = 0;

         while (iter.hasNext()) {
            int num2 = num++;
            SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)iter.next();
            MovementSimulationState movementSimulationState = simulatedTrajectoryFrame.getAlt();
            byteVal = (byte)(Intrinsics.areEqual(MovementSimulationState2.compute(movementSimulationState), stance) && movementSimulationState.getVec3dNext().horizontalLength() <= 0.012 ? byteVal + 1 : 0);
            if (byteVal >= this.G.getIntSub()) {
               return new Solution(arg, CollectionsKt.take(gatedRollout.get().getListNext(), num2 + 1), this.L);
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public final Solution computeExtra(ValueAnchor3 arg) {
      if (this.E.get().compute(arg.getMain().getIntExtra(), arg.getMain().getIntSub(), arg.getMain().getInt()) != Medium.tB) {
         return null;
      }

      GatedRollout gatedRollout = this.H
         .compute(
            arg.getAlt(),
            CollectionsKt.listOf(CoarseVoxelView2.compute(arg.getMain(), this.F)),
            HorizontalPoint.computeAlt(arg.getAlt().getNext().getDoubleNext(), this.G.get()),
            600,
            2.0,
            arg.compute(this.F)
         );
      if (gatedRollout.check()) {
         return null;
      }

      List list3 = gatedRollout.get().getListNext();
      Iterable items = (Iterable)CollectionsKt.getIndices(list3);
      boolean flag = false;
      Object obj = null;

      for (Object obj2 : items) {
         int num = ((Number)obj2).intValue();
         boolean flag2 = false;
         if (MovementSimulationState2.matches(this.E, ((SimulatedTrajectoryFrame)list3.get(num)).getAlt(), arg.getMain().getIntSub())
            && this.matches(list3, num)) {
            obj = obj2;
         }
      }

      Integer numObj = (Integer)obj;
      if ((Integer)obj != null) {
         int num2 = numObj;
         return num2 < 580 ? null : new Solution(arg, CollectionsKt.take(list3, num2 + 1), this.L);
      } else {
         return null;
      }
   }

   public final Solution computeCore(ValueAnchor3 arg) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = arg.compute(this.F);
      GatedRollout gatedRollout = RolloutGate.compute(
         this.H, arg.getAlt(), CollectionsKt.listOf(CoarseVoxelView2.compute(arg.getMain(), this.F)), this.compute(arg, snapshotSimulationEnvironment), 64, 0.0, snapshotSimulationEnvironment, 16, null
      );
      if (gatedRollout.check()) {
         return null;
      }

      List list3 = gatedRollout.get().getListNext();
      int num = 0;
      ListIterator listIterator2 = list3.listIterator(list3.size());

      int num2;
      while (true) {
         if (listIterator2.hasPrevious()) {
            SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)listIterator2.previous();
            boolean flag = false;
            if (simulatedTrajectoryFrame.get().getExtra() == null) {
               continue;
            }

            num2 = listIterator2.nextIndex();
            break;
         }

         num2 = -1;
         break;
      }

      int num3 = num2;
      byte byteVal = 0;
      num = -1;
      MovementSimulationState movementSimulationState = arg.getAlt();
      MovementSimulationState movementSimulationState2 = null;

      for (SimulatedTrajectoryFrame simulatedTrajectoryFrame2 : gatedRollout.get().getListNext()) {
         int num4 = simulatedTrajectoryFrame2.getIntAlt();
         MovementSimulationState movementSimulationState3 = simulatedTrajectoryFrame2.getNext();
         MovementSimulationState movementSimulationState4 = movementSimulationState2;
         boolean flag2 = false;
         boolean flag3 = movementSimulationState4 != null
            && Intrinsics.areEqual(movementSimulationState3.getVec3d(), movementSimulationState4.getVec3d())
            && Intrinsics.areEqual(movementSimulationState3.getVec3dNext(), movementSimulationState4.getVec3dNext())
            && movementSimulationState3.checkNext() == movementSimulationState4.checkNext();
         byteVal = (byte)(flag3 && movementSimulationState3.getVec3dNext().horizontalLength() <= 0.012 ? byteVal + 1 : 0);
         movementSimulationState2 = movementSimulationState;
         movementSimulationState = movementSimulationState3;
         if (byteVal >= this.G.getIntSub() && movementSimulationState3.checkNext() && num4 > num3) {
            num = num4;
            break;
         }
      }

      if (num < 0) {
         return null;
      }

      List list4 = CollectionsKt.take(gatedRollout.get().getListNext(), num + 1);
      Stance stance = MovementSimulationState2.computeAlt(this.E.get(), ((SimulatedTrajectoryFrame)CollectionsKt.last(list4)).getAlt());
      if (stance == null) {
         return null;
      }

      Stance stance2 = stance;
      if (this.E.matchesAlt(stance2) && this.E.matches(stance2)) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment.computeAlt(gatedRollout.get().computeList(list4.size()));
         Iterable items = CollectionsKt.plus(arg.getListSub(), gatedRollout.get().computeList(list4.size()));
         HashSet set2 = new HashSet();
         boolean flag4 = false;

         for (Object obj : items) {
            CellEdit cellEdit = (CellEdit)obj;
            HashSet set3 = set2;
            boolean flag5 = false;
            set3.add(new VoxelPos(cellEdit.getIntNext(), cellEdit.getInt(), cellEdit.getIntAlt()));
         }

         HashSet set4 = set2;
         return this.matches(snapshotSimulationEnvironment2, set4, stance2, ((SimulatedTrajectoryFrame)CollectionsKt.last(list4)).getAlt()) ? null : new Solution(arg, list4, this.L);
      } else {
         return null;
      }
   }

   public final ControlProgram compute(ValueAnchor3 arg, SnapshotSimulationEnvironment arg2) {
      if (this.L && !arg.getListSub().isEmpty()) {
         MovementSimulationInput movementSimulationInput = (MovementSimulationInput)CollectionsKt.lastOrNull(arg.getList());
         Rotation rot = movementSimulationInput != null ? movementSimulationInput.getAlt() : null;
         List list3 = arg.getListSub();
         HashSet set2 = new HashSet();
         boolean flag = false;

         for (Object obj : list3) {
            CellEdit cellEdit = (CellEdit)obj;
            HashSet set3 = set2;
            boolean flag2 = false;
            set3.add(new VoxelPos(cellEdit.getIntNext(), cellEdit.getInt(), cellEdit.getIntAlt()));
         }

         HashSet set4 = set2;
         list3 = this.E.computeList(arg.getMain(), null, 24);
         Iterable items = ValueField2.computeList(this.E, list3, arg2, set4, true);
         boolean flag3 = false;
         Iterable items2 = items;
         ArrayList list4 = new ArrayList();
         boolean flag4 = false;

         for (Object obj2 : items2) {
            boolean flag5 = false;
            label38: {
               ToggleTarget toggleTarget = (ToggleTarget)obj2;
               boolean flag6 = false;
               SnapshotBlockPhysics snapshotBlockPhysics = arg2.computeAlt(toggleTarget.getBlockPos().getX(), toggleTarget.getBlockPos().getY(), toggleTarget.getBlockPos().getZ());
               if (snapshotBlockPhysics != null) {
                  DoorToggle doorToggle = snapshotBlockPhysics.get_11();
                  if (doorToggle != null) {
                     flag5 = doorToggle.check() == toggleTarget.check();
                     break label38;
                  }
               }

               flag5 = false;
            }

            if (flag5) {
               list4.add(obj2);
            }
         }

         List list5 = list4;
         ControlProgram controlProgram = HorizontalPoint.compute(rot != null ? rot.getDoubleNext() : arg.getAlt().getNext().getDoubleNext(), this.G.get());
         return new Toggling(controlProgram, arg2, this.H.get(), this.G.get(), list5, list3, DoorRules.tZ.computeMap(arg.getListSub()), rot);
      } else {
         return HorizontalPoint.compute(arg.getAlt().getNext().getDoubleNext(), this.G.get());
      }
   }

   public final boolean matches(SnapshotSimulationEnvironment arg, Set<VoxelPos> set, Stance arg2, MovementSimulationState arg3) {
      if (!this.G.checkMain()) {
         return false;
      }

      List list3 = this.E.computeList(arg2, null, 24);
      Stance stance = (Stance)CollectionsKt.getOrNull(list3, 1);
      CoarseEdge coarseEdge;
      if (stance != null) {
         Stance stance2 = stance;
         boolean flag = false;
         coarseEdge = this.E.compute(arg2, stance2);
      } else {
         coarseEdge = null;
      }

      CoarseEdge coarseEdge2 = coarseEdge;
      List list4;
      if (coarseEdge2 != null) {
         CoarseEdge coarseEdge3 = coarseEdge2;
         boolean flag2 = false;
         Iterable items = this.E.computeList(coarseEdge3);
         boolean flag3 = false;
         Iterable items2 = items;
         ArrayList list5 = new ArrayList();
         boolean flag4 = false;

         for (Object obj : items2) {
            VoxelPos voxelPos = (VoxelPos)obj;
            boolean flag5 = false;
            if (!coarseEdge3.getMapAlt().containsKey(voxelPos)) {
               list5.add(obj);
            }
         }

         list4 = list5;
      } else {
         list4 = null;
      }

      if (list4 == null) {
         list4 = CollectionsKt.emptyList();
      }

      List list6 = list4;
      List list7 = list6;
      boolean flag6 = false;
      boolean flag7;
      if (list7 instanceof Collection && ((Collection)list7).isEmpty()) {
         flag7 = false;
      } else {
         label119: {
            for (Object obj2 : list7) {
               VoxelPos voxelPos2 = (VoxelPos)obj2;
               boolean flag8 = false;
               DoorToggle doorToggle = arg.computeExtra(voxelPos2.getIntExtra(), voxelPos2.getIntAlt(), voxelPos2.getInt());
               Boolean flagObj = doorToggle != null ? doorToggle.check() : null;
               DoorToggle doorToggle2 = this.F.computeExtra(voxelPos2.getIntExtra(), voxelPos2.getIntAlt(), voxelPos2.getInt());
               if (!Intrinsics.areEqual(flagObj, doorToggle2 != null ? doorToggle2.check() : null)) {
                  flag7 = true;
                  break label119;
               }
            }

            flag7 = false;
         }
      }

      if (flag7) {
         return true;
      }

      list7 = ValueField2.computeList(this.E, list3, arg, set, false);
      flag6 = false;
      boolean flag9;
      if (list7 instanceof Collection && ((Collection)list7).isEmpty()) {
         flag9 = false;
      } else {
         Iterator iter = list7.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag9 = false;
               break;
            }

            Object obj3 = iter.next();
            ToggleTarget toggleTarget = (ToggleTarget)obj3;
            boolean flag10 = false;
            if (list6.contains(new VoxelPos(toggleTarget.getBlockPos().getX(), toggleTarget.getBlockPos().getY(), toggleTarget.getBlockPos().getZ()))
               || DoorRules.tZ.matches(arg, arg3, toggleTarget)) {
               flag9 = true;
               break;
            }
         }
      }

      return flag9;
   }

   public final List<SimulatedTrajectoryFrame> computeList(
      ValueAnchor3 arg, List<Stance> list, List<HorizontalPoint2> list2, kuro.neo.pathing.actions.control.TerminalApproach arg2
   ) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = arg.compute(this.F);
      CorridorFollowerProgram corridorFollowerProgram = new CorridorFollowerProgram(list, arg2, this.G);
      List list3 = arg.getListSub();
      HashSet set2 = new HashSet();
      boolean flag = false;

      for (Object obj : list3) {
         CellEdit cellEdit = (CellEdit)obj;
         HashSet set3 = set2;
         boolean flag2 = false;
         set3.add(new VoxelPos(cellEdit.getIntNext(), cellEdit.getInt(), cellEdit.getIntAlt()));
      }

      ControlProgram controlProgram;
      label59: {
         HashSet set4 = set2;
         list3 = this.G.checkMain() ? ValueField2.computeList(this.E, list, snapshotSimulationEnvironment, set4, this.G.checkCore()) : CollectionsKt.emptyList();
         Map map = this.L ? DoorRules.tZ.computeMap(arg.getListSub()) : null;
         MovementSimulationInput movementSimulationInput = (MovementSimulationInput)CollectionsKt.lastOrNull(arg.getList());
         Rotation rot = movementSimulationInput != null ? movementSimulationInput.getAlt() : null;
         if (list3.isEmpty()) {
            Map map2 = map;
            if ((map2 == null || map2.isEmpty()) && rot == null) {
               controlProgram = corridorFollowerProgram;
               break label59;
            }
         }

         controlProgram = new Toggling(corridorFollowerProgram, snapshotSimulationEnvironment, this.H.get(), this.G.get(), list3, list, map, rot);
      }

      ControlProgram controlProgram2 = controlProgram;
      GatedRollout gatedRollout = RolloutGate.compute(this.H, arg.getAlt(), list2, controlProgram2, this.G.getIntNext(), 0.0, snapshotSimulationEnvironment, 16, null);
      this.I.apply(gatedRollout.get(), gatedRollout.getInteger() != null, this.J.getAlt(), gatedRollout.getAlt());
      List list4 = gatedRollout.get().getListNext();
      boolean flag3 = false;
      return gatedRollout.getInteger() != null && !gatedRollout.check() ? list4 : null;
   }

   static {
      Double[] dObjArr = new Double[]{0.3, 0.55, 0.8, 1.05};
      Q = CollectionsKt.listOf(dObjArr);
   }

   public static final class Candidate {
      @NotNull
      public final kuro.neo.pathing.actions.control.TerminalApproach ab;
      @NotNull
      public final List<SimulatedTrajectoryFrame> ac;
      public final int ad;
      public final int ae;

      public Candidate(@NotNull kuro.neo.pathing.actions.control.TerminalApproach arg, @NotNull List<SimulatedTrajectoryFrame> list, int i, int j) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         this.ab = arg;
         this.ac = list;
         this.ad = i;
         this.ae = j;
      }

      @NotNull
      public final kuro.neo.pathing.actions.control.TerminalApproach get() {
         return this.ab;
      }

      @NotNull
      public final List<SimulatedTrajectoryFrame> getList() {
         return this.ac;
      }

      public final int getIntAlt() {
         return this.ad;
      }

      public final int getInt() {
         return this.ae;
      }

      public final boolean matches(@NotNull Finisher.Candidate arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return this.ac.size() != arg.ac.size() ? this.ac.size() < arg.ac.size() : (this.ad != arg.ad ? this.ad < arg.ad : this.ae < arg.ae);
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final List<Double> getList() {
         return Finisher.Q;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   @DebugMetadata(
      f = "Finisher.kt",
      l = {68, 71},
      nl = {68, 74},
      i = {0, 0, 1, 1, 1, 1},
      s = {"L$0", "L$1", "L$0", "L$4", "Z$0", "D$0"},
      n = {"$this$sequence", "it", "$this$sequence", "lead", "sprint", "brake"},
      m = "invokeSuspend",
      c = "kuro.neo.pathing.search.Finisher$finishFrom$grid$1",
      v = 2
   )
   public static final class TerminalApproach
      extends RestrictedSuspendLambda
      implements Function2<SequenceScope<? super kuro.neo.pathing.actions.control.TerminalApproach>, Continuation<? super Unit>, Object> {
      public kuro.neo.pathing.search.Finisher an;
      public java.util.List ao;

      public java.lang.Object am;

      public Object af;
      public Object ag;
      public Object ah;
      public Object ai;
      public boolean aj;
      public double ak;
      public int al;

      public TerminalApproach(Finisher arg, List<Double> list, Continuation<? super Finisher.TerminalApproach> continuation) {
         super(2, (Continuation<Object>)continuation);
         this.an = arg;
         this.ao = list;
      }

      @Override
      public final Object invoke(
         SequenceScope<? super kuro.neo.pathing.actions.control.TerminalApproach> sequenceScope, Continuation<? super Unit> continuation
      ) {
         return this.computeObject(sequenceScope, continuation);
      }

      public final Object invokeSuspend(Object result) {
         SequenceScope scope = (SequenceScope)this.am;
         Object suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Iterator<Boolean> boolIter;
         Iterator<Double> speedIter;
         Iterator<Double> marginIter;
         boolean flagVal;
         double speedVal;
         switch (this.al) {
            case 0:
               kotlin.ResultKt.throwOnFailure(result);
               kuro.neo.pathing.actions.control.TerminalApproach preset = Finisher.computeAlt(this.an);
               if (preset != null) {
                  this.am = scope;
                  this.af = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(preset);
                  this.al = 1;
                  if (scope.yield(preset, this) == suspended) {
                     return suspended;
                  }
               }
               boolIter = Finisher.compute(this.an).getList().iterator();
               speedIter = null;
               marginIter = null;
               flagVal = false;
               speedVal = 0.0;
               break;
            case 1:
               kotlin.ResultKt.throwOnFailure(result);
               boolIter = Finisher.compute(this.an).getList().iterator();
               speedIter = null;
               marginIter = null;
               flagVal = false;
               speedVal = 0.0;
               break;
            case 2:
               speedVal = this.ak;
               flagVal = this.aj;
               marginIter = (Iterator<Double>)this.ah;
               speedIter = (Iterator<Double>)this.ag;
               boolIter = (Iterator<Boolean>)this.af;
               kotlin.ResultKt.throwOnFailure(result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         while (true) {
            if (marginIter != null && marginIter.hasNext()) {
               Double margin = marginIter.next();
               kuro.neo.pathing.actions.control.TerminalApproach approach = new kuro.neo.pathing.actions.control.TerminalApproach(flagVal, speedVal, margin);
               this.am = scope;
               this.af = boolIter;
               this.ag = speedIter;
               this.ah = marginIter;
               this.ai = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(margin);
               this.aj = flagVal;
               this.ak = speedVal;
               this.al = 2;
               if (scope.yield(approach, this) == suspended) {
                  return suspended;
               }
               continue;
            }
            if (speedIter != null && speedIter.hasNext()) {
               speedVal = speedIter.next();
               marginIter = this.ao.iterator();
               continue;
            }
            if (!boolIter.hasNext()) {
               return Unit.INSTANCE;
            }
            flagVal = boolIter.next();
            speedIter = Finisher.compute(this.an).getListAlt().iterator();
            marginIter = null;
         }
      }

      public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
         Finisher.TerminalApproach terminalApproach = new Finisher.TerminalApproach(this.an, this.ao, (Continuation<? super Finisher.TerminalApproach>)continuation);
         terminalApproach.am = object;
         return (Continuation<Unit>)(Object)terminalApproach;
      }

      public final Object computeObject(
         SequenceScope<? super kuro.neo.pathing.actions.control.TerminalApproach> sequenceScope, Continuation<? super Unit> continuation
      ) {
         return ((Finisher.TerminalApproach)(Object)this.create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
      }
   }

   public static final kuro.neo.pathing.actions.control.TerminalApproach computeAlt(Finisher self) {
      return self.M;
   }

   public static final MotionConstraints compute(Finisher self) {
      return self.G;
   }
}
