package kuro.core.ray;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import kuro.input.InputComponent7;
import net.minecraft.block.BlockState;
import net.minecraft.block.WallBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.EmptyBlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class RayComponent {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final double VALUE = 0.49;
   public static final double VALUEAlt = 1.0E-4;
   public static final double[][] VALUEARRAYARRAY = new double[][]{{0.0, 0.0}, {0.49, 0.49}, {0.49, -0.49}, {-0.49, 0.49}, {-0.49, -0.49}};

   public static List<RayComponent.Entry3> computeList(LivingEntity livingEntity, Vec3d vec3d, boolean bl, Predicate<ItemStack> predicate) {
      ArrayList list3 = new ArrayList();
      if (MC.world != null && MC.player != null && livingEntity != null) {
         Box box2 = livingEntity.getBoundingBox().offset(vec3d).contract(1.0E-4);
         int num = MathHelper.floor(box2.minX);
         int num2 = MathHelper.floor(box2.maxX);
         int num3 = MathHelper.floor(box2.minZ);
         int num4 = MathHelper.floor(box2.maxZ);
         int num5 = computeInt(num, num2, num3, num4, MathHelper.floor(box2.minY));
         int num6 = MathHelper.floor(num5 + box2.getLengthY());
         Vec3d vec = MC.player.getEyePos();
         if (bl) {
            for (int num7 = num5; num7 <= num6; num7++) {
               List list4 = computeList(num, num2, num3, num4, num7);
               list4.sort(computeComparator(vec));
               apply(list3, list4, predicate);
            }

            List list5 = computeListAlt(num, num2, num3, num4, num6 + 1);
            if (!list5.isEmpty() && !matches(list5, false)) {
               List list6 = computeList(num, num2, num3, num4, num6 + 1);
               list6.sort(Comparator.<BlockPos>comparingInt(blockPos -> matches(blockPos, list5, vec) ? 0 : 1).thenComparing(computeComparator(vec)));
               apply(list3, list6, predicate);
            }

            list5.sort(computeComparator(vec));
            apply(list3, list5, predicate);
            return list3;
         } else {
            BlockPos blockPos3 = BlockPos.ofFloored(livingEntity.getEntityPos());
            int num8 = computeInt(blockPos3.getX(), blockPos3.getX(), blockPos3.getZ(), blockPos3.getZ(), blockPos3.getY());
            int num9 = MathHelper.floor(num8 + box2.getLengthY());
            int num10 = num9 + 1;
            List list7 = computeListAlt(blockPos3.getX(), blockPos3.getX(), blockPos3.getZ(), blockPos3.getZ(), num10);
            List list8 = !list7.isEmpty() && !matches(list7, true) ? computeList(blockPos3.getX(), blockPos3.getZ(), num8, num10, vec) : List.of();
            List list9 = computeList(blockPos3.getX(), blockPos3.getX(), blockPos3.getZ(), blockPos3.getZ(), num8);
            list9.removeAll(list8);
            list9.sort(computeComparator(vec));
            ArrayList list10 = new ArrayList();

            for (BlockPos blockPos4 : (Iterable<BlockPos>)list9) {
               BlockPos blockPos5 = blockPos4.down();
               if (matches(blockPos5)) {
                  list10.add(blockPos5);
               }
            }

            apply(list3, list9, RayComponent::matchesAlt);
            apply(list3, list10, RayComponent::matchesAlt);
            apply(list3, list8, RayComponent::matchesAlt);
            apply(list3, list8, RayComponent::matches);
            list7.sort(computeComparator(vec));
            apply(list3, list7, RayComponent::matchesAlt);
            apply(list3, list7, RayComponent::matches);
            return list3;
         }
      } else {
         return list3;
      }
   }

   public static RayComponent.Entry compute(BlockPos blockPos, boolean bl, boolean bl2) {
      if (blockPos != null && MC.world != null && MC.player != null) {
         Vec3d vec = MC.player.getEyePos();
         RayComponent.Entry mapEntry = null;
         double dVal = Double.MAX_VALUE;
         if (bl) {
            RayComponent.Entry mapEntry2 = compute(vec, blockPos);
            if (mapEntry2 != null) {
               mapEntry = mapEntry2;
               dVal = vec.squaredDistanceTo(mapEntry2.blockHitResultAlt().getPos());
            }
         }

         for (Direction dir : Direction.values()) {
            BlockPos blockPos3 = blockPos.offset(dir);
            Direction dir2 = dir.getOpposite();
            if (matches(blockPos3, dir2, bl2)) {
               RayComponent.Entry mapEntry3 = compute(vec, blockPos, blockPos3, dir2, bl);
               if (mapEntry3 != null) {
                  double dVal2 = vec.squaredDistanceTo(mapEntry3.blockHitResultAlt().getPos());
                  if (dVal2 < dVal) {
                     dVal = dVal2;
                     mapEntry = mapEntry3;
                  }
               }
            }
         }

         return mapEntry;
      } else {
         return null;
      }
   }

   public static boolean matches(BlockPos blockPos) {
      if (blockPos != null && MC.world != null) {
         BlockState state = MC.world.getBlockState(blockPos);
         return state.isAir() || InputComponent7.matches(state);
      } else {
         return false;
      }
   }

   public static boolean matchesAlt(ItemStack itemStack) {
      return itemStack.getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof WallBlock;
   }

   public static boolean matches(ItemStack itemStack) {
      return itemStack.getItem() instanceof BlockItem blockItem && blockItem.getBlock().getDefaultState().isFullCube(EmptyBlockView.INSTANCE, BlockPos.ORIGIN);
   }

   public static RayComponent.Entry compute(Vec3d vec3d, BlockPos blockPos) {
      BlockState state = MC.world.getBlockState(blockPos);
      if (!matches(blockPos)) {
         return null;
      }

      VoxelShape voxelShape = state.getOutlineShape(MC.world, blockPos);
      if (voxelShape.isEmpty()) {
         return null;
      }

      for (Box box2 : voxelShape.getBoundingBoxes()) {
         Vec3d vec = new Vec3d(
            blockPos.getX() + (box2.minX + box2.maxX) * 0.5, blockPos.getY() + (box2.minY + box2.maxY) * 0.5, blockPos.getZ() + (box2.minZ + box2.maxZ) * 0.5
         );
         BlockHitResult blockHitResult2 = computeBlockHitResult(vec3d, vec);
         if (blockHitResult2 != null && blockHitResult2.getBlockPos().equals(blockPos)) {
            return new RayComponent.Entry(blockPos, blockHitResult2, true);
         }
      }

      return null;
   }

   public static RayComponent.Entry compute(Vec3d vec3d, BlockPos blockPos, BlockPos blockPos2, Direction direction, boolean bl) {
      VoxelShape voxelShape = MC.world.getBlockState(blockPos2).getOutlineShape(MC.world, blockPos2);
      if (voxelShape.isEmpty()) {
         return null;
      }

      Box box2 = voxelShape.getBoundingBox().offset(blockPos2);
      double dVal = MathHelper.square(MC.player.getBlockInteractionRange());

      for (double[] dValArr : VALUEARRAYARRAY) {
         Vec3d vec = computeVec3d(box2, direction, dValArr[0], dValArr[1]);
         BlockHitResult blockHitResult2 = new BlockHitResult(vec, direction, blockPos2, false);
         if (!(vec3d.squaredDistanceTo(vec) > dVal) && matches(blockHitResult2, vec3d) && (!bl || matches(vec3d, blockHitResult2))) {
            return new RayComponent.Entry(blockPos, blockHitResult2, bl);
         }
      }

      return null;
   }

   public static boolean matches(BlockPos blockPos, Direction direction, boolean bl) {
      BlockState state = MC.world.getBlockState(blockPos);
      return state.isSideSolidFullSquare(MC.world, blockPos, direction)
         ? true
         : bl && !InputComponent7.matches(state) && !state.getOutlineShape(MC.world, blockPos).isEmpty() && !state.getCollisionShape(MC.world, blockPos).isEmpty();
   }

   public static boolean matches(Vec3d vec3d, BlockHitResult blockHitResult) {
      Vec3d vec = blockHitResult.getPos().add(blockHitResult.getSide().getDoubleVector().multiply(-1.0E-4));
      BlockHitResult blockHitResult2 = computeBlockHitResult(vec3d, vec);
      return blockHitResult2 != null && blockHitResult2.getBlockPos().equals(blockHitResult.getBlockPos()) && blockHitResult2.getSide() == blockHitResult.getSide();
   }

   public static BlockHitResult computeBlockHitResult(Vec3d vec3d, Vec3d vec3d2) {
      BlockHitResult blockHitResult2 = MC.world.raycast(new RaycastContext(vec3d, vec3d2, ShapeType.OUTLINE, FluidHandling.NONE, MC.player));
      return blockHitResult2 instanceof BlockHitResult blockHitResult3 && blockHitResult2.getType() == Type.BLOCK ? blockHitResult3 : null;
   }

   public static boolean matches(BlockHitResult blockHitResult, Vec3d vec3d) {
      if (blockHitResult != null && vec3d != null && MC.world != null) {
         Box box2 = computeBox(blockHitResult.getBlockPos());
         if (box2 == null) {
            return false;
         }

         if (box2.contains(vec3d)) {
            return true;
         }

         return switch (blockHitResult.getSide()) {
            case NORTH -> vec3d.z <= box2.minZ;
            case SOUTH -> vec3d.z >= box2.maxZ;
            case EAST -> vec3d.x >= box2.maxX;
            case WEST -> vec3d.x <= box2.minX;
            case UP -> vec3d.y >= box2.maxY;
            case DOWN -> vec3d.y <= box2.minY;
            default -> throw new MatchException(null, null);
         };
      } else {
         return false;
      }
   }

   public static Box computeBox(BlockPos blockPos) {
      BlockState state = MC.world.getBlockState(blockPos);
      VoxelShape voxelShape = state.getCollisionShape(MC.world, blockPos);
      return voxelShape.isEmpty() ? new Box(blockPos) : voxelShape.getBoundingBox().offset(blockPos);
   }

   public static Vec3d computeVec3d(Box box, Direction direction, double d, double e) {
      Vec3d vec = new Vec3d(
         direction == Direction.WEST ? box.minX : (direction == Direction.EAST ? box.maxX : (box.minX + box.maxX) * 0.5),
         direction == Direction.DOWN ? box.minY : (direction == Direction.UP ? box.maxY : (box.minY + box.maxY) * 0.5),
         direction == Direction.NORTH ? box.minZ : (direction == Direction.SOUTH ? box.maxZ : (box.minZ + box.maxZ) * 0.5)
      );

      return switch (direction.getAxis()) {
         case X -> vec.add(0.0, d * box.getLengthY(), e * box.getLengthZ());
         case Y -> vec.add(d * box.getLengthX(), 0.0, e * box.getLengthZ());
         case Z -> vec.add(d * box.getLengthX(), e * box.getLengthY(), 0.0);
         default -> throw new MatchException(null, null);
      };
   }

   public static int computeInt(int i, int j, int k, int l, int m) {
      for (int num = m; num > m - 4; num--) {
         for (BlockPos blockPos3 : BlockPos.iterate(i, num - 1, k, j, num - 1, l)) {
            if (!matches(blockPos3)) {
               return num;
            }
         }
      }

      return m;
   }

   public static List<BlockPos> computeList(int i, int j, int k, int l, int m) {
      ArrayList list3 = new ArrayList();

      for (int num = i; num <= j; num++) {
         apply(list3, new BlockPos(num, m, k - 1));
         apply(list3, new BlockPos(num, m, l + 1));
      }

      for (int num2 = k; num2 <= l; num2++) {
         apply(list3, new BlockPos(i - 1, m, num2));
         apply(list3, new BlockPos(j + 1, m, num2));
      }

      return list3;
   }

   public static List<BlockPos> computeList(int i, int j, int k, int l) {
      ArrayList list3 = new ArrayList();

      for (int num = i; num <= j; num++) {
         list3.add(new BlockPos(num, 0, k - 1));
         list3.add(new BlockPos(num, 0, l + 1));
      }

      for (int num2 = k; num2 <= l; num2++) {
         list3.add(new BlockPos(i - 1, 0, num2));
         list3.add(new BlockPos(j + 1, 0, num2));
      }

      return list3;
   }

   public static List<BlockPos> computeListAlt(int i, int j, int k, int l, int m) {
      ArrayList list3 = new ArrayList();

      for (int num = i; num <= j; num++) {
         for (int num2 = k; num2 <= l; num2++) {
            apply(list3, new BlockPos(num, m, num2));
         }
      }

      return list3;
   }

   public static List<BlockPos> computeList(int i, int j, int k, int l, Vec3d vec3d) {
      List list3 = List.of();
      double dVal = Double.NEGATIVE_INFINITY;

      for (BlockPos blockPos3 : computeList(i, i, j, j)) {
         ArrayList list4 = new ArrayList();

         for (int num = k; num <= l; num++) {
            BlockPos blockPos4 = new BlockPos(blockPos3.getX(), num, blockPos3.getZ());
            if (matches(blockPos4)) {
               list4.add(blockPos4);
            }
         }

         if (!list4.isEmpty()) {
            boolean flag2 = false;

            for (BlockPos blockPos5 : (Iterable<BlockPos>)list4) {
               if (matchesAlt(blockPos5)) {
                  flag2 = true;
                  break;
               }
            }

            if (!flag2) {
               double dVal2 = vec3d.squaredDistanceTo(Vec3d.ofCenter((Vec3i)list4.get(0)));
               if (list3.isEmpty() || list4.size() < list3.size() || list4.size() == list3.size() && dVal2 > dVal) {
                  list3 = list4;
                  dVal = dVal2;
               }
            }
         }
      }

      return list3;
   }

   public static boolean matchesAlt(BlockPos blockPos) {
      return MC.world == null
         ? false
         : !MC.world
            .getOtherEntities((Entity)null, new Box(blockPos), entity -> entity != MC.player && !entity.isRemoved() && entity.intersectionChecked)
            .isEmpty();
   }

   public static boolean matches(List<BlockPos> list, boolean bl) {
      for (BlockPos blockPos3 : list) {
         if (compute(blockPos3, true, bl) != null) {
            return true;
         }
      }

      return false;
   }

   public static boolean matches(BlockPos blockPos, List<BlockPos> list, Vec3d vec3d) {
      for (Direction dir : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
         if (list.contains(blockPos.offset(dir))) {
            Vec3d vec = Vec3d.ofCenter(blockPos).add(dir.getOffsetX() * 0.5, 0.0, dir.getOffsetZ() * 0.5);
            if (matches(new BlockHitResult(vec, dir, blockPos, false), vec3d)) {
               return true;
            }
         }
      }

      return false;
   }

   public static Comparator<BlockPos> computeComparator(Vec3d vec3d) {
      return Comparator.<BlockPos>comparingDouble(blockPos -> Vec3d.ofCenter(blockPos).squaredDistanceTo(vec3d)).reversed();
   }

   public static void apply(List<RayComponent.Entry3> list, List<BlockPos> list2, Predicate<ItemStack> predicate) {
      for (BlockPos blockPos3 : list2) {
         list.add(new RayComponent.Entry3(blockPos3, predicate));
      }
   }

   public static void apply(List<BlockPos> list, BlockPos blockPos) {
      if (matches(blockPos)) {
         list.add(blockPos);
      }
   }

   public record Entry(BlockPos blockPos, BlockHitResult blockHitResult, boolean flag) {

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public BlockHitResult blockHitResultAlt() {
         return this.blockHitResult;
      }

      public boolean flagAlt() {
         return this.flag;
      }
   }

   public record Entry2(RayComponent.Entry ref, int count) {

      public RayComponent.Entry refAlt() {
         return this.ref;
      }

      public int countAlt() {
         return this.count;
      }
   }

   public record Entry3(BlockPos blockPos, Predicate<ItemStack> predicate) {

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public Predicate<ItemStack> predicateAlt() {
         return this.predicate;
      }
   }
}
