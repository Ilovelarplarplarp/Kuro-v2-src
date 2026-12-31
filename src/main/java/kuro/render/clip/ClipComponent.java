package kuro.render.clip;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.projectile.AbstractWindChargeEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class ClipComponent {
   public static final MinecraftClient aAV = MinecraftClient.getInstance();
   public static final float aAW = 1.0F;
   public static final float aAX = 1.0F;
   public static final double aAY = 1.0;
   public Vec3d vec3d;
   public Vec3d vec3dAlt;
   public final Entity aAZ;
   public final Entity aBa;
   public boolean aAT;
   public boolean flag;

   public ClipComponent(Vec3d vec3d, Vec3d vec3d2) {
      this(vec3d, vec3d2, aAV.player);
   }

   public ClipComponent(Vec3d vec3d, Vec3d vec3d2, Entity entity) {
      this.vec3d = vec3d;
      this.vec3dAlt = vec3d2;
      this.aAZ = entity;
      this.aBa = this.computeEntity(entity);
      this.aAT = this.aBa == null;
      this.flag = false;
   }

   public void update() {
      if (!this.flag && aAV.world != null) {
         boolean flag2 = !aAV.world.getFluidState(BlockPos.ofFloored(this.vec3d)).isEmpty();
         Vec3d vec = this.vec3d.add(this.vec3dAlt);
         this.apply(vec);
         BlockHitResult blockHitResult = aAV.world
            .raycast(new RaycastContext(this.vec3d, vec, ShapeType.COLLIDER, FluidHandling.NONE, (Entity)(this.aAZ != null ? this.aAZ : aAV.player)));
         EntityHitResult entityHitResult = this.computeEntityHitResult(vec);
         if (entityHitResult == null || blockHitResult.getType() != Type.MISS && !(this.vec3d.squaredDistanceTo(entityHitResult.getPos()) <= this.vec3d.squaredDistanceTo(blockHitResult.getPos()))) {
            if (blockHitResult.getType() != Type.MISS) {
               this.vec3d = blockHitResult.getPos();
               this.flag = true;
            } else {
               this.vec3d = vec;
               this.vec3dAlt = this.vec3dAlt.multiply(flag2 ? 1.0 : 1.0);
            }
         } else {
            this.vec3d = entityHitResult.getPos();
            this.flag = true;
         }
      }
   }

   public void apply(int i) {
      for (int num = 0; num < i && !this.flag; num++) {
         this.update();
      }
   }

   public BlockHitResult computeBlockHitResult(int i) {
      for (int num = 0; num < i && !this.flag; num++) {
         Vec3d vec = this.vec3d;
         this.update();
         if (this.flag) {
            return aAV.world.raycast(new RaycastContext(vec, this.vec3d, ShapeType.COLLIDER, FluidHandling.NONE, aAV.player));
         }
      }

      return null;
   }

   public Vec3d getVec3d() {
      return this.vec3d;
   }

   public Vec3d getVec3dAlt() {
      return this.vec3dAlt;
   }

   public boolean check() {
      return this.flag;
   }

   public EntityHitResult computeEntityHitResult(Vec3d vec3d) {
      Box box = new Box(this.vec3d, vec3d).expand(1.0);
      return ProjectileUtil.raycast(
         (Entity)(this.aAZ != null ? this.aAZ : aAV.player), this.vec3d, vec3d, box, this::matches, this.vec3d.squaredDistanceTo(vec3d)
      );
   }

   public boolean matches(Entity entity) {
      if (!entity.canBeHitByProjectile() || entity.noClip) {
         return false;
      } else {
         return !(entity instanceof AbstractWindChargeEntity) && !(entity instanceof EndCrystalEntity)
            ? this.aBa == null || this.aAT || !this.aBa.isConnectedThroughVehicle(entity)
            : false;
      }
   }

   public Entity computeEntity(Entity entity) {
      return entity instanceof ProjectileEntity projectileEntity ? projectileEntity.getOwner() : entity;
   }

   public void apply(Vec3d vec3d) {
      if (!this.aAT && this.aBa != null) {
         Box box = new Box(this.vec3d, vec3d).expand(1.0);
         this.aAT = this.aBa.getRootVehicle().streamSelfAndPassengers().noneMatch(entity -> box.intersects(entity.getBoundingBox()));
      }
   }
}
