package kuro.neo.pathing.actions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulator;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.physics.WaterPhysics;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.snapshot.SimulationSnapshotBounds;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jetbrains.annotations.NotNull;

public final class MeasuredMotion {
   @NotNull
   public static final MeasuredMotion REF = new MeasuredMotion();
   @NotNull
   public static final PlayerPhysicsProfile REFAlt = PlayerPhysicsProfile.REF.get();
   @NotNull
   public static final Rotation REFNext = new Rotation(-90.0, 0.0);
   @NotNull
   public static final MovementSimulationInput REFMain = new MovementSimulationInput(1.0, 0.0, false, false, true, false, REFNext, null, null, 430, null);
   @NotNull
   public static final Lazy lazy = LazyKt.lazy(MeasuredMotion::getNext);
   @NotNull
   public static final Lazy lazyAlt = LazyKt.lazy(MeasuredMotion::getList);
   @NotNull
   public static final Lazy lazyNext = LazyKt.lazy(MeasuredMotion::getDoubleEx);
   @NotNull
   public static final Lazy lazyMain = LazyKt.lazy(MeasuredMotion::getDoubleMain);
   @NotNull
   public static final Lazy lazySub = LazyKt.lazy(MeasuredMotion::getDouble_13);
   @NotNull
   public static final Lazy lazyExtra = LazyKt.lazy(MeasuredMotion::getDoubleCore);
   @NotNull
   public static final Lazy lazyCore = LazyKt.lazy(MeasuredMotion::getDoubleNext);
   @NotNull
   public static final Lazy lazyAux = LazyKt.lazy(MeasuredMotion::getAlt);
   @NotNull
   public static final Lazy lazy_8 = LazyKt.lazy(MeasuredMotion::getDouble);
   @NotNull
   public static final Lazy lazy_9 = LazyKt.lazy(MeasuredMotion::getDoubleExtra);
   @NotNull
   public static final Lazy lazy_10 = LazyKt.lazy(MeasuredMotion::getPair);
   public static final double VALUE = -90.0;
   public static final int COUNT = 60;
   public static final int COUNTAlt = 63;
   public static final double VALUEAlt = 0.4;
   public static final int COUNTNext = 400;
   public static final int COUNTMain = 2;
   public static final int COUNTSub = 600;
   public static final double VALUENext = 100.0;
   public static final int COUNTExtra = 400;
   public static final int COUNTCore = 80;
   public static final int COUNTAux = 1;
   public static final int COUNT_8 = 12;
   public static final int COUNT_9 = 40;
   public static final int COUNT_10 = 40;
   public static final double VALUEMain = 4.0;
   public static final int COUNT_11 = 300;
   public static final int COUNT_12 = 200;

   public final SnapshotSimulationEnvironment get() {
      Lazy lazy2 = lazy;
      return (SnapshotSimulationEnvironment)lazy2.getValue();
   }

   public final List<MovementSimulationState> getListAlt() {
      Lazy lazy2 = lazyAlt;
      return (List<MovementSimulationState>)lazy2.getValue();
   }

   public final double getDouble_12() {
      Lazy lazy2 = lazyNext;
      return ((Number)lazy2.getValue()).doubleValue();
   }

   public final double getDoubleSub() {
      Lazy lazy2 = lazyMain;
      return ((Number)lazy2.getValue()).doubleValue();
   }

   public final double getDoubleAlt() {
      Lazy lazy2 = lazySub;
      return ((Number)lazy2.getValue()).doubleValue();
   }

   public final double getDoubleAux() {
      Lazy lazy2 = lazyExtra;
      return ((Number)lazy2.getValue()).doubleValue();
   }

   public final double getDoubleExt() {
      Lazy lazy2 = lazyCore;
      return ((Number)lazy2.getValue()).doubleValue();
   }

   public final double[] getMain() {
      Lazy lazy2 = lazyAux;
      return (double[])lazy2.getValue();
   }

   public final double computeDoubleAlt(int i) {
      return this.getMain()[i];
   }

