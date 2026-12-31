package kuro.neo.pathing.core;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.config.blocks.PathingConfig;
import kuro.neo.lambda.config.blocks.RotationConfig;
import kuro.neo.lambda.interaction.managers.rotating.MouseHand;
import kuro.neo.lambda.interaction.managers.rotating.MouseLook;
import kuro.neo.lambda.util.FolderRegistry;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.physics.FallLimits;
import kuro.neo.pathing.physics.FallLimits2;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulationState2;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.search.SearchConfig;
import kuro.neo.pathing.session.PathingRequest;
import kuro.neo.pathing.session.PlanningPreparation;
import kuro.neo.pathing.session.PlanningPreparationResult;
import kuro.neo.pathing.world.snapshot.SimulationSnapshotBounds;
import net.minecraft.block.BlockState;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Stance2 {
   public static final int pH = 100000;
   public static final double pI = 0.6;
   public static final double pJ = 0.5;
   public static final double pK = 20.0;

   @NotNull
   public static final Stance compute(@NotNull ClientPlayerEntity clientPlayerEntity, @NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      Intrinsics.checkNotNullParameter(arg, "");
      World world2 = clientPlayerEntity.getEntityWorld();
      Intrinsics.checkNotNullExpressionValue(world2, "");
      World world3 = world2;
      if (!world3.isChunkLoaded(arg.getIntExtra() >> 4, arg.getInt() >> 4)) {
         return arg;
      }

      BlockPos blockPos = new BlockPos(arg.getIntExtra(), arg.getIntSub(), arg.getInt());
      BlockState state2 = world3.getBlockState(blockPos);
      Intrinsics.checkNotNullExpressionValue(state2, "");
      BlockState state3 = state2;
      if (state3.getOrEmpty((Property)Properties.DOUBLE_BLOCK_HALF).orElse(null) == DoubleBlockHalf.UPPER) {
         return arg.computeAlt(0, -1, 0);
      }

      VoxelShape voxelShape = state3.getCollisionShape((BlockView)world3, blockPos);
      Intrinsics.checkNotNullExpressionValue(voxelShape, "");
      VoxelShape voxelShape2 = voxelShape;
      if (voxelShape2.isEmpty()) {
         return arg;
      }

      double dVal = voxelShape2.getMax(Axis.Y);
      return dVal > 0.0 && dVal <= 0.6F ? arg.computeAlt(0, 1, 0) : arg;
   }

   @NotNull
   public static final PlayerPhysicsProfile compute(@NotNull PlayerPhysicsProfile arg, @NotNull PathingConfig arg2, double d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      boolean flag = arg.check() && !arg2.check_13();
      MouseLook.Companion companion = MouseLook.REF;
      Object obj = MinecraftClient.getInstance().options.getMouseSensitivity().getValue();
      Intrinsics.checkNotNullExpressionValue(obj, "");
      return PlayerPhysicsProfile.compute(
         arg,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         false,
         0.0,
         0.0,
         0.0,
         0,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         false,
         false,
         flag,
         0.0F,
         new MouseLook(MouseLook.Companion.computeDouble(companion, ((Number)obj).doubleValue(), false, 2, null), false, false, 6, null),
         0.0,
         d,
         2883583,
         null
      );
   }

   public static PlayerPhysicsProfile compute(PlayerPhysicsProfile arg, PathingConfig arg2, double d, int i, Object object) {
      if ((i & 2) != 0) {
         d = Double.POSITIVE_INFINITY;
      }

      return compute(arg, arg2, d);
   }

   @NotNull
   public static final PlanningPreparationResult compute(
      @NotNull ClientPlayerEntity clientPlayerEntity,
      @NotNull PathingRequest arg,
      @NotNull Stance arg2,
      @NotNull List<Stance> list,
      @Nullable MovementSimulationState arg3
   ) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      long longVal = System.currentTimeMillis();
      PathingConfig pathingConfig = arg.get();
      double dVal = arg.getAlt().getDoubleAlt();
      RotationConfig rotationConfig = arg.getAlt();
      int num = 0;
      MouseHand.Limits limits = new MouseHand.Limits(dVal, rotationConfig.getDoubleNext(), rotationConfig.getDouble());
      MouseHand.Limits limits2 = limits;
      num = 0;
      MouseHand.Limits limits3 = limits2.getDoubleSub() != 0.0 || !(limits2.getDoubleNext() >= 2.0 * limits2.getDoubleAlt()) ? limits : null;
      Stance stance = compute(clientPlayerEntity, arg2);
      Iterable items = list;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         Stance stance2 = (Stance)obj;
         ArrayList list3 = list2;
         boolean flag3 = false;
         list3.add(compute(clientPlayerEntity, stance2));
      }

      List list4 = list2;
      num = pathingConfig.checkAux() ? 100000 : (int)(pathingConfig.getDoubleNext() * 2.0);
      FallLimits fallLimits = FallLimits2.compute(clientPlayerEntity, num);
      int num2 = RangesKt.coerceIn(300 - MathKt.roundToInt(pathingConfig.getDoubleSub() * 20), 0, 299);
      PlayerPhysicsProfile playerPhysicsProfile = compute(PlayerPhysicsProfile.REF.compute(clientPlayerEntity), pathingConfig, dVal);
      flag2 = pathingConfig.checkCore() && !pathingConfig.check_12() && playerPhysicsProfile.checkExtra();
      SimpleMoveOptions simpleMoveOptions = new SimpleMoveOptions(
         false,
         false,
         3,
         4,
         pathingConfig.check_20(),
         pathingConfig.checkExtra(),
         pathingConfig.check_14(),
         false,
         pathingConfig.getIntNext(),
         3,
         false,
         false,
         pathingConfig.checkNext(),
         pathingConfig.getIntMain(),
         false,
         pathingConfig.checkAlt() && flag2 && dVal >= 90.0 && (limits3 == null || limits3.getDoubleNext() >= 90.0),
         fallLimits,
         pathingConfig.get(),
         pathingConfig.checkSub(),
         num2,
         pathingConfig.check_12() ? 20.0 : 0.0,
         pathingConfig.getDoubleMain(),
         19587,
         null
      );
      int num3 = pathingConfig.getInt_10();
      double dVal2 = pathingConfig.getDouble();
      boolean flag4 = pathingConfig.check_11();
      double dVal3 = pathingConfig.getDoubleAlt();
      List list5;
      if (flag2) {
         Boolean[] flagObjArr = new Boolean[]{true, false};
         list5 = CollectionsKt.listOf(flagObjArr);
      } else {
         list5 = CollectionsKt.listOf(false);
      }

      List list6 = list5;
      double dVal4 = pathingConfig.check_12() ? 20.0 : 0.0;
      boolean flag5 = pathingConfig.check_10();
      MouseLook mouseLook = playerPhysicsProfile.getAlt();
      boolean flag6 = pathingConfig.get().checkSub();
      boolean flag7 = pathingConfig.get().checkSub() && pathingConfig.check();
      MotionConstraints motionConstraints = new MotionConstraints(
         num3, dVal, dVal2, 0, null, list6, flag4, dVal3, fallLimits, dVal4, flag5, num2, mouseLook, limits3, flag6, flag7, 24, null
      );
      MovementSimulationState movementSimulationState = arg3;
      if (arg3 == null) {
         movementSimulationState = MovementSimulationState.Companion.compute(MovementSimulationState.REF, clientPlayerEntity, false, 2, null);
      }

      MovementSimulationState movementSimulationState2 = movementSimulationState;
      Stance stance3 = MovementSimulationState2.computeAlt(movementSimulationState2);
      if (stance3 == null) {
         stance3 = compute(clientPlayerEntity, movementSimulationState2);
         if (stance3 == null) {
            stance3 = MovementSimulationState2.compute(movementSimulationState2);
         }
      }

      Stance stance4 = stance3;
      if (!matches(movementSimulationState2.getVec3dNext())) {
         String str = "entry velocity %.3f b/t is outside what the planner simulates";
         Object[] objArr = new Object[]{movementSimulationState2.getVec3dNext().horizontalLength()};
         Object[] objArr2 = objArr;
         String str2 = String.format(str, Arrays.copyOf(objArr2, objArr2.length));
         Intrinsics.checkNotNullExpressionValue(str2, "");
         return new PlanningPreparationResult.Failed(str2);
      }

      if (!clientPlayerEntity.getEntityWorld().getWorldBorder().contains(new BlockPos(stance.getIntExtra(), stance.getIntSub(), stance.getInt()))) {
         return new PlanningPreparationResult.Failed("destination is outside the world border");
      }

      World world2 = clientPlayerEntity.getEntityWorld();
      Intrinsics.checkNotNullExpressionValue(world2, "");
      World world3 = world2;
      SimulationSnapshotBounds simulationSnapshotBounds = new SimulationSnapshotBounds(
         Integer.MIN_VALUE, world3.getBottomY(), Integer.MIN_VALUE, Integer.MAX_VALUE, world3.getBottomY() + world3.getHeight() - 1, Integer.MAX_VALUE
      );
      IntRange intRange = simulationSnapshotBounds.getIntRange();
      int num4 = intRange.getFirst();
      int num5 = intRange.getLast();
      int num6 = stance.getIntSub();
      if (num4 <= num6 ? num6 > num5 : true) {
         return new PlanningPreparationResult.Failed("destination is outside the simulable build height");
      }

      Path filePath = !pathingConfig.checkMain() && !pathingConfig.checkExt() && !Boolean.getBoolean("lambda.pathing.dumpFailures") ? null : FolderRegistry.REF.getPathNext();
      return new PlanningPreparationResult.Ready(
         new PlanningPreparation(
            stance,
            list4,
            simulationSnapshotBounds,
            simpleMoveOptions,
            motionConstraints,
            movementSimulationState2,
            playerPhysicsProfile,
            stance4,
            SearchConfig.fz.compute(pathingConfig.getIntAlt(), pathingConfig.getIntEx(), pathingConfig.getIntExt(), pathingConfig.getIntCore()),
            pathingConfig.getInt(),
            pathingConfig.getIntSub(),
            pathingConfig.getIntExtra(),
            filePath,
            pathingConfig.checkExt(),
            pathingConfig.check_17(),
            pathingConfig.check_19(),
            pathingConfig.getIntAux(),
            longVal,
            null,
            false,
            786432,
            null
         )
      );
   }

   public static PlanningPreparationResult compute(
      ClientPlayerEntity clientPlayerEntity, PathingRequest arg, Stance arg2, List list, MovementSimulationState arg3, int i, Object object
   ) {
      if ((i & 16) != 0) {
         arg3 = null;
      }

      return compute(clientPlayerEntity, arg, arg2, list, arg3);
   }

   public static final boolean matches(Vec3d vec3d) {
      return vec3d.horizontalLength() <= 0.6 && vec3d.y <= 0.5;
   }

   public static final Stance compute(ClientPlayerEntity clientPlayerEntity, MovementSimulationState arg) {
      if (arg.checkNext() && !matches(clientPlayerEntity, MovementSimulationState2.compute(arg))) {
         Iterable items = MovementSimulationState2.computeList(arg);
         boolean flag = false;
         Iterator iter = items.iterator();

         Object obj;
         while (true) {
            if (iter.hasNext()) {
               Object obj2 = iter.next();
               Stance stance = (Stance)obj2;
               boolean flag2 = false;
               if (!matches(clientPlayerEntity, stance)) {
                  continue;
               }

               obj = obj2;
               break;
            }

            obj = null;
            break;
         }

         return (Stance)obj;
      } else {
         return null;
      }
   }

   public static final boolean matches(ClientPlayerEntity clientPlayerEntity, Stance arg) {
      BlockPos blockPos = new BlockPos(arg.getIntExtra(), arg.getIntSub() - 1, arg.getInt());
      BlockState state2 = clientPlayerEntity.getEntityWorld().getBlockState(blockPos);
      Intrinsics.checkNotNullExpressionValue(state2, "");
      BlockState state3 = state2;
      return !state3.isIn(BlockTags.CLIMBABLE) && !state3.getCollisionShape((BlockView)clientPlayerEntity.getEntityWorld(), blockPos).isEmpty();
   }
}
