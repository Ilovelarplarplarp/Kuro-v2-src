package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class GhostPlaceModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Range", "Maximum distance to place", 4.0, 1.0, 6.0, 0.1);
   public final WorldComponent10 refAlt = new WorldComponent10("Delay", "Milliseconds between placements", 120.0, 0.0, 1000.0, 10.0);
   public long longVal = 0L;

   public GhostPlaceModule() {
      super("Ghost Place", "Places a block at a nearby player's feet", RegistryMode.REF);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void update() {
      this.longVal = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (!GuiComponent18.matches(this.mc)) {
            if (this.mc.player.getMainHandStack().getItem() instanceof BlockItem) {
               long longVal2 = System.currentTimeMillis();
               if (longVal2 >= this.longVal) {
                  double dVal = this.ref.getDoubleMain() * this.ref.getDoubleMain();
                  PlayerEntity player2 = null;
                  double dVal2 = Double.MAX_VALUE;

                  for (PlayerEntity player3 : this.mc.world.getPlayers()) {
                     if (player3 != this.mc.player && player3.isAlive()) {
                        double dVal3 = player3.squaredDistanceTo(this.mc.player);
                        if (dVal3 <= dVal && dVal3 < dVal2) {
                           dVal2 = dVal3;
                           player2 = player3;
                        }
                     }
                  }

                  if (player2 != null) {
                     BlockPos blockPos = player2.getBlockPos();
                     if (this.mc.world.getBlockState(blockPos).isReplaceable()) {
                        Vec3d vec = Vec3d.ofCenter(blockPos);
                        BlockHitResult blockHitResult = new BlockHitResult(vec, Direction.UP, blockPos, false);
                        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, blockHitResult);
                        this.longVal = longVal2 + this.refAlt.getLong();
                     }
                  }
               }
            }
         }
      }
   }
}
