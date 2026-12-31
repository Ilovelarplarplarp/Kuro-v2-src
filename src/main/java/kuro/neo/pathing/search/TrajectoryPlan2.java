package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.InputTape;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.rollout.FrameEdit;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.world.streaming.WorldMutation;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TrajectoryPlan2 {
   @NotNull
   public static final TrajectoryPlan2.Companion jx = new TrajectoryPlan2.Companion();
   public final long jy;
   @NotNull
   public final PlayerPhysicsProfile jz;
   @NotNull
   public final MovementSimulationState jA;
   @NotNull
   public final List<Set<VoxelPos>> jB;
   @NotNull
   public final InputTape jC;
   @NotNull
   public final List<PlanSegment> jD;
   @NotNull
   public final List<FrameEdit> jE;
   @NotNull
   public final List<SimulatedTrajectoryFrame> jF;
   @NotNull
   public final Lazy jG;
   @NotNull
   public final Lazy jH;
   @NotNull
   public final Lazy jI;
   @NotNull
   public final Lazy jJ;
   public static final int jK = 3;
   public static final double jL = 0.012000001;

   public TrajectoryPlan2(
      long l,
      @NotNull PlayerPhysicsProfile arg,
      @NotNull MovementSimulationState arg2,
      @NotNull List<? extends Set<VoxelPos>> list,
      @NotNull InputTape arg3,
      @NotNull List<SimulatedTrajectoryFrame> list2,
      @NotNull List<? extends PlanSegment> list3,
      @NotNull List<FrameEdit> list4
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(list2, "");
      Intrinsics.checkNotNullParameter(list3, "");
      Intrinsics.checkNotNullParameter(list4, "");
      this.jy = l;
      this.jz = arg;
      this.jA = arg2;
      this.jB = (List<Set<VoxelPos>>)list;
      this.jC = arg3;
      this.jD = (List<PlanSegment>)list3;
      this.jE = list4;
      List list5 = Collections.unmodifiableList(new ArrayList(list2));
      Intrinsics.checkNotNullExpressionValue(list5, "");
      this.jF = list5;
      this.jG = LazyKt.lazy(() -> matches(this));
      this.jH = LazyKt.lazy(() -> computeAlt(this));
      this.jI = LazyKt.lazy(() -> compute(this));
      if (list2.size() != this.jC.getInt()) {
         boolean flag = false;
         String str = "Every published input must have one expected frame";
         throw new IllegalArgumentException(str.toString());
      }

      if (this.jB.size() != this.jC.getInt()) {
         boolean flag2 = false;
         String str2 = "Every published input must have one world-dependency set";
         throw new IllegalArgumentException(str2.toString());
      }

      Iterable items = (Iterable)CollectionsKt.getIndices(list2);
      boolean flag3 = false;
      boolean flag4;
      if (items instanceof Collection && ((Collection)items).isEmpty()) {
         flag4 = true;
      } else {
         label273: {
            Iterator iter = items.iterator();

            while (iter.hasNext()) {
               int num = ((IntIterator)iter).nextInt();
               int num2 = num;
               boolean flag5 = false;
               if (((SimulatedTrajectoryFrame)list2.get(num2)).getInt() != num2) {
                  flag4 = false;
                  break label273;
               }
            }

            flag4 = true;
         }
      }

      if (!flag4) {
         flag3 = false;
         String str3 = "Published frames must be contiguous from zero";
         throw new IllegalArgumentException(str3.toString());
      }

      if (list2.isEmpty()) {
         flag3 = false;
         String str4 = "A trajectory plan must certify at least one frame";
         throw new IllegalArgumentException(str4.toString());
      }

      items = list2;
      flag3 = false;

      for (Object obj : items) {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj;
         boolean flag6 = false;
         MovementSimulationState movementSimulationState = simulatedTrajectoryFrame.getAlt();
         if (!(Math.abs(movementSimulationState.getVec3d().x) <= Double.MAX_VALUE)
            || !(Math.abs(movementSimulationState.getVec3d().y) <= Double.MAX_VALUE)
            || !(Math.abs(movementSimulationState.getVec3d().z) <= Double.MAX_VALUE)) {
            boolean flag7 = false;
            String str5 = "Published trajectory contains a non-finite position at frame " + simulatedTrajectoryFrame.getInt();
            throw new IllegalArgumentException(str5.toString());
         }

         if (!(Math.abs(movementSimulationState.getVec3dNext().x) <= Double.MAX_VALUE)
            || !(Math.abs(movementSimulationState.getVec3dNext().y) <= Double.MAX_VALUE)
            || !(Math.abs(movementSimulationState.getVec3dNext().z) <= Double.MAX_VALUE)) {
            boolean flag8 = false;
            String str6 = "Published trajectory contains a non-finite velocity at frame " + simulatedTrajectoryFrame.getInt();
            throw new IllegalArgumentException(str6.toString());
         }
      }

      label200: {
         items = CollectionsKt.takeLast(list2, 3);
         if (((List)items).size() == 3) {
            Iterable items2 = items;
            boolean flag9 = false;
            if (items2 instanceof Collection && ((Collection)items2).isEmpty()) {
               flag4 = true;
            } else {
               label274: {
                  for (Object obj2 : items2) {
                     SimulatedTrajectoryFrame simulatedTrajectoryFrame2 = (SimulatedTrajectoryFrame)obj2;
                     boolean flag10 = false;
                     if (!(simulatedTrajectoryFrame2.getAlt().getVec3dNext().horizontalLength() <= 0.012000001)) {
                        flag4 = false;
                        break label274;
                     }
                  }

                  flag4 = true;
               }
            }

            if (flag4) {
               flag4 = true;
               break label200;
            }
         }

         flag4 = false;
      }

      flag3 = flag4;
      List list6 = (List)items;
      boolean flag11 = false;
      if (list6 instanceof Collection && list6.isEmpty()) {
         flag4 = true;
      } else {
         Iterator iter2 = list6.iterator();

         while (true) {
            if (!iter2.hasNext()) {
               flag4 = true;
               break;
            }

            Object obj3 = iter2.next();
            SimulatedTrajectoryFrame simulatedTrajectoryFrame3 = (SimulatedTrajectoryFrame)obj3;
            boolean flag12 = false;
            if (!simulatedTrajectoryFrame3.getAlt().checkNext()) {
               flag4 = false;
               break;
            }
         }
      }

      boolean flag13;
      label171: {
         flag13 = flag4;
         list6 = CollectionsKt.takeLast(list2, 4);
         if (list6.size() == 4 && ((SimulatedTrajectoryFrame)CollectionsKt.last(list2)).getAlt().checkNext()) {
            Iterable items3 = (Iterable)RangesKt.until(0, list6.size() - 2);
            boolean flag14 = false;
            if (items3 instanceof Collection && ((Collection)items3).isEmpty()) {
               flag4 = true;
            } else {
               Iterator iter3 = items3.iterator();

               while (true) {
                  if (!iter3.hasNext()) {
                     flag4 = true;
                     break;
                  }

                  int num3 = ((IntIterator)iter3).nextInt();
                  int num4 = num3;
                  boolean flag15 = false;
                  MovementSimulationState movementSimulationState2 = ((SimulatedTrajectoryFrame)list6.get(num4)).getAlt();
                  MovementSimulationState movementSimulationState3 = ((SimulatedTrajectoryFrame)list6.get(num4 + 2)).getAlt();
                  if (!Intrinsics.areEqual(movementSimulationState2.getVec3d(), movementSimulationState3.getVec3d())
                     || !Intrinsics.areEqual(movementSimulationState2.getVec3dNext(), movementSimulationState3.getVec3dNext())
                     || movementSimulationState2.checkNext() != movementSimulationState3.checkNext()) {
                     flag4 = false;
                     break;
                  }
               }
            }

            if (flag4) {
               flag4 = true;
               break label171;
            }
         }

         flag4 = false;
      }

      flag11 = flag4;
      boolean flag16 = ((SimulatedTrajectoryFrame)CollectionsKt.last(list2)).getAlt().checkExtra();
      if (!flag3 || !flag13 && !flag11 && !flag16) {
         boolean flag17 = false;
         String str7 = "Published trajectory does not end in a stable grounded or floating stop: "
            + CollectionsKt.joinToString(items, " | ", "", "", -1, "...", TrajectoryPlan2::computeCharSequence);
         throw new IllegalArgumentException(str7.toString());
      }

      this.jJ = LazyKt.lazy(() -> computeInt(list2, this));
   }

   public TrajectoryPlan2(
      long l,
      PlayerPhysicsProfile arg,
      MovementSimulationState arg2,
      List list,
      InputTape arg3,
      List list2,
      List list3,
      List list4,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(l, arg, arg2, list, arg3, list2, list3, ((i & 128) != 0 ? CollectionsKt.emptyList() : list4));
   }

   public final long getLong() {
      return this.jy;
   }

   @NotNull
   public final PlayerPhysicsProfile getAlt() {
      return this.jz;
   }

   @NotNull
   public final MovementSimulationState getNext() {
      return this.jA;
   }

   @NotNull
   public final List<Set<VoxelPos>> getListNext() {
      return this.jB;
   }

   @NotNull
   public final InputTape get() {
      return this.jC;
   }

   @NotNull
   public final List<PlanSegment> getListAlt() {
      return this.jD;
   }

   @NotNull
   public final List<FrameEdit> getList() {
      return this.jE;
   }

   @NotNull
   public final List<SimulatedTrajectoryFrame> getListMain() {
      return this.jF;
   }

   public final boolean check() {
      Lazy lazy2 = this.jG;
      return (Boolean)lazy2.getValue();
   }

   public final FrameDependencyIndex<VoxelPos> getSub() {
      Lazy lazy2 = this.jH;
      return (FrameDependencyIndex<VoxelPos>)lazy2.getValue();
   }

   public final FrameDependencyIndex<PathingChunk> getMain() {
      Lazy lazy2 = this.jI;
      return (FrameDependencyIndex<PathingChunk>)lazy2.getValue();
   }

   public final int getInt() {
      Lazy lazy2 = this.jJ;
      return ((Number)lazy2.getValue()).intValue();
   }

   @NotNull
   public final Set<PathingChunk> computeSet(int i, int j) {
      if (0 <= i ? i > this.jC.getInt() : true) {
         boolean flag = false;
         String str = "Frame is outside the published tape";
         throw new IllegalArgumentException(str.toString());
      } else {
         return this.getMain().computeSet(i, j);
      }
   }

   public final boolean matches(@NotNull WorldMutation arg, int i, int j) {
      Intrinsics.checkNotNullParameter(arg, "");
      WorldMutation worldMutation = arg;
      boolean flag;
      if (worldMutation instanceof WorldMutation.Cell) {
         flag = this.getSub().matches(((WorldMutation.Cell)arg).get(), i, j);
      } else {
         if (!(worldMutation instanceof WorldMutation.Chunk)) {
            throw new NoWhenBranchMatchedException();
         }

         flag = this.getMain().matches(((WorldMutation.Chunk)arg).get(), i, j);
      }

      return flag;
   }

   @Nullable
   public final Integer computeInteger(@NotNull Set<VoxelPos> set, @NotNull Set<PathingChunk> set2) {
      Intrinsics.checkNotNullParameter(set, "");
      Intrinsics.checkNotNullParameter(set2, "");
      Iterable items = set;
      FrameDependencyIndex frameDependencyIndex = this.getSub();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag2 = false;
      Iterable items3 = items2;
      boolean flag3 = false;

      for (Object obj : items3) {
         Object obj2 = obj;
         boolean flag4 = false;
         VoxelPos voxelPos = (VoxelPos)obj2;
         boolean flag5 = false;
         Integer numObj = frameDependencyIndex.computeInteger(voxelPos);
         if (numObj != null) {
            Integer numObj2 = numObj;
            boolean flag6 = false;
            list5.add(numObj2);
         }
      }

      ArrayList list6 = list5;
      items = set2;
      frameDependencyIndex = this.getMain();
      Collection coll = list6;
      flag = false;
      items2 = items;
      list5 = new ArrayList();
      flag2 = false;
      items3 = items2;
      flag3 = false;

      for (Object obj3 : items3) {
         Object obj4 = obj3;
         boolean flag7 = false;
         PathingChunk pathingChunk = (PathingChunk)obj4;
         boolean flag8 = false;
         Integer numObj3 = frameDependencyIndex.computeInteger(pathingChunk);
         if (numObj3 != null) {
            Integer numObj4 = numObj3;
            boolean flag9 = false;
            list5.add(numObj4);
         }
      }

      return (Integer)CollectionsKt.minOrNull((Iterable<Integer>)CollectionsKt.plus(coll, list5));
   }

   public final boolean matches(@NotNull Collection<VoxelPos> collection, int i, int j) {
      Intrinsics.checkNotNullParameter(collection, "");
      Collection<VoxelPos> coll = collection;
      boolean flag = false;
      boolean flag2;
      if (((Collection)coll).isEmpty()) {
         flag2 = false;
      } else {
         Iterator iter = coll.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag2 = false;
               break;
            }

            Object obj = iter.next();
            VoxelPos voxelPos = (VoxelPos)obj;
            boolean flag3 = false;
            if (this.getSub().matches(voxelPos, i, j)) {
               flag2 = true;
               break;
            }
         }
      }

      return flag2;
   }

   @Nullable
   public final Integer computeInteger(@NotNull WorldMutation arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      WorldMutation worldMutation = arg;
      Integer numObj;
      if (worldMutation instanceof WorldMutation.Cell) {
         numObj = this.getSub().computeInteger(((WorldMutation.Cell)arg).get());
      } else {
         if (!(worldMutation instanceof WorldMutation.Chunk)) {
            throw new NoWhenBranchMatchedException();
         }

         numObj = this.getMain().computeInteger(((WorldMutation.Chunk)arg).get());
      }

      return numObj;
   }

   public static final boolean matches(TrajectoryPlan2 arg) {
      List list5 = arg.jC.getList();
      boolean flag = false;
      boolean flag2;
      if (list5 instanceof Collection && ((Collection)list5).isEmpty()) {
         flag2 = false;
      } else {
         for (Object obj : list5) {
            MovementSimulationInput movementSimulationInput = (MovementSimulationInput)obj;
            boolean flag3 = false;
            if (movementSimulationInput.getExtra() != null) {
               return true;
            }
         }

         flag2 = false;
      }

      return flag2;
   }

   public static final VoxelPos compute(VoxelPos arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg;
   }

   public static final FrameDependencyIndex computeAlt(TrajectoryPlan2 arg) {
      return new FrameDependencyIndex(arg.jB, pos -> compute((VoxelPos)pos));
   }

   public static final FrameDependencyIndex compute(TrajectoryPlan2 arg) {
      return new FrameDependencyIndex(arg.jB, pos -> PathingChunk.REF.compute((VoxelPos)pos));
   }

   public static final CharSequence computeCharSequence(SimulatedTrajectoryFrame arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      int num = arg.getInt();
      boolean flag = arg.getAlt().checkNext();
      String str = "speed=%.4f vy=%.4f pos=%s";
      Object[] objArr = new Object[]{arg.getAlt().getVec3dNext().horizontalLength(), arg.getAlt().getVec3dNext().y, arg.getAlt().getVec3d()};
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      return "f=" + num + " ground=" + flag + " " + str2;
   }

   public static final int computeInt(List list, TrajectoryPlan2 arg) {
      Vec3d vec = ((SimulatedTrajectoryFrame)CollectionsKt.last(list)).getAlt().getVec3d();

      int num;
      for (num = list.size(); num > 1; num--) {
         MovementSimulationInput movementSimulationInput = arg.jC.compute(num - 1);
         boolean flag = movementSimulationInput.getDoubleAlt() == 0.0 && movementSimulationInput.getDoubleNext() == 0.0 && !movementSimulationInput.checkCore() && !movementSimulationInput.checkMain();
         if (!flag || !Intrinsics.areEqual(((SimulatedTrajectoryFrame)list.get(num - 1)).getAlt().getVec3d(), vec)) {
            break;
         }
      }

      return num;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
