package kuro.core.anim;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public class AnimComponent6 extends AnimComponent5 implements AnimApi {
   public Vec3d vec3d;
   public boolean flag = true;

   public AnimComponent6(double d, double e, double f) {
      this(new Vec3d(d, e, f));
   }

   public AnimComponent6(Vec3d vec3d) {
      super(getFloat_11(), getFloat_10());
      this.vec3d = vec3d;
      this.apply(this.compute(vec3d));
   }

   public static float getFloat_11() {
      return AnimComponent.REF.getFloatMain();
   }

   public static float getFloat_10() {
      return AnimComponent.REF.getFloatExtra();
   }

   public AnimComponent3 compute(Vec3d vec3d) {
      ClientPlayerEntity player2 = MC.player;
      return player2 == null
         ? new AnimComponent3(this.getFloatMain(), this.getFloatAlt())
         : AnimComponent7.compute(player2.getEyePos(), vec3d, this.getFloatExt(), this.flag);
   }

   public void updateAlt() {
      this.apply(this.compute(this.vec3d));
   }

   public boolean checkExt() {
      return this.flag;
   }

   public void applyAlt(boolean bl) {
      this.flag = bl;
   }

   @Override
   public Vec3d getVec3d() {
      return this.vec3d;
   }

   @Override
   public void apply(Vec3d vec3d) {
      this.vec3d = vec3d;
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, boolean bl) {
      if (clientPlayerEntity != null && !bl) {
         this.updateAlt();
      }

      super.applyAlt(clientPlayerEntity, bl);
   }
}
