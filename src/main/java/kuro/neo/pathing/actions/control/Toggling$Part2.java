package kuro.neo.pathing.actions.control;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class Toggling$Part2<T> implements Comparator<T> {
   public final Toggling ref;
   public final Vec3d vec3d;

   public Toggling$Part2(Toggling arg, Vec3d vec3d) {
      this.ref = arg;
      this.vec3d = vec3d;
   }

   @Override
   public final int compare(T object, T object2) {
      BlockPos blockPos = (BlockPos)object2;
      boolean flag = false;
      Comparable comparable = this.ref.computeDouble(this.vec3d, blockPos);
      blockPos = (BlockPos)object;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, this.ref.computeDouble(this.vec3d, blockPos));
   }
}
