package kuro.neo.pathing.physics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.core.CoreComponent2;
import kuro.mixin.ClientPlayerEntityAccessor2;
import kuro.mixin.PlayerEntityAccessor;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import kuro.neo.lambda.util.player.MovementUtils;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MovementSimulationState {
   @NotNull
   public static final MovementSimulationState.Companion REF = new MovementSimulationState.Companion();
   @NotNull
   public final Vec3d vec3d;
   @NotNull
   public final Rotation ref;
   @NotNull
   public final Vec3d vec3dAlt;
   @NotNull
   public final Box box;
   public final boolean flag;
   public final boolean flagAlt;
   public final boolean flagNext;
   public final boolean flagMain;
   public final int count;
   @NotNull
   public final BlockPos blockPos;
   public final boolean flagSub;
   public final boolean flagExtra;
   public final boolean flagCore;
   @Nullable
   public final BlockPos blockPosAlt;
   public final int countAlt;
   public final boolean flagAux;
   public final boolean flag_8;
   public final double value;
   public final boolean flag_9;
   public final boolean flag_10;
   public final boolean flag_11;
   public final int countNext;
   @NotNull
   public final Rotation refAlt;

   public MovementSimulationState(
      @NotNull Vec3d vec3d,
      @NotNull Rotation arg,
      @NotNull Vec3d vec3d2,
      @NotNull Box box,
      boolean bl,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      int i,
      @NotNull BlockPos blockPos,
      boolean bl5,
      boolean bl6,
      boolean bl7,
      @Nullable BlockPos blockPos2,
      int j,
      boolean bl8,
      boolean bl9,
      double d,
      boolean bl10,
      boolean bl11,
      boolean bl12,
      int k,
      @NotNull Rotation arg2
   ) {
      super();
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(vec3d2, "");
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.vec3d = vec3d;
      this.ref = arg;
      this.vec3dAlt = vec3d2;
      this.box = box;
      this.flag = bl;
      this.flagAlt = bl2;
      this.flagNext = bl3;
      this.flagMain = bl4;
      this.count = i;
      this.blockPos = blockPos;
      this.flagSub = bl5;
      this.flagExtra = bl6;
      this.flagCore = bl7;
      this.blockPosAlt = blockPos2;
      this.countAlt = j;
      this.flagAux = bl8;
      this.flag_8 = bl9;
      this.value = d;
      this.flag_9 = bl10;
      this.flag_10 = bl11;
      this.flag_11 = bl12;
      this.countNext = k;
      this.refAlt = arg2;
   }

   public MovementSimulationState(
      Vec3d vec3d,
      Rotation arg,
      Vec3d vec3d2,
      Box box,
      boolean bl,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      int i,
      BlockPos blockPos,
      boolean bl5,
      boolean bl6,
      boolean bl7,
      BlockPos blockPos2,
      int j,
      boolean bl8,
      boolean bl9,
      double d,
      boolean bl10,
      boolean bl11,
      boolean bl12,
      int k,
      Rotation arg2,
      int l,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(vec3d, arg, vec3d2, box, bl, bl2, bl3, bl4, i, blockPos, bl5, bl6, bl7, ((l & 8192) != 0 ? null : blockPos2), ((l & 16384) != 0 ? 0 : j), ((l & 32768) != 0 ? false : bl8), ((l & 65536) != 0 ? false : bl9), ((l & 131072) != 0 ? 0.0 : d), ((l & 262144) != 0 ? false : bl10), ((l & 524288) != 0 ? false : bl11), ((l & 1048576) != 0 ? false : bl12), ((l & 2097152) != 0 ? 300 : k), ((l & 4194304) != 0 ? Rotation.REF.get() : arg2));
   }

   @NotNull
   public final Vec3d getVec3d() {
      return this.vec3d;
   }

   @NotNull
   public final Rotation getNext() {
      return this.ref;
   }

   @NotNull
   public final Vec3d getVec3dNext() {
      return this.vec3dAlt;
   }

   @NotNull
   public final Box getBox() {
      return this.box;
   }

   public final boolean checkNext() {
      return this.flag;
   }

   public final boolean checkCore() {
      return this.flagAlt;
   }

   public final boolean check() {
      return this.flagNext;
   }

   public final boolean checkExt() {
      return this.flagMain;
   }

   public final int getIntAlt() {
      return this.count;
   }

   @NotNull
   public final BlockPos getBlockPosNext() {
      return this.blockPos;
   }

   public final boolean check_13() {
      return this.flagSub;
   }

   public final boolean check_15() {
      return this.flagExtra;
   }

   public final boolean check_10() {
      return this.flagCore;
   }

   @Nullable
   public final BlockPos getBlockPosAlt() {
      return this.blockPosAlt;
   }

   public final int getInt() {
      return this.countAlt;
   }

   public final boolean check_23() {
      return this.flagAux;
   }

   public final boolean checkExtra() {
      return this.flag_8;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final boolean check_14() {
      return this.flag_9;
   }

   public final boolean check_16() {
      return this.flag_10;
   }

   public final boolean check_12() {
      return this.flag_11;
   }

   public final int getIntNext() {
      return this.countNext;
   }

   @NotNull
   public final Rotation getMain() {
      return this.refAlt;
   }

   @NotNull
   public final Vec3d getVec3dAlt() {
      return this.vec3d;
   }

   @NotNull
   public final Rotation get() {
      return this.ref;
   }

   @NotNull
   public final Vec3d getVec3dMain() {
      return this.vec3dAlt;
   }

   @NotNull
   public final Box getBoxAlt() {
      return this.box;
   }

   public final boolean check_19() {
      return this.flag;
   }

   public final boolean checkAux() {
      return this.flagAlt;
   }

   public final boolean check_21() {
      return this.flagNext;
   }

   public final boolean check_17() {
      return this.flagMain;
   }

   public final int getIntExtra() {
      return this.count;
   }

   @NotNull
   public final BlockPos getBlockPos() {
      return this.blockPos;
   }

   public final boolean checkMain() {
      return this.flagSub;
   }

   public final boolean check_18() {
      return this.flagExtra;
   }

   public final boolean check_11() {
      return this.flagCore;
   }

   @Nullable
   public final BlockPos getBlockPosMain() {
      return this.blockPosAlt;
   }

   public final int getIntSub() {
      return this.countAlt;
   }

   public final boolean checkEx() {
      return this.flagAux;
   }

   public final boolean check_22() {
      return this.flag_8;
   }

   public final double getDouble() {
      return this.value;
   }

   public final boolean checkSub() {
      return this.flag_9;
   }

   public final boolean checkAlt() {
      return this.flag_10;
   }

   public final boolean check_20() {
      return this.flag_11;
   }

   public final int getIntMain() {
      return this.countNext;
   }

   @NotNull
   public final Rotation getAlt() {
      return this.refAlt;
   }

   @NotNull
   public final MovementSimulationState compute(
      @NotNull Vec3d vec3d,
      @NotNull Rotation arg,
      @NotNull Vec3d vec3d2,
      @NotNull Box box,
      boolean bl,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      int i,
      @NotNull BlockPos blockPos,
      boolean bl5,
      boolean bl6,
      boolean bl7,
      @Nullable BlockPos blockPos2,
      int j,
      boolean bl8,
      boolean bl9,
      double d,
      boolean bl10,
      boolean bl11,
      boolean bl12,
      int k,
      @NotNull Rotation arg2
   ) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(vec3d2, "");
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return new MovementSimulationState(
         vec3d, arg, vec3d2, box, bl, bl2, bl3, bl4, i, blockPos, bl5, bl6, bl7, blockPos2, j, bl8, bl9, d, bl10, bl11, bl12, k, arg2
      );
   }

   public static MovementSimulationState compute(
      MovementSimulationState arg,
      Vec3d vec3d,
      Rotation arg2,
      Vec3d vec3d2,
      Box box,
      boolean bl,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      int i,
      BlockPos blockPos,
      boolean bl5,
      boolean bl6,
      boolean bl7,
      BlockPos blockPos2,
      int j,
      boolean bl8,
      boolean bl9,
      double d,
      boolean bl10,
      boolean bl11,
      boolean bl12,
      int k,
      Rotation arg3,
      int l,
      Object object
   ) {
      if ((l & 1) != 0) {
         vec3d = arg.vec3d;
      }

      if ((l & 2) != 0) {
         arg2 = arg.ref;
      }

      if ((l & 4) != 0) {
         vec3d2 = arg.vec3dAlt;
      }

      if ((l & 8) != 0) {
         box = arg.box;
      }

      if ((l & 16) != 0) {
         bl = arg.flag;
      }

      if ((l & 32) != 0) {
         bl2 = arg.flagAlt;
      }

      if ((l & 64) != 0) {
         bl3 = arg.flagNext;
      }

      if ((l & 128) != 0) {
         bl4 = arg.flagMain;
      }

      if ((l & 256) != 0) {
         i = arg.count;
      }

      if ((l & 512) != 0) {
         blockPos = arg.blockPos;
      }

      if ((l & 1024) != 0) {
         bl5 = arg.flagSub;
      }

      if ((l & 2048) != 0) {
         bl6 = arg.flagExtra;
      }

      if ((l & 4096) != 0) {
         bl7 = arg.flagCore;
      }

      if ((l & 8192) != 0) {
         blockPos2 = arg.blockPosAlt;
      }

      if ((l & 16384) != 0) {
         j = arg.countAlt;
      }

      if ((l & 32768) != 0) {
         bl8 = arg.flagAux;
      }

      if ((l & 65536) != 0) {
         bl9 = arg.flag_8;
      }

      if ((l & 131072) != 0) {
         d = arg.value;
      }

      if ((l & 262144) != 0) {
         bl10 = arg.flag_9;
      }

      if ((l & 524288) != 0) {
         bl11 = arg.flag_10;
      }

      if ((l & 1048576) != 0) {
         bl12 = arg.flag_11;
      }

      if ((l & 2097152) != 0) {
         k = arg.countNext;
      }

      if ((l & 4194304) != 0) {
         arg3 = arg.refAlt;
      }

      return arg.compute(vec3d, arg2, vec3d2, box, bl, bl2, bl3, bl4, i, blockPos, bl5, bl6, bl7, blockPos2, j, bl8, bl9, d, bl10, bl11, bl12, k, arg3);
   }

   @NotNull
   @Override
   public String toString() {
      return "MovementSimulationState(position="
         + this.vec3d
         + ", rotation="
         + this.ref
         + ", velocity="
         + this.vec3dAlt
         + ", boundingBox="
         + this.box
         + ", onGround="
         + this.flag
         + ", isJumping="
         + this.flagAlt
         + ", isSprinting="
         + this.flagNext
         + ", isSneaking="
         + this.flagMain
         + ", jumpingCooldown="
         + this.count
         + ", velocityAffectingPos="
         + this.blockPos
         + ", horizontalCollision="
         + this.flagSub
         + ", collidedSoftly="
         + this.flagExtra
         + ", verticalCollision="
         + this.flagCore
         + ", supportingBlockPos="
         + this.blockPosAlt
         + ", doubleTapSprintTicks="
         + this.countAlt
         + ", hadForwardMovement="
         + this.flagAux
         + ", touchingWater="
         + this.flag_8
         + ", waterHeight="
         + this.value
         + ", eyeInWater="
         + this.flag_9
         + ", submergedInWater="
         + this.flag_10
         + ", swimming="
         + this.flag_11
         + ", air="
         + this.countNext
         + ", turn="
         + this.refAlt
         + ")";
   }

   @Override
   public int hashCode() {
      int num = this.vec3d.hashCode();
      num = num * 31 + this.ref.hashCode();
      num = num * 31 + this.vec3dAlt.hashCode();
      num = num * 31 + this.box.hashCode();
      num = num * 31 + Boolean.hashCode(this.flag);
      num = num * 31 + Boolean.hashCode(this.flagAlt);
      num = num * 31 + Boolean.hashCode(this.flagNext);
      num = num * 31 + Boolean.hashCode(this.flagMain);
      num = num * 31 + Integer.hashCode(this.count);
      num = num * 31 + this.blockPos.hashCode();
      num = num * 31 + Boolean.hashCode(this.flagSub);
      num = num * 31 + Boolean.hashCode(this.flagExtra);
      num = num * 31 + Boolean.hashCode(this.flagCore);
      num = num * 31 + (this.blockPosAlt == null ? 0 : this.blockPosAlt.hashCode());
      num = num * 31 + Integer.hashCode(this.countAlt);
      num = num * 31 + Boolean.hashCode(this.flagAux);
      num = num * 31 + Boolean.hashCode(this.flag_8);
      num = num * 31 + Double.hashCode(this.value);
      num = num * 31 + Boolean.hashCode(this.flag_9);
      num = num * 31 + Boolean.hashCode(this.flag_10);
      num = num * 31 + Boolean.hashCode(this.flag_11);
      num = num * 31 + Integer.hashCode(this.countNext);
      return num * 31 + this.refAlt.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof MovementSimulationState movementSimulationState)) {
         return false;
      } else if (!Intrinsics.areEqual(this.vec3d, movementSimulationState.vec3d)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, movementSimulationState.ref)) {
         return false;
      } else if (!Intrinsics.areEqual(this.vec3dAlt, movementSimulationState.vec3dAlt)) {
         return false;
      } else if (!Intrinsics.areEqual(this.box, movementSimulationState.box)) {
         return false;
      } else if (this.flag != movementSimulationState.flag) {
         return false;
      } else if (this.flagAlt != movementSimulationState.flagAlt) {
         return false;
      } else if (this.flagNext != movementSimulationState.flagNext) {
         return false;
      } else if (this.flagMain != movementSimulationState.flagMain) {
         return false;
      } else if (this.count != movementSimulationState.count) {
         return false;
      } else if (!Intrinsics.areEqual(this.blockPos, movementSimulationState.blockPos)) {
         return false;
      } else if (this.flagSub != movementSimulationState.flagSub) {
         return false;
      } else if (this.flagExtra != movementSimulationState.flagExtra) {
         return false;
      } else if (this.flagCore != movementSimulationState.flagCore) {
         return false;
      } else if (!Intrinsics.areEqual(this.blockPosAlt, movementSimulationState.blockPosAlt)) {
         return false;
      } else if (this.countAlt != movementSimulationState.countAlt) {
         return false;
      } else if (this.flagAux != movementSimulationState.flagAux) {
         return false;
      } else if (this.flag_8 != movementSimulationState.flag_8) {
         return false;
      } else if (Double.compare(this.value, movementSimulationState.value) != 0) {
         return false;
      } else if (this.flag_9 != movementSimulationState.flag_9) {
         return false;
      } else if (this.flag_10 != movementSimulationState.flag_10) {
         return false;
      } else if (this.flag_11 != movementSimulationState.flag_11) {
         return false;
      } else {
         return this.countNext != movementSimulationState.countNext ? false : Intrinsics.areEqual(this.refAlt, movementSimulationState.refAlt);
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final MovementSimulationState compute(@NotNull ClientPlayerEntity clientPlayerEntity, boolean bl) {
         Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
         Vec3d vec = clientPlayerEntity.getEntityPos();
         Intrinsics.checkNotNullExpressionValue(vec, "");
         Rotation rot = new Rotation(MovementUtils.REF.computeFloat(clientPlayerEntity), MovementUtils.REF.computeFloatAlt(clientPlayerEntity));
         Vec3d vec2 = clientPlayerEntity.getVelocity();
         Intrinsics.checkNotNullExpressionValue(vec2, "");
         Box box2 = clientPlayerEntity.getBoundingBox();
         Intrinsics.checkNotNullExpressionValue(box2, "");
         boolean flag2 = clientPlayerEntity.isOnGround();
         boolean flag3 = clientPlayerEntity.isSprinting();
         boolean flag4 = clientPlayerEntity.isSneaking();
         int num = ((PlayerEntityAccessor)clientPlayerEntity).kuroJumpTriggerTime();
         BlockPos blockPos3 = ((Entity)clientPlayerEntity).getVelocityAffectingPos();
         Intrinsics.checkNotNullExpressionValue(blockPos3, "");
         boolean flag5 = clientPlayerEntity.horizontalCollision;
         boolean flag6 = clientPlayerEntity.collidedSoftly;
         boolean flag7 = clientPlayerEntity.verticalCollision;
         BlockPos blockPos4 = (BlockPos)clientPlayerEntity.supportingBlockPos.orElse(null);
         int num2 = ((ClientPlayerEntityAccessor2)clientPlayerEntity).lambda$getTicksLeftToDoubleTapSprint();
         boolean flag8 = clientPlayerEntity.input.hasForwardMovement();
         boolean flag9 = clientPlayerEntity.isTouchingWater();
         double dVal = clientPlayerEntity.getFluidHeight(FluidTags.WATER);
         boolean flag10 = clientPlayerEntity.isSubmergedIn(FluidTags.WATER);
         boolean flag11 = clientPlayerEntity.isSubmergedInWater();
         boolean flag12 = ((PlayerEntity)clientPlayerEntity).isSwimming();
         int num3 = ((Entity)clientPlayerEntity).getAir();
         RotationManager rotationManager = RotationManager.REF;
         int num4 = num3;
         boolean flag13 = flag12;
         boolean flag14 = flag11;
         boolean flag15 = flag10;
         double dVal2 = dVal;
         boolean flag16 = flag9;
         boolean flag17 = flag8;
         int num5 = num2;
         BlockPos blockPos5 = blockPos4;
         boolean flag18 = flag7;
         boolean flag19 = flag6;
         boolean flag20 = flag5;
         BlockPos blockPos6 = blockPos3;
         int num6 = num;
         boolean flag21 = flag4;
         boolean flag22 = flag3;
         boolean flag23 = bl;
         boolean flag24 = flag2;
         Box box3 = box2;
         Vec3d vec3 = vec2;
         Rotation rot2 = rot;
         Vec3d vec4 = vec;
         boolean flag25 = false;
         Rotation rot3 = new Rotation(
            Rotation.REF.computeDouble(RotationManager.getSub().getDoubleNext() - RotationManager.get().getDoubleNext()),
            RotationManager.getSub().getDouble() - RotationManager.get().getDouble()
         );
         Rotation rot4 = rot3;
         int num7 = num4;
         boolean flag26 = flag13;
         boolean flag27 = flag14;
         boolean flag28 = flag15;
         double dVal3 = dVal2;
         boolean flag29 = flag16;
         boolean flag30 = flag17;
         int num8 = num5;
         BlockPos blockPos7 = blockPos5;
         boolean flag31 = flag18;
         boolean flag32 = flag19;
         boolean flag33 = flag20;
         BlockPos blockPos8 = blockPos6;
         int num9 = num6;
         boolean flag34 = flag21;
         boolean flag35 = flag22;
         boolean flag36 = flag23;
         boolean flag37 = flag24;
         Box box4 = box3;
         Vec3d vec5 = vec3;
         Rotation rot5 = rot2;
         Vec3d vec6 = vec4;
         return new MovementSimulationState(
            vec6,
            rot5,
            vec5,
            box4,
            flag37,
            flag36,
            flag35,
            flag34,
            num9,
            blockPos8,
            flag33,
            flag32,
            flag31,
            blockPos7,
            num8,
            flag30,
            flag29,
            dVal3,
            flag28,
            flag27,
            flag26,
            num7,
            rot4
         );
      }

      public static MovementSimulationState compute(
         MovementSimulationState.Companion arg, ClientPlayerEntity clientPlayerEntity, boolean bl, int i, Object object
      ) {
         if ((i & 2) != 0) {
            bl = false;
         }

         return arg.compute(clientPlayerEntity, bl);
      }

      @NotNull
      public final MovementSimulationState compute(
         @NotNull PlayerPhysicsProfile arg, @NotNull Vec3d vec3d, @NotNull Rotation arg2, @NotNull Vec3d vec3d2, boolean bl, boolean bl2, boolean bl3
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(vec3d, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(vec3d2, "");
         double box3 = arg.getDoubleCore() * 0.5;
         return new MovementSimulationState(
            vec3d,
            arg2,
            vec3d2,
            new Box(vec3d.x - box3, vec3d.y, vec3d.z - box3, vec3d.x + box3, vec3d.y + arg.getDouble_21(), vec3d.z + box3),
            bl,
            false,
            bl2,
            bl3,
            0,
            CoreComponent2.computeBlockPos(CoreComponent2.computeVec3dAlt(vec3d, CoreComponent2.computeVec3dAlt(CoreComponent2.getVec3d(), 0.500001F))),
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
            null,
            8380416,
            null
         );
      }

      public static MovementSimulationState compute(
         MovementSimulationState.Companion arg,
         PlayerPhysicsProfile arg2,
         Vec3d vec3d,
         Rotation arg3,
         Vec3d vec3d2,
         boolean bl,
         boolean bl2,
         boolean bl3,
         int i,
         Object object
      ) {
         if ((i & 8) != 0) {
            Vec3d vec = Vec3d.ZERO;
            Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
            vec3d2 = vec;
         }

         if ((i & 16) != 0) {
            bl = true;
         }

         if ((i & 32) != 0) {
            bl2 = false;
         }

         if ((i & 64) != 0) {
            bl3 = false;
         }

         return arg.compute(arg2, vec3d, arg3, vec3d2, bl, bl2, bl3);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
