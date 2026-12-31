package kuro.ui.bind;

import kuro.input.InputComponent7;
import kuro.input.InputComponent8;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent12;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class BindComponent4 {
   public static final MinecraftClient MI = MinecraftClient.getInstance();
   public final RegistryComponent4 MJ;
   public BlockPos BH;
   public boolean MK = true;
   public boolean ML = true;
   public float amount = 360.0F;
   public boolean flag = true;
   public Runnable MM;

   public BindComponent4(RegistryComponent4 arg) {
      this.MJ = arg;
   }

   public BindComponent4 compute(BlockPos blockPos) {
      this.BH = blockPos;
      return this;
   }

   public BindComponent4 compute(boolean bl) {
      this.MK = bl;
      return this;
   }

   public BindComponent4 computeAlt(boolean bl) {
      this.ML = bl;
      return this;
   }

   public BindComponent4 compute(float f) {
      this.amount = f;
      return this;
   }

   public BindComponent4 get() {
      this.flag = true;
      return this;
   }

   public BindComponent4 compute(Runnable runnable) {
      this.MM = runnable;
      return this;
   }

   public boolean check() {
      if (MI.player != null && MI.world != null && this.BH != null) {
         if (this.MK) {
            BlockState state = MI.world.getBlockState(this.BH);
            int num = InputComponent7.computeInt(state);
            if (num >= 0) {
               GuiComponent12.applyAlt(num);
            }
         }

         InputComponent7.computeExtra(this.MJ)
            .compute(Vec3d.ofCenter(this.BH))
            .compute(this.amount)
            .compute(this.flag)
            .compute(InputComponent8.Mode3.LD)
            .check();
         if (MI.interactionManager != null) {
            if (this.ML) {
               MI.interactionManager.breakBlock(this.BH);
            } else {
               MI.interactionManager.attackBlock(this.BH, Direction.UP);
            }
         }

         GuiComponent12.apply(Hand.MAIN_HAND);
         if (this.MM != null) {
            this.MM.run();
         }

         return true;
      } else {
         return false;
      }
   }
}
