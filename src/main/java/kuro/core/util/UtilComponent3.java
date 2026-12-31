package kuro.core.util;

import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.util.math.BlockPos;

public final class UtilComponent3 extends RegistryComponent4 {
   public boolean flag = false;

   public UtilComponent3() {
      super("Fast Bridge", "Sneaks while you are bridging so you cannot fall off", RegistryMode.REFNext);
   }

   @Override
   public void updateAlt() {
      this.updateNext();
   }

   public void updateNext() {
      if (this.flag) {
         this.mc.options.sneakKey.setPressed(false);
         this.flag = false;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36()) {
         ClientPlayerEntity player2 = this.mc.player;
         if (player2 != null && this.mc.world != null) {
            boolean flag2 = player2.getMainHandStack().getItem() instanceof BlockItem || player2.getOffHandStack().getItem() instanceof BlockItem;
            boolean flag3 = player2.getPitch() >= 70.0F;
            BlockPos blockPos = player2.getBlockPos().down();
            boolean flag4 = this.mc.world.getBlockState(blockPos).isReplaceable()
               && this.mc.world.getBlockState(blockPos.down()).isReplaceable()
               && this.mc.world.getBlockState(blockPos.down().down()).isReplaceable();
            if (flag2 && flag3 && flag4) {
               this.mc.options.sneakKey.setPressed(true);
               this.flag = true;
            } else {
               this.updateNext();
            }
         } else {
            this.updateNext();
         }
      }
   }
}