   public final double computeDouble(int i) {
      double dVal = 12.0;
      Iterable items = (Iterable)RangesKt.until(0, 40);
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;
      Iterator iter = items2.iterator();

      while (iter.hasNext()) {
         int num = ((IntIterator)iter).nextInt();
         int num2 = num;
         ArrayList list3 = list2;
         boolean flag3 = false;
         MovementSimulationState movementSimulationState = REF.compute(0.5 + 4.0 * num2 / 40);
         Function1 fn = st -> matches((MovementSimulationState)st);
         List list4 = REF.computeList(REF.compute(12, i), movementSimulationState, 300, fn, (ticks, st) -> MeasuredMotion.compute((int)ticks, (MovementSimulationState)st));
         double dVal2 = REF.computeDouble(list4, dVal - 0.5);
         List list5 = list4;
         boolean flag4 = false;
         int num3 = 0;
         Iterator iter2 = list5.iterator();

         int num4;
         while (true) {
            if (!iter2.hasNext()) {
               num4 = -1;
               break;
            }

            Object obj = iter2.next();
            if ((Boolean)fn.invoke(obj)) {
               num4 = num3;
               break;
            }

            num3++;
         }

         int num5 = num4;
         if (num5 < 0) {
            flag4 = false;
            String str = "the paddle never left the pool over a rise of " + i;
            throw new IllegalStateException(str.toString());
         }

         List list6 = list4;
         boolean flag5 = false;
         int num6 = 0;
         Iterator iter3 = list6.iterator();

         while (true) {
            if (!iter3.hasNext()) {
               num4 = -1;
               break;
            }

            Object obj2 = iter3.next();
            MovementSimulationState movementSimulationState2 = (MovementSimulationState)obj2;
            boolean flag6 = false;
            if (movementSimulationState2.checkNext() && !movementSimulationState2.checkExtra() && movementSimulationState2.getVec3d().x >= dVal) {
               num4 = num6;
               break;
            }

            num6++;
         }

         int num7 = num4;
         list3.add((num7 < num5 ? REF.computeDouble(list4, dVal + 0.5) : num5 + 1.0) - dVal2);
      }

      List list7 = list2;
      return CollectionsKt.averageOfDouble(list7);
   }

   public final double computeDouble(List<MovementSimulationState> list, double d) {
      List list2 = list;
      boolean flag = false;
      int num = 0;
      Iterator iter = list2.iterator();

      int num2;
      while (true) {
         if (!iter.hasNext()) {
            num2 = -1;
            break;
         }

         Object obj = iter.next();
         MovementSimulationState movementSimulationState = (MovementSimulationState)obj;
         boolean flag2 = false;
         if (movementSimulationState.getVec3d().x >= d) {
            num2 = num;
            break;
         }

         num++;
      }

      int num3 = num2;
      if (num3 <= 0) {
         flag = false;
         String str = "the body never crossed " + d;
         throw new IllegalStateException(str.toString());
      } else {
         double dVal = ((MovementSimulationState)list.get(num3 - 1)).getVec3d().x;
         return num3 + (d - dVal) / (((MovementSimulationState)list.get(num3)).getVec3d().x - dVal);
      }
   }

   public final MovementSimulationInput computeAlt(int i, MovementSimulationState arg) {
      return new MovementSimulationInput(1.0, 0.0, arg.checkExtra(), false, !arg.check_14(), false, REFNext, null, null, 426, null);
   }

   public final SnapshotSimulationEnvironment compute(int i, Integer integer) {
      return this.compute(i + 40, MeasuredMotion::computeUnit);
   }

   public final double getDouble_11() {
      Lazy lazy2 = lazy_8;
      return ((Number)lazy2.getValue()).doubleValue();
   }

   public final double getDouble_10() {
      Lazy lazy2 = lazy_9;
      return ((Number)lazy2.getValue()).doubleValue();
   }

   public final Pair<Double, Double> getPairAlt() {
      Lazy lazy2 = lazy_10;
      return (Pair<Double, Double>)lazy2.getValue();
   }

   public final MovementSimulationState computeAlt(double d) {
      return MovementSimulationState.Companion.compute(
         MovementSimulationState.REF, REFAlt, new Vec3d(d, 61.0, 0.5), REFNext, new Vec3d(0.0, -0.0784000015258789, 0.0), true, false, false, 96, null
      );
   }

   public final MovementSimulationState compute(double d) {
      MovementSimulationState.Companion companion = MovementSimulationState.REF;
      PlayerPhysicsProfile playerPhysicsProfile = REFAlt;
      Vec3d vec = new Vec3d(d, 63.4, 0.5);
      Rotation rot = REFNext;
      Vec3d vec2 = Vec3d.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
      return MovementSimulationState.Companion.compute(companion, playerPhysicsProfile, vec, rot, vec2, false, false, false, 96, null);
   }

   public final SnapshotBlockPhysics compute(boolean bl) {
      VoxelShape voxelShape = VoxelShapes.empty();
      Intrinsics.checkNotNullExpressionValue(voxelShape, "");
      CoarseVoxel coarseVoxel = CoarseVoxel.rD.getExtra();
      float fVal = bl ? 0.8888889F : 1.0F;
      Vec3d vec = Vec3d.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
      return new SnapshotBlockPhysics(
         voxelShape,
         0.0,
         0.0,
         0.0,
         null,
         coarseVoxel,
         false,
         0.0,
         false,
         new WaterPhysics(fVal, vec, null, 4, null),
         false,
         null,
         false,
         false,
         null,
         null,
         64990,
         null
      );
   }

