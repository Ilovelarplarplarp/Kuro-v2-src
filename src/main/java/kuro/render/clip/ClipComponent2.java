package kuro.render.clip;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class ClipComponent2 {
   public static final MinecraftClient aAN = MinecraftClient.getInstance();
   public double value = 0.03;
   public float aAO = 0.99F;
   public float aAP = 0.8F;
   public static final double aAQ = 1.0;
   public Vec3d vec3d;
   public Vec3d vec3dAlt;
   public final Entity aAR;
   public final Entity aAS;
   public boolean aAT;
   public HitResult aAU;

   public ClipComponent2(Vec3d vec3d, Vec3d vec3d2) {
      this(vec3d, vec3d2, aAN.player);
   }

   public ClipComponent2(Vec3d vec3d, Vec3d vec3d2, Entity entity) {
      this.vec3d = vec3d;
      this.vec3dAlt = vec3d2;
      this.aAR = entity;
      this.aAS = this.computeEntity(entity);
      this.aAT = this.aAS == null;
   }

   public ClipComponent2 compute(double d, float f, float g) {
      this.value = d;
      this.aAO = f;
      this.aAP = g;
      return this;
   }

   public void update() {
      if (!this.check() && aAN.world != null) {
         boolean flag = aAN.world.getFluidState(BlockPos.ofFloored(this.vec3d)).isIn(FluidTags.WATER);
         this.vec3dAlt = this.vec3dAlt.subtract(0.0, this.value, 0.0);
         this.vec3dAlt = this.vec3dAlt.multiply(flag ? this.aAP : this.aAO);
         Vec3d vec = this.vec3d.add(this.vec3dAlt);
         this.apply(vec);
         BlockHitResult blockHitResult = aAN.world
            .raycast(new RaycastContext(this.vec3d, vec, ShapeType.COLLIDER, FluidHandling.NONE, (Entity)(this.aAR != null ? this.aAR : aAN.player)));
         EntityHitResult entityHitResult = this.computeEntityHitResult(vec);
         if (entityHitResult == null || blockHitResult.getType() != Type.MISS && !(this.vec3d.squaredDistanceTo(entityHitResult.getPos()) <= this.vec3d.squaredDistanceTo(blockHitResult.getPos()))) {
            if (blockHitResult.getType() != Type.MISS) {
               this.vec3d = blockHitResult.getPos();
               this.aAU = blockHitResult;
            } else {
               this.vec3d = vec;
            }
         } else {
            this.vec3d = entityHitResult.getPos();
            this.aAU = entityHitResult;
         }
      }
   }

   public void apply(int i) {
      for (int num = 0; num < i && !this.check(); num++) {
         this.update();
      }
   }

   public BlockHitResult computeBlockHitResult(int i) {
      for (int num = 0; num < i && !this.check(); num++) {
         Vec3d vec = this.vec3d;
         this.update();
         if (this.check()) {
            return aAN.world.raycast(new RaycastContext(vec, this.vec3d, ShapeType.COLLIDER, FluidHandling.NONE, aAN.player));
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
      return this.aAU != null;
   }

   public HitResult getHitResult() {
      return this.aAU;
   }

   public EntityHitResult computeEntityHitResult(Vec3d vec3d) {
      Box box = new Box(this.vec3d, vec3d).expand(1.0);
      return ProjectileUtil.raycast(
         (Entity)(this.aAR != null ? this.aAR : aAN.player), this.vec3d, vec3d, box, this::matches, this.vec3d.squaredDistanceTo(vec3d)
      );
   }

   public boolean matches(Entity entity) {
      return !entity.canBeHitByProjectile() ? false : this.aAS == null || this.aAT || !this.aAS.isConnectedThroughVehicle(entity);
   }

   public Entity computeEntity(Entity entity) {
      return entity instanceof ProjectileEntity projectileEntity ? projectileEntity.getOwner() : entity;
   }

   public void apply(Vec3d vec3d) {
      if (!this.aAT && this.aAS != null) {
         Box box = new Box(this.vec3d, vec3d).expand(1.0);
         this.aAT = this.aAS.getRootVehicle().streamSelfAndPassengers().noneMatch(entity -> box.intersects(entity.getBoundingBox()));
      }
   }
}
