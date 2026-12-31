package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class AntiWebModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Blocks", "How many webs to clear per trap", 4.0, 1.0, 12.0, 1.0);
   public final WorldComponent10 refAlt = new WorldComponent10("Range", "How far to reach for webs", 3.0, 1.0, 5.0, 0.1);
   public int count = 0;
   public long longVal = 0L;

   public AntiWebModule() {
      super("Anti Web", "Breaks the cobweb you are stuck in", RegistryMode.REF);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void update() {
      this.count = 0;
      this.longVal = 0L;
   }

   @Override
   public void updateAlt() {
      InputComponent11.updateCore();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (this.longVal != 0L) {
            if (System.currentTimeMillis() - this.longVal > 250L) {
               InputComponent11.updateCore();
               this.longVal = 0L;
               this.count = 0;
            }
         } else {
            BlockPos blockPos = this.getBlockPos();
            if (blockPos == null) {
               if (this.count > 0) {
                  this.longVal = System.currentTimeMillis();
               }
            } else if (this.count >= this.ref.getDoubleMain().intValue()) {
               this.longVal = System.currentTimeMillis();
            } else {
               Vec3d vec = Vec3d.ofCenter(blockPos);
               float[] fValArr = this.compute(vec);
               InputComponent11.apply(fValArr[0], fValArr[1], 120.0F);
               if (this.mc.interactionManager != null) {
                  this.mc.interactionManager.attackBlock(blockPos, Direction.UP);
               }

               this.count++;
            }
         }
      }
   }

   public BlockPos getBlockPos() {
      BlockPos blockPos = this.mc.player.getBlockPos();
      double dVal = this.refAlt.getDoubleMain() * this.refAlt.getDoubleMain();
      BlockPos blockPos2 = null;
      double dVal2 = Double.MAX_VALUE;

      for (int num = -3; num <= 3; num++) {
         for (int num2 = -1; num2 <= 2; num2++) {
            for (int num3 = -3; num3 <= 3; num3++) {
               BlockPos blockPos3 = blockPos.add(num, num2, num3);
               if (this.mc.world.getBlockState(blockPos3).isOf(Blocks.COBWEB)) {
                  double dVal3 = this.mc.player.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(blockPos3));
                  if (dVal3 <= dVal && dVal3 < dVal2) {
                     dVal2 = dVal3;
                     blockPos2 = blockPos3;
                  }
               }
            }
         }
      }

      return blockPos2;
   }

   public float[] compute(Vec3d vec3d) {
      Vec3d vec = this.mc.player.getEyePos();
      double dVal = vec3d.x - vec.x;
      double dVal2 = vec3d.y - vec.y;
      double dVal3 = vec3d.z - vec.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = (float)(Math.toDegrees(Math.atan2(dVal3, dVal)) - 90.0);
      float fVal2 = (float)(-Math.toDegrees(Math.atan2(dVal2, dVal4)));
      return new float[]{fVal, fVal2};
   }
}
