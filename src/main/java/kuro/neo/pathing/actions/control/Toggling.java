package kuro.neo.pathing.actions.control;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.BlockUse;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.physics.Turning;
import kuro.neo.pathing.world.edit.DoorRules;
import kuro.neo.pathing.world.edit.ToggleTarget;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import kuro.neo.pathing.world.snapshot.EditableEnvironment;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Toggling implements ControlProgram {
   @NotNull
   public static final Toggling.Companion REF = new Toggling.Companion();
   @NotNull
   public final ControlProgram ref;
   @NotNull
   public EditableEnvironment refAlt;
   @NotNull
   public final PlayerPhysicsProfile refNext;
   @NotNull
   public final Turning refMain;
   @NotNull
   public final List<ToggleTarget> list;
   @NotNull
   public final List<Stance> listAlt;
   @Nullable
   public final Map<BlockPos, Boolean> map;
   @NotNull
   public final EditableEnvironment refSub;
   @Nullable
   public Rotation refExtra;
   @NotNull
   public Rotation refCore;
   public int count;
   @NotNull
   public List<BlockPos> listNext;
   @NotNull
   public List<List<ToggleTarget>> listMain;
   @NotNull
   public final HashMap<BlockPos, Toggling.Sight> mapAlt;
   @NotNull
   public final HashMap<BlockPos, Vec3d> mapNext;
   public boolean flag;
   public int countAlt;
   @NotNull
   public final HashMap<BlockPos, Integer> mapMain;
   @Deprecated
   public static final double VALUE = 1.0;
   @Deprecated
   public static final double VALUEAlt = 0.5;
   @Deprecated
   public static final double VALUENext = 22.5;
   @Deprecated
   public static final double VALUEMain = 0.2;
   @Deprecated
   public static final int COUNT = 12;
   @Deprecated
   public static final double VALUESub = 1.0E-9;
   @Deprecated
   public static final double VALUEExtra = 1.0;
   @Deprecated
   public static final double VALUECore = 0.75;
   @Deprecated
   public static final double VALUEAux = 1.5;
   @Deprecated
   public static final int COUNTAlt = 1;
   @Deprecated
   public static final double VALUE_8 = 0.1;
   @Deprecated
   public static final double VALUE_9 = 67.5;
   @Deprecated
   public static final int COUNTNext = 20;
   @Deprecated
   public static final double VALUE_10 = 0.25;
   @Deprecated
   public static final double VALUE_11 = 10.0;
   @Deprecated
   public static final int COUNTMain = 10;
   @NotNull
   public static final Set<Double> SET;
   @NotNull
   public static final List<Pair<Double, Double>> LIST;
   @NotNull
   public static final List<Double> LISTAlt;
   @NotNull
   public static final List<Double> LISTNext;
   @NotNull
   public static final double[] VALUEARRAY;

   public Toggling(
      @NotNull ControlProgram arg,
      @NotNull EditableEnvironment arg2,
      @NotNull PlayerPhysicsProfile arg3,
      @NotNull Turning arg4,
      @NotNull List<ToggleTarget> list,
      @NotNull List<Stance> list2,
      @Nullable Map<BlockPos, Boolean> map,
      @Nullable Rotation arg5
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.refMain = arg4;
      this.list = list;
      this.listAlt = list2;
      this.map = map;
      this.refSub = this.refAlt;
      this.refExtra = arg5;
      this.refCore = Rotation.REF.get();
      Set set = this.map != null ? this.map.keySet() : null;
      if (set == null) {
         set = SetsKt.emptySet();
      }

      Iterable items = this.list;
      Set set2 = set;
      Toggling toggling = this;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         ToggleTarget toggleTarget = (ToggleTarget)obj;
         ArrayList list6 = list5;
         boolean flag4 = false;
         list6.add(toggleTarget.getBlockPos());
      }

      List list7 = list5;
      toggling.listNext = CollectionsKt.distinct(SetsKt.plus(set2, list7));
      items = this.list;
      toggling = this;
      flag2 = false;
      items2 = items;
      Map map2 = new LinkedHashMap();
      flag3 = false;

      for (Object obj2 : items2) {
         ToggleTarget toggleTarget2 = (ToggleTarget)obj2;
         boolean flag5 = false;
         BlockPos blockPos2 = toggleTarget2.getBlockPos();
         Map map3 = map2;
         BlockPos blockPos3 = blockPos2;
         boolean flag6 = false;
         Object obj3 = map3.get(blockPos3);
         Object obj4;
         if (obj3 == null) {
            boolean flag7 = false;
            List list8 = new ArrayList();
            map3.put(blockPos3, list8);
            obj4 = list8;
         } else {
            obj4 = obj3;
         }

         List list9 = (List)obj4;
         list9.add(obj2);
      }

      items = map2.values();
      toggling = toggling;
      flag2 = false;
      items2 = items;
      list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      flag3 = false;

      for (Object obj5 : items2) {
         List list10 = (List)obj5;
         ArrayList list11 = list5;
         boolean flag8 = false;
         Iterable items3 = list10;
         boolean flag9 = false;
         list11.add(CollectionsKt.sortedWith(items3, new Toggling$Part()));
      }

      toggling.listMain = list5;
      this.mapAlt = new HashMap<>();
      this.mapNext = new HashMap<>();
      this.countAlt = -1;
      this.mapMain = new HashMap<>();
   }

   public Toggling(
      ControlProgram arg,
      EditableEnvironment arg2,
      PlayerPhysicsProfile arg3,
      Turning arg4,
      List list,
      List list2,
      Map map,
      Rotation arg5,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, arg4, list, ((i & 32) != 0 ? CollectionsKt.emptyList() : list2), ((i & 64) != 0 ? null : map), ((i & 128) != 0 ? null : arg5));
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return MovementSimulationInput.compute(this.compute(i, arg), 0.0, 0.0, false, false, false, false, null, null, this.refExtra, 255, null);
   }

   public final boolean matches(int i) {
      if (this.countAlt < 0) {
         this.countAlt = i;
      }

      return this.flag && i - this.countAlt < 20;
   }

   public final MovementSimulationInput compute(int i, MovementSimulationState arg) {
      Rotation rot = this.refExtra;
      MovementSimulationInput movementSimulationInput = this.ref
         .input(
            i,
            rot == null
               ? arg
               : MovementSimulationState.compute(
                  arg,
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
                  this.refCore,
                  4194301,
                  null
               )
         );
      if (rot != null) {
         Rotation rot2 = movementSimulationInput.get();
         if (rot2 == null) {
            rot2 = rot;
         }

         Rotation rot3 = rot2;
         this.refCore = new Rotation(Rotation.REF.computeDouble(rot3.getDoubleNext() - rot.getDoubleNext()), rot3.getDouble() - rot.getDouble());
         this.refExtra = rot3;
      }

      this.apply(arg);
      List list5 = this.getListMain();
      List list6 = this.computeList(arg);
      List list7 = this.computeList(arg, list5);
      BlockUse blockUse = list7.isEmpty() && list6.isEmpty() ? null : DoorRules.tZ.compute(this.refAlt, arg, this.refNext, CollectionsKt.plus(list7, list6));
      this.flag = blockUse != null && list6.contains(blockUse.getBlockPos());
      if (blockUse == null) {
         return this.compute(arg, movementSimulationInput, list7, this.computeList(list5), list6, this.computeListAlt(arg), this.matches(arg, list5));
      }

      List list8 = DoorRules.tZ.computeList(this.refAlt, arg, this.refNext, blockUse);
      if (list8 != null) {
         List list9 = list8;
         boolean flag2 = false;
         this.refAlt = this.refAlt.compute(list9);
      }

      List list10 = this.getListMain();
      return MovementSimulationInput.compute(
         this.compute(arg, movementSimulationInput, this.computeList(arg, list10), this.computeList(list10), this.computeList(arg), this.computeListAlt(arg), this.matches(arg, list10)),
         0.0,
         0.0,
         false,
         false,
         false,
         false,
         null,
         blockUse,
         null,
         383,
         null
      );
   }

   public final List<BlockPos> computeList(MovementSimulationState arg, List<ToggleTarget> list) {
      Iterable items = list;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         ToggleTarget toggleTarget = (ToggleTarget)obj;
         boolean flag4 = false;
         if (this.count >= toggleTarget.getInt() && this.matches(arg, toggleTarget)) {
            list5.add(obj);
         }
      }

      items = list5;
      flag2 = false;
      items2 = items;
      list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      flag3 = false;

      for (Object obj2 : items2) {
         ToggleTarget toggleTarget2 = (ToggleTarget)obj2;
         ArrayList list6 = list5;
         boolean flag5 = false;
         list6.add(toggleTarget2.getBlockPos());
      }

      return list5;
   }

   public final boolean matches(MovementSimulationState arg, List<ToggleTarget> list) {
      if (arg.checkNext()) {
         List<ToggleTarget> list5 = list;
         boolean flag2 = false;
         boolean flag3;
         if (list5 instanceof Collection && ((Collection)list5).isEmpty()) {
            flag3 = false;
         } else {
            label42: {
               for (Object obj : list5) {
                  ToggleTarget toggleTarget = (ToggleTarget)obj;
                  boolean flag4 = false;
                  if (toggleTarget.getIntNext() <= this.count) {
                     flag3 = true;
                     break label42;
                  }
               }

               flag3 = false;
            }
         }

         if (!flag3) {
            return false;
         }
      }

      return true;
   }

   public final List<ToggleTarget> getListMain() {
      Iterable items = this.listMain;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag3 = false;
      Iterable items3 = items2;
      boolean flag4 = false;

      for (Object obj : items3) {
         Object obj2 = obj;
         boolean flag5 = false;
         List list6 = (List)obj2;
         boolean flag6 = false;
         Iterable items4 = list6;
         boolean flag7 = false;
         Iterator iter = items4.iterator();

         Object obj3;
         while (true) {
            if (!iter.hasNext()) {
               obj3 = null;
               break;
            }

            Object obj4 = iter.next();
            ToggleTarget toggleTarget = (ToggleTarget)obj4;
            boolean flag8 = false;
            if (this.matches(toggleTarget, 0)) {
               obj3 = (ToggleTarget)obj4;
               break;
            }
         }

         obj3 = obj3;
         if (obj3 == null) {
            obj3 = null;
         } else {
            ToggleTarget toggleTarget2;
            boolean flag9 = false;
            label50: {
               ToggleTarget toggleTarget3 = (ToggleTarget)obj3;
               toggleTarget2 = toggleTarget3;
               ToggleTarget toggleTarget4 = toggleTarget2;
               flag7 = false;
               SnapshotBlockPhysics snapshotBlockPhysics = this.refAlt.computeAlt(toggleTarget4.getBlockPos().getX(), toggleTarget4.getBlockPos().getY(), toggleTarget4.getBlockPos().getZ());
               if (snapshotBlockPhysics != null) {
                  DoorToggle doorToggle = snapshotBlockPhysics.get_11();
                  if (doorToggle != null) {
                     DoorToggle doorToggle2 = doorToggle;
                     boolean flag10 = false;
                     flag9 = doorToggle2.check() != toggleTarget3.check();
                     break label50;
                  }
               }

               flag9 = false;
            }

            obj3 = flag9 ? toggleTarget2 : null;
         }

         if (obj3 != null) {
            ToggleTarget toggleTarget5 = (ToggleTarget)obj3;
            boolean flag11 = false;
            list5.add(toggleTarget5);
         }
      }

      return list5;
   }

   public final List<BlockPos> computeList(List<ToggleTarget> list) {
      Iterable items = list;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         ToggleTarget toggleTarget = (ToggleTarget)obj;
         boolean flag4 = false;
         if (this.count + 1 >= toggleTarget.getInt()) {
            list5.add(obj);
         }
      }

      items = list5;
      flag2 = false;
      items2 = items;
      list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      flag3 = false;

      for (Object obj2 : items2) {
         ToggleTarget toggleTarget2 = (ToggleTarget)obj2;
         ArrayList list6 = list5;
         boolean flag5 = false;
         list6.add(toggleTarget2.getBlockPos());
      }

      return list5;
   }

   public final boolean matches(MovementSimulationState arg, ToggleTarget arg2) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.refAlt.computeAlt(arg2.getBlockPos().getX(), arg2.getBlockPos().getY(), arg2.getBlockPos().getZ());
      if (snapshotBlockPhysics != null) {
         DoorToggle doorToggle = snapshotBlockPhysics.get_11();
         if (doorToggle != null) {
            DoorToggle doorToggle2 = doorToggle;
            VoxelShape voxelShape2 = (arg2.check() ? doorToggle2.getSub() : doorToggle2.getMain()).getVoxelShape();
            if (this.matches(arg, arg2.getBlockPos(), voxelShape2, 0.0)) {
               if (doorToggle2.getIntAlt() == 0) {
                  return true;
               }

               BlockPos blockPos2 = arg2.getBlockPos().up(doorToggle2.getIntAlt());
               Intrinsics.checkNotNullExpressionValue(blockPos2, "");
               if (this.matches(arg, blockPos2, voxelShape2, 0.0)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public final void apply(MovementSimulationState arg) {
      int num = this.count + 1;

      for (int num2 = this.listAlt.size(); num < num2; num++) {
         Stance stance = this.listAlt.get(num);
         if (Math.hypot(stance.getIntExtra() + 0.5 - arg.getVec3d().x, stance.getInt() + 0.5 - arg.getVec3d().z) < 0.75
            && Math.abs(stance.getIntSub() - arg.getVec3d().y) < 1.5) {
            this.count = num;
         }
      }
   }

   public final List<BlockPos> computeList(MovementSimulationState arg) {
      return this.computeList(arg, 0);
   }

   public final List<BlockPos> computeListAlt(MovementSimulationState arg) {
      Iterable items = this.computeList(arg, 1);
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         BlockPos blockPos2 = (BlockPos)obj;
         boolean flag4 = false;
         if (!this.matches(blockPos2, 0)) {
            list5.add(obj);
         }
      }

      return list5;
   }

   public final List<BlockPos> computeList(MovementSimulationState arg, int i) {
      if (this.map == null) {
         return CollectionsKt.emptyList();
      }

      Map map2 = this.map;
      Iterable items = this.listNext;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         boolean flag4;
         Object obj2 = null;
         label60: {
            BlockPos blockPos2 = (BlockPos)obj;
            boolean flag5 = false;
            SnapshotBlockPhysics snapshotBlockPhysics = this.refAlt.computeAlt(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
            if (snapshotBlockPhysics != null) {
               DoorToggle doorToggle = snapshotBlockPhysics.get_11();
               if (doorToggle != null) {
                  DoorToggle doorToggle2 = doorToggle;
                  Boolean flagObj = (Boolean)map2.get(blockPos2);
                  boolean flag6;
                  if (flagObj != null) {
                     flag6 = flagObj;
                  } else {
                     label53: {
                        SnapshotBlockPhysics snapshotBlockPhysics2 = this.refSub.computeAlt(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
                        if (snapshotBlockPhysics2 != null) {
                           DoorToggle doorToggle3 = snapshotBlockPhysics2.get_11();
                           if (doorToggle3 != null) {
                              obj2 = doorToggle3.check();
                              break label53;
                           }
                        }

                        obj2 = null;
                     }

                     if (obj2 == null) {
                        flag4 = false;
                        break label60;
                     }

                     flag6 = (Boolean)obj2;
                  }

                  boolean flag7 = flag6;
                  flag4 = doorToggle2.check() != flag7
                     && this.matches(blockPos2, i)
                     && (
                        i > 0
                           || this.matchesAlt(arg, blockPos2)
                              && matches(this, arg, blockPos2, doorToggle2.compute(flag7).getVoxelShape(), 0.0, 8, null)
                              && !DoorRules.tZ.matches(arg, blockPos2, doorToggle2.getExtra().getVoxelShape())
                     );
                  break label60;
               }
            }

            flag4 = false;
         }

         if (flag4) {
            list5.add(obj);
         }
      }

      return list5;
   }

   public final boolean matches(BlockPos blockPos, int i) {
      List<ToggleTarget> list5 = this.list;
      boolean flag2 = false;
      boolean flag3;
      if (list5 instanceof Collection && ((Collection)list5).isEmpty()) {
         flag3 = true;
      } else {
         Iterator iter = list5.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag3 = true;
               break;
            }

            Object obj = iter.next();
            ToggleTarget toggleTarget = (ToggleTarget)obj;
            boolean flag4 = false;
            if (toggleTarget.getBlockPos().getX() == blockPos.getX()
               && toggleTarget.getBlockPos().getZ() == blockPos.getZ()
               && Math.abs(toggleTarget.getBlockPos().getY() - blockPos.getY()) <= 1
               && this.matches(toggleTarget, i)) {
               flag3 = false;
               break;
            }
         }
      }

      return flag3;
   }

   public final boolean matches(ToggleTarget arg, int i) {
      return Math.min(arg.getIntNext() + 1, CollectionsKt.getLastIndex(this.listAlt)) > this.count + i;
   }

   public final boolean matchesAlt(MovementSimulationState arg, BlockPos blockPos) {
      return (blockPos.getX() + 0.5 - arg.getVec3d().x) * arg.getVec3dNext().x + (blockPos.getZ() + 0.5 - arg.getVec3d().z) * arg.getVec3dNext().z <= 0.0;
   }

   public final boolean matches(MovementSimulationState arg, BlockPos blockPos, VoxelShape voxelShape, double d) {
      Box box2 = arg.getBox().expand(d);
      Intrinsics.checkNotNullExpressionValue(box2, "");
      Box box3 = box2;
      List list5 = voxelShape.getBoundingBoxes();
      Intrinsics.checkNotNullExpressionValue(list5, "");
      List list6 = list5;
      boolean flag2 = false;
      boolean flag3;
      if (list6 instanceof Collection && ((Collection)list6).isEmpty()) {
         flag3 = true;
      } else {
         Iterator iter = list6.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag3 = true;
               break;
            }

            Object obj = iter.next();
            Box box4 = (Box)obj;
            boolean flag4 = false;
            if (box4.offset(blockPos).intersects(box3)) {
               flag3 = false;
               break;
            }
         }
      }

      return flag3;
   }

   public static boolean matches(Toggling arg, MovementSimulationState arg2, BlockPos blockPos, VoxelShape voxelShape, double d, int i, Object object) {
      if ((i & 8) != 0) {
         d = 0.1;
      }

      return arg.matches(arg2, blockPos, voxelShape, d);
   }

   public final MovementSimulationInput compute(
      MovementSimulationState arg,
      MovementSimulationInput arg2,
      List<? extends BlockPos> list,
      List<? extends BlockPos> list2,
      List<? extends BlockPos> list3,
      List<? extends BlockPos> list4,
      boolean bl
   ) {
      Rotation rot = arg2.get();
      if (rot == null) {
         return arg2;
      }

      Rotation rot2 = rot;
      boolean flag2 = this.matches(arg, arg2);
      if (!arg.checkExtra() && this.matches(arg2)) {
         Vec3d vec = DoorRules.tZ.computeVec3d(arg, this.refNext);
         Double dObj = this.computeDouble(rot2, arg2);
         if (!bl) {
            Iterable items = list3;
            boolean flag3 = false;

            for (BlockPos blockPos2 : (Iterable<BlockPos>)CollectionsKt.sortedWith(items, new Toggling$Part2(this, vec))) {
               if (this.matches(arg, vec, blockPos2)) {
                  rot = this.compute(vec, blockPos2, this.refNext.getDouble_27(), dObj, LISTNext, arg.getNext(), 22.5);
                  if (rot != null) {
                     Rotation rot3 = rot;
                     this.flag = true;
                     MovementSimulationInput movementSimulationInput = this.compute(arg, arg2, rot2, rot3, dObj, false);
                     return this.matches(arg, blockPos2)
                        ? MovementSimulationInput.compute(movementSimulationInput, 0.0, 0.0, false, false, false, false, null, null, null, 488, null)
                        : movementSimulationInput;
                  }
               }
            }
         }

         if (flag2 && arg2.checkCore() && arg.checkNext()) {
            return this.compute(arg, arg2);
         }

         List list5 = flag2 ? LISTAlt : LISTNext;
         double dVal = this.refNext.getDouble_27() + 1.0;

         for (BlockPos blockPos3 : list) {
            Rotation rot4 = compute(this, vec, blockPos3, dVal, dObj, list5, arg.getNext(), 0.0, 64, null);
            if (rot4 != null) {
               Rotation rot5 = rot4;
               boolean flag4 = false;
               return this.compute(arg, arg2, rot2, rot5, dObj, flag2);
            }

            if (flag2) {
               rot4 = compute(this, vec, blockPos3, dVal, dObj, LISTNext, arg.getNext(), 0.0, 64, null);
               if (rot4 != null) {
                  Rotation rot6 = rot4;
                  boolean flag5 = false;
                  return this.compute(arg, arg2, rot2, rot6, dObj, false);
               }
            }
         }

         Iterator iter = list3.iterator();

         while (true) {
            if (iter.hasNext()) {
               BlockPos blockPos4 = (BlockPos)iter.next();
               boolean flag6 = false;
               Rotation rot7 = this.compute(vec, blockPos4, this.refNext.getDouble_27(), dObj, LISTNext, arg.getNext(), 22.5);
               if (rot7 == null) {
                  continue;
               }

               rot = rot7;
               break;
            }

            rot = null;
            break;
         }

         Rotation rot8 = rot;
         if (rot8 != null) {
            Rotation rot9 = rot8;
            boolean flag7 = false;
            this.flag = true;
            return this.compute(arg, arg2, rot2, rot9, dObj, false);
         }

         iter = list4.iterator();

         while (true) {
            if (iter.hasNext()) {
               BlockPos blockPos5 = (BlockPos)iter.next();
               boolean flag8 = false;
               Rotation rot10 = this.compute(vec, blockPos5, this.refNext.getDouble_27(), dObj, LISTNext, arg.getNext(), 22.5);
               if (rot10 == null) {
                  continue;
               }

               rot = rot10;
               break;
            }

            rot = null;
            break;
         }

         rot8 = rot;
         if (rot8 != null) {
            Rotation rot11 = rot8;
            boolean flag9 = false;
            return this.compute(arg, arg2, rot2, rot11, dObj, false);
         }

         iter = list2.iterator();

         while (true) {
            if (iter.hasNext()) {
               BlockPos blockPos6 = (BlockPos)iter.next();
               boolean flag10 = false;
               Rotation rot12 = list.contains(blockPos6) ? null : compute(this, vec, blockPos6, dVal, dObj, list5, arg.getNext(), 0.0, 64, null);
               if (rot12 == null) {
                  continue;
               }

               rot = rot12;
               break;
            }

            rot = null;
            break;
         }

         rot8 = rot;
         if (rot8 != null) {
            Rotation rot13 = rot8;
            boolean flag11 = false;
            return this.compute(arg, arg2, rot2, rot13, dObj, flag2);
         } else {
            return this.compute(arg, arg2);
         }
      } else {
         return this.compute(arg, arg2);
      }
   }

   public final MovementSimulationInput compute(
      MovementSimulationState arg, MovementSimulationInput arg2, Rotation arg3, Rotation arg4, Double double_, boolean bl
   ) {
      if (this.refExtra == null) {
         this.refExtra = arg3;
      }

      Rotation rot = Turning.compute(this.refMain, arg, arg4, 0.0, 4, null);
      return double_ == null
         ? MovementSimulationInput.compute(arg2, 0.0, 0.0, false, false, false, false, rot, null, null, 447, null)
         : this.compute(arg2, rot, double_, bl);
   }

   public final Rotation compute(Vec3d vec3d, BlockPos blockPos, double d, Double double_, List<Double> list, Rotation arg, double e) {
      if (!this.matches(vec3d, blockPos, d)) {
         return null;
      }

      if (double_ == null) {
         return this.compute(vec3d, blockPos, d, arg);
      }

      List list5 = DoorRules.tZ.computeList(this.refAlt, blockPos);
      List list6 = list5;
      boolean flag2 = false;
      Iterable items = list6;
      ArrayList list7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
      boolean flag3 = false;

      for (Object obj : items) {
         Box box2 = (Box)obj;
         ArrayList list8 = list7;
         boolean flag4 = false;
         list8.add(this.compute(vec3d, box2));
      }

      List list9 = list7;
      Toggling.Sight sight = this.mapAlt.get(blockPos);
      if (sight != null) {
         Toggling.Sight sight2 = sight;
         Toggling.Sight sight3 = sight2;
         flag3 = false;
         sight = list.contains(sight3.getDoubleAlt()) && sight3.getInt() < list5.size() ? sight2 : null;
         if (sight != null) {
            Toggling.Sight sight4 = sight;
            flag3 = false;
            Toggling.Aim aim = this.compute(
               vec3d, (Box)list5.get(sight4.getInt()), (Toggling.Span)list9.get(sight4.getInt()), double_ - sight4.getDoubleAlt(), sight4.getDouble()
            );
            if (aim != null) {
               Toggling.Aim aim2 = aim;
               Toggling.Aim aim3 = aim2;
               boolean flag5 = false;
               Toggling.Aim aim4 = aim3.getDouble() <= e && DoorRules.tZ.matches(this.refAlt, vec3d, aim3.get(), blockPos, d) ? aim2 : null;
               if (aim4 != null) {
                  aim3 = aim4;
                  flag5 = false;
                  return aim3.get();
               }
            }
         }
      }

      list6 = new ArrayList();
      Iterator iter = list.iterator();

      while (iter.hasNext()) {
         double dVal = ((Number)iter.next()).doubleValue();
         Iterator iter2 = list5.iterator();
         int num = 0;

         while (iter2.hasNext()) {
            int num2 = num++;
            Box box3 = (Box)iter2.next();
            if (!(((Toggling.Span)list9.get(num2)).computeDoubleAlt(double_ - dVal) > e)) {
               double[] dValArr = VALUEARRAY;
               int num3 = 0;

               for (int num4 = dValArr.length; num3 < num4; num3++) {
                  double dVal2 = dValArr[num3];
                  Toggling.Aim aim5 = this.compute(vec3d, box3, (Toggling.Span)list9.get(num2), double_ - dVal, dVal2);
                  if (aim5 != null) {
                     Toggling.Aim aim6 = aim5;
                     list6.add(TuplesKt.to(new Toggling.Sight(dVal, num2, dVal2), aim6));
                  }
               }
            }
         }
      }

      List list10 = list6;
      Function1[] fnArr = new Function1[]{a -> computeComparable((Pair)a), a -> computeComparable(this, arg, (Pair)a)};
      CollectionsKt.sortWith(list10, ComparisonsKt.compareBy(fnArr));

      for (Pair pair2 : (Iterable<Pair>)CollectionsKt.take(list6, 12)) {
         Toggling.Sight sight5 = (Toggling.Sight)pair2.component1();
         Toggling.Aim aim7 = (Toggling.Aim)pair2.component2();
         if (DoorRules.tZ.matches(this.refAlt, vec3d, aim7.get(), blockPos, d)) {
            this.mapAlt.put(blockPos, sight5);
            return aim7.get();
         }
      }

      this.mapAlt.remove(blockPos);
      return null;
   }

   public static Rotation compute(
      Toggling arg, Vec3d vec3d, BlockPos blockPos, double d, Double double_, List list, Rotation arg2, double e, int i, Object object
   ) {
      if ((i & 64) != 0) {
         e = 0.5;
      }

      return arg.compute(vec3d, blockPos, d, double_, list, arg2, e);
   }

   public final Toggling.Span compute(Vec3d vec3d, Box box) {
      double dVal = this.computeDouble(vec3d, (box.minX + box.maxX) / 2, (box.minZ + box.maxZ) / 2);
      if (vec3d.x > box.minX && vec3d.x < box.maxX && vec3d.z > box.minZ && vec3d.z < box.maxZ) {
         return new Toggling.Span(dVal, null, null);
      }

      double dVal2 = Double.POSITIVE_INFINITY;
      double dVal3 = Double.NEGATIVE_INFINITY;
      double[] dValArr = new double[]{box.minX, box.maxX};
      double[] dValArr2 = dValArr;
      int num = 0;

      for (int num2 = dValArr2.length; num < num2; num++) {
         double dVal4 = dValArr2[num];
         double[] dValArr3 = new double[]{box.minZ, box.maxZ};
         double[] dValArr4 = dValArr3;
         int num3 = 0;

         for (int num4 = dValArr4.length; num3 < num4; num3++) {
            double dVal5 = dValArr4[num3];
            double dVal6 = Rotation.REF.computeDouble(this.computeDouble(vec3d, dVal4, dVal5) - dVal);
            dVal2 = Math.min(dVal2, dVal6);
            dVal3 = Math.max(dVal3, dVal6);
         }
      }

      double dVal7 = (dVal3 - dVal2) * 0.2;
      return new Toggling.Span(dVal, dVal2 + dVal7, dVal3 - dVal7);
   }

   public final Toggling.Aim compute(Vec3d vec3d, Box box, Toggling.Span arg, double d, double e) {
      double dVal = arg.computeDouble(d);
      double dVal2 = Math.toRadians(dVal);
      Double dObj = this.computeDouble(vec3d, box, -Math.sin(dVal2), Math.cos(dVal2));
      if (dObj != null) {
         double dVal3 = dObj;
         double dVal4 = box.minY + (box.maxY - box.minY) * e;
         return new Toggling.Aim(new Rotation(dVal, Math.toDegrees(MathHelper.atan2(vec3d.y - dVal4, dVal3))), Math.abs(Rotation.REF.computeDouble(dVal - d)));
      } else {
         return null;
      }
   }

   public final double computeDouble(Vec3d vec3d, double d, double e) {
      return Math.toDegrees(MathHelper.atan2(e - vec3d.z, d - vec3d.x)) - 90.0;
   }

   public final Double computeDouble(Vec3d vec3d, Box box, double d, double e) {
      ClosedFloatingPointRange closedFloatingPointRange = this.computeClosedFloatingPointRange(vec3d.x, d, box.minX, box.maxX);
      if (closedFloatingPointRange == null) {
         return null;
      }

      ClosedFloatingPointRange closedFloatingPointRange2 = closedFloatingPointRange;
      closedFloatingPointRange = this.computeClosedFloatingPointRange(vec3d.z, e, box.minZ, box.maxZ);
      if (closedFloatingPointRange == null) {
         return null;
      }

      ClosedFloatingPointRange closedFloatingPointRange3 = closedFloatingPointRange;
      double dVal = Math.max(((Number)closedFloatingPointRange2.getStart()).doubleValue(), Math.max(((Number)closedFloatingPointRange3.getStart()).doubleValue(), 0.0));
      double dVal2 = Math.min(((Number)closedFloatingPointRange2.getEndInclusive()).doubleValue(), ((Number)closedFloatingPointRange3.getEndInclusive()).doubleValue());
      return dVal2 <= dVal ? null : (dVal + dVal2) / 2;
   }

   public final ClosedFloatingPointRange<Double> computeClosedFloatingPointRange(double d, double e, double f, double g) {
      if (!(Math.abs(e) < 1.0E-9)) {
         double dVal = (f - d) / e;
         double dVal2 = (g - d) / e;
         return RangesKt.rangeTo(Math.min(dVal, dVal2), Math.max(dVal, dVal2));
      } else {
         return d > f && d < g ? RangesKt.rangeTo(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY) : null;
      }
   }

   public final Rotation compute(Vec3d vec3d, BlockPos blockPos, double d, Rotation arg) {
      Vec3d vec = this.mapNext.get(blockPos);
      if (vec != null) {
         Vec3d vec2 = vec;
         Vec3d vec3 = vec2;
         boolean flag2 = false;
         vec = vec3.squaredDistanceTo(vec3d) <= d * d ? vec2 : null;
         if (vec != null) {
            vec3 = vec;
            flag2 = false;
            Rotation rot = DoorRules.tZ.compute(vec3d, vec3);
            if (DoorRules.tZ.matches(this.refAlt, vec3d, rot, blockPos, d)) {
               return rot;
            }
         }
      }

      Vec3d vec4 = DoorRules.tZ.computeVec3d(this.refAlt, vec3d, blockPos, d, arg);
      if (vec4 == null) {
         this.mapNext.remove(blockPos);
      } else {
         this.mapNext.put(blockPos, vec4);
      }

      Rotation rot2;
      if (vec4 != null) {
         Vec3d vec5 = vec4;
         boolean flag3 = false;
         rot2 = DoorRules.tZ.compute(vec3d, vec5);
      } else {
         rot2 = null;
      }

      return rot2;
   }

   public final double computeDouble(Rotation arg, Rotation arg2) {
      return Math.abs(Rotation.REF.computeDouble(arg2.getDoubleNext() - arg.getDoubleNext())) + Math.abs(arg2.getDouble() - arg.getDouble());
   }

   public final boolean matches(MovementSimulationState arg, Vec3d vec3d, BlockPos blockPos) {
      Vec3d vec = vec3d.add(arg.getVec3dNext().x * 10.0, 0.0, arg.getVec3dNext().z * 10.0);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      Vec3d vec2 = vec;
      return !this.matches(vec2, blockPos, this.refNext.getDouble_27() - 0.25)
         || DoorRules.tZ.computeVec3d(this.refAlt, vec2, blockPos, this.refNext.getDouble_27(), arg.getNext()) == null;
   }

   public final boolean matches(MovementSimulationState arg, BlockPos blockPos) {
      if (!arg.checkNext()) {
         return false;
      }

      Object obj = this.mapMain.getOrDefault(blockPos, 0);
      Intrinsics.checkNotNullExpressionValue(obj, "");
      int num = ((Number)obj).intValue();
      if (num >= 10) {
         return false;
      }

      this.mapMain.put(blockPos, num + 1);
      return true;
   }

   public final boolean matches(Vec3d vec3d, BlockPos blockPos, double d) {
      return this.computeDouble(vec3d, blockPos) <= d * d;
   }

   public final double computeDouble(Vec3d vec3d, BlockPos blockPos) {
      double dVal = RangesKt.coerceIn(vec3d.x - (blockPos.getX() + 0.5), -0.5, 0.5);
      boolean flag2 = false;
      double dVal2 = vec3d.x - (blockPos.getX() + 0.5) - dVal;
      double dVal3 = RangesKt.coerceIn(vec3d.y - (blockPos.getY() + 0.5), -0.5, 0.5);
      boolean flag3 = false;
      double dVal4 = vec3d.y - (blockPos.getY() + 0.5) - dVal3;
      double dVal5 = RangesKt.coerceIn(vec3d.z - (blockPos.getZ() + 0.5), -0.5, 0.5);
      boolean flag4 = false;
      double dVal6 = vec3d.z - (blockPos.getZ() + 0.5) - dVal5;
      return dVal2 * dVal2 + dVal4 * dVal4 + dVal6 * dVal6;
   }

   public final MovementSimulationInput compute(MovementSimulationState arg, MovementSimulationInput arg2) {
      if (this.refExtra == null) {
         return arg2;
      }

      Rotation rot = this.refExtra;
      Rotation rot2 = arg2.get();
      if (rot2 == null) {
         rot2 = rot;
      }

      Rotation rot3 = rot2;
      if (this.refMain.matches(arg.getNext(), rot3) && Math.abs(arg.getMain().getDoubleNext()) + Math.abs(arg.getMain().getDouble()) <= 1.0) {
         this.refExtra = null;
         return arg2;
      }

      Rotation rot4 = Turning.compute(this.refMain, arg, rot3, 0.0, 4, null);
      Double dObj = this.computeDouble(rot3, arg2);
      if (dObj == null) {
         return MovementSimulationInput.compute(arg2, 0.0, 0.0, false, false, false, false, rot4, null, null, 447, null);
      }

      double dVal = dObj;
      return this.compute(arg2, rot4, dVal, this.matches(arg, arg2) && Math.abs(Rotation.REF.computeDouble(dVal - rot4.getDoubleNext())) <= 67.5);
   }

   public final MovementSimulationInput compute(MovementSimulationInput arg, Rotation arg2, double d, boolean bl) {
      double dVal = arg.getDoubleAlt();
      double dVal2 = arg.getDoubleNext();
      double dVal3 = Double.MAX_VALUE;

      for (Pair pair2 : LIST) {
         double dVal4 = ((Number)pair2.component1()).doubleValue();
         double dVal5 = ((Number)pair2.component2()).doubleValue();
         if (!bl || !(dVal4 <= 0.0)) {
            double dVal6 = Math.abs(Rotation.REF.computeDouble(arg2.getDoubleNext() + REF.computeDouble(dVal4, dVal5) - d));
            if (dVal6 < dVal3) {
               dVal3 = dVal6;
               dVal = dVal4;
               dVal2 = dVal5;
            }
         }
      }

      return MovementSimulationInput.compute(arg, dVal, dVal2, false, false, false, false, arg2, null, null, 444, null);
   }

   public final Double computeDouble(Rotation arg, MovementSimulationInput arg2) {
      return arg2.getDoubleAlt() == 0.0 && arg2.getDoubleNext() == 0.0
         ? null
         : arg.getDoubleNext() + REF.computeDouble(arg2.getDoubleAlt(), arg2.getDoubleNext());
   }

   public final boolean matches(MovementSimulationState arg, MovementSimulationInput arg2) {
      return arg2.checkSub() || arg.check();
   }

   public final boolean matches(MovementSimulationInput arg) {
      return SET.contains(arg.getDoubleAlt()) && SET.contains(arg.getDoubleNext());
   }

   public static final Comparable computeComparable(Pair pair) {
      Intrinsics.checkNotNullParameter(pair, "");
      return Math.rint(((Toggling.Aim)pair.getSecond()).getDouble());
   }

   public static final Comparable computeComparable(Toggling arg, Rotation arg2, Pair pair) {
      Intrinsics.checkNotNullParameter(pair, "");
      return arg.computeDouble(arg2, ((Toggling.Aim)pair.getSecond()).get());
   }

   static {
      Double[] dObjArr = new Double[]{-1.0, 0.0, 1.0};
      SET = SetsKt.setOf(dObjArr);
      Pair[] pairArr = new Pair[]{
         TuplesKt.to(1.0, 0.0),
         TuplesKt.to(1.0, 1.0),
         TuplesKt.to(1.0, -1.0),
         TuplesKt.to(0.0, 1.0),
         TuplesKt.to(0.0, -1.0),
         TuplesKt.to(-1.0, 1.0),
         TuplesKt.to(-1.0, -1.0),
         TuplesKt.to(-1.0, 0.0)
      };
      LIST = CollectionsKt.listOf(pairArr);
      Iterable items = LIST;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         Pair pair2 = (Pair)obj;
         boolean flag4 = false;
         if (((Number)pair2.getFirst()).doubleValue() > 0.0) {
            list5.add(obj);
         }
      }

      ArrayList list6 = list5;
      flag2 = false;
      items2 = list6;
      list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
      flag3 = false;

      for (Object obj2 : items2) {
         Pair pair3 = (Pair)obj2;
         ArrayList list7 = list5;
         boolean flag5 = false;
         list7.add(REF.computeDouble(((Number)pair3.getFirst()).doubleValue(), ((Number)pair3.getSecond()).doubleValue()));
      }

      LISTAlt = list5;
      Iterable items3 = LIST;
      flag2 = false;
      items2 = items3;
      list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
      flag3 = false;

      for (Object obj3 : items2) {
         Pair pair4 = (Pair)obj3;
         ArrayList list8 = list5;
         boolean flag6 = false;
         list8.add(REF.computeDouble(((Number)pair4.getFirst()).doubleValue(), ((Number)pair4.getSecond()).doubleValue()));
      }

      LISTNext = list5;
      double[] dValArr = new double[]{0.5, 0.25, 0.75};
      VALUEARRAY = dValArr;
   }

   public static final class Aim {
      @NotNull
      public final Rotation ref;
      public final double value;

      public Aim(@NotNull Rotation arg, double d) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref = arg;
         this.value = d;
      }

      @NotNull
      public final Rotation get() {
         return this.ref;
      }

      public final double getDouble() {
         return this.value;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final Set<Double> getSet() {
         return Toggling.SET;
      }

      @NotNull
      public final List<Pair<Double, Double>> getListAlt() {
         return Toggling.LIST;
      }

      @NotNull
      public final List<Double> getListNext() {
         return Toggling.LISTAlt;
      }

      @NotNull
      public final List<Double> getList() {
         return Toggling.LISTNext;
      }

      @NotNull
      public final double[] get() {
         return Toggling.VALUEARRAY;
      }

      public final double computeDouble(double d, double e) {
         return -Math.toDegrees(Math.atan2(e, d));
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Sight {
      public final double value;
      public final int count;
      public final double valueAlt;

      public Sight(double d, int i, double e) {
         this.value = d;
         this.count = i;
         this.valueAlt = e;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final int getInt() {
         return this.count;
      }

      public final double getDouble() {
         return this.valueAlt;
      }
   }

   public static final class Span {
      public final double value;
      @Nullable
      public final Double doubleVal;
      @Nullable
      public final Double doubleValAlt;

      public Span(double d, @Nullable Double double_, @Nullable Double double2) {
         this.value = d;
         this.doubleVal = double_;
         this.doubleValAlt = double2;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      @Nullable
      public final Double getDoubleNext() {
         return this.doubleVal;
      }

      @Nullable
      public final Double getDouble() {
         return this.doubleValAlt;
      }

      public final double computeDouble(double d) {
         return this.doubleVal != null && this.doubleValAlt != null
            ? this.value + Math.max(this.doubleVal, Math.min(Math.max(this.doubleVal, this.doubleValAlt), Rotation.REF.computeDouble(d - this.value)))
            : d;
      }

      public final double computeDoubleAlt(double d) {
         return Math.abs(Rotation.REF.computeDouble(this.computeDouble(d) - d));
      }
   }
}
