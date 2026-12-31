package kuro.neo.pathing.physics;

import com.google.common.collect.UnmodifiableIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import org.jetbrains.annotations.NotNull;

public final class VanillaBlockCollisionResolver {
   @NotNull
   public static final VanillaBlockCollisionResolver REF = new VanillaBlockCollisionResolver();
   @NotNull
   public static final ThreadLocal<BlockCollisions> THREADLOCAL;

   @NotNull
   public final Vec3d computeVec3d(
      @NotNull Vec3d vec3d, @NotNull Box box, boolean bl, double d, @NotNull Function2<? super Box, ? super BlockCollisions, Unit> function2
   ) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(function2, "");
      if (vec3d.lengthSquared() == 0.0) {
         return vec3d;
      }

      BlockCollisions blockCollisions = THREADLOCAL.get();
      Box box2 = box.stretch(vec3d);
      Intrinsics.checkNotNullExpressionValue(box2, "");
      BlockCollisions blockCollisions2 = compute(blockCollisions, function2, box2);
      Vec3d vec = this.computeVec3d(vec3d, box, blockCollisions2);
      boolean flag = vec3d.x != vec.x;
      boolean flag2 = vec3d.y != vec.y;
      boolean flag3 = vec3d.z != vec.z;
      boolean flag4 = flag2 && vec3d.y < 0.0;
      if (!(d <= 0.0) && (flag4 || bl) && (flag || flag3)) {
         Box box3 = flag4 ? box.offset(0.0, vec.y, 0.0) : box;
         Intrinsics.checkNotNull(box3);
         Box box4 = box3;
         Box box5 = box4.stretch(vec3d.x, d, vec3d.z);
         Intrinsics.checkNotNullExpressionValue(box5, "");
         box3 = box5;
         if (!flag4) {
            box5 = box3.stretch(0.0, -1.0E-5F, 0.0);
            Intrinsics.checkNotNullExpressionValue(box5, "");
            box3 = box5;
         }

         BlockCollisions blockCollisions3 = compute(blockCollisions, function2, box3);
         float fVal = (float)vec.y;
         float[] fValArr = blockCollisions3.compute(box4.minY, (float)d, fVal);
         int num = 0;

         for (int num2 = fValArr.length; num < num2; num++) {
            float fVal2 = fValArr[num];
            Vec3d vec2 = this.computeVec3d(new Vec3d(vec3d.x, fVal2, vec3d.z), box4, blockCollisions3);
            if (vec2.horizontalLengthSquared() > vec.horizontalLengthSquared()) {
               double dVal = box.minY - box4.minY;
               Vec3d vec3 = vec2.subtract(0.0, dVal, 0.0);
               Intrinsics.checkNotNullExpressionValue(vec3, "");
               return vec3;
            }
         }

         return vec;
      } else {
         return vec;
      }
   }

   public final Vec3d computeVec3d(Vec3d vec3d, Box box, BlockCollisions arg) {
      if (arg.check()) {
         return vec3d;
      }

      Vec3d vec = Vec3d.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
      Vec3d vec2 = vec;
      UnmodifiableIterator unmodifiableIterator = Direction.getCollisionOrder(vec3d).iterator();
      Intrinsics.checkNotNullExpressionValue(unmodifiableIterator, "");
      UnmodifiableIterator unmodifiableIterator2 = unmodifiableIterator;

      while (unmodifiableIterator2.hasNext()) {
         Object obj = unmodifiableIterator2.next();
         Intrinsics.checkNotNullExpressionValue(obj, "");
         Axis axis = (Axis)obj;
         double dVal = vec3d.getComponentAlongAxis(axis);
         if (dVal != 0.0) {
            Box box2 = box.offset(vec2);
            Intrinsics.checkNotNullExpressionValue(box2, "");
            double dVal2 = arg.computeDouble(axis, box2, dVal);
            Vec3d vec3 = vec2.withAxis(axis, dVal2);
            Intrinsics.checkNotNullExpressionValue(vec3, "");
            vec2 = vec3;
         }
      }

      return vec2;
   }

   public static final BlockCollisions compute(BlockCollisions arg, Function2<? super Box, ? super BlockCollisions, Unit> function2, Box box) {
      BlockCollisions blockCollisions = arg;
      BlockCollisions blockCollisions2 = blockCollisions;
      boolean flag = false;
      blockCollisions2.update();
      Intrinsics.checkNotNull(blockCollisions2);
      function2.invoke(box, blockCollisions2);
      Intrinsics.checkNotNullExpressionValue(blockCollisions, "");
      return blockCollisions;
   }

   public static final BlockCollisions get() {
      return new BlockCollisions();
   }

   static {
      ThreadLocal threadLocal = ThreadLocal.withInitial(VanillaBlockCollisionResolver::get);
      Intrinsics.checkNotNullExpressionValue(threadLocal, "");
      THREADLOCAL = threadLocal;
   }
}
