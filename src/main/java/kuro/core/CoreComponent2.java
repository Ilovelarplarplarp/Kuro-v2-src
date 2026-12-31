package kuro.core;

import java.awt.Color;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import org.jetbrains.annotations.NotNull;

public final class CoreComponent2 {
   @NotNull
   public static final Vec3d VEC3D = new Vec3d(0.0, -1.0, 0.0);

   @NotNull
   public static final Vec3d getVec3d() {
      return VEC3D;
   }

   @NotNull
   public static final BlockPos computeBlockPos(@NotNull Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      BlockPos blockPos = BlockPos.ofFloored(vec3d.x, vec3d.y, vec3d.z);
      Intrinsics.checkNotNullExpressionValue(blockPos, "");
      return blockPos;
   }

   @NotNull
   public static final Vec3d computeVec3dAlt(@NotNull Vec3d vec3d, @NotNull Vec3d vec3d2) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(vec3d2, "");
      Vec3d vec = vec3d.add(vec3d2);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }

   @NotNull
   public static final Vec3d computeVec3dAlt(@NotNull Vec3d vec3d, @NotNull Vec3i vec3i) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(vec3i, "");
      return new Vec3d(vec3d.x + vec3i.getX(), vec3d.y + vec3i.getY(), vec3d.z + vec3i.getZ());
   }

   @NotNull
   public static final Vec3d computeVec3d(@NotNull Vec3d vec3d, double d) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Vec3d vec = vec3d.add(d, d, d);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }

   @NotNull
   public static final Vec3d computeVec3dAlt(@NotNull Vec3d vec3d, float f) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Vec3d vec = vec3d.add(f, f, f);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }

   @NotNull
   public static final Vec3d computeVec3dAlt(@NotNull Vec3d vec3d, int i) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Vec3d vec = vec3d.add(i, i, i);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }

   @NotNull
   public static final Vec3d computeVec3d(@NotNull Vec3d vec3d, @NotNull Vec3d vec3d2) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(vec3d2, "");
      Vec3d vec = vec3d.multiply(vec3d2.x, vec3d2.y, vec3d2.z);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }

   @NotNull
   public static final Vec3d computeVec3d(@NotNull Vec3d vec3d, @NotNull Vec3i vec3i) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(vec3i, "");
      return new Vec3d(vec3d.x * vec3i.getX(), vec3d.y * vec3i.getY(), vec3d.z * vec3i.getZ());
   }

   @NotNull
   public static final Vec3d computeVec3dAlt(@NotNull Vec3d vec3d, double d) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Vec3d vec = vec3d.multiply(d);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }

   @NotNull
   public static final Vec3d computeVec3d(@NotNull Vec3d vec3d, float f) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Vec3d vec = vec3d.multiply(f);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }

   @NotNull
   public static final Vec3d computeVec3d(@NotNull Vec3d vec3d, int i) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Vec3d vec = vec3d.multiply(i);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }

   public static final double computeDouble(double d, double e, double f) {
      return e + (f - e) * d;
   }

   @NotNull
   public static final Color computeColor(double d, @NotNull Color color, @NotNull Color color2) {
      Intrinsics.checkNotNullParameter(color, "");
      Intrinsics.checkNotNullParameter(color2, "");
      double dVal = RangesKt.coerceIn(d, 0.0, 1.0);
      return new Color(
         (int)computeDouble(dVal, color.getRed(), color2.getRed()),
         (int)computeDouble(dVal, color.getGreen(), color2.getGreen()),
         (int)computeDouble(dVal, color.getBlue(), color2.getBlue()),
         (int)computeDouble(dVal, color.getAlpha(), color2.getAlpha())
      );
   }

   @NotNull
   public static final Color computeColor(@NotNull Color color, double d) {
      Intrinsics.checkNotNullParameter(color, "");
      return computeColor(color, (int)(d * 255.0));
   }

   @NotNull
   public static final Color computeColor(@NotNull Color color, int i) {
      Intrinsics.checkNotNullParameter(color, "");
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), RangesKt.coerceIn(i, 0, 255));
   }
}
