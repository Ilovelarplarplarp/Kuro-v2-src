package kuro.neo.pathing.physics;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlockUse {
   @NotNull
   public final BlockPos blockPos;
   @NotNull
   public final Direction direction;
   @NotNull
   public final Vec3d vec3d;
   public final boolean flag;

   public BlockUse(@NotNull BlockPos blockPos, @NotNull Direction direction, @NotNull Vec3d vec3d, boolean bl) {
      super();
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(direction, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      this.blockPos = blockPos;
      this.direction = direction;
      this.vec3d = vec3d;
      this.flag = bl;
   }

   @NotNull
   public final BlockPos getBlockPos() {
      return this.blockPos;
   }

   @NotNull
   public final Direction getDirectionAlt() {
      return this.direction;
   }

   @NotNull
   public final Vec3d getVec3d() {
      return this.vec3d;
   }

   public final boolean checkAlt() {
      return this.flag;
   }

   @NotNull
   public final BlockPos getBlockPosAlt() {
      return this.blockPos;
   }

   @NotNull
   public final Direction getDirection() {
      return this.direction;
   }

   @NotNull
   public final Vec3d getVec3dAlt() {
      return this.vec3d;
   }

   public final boolean check() {
      return this.flag;
   }

   @NotNull
   public final BlockUse compute(@NotNull BlockPos blockPos, @NotNull Direction direction, @NotNull Vec3d vec3d, boolean bl) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(direction, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      return new BlockUse(blockPos, direction, vec3d, bl);
   }

   public static BlockUse compute(BlockUse arg, BlockPos blockPos, Direction direction, Vec3d vec3d, boolean bl, int i, Object object) {
      if ((i & 1) != 0) {
         blockPos = arg.blockPos;
      }

      if ((i & 2) != 0) {
         direction = arg.direction;
      }

      if ((i & 4) != 0) {
         vec3d = arg.vec3d;
      }

      if ((i & 8) != 0) {
         bl = arg.flag;
      }

      return arg.compute(blockPos, direction, vec3d, bl);
   }

   @NotNull
   @Override
   public String toString() {
      return "BlockUse(pos=" + this.blockPos + ", side=" + this.direction + ", hit=" + this.vec3d + ", open=" + this.flag + ")";
   }

   @Override
   public int hashCode() {
      int num = this.blockPos.hashCode();
      num = num * 31 + this.direction.hashCode();
      num = num * 31 + this.vec3d.hashCode();
      return num * 31 + Boolean.hashCode(this.flag);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof BlockUse blockUse)) {
         return false;
      } else if (!Intrinsics.areEqual(this.blockPos, blockUse.blockPos)) {
         return false;
      } else if (this.direction != blockUse.direction) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.vec3d, blockUse.vec3d) ? false : this.flag == blockUse.flag;
      }
   }
}
