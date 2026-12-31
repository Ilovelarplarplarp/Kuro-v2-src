package kuro.neo.pathing.physics;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kuro.mixin.EntityAccessor;
import kuro.neo.lambda.util.BlockUtils;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LiveSimulationEnvironment implements SimulationEnvironment {
   @NotNull
   public final World world;
   @NotNull
   public final ClientPlayerEntity clientPlayerEntity;

   public LiveSimulationEnvironment(@NotNull World world, @NotNull ClientPlayerEntity clientPlayerEntity) {
      super();
      Intrinsics.checkNotNullParameter(world, "");
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      this.world = world;
      this.clientPlayerEntity = clientPlayerEntity;
   }

   @Override
   public double computeDoubleCore(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.world.getBlockState(blockPos).getBlock().getSlipperiness();
   }

   @Override
   public double computeDoubleExtra(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.world.getBlockState(blockPos).getBlock().getVelocityMultiplier();
   }

   @Override
   public double computeDoubleNext(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.world.getBlockState(blockPos).getBlock().getJumpVelocityMultiplier();
   }

   @NotNull
   @Override
   public Vec3d computeVec3d(@NotNull Vec3d vec3d, @NotNull Box box, boolean bl, double d) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(box, "");
      Box box2 = this.clientPlayerEntity.getBoundingBox();
      Intrinsics.checkNotNullExpressionValue(box2, "");
      Box box3 = box2;
      boolean flag = this.clientPlayerEntity.isOnGround();
      this.clientPlayerEntity.setBoundingBox(box);
      this.clientPlayerEntity.setOnGround(bl);

      Vec3d vec;
      try {
         ClientPlayerEntity player = this.clientPlayerEntity;
         Intrinsics.checkNotNull(this.clientPlayerEntity);
         vec = ((EntityAccessor)player).kuroCollide(vec3d);
         Intrinsics.checkNotNull(vec);
         vec = vec;
      } finally {
         this.clientPlayerEntity.setBoundingBox(box3);
         this.clientPlayerEntity.setOnGround(flag);
      }

      return vec;
   }

   @Nullable
   @Override
   public BlockPos computeBlockPos(@NotNull Box box, @NotNull Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      Box box2 = box;
      Vec3d vec = vec3d;
      boolean flag = false;
      BlockPos blockPos2 = null;
      double dVal = 0.0;
      dVal = Double.MAX_VALUE;
      Box box3 = box2;
      boolean flag2 = false;
      Box box4 = box3;
      boolean flag3 = false;
      int num = MathHelper.floor(box4.minX - 1.0E-7) - 1;
      int num2 = MathHelper.floor(box4.minY - 1.0E-7) - 1;
      int num3 = MathHelper.floor(box4.minZ - 1.0E-7) - 1;
      int num4 = MathHelper.floor(box4.maxX + 1.0E-7) + 1;
      int num5 = MathHelper.floor(box4.maxY + 1.0E-7) + 1;
      int num6 = MathHelper.floor(box4.maxZ + 1.0E-7) + 1;
      int num7 = num5;
      int num8 = num4;
      int num9 = num3;
      int num10 = num2;
      int num11 = num;
      boolean flag4 = false;
      Mutable mutPos = new Mutable();
      int num12 = num10;
      if (num12 <= num7) {
         while (true) {
            int num13 = num9;
            if (num13 <= num6) {
               while (true) {
                  int num14 = num11;
                  if (num14 <= num8) {
                     while (true) {
                        BlockPos blockPos3;
                        boolean flag5 = false;
                        label73: {
                           Mutable mutPos2 = mutPos.set(num14, num12, num13);
                           Intrinsics.checkNotNullExpressionValue(mutPos2, "");
                           blockPos3 = (BlockPos)mutPos2;
                           boolean flag6 = false;
                           BlockPos blockPos4 = blockPos3;
                           boolean flag7 = false;
                           VoxelShape voxelShape = this.world.getBlockState(blockPos4).getCollisionShape((BlockView)this.world, blockPos4);
                           Intrinsics.checkNotNullExpressionValue(voxelShape, "");
                           VoxelShape voxelShape2 = voxelShape;
                           if (!voxelShape2.isEmpty()) {
                              List list = voxelShape2.offset(blockPos4.getX(), blockPos4.getY(), blockPos4.getZ()).getBoundingBoxes();
                              Intrinsics.checkNotNullExpressionValue(list, "");
                              List list2 = list;
                              boolean flag8 = false;
                              boolean flag9;
                              if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
                                 flag9 = false;
                              } else {
                                 Iterator iter = list2.iterator();

                                 while (true) {
                                    if (!iter.hasNext()) {
                                       flag9 = false;
                                       break;
                                    }

                                    Object obj = iter.next();
                                    Box box5 = (Box)obj;
                                    boolean flag10 = false;
                                    if (box5.intersects(box)) {
                                       flag9 = true;
                                       break;
                                    }
                                 }
                              }

                              if (flag9) {
                                 flag5 = true;
                                 break label73;
                              }
                           }

                           flag5 = false;
                        }

                        if (flag5) {
                           BlockPos blockPos5 = blockPos3.toImmutable();
                           Intrinsics.checkNotNullExpressionValue(blockPos5, "");
                           BlockPos blockPos6 = blockPos5;
                           double dVal2 = blockPos6.getSquaredDistance((Position)vec);
                           if (dVal2 < dVal || dVal2 == dVal && (blockPos2 == null || blockPos2.compareTo((Vec3i)blockPos6) < 0)) {
                              blockPos2 = blockPos6;
                              dVal = dVal2;
                           }
                        }

                        if (num14 == num8) {
                           break;
                        }

                        num14++;
                     }
                  }

                  if (num13 == num6) {
                     break;
                  }

                  num13++;
               }
            }

            if (num12 == num7) {
               break;
            }

            num12++;
         }
      }

      return blockPos2;
   }

   @Override
   public boolean matchesExtra(@NotNull Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      return this.world.isSpaceEmpty((Entity)this.clientPlayerEntity, box);
   }

   @Override
   public boolean matchesAlt(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      BlockUtils blockUtils = BlockUtils.REF;
      BlockState state = this.world.getBlockState(blockPos);
      Intrinsics.checkNotNullExpressionValue(state, "");
      return blockUtils.matches(state);
   }

   @Override
   public boolean matchesSub(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.world.getBlockState(blockPos).isIn(BlockTags.CLIMBABLE);
   }

   @Override
   public double computeDouble(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      BlockState state = this.world.getBlockState(blockPos);
      Intrinsics.checkNotNullExpressionValue(state, "");
      return BubbleColumn2.computeDouble(state);
   }

   @Override
   public boolean matchesEx(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.world.getBlockState(blockPos).isOf(Blocks.SLIME_BLOCK);
   }

   @Override
   public boolean matchesCore(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.world.getBlockState(blockPos).isOf(Blocks.HONEY_BLOCK);
   }

   @Override
   public boolean matchesExt(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.world.getBlockState(blockPos).isOf(Blocks.MAGMA_BLOCK);
   }

   @NotNull
   @Override
   public FallRule computeMain(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      BlockState state = this.world.getBlockState(blockPos);
      Intrinsics.checkNotNullExpressionValue(state, "");
      return BubbleColumn2.computeAlt(state);
   }

   @Nullable
   @Override
   public WaterPhysics compute(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      FluidState fluidState = this.world.getFluidState(blockPos);
      FluidState fluidState2 = fluidState;
      boolean flag = false;
      FluidState fluidState3 = fluidState2.isIn(FluidTags.WATER) ? fluidState : null;
      WaterPhysics waterPhysics;
      if (fluidState3 != null) {
         fluidState2 = fluidState3;
         flag = false;
         float fVal = fluidState2.getHeight((BlockView)this.world, blockPos);
         Vec3d vec = fluidState2.getVelocity((BlockView)this.world, blockPos);
         Intrinsics.checkNotNullExpressionValue(vec, "");
         BlockState state = this.world.getBlockState(blockPos);
         Intrinsics.checkNotNullExpressionValue(state, "");
         waterPhysics = new WaterPhysics(fVal, vec, BubbleColumn2.compute(state));
      } else {
         waterPhysics = null;
      }

      return waterPhysics;
   }

   @Override
   public boolean matches(@NotNull Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      return this.world.containsFluid(box);
   }
}
