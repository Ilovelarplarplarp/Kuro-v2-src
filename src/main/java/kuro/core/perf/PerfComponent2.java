package kuro.core.perf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FallingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.SnowBlock;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.WorldView;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class PerfComponent2 {
   public static final double VALUE = 4.6;
   public static final double VALUEAlt = 6.5043999999999995;
   public static final double VALUENext = 7.0;
   public static final double VALUEMain = 4.0;
   public static final double VALUESub = 14.0;
   public static final double VALUEExtra = 16.0;
   public static final double VALUECore = 6.0;
   public static final double VALUEAux = 7.0;
   public static final double VALUE_8 = 10.12;
   public static final double VALUE_9 = 2.5;
   public static final double VALUE_10 = 60.0;
   public static final double VALUE_11 = 4.0;
   public static final double VALUE_12 = 1.62;
   public static final int COUNT = 3;
   public static final int COUNTAlt = 160;
   public static final int COUNTNext = 24;
   public static final double VALUE_13 = 5.0;
   public static final Direction[] DIRECTIONARRAY = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST};
   public static final int[][] COUNTARRAYARRAY = new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
   public static final int COUNTMain = 10;
   public final BlockView blockView;
   public final List<ItemStack> list = new ArrayList<>();
   public final boolean flag;
   public final int count;
   public final Set<BlockPos> set;
   public final Map<BlockState, Double> map = new HashMap<>();
   public boolean flagAlt;
   public double value = 1.0;
   public final Set<Long> setAlt;
   public double valueAlt = 10.0;
   public Set<Long> setNext = Set.of();

   public static boolean matches(PerfComponent2.Mode arg) {
      return arg == PerfComponent2.Mode.REFExtra || arg == PerfComponent2.Mode.REFCore;
   }

   public PerfComponent2(BlockView blockView, PlayerInventory playerInventory, boolean bl, int i, Set<BlockPos> set) {
      this(blockView, playerInventory, bl, i, set, Set.of());
   }

   public PerfComponent2(BlockView blockView, PlayerInventory playerInventory, boolean bl, int i, Set<BlockPos> set, Set<Long> set2) {
      this.blockView = blockView;

      for (int num = 0; num < PlayerInventory.getHotbarSize(); num++) {
         this.list.add(playerInventory.getStack(num).copy());
      }

      this.flag = bl;
      this.count = i;
      this.set = Set.copyOf(set);
      this.setAlt = Set.copyOf(set2);
   }

   public PerfComponent2 compute(double d) {
      this.valueAlt = d;
      return this;
   }

   public PerfComponent2 compute(Set<Long> set) {
      this.setNext = Set.copyOf(set);
      return this;
   }

   public static long computeLong(BlockPos blockPos, BlockPos blockPos2) {
      return blockPos.asLong() * 31L + blockPos2.asLong();
   }

   public PerfComponent2.Entry compute(BlockPos blockPos, PerfComponent2.Entry2 arg) {
      return this.compute(blockPos, arg, true, PerfComponent2.Entry3.REF);
   }

   public PerfComponent2.Entry compute(BlockPos blockPos, PerfComponent2.Entry2 arg, boolean bl) {
      return this.compute(blockPos, arg, bl, PerfComponent2.Entry3.REF);
   }

   public PerfComponent2.Entry compute(BlockPos blockPos, PerfComponent2.Entry2 arg, boolean bl, PerfComponent2.Entry3 arg2) {
      return this.compute(blockPos, arg, bl, arg2, () -> false);
   }

   public PerfComponent2.Entry compute(BlockPos blockPos, PerfComponent2.Entry2 arg, boolean bl, PerfComponent2.Entry3 arg2, BooleanSupplier booleanSupplier) {
      this.flagAlt = bl && matches(this.blockView, arg.blockPos);
      HashMap map2 = new HashMap();
      PriorityQueue<PerfComponent2.Part2> priorityQueue = new PriorityQueue<>((argVal, argAlt) -> Double.compare(argVal.valueNext, argAlt.valueNext));
      PerfComponent2.Part2 part2 = new PerfComponent2.Part2(blockPos, PerfComponent2.Mode.REF, (PerfComponent2.Part2)null, 0.0, computeDouble(blockPos, arg), 0);
      map2.put(blockPos.asLong(), part2);
      priorityQueue.add(part2);
      PerfComponent2.Part2 part22 = part2;
      long longVal2 = System.nanoTime() + arg2.longValAlt();
      int num = 0;

      while (!priorityQueue.isEmpty()) {
         PerfComponent2.Part2 part23 = (PerfComponent2.Part2)priorityQueue.poll();
         if (!part23.flag) {
            part23.flag = true;
            if (this.matches(part23.blockPos, arg)) {
               return new PerfComponent2.Entry(computeList(part23), true);
            }

            if (computeDouble(part23) < computeDouble(part22)) {
               part22 = part23;
            }

            num++;
            if (num > arg2.countAlt() || (num & 0xFF) == 0 && System.nanoTime() > longVal2) {
               break;
            }

            if ((num & 1023) == 0 && booleanSupplier.getAsBoolean()) {
               return null;
            }

            for (PerfComponent2.Entry4 entry4 : this.computeList(part23, arg)) {
               if (this.setAlt.isEmpty() || !this.setAlt.contains(computeLong(part23.blockPos, entry4.blockPos))) {
                  double dVal = part23.value + entry4.value + this.computeDouble(entry4);
                  PerfComponent2.Part2 part24 = (PerfComponent2.Part2)map2.get(entry4.blockPos.asLong());
                  if (part24 != null) {
                     if (part24.flag || part24.value <= dVal) {
                        continue;
                     }

                     part24.flag = true;
                  }

                  PerfComponent2.Part2 part25 = new PerfComponent2.Part2(
                     entry4.blockPos, entry4.ref, part23, dVal, computeDouble(entry4.blockPos, arg), entry4.count
                  );
                  map2.put(entry4.blockPos.asLong(), part25);
                  priorityQueue.add(part25);
               }
            }
         }
      }

      return part22 != part2 && !(part22.valueAlt > part2.valueAlt - 3.0) ? new PerfComponent2.Entry(computeList(part22), false) : null;
   }

   public static double computeDouble(PerfComponent2.Part2 arg) {
      return arg.valueAlt + arg.value * 0.5;
   }

   public double computeDouble(PerfComponent2.Entry4 arg) {
      double dVal = this.matchesNext(arg.blockPos) ? this.valueAlt : 0.0;
      if (!this.setNext.isEmpty() && this.setNext.contains(arg.blockPos.asLong())) {
         dVal += 60.0;
      }

      if (arg.ref == PerfComponent2.Mode.REFAlt && !this.flagAlt) {
         dVal += 2.5 * this.computeIntAlt(arg.blockPos);
      }

      return dVal;
   }

   public boolean matches(BlockPos blockPos, PerfComponent2.Entry2 arg) {
      return this.matches(blockPos, arg, this.flagAlt);
   }

   public boolean matches(BlockPos blockPos, PerfComponent2.Entry2 arg, boolean bl) {
      BlockPos blockPos3 = arg.blockPos;
      int num = blockPos3.getY() - blockPos.getY();
      int num2 = Math.abs(blockPos3.getX() - blockPos.getX()) + Math.abs(blockPos3.getZ() - blockPos.getZ());
      if (!arg.flag) {
         return num2 <= 1 && (num == 0 || this.matches_12(blockPos3) && (num == 1 || num == -1 && this.matches(blockPos3)));
      } else if (bl || this.matches_15(blockPos.down()) && !this.matches_12(blockPos.up()) && !this.matchesCore(blockPos)) {
         Vec3d vec = new Vec3d(blockPos.getX() + 0.5, blockPos.getY() + 1.62, blockPos.getZ() + 0.5);
         return computeVec3d(this.blockView, vec, blockPos3, 4.0, this) != null;
      } else {
         return false;
      }
   }

   public static Vec3d computeVec3d(BlockView blockView, Vec3d vec3d, BlockPos blockPos, double d) {
      return computeVec3d(blockView, vec3d, blockPos, d, (PerfComponent2)null);
   }

   public static Vec3d computeVec3d(BlockView blockView, Vec3d vec3d, BlockPos blockPos, double d, PerfComponent2 arg) {
      BlockState state = blockView.getBlockState(blockPos);
      Box box2 = computeBox(blockView, blockPos, state);
      Vec3d vec = box2.getCenter();
      if (vec3d.squaredDistanceTo(vec) > (d + 0.9) * (d + 0.9)) {
         return null;
      }

      Vec3d vec2 = null;
      double dVal = d * d;

      for (Direction dir : Direction.values()) {
         double dVal2 = computeDouble(box2, dir);
         Vec3d vec3 = new Vec3d(dir.getOffsetX(), dir.getOffsetY(), dir.getOffsetZ());
         Vec3d vec4 = vec.add(vec3.multiply(dVal2));
         if (!(vec3d.subtract(vec4).dotProduct(vec3) <= 0.0)) {
            double dVal3 = vec3d.squaredDistanceTo(vec4);
            if (!(dVal3 > dVal)) {
               Vec3d vec5 = vec.add(vec3.multiply(Math.max(0.0, dVal2 - 0.05)));
               if (matches(blockView, vec3d, vec5, blockPos, arg)) {
                  vec2 = vec5;
                  dVal = dVal3;
               }
            }
         }
      }

      return vec2;
   }

   public static boolean matches(BlockView blockView, Vec3d vec3d, Vec3d vec3d2, BlockPos blockPos, PerfComponent2 arg) {
      Vec3d vec = vec3d;
      Vec3d vec2 = vec3d2.subtract(vec3d).normalize().multiply(0.2);
      boolean flag2 = false;

      for (int num = 0; num < 5; num++) {
         BlockHitResult blockHitResult = blockView.raycast(new RaycastContext(vec, vec3d2, ShapeType.OUTLINE, FluidHandling.NONE, ShapeContext.absent()));
         if (blockHitResult.getType() != Type.BLOCK) {
            return false;
         }

         BlockPos blockPos3 = blockHitResult.getBlockPos();
         if (blockPos3.equals(blockPos)) {
            return true;
         }

         if (blockView.getBlockState(blockPos3).getHardness(blockView, blockPos3) != 0.0F) {
            if (arg == null || flag2 || arg.computeDouble(blockPos3) < 0.0) {
               return false;
            }

            flag2 = true;
         }

         vec = blockHitResult.getPos();

         for (int num2 = 0; num2 < 9 && BlockPos.ofFloored(vec).equals(blockPos3); num2++) {
            vec = vec.add(vec2);
         }
      }

      return false;
   }

   public static Vec3d computeVec3d(BlockView blockView, BlockPos blockPos, Direction direction) {
      Box box2 = computeBox(blockView, blockPos, blockView.getBlockState(blockPos));
      return box2.getCenter()
         .add(new Vec3d(direction.getOffsetX(), direction.getOffsetY(), direction.getOffsetZ()).multiply(Math.max(0.0, computeDouble(box2, direction) - 0.05)));
   }

   public static Box computeBox(BlockView blockView, BlockPos blockPos, BlockState blockState) {
      VoxelShape voxelShape = blockState.getOutlineShape(blockView, blockPos);
      return (voxelShape.isEmpty() ? VoxelShapes.fullCube() : voxelShape).getBoundingBox().offset(blockPos);
   }

   public static double computeDouble(Box box, Direction direction) {
      return switch (direction.getAxis()) {
         case X -> box.getLengthX() / 2.0;
         case Y -> box.getLengthY() / 2.0;
         case Z -> box.getLengthZ() / 2.0;
         default -> throw new MatchException((String)null, (Throwable)null);
      };
   }

   public static double computeDouble(BlockPos blockPos, PerfComponent2.Entry2 arg) {
      double dVal = blockPos.getX() - arg.blockPos.getX();
      double dVal2 = blockPos.getY() - arg.blockPos.getY();
      double dVal3 = blockPos.getZ() - arg.blockPos.getZ();
      double dVal4 = Math.sqrt(dVal * dVal + dVal2 * dVal2 * 1.5 + dVal3 * dVal3);
      return Math.max(0.0, dVal4 - (arg.flag ? 3.0 : 0.0)) * 4.6 * 1.3;
   }

   public static List<PerfComponent2.Entry5> computeList(PerfComponent2.Part2 arg) {
      ArrayList list2 = new ArrayList();

      for (PerfComponent2.Part2 part2 = arg; part2 != null; part2 = part2.refAlt) {
         list2.add(new PerfComponent2.Entry5(part2.blockPos, part2.ref));
      }

      Collections.reverse(list2);
      return list2;
   }

   public List<PerfComponent2.Entry4> computeList(PerfComponent2.Part2 arg, PerfComponent2.Entry2 arg2) {
      BlockPos blockPos3 = arg.blockPos;
      this.value = !this.matches_12(blockPos3) && !this.matches_12(blockPos3.up()) ? 1.0 : (this.flagAlt ? 5.0 : -1.0);
      boolean flag2 = this.matchesCore(blockPos3);
      boolean flag3 = matches(arg.ref) || this.matches_15(blockPos3.down()) && !flag2;
      ArrayList list2 = new ArrayList(14);

      for (Direction dir : DIRECTIONARRAY) {
         BlockPos blockPos4 = blockPos3.offset(dir);
         boolean flag4 = this.matches_11(blockPos4);
         if ((this.matches_15(blockPos4.down()) || flag4) && (this.flagAlt || !this.matches_14(blockPos4))) {
            double dVal = this.computeDouble(blockPos4, blockPos4.up());
            if (dVal >= 0.0 && flag4 && this.matches_10(blockPos4.up(2))) {
               dVal += 4.0;
            }

            if (dVal >= 0.0) {
               list2.add(new PerfComponent2.Entry4(blockPos4, PerfComponent2.Mode.REFAlt, (!flag4 && !this.matches_12(blockPos4) ? 4.6 : 10.12) + dVal, arg.count));
            }
         }

         if (this.matches_11(blockPos3)
            && this.matchesAux(blockPos3.up(3))
            && this.matches_15(blockPos4.up())
            && this.matchesAux(blockPos4.up(2))
            && this.matchesAux(blockPos4.up(3))) {
            list2.add(new PerfComponent2.Entry4(blockPos4.up(2), PerfComponent2.Mode.REFNext, 9.0, arg.count));
         }

         if (this.matches_15(blockPos4) && !this.matches_14(blockPos4.up())) {
            BlockPos blockPos5 = blockPos4.up();
            double dVal2 = this.computeDouble(blockPos3.up(2), blockPos5, blockPos5.up());
            if (dVal2 >= 0.0 && this.matchesMain(blockPos3) && (this.matches_12(blockPos5) || this.matches_12(blockPos5.up()))) {
               dVal2 += 20.0;
            }

            if (dVal2 >= 0.0 && this.matchesMain(blockPos3) && !this.matchesAux(blockPos3.up(2))) {
               dVal2 = -1.0;
            }

            if (dVal2 > 0.0 && blockPos3.getY() >= arg2.blockPos.getY() + 2) {
               dVal2 = -1.0;
            }

            if (dVal2 >= 0.0) {
               list2.add(new PerfComponent2.Entry4(blockPos5, PerfComponent2.Mode.REFNext, 7.0 + dVal2, arg.count));
            }
         }

         if (this.flag
            && blockPos3.getY() > arg2.blockPos.getY() - 2
            && !this.matchesAux(blockPos4.down())
            && this.matches_15(blockPos4.down(2))
            && !this.matches_12(blockPos4.down())) {
            double dVal3 = this.computeDouble(blockPos4, blockPos4.up(), blockPos4.down());
            if (dVal3 >= 0.0) {
               list2.add(new PerfComponent2.Entry4(blockPos4.down(), PerfComponent2.Mode.REFMain, 5.0 + dVal3, arg.count));
            }
         }

         if (this.matchesAux(blockPos4.down())) {
            double dVal4 = this.computeDouble(blockPos4, blockPos4.up());
            if (!(dVal4 < 0.0)) {
               for (int num = 1; num <= 24; num++) {
                  BlockPos blockPos6 = blockPos4.down(num);
                  if (!this.matchesAux(blockPos6)) {
                     break;
                  }

                  boolean flag5 = this.matchesCore(blockPos6);
                  if (this.matches_11(blockPos6) || flag5 || this.matches_15(blockPos6.down()) && !this.matches_14(blockPos6)) {
                     if (num <= 3 || this.matches_12(blockPos6) || flag5) {
                        list2.add(new PerfComponent2.Entry4(blockPos6, PerfComponent2.Mode.REFMain, 4.0 + num + dVal4, arg.count));
                     }
                     break;
                  }
               }
            }
         }
      }

      for (int[] numArr : COUNTARRAYARRAY) {
         BlockPos blockPos7 = blockPos3.add(numArr[0], 0, numArr[1]);
         BlockPos blockPos8 = blockPos3.add(numArr[0], 0, 0);
         BlockPos blockPos9 = blockPos3.add(0, 0, numArr[1]);
         if (this.matches_15(blockPos7.down())
            && !this.matches_12(blockPos7)
            && this.matchesAux(blockPos7)
            && this.matchesAux(blockPos7.up())
            && this.matchesAux(blockPos8)
            && this.matchesAux(blockPos8.up())
            && this.matchesAux(blockPos9)
            && this.matchesAux(blockPos9.up())
            && !this.matchesCore(blockPos7)) {
            list2.add(new PerfComponent2.Entry4(blockPos7, PerfComponent2.Mode.REFAlt, 6.5043999999999995, arg.count));
         }
      }

      if (flag2) {
         BlockPos blockPos10 = blockPos3.up();
         BlockPos blockPos11 = blockPos3.down();
         if (this.matchesCore(blockPos10) && this.matchesAux(blockPos10.up())) {
            list2.add(new PerfComponent2.Entry4(blockPos10, PerfComponent2.Mode.REF_8, 6.0, arg.count));
         }

         if (this.matchesCore(blockPos11) || this.matchesAux(blockPos11) && this.matches_15(blockPos11.down())) {
            list2.add(new PerfComponent2.Entry4(blockPos11, PerfComponent2.Mode.REF_8, 7.0, arg.count));
         }
      }

      if (this.flagAlt && this.matches_12(blockPos3)) {
         for (Direction dir2 : Direction.values()) {
            BlockPos blockPos12 = blockPos3.offset(dir2);
            if (this.matches_12(blockPos12) && this.matchesAux(blockPos12) && this.computeInt(blockPos12) <= 10 && (dir2 == Direction.DOWN || this.matchesAux(blockPos12.up()))) {
               list2.add(new PerfComponent2.Entry4(blockPos12, PerfComponent2.Mode.REFAux, 13.155999999999999, arg.count));
            }
         }
      }

      BlockPos blockPos13 = blockPos3.down();
      if (this.flag && blockPos3.getY() > arg2.blockPos.getY() - 2 && !this.matchesAux(blockPos13) && this.matches_15(blockPos13.down())) {
         double dVal5 = this.value < 0.0 ? -1.0 : this.computeDouble(blockPos13);
         if (dVal5 >= 0.0) {
            list2.add(new PerfComponent2.Entry4(blockPos13, PerfComponent2.Mode.REFSub, 4.6 + dVal5 * this.value, arg.count));
         }
      }

      if (arg.count < this.count && flag3) {
         for (Direction dir3 : DIRECTIONARRAY) {
            BlockPos blockPos14 = blockPos3.offset(dir3);
            BlockPos blockPos15 = blockPos14.down();
            if (!this.matches_15(blockPos15) && this.matchesAlt(blockPos15)) {
               double dVal6 = this.computeDouble(blockPos14, blockPos14.up());
               if (dVal6 >= 0.0) {
                  list2.add(new PerfComponent2.Entry4(blockPos14, PerfComponent2.Mode.REFCore, 16.0 + dVal6, arg.count + 1));
               }
            }
         }
      }

      if (arg.count < this.count && blockPos3.getY() < arg2.blockPos.getY() + 2 && flag3 && !this.matchesEx(blockPos3)) {
         BlockState state = this.blockView.getBlockState(blockPos3);
         double dVal7 = !matchesNext(state) && !matchesMain(state) ? -1.0 : this.computeDouble(new BlockPos[]{blockPos3.up(2)});
         if (dVal7 >= 0.0 && !matchesNext(state)) {
            dVal7 += 10.0;
         }

         if (dVal7 >= 0.0) {
            list2.add(new PerfComponent2.Entry4(blockPos3.up(), PerfComponent2.Mode.REFExtra, 14.0 + dVal7, arg.count + 1));
         }
      }

      return list2;
   }

   public double computeDouble(BlockPos... blockPoss) {
      double dVal = 0.0;

      for (BlockPos blockPos3 : blockPoss) {
         if (!this.matchesAux(blockPos3)) {
            if (!this.flag) {
               return -1.0;
            }

            double dVal2 = this.value < 0.0 ? -1.0 : this.computeDouble(blockPos3);
            if (dVal2 < 0.0) {
               return -1.0;
            }

            dVal += dVal2 * this.value;
         }
      }

      return dVal;
   }

   public boolean matches_13(BlockPos blockPos) {
      boolean flag2;
      if (this.blockView instanceof PerfComponent6 perfComponent6) {
         flag2 = perfComponent6.matchesAlt(blockPos);
      } else {
         if (this.blockView instanceof WorldView worldView && worldView.isChunkLoaded(blockPos)) {
            return true;
         }

         flag2 = false;
      }

      return flag2;
   }

   public boolean matchesAux(BlockPos blockPos) {
      if (!this.matches_13(blockPos)) {
         return false;
      }

      BlockState state = this.blockView.getBlockState(blockPos);
      if (matches(state)) {
         return false;
      }

      FluidState fluidState = state.getFluidState();
      return !fluidState.isIn(FluidTags.LAVA) ? matchesAlt(state) || matchesMain(state) || state.getCollisionShape(this.blockView, blockPos).isEmpty() : false;
   }

   public static boolean matchesMain(BlockState blockState) {
      return blockState.getBlock() instanceof SnowBlock && (Integer)blockState.get(SnowBlock.LAYERS) < 8;
   }

   public static boolean matchesNext(BlockState blockState) {
      return blockState.getBlock() instanceof SnowBlock ? (Integer)blockState.get(SnowBlock.LAYERS) == 1 : blockState.isReplaceable();
   }

   public boolean matches_15(BlockPos blockPos) {
      if (!this.matches_13(blockPos)) {
         return false;
      }

      BlockState state = this.blockView.getBlockState(blockPos);
      if (!matches(state) && !state.isOf(Blocks.MAGMA_BLOCK)) {
         VoxelShape voxelShape = state.getCollisionShape(this.blockView, blockPos);
         if (voxelShape.isEmpty()) {
            return false;
         }

         double dVal = voxelShape.getMax(Axis.Y);
         return dVal >= 0.8 && dVal <= 1.0;
      } else {
         return false;
      }
   }

   public static boolean matchesAlt(BlockState blockState) {
      return blockState.isIn(BlockTags.CLIMBABLE) && !blockState.isOf(Blocks.SCAFFOLDING);
   }

   public boolean matchesCore(BlockPos blockPos) {
      return this.matches_13(blockPos) && matchesAlt(this.blockView.getBlockState(blockPos));
   }

   public boolean matches_10(BlockPos blockPos) {
      return this.matches_13(blockPos) && this.blockView.getBlockState(blockPos).isOf(Blocks.LILY_PAD);
   }

   public boolean matchesEx(BlockPos blockPos) {
      return !this.blockView.getFluidState(blockPos).isEmpty();
   }

   public boolean matchesExt(BlockPos blockPos) {
      return this.matches_12(blockPos);
   }

   public boolean matches_12(BlockPos blockPos) {
      if (!this.matches_13(blockPos)) {
         return false;
      }

      FluidState fluidState = this.blockView.getFluidState(blockPos);
      return fluidState.isIn(FluidTags.WATER);
   }

   public boolean matches_11(BlockPos blockPos) {
      BlockPos blockPos3 = blockPos.up(2);
      return this.matches_12(blockPos) && this.matches_12(blockPos.up()) && !this.matches_12(blockPos3) && (this.matchesAux(blockPos3) || this.matches_10(blockPos3));
   }

   public boolean matches(BlockPos blockPos) {
      return this.matches_12(blockPos) && !this.matches_12(blockPos.up()) && this.matchesAux(blockPos.up());
   }

   public boolean matchesMain(BlockPos blockPos) {
      return !this.matches_12(blockPos)
         ? false
         : this.blockView.getFluidState(blockPos).getHeight(this.blockView, blockPos) > 0.4F || this.matches_12(blockPos.up());
   }

   public boolean matchesNext(BlockPos blockPos) {
      return this.matchesSub(blockPos) || this.matchesSub(blockPos.up());
   }

   public boolean matchesSub(BlockPos blockPos) {
      return this.matches_12(blockPos) && this.blockView.getFluidState(blockPos).getVelocity(this.blockView, blockPos).horizontalLengthSquared() > 1.0E-4;
   }

   public int computeIntAlt(BlockPos blockPos) {
      int num = 0;

      for (Direction dir : DIRECTIONARRAY) {
         BlockPos blockPos3 = blockPos.offset(dir);
         if (this.matchesAux(blockPos3) && !this.matches_12(blockPos3) && !this.matchesCore(blockPos3)) {
            int num2 = 0;

            for (BlockPos blockPos4 = blockPos3.down(); num2 < 4 && this.matchesAux(blockPos4) && !this.matches_12(blockPos4) && !this.matchesCore(blockPos4); blockPos4 = blockPos4.down()) {
               num2++;
            }

            if (num2 >= 4) {
               num++;
            }
         }
      }

      return num;
   }

   public int computeInt(BlockPos blockPos) {
      int num = 0;

      for (BlockPos blockPos3 = blockPos.up(); this.matches_12(blockPos3) && num <= 10; blockPos3 = blockPos3.up()) {
         num++;
      }

      return num;
   }

   public static boolean matches(BlockView blockView, BlockPos blockPos) {
      for (Direction dir : Direction.values()) {
         FluidState fluidState = blockView.getFluidState(blockPos.offset(dir));
         if (fluidState.isIn(FluidTags.WATER)) {
            return true;
         }
      }

      FluidState fluidState2 = blockView.getFluidState(blockPos);
      return fluidState2.isIn(FluidTags.WATER);
   }

   public boolean matches_14(BlockPos blockPos) {
      return this.matches_12(blockPos.up()) && this.matches_12(blockPos.up(2));
   }

   public boolean matchesAlt(BlockPos blockPos) {
      if (!this.matches_13(blockPos)) {
         return false;
      }

      BlockState state = this.blockView.getBlockState(blockPos);
      FluidState fluidState = state.getFluidState();
      return matchesNext(state) && !fluidState.isIn(FluidTags.LAVA);
   }

   public static boolean matches(BlockState blockState) {
      return blockState.isOf(Blocks.FIRE)
         || blockState.isOf(Blocks.SOUL_FIRE)
         || blockState.isOf(Blocks.LAVA)
         || blockState.isOf(Blocks.COBWEB)
         || blockState.isOf(Blocks.SWEET_BERRY_BUSH)
         || blockState.isOf(Blocks.POWDER_SNOW)
         || blockState.isOf(Blocks.WITHER_ROSE)
         || blockState.isOf(Blocks.CACTUS)
         || blockState.isOf(Blocks.CAMPFIRE)
         || blockState.isOf(Blocks.SOUL_CAMPFIRE)
         || blockState.isOf(Blocks.POINTED_DRIPSTONE);
   }

   public boolean matchesExtra(BlockPos blockPos) {
      return this.computeDouble(blockPos) >= 0.0;
   }

   public double computeDouble(BlockPos blockPos) {
      if (this.flag && !this.set.contains(blockPos) && this.matches_13(blockPos)) {
         BlockState state = this.blockView.getBlockState(blockPos);
         if (!state.isAir() && !state.hasBlockEntity() && state.getFluidState().isEmpty()) {
            double dVal = this.map.computeIfAbsent(state, blockState -> this.computeDouble(blockState, blockPos));
            if (dVal < 0.0) {
               return -1.0;
            }

            boolean flag2 = dVal > 1.0;
            double dVal2 = 0.0;

            for (Direction dir : Direction.values()) {
               FluidState fluidState = this.blockView.getFluidState(blockPos.offset(dir));
               if (fluidState.isIn(FluidTags.LAVA)) {
                  return -1.0;
               }

               if (!fluidState.isEmpty() && flag2) {
                  dVal2 += 30.0;
               }
            }

            if (this.blockView.getBlockState(blockPos.up()).getBlock() instanceof FallingBlock) {
               dVal2 += 15.0;
            }

            return dVal + 12.0 + dVal2;
         } else {
            return -1.0;
         }
      } else {
         return -1.0;
      }
   }

   public double computeDouble(BlockState blockState, BlockPos blockPos) {
      float fVal = blockState.getHardness(this.blockView, blockPos);
      if (fVal < 0.0F) {
         return -1.0;
      }

      if (fVal == 0.0F) {
         return 1.0;
      }

      float fVal2 = 1.0F;
      boolean flag2 = !blockState.isToolRequired();

      for (ItemStack stack : this.list) {
         float fVal3 = stack.getMiningSpeedMultiplier(blockState);
         if (fVal3 > 1.0F) {
            fVal3 += computeInt(stack);
         }

         fVal2 = Math.max(fVal2, fVal3);
         if (stack.isSuitableFor(blockState)) {
            flag2 = true;
         }
      }

      double dVal = Math.ceil(1.0 / (fVal2 / fVal / (flag2 ? 30.0 : 100.0)));
      return dVal > 160.0 ? -1.0 : dVal;
   }

   public static int computeInt(ItemStack itemStack) {
      for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry mapEntry : itemStack.getEnchantments().getEnchantmentEntries()) {
         if (((RegistryEntry)mapEntry.getKey()).matchesKey(Enchantments.EFFICIENCY)) {
            return mapEntry.getIntValue() * mapEntry.getIntValue() + 1;
         }
      }

      return 0;
   }

   public record Entry(List<PerfComponent2.Entry5> list, boolean flag) {

      public List<PerfComponent2.Entry5> listAlt() {
         return this.list;
      }

      public boolean flagAlt() {
         return this.flag;
      }
   }

   public record Entry2(BlockPos blockPos, boolean flag) {

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public boolean flagAlt() {
         return this.flag;
      }
   }

   public record Entry3(long longVal, int count) {
      public static final PerfComponent2.Entry3 REF = new PerfComponent2.Entry3(80000000L, 60000);
      public static final PerfComponent2.Entry3 REFAlt = new PerfComponent2.Entry3(700000000L, 300000);

      public long longValAlt() {
         return this.longVal;
      }

      public int countAlt() {
         return this.count;
      }
   }

   public record Entry4(BlockPos blockPos, PerfComponent2.Mode ref, double value, int count) {

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public PerfComponent2.Mode refAlt() {
         return this.ref;
      }

      public double valueAlt() {
         return this.value;
      }

      public int countAlt() {
         return this.count;
      }
   }

   public record Entry5(BlockPos blockPos, PerfComponent2.Mode ref) {

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public PerfComponent2.Mode refAlt() {
         return this.ref;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra,
      REFCore,
      REFAux,
      REF_8;

      public static PerfComponent2.Mode[] getAlt() {
         return new PerfComponent2.Mode[]{REF, REFAlt, REFNext, REFMain, REFSub, REFExtra, REFCore, REFAux, REF_8};
      }
   }

   public static final class Part2 {
      public final BlockPos blockPos;
      public final PerfComponent2.Mode ref;
      public final PerfComponent2.Part2 refAlt;
      public final double value;
      public final double valueAlt;
      public final double valueNext;
      public final int count;
      public boolean flag;

      public Part2(BlockPos blockPos, PerfComponent2.Mode arg, PerfComponent2.Part2 arg2, double d, double e, int i) {
         this.blockPos = blockPos;
         this.ref = arg;
         this.refAlt = arg2;
         this.value = d;
         this.valueAlt = e;
         this.valueNext = d + e;
         this.count = i;
      }
   }
}
