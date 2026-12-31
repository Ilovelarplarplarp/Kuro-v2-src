package kuro.ui.bind;

import kuro.input.InputComponent7;
import kuro.input.InputComponent8;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.util.Hand;

public class BindComponent2 {
   public static final MinecraftClient Mz = MinecraftClient.getInstance();
   public final RegistryComponent4 MA;
   public LivingEntity MB;
   public Item MC;
   public boolean MD = false;
   public boolean ME = false;
   public boolean MF = true;
   public boolean MG = true;
   public float amount = 360.0F;
   public boolean flag = true;
   public InputComponent8.Mode3 LV = InputComponent8.Mode3.LD;
   public InputComponent8.Mode LY = InputComponent8.Mode.LH;
   public int Mv = 0;
   public Runnable MH;

   public BindComponent2(RegistryComponent4 arg) {
      this.MA = arg;
   }

   public BindComponent2 compute(LivingEntity livingEntity) {
      this.MB = livingEntity;
      return this;
   }

   public BindComponent2 compute(Item item) {
      this.MC = item;
      return this;
   }

   public BindComponent2 computeNext(boolean bl) {
      this.MD = bl;
      return this;
   }

   public BindComponent2 computeAlt(boolean bl) {
      this.ME = bl;
      return this;
   }

   public BindComponent2 computeSub(boolean bl) {
      this.MF = bl;
      return this;
   }

   public BindComponent2 computeMain(boolean bl) {
      this.MG = bl;
      return this;
   }

   public BindComponent2 compute(float f) {
      this.amount = f;
      return this;
   }

   public BindComponent2 get() {
      this.flag = true;
      return this;
   }

   public BindComponent2 compute(boolean bl) {
      this.flag = bl;
      return this;
   }

   public BindComponent2 getAlt() {
      this.flag = false;
      return this;
   }

   public BindComponent2 compute(InputComponent8.Mode3 arg) {
      this.LV = arg;
      return this;
   }

   public BindComponent2 compute(InputComponent8.Mode arg) {
      this.LY = arg;
      return this;
   }

   public BindComponent2 compute(int i) {
      this.Mv = i;
      return this;
   }

   public BindComponent2 compute(Runnable runnable) {
      this.MH = runnable;
      return this;
   }

   public boolean check() {
      if (Mz.player != null && this.MB != null && this.MB.isAlive()) {
         if (this.ME) {
            boolean flag2 = Mz.player.fallDistance > 0.0 && !Mz.player.isOnGround() && !Mz.player.isTouchingWater() && !Mz.player.isClimbing();
            if (!flag2) {
               return false;
            }
         }

         boolean flag3 = this.MB instanceof PlayerEntity player2 && player2.isUsingItem() && player2.getActiveItem().isOf(Items.SHIELD);
         if (this.MF && flag3) {
            int num = InputComponent7.getIntNext();
            if (num >= 0) {
               GuiComponent12.applyAlt(num);
            }
         } else if (this.MC != null) {
            int num2 = InputComponent7.computeInt(this.MC);
            if (num2 >= 0) {
               GuiComponent12.applyAlt(num2);
            }
         } else if (this.MD) {
            int num3 = InputComponent7.getInt();
            if (num3 >= 0) {
               GuiComponent12.applyAlt(num3);
            }
         }

         InputComponent7.computeExtra(this.MA)
            .compute(this.MB)
            .compute(this.amount)
            .compute(this.flag)
            .compute(this.LV)
            .compute(this.LY)
            .compute(this.Mv)
            .check();
         if (this.MG && Mz.player.isSprinting()) {
            GuiComponent12.apply(new ClientCommandC2SPacket(Mz.player, Mode.STOP_SPRINTING));
            GuiComponent12.apply(this.MB);
            GuiComponent12.apply(Hand.MAIN_HAND);
            GuiComponent12.apply(new ClientCommandC2SPacket(Mz.player, Mode.START_SPRINTING));
         } else {
            GuiComponent12.apply(this.MB);
            GuiComponent12.apply(Hand.MAIN_HAND);
         }

         if (this.MH != null) {
            this.MH.run();
         }

         return true;
      } else {
         return false;
      }
   }
}
