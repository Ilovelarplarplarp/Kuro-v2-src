package kuro.ui.bind;

import kuro.input.InputComponent7;
import kuro.input.InputComponent8;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent4;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class BindComponent6 {
   public static final MinecraftClient MN = MinecraftClient.getInstance();
   public final RegistryComponent4 MO;
   public BlockPos BH;
   public Entity MP;
   public Item MQ;
   public Hand Ir = Hand.MAIN_HAND;
   public boolean MR = true;
   public boolean MS = false;
   public int MT = 0;
   public float amount = 360.0F;
   public boolean flag = true;
   public Runnable Mw;

   public BindComponent6(RegistryComponent4 arg) {
      this.MO = arg;
   }

   public BindComponent6 compute(BlockPos blockPos) {
      this.BH = blockPos;
      return this;
   }

   public BindComponent6 compute(Entity entity) {
      this.MP = entity;
      return this;
   }

   public BindComponent6 compute(Item item) {
      this.MQ = item;
      return this;
   }

   public BindComponent6 compute(Hand hand) {
      this.Ir = hand;
      return this;
   }

   public BindComponent6 computeAlt(boolean bl) {
      this.MR = bl;
      return this;
   }

   public BindComponent6 compute(boolean bl, int i) {
      this.MS = bl;
      this.MT = i;
      return this;
   }

   public BindComponent6 compute(float f) {
      this.amount = f;
      return this;
   }

   public BindComponent6 getAlt() {
      this.flag = true;
      return this;
   }

   public BindComponent6 compute(boolean bl) {
      this.flag = bl;
      return this;
   }

   public BindComponent6 get() {
      this.flag = false;
      return this;
   }

   public BindComponent6 compute(Runnable runnable) {
      this.Mw = runnable;
      return this;
   }

   public boolean check() {
      if (MN.player == null) {
         return false;
      }

      int num = GuiComponent12.getInt();
      int num2 = this.MQ != null ? InputComponent7.computeInt(this.MQ) : -1;
      if (num2 >= 0 && num2 != num) {
         GuiComponent12.applyAlt(num2);
      }

      if (this.BH != null && MN.world != null) {
         BlockHitResult blockHitResult = new BlockHitResult(Vec3d.ofCenter(this.BH), Direction.UP, this.BH, false);
         InputComponent7.computeExtra(this.MO).compute(blockHitResult.getPos()).compute(this.amount).compute(this.flag).compute(InputComponent8.Mode3.LD).check();
         BlockState state = MN.world.getBlockState(this.BH);
         boolean flag2 = this.MR && InputComponent7.matchesAlt(state) && !MN.player.isSneaking();
         if (flag2) {
            InputComponent7.apply(true);
         }

         GuiComponent4.computeActionResult(blockHitResult, true);
         if (flag2) {
            InputComponent7.apply(false);
         }
      } else if (this.MP != null) {
         InputComponent7.computeExtra(this.MO)
            .compute(this.MP.getEntityPos().add(0.0, this.MP.getHeight() / 2.0F, 0.0))
            .compute(this.amount)
            .compute(this.flag)
            .compute(InputComponent8.Mode3.LD)
            .check();
         GuiComponent12.apply(this.MP, this.Ir);
      } else if (MN.interactionManager != null) {
         MN.interactionManager.interactItem(MN.player, this.Ir);
      }

      if (this.MS && num2 >= 0 && num2 != num) {
         GuiComponent12.applyAlt(num);
      }

      if (this.Mw != null) {
         this.Mw.run();
      }

      return true;
   }
}
