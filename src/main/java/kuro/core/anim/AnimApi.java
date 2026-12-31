package kuro.core.anim;

import net.minecraft.util.math.Vec3d;

public interface AnimApi {
   Vec3d getVec3d();

   void apply(Vec3d vec3d);

   default void apply(double d, double e, double f) {
      this.apply(new Vec3d(d, e, f));
   }
}
