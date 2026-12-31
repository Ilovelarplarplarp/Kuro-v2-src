package kuro.neo.pathing.physics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WaterPhysics {
   public final float amount;
   @NotNull
   public final Vec3d vec3d;
   @Nullable
   public final BubbleColumn ref;

   public WaterPhysics(float f, @NotNull Vec3d vec3d, @Nullable BubbleColumn arg) {
      super();
      Intrinsics.checkNotNullParameter(vec3d, "");
      this.amount = f;
      this.vec3d = vec3d;
      this.ref = arg;
   }

   public WaterPhysics(float f, Vec3d vec3d, BubbleColumn arg, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(f, vec3d, ((i & 4) != 0 ? null : arg));
   }

   public final float getFloat() {
      return this.amount;
   }

   @NotNull
   public final Vec3d getVec3d() {
      return this.vec3d;
   }

   @Nullable
   public final BubbleColumn get() {
      return this.ref;
   }

   public final float getFloatAlt() {
      return this.amount;
   }

   @NotNull
   public final Vec3d getVec3dAlt() {
      return this.vec3d;
   }

   @Nullable
   public final BubbleColumn getAlt() {
      return this.ref;
   }

   @NotNull
   public final WaterPhysics compute(float f, @NotNull Vec3d vec3d, @Nullable BubbleColumn arg) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      return new WaterPhysics(f, vec3d, arg);
   }

   public static WaterPhysics compute(WaterPhysics arg, float f, Vec3d vec3d, BubbleColumn arg2, int i, Object object) {
      if ((i & 1) != 0) {
         f = arg.amount;
      }

      if ((i & 2) != 0) {
         vec3d = arg.vec3d;
      }

      if ((i & 4) != 0) {
         arg2 = arg.ref;
      }

      return arg.compute(f, vec3d, arg2);
   }

   @NotNull
   @Override
   public String toString() {
      return "WaterPhysics(height=" + this.amount + ", flow=" + this.vec3d + ", bubbles=" + this.ref + ")";
   }

   @Override
   public int hashCode() {
      int num = Float.hashCode(this.amount);
      num = num * 31 + this.vec3d.hashCode();
      return num * 31 + (this.ref == null ? 0 : this.ref.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof WaterPhysics waterPhysics)) {
         return false;
      } else if (Float.compare(this.amount, waterPhysics.amount) != 0) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.vec3d, waterPhysics.vec3d) ? false : this.ref == waterPhysics.ref;
      }
   }
}
