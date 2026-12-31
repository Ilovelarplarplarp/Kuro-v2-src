package kuro.neo.pathing.world.snapshot;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.util.BlockUtils;
import kuro.neo.pathing.physics.BubbleColumn;
import kuro.neo.pathing.physics.BubbleColumn2;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.UnsupportedPhysics;
import kuro.neo.pathing.physics.UnsupportedPhysicsKind;
import kuro.neo.pathing.physics.WaterPhysics;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CollisionClass;
import kuro.neo.pathing.world.Medium;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;

public final class BlockPhysicsCapture {
   @NotNull
   public static final BlockPhysicsCapture uv = new BlockPhysicsCapture();
   public static final double uw = 2.0;
   public static final double ux = 0.20000008807907105;
   public static final double uy = 0.799999911920929;
   @NotNull
   public static final VoxelShape uz;
   @NotNull
   public static final VoxelShape uA;
   @NotNull
   public static final List<VoxelShape> uB;

   @NotNull
   public final CoarseVoxel compute(@NotNull VoxelShape voxelShape, boolean bl, double d) {
      Intrinsics.checkNotNullParameter(voxelShape, "");
      if (voxelShape.isEmpty()) {
         return CoarseVoxel.rD.getCore();
      }

      VoxelShape voxelShape2 = VoxelShapes.combineAndSimplify(voxelShape, uA, BooleanBiFunction.AND);
      Intrinsics.checkNotNullExpressionValue(voxelShape2, "");
      VoxelShape voxelShape3 = voxelShape2;
      double dVal = voxelShape3.isEmpty() ? 0.0 : voxelShape3.getMax(Axis.Y);
      boolean flag = dVal > 1.0000001;
      boolean flag2 = !VoxelShapes.matchesAnywhere(voxelShape, uz, BooleanBiFunction.AND);
      Double dObj = dVal;
      double dVal2 = dObj.doubleValue();
      boolean flag3 = flag2;
      boolean flag4 = false;
      byte byteVal = 0;
      boolean flag5 = !flag && dVal2 > 0.0;
      Double dObj2 = (flag5 ? dObj : null) != null ? RangesKt.coerceAtMost((double)(flag5 ? dObj : 0.0), 1.0) : null;
      double dVal3 = RangesKt.coerceAtLeast(dVal - 1.0, 0.0);
      Iterable items = uB;
      byte byteVal2 = 0;
      Object obj = null;
      boolean flag6 = bl;
      double dVal4 = dVal3;
      Double dObj3 = dObj2;
      flag3 = flag3;
      flag4 = flag4;
      boolean flag7 = false;
      int num = 0;
      byteVal = byteVal2;

      for (Object obj2 : items) {
         int num2 = num++;
         if (num2 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         VoxelShape voxelShape4 = (VoxelShape)obj2;
         byte byteVal3 = byteVal;
         int num3 = num2;
         boolean flag8 = false;
         byteVal = (byte)(VoxelShapes.matchesAnywhere(voxelShape, voxelShape4, BooleanBiFunction.AND) ? byteVal3 : byteVal3 | 1 << num3);
      }

      byte byteVal4 = byteVal;
      boolean flag9 = CollisionClass.sb.compute(voxelShape) == CollisionClass.se;
      Object obj3 = null;
      byte byteVal5 = 32;
      double dVal5 = d;
      boolean flag10 = flag9;
      byte byteVal6 = byteVal4;
      Object obj4 = obj;
      boolean flag11 = flag6;
      double dVal6 = dVal4;
      Double dObj4 = dObj3;
      boolean flag12 = flag3;
      boolean flag13 = flag4;
      return new CoarseVoxel(flag13, flag12, dObj4, dVal6, flag11, (Medium)obj4, byteVal6, flag10, dVal5, byteVal5, (DefaultConstructorMarker)obj3);
   }

   public static CoarseVoxel compute(BlockPhysicsCapture arg, VoxelShape voxelShape, boolean bl, double d, int i, Object object) {
      if ((i & 2) != 0) {
         bl = false;
      }

      if ((i & 4) != 0) {
         d = 1.0;
      }

      return arg.compute(voxelShape, bl, d);
   }

   @NotNull
   public final SnapshotBlockPhysics computeAlt(
      @NotNull BlockState blockState, @NotNull BlockView blockView, @NotNull BlockPos blockPos, @NotNull ShapeContext shapeContext, @NotNull HazardRules arg
   ) {
      Intrinsics.checkNotNullParameter(blockState, "");
      Intrinsics.checkNotNullParameter(blockView, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(shapeContext, "");
      Intrinsics.checkNotNullParameter(arg, "");
      SnapshotBlockPhysics snapshotBlockPhysics = this.compute(blockState, blockView, blockPos, shapeContext, arg);
      if (!arg.checkSub()) {
         return snapshotBlockPhysics;
      } else {
         Integer numObj = this.computeInteger(blockState, blockView, blockPos);
         if (numObj != null) {
            int num = numObj;
            Comparable comparable = blockState.get((Property)Properties.OPEN);
            Intrinsics.checkNotNullExpressionValue(comparable, "");
            boolean flag = (Boolean)comparable;
            Object obj = blockState.cycle((Property)Properties.OPEN);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            SnapshotBlockPhysics snapshotBlockPhysics2 = this.compute((BlockState)obj, blockView, blockPos, shapeContext, arg);
            return new DoorToggle(flag ? snapshotBlockPhysics2 : snapshotBlockPhysics, flag ? snapshotBlockPhysics : snapshotBlockPhysics2, num, flag).compute(flag);
         } else {
            return snapshotBlockPhysics;
         }
      }
   }

   public static SnapshotBlockPhysics compute(
      BlockPhysicsCapture arg, BlockState blockState, BlockView blockView, BlockPos blockPos, ShapeContext shapeContext, HazardRules arg2, int i, Object object
   ) {
      if ((i & 16) != 0) {
         arg2 = HazardRules.vl.get();
      }

      return arg.computeAlt(blockState, blockView, blockPos, shapeContext, arg2);
   }

   public final boolean matches(@NotNull BlockState blockState) {
      Intrinsics.checkNotNullParameter(blockState, "");
      return DoorBlock.canOpenByHand(blockState)
         || blockState.getBlock() instanceof FenceGateBlock
         || blockState.getBlock() instanceof TrapdoorBlock && !blockState.isOf(Blocks.IRON_TRAPDOOR);
   }

   public final Integer computeInteger(BlockState blockState, BlockView blockView, BlockPos blockPos) {
      return DoorBlock.canOpenByHand(blockState)
         ? blockState.get((Property)DoorBlock.HALF) == DoubleBlockHalf.LOWER ? 1 : -1
         : (
            blockState.getBlock() instanceof FenceGateBlock
               ? 0
               : (
                  blockState.getBlock() instanceof TrapdoorBlock
                        && !blockState.isOf(Blocks.IRON_TRAPDOOR)
                        && !blockView.getBlockState(blockPos.down()).isIn(BlockTags.CLIMBABLE)
                     ? 0
                     : null
               )
         );
   }

   public final SnapshotBlockPhysics compute(BlockState blockState, BlockView blockView, BlockPos blockPos, ShapeContext shapeContext, HazardRules arg) {
      VoxelShape voxelShape2 = blockState.isOf(Blocks.POWDER_SNOW) ? VoxelShapes.empty() : blockState.getCollisionShape(blockView, blockPos, shapeContext);
      Intrinsics.checkNotNull(voxelShape2);
      VoxelShape voxelShape3 = voxelShape2;
      UnsupportedPhysics unsupportedPhysics = this.compute(blockState, arg);
      boolean flag = blockState.isOf(Blocks.SLIME_BLOCK);
      CoarseVoxel coarseVoxel = unsupportedPhysics != null
         ? CoarseVoxel.rD.getMain()
         : (
            blockState.isIn(BlockTags.CLIMBABLE)
               ? CoarseVoxel.rD.getAlt()
               : (
                  BubbleColumn2.compute(blockState) == BubbleColumn.REFAlt
                     ? CoarseVoxel.rD.getNext()
                     : (
                        !blockState.getFluidState().isEmpty() && voxelShape3.isEmpty()
                           ? CoarseVoxel.rD.getExtra()
                           : this.compute(voxelShape3, flag, blockState.getBlock().getVelocityMultiplier())
                     )
               )
         );
      VoxelShape voxelShape4 = arg.checkSub() ? this.computeVoxelShape(blockState, blockView, blockPos, shapeContext, voxelShape3) : null;
      double dVal = blockState.getBlock().getSlipperiness();
      double dVal2 = blockState.getBlock().getVelocityMultiplier();
      double dVal3 = blockState.getBlock().getJumpVelocityMultiplier();
      boolean flag2 = BlockUtils.REF.matches(blockState);
      double dVal4 = BubbleColumn2.computeDouble(blockState);
      FluidState fluidState = blockState.getFluidState();
      FluidState fluidState2 = fluidState;
      boolean flag3 = flag;
      double dVal5 = dVal4;
      boolean flag4 = flag2;
      CoarseVoxel coarseVoxel2 = coarseVoxel;
      UnsupportedPhysics unsupportedPhysics2 = unsupportedPhysics;
      double dVal6 = dVal3;
      double dVal7 = dVal2;
      double dVal8 = dVal;
      VoxelShape voxelShape5 = voxelShape3;
      boolean flag5 = false;
      boolean flag6 = fluidState2.isIn(FluidTags.WATER);
      VoxelShape voxelShape6 = voxelShape5;
      dVal = dVal8;
      dVal2 = dVal7;
      dVal3 = dVal6;
      UnsupportedPhysics unsupportedPhysics3 = unsupportedPhysics2;
      CoarseVoxel coarseVoxel3 = coarseVoxel2;
      flag2 = flag4;
      dVal4 = dVal5;
      boolean flag7 = flag3;
      FluidState fluidState3 = flag6 ? fluidState : null;
      WaterPhysics waterPhysics;
      if ((flag6 ? fluidState : null) != null) {
         fluidState2 = fluidState3;
         flag3 = flag3;
         dVal5 = dVal5;
         flag4 = flag4;
         coarseVoxel2 = coarseVoxel2;
         unsupportedPhysics2 = unsupportedPhysics2;
         dVal6 = dVal6;
         dVal7 = dVal7;
         dVal8 = dVal8;
         voxelShape5 = voxelShape5;
         flag5 = false;
         float fVal = fluidState2.getHeight(blockView, blockPos);
         Vec3d vec = fluidState2.getVelocity(blockView, blockPos);
         Intrinsics.checkNotNullExpressionValue(vec, "");
         WaterPhysics waterPhysics2 = new WaterPhysics(fVal, vec, BubbleColumn2.compute(blockState));
         voxelShape6 = voxelShape5;
         dVal = dVal8;
         dVal2 = dVal7;
         dVal3 = dVal6;
         unsupportedPhysics3 = unsupportedPhysics2;
         coarseVoxel3 = coarseVoxel2;
         flag2 = flag4;
         dVal4 = dVal5;
         flag7 = flag3;
         waterPhysics = waterPhysics2;
      } else {
         waterPhysics = null;
      }

      boolean flag8 = arg.checkCore() && blockState.isOf(Blocks.MAGMA_BLOCK);
      FallRule fallRule = this.matches(blockState, voxelShape3, blockView, blockPos) ? FallRule.REF.getSub() : BubbleColumn2.computeAlt(blockState);
      boolean flag9 = blockState.isOf(Blocks.HONEY_BLOCK);
      boolean flag10 = blockState.exceedsCube();
      Object obj = null;
      char ch = '耀';
      Object obj2 = null;
      VoxelShape voxelShape7 = voxelShape4;
      boolean flag11 = flag10;
      boolean flag12 = flag9;
      FallRule fallRule2 = fallRule;
      boolean flag13 = flag8;
      WaterPhysics waterPhysics3 = waterPhysics;
      boolean flag14 = flag7;
      double dVal9 = dVal4;
      boolean flag15 = flag2;
      CoarseVoxel coarseVoxel4 = coarseVoxel3;
      UnsupportedPhysics unsupportedPhysics4 = unsupportedPhysics3;
      double dVal10 = dVal3;
      double dVal11 = dVal2;
      double dVal12 = dVal;
      VoxelShape voxelShape8 = voxelShape6;
      return new SnapshotBlockPhysics(
         voxelShape8,
         dVal12,
         dVal11,
         dVal10,
         unsupportedPhysics4,
         coarseVoxel4,
         flag15,
         dVal9,
         flag14,
         waterPhysics3,
         flag13,
         fallRule2,
         flag12,
         flag11,
         voxelShape7,
         (DoorToggle)obj2,
         ch,
         (DefaultConstructorMarker)obj
      );
   }

   public final VoxelShape computeVoxelShape(BlockState blockState, BlockView blockView, BlockPos blockPos, ShapeContext shapeContext, VoxelShape voxelShape) {
      VoxelShape voxelShape2 = blockState.getOutlineShape(blockView, blockPos, shapeContext);
      Intrinsics.checkNotNullExpressionValue(voxelShape2, "");
      VoxelShape voxelShape3 = voxelShape2;
      if (blockState.hasModelOffset() && voxelShape.isEmpty() && !voxelShape3.isEmpty()) {
         return VoxelShapes.cuboid(0.0, 0.0, 0.0, 1.0, RangesKt.coerceAtMost(voxelShape3.getMax(Axis.Y) - blockState.getModelOffset(blockPos).y, 1.0), 1.0);
      }

      VoxelShape voxelShape4 = voxelShape3;
      VoxelShape voxelShape5 = voxelShape4;
      boolean flag = false;
      return !Intrinsics.areEqual(voxelShape5.getBoundingBoxes(), voxelShape.getBoundingBoxes()) ? voxelShape4 : null;
   }

   public final boolean matches(BlockState blockState, VoxelShape voxelShape, BlockView blockView, BlockPos blockPos) {
      FluidState fluidState = blockState.getFluidState();
      Intrinsics.checkNotNullExpressionValue(fluidState, "");
      FluidState fluidState2 = fluidState;
      return !fluidState2.isEmpty() && fluidState2.isIn(FluidTags.WATER) && !voxelShape.isEmpty() && voxelShape.getMax(Axis.Y) < fluidState2.getHeight(blockView, blockPos);
   }

   public final UnsupportedPhysics compute(BlockState blockState, HazardRules arg) {
      UnsupportedPhysicsKind unsupportedPhysicsKind = blockState.getFluidState().isEmpty()
            || blockState.getFluidState().isIn(FluidTags.WATER) && !blockState.isIn(BlockTags.CLIMBABLE)
         ? (
            blockState.isOf(Blocks.COBWEB)
               ? UnsupportedPhysicsKind.REFAlt
               : (
                  blockState.isOf(Blocks.POWDER_SNOW)
                     ? UnsupportedPhysicsKind.REFNext
                     : (
                        blockState.isOf(Blocks.SWEET_BERRY_BUSH)
                           ? UnsupportedPhysicsKind.REFMain
                           : (
                              !arg.checkAlt() || !blockState.isIn(BlockTags.FIRE) && !CampfireBlock.isLitCampfire(blockState)
                                 ? (arg.checkAux() && blockState.isOf(Blocks.CACTUS) ? UnsupportedPhysicsKind.REFCore : null)
                                 : UnsupportedPhysicsKind.REFExtra
                           )
                     )
               )
         )
         : UnsupportedPhysicsKind.REF;
      UnsupportedPhysics unsupportedPhysics;
      if (unsupportedPhysicsKind != null) {
         UnsupportedPhysicsKind unsupportedPhysicsKind2 = unsupportedPhysicsKind;
         boolean flag = false;
         unsupportedPhysics = new UnsupportedPhysics(unsupportedPhysicsKind2, String.valueOf(Registries.BLOCK.getRawId(blockState.getBlock())));
      } else {
         unsupportedPhysics = null;
      }

      return unsupportedPhysics;
   }

   static {
      VoxelShape voxelShape2 = VoxelShapes.cuboid(0.20000008807907105, 1.0E-7, 0.20000008807907105, 0.799999911920929, 0.9999999, 0.799999911920929);
      Intrinsics.checkNotNullExpressionValue(voxelShape2, "");
      uz = voxelShape2;
      voxelShape2 = VoxelShapes.cuboid(0.20000008807907105, 0.0, 0.20000008807907105, 0.799999911920929, 2.0, 0.799999911920929);
      Intrinsics.checkNotNullExpressionValue(voxelShape2, "");
      uA = voxelShape2;
      VoxelShape[] voxelShapeArr = new VoxelShape[]{
         VoxelShapes.cuboid(0.799999911920929, 1.0E-7, 0.20000008807907105, 1.0, 0.9999999, 0.799999911920929),
         VoxelShapes.cuboid(0.0, 1.0E-7, 0.20000008807907105, 0.20000008807907105, 0.9999999, 0.799999911920929),
         VoxelShapes.cuboid(0.20000008807907105, 1.0E-7, 0.799999911920929, 0.799999911920929, 0.9999999, 1.0),
         VoxelShapes.cuboid(0.20000008807907105, 1.0E-7, 0.0, 0.799999911920929, 0.9999999, 0.20000008807907105)
      };
      uB = CollectionsKt.listOf(voxelShapeArr);
   }
}
