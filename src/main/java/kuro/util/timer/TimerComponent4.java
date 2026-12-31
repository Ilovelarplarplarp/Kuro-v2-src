package kuro.util.timer;

import kuro.util.rotation.RotationComponent6;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class TimerComponent4 {
   public Vec3d BG;
   public Entity entity;
   public BlockPos BH;
   public TimerComponent3 BI;
   public float BJ = (float)(1.0 + Math.random()) * 0.75F;

   public Entity getEntity() {
      return this.entity;
   }

   public BlockPos getBlockPos() {
      return this.BH;
   }

   public TimerComponent3 get() {
      return this.BI;
   }

   public float getFloat() {
      return this.BJ;
   }

   public TimerComponent4 compute(float f) {
      this.BJ = f;
      return this;
   }

   public TimerComponent4(Vec3d vec3d) {
      this.BG = vec3d;
   }

   public TimerComponent4(Entity entity) {
      this.entity = entity;
   }

   public TimerComponent4(BlockPos blockPos) {
      this.BH = blockPos;
   }

   public TimerComponent4(TimerComponent3 arg) {
      this.BI = arg;
   }

   public TimerComponent3 getAlt() {
      if (this.BH != null) {
         return RotationComponent6.compute(this.BH);
      } else if (this.BG != null) {
         return RotationComponent6.compute(this.BG);
      } else {
         return this.entity != null ? RotationComponent6.compute(this.entity.getEntityPos().add(0.0, this.BJ, 0.0)) : this.BI;
      }
   }

   @Override
   public String toString() {
      return "Vec3: " + this.BG + ", Ent: " + (this.entity != null ? this.entity.getId() : "null") + ", Pos: " + this.BH + ", Angle: " + this.BI;
   }
}
