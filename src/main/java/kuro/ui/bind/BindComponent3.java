package kuro.ui.bind;

import kuro.input.InputComponent7;
import kuro.input.InputComponent8;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent4;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class BindComponent3 {
   public static final MinecraftClient MU = MinecraftClient.getInstance();
   public final RegistryComponent4 MV;
   public BlockPos MW;
   public Item MX;
   public int MY = -1;
   public boolean MZ = true;
   public boolean MR = true;
   public boolean Na = true;
   public boolean Nb = true;
   public boolean Nc = true;
   public boolean MS = false;
   public int Nd = 0;
   public float amount = 360.0F;
   public boolean flag = true;
   public InputComponent8.Mode2 LU = InputComponent8.Mode2.LN;
   public Runnable Ne;

   public BindComponent3(RegistryComponent4 arg) {
      this.MV = arg;
   }

   public BindComponent3 compute(BlockPos blockPos) {
      this.MW = blockPos;
      return this;
   }

   public BindComponent3 compute(Item item) {
      this.MX = item;
      return this;
   }

   public BindComponent3 compute(int i) {
      this.MY = i;
      return this;
   }

   public BindComponent3 computeAlt(boolean bl) {
      this.MZ = bl;
      return this;
   }

   public BindComponent3 computeNext(boolean bl) {
      this.MR = bl;
      return this;
   }

   public BindComponent3 compute(boolean bl) {
      this.Na = bl;
      return this;
   }

   public BindComponent3 computeExtra(boolean bl) {
      this.Nb = bl;
      return this;
   }

   public BindComponent3 computeSub(boolean bl) {
      this.Nc = bl;
      return this;
   }

   public BindComponent3 compute(boolean bl, int i) {
      this.MS = bl;
      this.Nd = i;
      return this;
   }

   public BindComponent3 compute(float f) {
      this.amount = f;
      return this;
   }

   public BindComponent3 get() {
      this.flag = true;
      return this;
   }

   public BindComponent3 computeMain(boolean bl) {
      this.flag = bl;
      return this;
   }

   public BindComponent3 getAlt() {
      this.flag = false;
      return this;
   }

   public BindComponent3 compute(InputComponent8.Mode2 arg) {
      this.LU = arg;
      return this;
   }

   public BindComponent3 compute(Runnable runnable) {
      this.Ne = runnable;
      return this;
   }

   public boolean check() {
      if (MU.player != null && MU.world != null && this.MW != null) {
         BlockPos blockPos2 = this.MW;
         BlockState state = MU.world.getBlockState(blockPos2);
         if (this.Na && !state.isAir() && InputComponent7.matches(state)) {
         }

         GuiComponent4.Entry mapEntry = null;
         if (this.MZ) {
            mapEntry = GuiComponent4.compute(blockPos2, this.Nc);
         }

         if (mapEntry == null) {
            BlockPos blockPos3 = blockPos2.down();
            if (MU.world.getBlockState(blockPos3).isSideSolidFullSquare(MU.world, blockPos3, Direction.UP)) {
               mapEntry = new GuiComponent4.Entry(blockPos2, new BlockHitResult(Vec3d.ofCenter(blockPos3).add(0.0, 0.5, 0.0), Direction.UP, blockPos3, false));
            }
         }

         if (mapEntry == null) {
            return false;
         }

         int num = GuiComponent12.getInt();
         int num2 = this.MY;
         if (num2 < 0 && this.MX != null) {
            num2 = InputComponent7.computeInt(this.MX);
         }

         if (num2 >= 0 && num2 != num) {
            GuiComponent12.applyAlt(num2);
         }

         Vec3d vec = mapEntry.axKAlt().getPos();
         InputComponent7.computeExtra(this.MV).compute(vec).compute(this.amount).compute(this.flag).compute(this.LU).compute(InputComponent8.Mode3.LD).check();
         BlockPos blockPos4 = mapEntry.axKAlt().getBlockPos();
         BlockState state2 = MU.world.getBlockState(blockPos4);
         boolean flag2 = this.MR && InputComponent7.matchesAlt(state2) && !MU.player.isSneaking();
         if (flag2) {
            InputComponent7.apply(true);
         }

         if (this.Nb) {
            InputComponent7.get().updateNext();
         }

         ActionResult actionResult = GuiComponent4.computeActionResult(mapEntry.axKAlt(), true);
         if (flag2) {
            InputComponent7.apply(false);
         }

         if (this.MS && num2 >= 0 && num2 != num) {
            GuiComponent12.applyAlt(num);
         }

         if (actionResult.isAccepted()) {
            if (this.Ne != null) {
               this.Ne.run();
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