   public final SnapshotSimulationEnvironment compute(int i, Function1<? super Function2<? super BlockPos, ? super SnapshotBlockPhysics, Unit>, Unit> function1) {
      HashMap map = new HashMap();
      ((Function1)function1).invoke((Function2)(pos, phys) -> computeUnit(map, (BlockPos)pos, (SnapshotBlockPhysics)phys));
      return SnapshotSimulationEnvironment.wQ.compute(new SimulationSnapshotBounds(-i - 8, 52, -i - 8, i + 8, 96, i + 8), map);
   }

   public final List<MovementSimulationState> computeList(
      SnapshotSimulationEnvironment arg,
      MovementSimulationState arg2,
      int i,
      Function1<? super MovementSimulationState, Boolean> function1,
      Function2<? super Integer, ? super MovementSimulationState, MovementSimulationInput> function2
   ) {
      MovementSimulator movementSimulator = new MovementSimulator(REFAlt, arg, arg2);
      ArrayList list2 = new ArrayList(i);
      MovementSimulationState movementSimulationState = arg2;

      for (int num = 0; num < i; num++) {
         movementSimulationState = movementSimulator.compute((MovementSimulationInput)function2.invoke(num, movementSimulationState));
         list2.add(movementSimulationState);
         if ((Boolean)function1.invoke(movementSimulationState)) {
            break;
         }
      }

      return list2;
   }

   public static List computeList(
      MeasuredMotion arg,
      SnapshotSimulationEnvironment arg2,
      MovementSimulationState arg3,
      int i,
      Function1 function1,
      Function2 function2,
      int j,
      Object object
   ) {
      if ((j & 8) != 0) {
         function1 = st -> matches((MovementSimulationState)st);
      }

      return arg.computeList(arg2, arg3, i, function1, function2);
   }

   public static final Unit computeUnit(Function2 function2) {
      Intrinsics.checkNotNullParameter(function2, "");

      for (int num = -4; num < 401; num++) {
         for (int num2 = -2; num2 < 3; num2++) {
            function2.invoke(new BlockPos(num, 60, num2), SnapshotBlockPhysics.wo.getAlt());
         }
      }

      return Unit.INSTANCE;
   }

   public static final SnapshotSimulationEnvironment getNext() {
      return REF.compute(408, MeasuredMotion::computeUnit);
   }

   public static final MovementSimulationInput computeSub(int i, MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return REFMain;
   }

   public static final List getList() {
      return computeList(REF, REF.get(), REF.computeAlt(0.5), 600, null, (idx, st) -> computeSub((Integer)idx, (MovementSimulationState)st), 8, null);
   }

   public static final double getDoubleEx() {
      return REF.getListAlt().get(599).getVec3dNext().horizontalLength();
   }

   public static final double getDoubleMain() {
      double dVal = REF.getListAlt().get(599).getVec3d().x - REF.getListAlt().get(598).getVec3d().x;
      List list2 = REF.getListAlt();
      boolean flag = false;
      int num = 0;
      Iterator iter = list2.iterator();

      int num2;
      while (true) {
         if (!iter.hasNext()) {
            num2 = -1;
            break;
         }

         Object obj = iter.next();
         MovementSimulationState movementSimulationState = (MovementSimulationState)obj;
         boolean flag2 = false;
         if (movementSimulationState.getVec3d().x >= 100.5) {
            num2 = num;
            break;
         }

         num++;
      }

      int num3 = num2 + 1;
      return num3 - 100.0 / dVal;
   }

   public static final boolean matches(MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getVec3dNext().horizontalLength() == 0.0;
   }

   public static final MovementSimulationInput computeNext(int i, MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new MovementSimulationInput(0.0, 0.0, false, false, false, false, REFNext, null, null, 447, null);
   }

   public static final double getDouble_13() {
      MovementSimulationState movementSimulationState = REF.getListAlt().get(300);
      double dVal = movementSimulationState.getVec3d().x - REF.getListAlt().get(299).getVec3d().x;
      List list2 = REF.computeList(REF.get(), movementSimulationState, 600, st -> matches((MovementSimulationState)st), (idx, st) -> computeNext((Integer)idx, (MovementSimulationState)st));
      return list2.size() - (((MovementSimulationState)CollectionsKt.last(list2)).getVec3d().x - movementSimulationState.getVec3d().x) / dVal;
   }

