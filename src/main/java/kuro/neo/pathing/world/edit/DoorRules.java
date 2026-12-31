package kuro.neo.pathing.world.edit;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.physics.BlockUse;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import kuro.neo.pathing.world.snapshot.EditableEnvironment;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DoorRules {
   @NotNull
   public static final DoorRules tZ = new DoorRules();
   @NotNull
   public static final Box ua = new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
   public static final double ub = 0.001;
   public static final double uc = 0.05;
   @NotNull
   public static final double[] ud;
   public static final int ue = 16;

   @NotNull
   public final Vec3d computeVec3d(@NotNull MovementSimulationState arg, @NotNull PlayerPhysicsProfile arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      double dVal = arg.getBox().getLengthY();
      double dVal2 = Math.abs(dVal - arg2.getDouble_21()) < 0.001
         ? arg2.getDouble_31()
         : (Math.abs(dVal - arg2.getDouble_26()) < 0.001 ? arg2.getDoubleEx() : arg2.getDouble_11());
      return new Vec3d(arg.getVec3d().x, arg.getVec3d().y + dVal2, arg.getVec3d().z);
   }

   @NotNull
   public final Vec3d computeVec3d(@NotNull Rotation arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      float fVal = arg.getFloat() * (float) (Math.PI / 180.0);
      float fVal2 = -arg.getFloatAlt() * (float) (Math.PI / 180.0);
      float fVal3 = MathHelper.cos(fVal2);
      float fVal4 = MathHelper.sin(fVal2);
      float fVal5 = MathHelper.cos(fVal);
      float fVal6 = MathHelper.sin(fVal);
      return new Vec3d(fVal4 * fVal5, -fVal6, fVal3 * fVal5);
   }

   @Nullable
   public final BlockHitResult computeBlockHitResult(
      @NotNull EditableEnvironment arg, @NotNull MovementSimulationState arg2, @NotNull PlayerPhysicsProfile arg3
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Vec3d vec = this.computeVec3d(arg2, arg3);
      SnapshotRaycast snapshotRaycast = SnapshotRaycast.uq;
      Vec3d vec2 = vec.add(this.computeVec3d(arg2.getNext()).multiply(arg3.getDouble_27()));
      Intrinsics.checkNotNullExpressionValue(vec2, "");
      return snapshotRaycast.computeBlockHitResult(arg, vec, vec2);
   }

   @NotNull
   public final List<Box> computeList(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      SnapshotBlockPhysics snapshotBlockPhysics = arg.computeAlt(blockPos.getX(), blockPos.getY(), blockPos.getZ());
      if (snapshotBlockPhysics == null) {
         return CollectionsKt.emptyList();
      }

      SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
      DoorToggle doorToggle = snapshotBlockPhysics2.get_11();
      int num = doorToggle != null ? doorToggle.getIntAlt() : 0;
      List list2 = snapshotBlockPhysics2.getVoxelShapeAlt().getBoundingBoxes();
      Intrinsics.checkNotNullExpressionValue(list2, "");
      Iterable items = list2;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         Box box2 = (Box)obj;
         ArrayList list4 = list3;
         boolean flag3 = false;
         list4.add(box2.offset(blockPos));
      }

      Collection coll = list3;
      List list5;
      if (num == 0) {
         list5 = CollectionsKt.emptyList();
      } else {
         label40: {
            SnapshotBlockPhysics snapshotBlockPhysics3 = arg.computeAlt(blockPos.getX(), blockPos.getY() + num, blockPos.getZ());
            if (snapshotBlockPhysics3 != null) {
               VoxelShape voxelShape2 = snapshotBlockPhysics3.getVoxelShapeAlt();
               if (voxelShape2 != null) {
                  list5 = voxelShape2.getBoundingBoxes();
                  break label40;
               }
            }

            list5 = null;
         }

         if (list5 == null) {
            list5 = CollectionsKt.emptyList();
         }

         items = list5;
         Collection coll2 = coll;
         flag = false;
         items2 = items;
         list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         flag2 = false;

         for (Object obj2 : items2) {
            Box box3 = (Box)obj2;
            ArrayList list6 = list3;
            boolean flag4 = false;
            list6.add(box3.offset(blockPos.getX(), blockPos.getY() + num, blockPos.getZ()));
         }

         list5 = list3;
         coll = coll2;
      }

      return CollectionsKt.plus(coll, list5);
   }

   @Nullable
   public final Vec3d computeVec3d(@NotNull EditableEnvironment arg, @NotNull Vec3d vec3d, @NotNull BlockPos blockPos, double d, @NotNull Rotation arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      ArrayList list2 = new ArrayList();

      for (Box box2 : this.computeList(arg, blockPos)) {
         for (Direction dir : Direction.Type.HORIZONTAL) {
            if (this.matches(box2, dir, vec3d) && !this.matches(arg, box2, dir)) {
               double[] dValArr = ud;
               int num = 0;

               for (int num2 = dValArr.length; num < num2; num++) {
                  double dVal = dValArr[num];
                  double[] dValArr2 = ud;
                  int num3 = 0;

                  for (int num4 = dValArr2.length; num3 < num4; num3++) {
                     double dVal2 = dValArr2[num3];
                     Vec3d vec = this.computeVec3d(box2, dir, dVal, dVal2);
                     if (!(vec.squaredDistanceTo(vec3d) > d * d)) {
                        list2.add(TuplesKt.to(vec, this.compute(vec3d, vec)));
                     }
                  }
               }
            }
         }
      }

      List list3 = list2;
      boolean flag = false;
      if (list3.size() > 1) {
         CollectionsKt.sortWith(list3, new DoorRules$Part2(arg2));
      }

      for (Pair pair : (Iterable<Pair>)CollectionsKt.take(list2, 16)) {
         Vec3d vec2 = (Vec3d)pair.component1();
         Rotation rot = (Rotation)pair.component2();
         if (this.matches(arg, vec3d, rot, blockPos, d)) {
            return vec2;
         }
      }

      return null;
   }

   public final boolean matches(@NotNull EditableEnvironment arg, @NotNull Vec3d vec3d, @NotNull Rotation arg2, @NotNull BlockPos blockPos, double d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      SnapshotRaycast snapshotRaycast = SnapshotRaycast.uq;
      Vec3d vec = vec3d.add(this.computeVec3d(arg2).multiply(d));
      Intrinsics.checkNotNullExpressionValue(vec, "");
      BlockHitResult blockHitResult = snapshotRaycast.computeBlockHitResult(arg, vec3d, vec);
      if (blockHitResult == null) {
         return false;
      }

      BlockHitResult blockHitResult2 = blockHitResult;
      BlockPos blockPos3 = blockHitResult2.getBlockPos();
      Intrinsics.checkNotNullExpressionValue(blockPos3, "");
      return this.matches(arg, blockPos, blockPos3);
   }

   public final boolean matches(EditableEnvironment arg, Box box, Direction direction) {
      double dVal = switch (direction) {
         case EAST -> box.maxX;
         case WEST -> box.minX;
         case UP -> box.maxY;
         case DOWN -> box.minY;
         case SOUTH -> box.maxZ;
         case NORTH -> box.minZ;
         default -> throw new NoWhenBranchMatchedException();
      };
      if (dVal != Math.floor(dVal)) {
         return false;
      }

      BlockPos blockPos3 = new BlockPos(
         MathHelper.floor((box.minX + box.maxX) / 2), MathHelper.floor((box.minY + box.maxY) / 2), MathHelper.floor((box.minZ + box.maxZ) / 2)
      );
      BlockPos blockPos4 = blockPos3.offset(direction);
      Intrinsics.checkNotNullExpressionValue(blockPos4, "");
      BlockPos blockPos5 = blockPos4;
      SnapshotBlockPhysics snapshotBlockPhysics = arg.computeAlt(blockPos5.getX(), blockPos5.getY(), blockPos5.getZ());
      if (snapshotBlockPhysics != null) {
         VoxelShape voxelShape2 = snapshotBlockPhysics.getVoxelShapeAlt();
         if (voxelShape2 != null) {
            VoxelShape voxelShape3 = voxelShape2;
            List list2 = voxelShape3.getBoundingBoxes();
            Intrinsics.checkNotNullExpressionValue(list2, "");
            return Intrinsics.areEqual(CollectionsKt.singleOrNull(list2), ua);
         }
      }

      return true;
   }

   public final boolean matches(Box box, Direction direction, Vec3d vec3d) {
      return switch (direction) {
         case EAST -> vec3d.x > box.maxX;
         case WEST -> vec3d.x < box.minX;
         case UP -> vec3d.y > box.maxY;
         case DOWN -> vec3d.y < box.minY;
         case SOUTH -> vec3d.z > box.maxZ;
         case NORTH -> vec3d.z < box.minZ;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   public final Vec3d computeVec3d(Box box, Direction direction, double d, double e) {
      return switch (direction.getAxis()) {
         case X -> new Vec3d(
            direction == Direction.EAST ? box.maxX : box.minX, this.computeDouble(box.minY, box.maxY, d), this.computeDouble(box.minZ, box.maxZ, e)
         );
         case Y -> new Vec3d(
            this.computeDouble(box.minX, box.maxX, d), direction == Direction.UP ? box.maxY : box.minY, this.computeDouble(box.minZ, box.maxZ, e)
         );
         default -> new Vec3d(
            this.computeDouble(box.minX, box.maxX, d), this.computeDouble(box.minY, box.maxY, e), direction == Direction.SOUTH ? box.maxZ : box.minZ
         );
      };
   }

   public final double computeDouble(double d, double e, double f) {
      return d + (e - d) * f;
   }

   @NotNull
   public final Rotation compute(@NotNull Vec3d vec3d, @NotNull Vec3d vec3d2) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(vec3d2, "");
      double dVal = vec3d2.x - vec3d.x;
      double dVal2 = vec3d2.y - vec3d.y;
      double dVal3 = vec3d2.z - vec3d.z;
      return new Rotation(Math.toDegrees(Math.atan2(dVal3, dVal)) - 90.0, Math.toDegrees(Math.atan2(-dVal2, Math.hypot(dVal, dVal3))));
   }

   public final boolean matches(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos, @NotNull BlockPos blockPos2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(blockPos2, "");
      if (!Intrinsics.areEqual(blockPos, blockPos2)) {
         boolean flag;
         label34: {
            SnapshotBlockPhysics snapshotBlockPhysics = arg.computeAlt(blockPos.getX(), blockPos.getY(), blockPos.getZ());
            if (snapshotBlockPhysics != null) {
               DoorToggle doorToggle = snapshotBlockPhysics.get_11();
               if (doorToggle != null) {
                  DoorToggle doorToggle2 = doorToggle;
                  boolean flag2 = false;
                  flag = doorToggle2.getIntAlt() != 0
                     && blockPos.getX() == blockPos2.getX()
                     && blockPos.getZ() == blockPos2.getZ()
                     && blockPos.getY() + doorToggle2.getIntAlt() == blockPos2.getY();
                  break label34;
               }
            }

            flag = false;
         }

         if (!flag) {
            return false;
         }
      }

      return true;
   }

   @NotNull
   public final ClosedFloatingPointRange<Double> computeClosedFloatingPointRange(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos) {
      int num;
      label12: {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(blockPos, "");
         SnapshotBlockPhysics snapshotBlockPhysics = arg.computeAlt(blockPos.getX(), blockPos.getY(), blockPos.getZ());
         if (snapshotBlockPhysics != null) {
            DoorToggle doorToggle = snapshotBlockPhysics.get_11();
            if (doorToggle != null) {
               num = doorToggle.getIntAlt();
               break label12;
            }
         }

         num = 0;
      }

      int num2 = num;
      return RangesKt.rangeTo((double)blockPos.getY() + Math.min(0, num2), blockPos.getY() + 1.0 + Math.max(0, num2));
   }

   @NotNull
   public final Map<BlockPos, Boolean> computeMap(@NotNull List<CellEdit> list) {
      Intrinsics.checkNotNullParameter(list, "");
      LinkedHashMap map = new LinkedHashMap();

      for (CellEdit cellEdit : list) {
         DoorToggle doorToggle = cellEdit.get().get_11();
         if (doorToggle != null) {
            DoorToggle doorToggle2 = doorToggle;
            boolean flag = false;
            Boolean flagObj = (Boolean)map.putIfAbsent(new BlockPos(cellEdit.getIntNext(), cellEdit.getInt(), cellEdit.getIntAlt()), !doorToggle2.check());
         }
      }

      return map;
   }

   public final boolean matches(@NotNull MovementSimulationState arg, @NotNull BlockPos blockPos, @NotNull VoxelShape voxelShape) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(voxelShape, "");
      Box box2 = arg.getBox();
      Box box3 = new Box(box2.minX, box2.minY - 0.05, box2.minZ, box2.maxX, box2.minY + 0.05, box2.maxZ);
      List list2 = voxelShape.getBoundingBoxes();
      Intrinsics.checkNotNullExpressionValue(list2, "");
      List list3 = list2;
      boolean flag = false;
      boolean flag2;
      if (list3 instanceof Collection && ((Collection)list3).isEmpty()) {
         flag2 = false;
      } else {
         Iterator iter = list3.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag2 = false;
               break;
            }

            Object obj = iter.next();
            Box box4 = (Box)obj;
            boolean flag3 = false;
            if (box4.offset(blockPos).intersects(box3)) {
               flag2 = true;
               break;
            }
         }
      }

      return flag2;
   }

   public final boolean matches(@NotNull EditableEnvironment arg, @NotNull MovementSimulationState arg2, @NotNull ToggleTarget arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      SnapshotBlockPhysics snapshotBlockPhysics = arg.computeAlt(arg3.getBlockPos().getX(), arg3.getBlockPos().getY(), arg3.getBlockPos().getZ());
      if (snapshotBlockPhysics == null) {
         return false;
      }

      SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
      DoorToggle doorToggle = snapshotBlockPhysics2.get_11();
      if (doorToggle != null) {
         DoorToggle doorToggle2 = doorToggle;
         DoorToggle doorToggle3 = doorToggle2;
         boolean flag = false;
         DoorToggle doorToggle4 = doorToggle3.check() != arg3.check() ? doorToggle2 : null;
         if (doorToggle4 != null) {
            DoorToggle doorToggle5 = doorToggle4;
            VoxelShape voxelShape2 = doorToggle5.compute(arg3.check()).getVoxelShape();
            List list2;
            if (doorToggle5.getIntAlt() == 0) {
               list2 = CollectionsKt.listOf(arg3.getBlockPos());
            } else {
               BlockPos[] blockPosArr = new BlockPos[]{arg3.getBlockPos(), null};
               BlockPos blockPos3 = arg3.getBlockPos().up(doorToggle5.getIntAlt());
               Intrinsics.checkNotNullExpressionValue(blockPos3, "");
               blockPosArr[1] = blockPos3;
               list2 = CollectionsKt.listOf(blockPosArr);
            }

            List list3 = list2;
            List list4 = list3;
            boolean flag2 = false;
            boolean flag3;
            if (list4 instanceof Collection && ((Collection)list4).isEmpty()) {
               flag3 = false;
            } else {
               Iterator iter = list4.iterator();

               while (true) {
                  if (!iter.hasNext()) {
                     flag3 = false;
                     break;
                  }

                  Object obj = iter.next();
                  BlockPos blockPos4 = (BlockPos)obj;
                  boolean flag4 = false;
                  List list5 = voxelShape2.getBoundingBoxes();
                  Intrinsics.checkNotNullExpressionValue(list5, "");
                  List list6 = list5;
                  boolean flag5 = false;
                  boolean flag6;
                  if (list6 instanceof Collection && ((Collection)list6).isEmpty()) {
                     flag6 = false;
                  } else {
                     Iterator iter2 = list6.iterator();

                     while (true) {
                        if (!iter2.hasNext()) {
                           flag6 = false;
                           break;
                        }

                        Object obj2 = iter2.next();
                        Box box2 = (Box)obj2;
                        boolean flag7 = false;
                        if (box2.offset(blockPos4).intersects(arg2.getBox())) {
                           flag6 = true;
                           break;
                        }
                     }
                  }

                  if (flag6 || tZ.matches(arg2, blockPos4, snapshotBlockPhysics2.getVoxelShape()) && !tZ.matches(arg2, blockPos4, voxelShape2)) {
                     flag3 = true;
                     break;
                  }
               }
            }

            return flag3;
         }
      }

      return false;
   }

   @Nullable
   public final BlockUse compute(
      @NotNull EditableEnvironment arg,
      @NotNull MovementSimulationState arg2,
      @NotNull PlayerPhysicsProfile arg3,
      @NotNull Collection<? extends BlockPos> collection
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(collection, "");
      if (arg2.checkExt()) {
         return null;
      }

      BlockHitResult blockHitResult = this.computeBlockHitResult(arg, arg2, arg3);
      if (blockHitResult == null) {
         return null;
      }

      BlockHitResult blockHitResult2 = blockHitResult;
      BlockPos blockPos3 = blockHitResult2.getBlockPos();
      Intrinsics.checkNotNullExpressionValue(blockPos3, "");
      BlockPos blockPos4 = blockPos3;
      Collection<? extends BlockPos> coll = collection;
      boolean flag = false;
      boolean flag2;
      if (((Collection)coll).isEmpty()) {
         flag2 = true;
      } else {
         Iterator iter = coll.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag2 = true;
               break;
            }

            Object obj = iter.next();
            BlockPos blockPos5 = (BlockPos)obj;
            boolean flag3 = false;
            if (tZ.matches(arg, blockPos5, blockPos4)) {
               flag2 = false;
               break;
            }
         }
      }

      if (flag2) {
         return null;
      }

      SnapshotBlockPhysics snapshotBlockPhysics = arg.computeAlt(blockPos4.getX(), blockPos4.getY(), blockPos4.getZ());
      if (snapshotBlockPhysics != null) {
         DoorToggle doorToggle = snapshotBlockPhysics.get_11();
         if (doorToggle != null) {
            DoorToggle doorToggle2 = doorToggle;
            BlockPos blockPos6 = blockPos4.toImmutable();
            Intrinsics.checkNotNullExpressionValue(blockPos6, "");
            Direction dir = blockHitResult2.getSide();
            Intrinsics.checkNotNullExpressionValue(dir, "");
            Vec3d vec = blockHitResult2.getPos();
            Intrinsics.checkNotNullExpressionValue(vec, "");
            return new BlockUse(blockPos6, dir, vec, !doorToggle2.check());
         }
      }

      return null;
   }

   @Nullable
   public final List<CellEdit> computeList(
      @NotNull EditableEnvironment arg, @NotNull MovementSimulationState arg2, @NotNull PlayerPhysicsProfile arg3, @NotNull BlockUse arg4
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      SnapshotBlockPhysics snapshotBlockPhysics = arg.computeAlt(arg4.getBlockPos().getX(), arg4.getBlockPos().getY(), arg4.getBlockPos().getZ());
      if (snapshotBlockPhysics != null) {
         DoorToggle doorToggle = snapshotBlockPhysics.get_11();
         if (doorToggle != null) {
            DoorToggle doorToggle2 = doorToggle;
            if (doorToggle2.check() == arg4.checkAlt()) {
               return CollectionsKt.emptyList();
            }

            if (arg2.checkExt()) {
               return null;
            }

            BlockHitResult blockHitResult = this.computeBlockHitResult(arg, arg2, arg3);
            if (blockHitResult == null) {
               return null;
            }

            BlockHitResult blockHitResult2 = blockHitResult;
            if (Intrinsics.areEqual(blockHitResult2.getBlockPos(), arg4.getBlockPos())
               && blockHitResult2.getSide() == arg4.getDirectionAlt()
               && Intrinsics.areEqual(blockHitResult2.getPos(), arg4.getVec3d())) {
               CellEdit[] cellEditArr = new CellEdit[]{new CellEdit(arg4.getBlockPos().getX(), arg4.getBlockPos().getY(), arg4.getBlockPos().getZ(), doorToggle2.getNext())};
               ArrayList list2 = CollectionsKt.arrayListOf(cellEditArr);
               if (doorToggle2.getIntAlt() != 0) {
                  int num = arg4.getBlockPos().getY() + doorToggle2.getIntAlt();
                  snapshotBlockPhysics = arg.computeAlt(arg4.getBlockPos().getX(), num, arg4.getBlockPos().getZ());
                  if (snapshotBlockPhysics != null) {
                     DoorToggle doorToggle3 = snapshotBlockPhysics.get_11();
                     if (doorToggle3 != null) {
                        DoorToggle doorToggle4 = doorToggle3;
                        boolean flag = false;
                        list2.add(new CellEdit(arg4.getBlockPos().getX(), num, arg4.getBlockPos().getZ(), doorToggle4.getNext()));
                     }
                  }
               }

               return list2;
            }

            return null;
         }
      }

      return null;
   }

   static {
      double[] dValArr = new double[]{0.25, 0.5, 0.75};
      ud = dValArr;
   }
}