   public static final MovementSimulationInput computeMain(int i, MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return MovementSimulationInput.compute(REFMain, 0.0, 0.0, arg.checkNext(), false, false, false, null, null, null, 507, null);
   }

   public static final double getDoubleCore() {
      List list2 = computeList(REF, REF.get(), REF.computeAlt(0.5), 600, null, (idx, st) -> computeMain((Integer)idx, (MovementSimulationState)st), 8, null);
      return (((MovementSimulationState)list2.get(599)).getVec3d().x - ((MovementSimulationState)list2.get(299)).getVec3d().x) / 300;
   }

   public static final double getDoubleNext() {
      List list2 = computeList(REF, REF.compute(400, (Integer)null), REF.compute(0.5), 400, null, (ticks, st) -> MeasuredMotion.compute((int)ticks, (MovementSimulationState)st), 8, null);
      return (((MovementSimulationState)list2.get(399)).getVec3d().x - ((MovementSimulationState)list2.get(199)).getVec3d().x) / 200;
   }

   public static final double[] getAlt() {
      int num = 0;
      double[] dValArr = new double[2];

      while (num < 2) {
         int num2 = num;
         dValArr[num2] = REF.computeDouble(num2);
         num++;
      }

      return dValArr;
   }

   public static final boolean matches(double d, MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.checkNext() && !arg.checkExtra() && arg.getVec3d().x >= d + 0.5;
   }

   public static final Unit computeUnit(int i, Integer integer, Function2 function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      int num = -4;
      int num2 = i + 40;
      if (num <= num2) {
         while (true) {
            for (int num3 = -2; num3 < 3; num3++) {
               function2.invoke(new BlockPos(num, 60, num3), SnapshotBlockPhysics.wo.getAlt());
               int num4 = num >= i && integer != null ? 63 + integer - 1 : 63;
               int num5 = 61;
               if (num5 <= num4) {
                  while (true) {
                     function2.invoke(new BlockPos(num, num5, num3), num >= i && integer != null ? SnapshotBlockPhysics.wo.getAlt() : REF.compute(num5 == 63));
                     if (num5 == num4) {
                        break;
                     }

                     num5++;
                  }
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      return Unit.INSTANCE;
   }

   public static final double getDouble() {
      return ((Number)REF.getPairAlt().getFirst()).doubleValue();
   }

   public static final double getDoubleExtra() {
      return ((Number)REF.getPairAlt().getSecond()).doubleValue();
   }

   public static final Unit computeUnit(int i, Function2 function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      function2.invoke(new BlockPos(0, i, 0), REF.compute(true));
      function2.invoke(new BlockPos(0, 60, 0), SnapshotBlockPhysics.wo.getAlt());
      return Unit.INSTANCE;
   }

   public static final MovementSimulationInput compute(int i, MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new MovementSimulationInput(0.0, 0.0, false, true, false, false, REFNext, null, null, 439, null);
   }

   public static final Pair getPair() {
      byte byteVal = 80;
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = REF.compute(4, MeasuredMotion::computeUnit);
      MovementSimulationState.Companion companion = MovementSimulationState.REF;
      PlayerPhysicsProfile playerPhysicsProfile = REFAlt;
      Vec3d vec = new Vec3d(0.5, byteVal, 0.5);
      Rotation rot = REFNext;
      Vec3d vec2 = Vec3d.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
      MovementSimulationState movementSimulationState = MovementSimulationState.Companion.compute(companion, playerPhysicsProfile, vec, rot, vec2, false, false, false, 96, null);
      List list2 = computeList(REF, snapshotSimulationEnvironment, movementSimulationState, 200, null, (idx, st) -> compute((Integer)idx, (MovementSimulationState)st), 8, null);
      List list3 = list2;
      boolean flag = false;
      int num = 0;
      Iterator iter = list3.iterator();

      int num2 = -1;
      while (true) {
         if (!iter.hasNext()) {
            num2 = -1;
            break;
         }

         Object obj = iter.next();
         MovementSimulationState movementSimulationState2 = (MovementSimulationState)obj;
         boolean flag2 = false;
         if (!movementSimulationState2.checkExtra()) {
            num2 = num;
            break;
         }

         num++;
      }

      int num3 = num2;
      return TuplesKt.to((double)(num3 + 1), byteVal - ((MovementSimulationState)list2.get(num3)).getVec3d().y);
   }

   public static final Unit computeUnit(HashMap hashMap, BlockPos blockPos, SnapshotBlockPhysics arg) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(arg, "");
      hashMap.put(blockPos, arg);
      return Unit.INSTANCE;
   }

   public static final boolean matchesAlt(MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return false;
   }
}
